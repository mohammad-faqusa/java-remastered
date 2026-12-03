import java.util.ArrayList;
import java.util.LinkedList;

public class Album {

    private String name;
    private String artist;
    private SongList songs;

    public Album(String name, String artist) {
        this.name = name;
        this.artist = artist;
        this.songs = new SongList();
    }

    public boolean addSong(String title, double duration) {
        return songs.add(new Song(title, duration));
    }

    public boolean addToPlayList(int trackNumber, LinkedList<Song>playList) {
        Song foundSong = songs.findSong(trackNumber);
        if(foundSong == null) {
            System.out.println("This album does not have a track " + trackNumber);
            return false;
        }

        for(Song s : playList) {
            if(s.getTitle().equals(foundSong.getTitle())) return false;
        }

        return playList.add(foundSong);
    }

    public boolean addToPlayList(String title, LinkedList<Song> playList) {
        Song foundSong = songs.findSong(title);

        if(foundSong == null ) {
            System.out.printf("The song %s is not in this album%n", title);
            return false;
        }

        for(Song s : playList) {
            if(s.getTitle().equals(title)) return false;
        }


        return playList.add(foundSong);
    }

    public static class SongList {

        private ArrayList<Song> songs;

        private SongList() {
            songs = new ArrayList<>();
        }

        private boolean add(Song song) {

            if(findSong(song.getTitle()) == null) return false;

            return songs.add(song);
        }


        private Song findSong(String title) {

            for (Song song : songs) {
                if(song.getTitle().equals(title)) return song;
            }
            return null;
        }

        private Song findSong(int trackNumber) {
            int index = trackNumber - 1;
            if(index < 0 || index >= songs.size()) return null;

            return songs.get(index);
        }
    }

}
