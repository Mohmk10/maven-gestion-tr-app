package com.gestion_tr_app.container;

import com.gestion_tr_app.services.CompteService;
import com.gestion_tr_app.services.TransactionService;
import com.gestion_tr_app.services.Impl.CompteServiceImpl;
import com.gestion_tr_app.services.Impl.TransactionServiceImpl;
import com.gestion_tr_app.views.CompteView;
import com.gestion_tr_app.views.TransactionView;
import com.repo_gestion_tr.repository.CompteRepository;
import com.repo_gestion_tr.repository.TransactionRepository;

public final class Factory {

    private Factory() {}

    private static CompteService COMPTE_SERVICE;
    private static TransactionService TRANSACTION_SERVICE;
    private static CompteView COMPTE_VIEW;
    private static TransactionView TRANSACTION_VIEW;

    public static CompteService compteService() {
        if (COMPTE_SERVICE == null) {
            CompteRepository cr = com.repo_gestion_tr.container.Factory.compteRepository();
            COMPTE_SERVICE = new CompteServiceImpl(cr);
        }
        return COMPTE_SERVICE;
    }

    public static TransactionService transactionService() {
        if (TRANSACTION_SERVICE == null) {
            TransactionRepository tr = com.repo_gestion_tr.container.Factory.transactionRepository();
            CompteRepository cr = com.repo_gestion_tr.container.Factory.compteRepository();
            TRANSACTION_SERVICE = new TransactionServiceImpl(tr, cr);
        }
        return TRANSACTION_SERVICE;
    }

    public static CompteView compteView() {
        if (COMPTE_VIEW == null) {
            COMPTE_VIEW = new CompteView();
        }
        return COMPTE_VIEW;
    }

    public static TransactionView transactionView() {
        if (TRANSACTION_VIEW == null) {
            TRANSACTION_VIEW = new TransactionView();
        }
        return TRANSACTION_VIEW;
    }
}
