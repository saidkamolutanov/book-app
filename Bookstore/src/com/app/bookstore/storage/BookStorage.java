package com.app.bookstore.storage;

import com.app.bookstore.model.Book;

public class BookStorage {

    private Book[] books = new Book[100];
    private int size = 0;
    private int currentId = 1;

    public void add(Book book) {
        books[size++] = book;
    }

    public Book[] getAll() {
        return books;
    }

    public boolean delete(int id) {
        for (int i = 0; i < size; i++) {
            if (books[i].getId() == id) {
                books[i] = books[size - 1];
                books[size - 1] = null;
                size--;
                return true;
            }
        }
        return false;
    }

    public int getSize() {
        return size;
    }

    public Object getNextId() {
        return null;
    }
}
