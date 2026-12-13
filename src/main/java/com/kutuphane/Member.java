package com.kirklareli.library.model;

/** Kütüphane üyesi: yalnızca kendi verilerine erişir. */
public class Member extends User {
    @Override public Role getRole() { return Role.MEMBER; }
    @Override public boolean canManageLibrary() { return false; }
}
