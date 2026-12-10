package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VinylTest
{

  @Test void constructor()
  {
    Vinyl vinyl = new Vinyl("Min plade", "Sort", 3);

    assertEquals("Min plade", vinyl.getTitle());
    assertEquals("Sort", vinyl.getColor());
    assertEquals(3, vinyl.getSongsOnSideB());
    assertNull(vinyl.getManufacturingLocation());
  }

  @Test void nullColor()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new Vinyl("Min plade", null, 3));
  }

  @Test void blankColor()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new Vinyl("Min plade", "", 3));
    assertThrows(IllegalArgumentException.class,
        () -> new Vinyl("Min plade", "   ", 3));
  }

  @Test void negativeSongs()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new Vinyl("Min plade", "Sort", -1));
  }

  @Test void twoSides()
  {
    Vinyl vinyl = new Vinyl("Min plade", "Sort", 1);

    assertTrue(vinyl.hasTwoSides());
  }

  @Test void oneSide()
  {
    Vinyl vinyl = new Vinyl("Min plade", "Sort", 0);

    assertFalse(vinyl.hasTwoSides());
  }

  @Test void setColor()
  {
    Vinyl vinyl = new Vinyl("Min plade", "Sort", 3);

    vinyl.setColor("Rød");

    assertEquals("Rød", vinyl.getColor());
  }

  @Test void setSongs()
  {
    Vinyl vinyl = new Vinyl("Min plade", "Sort", 0);

    vinyl.setSongsOnSideB(4);

    assertEquals(4, vinyl.getSongsOnSideB());
    assertTrue(vinyl.hasTwoSides());
  }

  @Test void setLocation()
  {
    Vinyl vinyl = new Vinyl("Min plade", "Sort", 3);
    Location location = new Location("Danmark", "Horsens");

    vinyl.setManufacturingLocation(location);

    assertSame(location, vinyl.getManufacturingLocation());
  }

}