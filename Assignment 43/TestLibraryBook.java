/*Create a class LibraryBook with the following requirements:

	- A final variable BOOK_ID that gets initialized in the constructor.
	- A normal variable title.
	- A method showDetails() that prints book ID and title.
	- In main(), create two book objects with different IDs and titles.
	- Try to reassign BOOK_ID after initialization and observe what happens.
*/

class LibraryBook {
    private final int BOOK_ID;
    
    private String title;

    public LibraryBook(int bookId, String title) {
        this.BOOK_ID = bookId;
        this.title = title;
    }

    public void showDetails() {
        System.out.println("Book ID: " + BOOK_ID + ", Title: " + title);
    }

    public void tryToModifyBookId() {
        // BOOK_ID = 9999;
    }
}

public class TestLibraryBook {
    public static void main(String[] args) {
        LibraryBook book1 = new LibraryBook(101, "Java Programming");
        LibraryBook book2 = new LibraryBook(102, "Data Structures");

        book1.showDetails();
        book2.showDetails();

        book1.tryToModifyBookId(); 
    }
}

