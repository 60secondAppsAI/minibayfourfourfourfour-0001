package com.minibayfourfourfourfour.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayfourfourfourfour.domain.Listing;
import com.minibayfourfourfourfour.dto.ListingDTO;
import com.minibayfourfourfourfour.dto.ListingSearchDTO;
import com.minibayfourfourfourfour.dto.ListingPageDTO;
import com.minibayfourfourfourfour.dto.ListingConvertCriteriaDTO;
import com.minibayfourfourfourfour.service.GenericService;
import com.minibayfourfourfourfour.dto.common.RequestDTO;
import com.minibayfourfourfourfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ListingService extends GenericService<Listing, Integer> {

	List<Listing> findAll();

	ResultDTO addListing(ListingDTO listingDTO, RequestDTO requestDTO);

	ResultDTO updateListing(ListingDTO listingDTO, RequestDTO requestDTO);

    Page<Listing> getAllListings(Pageable pageable);

    Page<Listing> getAllListings(Specification<Listing> spec, Pageable pageable);

	ResponseEntity<ListingPageDTO> getListings(ListingSearchDTO listingSearchDTO);
	
	List<ListingDTO> convertListingsToListingDTOs(List<Listing> listings, ListingConvertCriteriaDTO convertCriteria);

	ListingDTO getListingDTOById(Integer listingId);



	
}
