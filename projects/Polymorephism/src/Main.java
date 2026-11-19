public class Main {


    public static void main(String[] args) {

        Movie movie = new Movie("Star wars");
        movie.watchMovie();

        Movie adventureMovie = new Adventure("Tarazan");
        adventureMovie.watchMovie();

        Movie comedyMovie = new Comedy("Tom and Jerry");
        comedyMovie.watchMovie();


        Movie science = new ScienceFiction("Galaxy");
        science.watchMovie();

    }
}
