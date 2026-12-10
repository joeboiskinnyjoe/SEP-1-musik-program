package view;

import viewModel.RemoveMusicWarningViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class RemoveMusicWarningController extends Controller<viewModel.RemoveMusicWarningViewModel>
{
  @FXML private VBox musicListContainer;
  @FXML private Button addButton;
  @FXML private Button removeButton;
}
