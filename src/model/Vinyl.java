package model;

public class Vinyl extends Music
{
  private String color;
  private int songsOnSideB;
  private Location manufacturingLocation;

  // Bruges af Jackson til LOAD
  public Vinyl()
  {
    super("");
  }

  // Bruges når du opretter Vinyl i programmet
  public Vinyl(String title, String color, int songsOnSideB)
  {
    super(title);

    if (color == null || color.isBlank())
    {
      throw new IllegalArgumentException("Color cannot be null or blank");
    }

    if (songsOnSideB < 0)
    {
      throw new IllegalArgumentException("Songs on side B cannot be negative");
    }

    this.color = color;
    this.songsOnSideB = songsOnSideB;
  }

  public String getColor()
  {
    return color;
  }

  public Location getManufacturingLocation()
  {
    return manufacturingLocation;
  }

  public boolean hasTwoSides()
  {
    return songsOnSideB > 0;
  }

  public void setManufacturingLocation(Location manufacturingLocation)
  {
    this.manufacturingLocation = manufacturingLocation;
  }

  public void setSongsOnSideB(int songsOnSideB)
  {
    if (songsOnSideB < 0)
    {
      throw new IllegalArgumentException("Songs on side B cannot be negative");
    }

    this.songsOnSideB = songsOnSideB;
  }

  public void setColor(String color)
  {
    this.color = color;
  }

  public int getSongsOnSideB()
  {
    return songsOnSideB;
  }

  @Override
  public String toString()
  {
    return super.toString();
  }
}