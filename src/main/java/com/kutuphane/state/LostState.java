package com.kutuphane.state;

import com.kutuphane.model.CopyStatus;

public class LostState extends AbstractCopyState {
    @Override public CopyStatus status() { return CopyStatus.LOST; }
    @Override public CopyState restore() { return CopyStates.AVAILABLE; }
}
