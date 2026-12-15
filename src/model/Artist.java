package model;

public class Artist
{
  private String stageName;

  // Bruges af Jackson til LOAD
  public Artist()
  {
  }

  // Bruges når du opretter en kunstner
  public Artist(String name, int age, String stageName)
  {
    setStageName(stageName);
  }

  public String getStageName()
  {
    return stageName;
  }

  public void setStageName(String stageName)
  {
    if (stageName == null || stageName.isBlank())
    {
      throw new IllegalArgumentException(
          "Stage name cannot be null or blank");
    }

    this.stageName = stageName;
  }

  @Override
  public String toString()
  {
    return super.toString() + " - " + stageName;
  }
}