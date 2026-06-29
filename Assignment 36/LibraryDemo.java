/*Static Nested Class Practice

	- Create a class Library with a static nested class Book.
	- Book should have fields: title, author.
	- Add a method displayBook() that prints details.
	- In main(), create Library.Book objects and display them. */

class Library {
    static class Book {
        String title;
        String author;

        Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        void displayBook() {
            System.out.println("Title: " + title + ", Author: " + author);
        }
    }
}

public class LibraryDemo {
    public static void main(String[] args) {
        Library.Book b1 = new Library.Book("The Alchemist", "Paulo Coelho");
        Library.Book b2 = new Library.Book("1984", "George Orwell");
        Library.Book b3 = new Library.Book("Wings of Fire", "A.P.J. Abdul Kalam");

        b1.displayBook();
        b2.displayBook();
        b3.displayBook();
    }
}
