package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import model.MusicList;

import java.io.File;
import java.util.List;

public class AlbumSettingsController extends Controller
{
  @FXML private TextField albumNameField;
  @FXML private TextArea albumDescriptionArea;
  @FXML private ImageView coverImageView;
  @FXML private Label coverPlaceholderLabel;

  private MusicList album;          // null = der oprettes et nyt album
  private File chosenCover;

  public void setAlbum(MusicList album)
  {
    this.album = album;
    reset();
  }

  @Override public void reset()
  {
    albumNameField.setText("");
    albumDescriptionArea.setText("");
    coverImageView.setImage(null);
    coverPlaceholderLabel.setVisible(true);
    chosenCover = null;
    // TODO: hvis album != null, så fyld felterne ud fra albummet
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

  @FXML private void onAddMusicClicked()
  {
    viewHandler.openAddMusicToAlbum(album);
  }

  @FXML private void onRemoveMusicClicked()
  {
    // TODO: hent kun albummets musik fra modellen i stedet for den tomme liste
    viewHandler.openRemoveMusicFromAlbum(album, List.of());
  }

  @FXML private void onConfirmClicked()
  {
    // TODO: valider navnet, bed modellen om at oprette/opdatere albummet
    viewHandler.close(root);
  }

  @FXML private void onCancelClicked()
  {
    viewHandler.close(root);
  }
}