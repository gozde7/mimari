package com.kutuphane.model;

/** Sistem ayarları: ödünç limiti, süre, gecikme cezası vb. */
public class AppSettings {
    private final int maxLoans;
    private final int loanDays;
    private final double dailyFine;
    private final String finePolicy;
    private final double maxFine;

    public AppSettings(int maxLoans, int loanDays, double dailyFine, String finePolicy, double maxFine) {
        this.maxLoans = maxLoans;
        this.loanDays = loanDays;
        this.dailyFine = dailyFine;
        this.finePolicy = finePolicy;
        this.maxFine = maxFine;
    }

    public int getMaxLoans() { return maxLoans; }
    public int getLoanDays() { return loanDays; }
    public double getDailyFine() { return dailyFine; }
    public String getFinePolicy() { return finePolicy; }
    public double getMaxFine() { return maxFine; }
}
