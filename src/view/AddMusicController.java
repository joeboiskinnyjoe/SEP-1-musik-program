package view;

import model.Song;
import viewmModel.AddMusicViewModel;

import javax.swing.table.TableColumn;
import javax.swing.text.TableView;
import javax.swing.text.html.ImageView;
import java.awt.*;

public class AddMusicController extends Controller<viewModel.AddMusicViewModel>
{
  @FXML private TextField titleField;
  @FXML private TextField artistField;
  @FXML private TextField totalLengthField;
  @FXML private TextField typeField;
  @FXML private TextField releaseDateField;

  @FXML private ImageView coverImageView;
  @FXML private Label coverPlaceholderLabel;
  @FXML private Button chooseCoverButton;

  @FXML private TableView<Song> songTable;
  @FXML private TableColumn<Song, String> songTitleColumn;
  @FXML private TableColumn<Song, String> songLengthColumn;
  @FXML private TableColumn<Song, String> songArtistColumn;
  @FXML private TextField newSongTitleField;
  @FXML private TextField newSongLengthField;
  @FXML private TextField newSongArtistField;
  @FXML private Button addSongButton;
  @FXML private Button removeSongButton;

  @FXML private TextField genreField;
  @FXML private TextField locationField;
  @FXML private TextArea specificsArea;

  @FXML private Button saveButton;
  @FXML private Button cancelButton;
}
