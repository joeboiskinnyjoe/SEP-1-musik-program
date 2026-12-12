package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import model.MusicList;
import model.Music;

import java.util.ArrayList;
import java.util.List;

public class AddMusicToAlbumController extends Controller
{
  private static final String SELECTED = "album-card-selected";

  @FXML private TextField searchField;
  @FXML private VBox musicListContainer;

  private MusicList album;
  private final List<Music> selectedMusic = new ArrayList<>();

  public void setAlbum(MusicList album)
  {
    this.album = album;
    reset();
  }

  @Override public void reset()
  {
    searchField.setText("");
    selectedMusic.clear();
    updateList();
  }

  private void updateList()
  {
    musicListContainer.getChildren().clear();
    if (album == null)   // init() kalder reset(), før setAlbum() er kaldt
    {
      return;
    }

    String search = searchField.getText().trim().toLowerCase();

    for (Music music : model.getAllMusic())
    {
      if (album.getMusic().contains(music))
      {
        continue;   // allerede i albummet
      }
      if (!search.isEmpty() && !music.getTitle().toLowerCase().contains(search))
      {
        continue;   // matcher ikke søgningen
      }

      Region card = viewHandler.createMusicCard(music);
      if (selectedMusic.contains(music))
      {
        card.getStyleClass().add(SELECTED);   // bevar markeringen, når listen filtreres
      }
      card.setOnMouseClicked(e -> toggleSelected(card, music));
      musicListContainer.getChildren().add(card);
    }
  }

  private void toggleSelected(Region card, Music music)
  {
    if (selectedMusic.contains(music))
    {
      selectedMusic.remove(music);
      card.getStyleClass().remove(SELECTED);
    }
    else
    {
      selectedMusic.add(music);
      card.getStyleClass().add(SELECTED);
    }
  }

  @FXML private void onSearchTyped()
  {
    updateList();
  }

  @FXML private void onAddClicked()
  {
    for (Music music : selectedMusic)
    {
      album.addMusic(music);
    }
    viewHandler.close(root);
  }

  @FXML private void onAddAllClicked()
  {
    for (Music music : model.getAllMusic())
    {
      if (!album.getMusic().contains(music))
      {
        album.addMusic(music);
      }
    }
    viewHandler.close(root);
  }
}