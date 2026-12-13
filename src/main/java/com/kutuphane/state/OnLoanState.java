package com.kutuphane.state;

import com.kutuphane.exception.BusinessException;
import com.kutuphane.model.CopyStatus;

public class OnLoanState extends AbstractCopyState {
    @Override public CopyStatus status() { return CopyStatus.ON_LOAN; }
    @Override public CopyState lend() {
        throw new BusinessException("Bu kopya zaten ödünçte; başka bir üyeye tekrar ödünç verilemez.");
    }
    @Override public CopyState giveBack() { return CopyStates.AVAILABLE; }
    @Override public CopyState markLost() { return CopyStates.LOST; }
    @Override public CopyState markDamaged() { return CopyStates.DAMAGED; }
}
