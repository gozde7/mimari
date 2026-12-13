package com.kutuphane.model;

public class Staff extends User {
    @Override public Role getRole() { return Role.STAFF; }
    @Override public String getDisplayTitle() { return "Personel"; }
    @Override public boolean canManageLibrary() { return true; }
    @Override public int getLoanLimit(AppSettings settings) { return 0; }
}
