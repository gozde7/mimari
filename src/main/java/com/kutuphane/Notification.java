package com.kirklareli.library.model;

import java.time.LocalDateTime;

public class Notification {
    private long id, userId;
    private String message;
    private LocalDateTime createdAt;

    public long getId() { return id; } public void setId(long v) { id = v; }
    public long getUserId() { return userId; } public void setUserId(long v) { userId = v; }
    public String getMessage() { return message; } public void setMessage(String v) { message = v; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime v) { createdAt = v; }
}
