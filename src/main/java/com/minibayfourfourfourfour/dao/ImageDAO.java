package com.minibayfourfourfourfour.dao;

import java.util.List;
import java.util.Date;

import com.minibayfourfourfourfour.dao.GenericDAO;
import com.minibayfourfourfourfour.domain.Image;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface ImageDAO extends GenericDAO<Image, Integer> {
  
	List<Image> findAll();
	


}

