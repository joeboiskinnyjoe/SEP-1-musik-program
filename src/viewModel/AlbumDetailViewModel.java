package viewModel;

import modelmanager.MusicModelManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class AlbumDetailViewModel
{
  private MusicModelManager model;

  private StringProperty title = new SimpleStringProperty();
  private StringProperty artist = new SimpleStringProperty();
  private StringProperty releaseDate = new SimpleStringProperty();
  private StringProperty description = new SimpleStringProperty();
  private StringProperty totalLength = new SimpleStringProperty();
  private StringProperty coverImagePath = new SimpleStringProperty();

  private ObservableList<MusicCardViewModel> music = FXCollections.observableArrayList();
}
