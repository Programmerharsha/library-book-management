package library;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        library manager = new library();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Library Book Manager");

        while (running) {
            System.out.println("1.Add 2.Remove 3.Issue 4.Return 5.Search 6.List 7.Status 8.Exit");
            System.out.print("Choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("ID: "); int id = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Title: "); String title = scanner.nextLine();
                    System.out.print("Author: "); String author = scanner.nextLine();
                    manager.addBook(id, title, author);
                    break;
                case 2:
                    System.out.print("ID to remove: ");
                    manager.removeBook(scanner.nextInt());
                    break;
                case 3:
                    System.out.print("ID to issue: ");
                    manager.issueBook(scanner.nextInt());
                    break;
                case 4:
                    System.out.print("ID to return: ");
                    manager.returnBook(scanner.nextInt());
                    break;
                case 5:
                    System.out.print("Title search: ");
                    manager.searchBook(scanner.nextLine());
                    break;
                case 6:
                    manager.listBooks();
                    break;
                case 7:
                    System.out.print("ID check: ");
                    manager.checkAvailability(scanner.nextInt());
                    break;
                case 8:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }
}

