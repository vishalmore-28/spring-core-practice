package com.NIT.LabTask2.model;

import com.NIT.LabTask2.validation.BeanValidator;

/**
 * Immutable Book bean populated via Spring XML constructor injection.
 */
public class Book {

    private final int bookId;
    private final String bookName;
    private final String author;

    public Book(int bookId, String bookName, String author) {
        this.bookId = BeanValidator.requirePositive(bookId, "bookId");
        this.bookName = BeanValidator.requireNonBlank(bookName, "bookName");
        this.author = BeanValidator.requireNonBlank(author, "author");
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return "Book [bookId=" + bookId + ", bookName=" + bookName + ", author=" + author + "]";
    }
}
