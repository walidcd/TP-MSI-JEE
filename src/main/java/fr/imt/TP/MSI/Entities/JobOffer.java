package fr.imt.TP.MSI.Entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "job_offer")
@Getter @Setter
@ToString(exclude = "student")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class JobOffer {

    @Id
    @GeneratedValue
    @UuidGenerator
    @EqualsAndHashCode.Include
    @Column(columnDefinition = "BINARY(16)")
    private UUID uid;

    @Column(nullable = false)
    private String title;

    private LocalDate startDate;
    private LocalDate endDate;

    private LocalTime startDayTime;
    private LocalTime endDayTime;

    /** Owning side: many JobOffers can be created by one Student */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_email", referencedColumnName = "email", nullable = false)
    private Student student;

    private Instant creationDatetime;   // mirror UML
    private Instant creationTimestamp;  // mirror UML

    @Column(nullable = false)
    private int expirationDays;
}
