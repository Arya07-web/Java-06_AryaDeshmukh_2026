/*
    - Create a class "Library" having members:
	    - static int totalBooks: which tracks the number of books. 
	    - static int addBooks(int count): to add books in library.
	    - int getBook(): to get the book from library.
	    
	- Ensure that whenever getBook method implemets it decreases the totalBook count.

    - Create another class "Test" which test the functions to add and get the books and display the counts of books at the end. 
*/


class Library {
    
    static int totalBooks = 0;

    static int addBooks(int count) {
        totalBooks += count;
        return totalBooks;
    }

    int getBook() {
        if (totalBooks > 0) {
            totalBooks--;  // decrease count when a book is taken
            return 1;      // returning a book (dummy value)
        } else {
            System.out.println("No books available!");
            return 0;
        }
    }
}

public class LibraryTest {
    public static void main(String[] args) {
        
        Library.addBooks(10);
        System.out.println("Books after adding: " + Library.totalBooks);

        Library lib = new Library();

        lib.getBook();
        lib.getBook();
        System.out.println("Books after getting 2: " + Library.totalBooks);

        for (int i = 0; i < 10; i++) {
            lib.getBook();
        }
        System.out.println("Final count of books: " + Library.totalBooks);
    }
}
