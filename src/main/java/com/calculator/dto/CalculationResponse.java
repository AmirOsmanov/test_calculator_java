package com.calculator.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Calculation response")
public class CalculationResponse {

    @Schema(description = "Result of the calculation", example = "12.5")
    private Double result;

    @Schema(description = "Human-readable expression", example = "10.5 + 2.0 = 12.5")
    private String expression;
}
