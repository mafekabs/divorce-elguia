package za.co.mafeka.divorceelguia.service.impl.service;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;
import za.co.mafeka.divorceelguia.dto.ApiResponse;
import za.co.mafeka.divorceelguia.dto.service.LegalServiceDto;
import za.co.mafeka.divorceelguia.dto.service.LegalServiceRequest;
import za.co.mafeka.divorceelguia.dto.service.LegalServiceResponse;
import za.co.mafeka.divorceelguia.mapper.LegalServiceMapper;
import za.co.mafeka.divorceelguia.model.LegalService;
import za.co.mafeka.divorceelguia.repository.LegalServiceRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LegalServiceImplTest {

    @Mock
    private LegalServiceRepository repository;

    @Mock
    private LegalServiceMapper mapper;

    @InjectMocks
    private LegalServiceImpl service;

    @Test
    void create_ShouldReturn_NewlyCreated_LegalService() {
        // Arrange
        UUID id = UUID.randomUUID();
        LegalService legalService = createLegalService(id, true, "LEGAL-0001", "Divorce-1", "Description-1");
        LegalServiceDto dto = createLegalServiceDto(id, true, "LEGAL-0001", "Divorce-1", "Description-1");

        when(repository.findByCode("LEGAL-0001")).thenReturn(Optional.empty());
        when(repository.save(any(LegalService.class))).thenReturn(legalService);
        when(mapper.toDto(legalService)).thenReturn(dto);

        // Act
        LegalServiceRequest request = LegalServiceRequest.builder()
                .service(dto)
                .build();
        ApiResponse<LegalServiceResponse> result = service.create(request);

        // Assert
        assertTrue(result.success());
        assertFalse(result.data().legalServices().isEmpty());
        assertEquals(dto, result.data().legalServices().getFirst());

        // Verify
        ArgumentCaptor<LegalService> captor = ArgumentCaptor.forClass(LegalService.class);
        verify(repository).save(captor.capture());
        assertEquals("LEGAL-0001", captor.getValue().getCode());
        assertEquals("Divorce-1", captor.getValue().getName());
    }

    @Test
    void create_ShouldThrow_WhenCodeExists() {
        UUID id = UUID.randomUUID();
        LegalService existing = createLegalService(id, true, "LEGAL-0001", "Divorce-1", "Description-1");
        LegalServiceDto dto = createLegalServiceDto(id, true, "LEGAL-0001", "Divorce-1", "Description-1");

        when(repository.findByCode("LEGAL-0001")).thenReturn(Optional.of(existing));

        LegalServiceRequest request = LegalServiceRequest.builder().service(dto).build();

        assertThrows(EntityExistsException.class, () -> service.create(request));
        verify(repository, never()).save(any());
    }

    @Test
    void getById_ShouldReturn_OneLegalServiceById() {
        // Arrange
        UUID id = UUID.randomUUID();
        LegalService legalService = createLegalService(id, true, "LEGAL-0001", "Divorce-1", "Description-1");
        LegalServiceDto dto = createLegalServiceDto(id, true, "LEGAL-0001", "Divorce-1", "Description-1");

        // FIX: was getReferenceById -> now findById
        when(repository.findById(id)).thenReturn(Optional.of(legalService));
        when(mapper.toDto(legalService)).thenReturn(dto);

        // Act
        ApiResponse<LegalServiceResponse> result = service.getById(id);

        // Assert
        assertTrue(result.success());
        assertEquals(dto, result.data().legalServices().getFirst());

        // Verify
        verify(repository).findById(id);
    }

    @Test
    void getById_ShouldThrow_WhenNotFound() {
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.getById(id));
    }

    @Test
    void getByCode_ShouldReturn_OneLegalServiceByCode() {
        UUID id = UUID.randomUUID();
        LegalService legalService = createLegalService(id, true, "LEGAL-0001", "Divorce-1", "Description-1");
        LegalServiceDto dto = createLegalServiceDto(id, true, "LEGAL-0001", "Divorce-1", "Description-1");

        when(repository.findByCode("LEGAL-0001")).thenReturn(Optional.of(legalService));
        when(mapper.toDto(legalService)).thenReturn(dto);

        ApiResponse<LegalServiceResponse> result = service.getByCode("LEGAL-0001");

        assertTrue(result.success());
        assertEquals(dto, result.data().legalServices().getFirst());
        verify(repository).findByCode("LEGAL-0001");
    }

    @Test
    void getAllOrdered_ShouldReturn_OrderedList_Of_All_Products() {
        // Arrange
        List<LegalService> serviceList = new ArrayList<>();
        List<LegalServiceDto> dtoList = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            UUID id = UUID.randomUUID();
            serviceList.add(createLegalService(id, true, "LEGAL-000" + i, "Divorce-" + i, "Description-" + i));
            dtoList.add(createLegalServiceDto(id, true, "LEGAL-000" + i, "Divorce-" + i, "Description-" + i));
        }

        when(repository.findAll(Sort.by(Sort.Direction.DESC, "name"))).thenReturn(serviceList);
        when(mapper.toDtoList(serviceList)).thenReturn(dtoList);

        // Act
        ApiResponse<LegalServiceResponse> result = service.getAllOrdered();

        // Assert
        assertTrue(result.success());
        assertThat(result.data().legalServices()).containsExactlyElementsOf(dtoList);
        verify(repository).findAll(Sort.by(Sort.Direction.DESC, "name"));
    }

    @Test
    void getAllActiveOrdered_ShouldReturn_OrderedList_Of_All_Active_Products() {
        //Arrange
        List<LegalService> serviceList = new ArrayList<>();
        List<LegalServiceDto> dtoList = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            UUID id = UUID.randomUUID();
            serviceList.add(createLegalService(id, true, "LEGAL-000" + i, "Divorce-" + i, "Description-" + i));
            dtoList.add(createLegalServiceDto(id, true, "LEGAL-000" + i, "Divorce-" + i, "Description-" + i));
        }

        when(repository.findByIsActiveTrueOrderBySortOrderAsc()).thenReturn(serviceList);
        when(mapper.toDtoList(serviceList)).thenReturn(dtoList);

        //Act
        ApiResponse<LegalServiceResponse> result = service.getAllActiveOrdered();

        //Assert
        assertTrue(result.success());
        assertThat(result.data().legalServices()).containsExactlyElementsOf(dtoList);
        verify(repository).findByIsActiveTrueOrderBySortOrderAsc();
    }

    @Test
    void activate_ShouldReturn_NewlyActivatedLegalService() {
        //Arrange
        UUID id = UUID.randomUUID();
        LegalService legalService = createLegalService(id, false, "LEGAL-0001", "Divorce-1", "Description-1");
        LegalServiceDto dto = createLegalServiceDto(id, true, "LEGAL-0001", "Divorce-1", "Description-1");

        when(repository.findById(id)).thenReturn(Optional.of(legalService));
        when(repository.save(any(LegalService.class))).thenAnswer(inv -> inv.getArgument(0));
        when(mapper.toDto(any(LegalService.class))).thenReturn(dto);

        //Act
        ApiResponse<LegalServiceResponse> result = service.activate(id);

        //Assert
        assertTrue(result.success());
        assertTrue(result.data().legalServices().getFirst().isActive());

        ArgumentCaptor<LegalService> captor = ArgumentCaptor.forClass(LegalService.class);
        verify(repository).save(captor.capture());
        assertTrue(captor.getValue().getIsActive());
    }

    @Test
    void deActivate_ShouldReturn_NewlyDeActivatedLegalService() {
        //Arrange
        UUID id = UUID.randomUUID();
        LegalService legalService = createLegalService(id, true, "LEGAL-0001", "Divorce-1", "Description-1");
        LegalServiceDto dto = createLegalServiceDto(id, false, "LEGAL-0001", "Divorce-1", "Description-1");

        when(repository.findById(id)).thenReturn(Optional.of(legalService));
        when(repository.save(any(LegalService.class))).thenAnswer(inv -> inv.getArgument(0));
        when(mapper.toDto(any(LegalService.class))).thenReturn(dto);

        //Act
        ApiResponse<LegalServiceResponse> result = service.deactivate(id);

        //Assert
        assertTrue(result.success());
        assertFalse(result.data().legalServices().getFirst().isActive());

        ArgumentCaptor<LegalService> captor = ArgumentCaptor.forClass(LegalService.class);
        verify(repository).save(captor.capture());
        assertFalse(captor.getValue().getIsActive());
    }

    @Test
    void delete_ShouldDeleteLegalService_WhenExists() {
        //Arrange
        UUID id = UUID.randomUUID();
        LegalService legalService = createLegalService(id, true, "LEGAL-0001", "Divorce-1", "Description-1");

        when(repository.findById(id)).thenReturn(Optional.of(legalService));

        //Act
        ApiResponse<Object> result = service.delete(id);

        //Assert
        assertTrue(result.success());
        verify(repository).delete(legalService);
    }
    private LegalService createLegalService(UUID id, boolean isActive, String code, String name, String description) {
        return LegalService.builder()
                .id(id)
                .code(code)
                .name(name)
                .description(description)
                .isActive(isActive)
                .build();
    }

    private LegalServiceDto createLegalServiceDto(UUID id, boolean isActive, String code, String name, String description) {
        return LegalServiceDto.builder()
                .id(id)
                .code(code)
                .name(name)
                .description(description)
                .isActive(isActive)
                .build();
    }
}