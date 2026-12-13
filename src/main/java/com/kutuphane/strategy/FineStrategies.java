package com.kutuphane.strategy;

public final class FineStrategies {
    public static final String STANDARD = "STANDARD";
    public static final String CAPPED = "CAPPED";

    private FineStrategies() { }

    public static FineStrategy of(String policy) {
        if (CAPPED.equals(policy)) {
            return new CappedFineStrategy();
        }
        return new StandardFineStrategy();
    }
}
