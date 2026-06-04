package com.tecsup.petclinic.webs;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Grupo 5 — VetSpecialtyController Integration Tests
 * Integrante A
 *
 * Tests:
 *   - testAssignSpecialtyToVet   → POST /vet-specialties        → 201 Created
 *   - testRemoveSpecialtyFromVet → DELETE /vet-specialties/{v}/{s} → 200 OK
 *   - testAssignDuplicate_ShouldFail → duplicate POST           → 409 Conflict
 */
@AutoConfigureMockMvc
@SpringBootTest
@Slf4j
public class VetSpecialtyControllerTest {

    // Vet 1 (James Carter) has NO specialties in seed data → safe to assign/remove
    private static final int VET_ID    = 1;
    private static final int SPEC_ID   = 3;   // dentistry

    // Vet 2 (Helen Leary) already has specialty 1 (radiology) in seed data → duplicate test
    private static final int DUP_VET_ID  = 2;
    private static final int DUP_SPEC_ID = 1;

    @Autowired
    private MockMvc mockMvc;

    // ------------------------------------------------------------------ //
    //  POST /vet-specialties  →  201 Created
    // ------------------------------------------------------------------ //
    @Test
    public void testAssignSpecialtyToVet() throws Exception {

        String body = "{ \"vetId\": " + VET_ID + ", \"specId\": " + SPEC_ID + " }";

        mockMvc.perform(post("/vet-specialties")
                        .content(body)
                        .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isCreated());

        // Cleanup: remove so the test is idempotent
        mockMvc.perform(delete("/vet-specialties/" + VET_ID + "/" + SPEC_ID))
                .andExpect(status().isOk());
    }

    // ------------------------------------------------------------------ //
    //  DELETE /vet-specialties/{vetId}/{specId}  →  200 OK
    // ------------------------------------------------------------------ //
    @Test
    public void testRemoveSpecialtyFromVet() throws Exception {

        // First assign, then remove
        String body = "{ \"vetId\": " + VET_ID + ", \"specId\": " + SPEC_ID + " }";

        mockMvc.perform(post("/vet-specialties")
                        .content(body)
                        .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated());

        mockMvc.perform(delete("/vet-specialties/" + VET_ID + "/" + SPEC_ID))
                .andDo(print())
                .andExpect(status().isOk());
    }

    // ------------------------------------------------------------------ //
    //  Duplicate assignment  →  409 Conflict
    // ------------------------------------------------------------------ //
    @Test
    public void testAssignDuplicate_ShouldFail() throws Exception {

        // Vet 2 already has specialty 1 from seed data → should return 409
        String body = "{ \"vetId\": " + DUP_VET_ID + ", \"specId\": " + DUP_SPEC_ID + " }";

        mockMvc.perform(post("/vet-specialties")
                        .content(body)
                        .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isConflict());
    }
}
