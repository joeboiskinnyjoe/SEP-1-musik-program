package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CDTest
{

  @Test void constructor()
  {
    CD cd = new CD("Min CD", "Album", "Original");

    assertEquals("Min CD", cd.getTitle());
    assertEquals("Album", cd.getType());
    assertEquals("Original", cd.getAuthenticType());
  }

  @Test void setType()
  {
    CD cd = new CD("Min CD", "Album", "Original");

    cd.setType("Single");

    assertEquals("Single", cd.getType());
  }

  @Test void setAuthenticType()
  {
    CD cd = new CD("Min CD", "Album", "Original");

    cd.setAuthenticType("Kopi");

    assertEquals("Kopi", cd.getAuthenticType());
  }

  @Test void isCD()
  {
    CD cd = new CD("Min CD", "Album", "Original");

    assertTrue(cd.isCD());
  }

}