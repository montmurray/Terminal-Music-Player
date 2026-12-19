package models;

public class Track {
    String trackName;
    String artistName;
    String previewUrl;

    public Track(String track, String artist, String preview) {
        this.trackName = track;
        this.artistName = artist;
        this.previewUrl = preview;
    }

    public String getTrackName() {
        return trackName;
    }
    public String getArtistName() {
        return artistName;
    }
    public String getPreviewUrl() { return previewUrl; }
}




