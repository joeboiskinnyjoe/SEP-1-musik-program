package model;

import java.util.ArrayList;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "musicType") @JsonSubTypes({
    @JsonSubTypes.Type(value = CD.class, name = "CD"),
    @JsonSubTypes.Type(value = Vinyl.class, name = "Vinyl"),
    @JsonSubTypes.Type(value = CassetteTape.class, name = "CassetteTape")}) public class Music
{
  private String title;
  private PhysicalLocation physicalLocation;
  private ArrayList<Song> songs;
  private Date releaseDate;
  private Tag tag;
  private Artist musicComposer;
  private Location creationLocation;
  private String specifics;
  private String coverImagePath;

  public Music(String title)
  {
    this.title = title;
    this.songs = new ArrayList<>();
    this.specifics = "";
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

  public Song getSong(int index)
  {
    if (songs.isEmpty())
    {
      throw new IllegalStateException("There are no songs");
    }
    if (index >= songs.size() || index < 0)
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

  public Date getMusicReleaseDate()
  {
    return releaseDate;
  }

  public void setMusicReleaseDate(Date releaseDate)
  {
    this.releaseDate = releaseDate;
  }

  public Tag getTag()
  {
    return tag;
  }

  public void setTag(Tag tag)
  {
    this.tag = tag;
  }

  public void removeTag()
  {
    this.tag = null;
  }

  public boolean hasTag(Tag otherTag)
  {
    return tag != null && tag.equals(otherTag);
  }

  public int getTotalTime()
  {
    int total = 0;
    for (Song song : songs)
    {
      total += song.getLength().getTotalTime();
    }
    return total;
  }

  public Artist getMusicComposer()
  {
    return musicComposer;
  }

  public void setMusicComposer(Artist musicComposer)
  {
    this.musicComposer = musicComposer;
  }

  private String coverPath;   // null = no cover chosen

  public String getCoverPath()
  {
    return coverPath;
  }

  public void setCoverPath(String coverPath)
  {
    this.coverPath = coverPath;
  }

  public Location getCreationLocation()
  {
    return creationLocation;
  }

  public void setCreationLocation(Location creationLocation)
  {
    this.creationLocation = creationLocation;
  }

  public String getSpecifics()
  {
    return specifics;
  }

  public void setSpecifics(String specifics)
  {
    this.specifics = specifics;
  }

  public String getCoverImagePath()
  {
    return coverImagePath;
  }

  public void setCoverImagePath(String coverImagePath)
  {
    this.coverImagePath = coverImagePath;
  }

  @Override public String toString()
  {
    return title;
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

    return title.equals(other.title) && songs.equals(other.songs)
        && (Objects.equals(physicalLocation, other.physicalLocation));
  }

  @Override public int hashCode()
  {
    return Objects.hash(title);
  }
}