package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DateTest
{

  @Test void constructor()
  {
    Date date = new Date(9, 12, 2026);

    assertEquals(9, date.getDay());
    assertEquals(12, date.getMonth());
    assertEquals(2026, date.getYear());
  }

  @Test void setDay()
  {
    Date date = new Date(9, 12, 2026);

    date.setDay(15);

    assertEquals(15, date.getDay());
  }

  @Test void setMonth()
  {
    Date date = new Date(9, 12, 2026);

    date.setMonth(6);

    assertEquals(6, date.getMonth());
  }

  @Test void setYear()
  {
    Date date = new Date(9, 12, 2026);

    date.setYear(2027);

    assertEquals(2027, date.getYear());
  }

  @Test void testToString()
  {
    Date date = new Date(9, 12, 2026);

    assertEquals("Day 9, 12 month, 2026 year", date.toString());
  }
}