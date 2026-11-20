package tn.eprit.bahabouaicha4cce2.service;

import tn.eprit.bahabouaicha4cce2.entity.Agence;

import java.util.List;

public interface IAgenceService {
    Agence addAgence(Agence agence);
    Agence getAgence(Long id);
    Agence updateAgence(Agence agence);
    void deleteAgence(Long id);
    List<Agence> getAllAgences();
}