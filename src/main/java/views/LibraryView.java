package views;

import java.util.*;
import java.io.*;
import models.*;
import controllers.*;

public class LibraryView {
    private final Scanner in = new Scanner(System.in);
    private final MusicLibrary ml;

    public LibraryView(MusicLibrary ml) {
        this.ml = ml;
    }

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

    public void libraryMenu(){
        List<Track> dl = ml.displayLibrary();
        if (dl.isEmpty()) {
          System.out.println("Library is empty!");
          return;
        }
        int trackIdx = 0;
        for (Track t : dl){
          System.out.printf("%02d", trackIdx);
          System.out.print(": " + t.getTrackName() + "- " + t.getArtistName() + "\n");
          trackIdx++;
        }

        System.out.println("\nWhat would you like to do?");
        System.out.println("3- Play library from beginning");
        System.out.println("4- Play library from some song");
        System.out.println("5- Play random library song");
        System.out.println("6- Remove song from library");
        System.out.println("7- Clear library");
        System.out.println("0- Exit");
    }

    public void songMenu(){
        System.out.println("8- Pause");
        System.out.println("9- Play");
        System.out.println("10- Skip");
        System.out.println("11- Previous");
        System.out.println("0- Exit");
    }

}
