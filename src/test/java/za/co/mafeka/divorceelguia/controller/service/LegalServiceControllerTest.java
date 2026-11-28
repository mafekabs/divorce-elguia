package za.co.mafeka.divorceelguia.controller.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import za.co.mafeka.divorceelguia.common.AbstractContractTest;
import za.co.mafeka.divorceelguia.dto.ApiResponse;
import za.co.mafeka.divorceelguia.dto.service.LegalServiceDto;
import za.co.mafeka.divorceelguia.dto.service.LegalServiceRequest;
import za.co.mafeka.divorceelguia.dto.service.LegalServiceResponse;
import za.co.mafeka.divorceelguia.service.LegalServiceService;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LegalServiceController.class)
class LegalServiceControllerTest extends AbstractContractTest {

    private final String BASE_SUFFIX_URL = "/legal-services";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private LegalServiceService service;

    private UUID id;
    private LegalServiceDto dto;
    private ApiResponse<LegalServiceResponse> successResponse;

    @BeforeEach
    void setUp() {
        id = UUID.randomUUID();
        dto = createLegalServiceDto(id, true, "LEGAL-0001", "Divorce-1", "Description-1");
        LegalServiceResponse responsePayload = LegalServiceResponse.builder()
                .legalServices(List.of(dto))
                .build();
        successResponse = ApiResponse.success("Success", responsePayload);
    }

    @Test
    void create_ShouldReturn201Created() throws Exception {
        LegalServiceRequest request = LegalServiceRequest.builder()
                .service(dto)
                .build();
        when(service.create(any(LegalServiceRequest.class))).thenReturn(successResponse);

        mockMvc.perform(post(path(BASE_SUFFIX_URL))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.legalServices[0].id").value(id.toString()))
                .andExpect(jsonPath("$.data.legalServices[0].code").value("LEGAL-0001"))
                .andExpect(jsonPath("$.data.legalServices[0]['is-active']").value(true));

        verify(service).create(any(LegalServiceRequest.class));
    }

    @Test
    void getById_ShouldReturn200Ok() throws Exception {
        when(service.getById(id)).thenReturn(successResponse);

        mockMvc.perform(get(path(BASE_SUFFIX_URL + "/{id}"), id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.legalServices[0].id").value(id.toString()));

        verify(service).getById(id);
    }

    @Test
    void getByCode_ShouldReturn200Ok() throws Exception {
        String code = "LEGAL-0001";
        when(service.getByCode(code)).thenReturn(successResponse);

        mockMvc.perform(get(path(BASE_SUFFIX_URL + "/code/{code}"), code))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.legalServices[0].code").value(code));

        verify(service).getByCode(code);
    }

    @Test
    void getAll_ShouldReturn200Ok() throws Exception {
        when(service.getAllOrdered()).thenReturn(successResponse);

        mockMvc.perform(get(path(BASE_SUFFIX_URL)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.legalServices.length()").value(1));

        verify(service).getAllOrdered();
    }

    @Test
    void getActive_ShouldReturn200Ok() throws Exception {
        when(service.getAllActiveOrdered()).thenReturn(successResponse);

        mockMvc.perform(get(path(BASE_SUFFIX_URL + "/active")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.legalServices[0]['is-active']").value(true));

        verify(service).getAllActiveOrdered();
    }

    @Test
    void update_ShouldReturn200Ok() throws Exception {
        LegalServiceRequest request = LegalServiceRequest.builder()
                .service(dto)
                .build();
        when(service.update(eq(id), any(LegalServiceRequest.class))).thenReturn(successResponse);

        mockMvc.perform(put(path(BASE_SUFFIX_URL + "/{id}"), id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        verify(service).update(eq(id), any(LegalServiceRequest.class));
    }

    @Test
    void activate_ShouldReturn200Ok() throws Exception {
        when(service.activate(id)).thenReturn(successResponse);

        mockMvc.perform(patch(path(BASE_SUFFIX_URL + "/{id}/activate"), id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.legalServices[0]['is-active']").value(true));

        verify(service).activate(id);
    }

    @Test
    void deactivate_ShouldReturn200Ok() throws Exception {
        LegalServiceDto inactiveDto = createLegalServiceDto(id, false, "LEGAL-0001", "Divorce-1", "Description-1");
        ApiResponse<LegalServiceResponse> inactiveResponse = ApiResponse.success(
                "Success",
                LegalServiceResponse.builder().legalServices(List.of(inactiveDto)).build()
        );
        when(service.deactivate(id)).thenReturn(inactiveResponse);

        mockMvc.perform(patch(path(BASE_SUFFIX_URL + "/{id}/deactivate"), id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.legalServices[0]['is-active']").value(false));

        verify(service).deactivate(id);
    }

    @Test
    void delete_ShouldReturn200Ok() throws Exception {
        ApiResponse<Object> deleteResponse = ApiResponse.success("Deleted", null);
        when(service.delete(id)).thenReturn(deleteResponse);

        mockMvc.perform(delete(path(BASE_SUFFIX_URL + "/{id}"), id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        verify(service).delete(id);
    }

    private LegalServiceDto createLegalServiceDto(UUID id, boolean isActive, String code, String name, String description) {
        return LegalServiceDto.builder()
                .id(id)
                .isActive(isActive)
                .code(code)
                .name(name)
                .description(description)
                .build();
    }
}