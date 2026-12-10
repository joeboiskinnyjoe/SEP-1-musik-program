package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SubGenreTest
{

  @Test void constructor()
  {
    SubGenre genre = new SubGenre("Rock", "Punk");

    assertEquals("Rock", genre.getGenreName());
    assertEquals("Punk", genre.getSubGenreName());
  }

  @Test void nullName()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new SubGenre("Rock", null));
  }

  @Test void blankName()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new SubGenre("Rock", ""));
    assertThrows(IllegalArgumentException.class,
        () -> new SubGenre("Rock", "   "));
  }

  @Test void invalidGenre()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new SubGenre("   ", "Punk"));
  }

  @Test void setName()
  {
    SubGenre genre = new SubGenre("Rock", "Punk");

    genre.setSubGenreName("Hard Rock");

    assertEquals("Hard Rock", genre.getSubGenreName());
  }

  @Test void testToString()
  {
    SubGenre genre = new SubGenre("Rock", "Punk");

    assertEquals("Rock - Punk", genre.toString());
  }
}
