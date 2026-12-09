package viewModel;

import modelmanager.MusicModelManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class AddMusicToAlbumViewModel
{
  private MusicModelManager model;

  private StringProperty searchText = new SimpleStringProperty();
  private ObservableList<MusicCardViewModel> music = FXCollections.observableArrayList();
}
