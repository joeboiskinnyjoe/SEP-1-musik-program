package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import model.Album;

public class AlbumCardController
{
  @FXML private ImageView coverImageView;
  @FXML private Label coverPlaceholderLabel;
  @FXML private Label titleLabel;
  @FXML private Label artistLabel;
  @FXML private Label releaseDateLabel;
  @FXML private Label totalLengthLabel;

  private Album album;

  public void setAlbum(Album album)
  {
    this.album = album;
    // TODO: fyld labels og cover ud fra albummet
  }

  public Album getAlbum()
  {
    return album;
  }
}