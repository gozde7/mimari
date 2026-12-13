package com.kirklareli.library.model;

import java.time.LocalDate;

public class Reservation {
    private long id, bookId, memberId;
    private LocalDate createdAt;
    private ReservationStatus status;
    private Long copyId;
    private String bookTitle, memberName, memberNo, barcode;

    public long getId() { return id; } public void setId(long v) { id = v; }
    public long getBookId() { return bookId; } public void setBookId(long v) { bookId = v; }
    public long getMemberId() { return memberId; } public void setMemberId(long v) { memberId = v; }
    public LocalDate getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDate v) { createdAt = v; }
    public ReservationStatus getStatus() { return status; } public void setStatus(ReservationStatus v) { status = v; }
    public Long getCopyId() { return copyId; } public void setCopyId(Long v) { copyId = v; }
    public String getBookTitle() { return bookTitle; } public void setBookTitle(String v) { bookTitle = v; }
    public String getMemberName() { return memberName; } public void setMemberName(String v) { memberName = v; }
    public String getMemberNo() { return memberNo; } public void setMemberNo(String v) { memberNo = v; }
    public String getBarcode() { return barcode; } public void setBarcode(String v) { barcode = v; }
}
