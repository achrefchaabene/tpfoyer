package org.esprim.tpfoyer.services;

import org.esprim.tpfoyer.entity.Bloc;
import org.esprim.tpfoyer.entity.Chambre;
import org.esprim.tpfoyer.entity.Foyer;
import org.esprim.tpfoyer.entity.Universite;
import org.esprim.tpfoyer.repository.BlocRepository;
import org.esprim.tpfoyer.repository.FoyerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoyerServiceImpl implements IFoyerService {

    @Autowired
    private FoyerRepository foyerRepository;
    @Autowired
    private BlocRepository blocRepository;
    private Universite  UniversiteRepository;

    @Override
    public List<Foyer> retriveAllFoyer() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer retriveFoyer(Long idFoyer) {
        return foyerRepository.findById(idFoyer).orElse(null);
    }

    @Override
    public Foyer addFoyer(Foyer f) {
        return foyerRepository.save(f);
    }

    @Override
    public void removeFoyer(Long idFoyer) {
        foyerRepository.deleteById(idFoyer);
    }

    @Override
    public Foyer modifyFoyer(Foyer f) {
        return foyerRepository.save(f);
    }
    public Foyer ajouterFoyerEtAffectuerAUniversite (Foyer foyer , Long idUniversite) {
        // Récupérer le bloc par son ID
        Universite universite = UniversiteRepository.findById(idUniversite)
                .orElseThrow(() -> new RuntimeException("universite introvable"));

        if (universite.getFoyer() != null) {
            throw new RuntimeException("cette universite est associee a un foyer ");
            for (Bloc bloc : foyer.getBlocs()) {
                bloc.setFoyer(foyer);
            }
        }
    }

}
