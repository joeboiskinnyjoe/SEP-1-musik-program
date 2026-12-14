import model.MusicList;
import persistence.PersistenceJSON;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class PersistenceJSONTest
{
  @Test
  void testSave()
  {
    MusicList allMusic = new MusicList("All Music");

    PersistenceJSON persistence =
        new PersistenceJSON("music.json");

    persistence.save(allMusic, new ArrayList<>());

    System.out.println("JSON test completed!");
  }
}
