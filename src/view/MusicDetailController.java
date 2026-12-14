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
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.TableColumn;
import javafx.collections.FXCollections;
import javafx.scene.layout.VBox;
import model.Vinyl;
import model.CD;
import model.CassetteTape;
import javafx.scene.image.Image;
import java.io.File;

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
  @FXML private Label tagLabel;
  @FXML private TextField tagField;
  @FXML private Label locationLabel;
  @FXML private TextField locationField;
  @FXML private Label specificsLabel;
  @FXML private TextField specificsField;
  @FXML private ImageView coverImageView;
  @FXML private Label coverPlaceholderLabel;
  @FXML private TableView<Song> songTable;
  @FXML private TableColumn<Song, String> songTitleColumn;
  @FXML private TableColumn<Song, String> songLengthColumn;
  @FXML private TableColumn<Song, String> songArtistColumn;
  @FXML private TableColumn<Song, String> songGenreColumn;
  @FXML private TableColumn<Song, String> songReleaseDateColumn;
  @FXML private HBox editButtonBar;
  @FXML private VBox typeSpecificFields;
  @FXML private Label extraField1Label;
  @FXML private Label extraField2Label;
  @FXML private Label extraField1Value;
  @FXML private Label extraField2Value;
  @FXML private TextField extraField1;
  @FXML private TextField extraField2;


  private Music music;

  public void setMusic(Music music)
  {
    this.music = music;
    reset();
  }

  @Override public void reset()
  {
    if (music == null)
    {
      return;
    }

    // Title
    titleLabel.setText(music.getTitle());

    int totalSeconds = music.getTotalTime();

    int hours = totalSeconds / 3600;
    int minutes = (totalSeconds % 3600) / 60;
    int seconds = totalSeconds % 60;

    String formattedTime = String.format(
        "%02d:%02d:%02d",
        hours,
        minutes,
        seconds
    );

    totalLengthLabel.setText(formattedTime);

    // Artist
    if (music.getMusicComposer() != null)
    {
      artistLabel.setText(
          music.getMusicComposer().getStageName());
    }
    else
    {
      artistLabel.setText("-");
    }

    // Type
    typeLabel.setText(
        music.getClass().getSimpleName());

    // Tag
    if (music.getTag() != null)
    {
      tagLabel.setText(music.getTag().getTag());
    }
    else
    {
      tagLabel.setText("-");
    }

    // Release Date
    if (music.getMusicReleaseDate() != null)
    {
      releaseDateLabel.setText(
          music.getMusicReleaseDate().toString());
    }
    else
    {
      releaseDateLabel.setText("-");
    }
    if (music.getCoverPath() != null)
    {
      coverImageView.setImage(
              new Image(new File(music.getCoverPath()).toURI().toString()));
      coverPlaceholderLabel.setVisible(false);
    }
    else
    {
      coverImageView.setImage(null);
      coverPlaceholderLabel.setVisible(true);
    }
    songTable.setItems(
        FXCollections.observableArrayList(music.getSongs())
    );
    updateTypeSpecificFields();

    setEditMode(false);
    if (music.getCreationLocation() != null)
    {
      locationLabel.setText(
          music.getCreationLocation().getCountry());
    }
    else
    {
      locationLabel.setText("-");
    }
    if (music.getSpecifics() != null &&
        !music.getSpecifics().isBlank())
    {
      specificsLabel.setText(music.getSpecifics());
    }
    else
    {
      specificsLabel.setText("-");
    }
  }

  // Skifter mellem visning (labels) og redigering (tekstfelter)
  private void setEditMode(boolean edit)
  {
    switchPair(titleLabel, titleField, edit);
    switchPair(artistLabel, artistField, edit);
    switchPair(totalLengthLabel, totalLengthField, edit);
    switchPair(typeLabel, typeField, edit);
    switchPair(releaseDateLabel, releaseDateField, edit);
    switchPair(tagLabel, tagField, edit);
    switchPair(locationLabel, locationField, edit);
    switchPair(specificsLabel, specificsField, edit);
    editButtonBar.setVisible(edit);
    editButtonBar.setManaged(edit);

    if (music != null && typeSpecificFields.isVisible())
    {
      extraField1Value.setVisible(!edit);
      extraField1Value.setManaged(!edit);

      extraField1.setVisible(edit);
      extraField1.setManaged(edit);

      if (edit)
      {
        extraField1.setText(extraField1Value.getText());
      }

      boolean hasSecondField =
          !(music instanceof model.CassetteTape);

      extraField2Value.setVisible(!edit && hasSecondField);
      extraField2Value.setManaged(!edit && hasSecondField);

      extraField2.setVisible(edit && hasSecondField);
      extraField2.setManaged(edit && hasSecondField);

      if (edit && hasSecondField)
      {
        extraField2.setText(extraField2Value.getText());
      }
    }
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

  @FXML
  private void onSettingsClicked()
  {
    setEditMode(true);

    if (music.getTag() == null)
    {
      tagField.clear();
    }

    if (music.getMusicReleaseDate() != null)
    {
      model.Date date = music.getMusicReleaseDate();

      releaseDateField.setText(
          String.format("%02d/%02d/%04d",
              date.getDay(),
              date.getMonth(),
              date.getYear())
      );
    }
    else
    {
      releaseDateField.clear();
    }
  }


  @FXML
  private void onConfirmClicked()
  {
    try
    {
      String title = titleField.getText().trim();

      if (title.isEmpty())
      {
        throw new IllegalArgumentException(
            "Music must have a title.");
      }

      String value1 = extraField1.getText().trim();
      String value2 = extraField2.getText().trim();

      // Valider og gem type-specifikke oplysninger
      if (music instanceof model.Vinyl vinyl)
      {
        if (value1.isEmpty() || value2.isEmpty())
        {
          throw new IllegalArgumentException(
              "Please fill out all Vinyl fields.");
        }

        int songsOnSideB = Integer.parseInt(value2);

        if (songsOnSideB < 0)
        {
          throw new IllegalArgumentException(
              "Songs on Side B cannot be negative.");
        }

        vinyl.setColor(value1);
        vinyl.setSongsOnSideB(songsOnSideB);
      }
      else if (music instanceof model.CD cd)
      {
        if (value1.isEmpty() || value2.isEmpty())
        {
          throw new IllegalArgumentException(
              "Please fill out all CD fields.");
        }

        cd.setType(value1);
        cd.setAuthenticType(value2);
      }
      else if (music instanceof model.CassetteTape cassette)
      {
        if (value1.isEmpty())
        {
          throw new IllegalArgumentException(
              "Please enter Tape Length.");
        }

        int tapeLength = Integer.parseInt(value1);

        if (tapeLength <= 0)
        {
          throw new IllegalArgumentException(
              "Tape Length must be greater than 0.");
        }

        cassette.setTapeLength(tapeLength);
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

        model.Date newReleaseDate =
            new model.Date(day, month, year);

        music.setMusicReleaseDate(newReleaseDate);
      }

      String artistName = artistField.getText().trim();

      if (artistName.isEmpty())
      {
        throw new IllegalArgumentException(
            "Artist cannot be empty.");
      }

      model.Artist artist =
          new model.Artist(artistName, 0, artistName);

      music.setMusicComposer(artist);

      String tagName = tagField.getText().trim();

      if (!tagName.isEmpty())
      {
        model.Tag tag = new model.Tag(tagName);
        music.setTag(tag);
      }
      else
      {
        music.removeTag();
      }

      music.setTitle(title);

      reset();
    }
    catch (NumberFormatException e)
    {
      new Alert(
          Alert.AlertType.ERROR,
          "Please enter a valid number."
      ).showAndWait();
    }
    catch (IllegalArgumentException e)
    {
      new Alert(
          Alert.AlertType.ERROR,
          e.getMessage()
      ).showAndWait();
    }
  }

  @FXML private void onCancelClicked()
  {
    setEditMode(false);
  }
  private void updateTypeSpecificFields()
  {
    typeSpecificFields.setVisible(true);
    typeSpecificFields.setManaged(true);

    extraField1Label.setVisible(true);
    extraField1Label.setManaged(true);

    extraField1Value.setVisible(true);
    extraField1Value.setManaged(true);

    extraField2Label.setVisible(true);
    extraField2Label.setManaged(true);

    extraField2Value.setVisible(true);
    extraField2Value.setManaged(true);

    if (music instanceof Vinyl vinyl)
    {
      extraField1Label.setText("Color:");
      extraField1Value.setText(vinyl.getColor());

      extraField2Label.setText("Songs on Side B:");
      extraField2Value.setText(
          String.valueOf(vinyl.getSongsOnSideB()));
    }
    else if (music instanceof CD cd)
    {
      extraField1Label.setText("Type:");
      extraField1Value.setText(cd.getType());

      extraField2Label.setText("Authentic Type:");
      extraField2Value.setText(cd.getAuthenticType());
    }
    else if (music instanceof CassetteTape cassette)
    {
      extraField1Label.setText("Tape Length:");
      extraField1Value.setText(
          String.valueOf(cassette.getTapeLength()));

      extraField2Label.setVisible(false);
      extraField2Label.setManaged(false);

      extraField2Value.setVisible(false);
      extraField2Value.setManaged(false);
    }
    else
    {
      typeSpecificFields.setVisible(false);
      typeSpecificFields.setManaged(false);
    }
  }

  @FXML
  public void initialize()
  {
    songTitleColumn.setCellValueFactory(
        cellData -> new SimpleStringProperty(
            cellData.getValue().getName()));

    songLengthColumn.setCellValueFactory(
        cellData -> new SimpleStringProperty(
            cellData.getValue().getLength().toString()));

    songArtistColumn.setCellValueFactory(
        cellData -> new SimpleStringProperty(
            cellData.getValue().getArtist().getStageName()));

    songGenreColumn.setCellValueFactory(
        cellData -> new SimpleStringProperty(
            cellData.getValue().getGenre().getGenreName()));

    songReleaseDateColumn.setCellValueFactory(
        cellData -> new SimpleStringProperty(
            cellData.getValue().getCreationDate().toString()));
  }
}