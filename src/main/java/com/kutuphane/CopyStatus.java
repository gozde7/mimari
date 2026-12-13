package com.kirklareli.library.model;

public enum CopyStatus {
    AVAILABLE("Rafta/Mevcut"), LOANED("Ödünçte"), RESERVED("Rezervasyon için ayrılmış"),
    LOST("Kayıp"), DAMAGED("Hasarlı");

    private final String label;
    CopyStatus(String label) { this.label = label; }
    @Override public String toString() { return label; }
}
