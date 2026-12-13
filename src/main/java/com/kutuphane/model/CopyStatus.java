package com.kutuphane.model;

public enum CopyStatus {
    AVAILABLE("Raf/Mevcut"),
    ON_LOAN("Ödünçte"),
    RESERVED("Rezervasyon için ayrılmış"),
    LOST("Kayıp"),
    DAMAGED("Hasarlı");

    private final String label;

    CopyStatus(String label) { this.label = label; }

    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
