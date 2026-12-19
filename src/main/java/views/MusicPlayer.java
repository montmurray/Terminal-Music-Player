import controllers.SearchAPI;
import views.LibraryView;
import models.*;

void main() {
    LibraryView lv = new LibraryView();
    int selection = -1;

    System.out.println("Welcome to the Music Player, select an option from the menu below to begin.");
    lv.displayMenu();

    selection = lv.getMenuChoice();
    switch (selection) {
        case 1:
            String query = lv.promptQuery();
            SearchAPI s = new SearchAPI();
            s.searchForTrack(query);
        case 2:
            lv.displayTrackLibrary();
    }
}
