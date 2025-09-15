package fr.imt.TP.MSI.mapper;

import fr.imt.TP.MSI.Entities.PartEntity;
import fr.imt.TP.MSI.dto.PartDto;

public final class PartMapper {
    private PartMapper() {}


    public static PartEntity dtoToEntity(PartDto dto) {
        if (dto == null) return null;
        PartEntity e = new PartEntity();
        e.setId(dto.getId());
        e.setName(dto.getName());
        e.setSupplierCode(dto.getSupplierCode());
        e.setDescription(dto.getDescription());
        return e;
    }


    public static PartDto entityToDto(PartEntity e) {
        if (e == null) return null;
        return new PartDto(e.getId(), e.getName(), e.getSupplierCode(), e.getDescription());
    }


}