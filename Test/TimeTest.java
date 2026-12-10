package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TimeTest
{

  @Test void constructor()
  {
    Time time = new Time(3, 2, 1);

    assertEquals(3, time.getSeconds());
    assertEquals(2, time.getMinutes());
    assertEquals(1, time.getHours());
  }

  @Test void invalidSeconds()
  {
    assertThrows(IllegalArgumentException.class, () -> new Time(-1, 0, 0));
    assertThrows(IllegalArgumentException.class, () -> new Time(60, 0, 0));
  }

  @Test void invalidMinutes()
  {
    assertThrows(IllegalArgumentException.class, () -> new Time(0, -1, 0));
    assertThrows(IllegalArgumentException.class, () -> new Time(0, 60, 0));
  }

  @Test void invalidHours()
  {
    assertThrows(IllegalArgumentException.class, () -> new Time(0, 0, -1));
    assertThrows(IllegalArgumentException.class, () -> new Time(0, 0, 24));
  }

  @Test void limits()
  {
    assertEquals(0, new Time(0, 0, 0).getTotalTime());
    assertEquals(86399, new Time(59, 59, 23).getTotalTime());
  }

  @Test void setSeconds()
  {
    Time time = new Time(3, 2, 1);

    time.setSeconds(45);

    assertEquals(45, time.getSeconds());
  }

  @Test void setMinutes()
  {
    Time time = new Time(3, 2, 1);

    time.setMinutes(30);

    assertEquals(30, time.getMinutes());
  }

  @Test void setHours()
  {
    Time time = new Time(3, 2, 1);

    time.setHours(12);

    assertEquals(12, time.getHours());
  }

  @Test void totalTime()
  {
    Time time = new Time(3, 2, 1);

    assertEquals(3723, time.getTotalTime());
  }

  @Test void testToString()
  {
    Time time = new Time(3, 2, 1);

    assertEquals("01:02:03", time.toString());
  }
}