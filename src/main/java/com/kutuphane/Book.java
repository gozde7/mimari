package com.kirklareli.library.model;

/** Kitap başlığı / katalog kaydı (fiziksel kopyalar BookCopy ile ayrı tutulur). */
public class Book {
    private long id;
    private String title, author, publisher, category, isbn, description, shelf;
    private int publishYear;
    private int totalCopies, loanedCopies, availableCopies;

    public long getId() { return id; } public void setId(long v) { id = v; }
    public String getTitle() { return title; } public void setTitle(String v) { title = v; }
    public String getAuthor() { return author; } public void setAuthor(String v) { author = v; }
    public String getPublisher() { return publisher; } public void setPublisher(String v) { publisher = v; }
    public String getCategory() { return category; } public void setCategory(String v) { category = v; }
    public String getIsbn() { return isbn; } public void setIsbn(String v) { isbn = v; }
    public String getDescription() { return description; } public void setDescription(String v) { description = v; }
    public String getShelf() { return shelf; } public void setShelf(String v) { shelf = v; }
    public int getPublishYear() { return publishYear; } public void setPublishYear(int v) { publishYear = v; }
    public int getTotalCopies() { return totalCopies; } public void setTotalCopies(int v) { totalCopies = v; }
    public int getLoanedCopies() { return loanedCopies; } public void setLoanedCopies(int v) { loanedCopies = v; }
    public int getAvailableCopies() { return availableCopies; } public void setAvailableCopies(int v) { availableCopies = v; }

    @Override public String toString() { return title + " — " + author; }
}
