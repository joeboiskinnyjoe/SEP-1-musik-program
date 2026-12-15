package view;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import model.Location;
import model.Song;

import java.io.File;

public class AddMusicController extends Controller
{
  @FXML private TextField titleField;
  @FXML private TextField artistField;
  @FXML private TextField totalLengthField;
  @FXML private ComboBox<String> typeComboBox;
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
  @FXML private VBox typeSpecificFields;
  @FXML private Label extraField1Label;
  @FXML private Label extraField2Label;
  @FXML private TextField extraField1;
  @FXML private TextField extraField2;

  private File chosenCover;

  @Override public void reset()
  {
    titleField.setText("");
    artistField.setText("");
    totalLengthField.setText("00:00:00");
    typeComboBox.getSelectionModel().clearSelection();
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
    newSongReleaseDateField.clear();
    tagField.clear();
    extraField1.clear();
    extraField2.clear();
  }

  @FXML private void onChooseCoverClicked()
  {
    FileChooser chooser = new FileChooser();
    chooser.getExtensionFilters().add(
        new FileChooser.ExtensionFilter("Billeder", "*.png", "*.jpg",
            "*.jpeg"));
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
        throw new IllegalArgumentException("All fields must be filled out");
      }

      if (!length.matches("\\d{2}:\\d{2}:\\d{2}"))
      {
        throw new IllegalArgumentException("Length must be in hh:mm:ss format");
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

      String releaseDateText = newSongReleaseDateField.getText().trim();

      if (!releaseDateText.matches("\\d{2}/\\d{2}/\\d{4}"))
      {
        throw new IllegalArgumentException(
            "Song release date must be in DD/MM/YYYY format");
      }

      String[] dateParts = releaseDateText.split("/");

      int day = Integer.parseInt(dateParts[0]);
      int month = Integer.parseInt(dateParts[1]);
      int year = Integer.parseInt(dateParts[2]);

      model.Date creationDate = new model.Date(day, month, year);

      String genreName = newSongGenreField.getText().trim();

      model.Genre genre = new model.Genre(genreName);

      Song song = new Song(title, songLength, songArtist, creationDate, genre);

      songTable.getItems().add(song);
      updateTotalLength();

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

      updateTotalLength();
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

      String selectedType = typeComboBox.getValue();

      if (selectedType == null)
      {
        throw new IllegalArgumentException("Please select a music type");
      }

      model.Music music;

      if (selectedType.equals("CD"))
      {
        String cdType = extraField1.getText().trim();
        String authenticType = extraField2.getText().trim();

        if (cdType.isEmpty() || authenticType.isEmpty())
        {
          throw new IllegalArgumentException("Please fill out all CD fields");
        }

        music = new model.CD(title, cdType, authenticType);
      }
      else if (selectedType.equals("Vinyl"))
      {
        String color = extraField1.getText().trim();
        String songsOnSideBText = extraField2.getText().trim();

        if (color.isEmpty() || songsOnSideBText.isEmpty())
        {
          throw new IllegalArgumentException(
              "Please fill out all Vinyl fields");
        }

        int songsOnSideB = Integer.parseInt(songsOnSideBText);

        music = new model.Vinyl(title, color, songsOnSideB);
      }
      else if (selectedType.equals("CassetteTape"))
      {
        String tapeLengthText = extraField1.getText().trim();

        if (tapeLengthText.isEmpty())
        {
          throw new IllegalArgumentException("Please enter tape length");
        }

        int tapeLength = Integer.parseInt(tapeLengthText);

        music = new model.CassetteTape(title, tapeLength);
      }
      else
      {
        throw new IllegalArgumentException("Invalid music type");
      }

      String artistName = artistField.getText().trim();

      if (!artistName.isEmpty())
      {
        model.Artist artist = new model.Artist(artistName, 0, artistName);

        music.setMusicComposer(artist);
      }

      String releaseDateText = releaseDateField.getText().trim();

      if (!releaseDateText.isEmpty())
      {
        if (!releaseDateText.matches("\\d{2}/\\d{2}/\\d{4}"))
        {
          throw new IllegalArgumentException(
              "Release date must be in DD/MM/YYYY format");
        }

        String[] parts = releaseDateText.split("/");

        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        model.Date releaseDate = new model.Date(day, month, year);

        music.setMusicReleaseDate(releaseDate);
        System.out.println(
            "Release date after saving: " + music.getMusicReleaseDate());
      }
      for (Song song : songTable.getItems())
      {
        music.addSong(song);
      }

      String tagName = tagField.getText().trim();

      if (!tagName.isEmpty())
      {
        model.Tag tag = new model.Tag(tagName);
        music.setTag(tag);
      }

      // Specifics
      String specifics = specificsArea.getText().trim();
      music.setSpecifics(specifics);

      // Location of Creation
      String country = locationField.getText().trim();

      if (!country.isEmpty())
      {
        model.Location location = new model.Location(country, "");

        music.setCreationLocation(location);
      }

      // Cover Picture
      if (chosenCover != null)
      {
        music.setCoverPath(chosenCover.getAbsolutePath());
      }

      model.addMusic(music);

      viewHandler.close(root);
    }
    catch (IllegalArgumentException e)
    {
      new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
    }
  }

  @FXML private void onCancelClicked()
  {
    viewHandler.close(root);
  }

  @FXML private void onTypeChanged()
  {
    String selectedType = typeComboBox.getValue();

    if (selectedType == null)
    {
      typeSpecificFields.setVisible(false);
      typeSpecificFields.setManaged(false);
      return;
    }

    typeSpecificFields.setVisible(true);
    typeSpecificFields.setManaged(true);

    // Gør alle felter synlige som udgangspunkt
    extraField1Label.setVisible(true);
    extraField1Label.setManaged(true);

    extraField2Label.setVisible(true);
    extraField2Label.setManaged(true);

    extraField1.setVisible(true);
    extraField1.setManaged(true);

    extraField2.setVisible(true);
    extraField2.setManaged(true);

    // Ryd tidligere indtastninger
    extraField1.clear();
    extraField2.clear();

    if (selectedType.equals("CD"))
    {
      extraField1Label.setText("Type:");
      extraField2Label.setText("Authentic Type:");
    }
    else if (selectedType.equals("Vinyl"))
    {
      extraField1Label.setText("Color:");
      extraField2Label.setText("Songs on Side B:");
    }
    else if (selectedType.equals("CassetteTape"))
    {
      extraField1Label.setText("Tape Length:");

      extraField2Label.setVisible(false);
      extraField2Label.setManaged(false);

      extraField2.setVisible(false);
      extraField2.setManaged(false);
    }
  }

  private void updateTotalLength()
  {
    int totalSeconds = 0;

    for (Song song : songTable.getItems())
    {
      totalSeconds += song.getLength().getTotalTime();
    }

    int hours = totalSeconds / 3600;
    int minutes = (totalSeconds % 3600) / 60;
    int seconds = totalSeconds % 60;

    String formattedTime = String.format("%02d:%02d:%02d", hours, minutes,
        seconds);

    totalLengthField.setText(formattedTime);
  }

  private void setupTimeFormatter(TextField field)
  {
    field.setTextFormatter(new TextFormatter<>(change -> {
      String text = change.getControlNewText();

      // Fjern kolon, så vi kun arbejder med tal
      String digits = text.replace(":", "");

      // Tillad kun tal og maksimalt 6 cifre
      if (!digits.matches("\\d{0,6}"))
      {
        return null;
      }

      StringBuilder formatted = new StringBuilder();

      for (int i = 0; i < digits.length(); i++)
      {
        if (i == 2 || i == 4)
        {
          formatted.append(":");
        }

        formatted.append(digits.charAt(i));
      }

      change.setRange(0, change.getControlText().length());
      change.setText(formatted.toString());
      change.setCaretPosition(formatted.length());
      change.setAnchor(formatted.length());

      return change;
    }));
  }

  private void setupDateFormatter(TextField field)
  {
    field.setTextFormatter(new TextFormatter<>(change ->
    {
      String text = change.getControlNewText();

      // Fjern skråstreger
      String digits = text.replace("/", "");

      // Tillad kun tal og maksimalt 8 cifre
      if (!digits.matches("\\d{0,8}"))
      {
        return null;
      }

      StringBuilder formatted = new StringBuilder();

      for (int i = 0; i < digits.length(); i++)
      {
        if (i == 2 || i == 4)
        {
          formatted.append("/");
        }

        formatted.append(digits.charAt(i));
      }

      change.setRange(0, change.getControlText().length());
      change.setText(formatted.toString());

      change.setCaretPosition(formatted.length());
      change.setAnchor(formatted.length());

      return change;
    }));
  }

  @FXML public void initialize()
  {
    setupTimeFormatter(newSongLengthField);
    setupDateFormatter(releaseDateField);
    setupDateFormatter(newSongReleaseDateField);

    typeComboBox.getItems().addAll("CD", "Vinyl", "CassetteTape");

    songTitleColumn.setCellValueFactory(
        cellData -> new SimpleStringProperty(cellData.getValue().getName()));
    songArtistColumn.setCellValueFactory(cellData -> new SimpleStringProperty(
        cellData.getValue().getArtist().getStageName()));
    songLengthColumn.setCellValueFactory(cellData -> new SimpleStringProperty(
        cellData.getValue().getLength().toString()));
    songGenreColumn.setCellValueFactory(cellData -> new SimpleStringProperty(
        cellData.getValue().getGenre().getGenreName()));
    songReleaseDateColumn.setCellValueFactory(
        cellData -> new SimpleStringProperty(
            cellData.getValue().getCreationDate().toString()));
  }
}