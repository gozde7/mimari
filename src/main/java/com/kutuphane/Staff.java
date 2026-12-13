package com.kirklareli.library.model;

/** Kütüphane personeli: kitap, kopya, üye ve ödünç işlemlerini yönetir. */
public class Staff extends User {
    @Override public Role getRole() { return Role.STAFF; }
    @Override public boolean canManageLibrary() { return true; }
}
