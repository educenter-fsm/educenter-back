package com.educenter.educenterback.service;

import com.mosofty.rh.controller.CalendarApi;
import com.mosofty.rh.dto.CandidateCreationPayload;
import com.mosofty.rh.dto.request.*;
import com.mosofty.rh.dto.response.RequirementAssignmentDTO;
import com.mosofty.rh.emitter.EventEmitter;
import com.mosofty.rh.enums.HalfDayType;
import com.mosofty.rh.enums.TimesheetEntryType;
import com.mosofty.rh.enums.TimesheetStatus;
import com.mosofty.rh.exception.CompanyNotFoundException;
import com.mosofty.rh.exception.ResourceNotFoundException;
import com.mosofty.rh.mapper.CandidateMapper;
import com.mosofty.rh.mapper.RequirementAssignmentMapper;
import com.mosofty.rh.mapper.TimesheetMapper;
import com.mosofty.rh.model.*;
import com.mosofty.rh.repository.*;
import com.mosofty.rh.service.impl.ICandidateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CandidateService implements ICandidateService {

    private final CandidateRepository candidateRepository;
    private final RequirementAssignmentRepository requirementAssignmentRepository;
    private final RequirementRepository requirementsRepository;
    private final TimesheetRepository timesheetRepository;
    private final TimesheetEntryRepository timesheetEntryRepository;
    private final CalendarApi calendarApi;
    private final EventEmitter eventEmitter;
    private final CompanyRepository companyRepository;
    private final RequirementCvAssociationRepository requirementCvAssociationRepository;

    private final CandidateMapper candidateMapper;
    private final TimesheetMapper timesheetMapper;
    private final RequirementAssignmentMapper requirementAssignmentMapper;

    @Value("${spring.kafka.topic.user-creation}")
    private String userCreationTopic;

    @Value("${spring.kafka.topic.mail}")
    private String mailTopic;

    public Page<Candidate> getAllCandidatesWithPagination(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        return candidateRepository.findAll(pageRequest);
    }

    @Override
    public Candidate createCandidate(CreateCandidateRequest request) {
        Candidate candidate = candidateMapper.toEntity(request);

        Candidate savedCandidate = candidateRepository.save(candidate);
        String uid = UUID.randomUUID().toString();
        String password = uid.substring(0, 8);

        UserCreationMessage userMessage = new UserCreationMessage(
                savedCandidate.getId(),
                request.getEmail(),
                password,
                request.getEmail(),
                "CANDIDATE"
        );
        eventEmitter.sendEvent(userMessage, userCreationTopic);
        log.info("Message de création d'utilisateur envoyé au topic {} pour l'email : {}", userCreationTopic, request.getEmail());

        CandidateCreationPayload mailPayload = new CandidateCreationPayload();
        mailPayload.setSubject("Bienvenue chez Phoenix CRM : Votre compte candidat a été créé");
        mailPayload.setTo(request.getEmail());
        mailPayload.setTemplateType("candidate_creation");
        mailPayload.setPassword(password);

        eventEmitter.sendEvent(mailPayload, mailTopic);
        log.info("Message de création de candidat envoyé au topic {} pour l'email : {}", mailTopic, request.getEmail());
        return candidateRepository.save(savedCandidate);
    }

    @Override
    public List<RequirementAssignmentDTO> getRequirementsByCandidateEmail(String email) {
        Candidate candidate = candidateRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Aucun candidat trouvé avec l'email : " + email));
        List<RequirementAssignment> assignments = requirementAssignmentRepository.findByCandidate(candidate);

        return assignments.stream()
                .map(requirementAssignmentMapper::toDto)
                .collect(Collectors.toList());
    }

    public TimesheetDTO createOrUpdateTimesheet(Long candidateId, CreateTimesheetRequestDTO request) {
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new IllegalArgumentException("Aucun candidat trouvé avec l'ID : " + candidateId));

        List<Days> configuredDays = calendarApi.getConfigurationMonth().getBody();
        LocalDate firstDay = configuredDays.get(0).getToday();
        int year = firstDay.getYear();
        int month = firstDay.getMonthValue();

        if (request.getYear() == null || request.getMonth() == null) {
            request.setYear(year);
            request.setMonth(month);
        } else if (request.getYear() != year || request.getMonth() != month) {
            throw new IllegalArgumentException("Les données soumises ne correspondent pas au mois configuré : " + year + "-" + month);
        }

        Timesheet timesheet = timesheetRepository.findByCandidateAndYearAndMonth(candidate, request.getYear(), request.getMonth())
                .orElseGet(() -> {
                    Timesheet newTimesheet = timesheetMapper.toEntity(request);
                    newTimesheet.setCandidate(candidate);
                    newTimesheet.setStatus(TimesheetStatus.DRAFT);
                    return newTimesheet;
                });

        Map<LocalDate, Double> dailyHours = new HashMap<>();
        Map<String, TimesheetEntryDTO> newEntriesMap = new HashMap<>();

        for (TimesheetEntryDTO entryDTO : request.getEntries()) {
            LocalDate date = entryDTO.getDate();
            String halfDayKey = entryDTO.getHalfDay() != null && !entryDTO.getHalfDay().isEmpty() ? entryDTO.getHalfDay() : "FULL_DAY";
            if (entryDTO.getHoursWorked() == 1.0) {
                halfDayKey = "FULL_DAY";
                entryDTO.setHalfDay(null);
            }
            String key = date + "_" + halfDayKey;
            newEntriesMap.put(key, entryDTO);
            dailyHours.merge(date, entryDTO.getHoursWorked(), Double::sum);
            if (entryDTO.getHoursWorked() < 0.0 || entryDTO.getHoursWorked() > 1.0) {
                throw new IllegalArgumentException("Les heures travaillées doivent être entre 0.0 et 1.0 pour la date : " + date);
            }
        }

        for (Map.Entry<LocalDate, Double> entry : dailyHours.entrySet()) {
            if (entry.getValue() > 1.0) {
                throw new IllegalArgumentException("La somme des heures pour le " + entry.getKey() + " dépasse 1.0 : " + entry.getValue());
            }
            Days dayConfig = configuredDays.stream()
                    .filter(d -> d.getToday().equals(entry.getKey()))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Date non configurée : " + entry.getKey()));
            if (!dayConfig.isWorkedDay() && !dayConfig.isFreeDay() && !dayConfig.isWeekend() && entry.getValue() > 0) {
                throw new IllegalArgumentException("La date " + entry.getKey() + " n'est pas un jour valide pour une entrée.");
            }
        }

        List<TimesheetEntry> updatedEntries = new ArrayList<>();
        for (TimesheetEntry existingEntry : timesheet.getEntries()) {
            LocalDate date = existingEntry.getDate();
            if (!dailyHours.containsKey(date)) {
                updatedEntries.add(existingEntry);
            }
        }

        for (TimesheetEntryDTO entryDTO : request.getEntries()) {
            TimesheetEntry newEntry = timesheetMapper.toEntryEntity(entryDTO);
            newEntry.setTimesheet(timesheet);
            newEntry.setDate(entryDTO.getDate());
            newEntry.setHalfDay(entryDTO.getHoursWorked() == 1.0 || entryDTO.getHalfDay() == null || entryDTO.getHalfDay().isEmpty()
                    ? null
                    : HalfDayType.valueOf(entryDTO.getHalfDay()));
            newEntry.setType(TimesheetEntryType.valueOf(entryDTO.getType()));

            if (entryDTO.getType().equals("ABSENCE")) {
                newEntry.setHoursWorked(0.0);
                newEntry.setAbsenceReason(entryDTO.getAbsenceReason());
            } else if (entryDTO.getType().equals("MISSION")) {
                Requirements requirement = requirementsRepository.findById(entryDTO.getRequirementId())
                        .orElseThrow(() -> new IllegalArgumentException("Mission non trouvée avec l'ID : " + entryDTO.getRequirementId()));
                newEntry.setRequirement(requirement);
                newEntry.setHoursWorked(entryDTO.getHoursWorked());
            } else if (entryDTO.getType().equals("INTERNE")) {
                newEntry.setInternalActivity(entryDTO.getInternalActivity());
                newEntry.setHoursWorked(entryDTO.getHoursWorked());
            }

            newEntry.setComment(entryDTO.getComment());
            updatedEntries.add(newEntry);
        }

        timesheet.getEntries().clear();
        timesheet.getEntries().addAll(updatedEntries);

        Timesheet savedTimesheet = timesheetRepository.save(timesheet);
        return timesheetMapper.toDto(savedTimesheet);
    }
    public TimesheetSummaryDTO getTimesheetSummary(Long timesheetId) {
        Timesheet timesheet = timesheetRepository.findById(timesheetId)
                .orElseThrow(() -> new IllegalArgumentException("Feuille de temps non trouvée avec l'ID : " + timesheetId));

        Map<Long, Double> workedDaysByRequirement = new HashMap<>();
        Map<String, Double> absenceDaysByReason = new HashMap<>();

        timesheet.getEntries().stream()
                .filter(entry -> entry.getType() == TimesheetEntryType.MISSION && entry.getHoursWorked() > 0)
                .forEach(entry -> workedDaysByRequirement.merge(entry.getRequirement().getId(), entry.getHoursWorked(), Double::sum));

        timesheet.getEntries().stream()
                .filter(entry -> entry.getType() == TimesheetEntryType.ABSENCE && entry.getHoursWorked() == 0)
                .filter(entry -> entry.getAbsenceReason() != null)
                .forEach(entry -> absenceDaysByReason.merge(entry.getAbsenceReason(), 0.5, Double::sum));

        double internalDays = timesheet.getEntries().stream()
                .filter(entry -> entry.getType() == TimesheetEntryType.INTERNE && entry.getHoursWorked() > 0)
                .mapToDouble(TimesheetEntry::getHoursWorked)
                .sum();

        return new TimesheetSummaryDTO(
                timesheet.getId(),
                timesheet.getCandidate().getId(),
                timesheet.getYear(),
                timesheet.getMonth(),
                workedDaysByRequirement,
                absenceDaysByReason,
                internalDays
        );
    }

    public Double getCompletionPercentage(Long timesheetId) {
        Timesheet timesheet = timesheetRepository.findById(timesheetId)
                .orElseThrow(() -> new IllegalArgumentException("Feuille de temps non trouvée avec l'ID : " + timesheetId));
        List<Days> configuredDays = calendarApi.getConfigurationMonth().getBody();
        int totalWorkableHalfDays = (int) configuredDays.stream()
                .filter(d -> d.isWorkedDay() || d.isFreeDay())
                .count() * 2;
        int filledHalfDays = timesheet.getEntries().size();
        return (double) filledHalfDays / totalWorkableHalfDays * 100;
    }

    @Override
    public TimesheetDTO loadTimesheet(Long candidateId, Integer year, Integer month) {
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new IllegalArgumentException("Aucun candidat trouvé avec l'ID : " + candidateId));

        Optional<Timesheet> timesheetOpt = timesheetRepository.findByCandidateAndYearAndMonth(candidate, year, month);
        if (timesheetOpt.isPresent()) {
            return timesheetMapper.toDto(timesheetOpt.get());
        } else {
            TimesheetDTO emptyTimesheet = new TimesheetDTO();
            emptyTimesheet.setCandidateId(candidateId);
            emptyTimesheet.setYear(year);
            emptyTimesheet.setMonth(month);
            emptyTimesheet.setEntries(new ArrayList<>());
            return emptyTimesheet;
        }
    }

    @Transactional
    public Candidate registerCandidate(RegistrationRequest request) {
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Les mots de passe ne correspondent pas.");
        }

        if (companyRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Une entreprise avec cet email existe déjà : " + request.getEmail());
        }

        if (candidateRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Un candidat avec cet email existe déjà : " + request.getEmail());
        }

        Candidate candidate = candidateMapper.toEntity(request);
        Candidate savedCandidate = candidateRepository.save(candidate);

        UserCreationMessage userMessage = new UserCreationMessage(
                savedCandidate.getId(),
                request.getEmail(),
                request.getPassword(),
                request.getFullName(),
                request.getRoleType()
        );

        eventEmitter.sendEvent(userMessage, userCreationTopic);
        log.info("Message de création d'utilisateur envoyé au topic {} pour l'email : {}", userCreationTopic, request.getEmail());

        return savedCandidate;
    }

    @Override
    public Candidate getCondidateById(Long id) {
        return candidateRepository.findById(id).orElseThrow(
                () -> new CompanyNotFoundException(String.format("candidate with id : %s not found", id)));
    }

    @Override
    public Candidate updateCondidte(Long id, UpdateCandidateRequest updateCandidateRequest) {
        candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found with id: " + id));

        Candidate candidate = candidateMapper.toEntity(updateCandidateRequest);
        candidate.setId(id);
        candidate.setEnabled(true);

        candidate.setCurrentSalary(String.valueOf(updateCandidateRequest.getCurrentSalary()));

        return candidateRepository.save(candidate);
    }

    public Candidate findByEmail(String email) {
        return candidateRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Candidate not found for email: " + email));
    }

    @Override
    public List<RequirementAssignmentDTO> getRequirementsByCandidateId(Long id) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Aucun candidat trouvé avec l'id : " + id));
        List<RequirementAssignment> assignments = requirementAssignmentRepository.findByCandidate(candidate);

        return assignments.stream()
                .map(requirementAssignmentMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public Candidate updateCandidateCv(String email, Map<String, String> request) {
        if (email == null || email.isBlank()) {
            log.error("Email is null or empty");
            throw new IllegalArgumentException("Email cannot be null or empty");
        }

        Optional<Candidate> candidateOpt = candidateRepository.findByEmail(email);
        Candidate candidate = candidateOpt.get();
        candidate.setCv(request.get("cvKey"));
        candidate.setTjm(request.get("tjm"));
        candidate.setCurrentSalary(request.get("salary"));

        Candidate updatedCandidate = candidateRepository.save(candidate);
        log.info("Updated CV for candidate with email: {}", email);
        return updatedCandidate;
    }

    @Override
    public List<Long> getRequirementCVByCandidateEmail(String mailCandidate) {
        if (mailCandidate == null || mailCandidate.trim().isEmpty()) {
            return Collections.emptyList();
        }
        return requirementCvAssociationRepository.findRequirementIdsByMailCandidate(mailCandidate.trim());
    }

    @Transactional
    public void deleteWeekendEntries(Long timesheetId) {
        if (timesheetId == null) {
            throw new IllegalArgumentException("Timesheet ID cannot be null");
        }
        timesheetEntryRepository.deleteWeekendEntriesByTimesheetId(timesheetId);
    }
}