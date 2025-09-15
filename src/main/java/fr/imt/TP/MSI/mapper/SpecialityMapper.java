package fr.imt.TP.MSI.mapper;


import fr.imt.TP.MSI.Entities.Speciality;
import fr.imt.TP.MSI.dto.SpecialityDto;

public final class SpecialityMapper {
    private SpecialityMapper() {}


    public static SpecialityDto toDto(Speciality s) {
        if (s == null) return null;
        return SpecialityDto.builder()
                .name(s.getName())
                .category(s.getCategory())
                .build();
    }
}
