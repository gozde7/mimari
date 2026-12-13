package com.kirklareli.library.strategy;

/** Alternatif strateji: Başka bir stratejiyi sarar ve cezayı üst limitle sınırlar. */
public class CappedFineStrategy implements FineStrategy {
    private final FineStrategy base;
    private final double cap;

    public CappedFineStrategy(FineStrategy base, double cap) { this.base = base; this.cap = cap; }

    @Override
    public double calculate(long overdueDays) { return Math.min(cap, base.calculate(overdueDays)); }
}
