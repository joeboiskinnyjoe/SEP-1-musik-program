package model;

import java.util.Date;

public class Person
{
  private String name;
  private int age;
  private Date dateOfBirth;

  public Person(String name, int age)
  {
    if (name == null || name.isBlank())
    {
      throw new IllegalArgumentException("Name cannot be null or blank");
    }
    this.name = name;
    this.age = age;
    this.dateOfBirth = dateOfBirth;
  }

  public String getName()
  {
    return name;
  }

  public int getAge()
  {
    return age;
  }
  public Date getDateOfBirth()
  {
    return dateOfBirth;
  }

  public void setAge(int age)
  {
    this.age = age;
  }

  public void setName(String name)
  {
    this.name = name;
  }

  public void setDateOfBirth(Date dateOfBirth)
  {
    this.dateOfBirth = dateOfBirth;
  }

  @Override public String toString()
  {
    return super.toString();
  }
}
