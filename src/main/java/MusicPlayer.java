import models.SearchAPI;
import controllers.TrackPlayer;
import javafx.application.Platform;
import views.LibraryView;
import models.*;

void main() {
    MusicLibrary ml = new MusicLibrary();
    LibraryView lv = new LibraryView(ml);
    TrackPlayer tp = new TrackPlayer(ml);
    Platform.startup(() -> {});
    int selection = -1;

    System.out.println("Welcome to the Music Player, select an option from the menu below to begin.");

    while (selection != 0) {
        lv.displayMenu();
        selection = lv.getMenuChoice();
        switch (selection){
            case 0:
                System.out.print("Goodbye!");
                Platform.exit();
                break;
              case 1:
                String query = lv.promptQuery();
                SearchAPI s = new SearchAPI();
                List<Track> options = s.searchForTrack(query);
                Track toAdd;
                int trackIdx = 0;

                for (Track t : options) {
                  System.out.printf("%02d", trackIdx);
                  System.out.println(": " + t.getTrackName() + "- " + t.getArtistName());
                  trackIdx++;
                }
                System.out.println("\nWhich song would you like to add? Or input -1 to go back to the main menu.");
                int idxToAdd = lv.getMenuChoice();
                if (idxToAdd == -1){
                  break;
                }
                toAdd = options.get(idxToAdd);

                ml.addTrack(toAdd);
                if (ml.getArrayLibrary().contains(toAdd)) {
                  System.out.println(
                      "Track '" + toAdd.getTrackName() + "' by " + toAdd.getArtistName() + " added.");
                }
                break;
              case 2:
                lv.libraryMenu();
                  if (ml.getArrayLibrary().isEmpty()) {
                      break;
                  }
                int menuSelection = lv.getMenuChoice();
                  if (menuSelection == 3 || menuSelection == 4 || menuSelection == 5){
                      switch (menuSelection) {
                        case 3:
                          tp.setCurrent(ml.getArrayLibrary().getFirst());
                          tp.play();
                          break;
                        case 5:
                          tp.shuffle();
                          break;
                        case 4:
                          System.out.println("What track would you like to play?");
                          int songIdx = lv.getMenuChoice();
                          tp.setCurrent(ml.getArrayLibrary().get(songIdx));
                          tp.play();
                          break;
                      }
                      if (tp.getCurrent() != null) {
                          int songChoice = -1;
                          while (songChoice != 0) {
                              System.out.print("Track '" + tp.getCurrent().getTrackName() + "' by " + tp.getCurrent().getArtistName());
                              if (tp.isPlaying){
                                  System.out.println(" is playing...");
                              } else {
                                  System.out.println(" paused.");
                              }
                              lv.songMenu();
                              songChoice = lv.getMenuChoice();

                              switch (songChoice) {
                                  case 8 -> tp.pause();
                                  case 9 -> tp.play();
                                  case 10 -> tp.skip();
                                  case 11 -> tp.prev();
                                  case 0 -> {
                                      tp.pause();
                                      {}
                                  }
                                  default -> System.out.println("Invalid control choice! Please try again.");
                              }
                          }
                      }
                  } else if (menuSelection == 6) {
                  System.out.println("What track would you like to delete?");
                  int songIdx = lv.getMenuChoice();
                  Track toRemove = ml.getArrayLibrary().get(songIdx);
                  ml.removeTrack(toRemove);
                      System.out.println("Track " + toRemove.getTrackName() + " by " + toRemove.getArtistName() + " removed.");
                } else if (menuSelection == 7) {
                      ml.clearLibrary();
                      if (ml.getArrayLibrary().isEmpty()) {
                        System.out.println("Library cleared.");
                      }
                } else {
                  System.out.println("Invalid menu choice! Please try again.");
                }
                break;
            default:
                System.out.println("Invalid menu choice! Please try again.");
                break;
        }
    }
}
