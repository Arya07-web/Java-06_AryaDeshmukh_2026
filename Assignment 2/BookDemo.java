/*
    - Create class "Book" which represents books in library.
	- Class Members: 
	       - BookName,
		   - Author
		   - PublishedYear
	
    - Write a default constructor which initialises 
	       - BookName to "Unkown";
           - Author to "Unknown Author";
           - PublishedYear to 0 ; 

    - Write a parameterized constructor which accepts values for 		   
           - BookName,
		   - Author
		   - PublishedYear
		   
	- Overload the constructor to allow the creation of book object by providing only
           - BookName,
		   - Author	
	    In this case PublishedYear set to 0. 
		
	- Write main() inside class "BookDemo".	
*/

class Book{
    String BookName;
    String Author;
    int PublishedYear;

    Book(){
        BookName = "Unknown";
        Author = "Unknown author";
        PublishedYear = 0;
    }

    Book(String b , String a , int p){
        BookName = b;
        Author = a;
        PublishedYear = p;
    }

    Book(String b , String a){
        BookName = b;
        Author = a;
        PublishedYear = 0;
    }

    void display(){
        System.out.println("\nBook Name : "+BookName);
        System.out.println("Author : "+Author);
        System.out.println("Published Year : "+PublishedYear);
    }
}
public class BookDemo {
    public static void main(String[]args){
        Book b1 = new Book();
        System.out.println("Book details given by default constructor : ");
        b1.display();

        Book b2 = new Book("The Alchemist","Paulo Coelho",1988);
        System.out.println("\nBook details given by parameterized constructor : ");
        b2.display();

        Book b3 = new Book("Pride and Prejudice","Jane Austen");
        System.out.println("\nBook details given by overloaded parameterized constructor : ");
        b3.display();
    }
}
