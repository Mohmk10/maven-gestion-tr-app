package com.gestion_tr_app.services;

import java.util.List;
import com.repo_gestion_tr.entity.Transaction;

public interface TransactionService extends Service<Transaction> {
    List<Transaction> findById(int id);
    Transaction getTransactionById(int id);
}
