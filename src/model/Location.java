package model;

public class Location
{
  private String country;
  private String city;

  // Bruges af Jackson til LOAD
  public Location()
  {
  }

  public Location(String country, String city)
  {
    this.country = country;
    this.city = city;
  }

  public String getCountry()
  {
    return country;
  }

  public String getCity()
  {
    return city;
  }

  public void setCountry(String country)
  {
    this.country = country;
  }

  public void setCity(String city)
  {
    this.city = city;
  }

  @Override
  public String toString()
  {
    return super.toString();
  }
}