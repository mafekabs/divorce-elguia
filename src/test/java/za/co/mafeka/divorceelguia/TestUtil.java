package za.co.mafeka.divorceelguia;

import za.co.mafeka.divorceelguia.dto.service.LegalServiceDto;
import za.co.mafeka.divorceelguia.model.LegalService;

import java.util.UUID;

public class TestUtil {
    public static LegalService createLegalService(UUID id, boolean isActive, String code, String name, String description) {
        return LegalService.builder()
                .id(id)
                .isActive(isActive)
                .code(code)
                .name(name)
                .description(description)
                .build();
    }

    public static LegalServiceDto createLegalServiceDto(UUID id, boolean isActive, String code, String name, String description) {
        return LegalServiceDto.builder()
                .id(id)
                .isActive(isActive)
                .code(code)
                .name(name)
                .description(description)
                .build();
    }
}
