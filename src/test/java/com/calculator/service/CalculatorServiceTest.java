package com.calculator.service;

import com.calculator.dto.CalculationRequest;
import com.calculator.dto.CalculationResponse;
import com.calculator.dto.enums.Operation;
import com.calculator.exception.CalculatorException;
import com.calculator.service.impl.CalculatorServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.*;

class CalculatorServiceTest {

    private CalculatorService service;

    @BeforeEach
    void setUp() {
        service = new CalculatorServiceImpl();
    }

    @ParameterizedTest(name = "{0} {2} {1} = {3}")
    @CsvSource({
            "10.0, 2.0, ADD,      12.0",
            "10.0, 2.0, SUBTRACT,  8.0",
            "10.0, 2.0, MULTIPLY, 20.0",
            "10.0, 2.0, DIVIDE,    5.0",
            "10.0, 3.0, MODULO,    1.0",
            "2.0,  10.0, POWER, 1024.0",
    })
    void calculate_basicOperations(double a, double b, Operation op, double expected) {
        CalculationRequest request = new CalculationRequest();
        request.setA(a);
        request.setB(b);
        request.setOperation(op);

        CalculationResponse response = service.calculate(request);

        assertThat(response.getResult()).isEqualTo(expected);
    }

    @Test
    void calculate_divisionByZero_throwsException() {
        CalculationRequest request = new CalculationRequest();
        request.setA(10.0);
        request.setB(0.0);
        request.setOperation(Operation.DIVIDE);

        assertThatThrownBy(() -> service.calculate(request))
                .isInstanceOf(CalculatorException.class)
                .hasMessageContaining("Division by zero");
    }

    @Test
    void calculate_moduloByZero_throwsException() {
        CalculationRequest request = new CalculationRequest();
        request.setA(10.0);
        request.setB(0.0);
        request.setOperation(Operation.MODULO);

        assertThatThrownBy(() -> service.calculate(request))
                .isInstanceOf(CalculatorException.class)
                .hasMessageContaining("Modulo by zero");
    }

    @Test
    void sqrt_validValue_returnsResult() {
        CalculationResponse response = service.sqrt(25.0);

        assertThat(response.getResult()).isEqualTo(5.0);
        assertThat(response.getExpression()).contains("√25.0");
    }

    @Test
    void sqrt_negativeValue_throwsException() {
        assertThatThrownBy(() -> service.sqrt(-1.0))
                .isInstanceOf(CalculatorException.class)
                .hasMessageContaining("negative");
    }
}
