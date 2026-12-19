package models;
import java.util.*;

public class MusicLibrary {
    List<Track> musicLibrary;

    public List<Track> getMusicLibrary(){
        return this.musicLibrary;
    }

    public void addTrack(Track track){
        this.musicLibrary.add(track);
        System.out.println("Track " + track.getTrackName() + "added to library.");
    }

    public void removeTrack(Track track){
        this.musicLibrary.remove(track);
        System.out.println("Track " + track.getTrackName() + "removed from library.");
    }

    public void clearLibrary(){
        if (musicLibrary.isEmpty()){
            System.out.println("Music library is empty!");
            return;
        }

        for (Track track : musicLibrary) {
            removeTrack(track);
        } if (musicLibrary.isEmpty()) {
            System.out.println("Library cleared.");
        }
    }

    public void printLibrary(){
        if (musicLibrary.isEmpty()){
            System.out.println("Music library is empty!");
            return;
        }
        int trackIdx = 0;
        for (Track track : musicLibrary){
            System.out.printf("%02d%n", trackIdx);
            System.out.println(track.getTrackName());
            System.out.println(track.getArtistName());
            System.out.println(track.getAlbumName() + "\n");
            trackIdx++;
        }
    }
}
