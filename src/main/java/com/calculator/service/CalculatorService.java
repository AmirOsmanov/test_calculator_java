package com.calculator.service;

import com.calculator.dto.CalculationRequest;
import com.calculator.dto.CalculationResponse;

public interface CalculatorService {

    CalculationResponse calculate(CalculationRequest request);

    CalculationResponse sqrt(double value);
}
