package com.kutuphane.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
    private long id;
    private long copyId;
    private long bookId;
    private long memberId;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fine;
    private String bookTitle;
    private String barcode;
    private String memberName;
    private String memberNo;

    public boolean isReturned() { return returnDate != null; }

    public boolean isOverdue() {
        return returnDate == null && LocalDate.now().isAfter(dueDate);
    }

    public long getOverdueDays() {
        LocalDate end = returnDate != null ? returnDate : LocalDate.now();
        return Math.max(0, ChronoUnit.DAYS.between(dueDate, end));
    }

    public String getStatusText() {
        if (isReturned()) {
            return getOverdueDays() > 0 ? "İade edildi (" + getOverdueDays() + " gün gecikmeli)" : "İade edildi";
        }
        return isOverdue() ? "GECİKMİŞ (" + getOverdueDays() + " gün)" : "Ödünçte";
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getCopyId() { return copyId; }
    public void setCopyId(long copyId) { this.copyId = copyId; }
    public long getBookId() { return bookId; }
    public void setBookId(long bookId) { this.bookId = bookId; }
    public long getMemberId() { return memberId; }
    public void setMemberId(long memberId) { this.memberId = memberId; }
    public LocalDate getLoanDate() { return loanDate; }
    public void setLoanDate(LocalDate loanDate) { this.loanDate = loanDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public double getFine() { return fine; }
    public void setFine(double fine) { this.fine = fine; }
    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }
    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }
    public String getMemberName() { return memberName; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public String getMemberNo() { return memberNo; }
    public void setMemberNo(String memberNo) { this.memberNo = memberNo; }
}
