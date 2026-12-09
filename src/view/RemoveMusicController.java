package view;

import viewmodel.RemoveMusicViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class RemoveMusicController extends Controller<RemoveMusicViewModel>
{
  @FXML private VBox musicListContainer;
  @FXML private Button removeSelectedButton;
  @FXML private Button cancelButton;
}
