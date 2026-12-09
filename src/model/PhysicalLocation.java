package model;

public class PhysicalLocation
{
  private String sectionName;
  private int sectionPositionNumber;

  public PhysicalLocation(String SectionName, int sectionPositionNumber)
  {
    this.sectionName = sectionName;
    if (sectionName == null || sectionName.isBlank())
    {
      throw new IllegalArgumentException("Section name cannot be null or blank");
    }

    this.sectionPositionNumber = sectionPositionNumber;
    if (sectionPositionNumber < 0)
    {
      throw new IllegalArgumentException("Section position cannot be negative");
    }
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
    this.sectionName = sectionName;
  }

  public void setSectionPositionNumber(int sectionPositionNumber)
  {
    this.sectionPositionNumber = sectionPositionNumber;
  }

  @Override public String toString()
  {
    return super.toString();
  }
}
