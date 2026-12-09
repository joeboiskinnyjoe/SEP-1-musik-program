package viewModel;

import modelmanager.MusicModelManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MusicCollectionListViewModel
{
  private MusicModelManager model;

  private ObservableList<MusicCardViewModel> music = FXCollections.observableArrayList();
}
