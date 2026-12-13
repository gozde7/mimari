package com.kirklareli.library.model;

import com.kirklareli.library.state.AvailableState;
import com.kirklareli.library.state.CopyState;
import com.kirklareli.library.state.CopyStateFactory;

/**
 * Fiziksel kitap kopyası. Davranışı (ödünç verilebilir mi, iade alınabilir mi...) mevcut
 * {@link CopyState} nesnesine devredilir (STATE deseni - bağlam sınıfı / Context).
 */
public class BookCopy {
    private long id, bookId;
    private String barcode, bookTitle;
    private CopyState state = new AvailableState();

    public CopyStatus getStatus() { return state.status(); }
    public void setStatus(CopyStatus status) { this.state = CopyStateFactory.of(status); }
    public CopyState getState() { return state; }
    public void setState(CopyState state) { this.state = state; }

    // Davranışlar state nesnesine devredilir; geçersiz geçişlerde BusinessException fırlatılır.
    public void loan() { state.loan(this); }
    public void returnCopy() { state.returnCopy(this); }
    public void reserve() { state.reserve(this); }
    public void cancelReservation() { state.cancelReservation(this); }
    public void markLost() { state.markLost(this); }
    public void markDamaged() { state.markDamaged(this); }
    public void restore() { state.restore(this); }

    public long getId() { return id; } public void setId(long v) { id = v; }
    public long getBookId() { return bookId; } public void setBookId(long v) { bookId = v; }
    public String getBarcode() { return barcode; } public void setBarcode(String v) { barcode = v; }
    public String getBookTitle() { return bookTitle; } public void setBookTitle(String v) { bookTitle = v; }
}
