import model.Music;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MusicTest
{

  @Test void TitleAndStartsWithEmptySongList()
  {
    Music music = new Music("Min musiksamling");

    assertEquals("Min musiksamling", music.getTitle());
    assertTrue(music.getSongs().isEmpty());
  }

  @Test void addSongRejectsNull()
  {
    Music music = new Music("Min musiksamling");

    assertThrows(IllegalArgumentException.class, () -> music.addSong(null));
  }

  @Test void getSongThrowsWhenSongListIsEmpty()
  {
    Music music = new Music("Min musiksamling");

    assertThrows(IllegalStateException.class, () -> music.getSong(3));
  }
}

