package com.kirklareli.library.strategy;

import com.kirklareli.library.service.AppSettings;

/** Gecikme günü x sistem ayarındaki günlük ceza. */
public class DailyRateFineStrategy implements FineStrategy {
    @Override
    public double calculate(long overdueDays) {
        if (overdueDays <= 0) return 0;
        return overdueDays * AppSettings.getInstance().getDailyFine();
    }
}
