package views;

import java.util.*;
import java.io.*;
import models.*;
import controllers.*;

public class LibraryView {
    private final Scanner in = new Scanner(System.in);
    MusicLibrary lm = new MusicLibrary();

    public void displayMenu(){
        System.out.println("=== MUSIC PLAYER MENU ===");
        System.out.println("1- Search ITunes");
        System.out.println("2- View Library");
        System.out.println("0- Exit");
    }

    public int getMenuChoice(){
        try {
            return Integer.parseInt(in.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Menu Choice.");
            return -1;
        }
    }

    //choice 1
    public String promptQuery(){
        System.out.println("Search for track name: ");
        return in.nextLine().trim();
    }

    //choice 2
    public void displayTrackLibrary(){
        int trackIdx = 0;
        for (Track t : lm.displayLibrary()){
            System.out.printf("%02d", trackIdx);
            System.out.print(": " + t.getTrackName() + "- " + t.getArtistName() + "\n");
            trackIdx++;
        }

    }
}
