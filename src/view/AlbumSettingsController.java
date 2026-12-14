package view;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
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
    if (album != null)
    {
      // Rediger eksisterende album
      albumNameField.setText(album.getListTitle());

      albumDescriptionArea.setText(
          album.getDescription() == null
              ? ""
              : album.getDescription()
      );

      if (album.getCoverImagePath() != null)
      {
        showCover(new File(album.getCoverImagePath()));
      }
      else
      {
        coverImageView.setImage(null);
        coverPlaceholderLabel.setVisible(true);
      }
    }
    else
    {
      // Opret nyt album
      albumNameField.setText("");
      albumDescriptionArea.setText("");

      coverImageView.setImage(null);
      coverPlaceholderLabel.setVisible(true);
    }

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

  @FXML private void onAddMusicClicked()
  {
    if (album == null)
    {
      showMessage("Save the album first, before you add music to it.");
      return;
    }
    viewHandler.openAddMusicToAlbum(album);
    viewHandler.refreshMainView();
  }

  @FXML private void onRemoveMusicClicked()
  {
    if (album == null)
    {
      showMessage("Save the album first, before you remove music to it.");
      return;
    }
    viewHandler.openRemoveMusicFromAlbum(album, List.copyOf(album.getMusic()));
    viewHandler.refreshMainView();
  }

  @FXML private void onConfirmClicked()
  {
    String name = albumNameField.getText().trim();

    if (name.isEmpty())
    {
      showMessage("The album must have a name.");
      return;
    }

    // To albums må ikke hedde det samme
    for (MusicList other : model.getAllAlbums())
    {
      if (other != album && other.getListTitle().equalsIgnoreCase(name))
      {
        showMessage("There is already an album with this name.");
        return;
      }
    }

    if (album == null)
    {
      album = new MusicList(name);
      model.addAlbum(album);
    }
    else
    {
      album.setListTitle(name);
    }

    album.setDescription(albumDescriptionArea.getText());

    if (chosenCover != null)
    {
      album.setCoverImagePath(chosenCover.getAbsolutePath());
    }

    viewHandler.close(root);
  }


  @FXML private void onCancelClicked()
  {
    viewHandler.close(root);
  }
  @FXML private void onSaveClicked()
  {
    String titlen = albumNameField.getText();
    if (titlen.isBlank())
    {
      return; // et album skal have en titel
    }

    if (album == null)
    {
      model.addAlbum(new MusicList(titlen)); // nyt album
    }
    else
    {
      album.setListTitle(titlen); // ret et eksisterende album
    }

    viewHandler.close(root);
  }
  private void showCover(File file)
  {
    coverImageView.setImage(new Image(file.toURI().toString()));
    coverPlaceholderLabel.setVisible(true);
  }
  private void showMessage(String text)
  {
    new Alert(Alert.AlertType.INFORMATION, text).showAndWait();
  }
}