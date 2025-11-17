package com.minibayfourfourfourfour.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseListingDTO {

	private Integer ownerId;

	private Integer listingId;

	private Integer listingStatus;
	
	private Integer nextOrPrevious;
}

