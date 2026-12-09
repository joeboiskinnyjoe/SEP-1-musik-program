package viewModel;

import modelmanager.MusicModelManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class AlbumCollectionListViewModel
{
  private MusicModelManager model;

  private ObservableList<AlbumCardViewModel> albums = FXCollections.observableArrayList();
}
