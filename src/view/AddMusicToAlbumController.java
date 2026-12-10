package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import model.MusicList;
import model.Music;

import java.util.ArrayList;
import java.util.List;

public class AddMusicToAlbumController extends Controller
{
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
    // TODO: lav et kort pr. musik (evt. filtreret på searchField)
    //   Klik på et kort: tilføj/fjern i selectedMusic og skift CSS-klasse
    //   "album-card-selected" på kortet.
  }

  @FXML private void onSearchTyped()
  {
    updateList();
  }

  @FXML private void onAddClicked()
  {
    // TODO: tilføj selectedMusic til album via modellen
    viewHandler.close(root);
  }

  @FXML private void onAddAllClicked()
  {
    // TODO: tilføj al musik (som ikke allerede er i albummet) til album
    viewHandler.close(root);
  }
}