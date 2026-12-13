package com.kutuphane.strategy;

public class CappedFineStrategy implements FineStrategy {
    @Override public String name() { return "CAPPED"; }

    @Override
    public double calculate(long overdueDays, double dailyFine, double maxFine) {
        if (overdueDays <= 0) {
            return 0;
        }
        return Math.min(overdueDays * dailyFine, maxFine);
    }
}
