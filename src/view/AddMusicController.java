package view;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import model.Song;

import java.io.File;

public class AddMusicController extends Controller
{
  @FXML private TextField titleField;
  @FXML private TextField artistField;
  @FXML private TextField totalLengthField;
  @FXML private TextField typeField;
  @FXML private TextField releaseDateField;
  @FXML private TextField newSongGenreField;
  @FXML private TextField locationField;
  @FXML private TextArea specificsArea;
  @FXML private ImageView coverImageView;
  @FXML private Label coverPlaceholderLabel;
  @FXML private TableView<Song> songTable;
  @FXML private TextField newSongTitleField;
  @FXML private TextField newSongLengthField;
  @FXML private TextField newSongArtistField;
  @FXML private TableColumn<Song, String> songReleaseDateColumn;
  @FXML private TextField newSongReleaseDateField;
  @FXML private TextField tagField;
  @FXML private TableColumn<Song, String> songTitleColumn;
  @FXML private TableColumn<Song, String> songArtistColumn;
  @FXML private TableColumn<Song, String> songLengthColumn;
  @FXML private TableColumn<Song, String> songGenreColumn;

  private File chosenCover;

  @Override public void reset()
  {
    titleField.setText("");
    artistField.setText("");
    totalLengthField.setText("");
    typeField.setText("");
    releaseDateField.setText("");
    newSongGenreField.setText("");
    locationField.setText("");
    specificsArea.setText("");
    newSongTitleField.setText("");
    newSongLengthField.setText("");
    newSongArtistField.setText("");
    songTable.getItems().clear();
    coverImageView.setImage(null);
    coverPlaceholderLabel.setVisible(true);
    chosenCover = null;
  }

  @FXML private void onChooseCoverClicked()
  {
    FileChooser chooser = new FileChooser();
    chooser.getExtensionFilters().add(
        new FileChooser.ExtensionFilter("Billeder", "*.png", "*.jpg", "*.jpeg"));
    File file = chooser.showOpenDialog(root.getScene().getWindow());
    if (file != null)
    {
      chosenCover = file;
      coverImageView.setImage(new Image(file.toURI().toString()));
      coverPlaceholderLabel.setVisible(false);
    }
  }

  @FXML private void onAddSongClicked()
  {
    try
    {
      String title = newSongTitleField.getText().trim();
      String length = newSongLengthField.getText().trim();
      String artist = newSongArtistField.getText().trim();


      if (title.isEmpty() || length.isEmpty() || artist.isEmpty())
      {
        throw new IllegalArgumentException(
            "All fields must be filled out");
      }

      if (!length.matches("\\d{2}:\\d{2}:\\d{2}"))
      {
        throw new IllegalArgumentException(
            "Length must be in hh:mm:ss format");
      }

      String[] parts = length.split(":");

      int hours = Integer.parseInt(parts[0]);
      int minutes = Integer.parseInt(parts[1]);
      int seconds = Integer.parseInt(parts[2]);

      if (minutes > 59 || seconds > 59)
      {
        throw new IllegalArgumentException("Invalid song length");
      }


      model.Time songLength = new model.Time(seconds, minutes, hours);

      model.Artist songArtist = new model.Artist(artist, 0, artist);

      model.Date creationDate = new model.Date(11, 12, 2026);

      String genreName = newSongGenreField.getText().trim();

      model.Genre genre = new model.Genre(genreName);

      Song song = new Song(title, songLength, songArtist, creationDate, genre);

      songTable.getItems().add(song);

      newSongTitleField.clear();
      newSongLengthField.clear();
      newSongArtistField.clear();
      newSongGenreField.clear();
      newSongReleaseDateField.clear();
    }
    catch (IllegalArgumentException e)
    {
      new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
    }
  }

  @FXML private void onRemoveSongClicked()
  {
    Song selectedSong = songTable.getSelectionModel().getSelectedItem();

    if (selectedSong != null)
    {
      songTable.getItems().remove(selectedSong);
    }
    else
    {
      new Alert(Alert.AlertType.WARNING,
          "Please select a song to remove").showAndWait();
    }
  }

  @FXML private void onSaveClicked()
  {
    try
    {
      String title = titleField.getText().trim();

      if (title.isEmpty())
      {
        throw new IllegalArgumentException("Title cannot be empty");
      }

      model.Music music = new model.Music(title);

      for (Song song : songTable.getItems())
      {
        music.addSong(song);
      }

      model.addMusic(music);

      viewHandler.close(root);
    }
    catch (IllegalArgumentException e)
    {
      new Alert(Alert.AlertType.ERROR, e.getMessage())
          .showAndWait();
    }
  }

  @FXML private void onCancelClicked()
  {
    viewHandler.close(root);
  }

  @FXML
  public void initialize()
  {
    songTitleColumn.setCellValueFactory(
        cellData -> new SimpleStringProperty(
            cellData.getValue().getName()));
    songArtistColumn.setCellValueFactory(
        cellData -> new SimpleStringProperty(
            cellData.getValue().getArtist().getStageName()));
    songLengthColumn.setCellValueFactory(
        cellData -> new SimpleStringProperty(
            cellData.getValue().getLength().toString()));
    songGenreColumn.setCellValueFactory(
        cellData -> new SimpleStringProperty(
            cellData.getValue().getGenre().getGenreName()));
    songReleaseDateColumn.setCellValueFactory(
        cellData -> new SimpleStringProperty(
            cellData.getValue().getCreationDate().toString()));
  }
}