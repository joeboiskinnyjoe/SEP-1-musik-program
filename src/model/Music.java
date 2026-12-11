package model;

import java.util.ArrayList;
import java.util.Objects;

public class Music
{
  private String title;
  private Artist artist;
  private PhysicalLocation physicalLocation;
  private ArrayList<Song> songs;

  public Music(String title)
  {
    this.title = title;
    this.artist = artist;
    this.songs = new ArrayList<>();
  }

  public String getTitle()
  {
    return title;
  }

  public void addSong(Song song)
  {
    if (song == null)
    {
      throw new IllegalArgumentException("Song cannot be null");
    }

    songs.add(song);
  }

  public Artist getArtist()
  {
    return artist;
  }
  public String getType()
  {
    return getClass().getSimpleName();
  }

  public Song getSong(int index)
  {
    if (songs.isEmpty())
    {
      throw new IllegalStateException("There are no songs");
    }
    if (index > songs.size() || index<0)
    {
      throw new IllegalStateException("illegal index");
    }

    return songs.get(index);
  }

  public ArrayList<Song> getSongs()
  {
    return songs;
  }

  public PhysicalLocation getPhysicalLocation()
  {
    return physicalLocation;
  }

  public void setPhysicalLocation(PhysicalLocation physicalLocation)
  {
    this.physicalLocation = physicalLocation;
  }

  public void setSongs(ArrayList<Song> songs)
  {
    this.songs = songs;
  }

  public void setTitle(String title)
  {
    this.title = title;
  }
  public void setArtist(Artist artist)
  {
    this.artist = artist;
  }

  @Override public String toString()
  {
    return super.toString();
  }

  @Override public boolean equals(Object obj)
  {
    if (this == obj)
    {
      return true;
    }

    if (obj == null || getClass() != obj.getClass())
    {
      return false;
    }

    Music other = (Music) obj;

    return title.equals(other.title) && songs.equals(other.songs) && (Objects.equals(physicalLocation, other.physicalLocation));
  }
}
