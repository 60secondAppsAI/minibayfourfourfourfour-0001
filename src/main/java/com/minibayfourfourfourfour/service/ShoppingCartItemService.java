package com.minibayfourfourfourfour.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayfourfourfourfour.domain.ShoppingCartItem;
import com.minibayfourfourfourfour.dto.ShoppingCartItemDTO;
import com.minibayfourfourfourfour.dto.ShoppingCartItemSearchDTO;
import com.minibayfourfourfourfour.dto.ShoppingCartItemPageDTO;
import com.minibayfourfourfourfour.dto.ShoppingCartItemConvertCriteriaDTO;
import com.minibayfourfourfourfour.service.GenericService;
import com.minibayfourfourfourfour.dto.common.RequestDTO;
import com.minibayfourfourfourfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ShoppingCartItemService extends GenericService<ShoppingCartItem, Integer> {

	List<ShoppingCartItem> findAll();

	ResultDTO addShoppingCartItem(ShoppingCartItemDTO shoppingCartItemDTO, RequestDTO requestDTO);

	ResultDTO updateShoppingCartItem(ShoppingCartItemDTO shoppingCartItemDTO, RequestDTO requestDTO);

    Page<ShoppingCartItem> getAllShoppingCartItems(Pageable pageable);

    Page<ShoppingCartItem> getAllShoppingCartItems(Specification<ShoppingCartItem> spec, Pageable pageable);

	ResponseEntity<ShoppingCartItemPageDTO> getShoppingCartItems(ShoppingCartItemSearchDTO shoppingCartItemSearchDTO);
	
	List<ShoppingCartItemDTO> convertShoppingCartItemsToShoppingCartItemDTOs(List<ShoppingCartItem> shoppingCartItems, ShoppingCartItemConvertCriteriaDTO convertCriteria);

	ShoppingCartItemDTO getShoppingCartItemDTOById(Integer shoppingCartItemId);



	
}
