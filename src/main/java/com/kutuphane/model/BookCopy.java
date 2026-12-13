package com.kutuphane.model;

import com.kutuphane.state.CopyState;
import com.kutuphane.state.CopyStates;

public class BookCopy {
    private long id;
    private long bookId;
    private String barcode;
    private CopyStatus status = CopyStatus.AVAILABLE;
    private String bookTitle;

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getBookId() { return bookId; }
    public void setBookId(long bookId) { this.bookId = bookId; }
    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }
    public CopyStatus getStatus() { return status; }
    public void setStatus(CopyStatus status) { this.status = status; }
    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    /** STATE deseni: kopyanın mevcut durumuna karşılık gelen durum nesnesi. */
    public CopyState getState() {
        return CopyStates.of(status);
    }

    /** Durum geçişini uygular. */
    public void applyState(CopyState next) {
        this.status = next.status();
    }

    @Override
    public String toString() {
        return barcode + " — " + bookTitle + " [" + status.getLabel() + "]";
    }
}
