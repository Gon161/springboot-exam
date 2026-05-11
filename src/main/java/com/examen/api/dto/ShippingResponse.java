package com.examen.api.dto;

public class ShippingResponse {

    private Double baseCost;
    private Double priorityFee;
    private Double totalCost;

    public ShippingResponse(Double baseCost, Double priorityFee, Double totalCost) {
        this.baseCost = baseCost;
        this.priorityFee = priorityFee;
        this.totalCost = totalCost;
    }

    public Double getBaseCost() { return baseCost; }
    public Double getPriorityFee() { return priorityFee; }
    public Double getTotalCost() { return totalCost; }
}
