package tn.eprit.bahabouaicha4cce2.service.impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.eprit.bahabouaicha4cce2.entity.Agence;
import tn.eprit.bahabouaicha4cce2.repository.IAgenceRepository;
import tn.eprit.bahabouaicha4cce2.service.IAgenceService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServices implements IAgenceService {

    private final IAgenceRepository iAgenceRepository;

    @Override
    public Agence addAgence(Agence agence) {
        return iAgenceRepository.save(agence);
    }

    @Override
    public Agence getAgence(Long id) {
        return iAgenceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable: " + id));
    }

    @Override
    public Agence updateAgence(Agence agence) {
        if (!iAgenceRepository.existsById(agence.getIdAgence())) {
            throw new EntityNotFoundException("Agence introuvable: " + agence.getIdAgence());
        }
        return iAgenceRepository.save(agence);
    }

    @Override
    public void deleteAgence(Long id) {
        if (!iAgenceRepository.existsById(id)) {
            throw new EntityNotFoundException("Agence introuvable: " + id);
        }
        iAgenceRepository.deleteById(id);
    }

    @Override
    public List<Agence> getAllAgences() {
        return iAgenceRepository.findAll();
    }
}