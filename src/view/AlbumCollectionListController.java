package view;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.layout.VBox;
import model.MusicList;
import view.Controller;

import java.util.List;
import java.util.Optional;

public class AlbumCollectionListController extends Controller
{
  @FXML private VBox albumListContainer;

  @Override public void reset()
  {
    albumListContainer.getChildren().clear();

    for (MusicList album : getAlbums())
    {
      albumListContainer.getChildren().add(viewHandler.createAlbumCard(album));
    }
  }

  @FXML private void onCreateAlbumClicked()
  {
    viewHandler.openAlbumSettings(null); // null = opret nyt album
    reset();
  }

  @FXML private void onRemoveAlbumClicked()
  {
    List<MusicList> albums = getAlbums();
    if (albums.isEmpty())
    {
      return;
    }

    // Lille vindue, hvor brugeren vælger et album
    ChoiceDialog<String> dialog = new ChoiceDialog<>();
    dialog.setTitle("Remove album");
    dialog.setHeaderText("Choose the album, you want to remove");

    for (MusicList album : albums)
    {
      dialog.getItems().add(album.getListTitle());
    }

    Optional<String> choice = dialog.showAndWait();

    if (choice.isPresent())
    {
      for (MusicList album : albums)
      {
        if (album.getListTitle().equals(choice.get()))
        {
          removeAlbum(album);
          break;
        }
      }
      reset();
    }
  }


  private List<MusicList> getAlbums()
  {
    return model.getAllAlbums();
  }

  private void removeAlbum(MusicList album)
  {
    model.removeAlbum(album);
  }
}