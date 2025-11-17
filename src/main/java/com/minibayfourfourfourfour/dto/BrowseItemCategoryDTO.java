package com.minibayfourfourfourfour.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseItemCategoryDTO {

	private Integer ownerId;

	private Integer itemCategoryId;

	private Integer itemCategoryStatus;
	
	private Integer nextOrPrevious;
}

