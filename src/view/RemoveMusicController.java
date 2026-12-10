package view;

import viewModel.RemoveMusicViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class RemoveMusicController extends Controller<viewModel.RemoveMusicViewModel>
{
  @FXML private VBox musicListContainer;
  @FXML private Button removeSelectedButton;
  @FXML private Button cancelButton;
}
