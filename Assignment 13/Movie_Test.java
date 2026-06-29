/*- Define a class "Movie" with title, lead actor, and rating. 
- Accept 5 movies and display all movies with rating above 4.	
*/

class Movie{
    String title;
    String lead_Actor;
    double rating;

    Movie(String t , String l , double r){
        title = t;
        lead_Actor = l;
        rating = r;
    }

    void display(){
        if(rating > 4){
            System.out.println("\nMovie Title : "+title);
            System.out.println("Lead actor : "+lead_Actor);
            System.out.println("Rating : "+rating);
        }
        else{
            System.out.println("\nThis movie rating is below 4 , cannot display its details");
        }
    }
}

public class Movie_Test{
    public static void main(String[]args){
        Movie m1 = new Movie("URI", "Vicky kaushal",8.5);
        Movie m2 = new Movie("3 Idiots","Amir Khan",8.4);
        Movie m3 = new Movie("Inception","Leonardo DiCaprio",3.5);
        Movie m4 = new Movie("Jawan","Shah Rukh Khan",2.9);
        Movie m5 = new Movie("Pushpa : The Rise" , "Allu Arjun",4.5);

        System.out.println("Displaying all movies with rating above 4");
        m1.display();
        m2.display();
        m3.display();
        m4.display();
        m5.display();
    }
}