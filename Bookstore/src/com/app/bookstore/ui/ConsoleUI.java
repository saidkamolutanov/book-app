package com.app.bookstore.ui;

import com.app.bookstore.service.BookService;
import com.app.bookstore.util.ConsoleUtils;

import java.util.Scanner;

public class ConsoleUI {

    private final Scanner scanner = new Scanner(System.in);
    private final BookService bookService = new BookService();

    public void start() {
        showMainMenu();
    }

    private void showMainMenu() {
        while (true) {
            ConsoleUtils.printBlue("\n=== ASOSIY MENYU ===");
            System.out.println("1. Kitoblar statistikasi");
            System.out.println("2. Kitoblar ro'yxati");
            System.out.println("3. Kitob haqida ma'lumot");
            System.out.println("4. Kitob qo'shish");
            System.out.println("5. Kitobni tahrirlash");
            System.out.println("6. Kitobni o'chirish");
            System.out.println("0. Chiqish");
            ConsoleUtils.printYellow("Tanla: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    showStatistics(); break;
                case 2:
                    showBookList(); break;
                case 3:
                    showBookInfo(); break;
                case 4:
                    showAddBook(); break;
                case 5:
                    showEditBook(); break;
                case 6:
                    showDeleteBook(); break;
                case 0:
                    exit(); return;
                default:
                    ConsoleUtils.printRed("Noto'g'ri tanlov!");
            }
            showMainMenu();
        }
    }

    private void showStatistics() {
        System.out.println("Jami kitoblar: " + bookService.getTotalCount());
    }

    private void showBookList() {
        var books = bookService.getAllBooks();

        for (var book : books) {
            if (book != null) {
                ConsoleUtils.printYellow(book.getId() + " - " + book.getName());
            }
        }
    }

    private void showBookInfo() {
        System.out.print("ID kiriting: ");
        int id = readInt();

        var book = bookService.getBookById(id);

        if (book == null) {
            ConsoleUtils.printRed("Kitob topilmadi!");
            return;
        }

        System.out.println("Nomi: " + book.getName());
        System.out.println("Muallif: " + book.getAuthor());
        System.out.println("Janr: " + book.getGenre());
        System.out.println("Nashriyot: " + book.getPublisher());
        System.out.println("Yili: " + book.getPublishedYear());
    }

    private void showAddBook() {
        System.out.print("Nomi: ");
        String name = readString();

        System.out.print("Muallif: ");
        String author = readString();

        System.out.print("Janr: ");
        String genre = readString();

        System.out.print("Nashriyot: ");
        String publisher = readString();

        System.out.print("Yili: ");
        int year = readInt();

        boolean result = bookService.addBook(name, author, genre, publisher, year);

        System.out.println(result ? "Qo'shildi!" : "Xatolik!");
    }

    private void showEditBook() {
        System.out.print("ID: ");
        int id = readInt();

        System.out.print("Yangi nomi: ");
        String name = readString();

        System.out.print("Muallif: ");
        String author = readString();

        System.out.print("Janr: ");
        String genre = readString();

        System.out.print("Nashriyot: ");
        String publisher = readString();

        System.out.print("Yili: ");
        int year = readInt();

        boolean result = bookService.editBook(id, name, author, genre, publisher, year);

        System.out.println(result ? "Xatolik !" : "Topilmadi !");
    }

    private void showDeleteBook() {
        System.out.print("ID: ");
        int id = readInt();

        boolean result = bookService.deleteBook(id);

        ConsoleUtils.printRed("O'chirildi!");
    }

    private void exit() {
        ConsoleUtils.printRed("Dastur tugadi!");
    }

    private String readString() {
        scanner.nextLine();
        return scanner.nextLine();
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Raqam kiriting: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}