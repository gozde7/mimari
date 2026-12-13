package com.kutuphane.model;

/**
 * ABSTRACT CLASS: Sistemdeki tüm kullanıcıların ortak özelliklerini tanımlar.
 * Somut alt sınıflar: {@link Member} (Üye) ve {@link Staff} (Personel).
 */
public abstract class User {
    private long id;
    private String userNo;
    private String username;
    private String email;
    private String passwordHash;
    private String fullName;
    private String phone;
    private boolean active = true;

    public abstract Role getRole();

    public abstract String getDisplayTitle();

    /** Kitap/üye/ödünç yönetimi yetkisi var mı? */
    public abstract boolean canManageLibrary();

    /** Aynı anda ödünç alınabilecek en fazla kitap sayısı (role göre değişir). */
    public abstract int getLoanLimit(AppSettings settings);

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getUserNo() { return userNo; }
    public void setUserNo(String userNo) { this.userNo = userNo; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return fullName + " (" + userNo + ")";
    }
}
