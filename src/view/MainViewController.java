package view;

import javafx.fxml.FXML;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.List;

public class MainViewController extends Controller
{
  @FXML private TextField searchField;
  @FXML private ScrollPane searchResultsPane;
  @FXML private VBox searchResultsContainer;
  @FXML private VBox albumListContainer;
  @FXML private VBox musicListContainer;

  @Override public void reset()
  {
    searchField.setText("");
    showSearchResults(false);
    updateAlbumList();
    updateMusicList();
  }

  private void updateAlbumList()
  {
    albumListContainer.getChildren().clear();
    // TODO: hent albums fra modellen og lav et kort til hvert album:
    //   Region card = viewHandler.createAlbumCard(album);
    //   card.setOnMouseClicked(e -> viewHandler.openAlbumDetail(album));
    //   albumListContainer.getChildren().add(card);
  }

  private void updateMusicList()
  {
    musicListContainer.getChildren().clear();
    // TODO: samme princip som ovenfor med viewHandler.createMusicCard(music)
    //   og viewHandler.openMusicDetail(music)
  }

  private void showSearchResults(boolean show)
  {
    searchResultsPane.setVisible(show);
    searchResultsPane.setManaged(show);
  }

  @FXML private void onSearchTyped()
  {
    String text = searchField.getText().trim();
    searchResultsContainer.getChildren().clear();
    if (text.isEmpty())
    {
      showSearchResults(false);
      return;
    }
    // TODO: bed modellen om at søge og lav kort til resultaterne
    showSearchResults(true);
  }

  @FXML private void onCreateAlbumClicked()
  {
    viewHandler.openAlbumSettings(null);   // null = nyt album
    reset();
  }

  @FXML private void onRemoveAlbumClicked()
  {
    // TODO: hvilket album skal fjernes? Brug viewHandler.openDeleteWarning()
    reset();
  }

  @FXML private void onAddMusicClicked()
  {
    viewHandler.openAddMusic();
    reset();       // listen skal opdateres, når popup'en er lukket
  }

  @FXML private void onRemoveMusicClicked()
  {
    // TODO: hent al musik fra modellen i stedet for den tomme liste
    viewHandler.openDeleteMusic(List.of());
    reset();
  }
}