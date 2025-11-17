package com.minibayfourfourfourfour.dao;

import java.util.List;
import java.util.Date;

import com.minibayfourfourfourfour.dao.GenericDAO;
import com.minibayfourfourfourfour.domain.ShoppingCartItem;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface ShoppingCartItemDAO extends GenericDAO<ShoppingCartItem, Integer> {
  
	List<ShoppingCartItem> findAll();
	


}

