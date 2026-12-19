package models;
import java.util.*;

public class MusicLibrary {
    private final HashMap<String, Track> musicLibrary;

    public MusicLibrary() {
        this.musicLibrary = new HashMap<>();
    }

    public HashMap<String, Track> getMusicLibrary(){
        return this.musicLibrary;
    }

    public String setKey(Track track){
        return track.getTrackName() + " - " + track.getArtistName();
    }

    public void addTrack(Track track){
        this.musicLibrary.put(setKey(track), track);
    }

    public void removeTrack(Track track){
        if (this.musicLibrary.containsKey(setKey(track))){
            this.musicLibrary.remove(setKey(track), track);
        }
    }

    public Track findTrack(String trackName, String artistName){
        String key = trackName + " - " + artistName;
        if (!this.musicLibrary.containsKey(key)){
            return null;
        }
        return this.musicLibrary.get(key);
    }


    public void clearLibrary(){
        if (this.musicLibrary.isEmpty()){;
            return;
        }
        this.musicLibrary.clear();
    }

    public List<Track> displayLibrary(){
       if (this.musicLibrary.isEmpty()){
           return null;
       }
       return new ArrayList<>(this.musicLibrary.values());
    }
}
