package za.co.mafeka.divorceelguia.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import za.co.mafeka.divorceelguia.dto.office.OfficeDto;
import za.co.mafeka.divorceelguia.dto.office.OfficeRequest;
import za.co.mafeka.divorceelguia.model.Office;
import za.co.mafeka.divorceelguia.model.enums.OfficeType;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = {LegalServiceMapper.class})
public interface OfficeMapper {
    OfficeDto toDto(Office entity);

    @Mapping(target = "legalServices", ignore = true) // set manually from serviceIds in service layer
    @Mapping(source = "contactNumber", target = "phone")
    Office toEntity(OfficeRequest req);

    // 3. Update existing Entity from Request
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "legalServices", ignore = true)
    @Mapping(target = "appointments", ignore = true)
    @Mapping(target = "verifiedBy", ignore = true)
    @Mapping(target = "town", ignore = true)
    @Mapping(source = "contactNumber", target = "phone")
    void updateEntityFromDto(OfficeRequest request, @MappingTarget Office office);

    default OfficeType mapOfficeType(String type) {
        return type != null ? OfficeType.getByType(type) : null;
    }

    List<OfficeDto> toDtoList(List<Office> list);
}