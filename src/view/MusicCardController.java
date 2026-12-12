package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import model.Music;
import model.Song;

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

    if (music.getMusicArtist() != null)
    {
      artistLabel.setText(
          music.getMusicArtist().getStageName());
    }
    else
    {
      artistLabel.setText("-");
    }

    typeLabel.setText(music.getType());

    if (music.getMusicReleaseDate() != null)
    {
      releaseDateLabel.setText(
          music.getMusicReleaseDate().toString());
    }
    else
    {
      releaseDateLabel.setText("-");
    }

    //----------midlertidigt-----------//
    if (!music.getSongs().isEmpty())
    {
      Song firstSong = music.getSongs().get(0);

      artistLabel.setText(
          firstSong.getArtist().getStageName());

      releaseDateLabel.setText(
          firstSong.getCreationDate().toString());
    }
    else
    {
      artistLabel.setText("-");
      releaseDateLabel.setText("-");
    }
  }

  public Music getMusic()
  {
    return music;
  }
}