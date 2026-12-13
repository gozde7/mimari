package com.kutuphane.exception;

/** Veritabanı hatalarını sarmalar (unchecked). */
public class DataAccessException extends RuntimeException {
    public DataAccessException(Throwable cause) {
        super(cause.getMessage(), cause);
    }
}
