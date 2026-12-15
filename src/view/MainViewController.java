package view;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import model.Music;
import model.MusicList;
import model.Tag;

public class MainViewController extends Controller
{
  @FXML private TextField searchField;
  @FXML private ScrollPane searchResultsPane;
  @FXML private VBox searchResultsContainer;
  @FXML private VBox albumListContainer;
  @FXML private VBox musicListContainer;
  @FXML private Button removeAlbumButton;

  private boolean removeAlbumMode;

  @Override public void reset()
  {
    searchField.setText("");
    showSearchResults(false);
    removeAlbumMode = false;
    removeAlbumButton.setText("Remove Album -");
    updateAlbumList();
    updateMusicList();
  }

  private void updateAlbumList()
  {
    albumListContainer.getChildren().clear();
    for (MusicList album : model.getAllAlbums())
    {
      Region card = viewHandler.createAlbumCard(album);
      if (removeAlbumMode)
      {
        card.getStyleClass().add("album-card-remove-selected");   // red border
      }
      card.setOnMouseClicked(e ->
      {
        if (removeAlbumMode)
        {
          if (viewHandler.openDeleteWarning())
          {
            model.removeAlbum(album);
          }
        }
        else
        {
          viewHandler.openAlbumDetail(album);
        }
        reset();
      });
      albumListContainer.getChildren().add(card);
    }
  }

  private void updateMusicList()
  {
    musicListContainer.getChildren().clear();
    for (Music music : model.getAllMusic())
    {
      Region card = viewHandler.createMusicCard(music);
      card.setOnMouseClicked(e ->
      {
        viewHandler.openMusicDetail(music);
        reset();
      });
      musicListContainer.getChildren().add(card);
    }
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
    for (Music music : model.searchMusic(text))
    {
      Region card = viewHandler.createMusicCard(music);
      card.setOnMouseClicked(e -> {
        viewHandler.openMusicDetail(music);
        reset();
      });
      searchResultsContainer.getChildren().add(card);
    }
    showSearchResults(true);

    for (Music tag : model.searchMusic(text))
    {
      Region card = viewHandler.createMusicCard(tag);
      card.setOnMouseClicked(e -> {
        viewHandler.openMusicDetail(tag);
        reset();
      });
      searchResultsContainer.getChildren().add(card);
    }
    showSearchResults(true);

    for (Music album : model.searchMusic(text))
    {
      Region card = viewHandler.createMusicCard(album);
      card.setOnMouseClicked(e -> {
        viewHandler.openMusicDetail(album);
        reset();
      });
      searchResultsContainer.getChildren().add(card);
    }
    showSearchResults(true);
  }

  @FXML private void onCreateAlbumClicked()
  {
    viewHandler.openAlbumSettings(null);   // null = nyt album
    reset();
  }

  // Slår "fjern album"-tilstand til/fra: i den tilstand sletter et klik på et album det
  @FXML private void onRemoveAlbumClicked()
  {
    removeAlbumMode = !removeAlbumMode;
    removeAlbumButton.setText(removeAlbumMode ? "Cancel" : "Remove Album -");
    updateAlbumList();
  }

  @FXML private void onAddMusicClicked()
  {
    viewHandler.openAddMusic();
    reset();       // listen skal opdateres, når popup'en er lukket
  }

  @FXML private void onRemoveMusicClicked()
  {
    viewHandler.openDeleteMusic(model.getAllMusic());
    reset();
  }
}