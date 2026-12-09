package model;

public class Artist extends Person
{
  private String stageName;

  public Artist(String name, int age, String stageName)
  {
    super(name, age);

    if (stageName == null || stageName.isBlank())
    {
      throw new IllegalArgumentException("Stage name cannot be null or blank");
    }

    this.stageName = stageName;
  }

  public String getStageNameName()
  {
    return stageName;
  }

  public void setStageName(String stageName)
  {
    this.stageName = stageName;
  }

  public String toString()
  {
    return super.toString() + " - " + stageName;
  }
}
