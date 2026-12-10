package view;

import model.Song;
import viewModel.MusicDetailViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class MusicDetailController extends Controller<viewModel.MusicDetailViewModel>
{
  @FXML private Button settingsButton;

  @FXML private Label titleLabel;
  @FXML private TextField titleField;
  @FXML private Label artistLabel;
  @FXML private TextField artistField;
  @FXML private Label totalLengthLabel;
  @FXML private TextField totalLengthField;
  @FXML private Label typeLabel;
  @FXML private TextField typeField;
  @FXML private Label releaseDateLabel;
  @FXML private TextField releaseDateField;

  @FXML private ImageView coverImageView;
  @FXML private Label coverPlaceholderLabel;

  @FXML private TableView<Song> songTable;
  @FXML private TableColumn<Song, String> songTitleColumn;
  @FXML private TableColumn<Song, String> songLengthColumn;
  @FXML private TableColumn<Song, String> songArtistColumn;

  @FXML private Label genreLabel;
  @FXML private TextField genreField;
  @FXML private Label locationLabel;
  @FXML private TextField locationField;
  @FXML private Label specificsLabel;
  @FXML private TextField specificsField;

  @FXML private HBox editButtonBar;
  @FXML private Button confirmButton;
  @FXML private Button cancelButton;
}
