package view;

import viewmodel.RemoveMusicWarningViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class RemoveMusicWarningController extends Controller<RemoveMusicWarningViewModel>
{
  @FXML private VBox musicListContainer;
  @FXML private Button addButton;
  @FXML private Button removeButton;
}
