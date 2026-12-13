package com.kutuphane.strategy;

/** STRATEGY deseni: Gecikme cezası hesaplama algoritması değiştirilebilir. */
public interface FineStrategy {
    String name();

    double calculate(long overdueDays, double dailyFine, double maxFine);
}
