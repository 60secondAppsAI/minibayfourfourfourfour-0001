package com.minibayfourfourfourfour.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayfourfourfourfour.domain.Dispute;
import com.minibayfourfourfourfour.dto.DisputeDTO;
import com.minibayfourfourfourfour.dto.DisputeSearchDTO;
import com.minibayfourfourfourfour.dto.DisputePageDTO;
import com.minibayfourfourfourfour.dto.DisputeConvertCriteriaDTO;
import com.minibayfourfourfourfour.service.GenericService;
import com.minibayfourfourfourfour.dto.common.RequestDTO;
import com.minibayfourfourfourfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface DisputeService extends GenericService<Dispute, Integer> {

	List<Dispute> findAll();

	ResultDTO addDispute(DisputeDTO disputeDTO, RequestDTO requestDTO);

	ResultDTO updateDispute(DisputeDTO disputeDTO, RequestDTO requestDTO);

    Page<Dispute> getAllDisputes(Pageable pageable);

    Page<Dispute> getAllDisputes(Specification<Dispute> spec, Pageable pageable);

	ResponseEntity<DisputePageDTO> getDisputes(DisputeSearchDTO disputeSearchDTO);
	
	List<DisputeDTO> convertDisputesToDisputeDTOs(List<Dispute> disputes, DisputeConvertCriteriaDTO convertCriteria);

	DisputeDTO getDisputeDTOById(Integer disputeId);



	
}
