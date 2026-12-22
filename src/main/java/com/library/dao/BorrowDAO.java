
package com.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.library.model.BorrowRecord;
import com.library.util.DBConnection;

import java.util.ArrayList;
import java.util.List;

public class BorrowDAO {

    public boolean borrowBook(BorrowRecord record) {

        String updateBookSQL = "UPDATE books SET available_copies = available_copies - 1 " +
                "WHERE book_id = ? AND available_copies > 0";

        String insertRecordSQL = "INSERT INTO borrow_records " +
                "(book_id, user_id, borrow_date, due_date, status) " +
                "VALUES (?, ?, ?, ?, 'BORROWED')";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            // Start transaction
            connection.setAutoCommit(false);

            try {

                // Step 1: Reduce available book copies
                try (PreparedStatement updateStatement = connection.prepareStatement(updateBookSQL)) {

                    updateStatement.setInt(1, record.getBookId());

                    int rowsUpdated = updateStatement.executeUpdate();

                    if (rowsUpdated == 0) {
                        connection.rollback();
                        System.out.println("Book not found or no copies available!");
                        return false;
                    }
                }

                // Step 2: Insert borrowing record
                try (PreparedStatement insertStatement = connection.prepareStatement(insertRecordSQL)) {

                    insertStatement.setInt(1, record.getBookId());
                    insertStatement.setInt(2, record.getUserId());
                    insertStatement.setDate(3, record.getBorrowDate());
                    insertStatement.setDate(4, record.getDueDate());

                    insertStatement.executeUpdate();
                }

                // Both operations succeeded
                connection.commit();

                System.out.println("Book borrowed successfully!");
                return true;

            } catch (SQLException e) {

                // Undo changes if anything fails
                connection.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println("Error borrowing book!");
            e.printStackTrace();
            return false;
        }
    }

    public boolean returnBook(int recordId, java.sql.Date returnDate) {

        String findRecordSQL = "SELECT book_id FROM borrow_records " +
                "WHERE record_id = ? AND status = 'BORROWED' " +
                "AND return_date IS NULL";

        String updateRecordSQL = "UPDATE borrow_records SET status = 'RETURNED', " +
                "return_date = ? WHERE record_id = ? " +
                "AND status = 'BORROWED' AND return_date IS NULL";

        String updateBookSQL = "UPDATE books SET available_copies = available_copies + 1 " +
                "WHERE book_id = ?";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            connection.setAutoCommit(false);

            try {

                int bookId;

                // Step 1: Find the borrowing record
                try (PreparedStatement findStatement = connection.prepareStatement(findRecordSQL)) {

                    findStatement.setInt(1, recordId);

                    try (java.sql.ResultSet resultSet = findStatement.executeQuery()) {

                        if (!resultSet.next()) {
                            connection.rollback();
                            System.out.println(
                                    "Borrowing record not found or book already returned!");
                            return false;
                        }

                        bookId = resultSet.getInt("book_id");
                    }
                }

                // Step 2: Update borrowing record
                try (PreparedStatement updateRecordStatement = connection.prepareStatement(updateRecordSQL)) {

                    updateRecordStatement.setDate(1, returnDate);
                    updateRecordStatement.setInt(2, recordId);

                    int rowsUpdated = updateRecordStatement.executeUpdate();

                    if (rowsUpdated == 0) {
                        connection.rollback();
                        System.out.println("Book already returned or record not found!");
                        return false;
                    }
                }

                // Step 3: Increase available copies
                try (PreparedStatement updateBookStatement = connection.prepareStatement(updateBookSQL)) {

                    updateBookStatement.setInt(1, bookId);

                    int rowsUpdated = updateBookStatement.executeUpdate();

                    if (rowsUpdated == 0) {
                        connection.rollback();
                        System.out.println("Could not update book availability!");
                        return false;
                    }
                }

                // Step 4: Save both operations
                connection.commit();

                System.out.println("Book returned successfully!");
                return true;

            } catch (SQLException e) {

                connection.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println("Error returning book!");
            e.printStackTrace();
            return false;
        }
    }

    public List<BorrowRecord> getAllBorrowRecords() {

        List<BorrowRecord> records = new ArrayList<>();

        String sql = "SELECT br.*, b.title, u.name " +
                "FROM borrow_records br " +
                "INNER JOIN books b ON br.book_id = b.book_id " +
                "INNER JOIN users u ON br.user_id = u.user_id";

        Connection connection = DBConnection.getConnection();

        if (connection == null) {
            return records;
        }

        try (connection;
                PreparedStatement statement = connection.prepareStatement(sql);
                java.sql.ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                BorrowRecord record = new BorrowRecord();

                record.setRecordId(resultSet.getInt("record_id"));
                record.setBookId(resultSet.getInt("book_id"));
                record.setUserId(resultSet.getInt("user_id"));
                record.setBorrowDate(resultSet.getDate("borrow_date"));
                record.setDueDate(resultSet.getDate("due_date"));
                record.setReturnDate(resultSet.getDate("return_date"));
                record.setStatus(resultSet.getString("status"));
                record.setBookTitle(resultSet.getString("title"));
                record.setUserName(resultSet.getString("name"));

                records.add(record);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving borrowing history!");
            e.printStackTrace();
        }

        return records;
    }

}
