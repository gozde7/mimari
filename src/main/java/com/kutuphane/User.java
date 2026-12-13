package com.kirklareli.library.model;

/**
 * ABSTRACT CLASS #1: Sistemdeki tüm kullanıcıların ortak özellikleri.
 * Somut alt sınıflar: {@link Member}, {@link Staff}. Rol bazlı yetki kararı alt sınıflarda verilir.
 */
public abstract class User {
    private long id;
    private String username, email, userNo, passwordHash, firstName, lastName, phone;
    private boolean active = true;

    public abstract Role getRole();
    /** Kitap/üye/ödünç yönetimi yapabilir mi? */
    public abstract boolean canManageLibrary();

    public String getFullName() { return firstName + " " + lastName; }

    public long getId() { return id; } public void setId(long id) { this.id = id; }
    public String getUsername() { return username; } public void setUsername(String v) { username = v; }
    public String getEmail() { return email; } public void setEmail(String v) { email = v; }
    public String getUserNo() { return userNo; } public void setUserNo(String v) { userNo = v; }
    public String getPasswordHash() { return passwordHash; } public void setPasswordHash(String v) { passwordHash = v; }
    public String getFirstName() { return firstName; } public void setFirstName(String v) { firstName = v; }
    public String getLastName() { return lastName; } public void setLastName(String v) { lastName = v; }
    public String getPhone() { return phone; } public void setPhone(String v) { phone = v; }
    public boolean isActive() { return active; } public void setActive(boolean v) { active = v; }
}
