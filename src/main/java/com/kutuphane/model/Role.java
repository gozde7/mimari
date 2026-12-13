package com.kutuphane.model;

public enum Role {
    MEMBER("Üye"), STAFF("Personel");

    private final String label;

    Role(String label) { this.label = label; }

    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
