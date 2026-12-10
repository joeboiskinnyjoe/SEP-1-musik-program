import model.Artist;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArtistTest
{
  @Test void stageName()
  {
    Artist artist = new Artist("Senin", 19, "Seninanaj");

    assertEquals("Seninanaj", artist.getStageName());
  }

  @Test void rejectsNullStageName()
  {
    assertThrows(IllegalArgumentException.class, () -> new Artist("Roseil",22,null));
  }

  @Test void rejectsBlankStageName()
  {
    assertThrows(IllegalArgumentException.class, () -> new Artist("Lukas", 21, " "));
  }

  @Test void getStageName()
  {
    Artist artist = new Artist("Lukas", 21, "joeboiskinnyjoe");

    assertEquals("joeboiskinnyjoe", artist.getStageName());
  }
  @Test void toStringStageName()
  {
    Artist artist = new Artist("Alexander", 22, "flaphybird");

    assertTrue(artist.toString().endsWith(" - flaphybird"));
  }
}
