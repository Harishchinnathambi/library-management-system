
package com.library.service;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import com.library.dao.BookDAO;
import com.library.dao.BorrowDAO;
import com.library.dao.UserDAO;
import com.library.model.Book;
import com.library.model.BorrowRecord;
import com.library.model.User;

public class BorrowService {

    private BookDAO bookDAO = new BookDAO();
    private UserDAO userDAO = new UserDAO();
    private BorrowDAO borrowDAO = new BorrowDAO();

    public void borrowBook(int bookId, int userId) {

        // Step 1: Validate Book ID
        if (bookId <= 0) {
            System.out.println("Invalid Book ID!");
            return;
        }

        // Step 2: Validate User ID
        if (userId <= 0) {
            System.out.println("Invalid User ID!");
            return;
        }

        // Step 3: Check whether book exists
        Book book = bookDAO.getBookById(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        // Step 4: Check whether user exists
        User user = userDAO.getUserById(userId);

        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        // Step 5: Check available copies
        if (book.getAvailableCopies() <= 0) {
            System.out.println("No copies available!");
            return;
        }

        // Step 6: Create BorrowRecord object
        BorrowRecord record = new BorrowRecord();

        record.setBookId(bookId);
        record.setUserId(userId);

        // Step 7: Set borrowing date and due date
        LocalDate today = LocalDate.now();

        record.setBorrowDate(Date.valueOf(today));
        record.setDueDate(Date.valueOf(today.plusDays(7)));

        record.setStatus("BORROWED");

        // Step 8: Send record to DAO
        borrowDAO.borrowBook(record);
    }

    public void returnBook(int recordId) {

        // Step 1: Validate borrowing record ID
        if (recordId <= 0) {
            System.out.println("Invalid borrowing record ID!");
            return;
        }

        // Step 2: Get current return date
        Date returnDate = Date.valueOf(LocalDate.now());

        // Step 3: Call BorrowDAO
        boolean returned = borrowDAO.returnBook(recordId, returnDate);

        if (returned) {
            System.out.println("Return operation completed!");
        }
    }

    public List<BorrowRecord> getAllBorrowRecords() {

        return borrowDAO.getAllBorrowRecords();

    }

}
