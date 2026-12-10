import javafx.application.Application;
import javafx.stage.Stage;
import modelManager.MusicModelManager;
import modelManager.MusicModelManagerImpl;
import view.ViewHandler;

public class MyApplication extends Application
{
  @Override public void start(Stage primaryStage)
  {
    // TODO: hvis jeres implementation kræver en Persistance (fx PersistanceJSON),
    // skal den oprettes her og sendes med i konstruktøren.
    MusicModelManager model = new MusicModelManagerImpl();
    ViewHandler viewHandler = new ViewHandler(model);
    viewHandler.start(primaryStage);
  }
}