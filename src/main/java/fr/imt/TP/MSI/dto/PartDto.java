package fr.imt.TP.MSI.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PartDto {
    private Long id;
    private String name;
    private String supplierCode;
    private String description;
}
