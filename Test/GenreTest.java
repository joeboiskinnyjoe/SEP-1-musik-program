import model.Genre;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GenreTest
{
  @Test void getGenreName()
  {
    Genre genre = new Genre("Rock");
    assertEquals("Rock", genre.getGenreName());
  }

  @Test void rejectNullName()
  {
    assertThrows(IllegalArgumentException.class, () -> new Genre(null));
  }

  @Test void rejectBlankName()
  {
    assertThrows(IllegalArgumentException.class, () -> new Genre("  "));
  }

  @Test void setGenreNameUpdatesName()
  {
    Genre genre = new Genre("Rock");

    genre.setGenreName("Jazz");

    assertEquals("Jazz", genre.getGenreName());
  }

  @Test void isLegalGenre()
  {
    Genre genre = new Genre("Rock");

    assertTrue(genre.isLegalGenre());
  }

  @Test void isLegalGenreNullName()
  {
    Genre genre = new Genre("Rock");
    genre.setGenreName(null);

    assertFalse(genre.isLegalGenre());
  }

  @Test void isLegalGenreBlankName()
  {
    Genre genre = new Genre("Rock");
    genre.setGenreName("   ");

    assertFalse(genre.isLegalGenre());
  }

}
