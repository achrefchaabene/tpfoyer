package org.esprim.tpfoyer.repository;

import org.esprim.tpfoyer.entity.Universite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UniversiteRepository extends JpaRepository<Universite,Long> {
    Optional<Universite> findByNomUniversite(String nom);

}
