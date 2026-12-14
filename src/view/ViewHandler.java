package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.MusicList;
import model.Music;
import modelManager.MusicModelManager;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

// Bemærk: et "album" i GUI'en er et MusicList-objekt i modellen.
public class ViewHandler
{
  private final MusicModelManager model;
  private final Scene mainScene;
  private final Deque<Stage> openPopups = new ArrayDeque<>();
  private Stage primaryStage;
  private MainViewController mainViewController;

  public ViewHandler(MusicModelManager model)
  {
    this.model = model;
    this.mainScene = new Scene(new Region());
  }

  public void start(Stage primaryStage)
  {
    this.primaryStage = primaryStage;
    openMainView();
  }

  // ---------- Hovedvinduet ----------

  public void openMainView()
  {
    if (mainViewController == null)
    {
      mainViewController = loadController("MainView.fxml");
    }
    else
    {
      mainViewController.reset();
    }
    Region root = mainViewController.getRoot();
    mainScene.setRoot(root);
    primaryStage.setTitle(titleOf(root));
    primaryStage.setScene(mainScene);
    primaryStage.setWidth(root.getPrefWidth());
    primaryStage.setHeight(root.getPrefHeight());
    primaryStage.show();
  }

  // ---------- Popup-vinduer (hver gang et nyt vindue) ----------

  public void openMusicDetail(Music music)
  {
    MusicDetailController controller = loadController("MusicDetailView.fxml");
    controller.setMusic(music);
    showPopup(controller.getRoot());
  }

  public void openAlbumDetail(MusicList album)
  {
    AlbumDetailController controller = loadController("AlbumDetailView.fxml");
    controller.setAlbum(album);
    showPopup(controller.getRoot());
  }

  public void openAlbumSettings(MusicList album)   // album == null: opret nyt album
  {
    AlbumSettingsController controller = loadController("AlbumSettingsView.fxml");
    controller.setAlbum(album);
    showPopup(controller.getRoot());
  }

  public void openAddMusic()
  {
    AddMusicController controller = loadController("AddMusicView.fxml");
    showPopup(controller.getRoot());
  }

  public void openAddMusicToAlbum(MusicList album)
  {
    AddMusicToAlbumController controller = loadController("AddMusicToAlbumView.fxml");
    controller.setAlbum(album);
    showPopup(controller.getRoot());
  }

  // Markér musik, der skal fjernes fra ét album (kun albummets musik vises)
  public void openRemoveMusicFromAlbum(MusicList album, List<Music> albumMusic)
  {
    RemoveMusicController controller = loadController("RemoveMusicView.fxml");
    controller.setup(albumMusic, album);
    showPopup(controller.getRoot());
  }

  // Markér musik, der skal slettes helt fra programmet (al musik vises)
  public void openDeleteMusic(List<Music> allMusic)
  {
    RemoveMusicController controller = loadController("RemoveMusicView.fxml");
    controller.setup(allMusic, null);
    showPopup(controller.getRoot());
  }

  // Advarsel: musik fjernes fra et album. Returnerer true, hvis brugeren bekræfter.
  public boolean openRemoveMusicWarning()
  {
    RemoveMusicWarningController controller = loadController("RemoveMusicWarningView.fxml");
    showPopup(controller.getRoot());
    return controller.isConfirmed();
  }

  // Advarsel: musik slettes fra hele programmet. Returnerer true, hvis brugeren trykkede Delete.
  public boolean openDeleteWarning()
  {
    DeleteWarningController controller = loadController("DeleteWarningView.fxml");
    showPopup(controller.getRoot());
    return controller.isConfirmed();
  }

  // Lukker det vindue, som den givne root sidder i
  public void close(Region root)
  {
    if (root.getScene() != null)
    {
      root.getScene().getWindow().hide();
    }
  }

  // ---------- Kort (indlæses mange gange, ét pr. objekt) ----------

  public Region createMusicCard(Music music)
  {
    try
    {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("MusicCardView.fxml"));
      Region card = loader.load();
      MusicCardController controller = loader.getController();
      controller.setMusic(music);

      card.setOnMouseClicked(event ->
      {
        openMusicDetail(music);
      });

      return card;
    }
    catch (IOException e)
    {
      throw new IllegalStateException("Kunne ikke indlæse MusicCardView.fxml", e);
    }
  }

  public Region createAlbumCard(MusicList album)
  {
    try
    {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("AlbumCardView.fxml"));
      Region card = loader.load();
      AlbumCardController controller = loader.getController();
      controller.setAlbum(album);
      return card;
    }
    catch (IOException e)
    {
      throw new IllegalStateException("Kunne ikke indlæse AlbumCardView.fxml", e);
    }
  }

  // ---------- Hjælpemetoder ----------

  private <T extends Controller> T loadController(String fxmlFile)
  {
    try
    {
      FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
      Region root = loader.load();
      T controller = loader.getController();
      controller.init(this, model, root);
      return controller;
    }
    catch (IOException e)
    {
      throw new IllegalStateException("Kunne ikke indlæse " + fxmlFile, e);
    }
  }

  private void showPopup(Region root)
  {
    Stage popup = new Stage();
    // Ejeren er det øverste åbne popup-vindue, ellers hovedvinduet
    popup.initOwner(openPopups.isEmpty() ? primaryStage : openPopups.peek());
    popup.initModality(Modality.APPLICATION_MODAL);
    popup.setTitle(titleOf(root));
    popup.setScene(new Scene(root));
    openPopups.push(popup);
    try
    {
      popup.showAndWait();
    }
    finally
    {
      openPopups.pop();

      if (mainViewController != null)
      {
        mainViewController.reset();
      }
    }
  }

  private String titleOf(Region root)
  {
    return root.getUserData() == null ? "" : root.getUserData().toString();
  }
  public void refreshMainView()
  {
    if (mainViewController != null)
    {
      mainViewController.reset();
    }
  }
}