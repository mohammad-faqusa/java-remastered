public class ScienceFiction extends  Movie{


    public ScienceFiction(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie();
        System.out.printf(".. %s%n".repeat(3), "Bad aliens", "space guys", "planet blows up");

    }

    public void watchSienceFiction() {
        System.out.println("watching science fiction");
    }
}
