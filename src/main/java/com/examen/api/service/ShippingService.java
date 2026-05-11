package com.examen.api.service;

import com.examen.api.dto.ShippingRequest;
import com.examen.api.dto.ShippingResponse;
import com.examen.api.exception.InvalidPriorityException;
import com.examen.api.model.Priority;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public ShippingResponse calculate(ShippingRequest request) {
        Priority priority = parsePriority(request.getPriority());

        double weightCost = calculateWeightCost(request.getWeight());
        double distanceCost = calculateDistanceCost(request.getDistanceKm());

        double baseCost = weightCost + distanceCost;
        double priorityFee = baseCost * priority.getRate();
        double totalCost = baseCost + priorityFee;

        return new ShippingResponse(baseCost, priorityFee, totalCost);
    }

    private Priority parsePriority(String value) {
        try {
            return Priority.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidPriorityException("Prioridad inválida: '" + value + "'. Valores aceptados: NORMAL, EXPRESS, SAME_DAY");
        }
    }

    private double calculateWeightCost(double weight) {
        if (weight <= 5) return 50;
        if (weight <= 10) return 100;
        return 200;
    }

    private double calculateDistanceCost(double distanceKm) {
        if (distanceKm <= 50) return 20;
        if (distanceKm <= 200) return 50;
        return 100;
    }
}
