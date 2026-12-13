package com.kutuphane.model;

public enum ReservationStatus {
    WAITING("Sırada bekliyor"),
    READY("Kopya ayrıldı (hazır)"),
    FULFILLED("Tamamlandı"),
    CANCELLED("İptal edildi");

    private final String label;

    ReservationStatus(String label) { this.label = label; }

    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
