package org.esprim.tpfoyer.services;

import org.esprim.tpfoyer.entity.Foyer;
import org.esprim.tpfoyer.entity.Universite;
import org.esprim.tpfoyer.repository.FoyerRepository;
import org.esprim.tpfoyer.repository.UniversiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UniversiteServiceImpl implements IUniversite {

    @Autowired
    private UniversiteRepository universiteRepository;
    private FoyerRepository foyerRepository;


    @Override
    public List<Universite> retriveAllUniversites() {
        return universiteRepository.findAll();
    }

    @Override
    public Universite retriveUniversite(Long idUniversite) {
        return universiteRepository.findById(idUniversite).orElse(null);
    }

    @Override
    public Universite addUniversite(Universite u) {
        return universiteRepository.save(u);
    }

    @Override
    public void removeUniversite(Long idUniversite) {
        universiteRepository.deleteById(idUniversite);
    }

    @Override
    public Universite modifyUniversite(Universite u) {
        return universiteRepository.save(u);
    }
    @Override
    public Universite affecterFoyerAUniversite(Long idFoyer, String nomUniversite) {
        Foyer foyer = foyerRepository.findById(idFoyer)
                .orElseThrow(() -> new RuntimeException("Foyer not found" + idFoyer));

        Universite universite =universiteRepository.findByNomUniversite(nomUniversite)
                .orElseThrow(() -> new RuntimeException("Universite not found" + nomUniversite));

        if (foyer.getUniversite()!=null || universite.getFoyer()!=null) {
            throw new RuntimeException("Foyer or Universite already assigned");
        }
        universite.setFoyer(foyer);
        foyer.setUniversite(universite);
        universiteRepository.save(universite);
        foyerRepository.save(foyer);
        return universite;
    }
    public Universite desaffecterFoyerAUniversite(Long idUniversite) {

        Universite universite = universiteRepository.findById(idUniversite)
                .orElseThrow(() -> new RuntimeException
                        ("Université not found : " + idUniversite));
        if (universite.getFoyer() == null) {
            throw new RuntimeException("Aucun foyer  !");
        }

        Foyer foyer = universite.getFoyer();

        universite.setFoyer(null);
        foyer.setUniversite(null);
        universiteRepository.save(universite);
        foyerRepository.save(foyer);

        return universite;
    }}

