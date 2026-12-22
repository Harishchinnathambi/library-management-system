package com.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.library.model.Book;
import com.library.util.DBConnection;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public void addBook(Book book) {

        String sql = "INSERT INTO books "
                + "(title, author, category, total_copies, available_copies) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, book.getTitle());
            statement.setString(2, book.getAuthor());
            statement.setString(3, book.getCategory());
            statement.setInt(4, book.getTotalCopies());
            statement.setInt(5, book.getAvailableCopies());

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Book added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding book!");
            e.printStackTrace();
        }
    }

    public List<Book> getAllBooks() {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM books";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Book book = new Book();

                book.setBookId(resultSet.getInt("book_id"));
                book.setTitle(resultSet.getString("title"));
                book.setAuthor(resultSet.getString("author"));
                book.setCategory(resultSet.getString("category"));
                book.setTotalCopies(resultSet.getInt("total_copies"));
                book.setAvailableCopies(resultSet.getInt("available_copies"));

                books.add(book);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving books!");
            e.printStackTrace();
        }

        return books;
    }

    public Book getBookById(int bookId) {

        String sql = "SELECT * FROM books WHERE book_id = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, bookId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Book book = new Book();

                    book.setBookId(resultSet.getInt("book_id"));
                    book.setTitle(resultSet.getString("title"));
                    book.setAuthor(resultSet.getString("author"));
                    book.setCategory(resultSet.getString("category"));
                    book.setTotalCopies(resultSet.getInt("total_copies"));
                    book.setAvailableCopies(resultSet.getInt("available_copies"));

                    return book;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching for book!");
            e.printStackTrace();
        }

        return null;
    }

    public void updateBook(Book book) {

        String sql = "UPDATE books SET title = ?, author = ?, category = ?, total_copies = ?, available_copies = ? " +
                "WHERE book_id = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, book.getTitle());
            statement.setString(2, book.getAuthor());
            statement.setString(3, book.getCategory());
            statement.setInt(4, book.getTotalCopies());
            statement.setInt(5, book.getAvailableCopies());
            statement.setInt(6, book.getBookId());

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Book updated successfully!");
            } else {
                System.out.println("Book not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating book!");
            e.printStackTrace();
        }

    }

    public void deleteBook(int bookId) {

        String sql = "DELETE FROM books WHERE book_id = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, bookId);

            int rowsDeleted = statement.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Book deleted successfully!");
            } else {
                System.out.println("Book not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting book!");
            e.printStackTrace();
        }
    }

}
