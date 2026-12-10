import model.Song;
import model.Time;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class SongTest
{
  @Test void rejectNullLength()
  {
    assertThrows(IllegalArgumentException.class, () -> new Song("Min sang", null, null, null, null));
  }

  @Test void rejectBlankName()
  {
    Time length = new Time(30, 3, 0);
    Song song = new Song("Min sang", length, null,null,null);

    assertThrows(IllegalArgumentException.class, () ->song.setName(" "));
  }

}
