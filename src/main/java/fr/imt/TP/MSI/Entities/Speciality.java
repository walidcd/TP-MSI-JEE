package fr.imt.TP.MSI.Entities;

import fr.imt.TP.MSI.enums.SpecialityCategory;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "speciality")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Speciality {

    /** Primary key is the functional name as per brief */
    @Id
    @Column(length = 100, nullable = false, unique = true)
    @EqualsAndHashCode.Include
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private SpecialityCategory category;
}
