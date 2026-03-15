import Models.Book;
import Models.Member;
import Models.Transaction;
import Services.LibraryService;
import Exceptions.LibraryException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final LibraryService libraryService = new LibraryService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    bookManagementMenu();
                    break;
                case 2:
                    memberManagementMenu();
                    break;
                case 3:
                    transactionMenu();
                    break;
                case 4:
                    viewAllData();
                    break;
                case 5:
                    System.out.println("Thank you for using Library Management System!");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
        System.out.println("1. Book Management");
        System.out.println("2. Member Management");
        System.out.println("3. Borrow/Return Books");
        System.out.println("4. View All Data");
        System.out.println("5. Exit");
    }

    private static void bookManagementMenu() {
        while (true) {
            System.out.println("\n--- BOOK MANAGEMENT ---");
            System.out.println("1. Add New Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Books");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        addNewBook();
                        break;
                    case 2:
                        viewAllBooks();
                        break;
                    case 3:
                        searchBooks();
                        break;
                    case 4:
                        updateBook();
                        break;
                    case 5:
                        deleteBook();
                        break;
                    case 6:
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addNewBook() {
        System.out.println("\n--- Add New Book ---");
        int id = getIntInput("Enter Book ID: ");

        // Check if ID already exists
        try {
            libraryService.findBookById(id);
            System.out.println("Book with this ID already exists!");
            return;
        } catch (LibraryException e) {
            // ID doesn't exist, continue
        }

        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        int quantity = getIntInput("Enter Quantity: ");

        Book book = new Book(id, title, author, isbn, quantity, quantity);
        libraryService.addBook(book);
        System.out.println("Book added successfully!");
    }

    private static void viewAllBooks() {
        System.out.println("\n--- All Books ---");
        List<Book> books = libraryService.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            books.forEach(System.out::println);
        }
    }

    private static void searchBooks() {
        System.out.print("Enter search keyword: ");
        String keyword = scanner.nextLine();
        List<Book> results = libraryService.searchBooks(keyword);

        if (results.isEmpty()) {
            System.out.println("No books found.");
        } else {
            System.out.println("\nSearch Results:");
            results.forEach(System.out::println);
        }
    }

    private static void updateBook() throws LibraryException {
        System.out.println("\n--- Update Book ---");
        int id = getIntInput("Enter Book ID to update: ");

        Book existingBook = libraryService.findBookById(id);
        System.out.println("Current details: " + existingBook);

        System.out.print("Enter new Title (or press Enter to keep current): ");
        String title = scanner.nextLine();
        if (title.isEmpty()) title = existingBook.getTitle();

        System.out.print("Enter new Author (or press Enter to keep current): ");
        String author = scanner.nextLine();
        if (author.isEmpty()) author = existingBook.getAuthor();

        System.out.print("Enter new ISBN (or press Enter to keep current): ");
        String isbn = scanner.nextLine();
        if (isbn.isEmpty()) isbn = existingBook.getIsbn();

        int quantity = getIntInput("Enter new Quantity (or -1 to keep current): ");
        if (quantity == -1) quantity = existingBook.getQuantity();

        Book updatedBook = new Book(id, title, author, isbn, quantity, existingBook.getAvailableQuantity());
        libraryService.updateBook(updatedBook);
        System.out.println("Book updated successfully!");
    }

    private static void deleteBook() throws LibraryException {
        System.out.println("\n--- Delete Book ---");
        int id = getIntInput("Enter Book ID to delete: ");

        Book book = libraryService.findBookById(id);
        System.out.println("Book to delete: " + book);

        System.out.print("Are you sure? (y/n): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("y")) {
            libraryService.deleteBook(id);
            System.out.println("Book deleted successfully!");
        }
    }

    private static void memberManagementMenu() {
        while (true) {
            System.out.println("\n--- MEMBER MANAGEMENT ---");
            System.out.println("1. Add New Member");
            System.out.println("2. View All Members");
            System.out.println("3. Update Member");
            System.out.println("4. Delete Member");
            System.out.println("5. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        addNewMember();
                        break;
                    case 2:
                        viewAllMembers();
                        break;
                    case 3:
                        updateMember();
                        break;
                    case 4:
                        deleteMember();
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addNewMember() {
        System.out.println("\n--- Add New Member ---");
        int id = getIntInput("Enter Member ID: ");

        try {
            libraryService.findMemberById(id);
            System.out.println("Member with this ID already exists!");
            return;
        } catch (LibraryException e) {
            // ID doesn't exist, continue
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();

        Member member = new Member(id, name, email, phone, new ArrayList<>());
        libraryService.addMember(member);
        System.out.println("Member added successfully!");
    }

    private static void viewAllMembers() {
        System.out.println("\n--- All Members ---");
        List<Member> members = libraryService.getAllMembers();
        if (members.isEmpty()) {
            System.out.println("No members registered.");
        } else {
            members.forEach(System.out::println);
        }
    }

    private static void updateMember() throws LibraryException {
        System.out.println("\n--- Update Member ---");
        int id = getIntInput("Enter Member ID to update: ");

        Member existingMember = libraryService.findMemberById(id);
        System.out.println("Current details: " + existingMember);

        System.out.print("Enter new Name (or press Enter to keep current): ");
        String name = scanner.nextLine();
        if (name.isEmpty()) name = existingMember.getName();

        System.out.print("Enter new Email (or press Enter to keep current): ");
        String email = scanner.nextLine();
        if (email.isEmpty()) email = existingMember.getEmail();

        System.out.print("Enter new Phone (or press Enter to keep current): ");
        String phone = scanner.nextLine();
        if (phone.isEmpty()) phone = existingMember.getPhone();

        Member updatedMember = new Member(id, name, email, phone, existingMember.getBorrowedBooks());
        libraryService.updateMember(updatedMember);
        System.out.println("Member updated successfully!");
    }

    private static void deleteMember() throws LibraryException {
        System.out.println("\n--- Delete Member ---");
        int id = getIntInput("Enter Member ID to delete: ");

        Member member = libraryService.findMemberById(id);
        System.out.println("Member to delete: " + member);

        System.out.print("Are you sure? (y/n): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("y")) {
            libraryService.deleteMember(id);
            System.out.println("Member deleted successfully!");
        }
    }

    private static void transactionMenu() {
        while (true) {
            System.out.println("\n--- BORROW/RETURN BOOKS ---");
            System.out.println("1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. View All Transactions");
            System.out.println("4. View Member Transactions");
            System.out.println("5. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        borrowBook();
                        break;
                    case 2:
                        returnBook();
                        break;
                    case 3:
                        viewAllTransactions();
                        break;
                    case 4:
                        viewMemberTransactions();
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void borrowBook() throws LibraryException {
        System.out.println("\n--- Borrow Book ---");

        // Show available books
        System.out.println("\nAvailable Books:");
        libraryService.getAllBooks().stream()
                .filter(b -> b.getAvailableQuantity() > 0)
                .forEach(System.out::println);

        int bookId = getIntInput("\nEnter Book ID to borrow: ");
        int memberId = getIntInput("Enter Member ID: ");

        libraryService.borrowBook(bookId, memberId);
        System.out.println("Book borrowed successfully!");
    }

    private static void returnBook() throws LibraryException {
        System.out.println("\n--- Return Book ---");
        int bookId = getIntInput("Enter Book ID to return: ");
        int memberId = getIntInput("Enter Member ID: ");

        libraryService.returnBook(bookId, memberId);
        System.out.println("Book returned successfully!");
    }

    private static void viewAllTransactions() {
        System.out.println("\n--- All Transactions ---");
        List<Transaction> transactions = libraryService.getAllTransactions();
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            transactions.forEach(System.out::println);
        }
    }

    private static void viewMemberTransactions() {
        int memberId = getIntInput("Enter Member ID: ");
        List<Transaction> transactions = libraryService.getMemberTransactions(memberId);

        if (transactions.isEmpty()) {
            System.out.println("No transactions for this member.");
        } else {
            System.out.println("\nMember Transactions:");
            transactions.forEach(System.out::println);
        }
    }

    private static void viewAllData() {
        System.out.println("\n=== CURRENT LIBRARY STATUS ===");
        viewAllBooks();
        System.out.println();
        viewAllMembers();
        System.out.println();

        System.out.println("Active Borrowings:");
        libraryService.getAllTransactions().stream()
                .filter(t -> t.getStatus().equals("BORROWED"))
                .forEach(System.out::println);
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}