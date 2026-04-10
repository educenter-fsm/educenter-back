package com.educenter.educenterback.handler;

import com.mosofty.rh.exception.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ValidationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.util.Optional.ofNullable;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private final Logger logger = LogManager.getLogger();

	@ExceptionHandler(ValidationException.class)
	public ResponseEntity<ApiCallError<String>> handleValidationException(HttpServletRequest request,
			ValidationException ex) {
		logger.error("ValidationException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.badRequest().body(new ApiCallError<>("Validation exception", List.of(ex.getMessage())));
	}

	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ResponseEntity<ApiCallError<String>> handleMissingServletRequestParameterException(
			HttpServletRequest request, MissingServletRequestParameterException ex) {
		logger.error("handleMissingServletRequestParameterException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.badRequest()
			.body(new ApiCallError<>("Missing request parameter", List.of(ex.getMessage())));
	}

	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ApiCallError<Map<String, String>>> handleMethodArgumentTypeMismatchException(
			HttpServletRequest request, MethodArgumentTypeMismatchException ex) {
		logger.error("handleMethodArgumentTypeMismatchException {}\n", request.getRequestURI(), ex);

		var details = new HashMap<String, String>();
		details.put("paramName", ex.getName());
		details.put("paramValue", ofNullable(ex.getValue()).map(Object::toString).orElse(""));
		details.put("errorMessage", ex.getMessage());

		return ResponseEntity.badRequest().body(new ApiCallError<>("Method argument type mismatch", List.of(details)));
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiCallError<Map<String, String>>> handleMethodArgumentNotValidException(
			HttpServletRequest request, MethodArgumentNotValidException ex) {
		logger.error("handleMethodArgumentNotValidException {}\n", request.getRequestURI(), ex);

		var details = new ArrayList<Map<String, String>>();
		ex.getBindingResult().getFieldErrors().forEach(fieldError -> {
			Map<String, String> detail = new HashMap<>();
			detail.put("objectName", fieldError.getObjectName());
			detail.put("field", fieldError.getField());
			detail.put("rejectedValue", "" + fieldError.getRejectedValue());
			detail.put("errorMessage", fieldError.getDefaultMessage());
			details.add(detail);
		});

		return ResponseEntity.badRequest().body(new ApiCallError<>("Method argument validation failed", details));
	}

	@ExceptionHandler(CompanyNotFoundException.class)
	public ResponseEntity<ApiCallError<String>> handleCompanyNotFoundException(HttpServletRequest request,
			Exception ex) {
		logger.error("handleCompanyNotFoundException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.NOT_FOUND)
			.body(new ApiCallError<>("Not found", List.of(ex.getMessage())));
	}

	@ExceptionHandler(ContactNotFoundException.class)
	public ResponseEntity<ApiCallError<String>> handleContactNotFoundException(HttpServletRequest request,
			Exception ex) {
		logger.error("handleContactNotFoundException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.NOT_FOUND)
			.body(new ApiCallError<>("Not found", List.of(ex.getMessage())));
	}

	@ExceptionHandler(RequirementsNotFoundException.class)
	public ResponseEntity<ApiCallError<String>> handleRequirementsNotFoundException(
			HttpServletRequest request, Exception ex) {
		logger.error("handleRequirementsNotFoundException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(new ApiCallError<>("Not found", List.of(ex.getMessage())));
	}


	@ExceptionHandler(ContactAlreadyExistException.class)
	public ResponseEntity<ApiCallError<String>> handleContactAlreadyExistException(HttpServletRequest request,
			Exception ex) {
		logger.error("handleContactAlreadyExistException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
			.body(new ApiCallError<>("Email already exists", List.of(ex.getMessage())));
	}

	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<ApiCallError<String>> handleEmployeeNotFoundException(HttpServletRequest request,
			Exception ex) {
		logger.error("handleEmployeeNotFoundException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.NOT_FOUND)
			.body(new ApiCallError<>("Not found", List.of(ex.getMessage())));
	}

	@ExceptionHandler(EmployeeServiceException.class)
	public ResponseEntity<ApiCallError<String>> handleEmployeeServiceException(HttpServletRequest request,
			Exception ex) {
		logger.error("handleEmployeeServiceException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
			.body(new ApiCallError<>("Error", List.of(ex.getMessage())));
	}

	@ExceptionHandler(StatusAlreadyExistException.class)
	public ResponseEntity<ApiCallError<String>> handleStatusAlreadyExistException(HttpServletRequest request,
			Exception ex) {
		logger.error("handleStatusAlreadyExistException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
			.body(new ApiCallError<>("The status label already exists", List.of(ex.getMessage())));
	}

	@ExceptionHandler(StatusNotFoundException.class)
	public ResponseEntity<ApiCallError<String>> handleStatusNotFoundException(HttpServletRequest request,
			Exception ex) {
		logger.error("handleStatusNotFoundException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.NOT_FOUND)
			.body(new ApiCallError<>("Status not found", List.of(ex.getMessage())));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiCallError<String>> handleInternalServerError(HttpServletRequest request, Exception ex) {
		logger.error("handleInternalServerError {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
			.body(new ApiCallError<>("Internal server error", List.of(ex.getMessage())));
	}

	@ExceptionHandler(ProvenanceAlreadyExistException.class)
	public ResponseEntity<ApiCallError<String>> handleProvenanceAlreadyExistException(HttpServletRequest request,
			Exception ex) {
		logger.error("handleProvenanceAlreadyExistException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
			.body(new ApiCallError<>("The provenance label already exists", List.of(ex.getMessage())));
	}

	@ExceptionHandler(ProvenanceNotFoundException.class)
	public ResponseEntity<ApiCallError<String>> handleProvenanceNotFoundException(HttpServletRequest request,
			Exception ex) {
		logger.error("handleProvenanceNotFoundException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.NOT_FOUND)
			.body(new ApiCallError<>("The provenance was not found", List.of(ex.getMessage())));
	}
	@ExceptionHandler(SectorAlreadyExistException.class)
	public ResponseEntity<ApiCallError<String>> handleSectorAlreadyExistException(HttpServletRequest request, Exception ex) {
		logger.error("handleSectorAlreadyExistException {}\n", request.getRequestURI(), ex);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiCallError<>("The sector label already exists", List.of(ex.getMessage())));
	}

	@ExceptionHandler(SectorNotFoundException.class)
	public ResponseEntity<ApiCallError<String>> handleSectorNotFoundException(HttpServletRequest request, Exception ex) {
		logger.error("handleSectorNotFoundException {}\n", request.getRequestURI(), ex);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiCallError<>("The sector was not found", List.of(ex.getMessage())));
	}

	@ExceptionHandler(ResourceAlreadyExistsException.class)
	public ResponseEntity<ApiCallError<String>> handleResourceAlreadyExistsException(HttpServletRequest request,
																					 Exception ex) {
		logger.error("handleResourceAlreadyExistsException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new ApiCallError<>("The resource already exists", List.of(ex.getMessage())));
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiCallError<String>> handleResourceNotFoundException(HttpServletRequest request,
																				Exception ex) {
		logger.error("handleResourceNotFoundException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(new ApiCallError<>("Resource not found", List.of(ex.getMessage())));
	}
	@ExceptionHandler(EmailContactAlreadyExistsException.class)
	public ResponseEntity<ApiCallError<String>> handleEmailContactAlreadyExistsException(HttpServletRequest request,
																						 Exception ex) {
		logger.error("handleEmailContactAlreadyExistsException {}\n", request.getRequestURI(), ex);
		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(new ApiCallError<>("Conflict", List.of(ex.getMessage())));
	}
	@ExceptionHandler(DuplicateCvException.class)
	public ResponseEntity<ApiCallError<String>> handleDuplicateCvException(HttpServletRequest request,
																		   DuplicateCvException ex) {
		logger.error("DuplicateCvException {}\n", request.getRequestURI(), ex);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new ApiCallError<>("Duplicate CV detected", List.of(ex.getMessage())));
	}
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public static class ApiCallError<T> {

		private String message;

		private List<T> details;

	}

}
