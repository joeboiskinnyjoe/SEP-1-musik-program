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
import javafx.scene.image.Image;
import java.io.File;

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
    String coverPath = album.getCoverImagePath();

    if (coverPath != null && !coverPath.isBlank())
    {
      File file = new File(coverPath);

      if (file.isFile())
      {
        coverImageView.setImage(
            new Image(file.toURI().toString()));

        coverPlaceholderLabel.setVisible(false);
      }
    }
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
    if (album.getDescription() != null &&
        !album.getDescription().isBlank())
    {
      descriptionArea.setText(album.getDescription());
    }
    else
    {
      descriptionArea.setText("-");
    }
    artistLabel.setText(String.join(", ", artists));
    totalLengthLabel.setText(formatLength(totalTime));

    releaseDateLabel.setText(getAlbumReleaseDate());
    descriptionArea.setText("");
    coverImageView.setImage(null);
    coverPlaceholderLabel.setVisible(true);
  }
  private String getAlbumReleaseDate()
  {
    if (album == null || album.getMusic().isEmpty())
    {
      return "Ukendt";
    }

    java.time.LocalDate earliestDate = null;

    for (Music music : album.getMusic())
    {
      if (music.getMusicReleaseDate() != null)
      {
        model.Date date = music.getMusicReleaseDate();

        java.time.LocalDate releaseDate =
            java.time.LocalDate.of(
                date.getYear(),
                date.getMonth(),
                date.getDay()
            );

        if (earliestDate == null ||
            releaseDate.isBefore(earliestDate))
        {
          earliestDate = releaseDate;
        }
      }
    }

    if (earliestDate == null)
    {
      return "Ukendt";
    }

    return earliestDate.format(
        java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")
    );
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
    if (album == null)
    {
      return;
    }
    viewHandler.openAlbumSettings(album);
    reset();
  }
}