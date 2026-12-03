import java.util.Locale;

public class Song {

    private String title;
    private double duration;

    public Song(String title, double duration) {
        this.title = title;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Song song = (Song) o;
        return title.equalsIgnoreCase(song.title);
    }

    @Override
    public int hashCode() {
        return title.toLowerCase(Locale.ROOT).hashCode();
    }
}
