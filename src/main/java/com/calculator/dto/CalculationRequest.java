package com.calculator.dto;

import com.calculator.dto.enums.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Calculation request")
public class CalculationRequest {

    @NotNull(message = "First operand is required")
    @Schema(description = "First operand", example = "10.5")
    private Double a;

    @NotNull(message = "Second operand is required")
    @Schema(description = "Second operand", example = "2.0")
    private Double b;

    @NotNull(message = "Operation is required")
    @Schema(description = "Operation: ADD, SUBTRACT, MULTIPLY, DIVIDE, MODULO, POWER")
    private Operation operation;
}
