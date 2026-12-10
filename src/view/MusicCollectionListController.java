package view;

import viewModel.MusicCollectionListViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class MusicCollectionListController extends Controller<viewModel.MusicCollectionListViewModel>
{
  @FXML private VBox musicListContainer;
  @FXML private Button addButton;
  @FXML private Button removeButton;
}
