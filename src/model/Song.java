package model;

public class Song
{
  private String name;
  private Time length;
  private Artist artist;
  private Date creationDate;
  private Genre genre;

  // Bruges af Jackson til LOAD
  public Song()
  {
  }

  public Song(String name, Time length, Artist artist,
      Date creationDate, Genre genre)
  {
    if (length == null)
    {
      throw new IllegalArgumentException("Length cannot be null");
    }

    setName(name);
    this.length = length;
    this.artist = artist;
    this.creationDate = creationDate;
    this.genre = genre;
  }

  public String getName()
  {
    return name;
  }

  public Time getLength()
  {
    return length;
  }

  public Artist getArtist()
  {
    return artist;
  }

  public Date getCreationDate()
  {
    return creationDate;
  }

  public Genre getGenre()
  {
    return genre;
  }

  public void setArtist(Artist artist)
  {
    this.artist = artist;
  }

  public void setName(String name)
  {
    if (name == null || name.isBlank())
    {
      throw new IllegalArgumentException("Name cannot be null or blank");
    }
    this.name = name;
  }

  public void setCreationDate(Date creationDate)
  {
    this.creationDate = creationDate;
  }

  public void setGenre(Genre genre)
  {
    this.genre = genre;
  }

  public void setLength(Time length)
  {
    this.length = length;
  }

  @Override public String toString()
  {
    return super.toString();
  }

}
