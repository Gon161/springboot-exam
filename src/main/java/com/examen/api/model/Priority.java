package com.examen.api.model;

public enum Priority {
    NORMAL(0.0),
    EXPRESS(0.30),
    SAME_DAY(0.50);

    private final double rate;

    Priority(double rate) {
        this.rate = rate;
    }

    public double getRate() {
        return rate;
    }
}
