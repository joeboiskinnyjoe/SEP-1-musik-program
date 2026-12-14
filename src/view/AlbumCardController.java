package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import model.Date;
import model.Music;
import model.MusicList;
import model.Song;
import javafx.scene.image.Image;
import java.io.File;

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
    String coverPath = album.getCoverImagePath();

    if (coverPath != null && !coverPath.isBlank())
    {
      File file = new File(coverPath);

      if (file.isFile())
      {
        coverImageView.setImage(
            new Image(file.toURI().toString()));

        coverPlaceholderLabel.setVisible(true);
      }
    }
    titleLabel.setText(album.getListTitle());
    artistLabel.setText(String.join(", ", artists));
    totalLengthLabel.setText(formatLength(totalTime));
    releaseDateLabel.setText(getAlbumReleaseDate());
    coverImageView.setImage(null);
    coverPlaceholderLabel.setVisible(true);

    if (coverPath != null && !coverPath.isBlank())
    {
      File coverFile = new File(coverPath);

      if (coverFile.exists() && coverFile.isFile())
      {
        coverImageView.setImage(
            new Image(coverFile.toURI().toString()));

        coverPlaceholderLabel.setVisible(false);
      }
    }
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
        java.time.format.DateTimeFormatter.ofPattern(
            "dd/MM/yyyy")
    );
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