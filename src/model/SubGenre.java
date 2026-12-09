package model;

public class SubGenre extends Genre
{
  private String subGenreName;

  public SubGenre(String genreName, String subGenreName)
  {
    super(genreName);
    if(subGenreName==null || subGenreName.isBlank())
    {
      throw new IllegalArgumentException("Subgenre name cannot be null or blank");
    }
    this.subGenreName=subGenreName;
  }

  public String getSubGenreName()
  {
    return subGenreName;
  }
  public String toString()
  {
    return super.getGenreName() + " - " + subGenreName;
  }

  public void setSubGenreName(String subGenreName)
  {
    this.subGenreName = subGenreName;
  }
}
