package com.kutuphane.model;

public enum ReturnCondition {
    NORMAL("Normal iade"), DAMAGED("Hasarlı iade"), LOST("Kayıp");

    private final String label;

    ReturnCondition(String label) { this.label = label; }

    @Override
    public String toString() { return label; }
}
