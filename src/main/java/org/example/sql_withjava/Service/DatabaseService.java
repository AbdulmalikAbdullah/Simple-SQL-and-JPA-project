package org.example.sql_withjava.Service;

import org.example.sql_withjava.BookRepository;
import org.example.sql_withjava.Model.Book;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DatabaseService {

    private final DataSource dataSource;
    private final BookRepository bookRepository;

    public DatabaseService(DataSource dataSource, BookRepository bookRepository) {
        this.dataSource = dataSource;
        this.bookRepository = bookRepository;
    }

    public List<String> listDatabases() {
        List<String> databases = new ArrayList<>();

        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SHOW db")) {

            while (resultSet.next()) {
                databases.add(resultSet.getString(1));
            }

            return databases;
        } catch (Exception e) {
            throw new IllegalStateException("Error retrieving databases", e);
        }
    }

    public List<String> listTables(String databaseName) {
        List<String> tables = new ArrayList<>();

        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute("USE " + databaseName);

            try (ResultSet resultSet = statement.executeQuery("SHOW TABLES")) {
                while (resultSet.next()) {
                    tables.add(resultSet.getString(1));
                }
            }

            return tables;
        } catch (Exception e) {
            throw new IllegalStateException("Error retrieving tables for database: " + databaseName, e);
        }
    }

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book updateBook(Long id, Book bookDetails) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id: " + id));

        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setPrice(bookDetails.getPrice());

        return bookRepository.save(book);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}
