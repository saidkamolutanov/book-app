package com.app.bookstore.util;

public class ConsoleUtils {

    private static final String RED = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";
    private static final String GREEN = "\u001B[32m";
    private static final String BLUE = "\u001B[34m";
    private static final String RESET = "\u001B[0m";

    public static void printRed(String text) {
        System.out.println(RED + text + RESET);
    }

    public static void printBlue(String text) {
        System.out.println(BLUE + text + RESET);
    }

    public static void printYellow(String text) {
        System.out.println(YELLOW + text + RESET);
    }

    public static void printGreen(String text) {
        System.out.println(GREEN + text + RESET);
    }
}
