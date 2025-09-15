package fr.imt.TP.MSI.dto;

import fr.imt.TP.MSI.enums.SpecialityCategory;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpecialityDto {
    private String name;
    private SpecialityCategory category;
}
