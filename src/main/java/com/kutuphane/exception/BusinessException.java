package com.kutuphane.exception;

/** İş kuralı ihlallerinde fırlatılır; mesaj doğrudan kullanıcıya gösterilir. */
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
