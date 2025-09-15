package fr.imt.TP.MSI.Entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "part")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@EqualsAndHashCode(of = {"name", "supplierCode", "description"})
public class PartEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String supplierCode;
    private String description;
}
