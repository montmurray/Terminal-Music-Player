package controllers;

import java.util.*;
import java.net.*;
import be.ceau.itunesapi.*;
import be.ceau.itunesapi.request.*;
import be.ceau.itunesapi.request.search.*;
import be.ceau.itunesapi.response.*;
import models.Track;

public class SearchAPI {

    public List<Track> searchForTrack(String query){
        if (query == null){
            return null;
        }
        List<Track> trackRes = new ArrayList<>();
        try {
        Response response = new Search(query)
                .setAttribute(Attribute.SONG_TERM)
                .setMedia(Media.MUSIC)
                .setEntity(Entity.SONG)
                .setExplicit(true)
                .setLimit(20)
                .execute();


        for (Result result : response.getResults()){
            trackRes.add(new Track(result.getTrackName(), result.getArtistName(), result.getPreviewUrl()));
        }
        } catch (Exception e) {
            System.out.println("Error searching iTunes API: " + e.getMessage());
        }
        return trackRes;
    }

}
