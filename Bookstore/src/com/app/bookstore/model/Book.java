package com.app.bookstore.model;

import static jdk.javadoc.internal.doclets.formats.html.markup.HtmlStyle.title;

public class Book {
    private int id;
    private String name;
    private String author;
    private String genre;
    private String publisher;
    private int publishedYear;

    public Book(Object nextId, String name, String author, String genre, String publisher, int publishedYear) {
        this.name = name;
        this.author = author;
        this.genre = genre;
        this.publisher = publisher;
        this.publishedYear = publishedYear;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }

    @Override
        public String toString() {
            return "Book{" +
                    "id=" + id +
                    ", title='" + title + '\'' +
                    ", author='" + author + '\'' +
                    ", publishedYear=" + publishedYear +
                    '}';
        }
    }