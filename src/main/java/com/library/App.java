package com.library;

import java.util.Scanner;
import java.util.List;

import com.library.model.Book;
import com.library.model.User;
import com.library.model.BorrowRecord;

import com.library.service.BookService;
import com.library.service.UserService;
import com.library.service.BorrowService;

public class App {

    // Reusable integer input validation
    public static int getIntInput(Scanner scanner) {

        while (!scanner.hasNextInt()) {

            System.out.println("Invalid input! Please enter a number.");

            scanner.next();
        }

        return scanner.nextInt();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        BookService bookService = new BookService();
        UserService userService = new UserService();
        BorrowService borrowService = new BorrowService();

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Exit");
            System.out.println("7. Register User");
            System.out.println("8. View All Users");
            System.out.println("9. Search User");
            System.out.println("10. Update User");
            System.out.println("11. Delete User");
            System.out.println("12. Borrow Book");
            System.out.println("13. Return Book");
            System.out.println("14. View Borrowing History");

            System.out.print("Enter your choice: ");

            choice = getIntInput(scanner);

            switch (choice) {

                case 1:

                    scanner.nextLine();

                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter category: ");
                    String category = scanner.nextLine();

                    System.out.print("Enter total copies: ");
                    int totalCopies = getIntInput(scanner);

                    System.out.print("Enter available copies: ");
                    int availableCopies = getIntInput(scanner);

                    Book book = new Book(
                            title,
                            author,
                            category,
                            totalCopies,
                            availableCopies);

                    bookService.addBook(book);

                    break;

                case 2:

                    List<Book> books = bookService.getAllBooks();

                    if (books.isEmpty()) {

                        System.out.println("No books found!");

                    } else {

                        System.out.println("\n===== BOOK LIST =====");

                        for (Book b : books) {

                            System.out.println("-------------------------");
                            System.out.println("Book ID: " + b.getBookId());
                            System.out.println("Title: " + b.getTitle());
                            System.out.println("Author: " + b.getAuthor());
                            System.out.println("Category: " + b.getCategory());
                            System.out.println("Total Copies: " + b.getTotalCopies());
                            System.out.println("Available Copies: " + b.getAvailableCopies());
                        }

                        System.out.println("-------------------------");
                    }

                    break;

                case 3:

                    System.out.print("Enter Book ID: ");
                    int bookId = getIntInput(scanner);

                    Book foundBook = bookService.getBookById(bookId);

                    if (foundBook == null) {

                        System.out.println("Book not found!");

                    } else {

                        System.out.println("\n===== BOOK DETAILS =====");

                        System.out.println("Book ID: " + foundBook.getBookId());
                        System.out.println("Title: " + foundBook.getTitle());
                        System.out.println("Author: " + foundBook.getAuthor());
                        System.out.println("Category: " + foundBook.getCategory());
                        System.out.println("Total Copies: " + foundBook.getTotalCopies());
                        System.out.println("Available Copies: " + foundBook.getAvailableCopies());
                    }

                    break;

                case 4:

                    System.out.print("Enter Book ID to update: ");
                    int updateId = getIntInput(scanner);

                    Book bookToUpdate = bookService.getBookById(updateId);

                    if (bookToUpdate == null) {

                        System.out.println("Book not found!");

                    } else {

                        scanner.nextLine();

                        System.out.print("Enter new title: ");
                        bookToUpdate.setTitle(scanner.nextLine());

                        System.out.print("Enter new author: ");
                        bookToUpdate.setAuthor(scanner.nextLine());

                        System.out.print("Enter new category: ");
                        bookToUpdate.setCategory(scanner.nextLine());

                        System.out.print("Enter new total copies: ");
                        bookToUpdate.setTotalCopies(getIntInput(scanner));

                        System.out.print("Enter new available copies: ");
                        bookToUpdate.setAvailableCopies(getIntInput(scanner));

                        bookService.updateBook(bookToUpdate);

                        System.out.println("Book update request completed!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Book ID to delete: ");
                    int deleteId = getIntInput(scanner);

                    Book bookToDelete = bookService.getBookById(deleteId);

                    if (bookToDelete == null) {

                        System.out.println("Book not found!");

                    } else {

                        bookService.deleteBook(deleteId);

                        System.out.println("Book deleted successfully!");
                    }

                    break;

                case 6:

                    System.out.println("Exiting application...");

                    break;

                case 7:

                    scanner.nextLine();

                    System.out.print("Enter user name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter phone number: ");
                    String phone = scanner.nextLine();

                    User user = new User(name, email, phone);

                    userService.addUser(user);

                    break;

                case 8:

                    List<User> users = userService.getAllUsers();

                    if (users.isEmpty()) {

                        System.out.println("No users found!");

                    } else {

                        System.out.println("\n===== REGISTERED USERS =====");

                        for (User u : users) {

                            System.out.println("-------------------------");
                            System.out.println("User ID: " + u.getUserId());
                            System.out.println("Name: " + u.getName());
                            System.out.println("Email: " + u.getEmail());
                            System.out.println("Phone: " + u.getPhone());
                        }

                        System.out.println("-------------------------");
                    }

                    break;

                case 9:

                    System.out.print("Enter User ID: ");
                    int searchUserId = getIntInput(scanner);

                    User foundUser = userService.getUserById(searchUserId);

                    if (foundUser == null) {

                        System.out.println("User not found!");

                    } else {

                        System.out.println("\n===== USER DETAILS =====");

                        System.out.println("User ID: " + foundUser.getUserId());
                        System.out.println("Name: " + foundUser.getName());
                        System.out.println("Email: " + foundUser.getEmail());
                        System.out.println("Phone: " + foundUser.getPhone());
                    }

                    break;

                case 10:

                    System.out.print("Enter User ID to update: ");
                    int updateUserId = getIntInput(scanner);

                    User userToUpdate = userService.getUserById(updateUserId);

                    if (userToUpdate == null) {

                        System.out.println("User not found!");

                    } else {

                        scanner.nextLine();

                        System.out.print("Enter new name: ");
                        userToUpdate.setName(scanner.nextLine());

                        System.out.print("Enter new email: ");
                        userToUpdate.setEmail(scanner.nextLine());

                        System.out.print("Enter new phone: ");
                        userToUpdate.setPhone(scanner.nextLine());

                        userService.updateUser(userToUpdate);
                    }

                    break;

                case 11:

                    System.out.print("Enter User ID to delete: ");
                    int deleteUserId = getIntInput(scanner);

                    User userToDelete = userService.getUserById(deleteUserId);

                    if (userToDelete == null) {

                        System.out.println("User not found!");

                    } else {

                        userService.deleteUser(deleteUserId);

                        System.out.println("User deleted successfully!");
                    }

                    break;

                case 12:

                    System.out.print("Enter Book ID: ");
                    int borrowBookId = getIntInput(scanner);

                    System.out.print("Enter User ID: ");
                    int borrowUserId = getIntInput(scanner);

                    borrowService.borrowBook(borrowBookId, borrowUserId);

                    break;

                case 13:

                    System.out.print("Enter Borrowing Record ID: ");
                    int returnRecordId = getIntInput(scanner);

                    borrowService.returnBook(returnRecordId);

                    break;

                case 14:

                    List<BorrowRecord> records = borrowService.getAllBorrowRecords();

                    if (records.isEmpty()) {

                        System.out.println("No borrowing records found!");

                    } else {

                        System.out.println("\n========== BORROWING HISTORY ==========");

                        for (BorrowRecord record : records) {

                            System.out.println("-----------------------------------");

                            System.out.println("Record ID: " + record.getRecordId());
                            System.out.println("User Name: " + record.getUserName());
                            System.out.println("Book Title: " + record.getBookTitle());
                            System.out.println("Borrow Date: " + record.getBorrowDate());
                            System.out.println("Due Date: " + record.getDueDate());
                            System.out.println("Return Date: " + record.getReturnDate());
                            System.out.println("Status: " + record.getStatus());
                        }

                        System.out.println("-----------------------------------");
                    }

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        scanner.close();
    }
}