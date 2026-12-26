package com.library;

import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        ArrayList<Book> books = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Display Books");
            System.out.println("4. Search Book");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    books.add(new Book(id, title));

                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Book ID to remove: ");
                    int removeId = sc.nextInt();

                    boolean removed = false;

                    for (int i = 0; i < books.size(); i++) {
                        if (books.get(i).id == removeId) {
                            books.remove(i);
                            removed = true;
                            break;
                        }
                    }

                    if (removed) {
                        System.out.println("Book removed successfully!");
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 3:
                    if (books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        for (Book b : books) {
                            System.out.println("ID: " + b.id);
                            System.out.println("Title: " + b.title);
                            System.out.println("Status: "
                                    + (b.issued ? "Issued" : "Available"));
                            System.out.println("-------------------");
                        }
                    }
                    break;

                case 4:
                    System.out.println("1. Search by ID");
                    System.out.println("2. Search by Title");

                    System.out.print("Enter search choice: ");
                    int searchChoice = sc.nextInt();
                    sc.nextLine();

                    boolean found = false;

                    if (searchChoice == 1) {
                        System.out.print("Enter Book ID: ");
                        int searchId = sc.nextInt();

                        for (Book b : books) {
                            if (b.id == searchId) {
                                System.out.println("Book Found!");
                                System.out.println("ID: " + b.id);
                                System.out.println("Title: " + b.title);
                                found = true;
                                break;
                            }
                        }

                    } else if (searchChoice == 2) {
                        System.out.print("Enter Book Title: ");
                        String searchTitle = sc.nextLine();

                        for (Book b : books) {
                            if (b.title.equalsIgnoreCase(searchTitle)) {
                                System.out.println("Book Found!");
                                System.out.println("ID: " + b.id);
                                System.out.println("Title: " + b.title);
                                found = true;
                                break;
                            }
                        }
                    }

                    if (!found) {
                        System.out.println("Book not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = sc.nextInt();

                    boolean issued = false;

                    for (Book b : books) {
                        if (b.id == issueId && !b.issued) {
                            b.issued = true;
                            issued = true;
                            break;
                        }
                    }

                    if (issued) {
                        System.out.println("Book issued successfully!");
                    } else {
                        System.out.println("Book not found or already issued!");
                    }
                    break;

                case 6:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();

                    boolean returned = false;

                    for (Book b : books) {
                        if (b.id == returnId && b.issued) {
                            b.issued = false;
                            returned = true;
                            break;
                        }
                    }

                    if (returned) {
                        System.out.println("Book returned successfully!");
                    } else {
                        System.out.println("Book not found or not issued!");
                    }
                    break;

                case 7:
                    System.out.println("Exiting Library Management System.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}