package com.kirklareli.library.model;

public enum ReservationStatus {
    WAITING("Sırada"), READY("Hazır"), FULFILLED("Tamamlandı"), CANCELLED("İptal edildi");

    private final String label;
    ReservationStatus(String label) { this.label = label; }
    public boolean isOpen() { return this == WAITING || this == READY; }
    @Override public String toString() { return label; }
}
