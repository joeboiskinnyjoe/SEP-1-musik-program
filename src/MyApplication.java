import javafx.application.Application;
import javafx.stage.Stage;
import modelManager.MusicModelManager;
import modelManager.MusicModelManagerImpl;
import persistence.MusicHandlerPersistence;
import persistence.PersistenceJSON;
import view.ViewHandler;

public class MyApplication extends Application
{
  @Override public void start(Stage primaryStage)
  {
    MusicHandlerPersistence persistence = new PersistenceJSON("musik.json");
    MusicModelManager model = new MusicModelManagerImpl(persistence);
    ViewHandler viewHandler = new ViewHandler(model);
    viewHandler.start(primaryStage);
  }
  public static void main(String[] args)
  {
    launch(args);
  }
}