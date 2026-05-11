package com.examen.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public class ShippingRequest {

    @NotNull(message = "El peso es obligatorio")
    @DecimalMin(value = "0.1", message = "El peso debe ser mayor a 0")
    private Double weight;

    @NotNull(message = "La distancia es obligatoria")
    @DecimalMin(value = "0.1", message = "La distancia debe ser mayor a 0")
    private Double distanceKm;

    @NotNull(message = "La prioridad es obligatoria")
    private String priority;

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }

    public Double getDistanceKm() { return distanceKm; }
    public void setDistanceKm(Double distanceKm) { this.distanceKm = distanceKm; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
}
