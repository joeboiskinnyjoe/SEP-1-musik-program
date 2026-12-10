package view;

import javafx.scene.layout.Region;
import modelmanager.MusicModelManager;

// Fælles basis for alle controllere (ikke kortene).
public abstract class Controller
{
  protected ViewHandler viewHandler;
  protected MusicModelManager model;
  protected Region root;

  // Kaldes af ViewHandler lige efter FXML'en er indlæst
  public void init(ViewHandler viewHandler, MusicModelManager model, Region root)
  {
    this.viewHandler = viewHandler;
    this.model = model;
    this.root = root;
    reset();
  }

  public Region getRoot()
  {
    return root;
  }

  // Nulstil og opdater visningen ud fra modellen
  public abstract void reset();
}