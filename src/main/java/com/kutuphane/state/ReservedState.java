package com.kutuphane.state;

import com.kutuphane.exception.BusinessException;
import com.kutuphane.model.CopyStatus;

public class ReservedState extends AbstractCopyState {
    @Override public CopyStatus status() { return CopyStatus.RESERVED; }
    @Override public CopyState lend() {
        throw new BusinessException("Bu kopya bir rezervasyon için ayrılmış; yalnızca rezervasyon sahibine verilebilir.");
    }
    @Override public CopyState lendToReservationHolder() { return CopyStates.ON_LOAN; }
    @Override public CopyState cancelReservation() { return CopyStates.AVAILABLE; }
}
