package fr.imt.TP.MSI.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobOfferDto {
    private UUID uid;                 // generated
    private String title;

    private LocalDate startDate;
    private LocalDate endDate;
    private LocalTime startDayTime;
    private LocalTime endDayTime;

    private UUID studentEmail;        // FK to Student.id

    private Instant creationDatetime;
    private Instant creationTimestamp;

    private int expirationDays;
}
