import model.Location;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LocationTest
{

  @Test void constructor()
  {
    Location location = new Location("Danmark", "Horsens");

    assertEquals("Danmark", location.getCountry());
    assertEquals("Horsens", location.getCity());
  }

  @Test void setCountry()
  {
    Location location = new Location("Danmark", "Horsens");

    location.setCountry("Sverige");

    assertEquals("Sverige", location.getCountry());
  }

  @Test void setCity()
  {
    Location location = new Location("Danmark", "Horsens");

    location.setCity("Aarhus");

    assertEquals("Aarhus", location.getCity());
  }

}