package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CassetteTapeTest
{

  @Test void constructor()
  {
    CassetteTape tape = new CassetteTape("Min kassette", 60);

    assertEquals("Min kassette", tape.getTitle());
    assertEquals(60, tape.getTapeLength());
  }

  @Test void zeroLength()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new CassetteTape("Min kassette", 0));
  }

  @Test void negativeLength()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new CassetteTape("Min kassette", -1));
  }

  @Test void setLength()
  {
    CassetteTape tape = new CassetteTape("Min kassette", 60);

    tape.setTapeLength(90);

    assertEquals(90, tape.getTapeLength());
  }

}
