## 111 Polymorphism in Practice, Part 2: Factory Methods, Runtime Types, and Movie Scen

### what we did 


```java

import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        while(true) {
            System.out.println("Enter a type (A for adventure, C for comedy, S for science " );
            String type = sc.nextLine();
            if("Qq".contains(type)) {
                System.out.println("Exit from the program");
                break;
            }

            System.out.println("Enter the title of the movie");
            String title = sc.nextLine();
            Movie movie = Movie.getMovie(type, title);
            movie.watchMovie();



        }
    }
}


```