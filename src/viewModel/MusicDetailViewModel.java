package viewModel;

import model.Song;
import modelmanager.MusicModelManager;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MusicDetailViewModel
{
  private MusicModelManager model;

  private StringProperty title = new SimpleStringProperty();
  private StringProperty artist = new SimpleStringProperty();
  private StringProperty totalLength = new SimpleStringProperty();
  private StringProperty type = new SimpleStringProperty();
  private StringProperty releaseDate = new SimpleStringProperty();
  private StringProperty coverImagePath = new SimpleStringProperty();
  private StringProperty genre = new SimpleStringProperty();
  private StringProperty locationOfCreation = new SimpleStringProperty();
  private StringProperty specifics = new SimpleStringProperty();

  private ObservableList<Song> songs = FXCollections.observableArrayList();

  // Skifter mellem visning og redigering (labels/felter + editButtonBar)
  private BooleanProperty editMode = new SimpleBooleanProperty(false);
}
