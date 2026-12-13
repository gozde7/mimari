package com.kutuphane.db;

import com.kutuphane.dao.BookDao;
import com.kutuphane.dao.CopyDao;
import com.kutuphane.dao.SettingsDao;
import com.kutuphane.dao.UserDao;
import com.kutuphane.factory.UserFactory;
import com.kutuphane.model.Book;
import com.kutuphane.model.CopyStatus;
import com.kutuphane.model.Role;
import com.kutuphane.strategy.FineStrategies;
import com.kutuphane.util.PasswordUtil;

/** İlk çalıştırmada demo kullanıcıları, örnek kitapları ve varsayılan ayarları ekler. */
public final class DataSeeder {
    private DataSeeder() { }

    public static void seedIfEmpty() {
        DatabaseManager.getInstance().runInTransaction(() -> {
            seedSettings();
            UserDao userDao = new UserDao();
            if (userDao.count() == 0) {
                seedUsers(userDao);
            }
            BookDao bookDao = new BookDao();
            if (bookDao.findAll().isEmpty()) {
                seedBooks(bookDao, new CopyDao());
            }
        });
    }

    private static void seedSettings() {
        SettingsDao s = new SettingsDao();
        s.setIfAbsent("max_loans", "3");
        s.setIfAbsent("loan_days", "14");
        s.setIfAbsent("daily_fine", "2.0");
        s.setIfAbsent("fine_policy", FineStrategies.STANDARD);
        s.setIfAbsent("max_fine", "50.0");
    }

    private static void seedUsers(UserDao dao) {
        dao.create(UserFactory.create(Role.STAFF, "P-0001", "personel", "personel@kutuphane.com",
                "Kütüphane Görevlisi", "05320000001", PasswordUtil.hash("personel123")));
        dao.create(UserFactory.create(Role.MEMBER, "U-0001", "uye", "uye@kutuphane.com",
                "Ali Yılmaz", "05320000002", PasswordUtil.hash("uye123")));
        dao.create(UserFactory.create(Role.MEMBER, "U-0002", "ayse", "ayse@kutuphane.com",
                "Ayşe Demir", "05320000003", PasswordUtil.hash("ayse123")));
    }

    private static void seedBooks(BookDao bookDao, CopyDao copyDao) {
        Object[][] data = {
                {"Suç ve Ceza", "Fyodor Dostoyevski", "Örnek Yayınevi", 2019, "Roman", "9786053609001", "Klasik Rus edebiyatı romanı.", "A-1", 3},
                {"Sefiller", "Victor Hugo", "Örnek Yayınevi", 2018, "Roman", "9786053609002", "Fransız edebiyatının başyapıtı.", "A-2", 2},
                {"Küçük Prens", "Antoine de Saint-Exupéry", "Örnek Yayınevi", 2020, "Çocuk/Roman", "9786053609003", "Tek kopyası bulunan örnek kitap (rezervasyon denemesi için).", "A-3", 1},
                {"Simyacı", "Paulo Coelho", "Örnek Yayınevi", 2017, "Roman", "9786053609004", "Kendi kaderini arayan bir çobanın hikâyesi.", "A-4", 2},
                {"Temiz Kod", "Robert C. Martin", "Örnek Yayınevi", 2016, "Bilgisayar", "9786053609005", "Okunabilir ve bakımı kolay kod yazma rehberi.", "B-1", 2},
                {"Tasarım Desenleri", "Erich Gamma", "Örnek Yayınevi", 2012, "Bilgisayar", "9786053609006", "Nesne yönelimli yazılım için yeniden kullanılabilir tasarım desenleri.", "B-2", 2},
                {"Java: Kapsamlı Başvuru Kitabı", "Herbert Schildt", "Örnek Yayınevi", 2020, "Bilgisayar", "9786053609007", "Java programlama dili başvuru kitabı.", "B-3", 1},
                {"Nutuk", "Mustafa Kemal Atatürk", "Örnek Yayınevi", 2015, "Tarih", "9786053609008", "Kurtuluş Savaşı ve Cumhuriyet'in kuruluşu.", "C-1", 2},
                {"Sapiens", "Yuval Noah Harari", "Örnek Yayınevi", 2021, "Tarih", "9786053609009", "İnsan türünün kısa tarihi.", "C-2", 1}
        };
        int barcodeNo = 1001;
        for (Object[] row : data) {
            Book b = new Book();
            b.setTitle((String) row[0]);
            b.setAuthor((String) row[1]);
            b.setPublisher((String) row[2]);
            b.setPublishYear((Integer) row[3]);
            b.setCategory((String) row[4]);
            b.setIsbn((String) row[5]);
            b.setDescription((String) row[6]);
            b.setShelf((String) row[7]);
            long bookId = bookDao.create(b);
            int copies = (Integer) row[8];
            for (int i = 0; i < copies; i++) {
                copyDao.create(bookId, "BC-" + (barcodeNo++), CopyStatus.AVAILABLE);
            }
        }
    }
}
