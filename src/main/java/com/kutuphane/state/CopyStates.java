package com.kutuphane.state;

import com.kutuphane.model.CopyStatus;

/** Durum nesnelerinin paylaşılan örneklerini tutar (durum nesneleri veri taşımaz). */
public final class CopyStates {
    public static final CopyState AVAILABLE = new AvailableState();
    public static final CopyState ON_LOAN = new OnLoanState();
    public static final CopyState RESERVED = new ReservedState();
    public static final CopyState LOST = new LostState();
    public static final CopyState DAMAGED = new DamagedState();

    private CopyStates() { }

    public static CopyState of(CopyStatus status) {
        switch (status) {
            case ON_LOAN: return ON_LOAN;
            case RESERVED: return RESERVED;
            case LOST: return LOST;
            case DAMAGED: return DAMAGED;
            default: return AVAILABLE;
        }
    }
}
