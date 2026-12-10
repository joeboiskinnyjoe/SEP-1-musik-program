package view;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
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
  @FXML private TextField genreField;
  @FXML private TextField locationField;
  @FXML private TextArea specificsArea;
  @FXML private ImageView coverImageView;
  @FXML private Label coverPlaceholderLabel;
  @FXML private TableView<Song> songTable;
  @FXML private TextField newSongTitleField;
  @FXML private TextField newSongLengthField;
  @FXML private TextField newSongArtistField;

  private File chosenCover;

  @Override public void reset()
  {
    titleField.setText("");
    artistField.setText("");
    totalLengthField.setText("");
    typeField.setText("");
    releaseDateField.setText("");
    genreField.setText("");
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
    // TODO: valider feltet (mm:ss), opret en Song og læg den i songTable
  }

  @FXML private void onRemoveSongClicked()
  {
    // TODO: fjern den valgte række: songTable.getSelectionModel().getSelectedItem()
  }

  @FXML private void onSaveClicked()
  {
    try
    {
      // TODO: læs felterne, bed modellen om at oprette musikken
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
}