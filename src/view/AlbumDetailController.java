package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import model.MusicList;
import java.util.ArrayList;
import model.Music;
import model.MusicList;
import model.Song;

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
    titleLabel.setText(album.getListTitle());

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

      musicListContainer.getChildren().add(viewHandler.createMusicCard(music));
    }

    artistLabel.setText(String.join(", ", artists));
    totalLengthLabel.setText(formatLength(totalTime));

    releaseDateLabel.setText("Ukendt");
    descriptionArea.setText("");
    coverImageView.setImage(null);
    coverPlaceholderLabel.setVisible(true);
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

  @FXML private void onSettingsClicked()
  {
    viewHandler.openAlbumSettings(album);
    reset();
  }
}