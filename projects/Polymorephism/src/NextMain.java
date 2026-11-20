public class NextMain {

    public static void main(String[] args) {

        Movie movie = Movie.getMovie("A", "Jaws");
        movie.watchMovie();

        Adventure jaws = (Adventure) Movie.getMovie("A", "Jaws");
        jaws.watchMovie();

        Object comedy = Movie.getMovie("C", "Airplane");

        Object unkownObject = Movie.getMovie("C" , "Airplane");
        if(unkownObject.getClass().getSimpleName() == "Comedy") {
            Comedy c = (Comedy) unkownObject;
            c.watchMovie();
        } else if (unkownObject instanceof  Adventure ) {
            ((Adventure) unkownObject).watchAdventure();
        } else if (unkownObject instanceof ScienceFiction scienceFiction) {
            scienceFiction.watchSienceFiction();
        }

    }
}
