package model;

import java.util.Date;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest
{

  @Test void constructor()
  {
    Person person = new Person("Senin", 19);

    assertEquals("Senin", person.getName());
    assertEquals(19, person.getAge());
    assertNull(person.getDateOfBirth());
  }

  @Test void nullName()
  {
    assertThrows(IllegalArgumentException.class, () -> new Person(null, 25));
  }

  @Test void blankName()
  {
    assertThrows(IllegalArgumentException.class, () -> new Person("", 25));
    assertThrows(IllegalArgumentException.class, () -> new Person("   ", 25));
  }

  @Test void setName()
  {
    Person person = new Person("Alex", 25);

    person.setName("Sam");

    assertEquals("Sam", person.getName());
  }

  @Test void setAge()
  {
    Person person = new Person("Alex", 25);

    person.setAge(26);

    assertEquals(26, person.getAge());
  }

  @Test void setDateOfBirth()
  {
    Person person = new Person("Alex", 25);
    Date date = new Date(0L);

    person.setDateOfBirth(date);

    assertEquals(date, person.getDateOfBirth());
  }

}
