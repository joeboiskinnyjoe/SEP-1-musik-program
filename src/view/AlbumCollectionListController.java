package view;

import viewModel.AlbumCollectionListViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class AlbumCollectionListController extends Controller<AlbumCollectionListViewModel>
{
  @FXML private VBox albumListContainer;
  @FXML private Button createAlbumButton;
  @FXML private Button removeAlbumButton;
}
