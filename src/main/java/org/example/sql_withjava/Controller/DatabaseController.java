package org.example.sql_withjava.Controller;


import jakarta.validation.Valid;
import org.example.sql_withjava.Model.Book;
import org.example.sql_withjava.Service.DatabaseService;
import org.example.sql_withjava.Validator.BookValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class DatabaseController {

    @Autowired
    private DatabaseService databaseService;

    private final BookValidator bookValidator = new BookValidator();

    @GetMapping("/databases")
    public List<String> getDatabases() {
        return databaseService.listDatabases();
    }

    @GetMapping("/databases/{dbName}/tables")
    public List<String> getTables(@PathVariable String dbName) {
        return databaseService.listTables(dbName);
    }

    // Create a new book

//    @PostMapping("/addBook")
//    public ResponseEntity<Book> createBook(@RequestBody Book book) {
//        Book savedBook = databaseService.saveBook(book);
//        return ResponseEntity.ok(savedBook);
//    }

    @PostMapping("/addBook")
    public String addBook(@Valid @RequestBody Book book, BindingResult result) {
        bookValidator.validate(book, result);

        if (result.hasErrors()) {
            return result.getAllErrors().toString();
        }

        databaseService.saveBook(book);
        return "Book saved successfully: " + book.getTitle();
    }

    // Get all books
    @GetMapping("/getBooks")
    public List<Book> getAllBooks() {
        return databaseService.getAllBooks();
    }

    // Get a book by ID
    @GetMapping("/getBook/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Optional<Book> book = databaseService.getBookById(id);
        return book.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update a book
    @PutMapping("/updateBook/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book bookDetails) {
        Book updatedBook = databaseService.updateBook(id, bookDetails);
        return ResponseEntity.ok(updatedBook);
    }

    // Delete a book
    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        databaseService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/createBookResponse")
    public ResponseEntity<ApiResponse<Book>> createBookResponse(@RequestBody Book book) {
        Book savedBook = databaseService.saveBook(book);
        ApiResponse<Book> response = new ApiResponse<>("success", "Book created successfully", savedBook);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}
