package VjezbaSpring2.vjezba2.controllerTest;

import VjezbaSpring2.vjezba2.controller.AuthController;
import VjezbaSpring2.vjezba2.controller.HardwareController;
import VjezbaSpring2.vjezba2.domain.Hardware;
import VjezbaSpring2.vjezba2.domain.HardwareType;
import VjezbaSpring2.vjezba2.dto.AuthRequestDTO;
import VjezbaSpring2.vjezba2.dto.HardwareDTO;
import VjezbaSpring2.vjezba2.dto.JwtResponseDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class HardwareControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private AuthController authController;

    @Autowired
    private HardwareController hardwareController;

    private String jwtToken;

    private Long createdId;

    @BeforeEach
    void setUp() throws Exception {

        AuthRequestDTO auth = new AuthRequestDTO();
        auth.setUsername("admin");
        auth.setPassword("password");

        MvcResult result = mockMvc.perform(
                        post("/auth/api/user/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(auth))
                )
                .andExpect(status().isOk())
                .andReturn();

        JwtResponseDTO jwtResponse = authController.authenticateAndGetToken(auth);
        jwtToken = jwtResponse.getAccessToken();

        String json = result.getResponse().getContentAsString();
        JwtResponseDTO response = objectMapper.readValue(json, JwtResponseDTO.class);

        jwtToken = response.getAccessToken();
        assertNotNull(jwtToken);
    }

    // 1. GET ALL
    @Test
    void testGetAll() throws Exception {

        MvcResult result = mockMvc.perform(
                        get("/hardware")
                                .header("Authorization", "Bearer " + jwtToken).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();

        JsonNode node = objectMapper.readTree(result.getResponse().getContentAsString());

        assertTrue(node.isArray());
        assertTrue(node.size() > 0);
        assertNotNull(node.get(0).get("sifra").asText());
    }

    // 2. GET BY CODE
    @Test
    void testGetByCode() throws Exception {

        String sifra = "CPU001"; // mora postojati u bazi

        MvcResult result = mockMvc.perform(
                        get("/hardware/sifra/" + sifra)
                                .header("Authorization", "Bearer " + jwtToken)
                )
                .andExpect(status().isOk())
                .andReturn();

        JsonNode node = objectMapper.readTree(result.getResponse().getContentAsString());

        assertEquals(sifra, node.get("sifra").asText());
    }

    // 3. CREATE
    @Test
    void testSaveHardware() throws Exception {

        Hardware hardware = new Hardware(
                1L,
                "TEST-999",
                "Test Processor",
                new BigDecimal("199.99"),
                5,
                new HardwareType(1L, "CPU")
        );

        MvcResult result = mockMvc.perform(
                        post("/hardware")
                                .header("Authorization", "Bearer " + jwtToken)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(hardware))
                )
                .andExpect(status().isOk())
                .andReturn();

        JsonNode node = objectMapper.readTree(result.getResponse().getContentAsString());

        assertEquals("TEST-999", node.get("sifra").asText());

        createdId = node.get("id").asLong();
        assertTrue(createdId > 0);
    }

    // 4. UPDATE
    @Test
    void testUpdateHardware() throws Exception {

        testSaveHardware();

        Hardware updated = new Hardware(
                null,
                "TEST-999",
                "Updated CPU",
                new BigDecimal("299.99"),
                10,
                new HardwareType(1L, "CPU")
        );

        MvcResult result = mockMvc.perform(
                        put("/hardware/" + createdId)
                                .header("Authorization", "Bearer " + jwtToken)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(updated))
                )
                .andExpect(status().isOk())
                .andReturn();

        JsonNode node = objectMapper.readTree(result.getResponse().getContentAsString());

        assertEquals("Updated CPU", node.get("naziv").asText());
        assertEquals(10, node.get("kolicina").asInt());
    }

    // 5. DELETE
//    @Test
//    void testDeleteHardware() throws Exception {
//
//        testSaveHardware();
//
//        mockMvc.perform(
//                        delete("/hardware/" + createdId)
//                                .header("Authorization", "Bearer " + jwtToken)
//                )
//                .andExpect(status().isOk());
//
//        mockMvc.perform(
//                        get("/hardware/id/" + createdId)
//                                .header("Authorization", "Bearer " + jwtToken)
//                )
//                .andExpect(status().isNotFound());
//    }
}