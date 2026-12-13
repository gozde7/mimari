package com.kutuphane.strategy;

public class StandardFineStrategy implements FineStrategy {
    @Override public String name() { return "STANDARD"; }

    @Override
    public double calculate(long overdueDays, double dailyFine, double maxFine) {
        return overdueDays <= 0 ? 0 : overdueDays * dailyFine;
    }
}
