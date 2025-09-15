package fr.imt.TP.MSI.service;

import fr.imt.TP.MSI.dto.JobOfferDto;

import java.util.List;
import java.util.UUID;

public interface JobOfferService {
    JobOfferDto findOneJobOffer(UUID jobOfferId);
    List<JobOfferDto> findAllJobOffers(int page, int size);
    JobOfferDto createJobOffer(JobOfferDto newJobOfferDto);
    JobOfferDto updateJobOffer(JobOfferDto jobOfferDto);
    void cancelJobOffer(UUID jobOfferId);
}