package com.kirklareli.library.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
    private long id, copyId, bookId, memberId;
    private LocalDate loanDate, dueDate, returnDate;
    private double fineAmount;
    private String bookTitle, barcode, memberName, memberNo;

    public boolean isActive() { return returnDate == null; }
    public boolean isOverdue() { return isActive() && LocalDate.now().isAfter(dueDate); }

    /** Gecikme gün sayısı (iade edilmişse iade tarihine, değilse bugüne göre). */
    public long getOverdueDays() {
        LocalDate end = returnDate != null ? returnDate : LocalDate.now();
        return Math.max(0, ChronoUnit.DAYS.between(dueDate, end));
    }

    public long getId() { return id; } public void setId(long v) { id = v; }
    public long getCopyId() { return copyId; } public void setCopyId(long v) { copyId = v; }
    public long getBookId() { return bookId; } public void setBookId(long v) { bookId = v; }
    public long getMemberId() { return memberId; } public void setMemberId(long v) { memberId = v; }
    public LocalDate getLoanDate() { return loanDate; } public void setLoanDate(LocalDate v) { loanDate = v; }
    public LocalDate getDueDate() { return dueDate; } public void setDueDate(LocalDate v) { dueDate = v; }
    public LocalDate getReturnDate() { return returnDate; } public void setReturnDate(LocalDate v) { returnDate = v; }
    public double getFineAmount() { return fineAmount; } public void setFineAmount(double v) { fineAmount = v; }
    public String getBookTitle() { return bookTitle; } public void setBookTitle(String v) { bookTitle = v; }
    public String getBarcode() { return barcode; } public void setBarcode(String v) { barcode = v; }
    public String getMemberName() { return memberName; } public void setMemberName(String v) { memberName = v; }
    public String getMemberNo() { return memberNo; } public void setMemberNo(String v) { memberNo = v; }
}
