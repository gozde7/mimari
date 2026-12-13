package com.kutuphane.model;

public enum SearchField {
    ALL("Tümü"), TITLE("Kitap Adı"), AUTHOR("Yazar"), ISBN("ISBN"), CATEGORY("Kategori/Tür");

    private final String label;

    SearchField(String label) { this.label = label; }

    @Override
    public String toString() { return label; }
}
