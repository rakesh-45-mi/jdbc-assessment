package com.jdbctask;

import java.util.Scanner;

public class InputUtil {
    private static String dbname;
    public static String createDB(Scanner scanner) {
        dbname = scanner.nextLine();
        return dbname;
    }
    public static String getDbname() {
        return dbname;
    }
}