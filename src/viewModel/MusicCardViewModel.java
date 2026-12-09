package viewModel;

import modelmanager.MusicModelManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class MusicCardViewModel
{
  private MusicModelManager model;

  private StringProperty title = new SimpleStringProperty();
  private StringProperty artist = new SimpleStringProperty();
  private StringProperty type = new SimpleStringProperty();
  private StringProperty releaseDate = new SimpleStringProperty();
}
