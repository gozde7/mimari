package com.kutuphane.model;

public class Member extends User {
    @Override public Role getRole() { return Role.MEMBER; }
    @Override public String getDisplayTitle() { return "Üye"; }
    @Override public boolean canManageLibrary() { return false; }
    @Override public int getLoanLimit(AppSettings settings) { return settings.getMaxLoans(); }
}
