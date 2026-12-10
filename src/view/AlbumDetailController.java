package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import model.MusicList;

public class AlbumDetailController extends Controller
{
  @FXML private Label titleLabel;
  @FXML private Label artistLabel;
  @FXML private Label releaseDateLabel;
  @FXML private Label totalLengthLabel;
  @FXML private TextArea descriptionArea;
  @FXML private ImageView coverImageView;
  @FXML private Label coverPlaceholderLabel;
  @FXML private VBox musicListContainer;

  private MusicList album;

  public void setAlbum(MusicList album)
  {
    this.album = album;
    reset();
  }

  @Override public void reset()
  {
    musicListContainer.getChildren().clear();
    if (album == null)
    {
      return;
    }
    // TODO: fyld labels, beskrivelse og cover ud fra albummet
    // TODO: lav et kort pr. musik: viewHandler.createMusicCard(music)
  }

  @FXML private void onSettingsClicked()
  {
    viewHandler.openAlbumSettings(album);
    reset();
  }
}