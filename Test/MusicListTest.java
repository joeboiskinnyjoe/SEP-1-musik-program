// ved ikke om dette er korrekt


package model;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MusicListTest
{

  private MusicList list;
  private Artist artist;
  private Music album;
  private Song song;

  @BeforeEach void setup()
  {
    list = new MusicList("Min samling");
    artist = new Artist("Alex Jensen", 25, "DJ Alex");
    album = new CD("Rockalbum", "Album", "Original");
    song = new Song("Min sang", new Time(30, 3, 0), artist,
        new Date(9, 12, 2026), new Genre("Rock"));
    album.addSong(song);
  }

  @Test void constructor()
  {
    assertEquals("Min samling", list.getListTitle());
    assertTrue(list.getMusic().isEmpty());
  }

  @Test void addMusic()
  {
    list.addMusic(album);

    assertEquals(List.of(album), list.getMusic());
  }

  @Test void addNull()
  {
    assertThrows(IllegalArgumentException.class, () -> list.addMusic(null));
    assertTrue(list.getMusic().isEmpty());
  }

  @Test void byType()
  {
    list.addMusic(album);
    list.addMusic(new CD("En single", "Single", "Original"));

    assertEquals(List.of(album), list.getMusicByType("Album"));
    assertTrue(list.getMusicByType("EP").isEmpty());
  }

  @Test void byArtist()
  {
    album.addSong(
        new Song("Ekstra sang", new Time(0, 2, 0), artist, null, null));
    list.addMusic(album);

    Artist other = new Artist("Sam Jensen", 24, "DJ Sam");

    assertEquals(List.of(album), list.getMusicByArtist(artist));
    assertTrue(list.getMusicByArtist(other).isEmpty());
  }

  @Test void byGenre()
  {
    list.addMusic(album);

    assertEquals(List.of(album), list.getMusicByGenre(new Genre("Rock")));
    assertTrue(list.getMusicByGenre(new Genre("Jazz")).isEmpty());
  }

  @Test void byDate()
  {
    list.addMusic(album);

    assertEquals(List.of(album), list.getMusicByDate(new Date(9, 12, 2026)));
    assertTrue(list.getMusicByDate(new Date(9, 12, 2025)).isEmpty());
  }

  @Test void byTime()
  {
    list.addMusic(album);

    assertEquals(List.of(album), list.getMusicByTime(210));
    assertTrue(list.getMusicByTime(211).isEmpty());
  }

  @Test void bySong()
  {
    list.addMusic(album);
    Song query = new Song("Min sang", new Time(0, 1, 0), null, null, null);

    assertEquals(List.of(album), list.getMusicBySong(query));

    query.setName("Ukendt sang");
    assertTrue(list.getMusicBySong(query).isEmpty());
  }

  @Test void byIndex()
  {
    list.addMusic(album);

    assertSame(album, list.getMusicByIndex(0));
    assertThrows(IndexOutOfBoundsException.class,
        () -> list.getMusicByIndex(1));
  }

  @Test void setTitle()
  {
    list.setListTitle("Favoritter");

    assertEquals("Favoritter", list.getListTitle());
  }

  @Test void setMusic()
  {
    list.addMusic(album);
    Music single = new CD("En single", "Single", "Original");

    list.setMusic(new ArrayList<>(List.of(single)));

    assertEquals(List.of(single), list.getMusic());
  }

  @Test void testToString()
  {
    String expected = "model.MusicList@" + Integer.toHexString(list.hashCode());

    assertEquals(expected, list.toString());
  }
}
