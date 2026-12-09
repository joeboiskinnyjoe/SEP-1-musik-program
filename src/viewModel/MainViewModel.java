package viewModel;

import modelmanager.MusicModelManager;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MainViewModel
{
  private MusicModelManager model;

  private StringProperty searchText = new SimpleStringProperty();
  private BooleanProperty searchResultsVisible = new SimpleBooleanProperty(false);

  // Til albumListContainer, musicListContainer og searchResultsContainer
  private ObservableList<AlbumCardViewModel> albums = FXCollections.observableArrayList();
  private ObservableList<MusicCardViewModel> music = FXCollections.observableArrayList();
  private ObservableList<Object> searchResults = FXCollections.observableArrayList();
}
