
import java.io.*;
import java.util.*;

public class LibraryService {

    private List<Book> books = new ArrayList<>();
    private final String FILE_NAME = "books.txt";

    public LibraryService() {
        loadBooks();
    }

    public void addBook(Book book) {
        books.add(book);
        saveBooks();
        System.out.println("Book added successfully!");
    }

    public void removeBook(int id) {

        boolean removed = books.removeIf(book -> book.getId() == id);

        if (removed) {
            saveBooks();
            System.out.println("Book removed successfully!");
        } else {
            System.out.println("Book not found!");
        }
    }

    public void searchBook(int id) {

        for (Book book : books) {
            if (book.getId() == id) {
                System.out.println("Book Found:");
                System.out.println(book);
                return;
            }
        }

        System.out.println("Book not found!");
    }

    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }

    private void saveBooks() {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Book book : books) {
                writer.write(book.toString());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving books.");
        }
    }

    private void loadBooks() {

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String author = data[2];

                books.add(new Book(id, name, author));
            }

        } catch (IOException e) {
            System.out.println("No existing book records found.");
        }
    }
}
