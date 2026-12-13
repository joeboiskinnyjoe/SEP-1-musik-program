package view;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import model.Music;
import model.Song;

public class MusicDetailController extends Controller
{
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
  @FXML private Label genreLabel;
  @FXML private TextField genreField;
  @FXML private Label locationLabel;
  @FXML private TextField locationField;
  @FXML private Label specificsLabel;
  @FXML private TextField specificsField;
  @FXML private ImageView coverImageView;
  @FXML private Label coverPlaceholderLabel;
  @FXML private TableView<Song> songTable;
  @FXML private HBox editButtonBar;

  private Music music;

  public void setMusic(Music music)
  {
    this.music = music;
    reset();
  }

  @Override public void reset()
  {
    setEditMode(false);
    if (music == null)
    {
      return;
    }
    titleLabel.setText(music.getTitle());
    typeLabel.setText(music.getType());
    // TODO: artist, længde, udgivelsesdato, genre, sted, specifics, cover og sangtabel
  }

  // Skifter mellem visning (labels) og redigering (tekstfelter)
  private void setEditMode(boolean edit)
  {
    switchPair(titleLabel, titleField, edit);
    switchPair(artistLabel, artistField, edit);
    switchPair(totalLengthLabel, totalLengthField, edit);
    switchPair(typeLabel, typeField, edit);
    switchPair(releaseDateLabel, releaseDateField, edit);
    switchPair(genreLabel, genreField, edit);
    switchPair(locationLabel, locationField, edit);
    switchPair(specificsLabel, specificsField, edit);
    editButtonBar.setVisible(edit);
    editButtonBar.setManaged(edit);
  }

  private void switchPair(Label label, TextField field, boolean edit)
  {
    if (edit)
    {
      field.setText(label.getText());   // start med den nuværende tekst
    }
    label.setVisible(!edit);
    label.setManaged(!edit);
    field.setVisible(edit);
    field.setManaged(edit);
  }

  @FXML private void onSettingsClicked()
  {
    setEditMode(true);
  }

  @FXML private void onConfirmClicked()
  {
    String title = titleField.getText().trim();
    if (title.isEmpty())
    {
      new Alert(Alert.AlertType.INFORMATION,
          "Music must have a titel.").showAndWait();
      return;
    }
    music.setTitle(title);
    reset();
  }

  @FXML private void onCancelClicked()
  {
    setEditMode(false);
  }
}