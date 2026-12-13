package com.kutuphane.factory;

import com.kutuphane.model.Member;
import com.kutuphane.model.Role;
import com.kutuphane.model.Staff;
import com.kutuphane.model.User;

/**
 * FACTORY deseni: Rol bilgisine göre doğru {@link User} alt sınıfını (Member / Staff) üretir.
 * Nesne oluşturma kararı tek yerde toplanır; veritabanından okuma ve yeni kayıt
 * oluşturma kodu hangi somut sınıfın kullanılacağını bilmek zorunda kalmaz.
 */
public final class UserFactory {
    private UserFactory() { }

    public static User create(Role role) {
        if (role == Role.STAFF) {
            return new Staff();
        }
        return new Member();
    }

    public static User create(Role role, String userNo, String username, String email,
                              String fullName, String phone, String passwordHash) {
        User u = create(role);
        u.setUserNo(userNo);
        u.setUsername(username);
        u.setEmail(email);
        u.setFullName(fullName);
        u.setPhone(phone);
        u.setPasswordHash(passwordHash);
        u.setActive(true);
        return u;
    }
}
