package view;

import viewmodel.AlbumSettingsViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

public class AlbumSettingsController extends Controller<AlbumSettingsViewModel>
{
  @FXML private TextField albumNameField;
  @FXML private TextArea albumDescriptionArea;
  @FXML private ImageView coverImageView;
  @FXML private Label coverPlaceholderLabel;
  @FXML private Button chooseCoverButton;
  @FXML private Button addMusicButton;
  @FXML private Button removeMusicButton;
  @FXML private Button confirmButton;
  @FXML private Button cancelButton;
}
