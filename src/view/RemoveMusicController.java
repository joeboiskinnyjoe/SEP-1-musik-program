package view;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import model.Music;
import model.MusicList;

import java.util.ArrayList;
import java.util.List;

// Bruges til både "fjern fra album" og "slet fra programmet".
// Forskellen er kun, hvilken liste der vises, og hvilken advarsel der bagefter åbnes.
public class RemoveMusicController extends Controller
{
  private static final String MARKED = "album-card-remove-selected";

  @FXML private VBox musicListContainer;

  private List<Music> musicList = new ArrayList<>();
  private MusicList album;               // bruges kun, når removeFromAlbumOnly er true
  private boolean removeFromAlbumOnly;   // true = fjern fra album, false = slet fra programmet
  private final List<Music> selectedMusic = new ArrayList<>();

  public void setup(List<Music> musicList, MusicList album, boolean removeFromAlbumOnly)
  {
    if (removeFromAlbumOnly && album == null)
    {
      throw new IllegalArgumentException("Der skal angives et album, når musik fjernes fra et album");
    }
    this.musicList = musicList;
    this.album = album;
    this.removeFromAlbumOnly = removeFromAlbumOnly;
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

    boolean confirmed = removeFromAlbumOnly
        ? viewHandler.openRemoveMusicWarning()   // fjernes kun fra albummet
        : viewHandler.openDeleteWarning();       // slettes fra hele programmet
    if (!confirmed)
    {
      return;
    }

    try
    {
      if (removeFromAlbumOnly)
      {
        model.removeMusicFromAlbum(album, selectedMusic);
      }
      else
      {
        model.removeMusic(selectedMusic);
      }
      viewHandler.close(root);
    }
    catch (IllegalStateException e)      // fx. hvis gemning til filen fejlede
    {
      new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
    }
  }

  @FXML private void onCancelClicked()
  {
    viewHandler.close(root);
  }
}