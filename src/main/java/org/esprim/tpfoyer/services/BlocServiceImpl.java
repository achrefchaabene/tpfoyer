package org.esprim.tpfoyer.services;

import lombok.AllArgsConstructor;
import org.esprim.tpfoyer.entity.Bloc;

import org.esprim.tpfoyer.entity.Chambre;
import org.esprim.tpfoyer.repository.BlocRepository;

import org.esprim.tpfoyer.repository.ChambreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service //on a déclaré c'est une classe bean
@AllArgsConstructor //on peut utiliser @autowired

public class BlocServiceImpl implements IBlocService {
    @Autowired
    BlocRepository blocRepository;
    private ChambreRepository chambreRepository;

    @Override
    public List<Bloc> retriveAllblocs() {
        return blocRepository.findAll();
    }

    @Override
    public Bloc retriveBloc(Long idBloc) {
        return blocRepository.findById(idBloc).get();
    }

    @Override
    public Bloc addBloc(Bloc b) {
        return blocRepository.save(b);
    }

    @Override
    public void removeBloc(Long idBloc) {
        blocRepository.deleteById(idBloc);

    }
    @Override
    public Bloc modifyBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }
    @Override
    public Bloc affecterChambresABloc(List<Long> numChambre, long idBloc) {
        // Récupérer le bloc par son ID
        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new RuntimeException("Bloc not found with id: " + idBloc));
        List<Chambre> chambres = chambreRepository.FindALLBynumeroChambreIn(numChambre);
        if (chambres.size()!= numChambre.size()) {
            throw new RuntimeException("Number of chambre does not match number of chambre");
        }
        // Pour chaque numéro de chambre dans la liste
        for (Long numCh : numChambre) {
            // Récupérer la chambre par son ID
            Chambre chambre = chambreRepository.findById(numCh)
                    .orElseThrow(() -> new RuntimeException("Chambre not found with id: " + numCh));

            // Affecter le bloc à la chambre (relation bidirectionnelle)
            chambre.setBloc(bloc);

            // Sauvegarder la chambre avec sa nouvelle affectation
            chambreRepository.save(chambre);
        }

        // Sauvegarder et retourner le bloc
        return blocRepository.save(bloc);

    }

}