package com.gestion_tr_app.services;

import java.util.List;

public interface Service<T> {
    T add(T entity);
    List<T> findAll();
}
