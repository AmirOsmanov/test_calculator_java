package com.calculator.controller;

import com.calculator.dto.enums.Operation;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.calculator.dto.CalculationRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class CalculatorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void calculate_add_returnsCorrectResult() throws Exception {
        CalculationRequest request = new CalculationRequest();
        request.setA(5.0);
        request.setB(3.0);
        request.setOperation(Operation.ADD);

        mockMvc.perform(post("/api/v1/calculator/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(8.0))
                .andExpect(jsonPath("$.expression").exists());
    }

    @Test
    void calculate_divideByZero_returnsBadRequest() throws Exception {
        CalculationRequest request = new CalculationRequest();
        request.setA(10.0);
        request.setB(0.0);
        request.setOperation(Operation.DIVIDE);

        mockMvc.perform(post("/api/v1/calculator/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Division by zero is not allowed"));
    }

    @Test
    void calculate_missingField_returnsBadRequest() throws Exception {
        String body = """
                {"a": 5.0, "operation": "ADD"}
                """;

        mockMvc.perform(post("/api/v1/calculator/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors").isArray());
    }

    @Test
    void sqrt_validValue_returnsResult() throws Exception {
        mockMvc.perform(get("/api/v1/calculator/sqrt")
                        .param("value", "16"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(4.0));
    }

    @Test
    void sqrt_negativeValue_returnsBadRequest() throws Exception {
        mockMvc.perform(get("/api/v1/calculator/sqrt")
                        .param("value", "-9"))
                .andExpect(status().isBadRequest());
    }
}
