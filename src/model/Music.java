package model;

import java.util.ArrayList;

public class Music
{
  private String title;
  private PhysicalLocation physicalLocation;
  private ArrayList<Song> songs;

  public Music(String title)
  {
    this.title = title;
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

  public String getType()
  {
    return getClass().getSimpleName();
  }

  public Song getSong()
  {
    if (songs.isEmpty())
    {
      throw new IllegalStateException("There are no songs");
    }

    return songs.get(0);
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

  @Override public String toString()
  {
    return super.toString();
  }
}
