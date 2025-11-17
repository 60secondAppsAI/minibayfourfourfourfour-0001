package com.minibayfourfourfourfour.service;

import com.minibayfourfourfourfour.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}