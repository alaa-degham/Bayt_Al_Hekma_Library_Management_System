package Bayt_Al_Hecma_Library;

import java.util.Scanner;

public class Main {
    static Scanner scan = new Scanner(System.in);
    public static Library library = new Library();
    public static void printMenu() {

        System.out.println("1. Add item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
    }

    public static String readNonBlankText(String prompt) {
        System.out.print(prompt);
        String text = scan.nextLine().trim();
        if (text.isEmpty()) {
            System.out.println("Text cannot be blank.");
            return null;
        }
        return text;
    }
    public static void handleAddItem() {
        System.out.println("Select item type: 1. Book | 2. Magazine | 3. DVD");
        System.out.print("Type: ");
        int type = scan.nextInt();

        System.out.print("Catalogue ID: ");
        int id = scan.nextInt();
        scan.nextLine(); // لتفريغ بقايا السطر قبل قراءة النص

        String title = readNonBlankText("Title: ");
        if (title == null) {
            return;
        }

        if (type == 1) {
            String author = readNonBlankText("Author: ");
            if (author == null) {
                return;
            }
            Book book = new Book(id, title, author);
            if (library.addItem(book)) {
                System.out.println("Item added: " + book.getSummary());
            }
        } else if (type == 2) {
            System.out.print("Issue number: ");
            int issue = scan.nextInt();
            scan.nextLine();
            if (issue <= 0) {
                System.out.println("Issue number must be greater than 0.");
                return;
            }
            Magazine mag = new Magazine(id, title, issue);
            if (library.addItem(mag)) {
                System.out.println("Item added: " + mag.getSummary());
            }
        } else if (type == 3) {
            System.out.print("Duration in minutes: ");
            int duration = scan.nextInt();
            scan.nextLine();
            if (duration <= 0) {
                System.out.println("Duration must be greater than 0.");
                return;
            }
            DVD dvd = new DVD(id, title, duration);
            if (library.addItem(dvd)) {
                System.out.println("Item added: " + dvd.getSummary());
            }
        } else {
            System.out.println("Invalid item type.");
        }
    }

    public static void handleRegisterMember() {
        System.out.println("Select member type: 1. Student | 2. Teacher");
        System.out.print("Type: ");
        int type = scan.nextInt();

        System.out.print("Membership ID: ");
        int id = scan.nextInt();
        scan.nextLine();

        String name = readNonBlankText("Name: ");
        if (name == null) {
            return;
        }

        if (type == 1) {
            System.out.print("Grade (1-12): ");
            int grade = scan.nextInt();
            scan.nextLine();
            if (grade < 1 || grade > 12) {
                System.out.println("Grade must be between 1 and 12.");
                return;
            }
            Student student = new Student(name, id, grade);
            if (library.registerMember(student)) {
                System.out.println("Member registered: " + student.getSummary());
            }
        } else if (type == 2) {
            String department = readNonBlankText("Department: ");
            if (department == null) {
                return;
            }
            Teacher teacher = new Teacher(name, id, department);
            if (library.registerMember(teacher)) {
                System.out.println("Member registered: " + teacher.getSummary());
            }
        } else {
            System.out.println("Invalid member type.");
        }
    }
    public static void handleBorrowItem() {
        System.out.print("Member ID: ");
        int memberId = scan.nextInt();

        System.out.print("Item ID: ");
        int itemId = scan.nextInt();
        scan.nextLine();

        if (library.borrowItem(memberId, itemId)) {
            System.out.println("Item borrowed successfully.");
        }
    }
    public static void handleReturnItem() {
        System.out.print("Member ID: ");
        int memberId = scan.nextInt();

        System.out.print("Item ID: ");
        int itemId = scan.nextInt();

        System.out.print("Late days: ");
        int daysLate = scan.nextInt();
        scan.nextLine();

        double fee = library.returnItem(memberId, itemId, daysLate);
        if (fee >= 0) {
            System.out.printf("Item returned successfully. Late fee: EGP %.2f%n", fee);
        }
    }
    public static void main(String[] args) {
        int choice;

        do {
            printMenu();
            System.out.print("Choose an option: ");
            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    handleAddItem();
                    break;
                case 2:
                    handleRegisterMember();
                    break;
                case 3:
                    library.displayItems();
                    break;
                case 4:
                    library.displayMembers();
                    break;
                case 5:
                    handleBorrowItem();
                    break;
                case 6:
                    handleReturnItem();
                    break;
                case 0:
                    System.out.println("Goodbye! Thank you for using Bayt Al Hekma Library.");
                    break;
                default:
                    System.out.println("Unknown option. Please choose from 0 to 6.");
                    break;
            }
        } while (choice != 0);
    }
}
