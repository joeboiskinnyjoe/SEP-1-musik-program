package model;

public class Genre
{
  private String genreName;

  public Genre(String genreName)
  {
    if (genreName==null || genreName.isBlank())
    {
      throw new IllegalArgumentException("Genre name cannot be null or blank");
    }
    this.genreName=genreName;
  }

  public String getGenreName()
  {
    return genreName;
  }

  public void setGenreName(String genreName)
  {
    this.genreName = genreName;
  }

  public boolean isLegalGenre()
  {
    return genreName != null && !genreName.isBlank();
  }

  @Override public String toString()
  {
    return super.toString();
  }

}
