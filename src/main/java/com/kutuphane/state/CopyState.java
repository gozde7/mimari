package com.kutuphane.state;

import com.kutuphane.model.CopyStatus;

/**
 * STATE deseni: Kitap kopyasının durumuna göre davranışını ve geçerli durum geçişlerini tanımlar.
 * Her metot, işlem sonrası kopyanın alacağı yeni durumu döndürür; geçersiz geçişte
 * BusinessException fırlatır.
 */
public interface CopyState {
    CopyStatus status();

    CopyState lend();                    // ödünç ver
    CopyState lendToReservationHolder(); // ayrılmış kopyayı rezervasyon sahibine ver
    CopyState giveBack();                // normal iade
    CopyState reserve();                 // rezervasyon için ayır
    CopyState cancelReservation();       // ayırmayı kaldır
    CopyState markLost();                // kayıp
    CopyState markDamaged();             // hasarlı
    CopyState restore();                 // rafa geri al
}
