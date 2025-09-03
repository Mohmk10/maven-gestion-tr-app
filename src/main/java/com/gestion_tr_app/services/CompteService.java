package com.gestion_tr_app.services;

import com.repo_gestion_tr.entity.Compte;

public interface CompteService extends Service<Compte> {
    Compte findById(int id);
    boolean numeroExiste(String numero);
}
