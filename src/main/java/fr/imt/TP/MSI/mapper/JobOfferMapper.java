package fr.imt.TP.MSI.mapper;


import fr.imt.TP.MSI.Entities.JobOffer;
import fr.imt.TP.MSI.dto.JobOfferDto;

public final class JobOfferMapper {
    private JobOfferMapper() {}


    public static JobOfferDto toDto(JobOffer e) {
        if (e == null) return null;
        return JobOfferDto.builder()
                .uid(e.getUid())
                .title(e.getTitle())
                .startDate(e.getStartDate())
                .endDate(e.getEndDate())
                .startDayTime(e.getStartDayTime())
                .endDayTime(e.getEndDayTime())
                .studentEmail(e.getStudent() != null ? e.getStudent().getEmail() : null)
                .creationDatetime(e.getCreationDatetime())
                .creationTimestamp(e.getCreationTimestamp())
                .expirationDays(e.getExpirationDays())
                .build();
    }
}
