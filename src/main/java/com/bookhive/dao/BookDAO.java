package com.bookhive.dao;

import com.bookhive.model.Book;
import java.util.List;

/**
 * BookDAO - Interface defining data access operations for Book entity.
 * Follows the DAO design pattern to separate data access from business logic.
 */
public interface BookDAO {

    /** Create a new book record. */
    boolean addBook(Book book);

    /** Retrieve a book by its ID. */
    Book getBookById(int bookId);

    /** Retrieve all books. */
    List<Book> getAllBooks();

    /** Update an existing book record. */
    boolean updateBook(Book book);

    /** Delete a book by its ID. */
    boolean deleteBook(int bookId);

    /** Search books by title or author keyword. */
    List<Book> searchBooks(String keyword);

    /** Retrieve books by category. */
    List<Book> getBooksByCategory(int categoryId);

    /** Get total count of books. */
    int getTotalBookCount();

    /** Get total inventory value (sum of price * stock_qty). */
    double getTotalInventoryValue();
}
