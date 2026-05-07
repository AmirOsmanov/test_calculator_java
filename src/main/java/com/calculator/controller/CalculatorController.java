package com.calculator.controller;

import com.calculator.dto.CalculationRequest;
import com.calculator.dto.CalculationResponse;
import com.calculator.dto.ErrorResponse;
import com.calculator.service.CalculatorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/calculator")
@RequiredArgsConstructor
@Validated
@Tag(name = "Calculator", description = "Basic arithmetic and math operations")
public class CalculatorController {

    private final CalculatorService calculatorService;

    @PostMapping("/calculate")
    @Operation(
            summary = "Perform a calculation",
            description = "Supports ADD, SUBTRACT, MULTIPLY, DIVIDE, MODULO, POWER",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Success"),
                    @ApiResponse(responseCode = "400", description = "Invalid input",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    public ResponseEntity<CalculationResponse> calculate(@Valid @RequestBody CalculationRequest request) {
        return ResponseEntity.ok(calculatorService.calculate(request));
    }

    @GetMapping("/sqrt")
    @Operation(
            summary = "Square root",
            description = "Calculates the square root of the given value",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Success"),
                    @ApiResponse(responseCode = "400", description = "Negative number",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    public ResponseEntity<CalculationResponse> sqrt(
            @RequestParam @NotNull(message = "Value is required") Double value) {
        return ResponseEntity.ok(calculatorService.sqrt(value));
    }
}
