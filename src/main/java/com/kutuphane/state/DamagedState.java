package com.kutuphane.state;

import com.kutuphane.model.CopyStatus;

public class DamagedState extends AbstractCopyState {
    @Override public CopyStatus status() { return CopyStatus.DAMAGED; }
    @Override public CopyState restore() { return CopyStates.AVAILABLE; }
    @Override public CopyState markLost() { return CopyStates.LOST; }
}
