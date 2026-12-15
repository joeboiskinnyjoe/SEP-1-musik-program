package model;

public class PhysicalLocation
{
  private String sectionName;
  private int sectionPositionNumber;

  // Bruges af Jackson til LOAD
  public PhysicalLocation()
  {
  }

  public PhysicalLocation(String sectionName,
      int sectionPositionNumber)
  {
    setSectionName(sectionName);
    setSectionPositionNumber(sectionPositionNumber);
  }

  public String getSectionName()
  {
    return sectionName;
  }

  public int getSectionPositionNumber()
  {
    return sectionPositionNumber;
  }

  public void setSectionName(String sectionName)
  {
    if (sectionName == null || sectionName.isBlank())
    {
      throw new IllegalArgumentException(
          "Section name cannot be null or blank");
    }

    this.sectionName = sectionName;
  }

  public void setSectionPositionNumber(int sectionPositionNumber)
  {
    if (sectionPositionNumber < 0)
    {
      throw new IllegalArgumentException(
          "Section position cannot be negative");
    }

    this.sectionPositionNumber = sectionPositionNumber;
  }

  @Override
  public String toString()
  {
    return super.toString();
  }
}