import model.PhysicalLocation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PhysicalLocationTest
{

  @Test void constructor()
  {
    PhysicalLocation location = new PhysicalLocation("Hylde A", 3);

    assertEquals("Hylde A", location.getSectionName());
    assertEquals(3, location.getSectionPositionNumber());
  }

  @Test void nullName()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new PhysicalLocation(null, 3));
  }

  @Test void blankName()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new PhysicalLocation("", 3));
    assertThrows(IllegalArgumentException.class,
        () -> new PhysicalLocation("   ", 3));
  }

  @Test void negativePosition()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new PhysicalLocation("Hylde A", -1));
  }

  @Test void zeroPosition()
  {
    PhysicalLocation location = new PhysicalLocation("Hylde A", 0);

    assertEquals(0, location.getSectionPositionNumber());
  }

  @Test void setName()
  {
    PhysicalLocation location = new PhysicalLocation("Hylde A", 3);
    location.setSectionName("Hylde B");

    assertEquals("Hylde B", location.getSectionName());
  }

  @Test void setPosition()
  {
    PhysicalLocation location = new PhysicalLocation("Hylde A", 3);
    location.setSectionPositionNumber(5);

    assertEquals(5, location.getSectionPositionNumber());
  }

}