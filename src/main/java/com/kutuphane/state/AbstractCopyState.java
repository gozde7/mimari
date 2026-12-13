package com.kutuphane.state;

import com.kutuphane.exception.BusinessException;

/** Varsayılan olarak tüm geçişleri reddeder; alt sınıflar yalnızca izin verilenleri ezer. */
public abstract class AbstractCopyState implements CopyState {

    protected CopyState deny(String action) {
        throw new BusinessException("Kopya \"" + status().getLabel() + "\" durumundayken '" + action + "' işlemi yapılamaz.");
    }

    @Override public CopyState lend() { return deny("ödünç verme"); }
    @Override public CopyState lendToReservationHolder() { return deny("rezervasyon sahibine verme"); }
    @Override public CopyState giveBack() { return deny("iade alma"); }
    @Override public CopyState reserve() { return deny("rezerve etme"); }
    @Override public CopyState cancelReservation() { return deny("rezervasyonu kaldırma"); }
    @Override public CopyState markLost() { return deny("kayıp işaretleme"); }
    @Override public CopyState markDamaged() { return deny("hasarlı işaretleme"); }
    @Override public CopyState restore() { return deny("rafa geri alma"); }
}
