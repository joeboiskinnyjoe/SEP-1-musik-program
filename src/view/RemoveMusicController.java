package view;

import javafx.fxml.FXML;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import model.MusicList;
import model.Music;

import java.util.ArrayList;
import java.util.List;

// Bruges til både "fjern fra album" og "slet fra programmet".
// Forskellen er kun, hvilken liste der vises, og hvilken advarsel der bagefter åbnes.
public class RemoveMusicController extends Controller
{
  private static final String MARKED = "album-card-remove-selected";

  @FXML private VBox musicListContainer;

  private List<Music> musicList = new ArrayList<>();
  private MusicList album;       // null = slet fra hele programmet
  private final List<Music> selectedMusic = new ArrayList<>();

  public void setup(List<Music> musicList, MusicList album)
  {
    this.musicList = musicList;
    this.album = album;
    reset();
  }

  @Override public void reset()
  {
    selectedMusic.clear();
    updateList();
  }

  private void updateList()
  {
    musicListContainer.getChildren().clear();
    for (Music music : musicList)
    {
      Region card = viewHandler.createMusicCard(music);
      card.setOnMouseClicked(e -> toggleMarked(card, music));
      musicListContainer.getChildren().add(card);
    }
  }

  // Her markeres kortet, i modsætning til i hovedvinduet, hvor et klik åbner detaljer
  private void toggleMarked(Region card, Music music)
  {
    if (selectedMusic.contains(music))
    {
      selectedMusic.remove(music);
      card.getStyleClass().remove(MARKED);
    }
    else
    {
      selectedMusic.add(music);
      card.getStyleClass().add(MARKED);
    }
  }

  @FXML private void onRemoveSelectedClicked()
  {
    if (selectedMusic.isEmpty())
    {
      return;
    }
    boolean confirmed;
    if (album != null)
    {
      confirmed = viewHandler.openRemoveMusicWarning();   // fjernes kun fra albummet
    }
    else
    {
      confirmed = viewHandler.openDeleteWarning();        // slettes fra hele programmet
    }
    if (confirmed)
    {
      List<Music> musicToRemove = new ArrayList<>(selectedMusic);
        if(album != null)
        {
          for (Music music : musicToRemove)
          {
            album.removeMusic(music);
          }
        }
        else
        {
          model.removeMusic(musicToRemove);
        }
      //       album == null: slet selectedMusic fra programmet via modellen
      viewHandler.close(root);
    }
  }

  @FXML private void onCancelClicked()
  {
    viewHandler.close(root);
  }
}