package view;

import viewModel.AddMusicToAlbumViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import java.awt.*;

public class AddMusicToAlbumController extends Controller<viewModel.AddMusicToAlbumViewModel>
{
  @FXML private TextField searchField;
  @FXML private VBox musicListContainer;
  @FXML private Button addButton;
  @FXML private Button addAllButton;
}
