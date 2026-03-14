
import java.util.*;

public class main {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addbook() {
        System.out.print("Enter Book Id : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Book Author : ");
        String author = sc.nextLine();

        books.add(new Book(id, name, author));
        System.err.println("Book added Successfully");
    }

    static void removebook() {
        System.err.print("Enter book Id : ");
        int id = sc.nextInt();
        System.out.println();

        books.removeIf(book -> book.id == id);
        System.err.println("Book removed Sucessfully");
    }

    static void searchbook() {
        System.out.print("Ennter Book Id : ");
        int id = sc.nextInt();
        System.out.println();
        for (Book b : books) {
            if (b.id == id) {
                System.out.println("Book Found");
                System.out.println(" Book Name : " + b.name + "\n Book Author : " + b.author);
            }
        }
    }

    static void viewall() {
        System.out.println("Avaiable Books");
        for (Book b : books) {
            System.out.println(" Book Id : " + b.id + "\n Book name : " + b.name + "\n Book Author : " + b.author);
        }

    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n === LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. ADD");
            System.out.println("2. REMOVE");
            System.out.println("3. SEARCH");
            System.out.println("4. VIEW ALL");
            System.out.println("5. EXIT");

            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addbook();
                    break;

                case 2:
                    removebook();
                    break;

                case 3:
                    searchbook();
                    break;

                case 4:
                    viewall();
                    break;

                case 5:
                    System.exit(0);

                    defualt:
                    System.out.println("Invalid Choice");
            }

        }

    }
}
