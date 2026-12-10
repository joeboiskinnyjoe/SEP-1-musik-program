package view;

import viewModel.AlbumDetailViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

public class AlbumDetailController extends Controller<viewModel.AlbumDetailViewModel>
{
  @FXML private Button settingsButton;
  @FXML private Label titleLabel;
  @FXML private Label artistLabel;
  @FXML private Label releaseDateLabel;
  @FXML private ImageView coverImageView;
  @FXML private Label coverPlaceholderLabel;
  @FXML private TextArea descriptionArea;
  @FXML private Label totalLengthLabel;
  @FXML private VBox musicListContainer;
}
