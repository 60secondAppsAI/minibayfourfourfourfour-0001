package com.minibayfourfourfourfour.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseShoppingCartItemDTO {

	private Integer ownerId;

	private Integer shoppingCartItemId;

	private Integer shoppingCartItemStatus;
	
	private Integer nextOrPrevious;
}

