package viewModel;

import modelmanager.MusicModelManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class AlbumSettingsViewModel
{
  private MusicModelManager model;

  private StringProperty albumName = new SimpleStringProperty();
  private StringProperty albumDescription = new SimpleStringProperty();
  private StringProperty coverImagePath = new SimpleStringProperty();
}
