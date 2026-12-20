package controllers;

import javafx.application.Platform;
import javafx.scene.media.*;
import models.MusicLibrary;
import javafx.application.Platform;
import models.Track;

import java.util.*;


public class TrackPlayer {
    private final MusicLibrary trackLibrary;
    private List<models.Track> arrLibrary;
    private models.Track current;
    private MediaPlayer mediaPlayer;
    public boolean isPlaying = false;

    public TrackPlayer(MusicLibrary trackLibrary){
        this.trackLibrary = trackLibrary;
        this.arrLibrary = trackLibrary.displayLibrary();
        if (!arrLibrary.isEmpty()) {
          this.current = arrLibrary.getFirst();
        }
    }

    private void refreshLibrary() {
        this.arrLibrary = trackLibrary.displayLibrary();
    }

    public void setCurrent(Track t){ this.current = t; }
    public Track getCurrent() {
        return current;
    }


    public void play() {
        Media playback = new Media(current.getPreviewUrl());
        if (mediaPlayer != null){
            mediaPlayer.stop();
            mediaPlayer.dispose();
        }
        mediaPlayer = new MediaPlayer(playback);
        mediaPlayer.play();
        isPlaying = true;
    }

    public void pause() {
        if (mediaPlayer != null){
            mediaPlayer.pause();
            isPlaying = false;
        }
    }

    public void skip() {
        refreshLibrary();
        if (current == arrLibrary.getLast()){
            return;
        }
        int currentIdx = arrLibrary.indexOf(current);
        setCurrent(arrLibrary.get(currentIdx + 1));
        play();
    }

    public void prev(){
        refreshLibrary();
        if (current == arrLibrary.getFirst()){
            return;
        }
        int currentIdx = arrLibrary.indexOf(current);
        setCurrent(arrLibrary.get(currentIdx - 1));
        play();
    }

    public void shuffle(){
        refreshLibrary();
        Random rand = new Random();
        int randIdx = rand.nextInt(0, arrLibrary.size());
        setCurrent(arrLibrary.get(randIdx));
        play();
    }
}
