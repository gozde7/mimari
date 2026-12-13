package com.kirklareli.library.strategy;

/** STRATEGY deseni: Gecikme cezası hesaplama algoritması değiştirilebilir. */
public interface FineStrategy {
    double calculate(long overdueDays);
}
