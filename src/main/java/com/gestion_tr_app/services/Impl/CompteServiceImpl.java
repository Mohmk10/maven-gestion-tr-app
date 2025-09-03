package com.gestion_tr_app.services.Impl;

import java.util.List;
import com.gestion_tr_app.services.CompteService;
import com.repo_gestion_tr.entity.Compte;
import com.repo_gestion_tr.repository.CompteRepository;

public class CompteServiceImpl implements CompteService {

    private final CompteRepository compteRepository;

    public CompteServiceImpl(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @Override
    public Compte add(Compte compte) {
        return compteRepository.save(compte);
    }

    @Override
    public Compte findById(int id) {
        return compteRepository.findById(id);
    }

    @Override
    public List<Compte> findAll() {
        return compteRepository.findAll();
    }

    @Override
    public boolean numeroExiste(String numero) {
        return compteRepository.existsByNumero(numero);
    }
}
