package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import model.Music;
import model.MusicList;
import model.Song;

import java.util.ArrayList;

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

    int totalTime = 0;
    ArrayList<String> artists = new ArrayList<>();

    for (Music music : album.getMusic())
    {
      totalTime += music.getTotalTime();

      for (Song song : music.getSongs())
      {
        if (song.getArtist() != null
            && !artists.contains(song.getArtist().getStageName()))
        {
          artists.add(song.getArtist().getStageName());
        }
      }
    }

    titleLabel.setText("Album Title: " + album.getListTitle());
    artistLabel.setText("Artist: " + String.join(", ", artists));
    totalLengthLabel.setText("Total Length: " + formatLength(totalTime));
    releaseDateLabel.setText("Release Date: Ukendt");
    coverImageView.setImage(null);
    coverPlaceholderLabel.setVisible(true);
  }

  public MusicList getAlbum()
  {
    return album;
  }

  private String formatLength(int totalSeconds)
  {
    int hours = totalSeconds / 3600;
    int minutes = (totalSeconds % 3600) / 60;
    int seconds = totalSeconds % 60;

    if (hours > 0)
    {
      return String.format("%d:%02d:%02d", hours, minutes, seconds);
    }
    return String.format("%d:%02d", minutes, seconds);
  }
}