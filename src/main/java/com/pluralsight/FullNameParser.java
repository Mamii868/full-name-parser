package com.pluralsight;

import java.util.Scanner;

public class FullNameParser {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Please enter your name: ");
        String fullName = scanner.nextLine().trim();

        nameParser(fullName);

    }

    public static void nameParser(String fullName) {
        String[] splitName = fullName.split(" ");

        if (splitName.length == 3) {
            String firstName = splitName[0];
            String middleName = splitName[1];
            String lastName = splitName[2];
            System.out.println("First name: " + firstName);
            System.out.println("Middle name: " + middleName);
            System.out.println("Last name: " + lastName);
        }
        if (splitName.length == 2) {
            String firstName = splitName[0];
            String lastName = splitName[1];
            System.out.println("First name: " + firstName);
            System.out.println("Middle name: (none)");
            System.out.println("Last name: " + lastName);
        }

    }

}
