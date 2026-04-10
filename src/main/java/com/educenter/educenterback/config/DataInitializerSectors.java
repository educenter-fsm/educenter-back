
package com.educenter.educenterback.config;

import com.mosofty.rh.model.Provenance;
import com.mosofty.rh.model.Sector;
import com.mosofty.rh.repository.ProvenanceRepository;
import com.mosofty.rh.repository.SectorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializerSectors {

    private final SectorRepository sectorRepository;

    @Bean
    public CommandLineRunner initializeSectorsData() {
        return args -> {
            initializeSectors();
        };
    }

    @Transactional
    public void initializeSectors() {
        List<String> sectors = List.of(
                "Autres",
                "Aéronautique",
                "Aérospatial",
                "Agroalimentaire",
                "Assurance",
                "Automobile",
                "Banque",
                "Bâtiments",
                "Biomédical",
                "Chimie",
                "Conseil",
                "Défense",
                "Edition de logiciels",
                "Energie",
                "Environnement",
                "Ferroviaire",
                "Grande distribution",
                "Infrastructure",
                "Logistique",
                "Média",
                "Métallurgie/sidérurgie",
                "Naval",
                "Nucléaire",
                "Oil & Gas",
                "Pétrochimie",
                "Pharmacie",
                "Santé",
                "Secteur public",
                "Services",
                "Télécommunications"
        );

        for (String label : sectors) {
            if (!sectorRepository.existsByLibelleIgnoreCase(label)) {
                Sector sector = new Sector();
                sector.setLibelle(label);
                sectorRepository.save(sector);
            }
        }
    }
}

