package com.minibayfourfourfourfour.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayfourfourfourfour.domain.ItemCategory;
import com.minibayfourfourfourfour.dto.ItemCategoryDTO;
import com.minibayfourfourfourfour.dto.ItemCategorySearchDTO;
import com.minibayfourfourfourfour.dto.ItemCategoryPageDTO;
import com.minibayfourfourfourfour.dto.ItemCategoryConvertCriteriaDTO;
import com.minibayfourfourfourfour.service.GenericService;
import com.minibayfourfourfourfour.dto.common.RequestDTO;
import com.minibayfourfourfourfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ItemCategoryService extends GenericService<ItemCategory, Integer> {

	List<ItemCategory> findAll();

	ResultDTO addItemCategory(ItemCategoryDTO itemCategoryDTO, RequestDTO requestDTO);

	ResultDTO updateItemCategory(ItemCategoryDTO itemCategoryDTO, RequestDTO requestDTO);

    Page<ItemCategory> getAllItemCategorys(Pageable pageable);

    Page<ItemCategory> getAllItemCategorys(Specification<ItemCategory> spec, Pageable pageable);

	ResponseEntity<ItemCategoryPageDTO> getItemCategorys(ItemCategorySearchDTO itemCategorySearchDTO);
	
	List<ItemCategoryDTO> convertItemCategorysToItemCategoryDTOs(List<ItemCategory> itemCategorys, ItemCategoryConvertCriteriaDTO convertCriteria);

	ItemCategoryDTO getItemCategoryDTOById(Integer itemCategoryId);



	
}
