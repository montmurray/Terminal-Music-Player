package controllers;

import javafx.scene.media.*;
import models.MusicLibrary;
import models.Track;

import java.util.*;


public class TrackPlayer {
    private final MusicLibrary trackLibrary = new MusicLibrary();
    private List<models.Track> arrLibrary = trackLibrary.displayLibrary();
    private models.Track current = arrLibrary.getFirst();
    private MediaPlayer mediaPlayer;

    public Track getCurrent() {
        return current;
    }

    public void play() {
        Media playback = new Media(current.getPreviewUrl());
        mediaPlayer = new MediaPlayer(playback);
        mediaPlayer.play();
    }

    public void pause() {
        if (mediaPlayer != null){
            mediaPlayer.pause();
        }
    }


    public void skip() {
        if (current == arrLibrary.getLast()){
            return;
        }
        int currentIdx = arrLibrary.indexOf(current);
        current = arrLibrary.get(currentIdx + 1);
        play();
    }

    public void prev(){
        if (current == arrLibrary.getFirst()){
            return;
        }
        pause();
        int currentIdx = arrLibrary.indexOf(current);
        current = arrLibrary.get(currentIdx - 1);
        play();
    }

    public void shuffle(){
        pause();
        Random rand = new Random();
        int randIdx = rand.nextInt(arrLibrary.size());
        current = arrLibrary.get(randIdx);
        play();
    }
}
