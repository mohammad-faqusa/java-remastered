import java.util.ArrayList;
import java.util.LinkedList;

public class Album {

    private String name;
    private String artist;
    private ArrayList<Song> songs;

    public Album(String name, String artist) {
        this.name = name;
        this.artist = artist;
        songs = new ArrayList<Song>();
    }

    public boolean addSong(String title, double duration) {
        if(findSong(title) != null) return false;

        songs.add(new Song(title, duration));

        return true;
    }

    private Song findSong(String title) {
        for (Song song : songs) {
            if(song.getTitle().equalsIgnoreCase(title)) {
                return song;
            }
        }
        return null;
    }

    public boolean addToPlayList(int trackNumber, LinkedList<Song> album) {
        int count = 0;
        int index = trackNumber - 1;
        if(index >= 0 && index <= songs.size()) {
            album.add(songs.get(index));
            return true;
        }

        return false;
    }

    public boolean addToPlayList(String title, LinkedList<Song> album) {
        Song checkedSong = findSong(title);
        if(checkedSong != null) {
            album.add(checkedSong);
            return true;
        }
        return false;
    }
}
