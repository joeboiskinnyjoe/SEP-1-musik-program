package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import model.MusicList;

public class AlbumCardController
{
  @FXML private ImageView coverImageView;
  @FXML private Label coverPlaceholderLabel;
  @FXML private Label titleLabel;
  @FXML private Label artistLabel;
  @FXML private Label releaseDateLabel;
  @FXML private Label totalLengthLabel;

  private MusicList album;

  public void setAlbum(MusicList album)
  {
    this.album = album;
    // TODO: fyld labels og cover ud fra albummet
  }

  public MusicList getAlbum()
  {
    return album;
  }
}