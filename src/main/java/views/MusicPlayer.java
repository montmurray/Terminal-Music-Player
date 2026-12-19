import controllers.SearchAPI;
import controllers.TrackPlayer;
import javafx.application.Platform;
import views.LibraryView;
import models.*;

void main() {
    LibraryView lv = new LibraryView();
    MusicLibrary ml = new MusicLibrary();
    TrackPlayer tp = new TrackPlayer(ml);
    Platform.startup(() -> {});
    int selection;

    System.out.println("Welcome to the Music Player, select an option from the menu below to begin.");
    lv.displayMenu();

    selection = lv.getMenuChoice();

    switch (selection) {
        case 1:
            String query = lv.promptQuery();
            SearchAPI s = new SearchAPI();
            List<Track> options = s.searchForTrack(query);
            Track toAdd;
            int trackIdx = 0;

            for (Track t : options){
                System.out.printf("%02d", trackIdx);
                System.out.println(": " + t.getTrackName() + "- " + t.getArtistName());
                trackIdx++;
            }
            System.out.println("Which song would you like to add?");
            toAdd = options.get(lv.getMenuChoice());
            ml.addTrack(toAdd);
            if (ml.displayLibrary().contains(toAdd)){
                System.out.println("Track '" + toAdd.getTrackName() + "' by " + toAdd.getArtistName() + " added.");
            }
        case 2:
            lv.libraryMenu();
            int menuSelection = lv.getMenuChoice();
            if (menuSelection == 3){
                tp.play();
            } else if (menuSelection == 4){
                tp.shuffle();
            } else if (menuSelection == 5){
                System.out.println("What track would you like to play?");
                int songIdx = lv.getMenuChoice();
                tp.setCurrent(ml.displayLibrary().get(songIdx));
                tp.play();
            } else if (menuSelection == 6) {
                System.out.println("What track would you like to delete?");
                int songIdx = lv.getMenuChoice();
                ml.removeTrack(ml.displayLibrary().get(songIdx));
            } else {
                System.out.println("Invalid menu choice! Please try again.");
                lv.libraryMenu();
            }
        default:
            System.out.print("Goodbye!");
            Platform.exit();
            break;
    }
}
