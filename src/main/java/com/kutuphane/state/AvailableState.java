package com.kutuphane.state;

import com.kutuphane.exception.BusinessException;
import com.kutuphane.model.CopyStatus;

public class AvailableState extends AbstractCopyState {
    @Override public CopyStatus status() { return CopyStatus.AVAILABLE; }
    @Override public CopyState lend() { return CopyStates.ON_LOAN; }
    @Override public CopyState reserve() { return CopyStates.RESERVED; }
    @Override public CopyState markLost() { return CopyStates.LOST; }
    @Override public CopyState markDamaged() { return CopyStates.DAMAGED; }
    @Override public CopyState restore() { throw new BusinessException("Kopya zaten rafta (Mevcut) durumda."); }
}
