package com.app.bookstore.service;

import com.app.bookstore.model.Book;
import com.app.bookstore.storage.BookStorage;

public class BookService {

    private final BookStorage storage = new BookStorage();

    public boolean addBook(String name, String author, String genre, String publisher, int publishedYear) {
        if (name == null || name.isBlank()) return false;

        Book book = new Book(
                storage.getNextId(),
                name,
                author,
                genre,
                publisher,
                publishedYear
        );

        storage.add(book);
        return true;
    }

    public Book getBookById(int id) {
        var books = storage.getAll();

        for (var book : books) {
            if (book != null && book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public Book[] getAllBooks() {
        return storage.getAll();
    }

    public boolean editBook(int id, String name, String author, String genre, String publisher, int publishedYear) {
        var book = getBookById(id);

        if (book == null) return false;

        book.setName(name);
        book.setAuthor(author);
        book.setGenre(genre);
        book.setPublisher(publisher);
        book.setPublishedYear(publishedYear);

        return true;
    }

    public boolean deleteBook(int id) {
        return storage.delete(id);
    }

    public int getTotalCount() {
        return storage.getSize();
    }
}
