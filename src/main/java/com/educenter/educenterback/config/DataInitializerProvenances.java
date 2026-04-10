
package com.educenter.educenterback.config;
import com.mosofty.rh.model.Provenance;
import com.mosofty.rh.repository.ProvenanceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializerProvenances {

    private final ProvenanceRepository provenanceRepository;

    @Bean
    public CommandLineRunner initializeData() {
        return args -> {
            initializeProvenances();
        };
    }

    @Transactional
    public void initializeProvenances() {
        List<String> provenances = List.of(
                "Prospection",
                "Apporteur",
                "Collègue",
                "Réseau",
                "Appel d'offre",
                "Appel entrant",
                "Client",
                "Salon",
                "Google"
        );

        for (String label : provenances) {
            if (!provenanceRepository.existsByLibelleIgnoreCase(label)) {
                Provenance provenance = new Provenance();
                provenance.setLibelle(label);
                provenanceRepository.save(provenance);
            }
        }
    }
}
