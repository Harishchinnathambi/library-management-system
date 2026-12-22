package com.library.service;

import java.util.List;

import com.library.dao.BookDAO;
import com.library.model.Book;

public class BookService {

    private BookDAO bookDAO = new BookDAO();

    public void addBook(Book book) {

        // Validate book object
        if (book == null) {
            System.out.println("Book cannot be null!");
            return;
        }

        // Validate title
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            System.out.println("Book title is required!");
            return;
        }

        // Validate author
        if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            System.out.println("Author is required!");
            return;
        }

        // Validate total copies
        if (book.getTotalCopies() <= 0) {
            System.out.println("Total copies must be greater than zero!");
            return;
        }

        // Validate available copies
        if (book.getAvailableCopies() < 0 ||
                book.getAvailableCopies() > book.getTotalCopies()) {

            System.out.println("Invalid available copies!");
            return;
        }

        // If validation succeeds, call DAO
        bookDAO.addBook(book);
    }

    public List<Book> getAllBooks() {
        return bookDAO.getAllBooks();
    }

    public Book getBookById(int bookId) {

        if (bookId <= 0) {
            System.out.println("Invalid book ID!");
            return null;
        }

        return bookDAO.getBookById(bookId);
    }

    public void updateBook(Book book) {

        if (book == null) {
            System.out.println("Book cannot be null!");
            return;
        }

        if (book.getBookId() <= 0) {
            System.out.println("Invalid book ID!");
            return;
        }

        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            System.out.println("Book title is required!");
            return;
        }

        if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            System.out.println("Author is required!");
            return;
        }

        if (book.getTotalCopies() <= 0 ||
                book.getAvailableCopies() < 0 ||
                book.getAvailableCopies() > book.getTotalCopies()) {

            System.out.println("Invalid copy details!");
            return;
        }

        bookDAO.updateBook(book);
    }

    public void deleteBook(int bookId) {

        if (bookId <= 0) {
            System.out.println("Invalid book ID!");
            return;
        }

        bookDAO.deleteBook(bookId);
    }

}