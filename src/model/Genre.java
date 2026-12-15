package model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Genre
{
  private String genreName;

  // Bruges af Jackson til LOAD
  public Genre()
  {
  }

  public Genre(String genreName)
  {
    setGenreName(genreName);
  }

  public String getGenreName()
  {
    return genreName;
  }

  public void setGenreName(String genreName)
  {
    if (genreName == null || genreName.isBlank())
    {
      throw new IllegalArgumentException(
          "Genre name cannot be null or blank");
    }

    this.genreName = genreName;
  }

  @JsonIgnore
  public boolean isLegalGenre()
  {
    return genreName != null && !genreName.isBlank();
  }

  @Override
  public String toString()
  {
    return super.toString();
  }
}