package view;

import viewModel.MainViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class MainController extends Controller<viewModel.MainViewModel>
{
  @FXML private TextField searchField;
  @FXML private VBox albumListContainer;
  @FXML private VBox musicListContainer;
  @FXML private ScrollPane searchResultsPane;
  @FXML private VBox searchResultsContainer;
  @FXML private Button createAlbumButton;
  @FXML private Button removeAlbumButton;
  @FXML private Button addMusicButton;
  @FXML private Button removeMusicButton;
}
