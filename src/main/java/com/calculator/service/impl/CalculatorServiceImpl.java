package com.calculator.service.impl;

import com.calculator.dto.CalculationRequest;
import com.calculator.dto.CalculationResponse;
import com.calculator.exception.CalculatorException;
import com.calculator.service.CalculatorService;
import org.springframework.stereotype.Service;

@Service
public class CalculatorServiceImpl implements CalculatorService {

    @Override
    public CalculationResponse calculate(CalculationRequest request) {
        double a = request.getA();
        double b = request.getB();

        double result = switch (request.getOperation()) {
            case ADD      -> a + b;
            case SUBTRACT -> a - b;
            case MULTIPLY -> a * b;
            case DIVIDE   -> {
                if (b == 0) throw new CalculatorException("Division by zero is not allowed");
                yield a / b;
            }
            case MODULO   -> {
                if (b == 0) throw new CalculatorException("Modulo by zero is not allowed");
                yield a % b;
            }
            case POWER    -> Math.pow(a, b);
        };

        String symbol = switch (request.getOperation()) {
            case ADD      -> "+";
            case SUBTRACT -> "-";
            case MULTIPLY -> "×";
            case DIVIDE   -> "÷";
            case MODULO   -> "%";
            case POWER    -> "^";
        };

        return CalculationResponse.builder()
                .result(result)
                .expression("%s %s %s = %s".formatted(a, symbol, b, result))
                .build();
    }

    @Override
    public CalculationResponse sqrt(double value) {
        if (value < 0) throw new CalculatorException("Square root of a negative number is not defined");

        double result = Math.sqrt(value);
        return CalculationResponse.builder()
                .result(result)
                .expression("√%s = %s".formatted(value, result))
                .build();
    }
}
