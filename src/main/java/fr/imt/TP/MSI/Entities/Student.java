package fr.imt.TP.MSI.Entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "student")
@Getter @Setter
@ToString(exclude = "speciality")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Student {

    /** email is the UUID identifier per brief */
    @Id
    @GeneratedValue
    @UuidGenerator
    @EqualsAndHashCode.Include
    @Column(columnDefinition = "BINARY(16)")
    private UUID email;

    @Column(nullable = false, length = 100)
    private String firstname;

    @Column(nullable = false, length = 100)
    private String lastname;

    @Column(nullable = false, length = 50, unique = true)
    private String studentNumber;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "speciality_name", referencedColumnName = "name", nullable = false)
    private Speciality speciality;

    private Instant lastLoginTimestamp;
}
