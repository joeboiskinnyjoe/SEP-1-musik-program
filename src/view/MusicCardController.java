package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import model.Music;

// Et kort er IKKE en Controller: det indlæses mange gange og får sit objekt via setMusic.
public class MusicCardController
{
  @FXML private Label titleLabel;
  @FXML private Label artistLabel;
  @FXML private Label typeLabel;
  @FXML private Label releaseDateLabel;

  private Music music;

  public void setMusic(Music music)
  {
    this.music = music;
    titleLabel.setText(music.getTitle());
    artistLabel.setText(String.valueOf(music.getArtist()));
    typeLabel.setText(music.getType());
    releaseDateLabel.setText(String.valueOf(music.getMusicReleaseDate());
  }

  public Music getMusic()
  {
    return music;
  }
}