package model;

import java.util.ArrayList;

public class MusicList
{
  private String listTitle;
  private ArrayList<Music> music;
  private Tag tag;
  private String info;
  private String description = "";
  private String coverImagePath;

  public MusicList(String listTitle)
  {
    this.listTitle = listTitle;
    this.music = new ArrayList<>();
    this.info = "";
  }
  public MusicList()
  {
    this.music = new ArrayList<>();
    this.info = "";
    this.description = "";
  }
  public String getListTitle()
  {
    return listTitle;
  }

  public void addMusic(Music newMusic)
  {
    if (newMusic == null)
    {
      throw new IllegalArgumentException("Music cannot be null");
    }
    music.add(newMusic);
  }
  public ArrayList<Music> getMusic()
  {
    return music;
  }

  public ArrayList<Music> getMusicByType(String type)
  {
    ArrayList<Music> result = new ArrayList<>();

    for (Music m : music)
    {
      if (m.getType().equals(type))
      {
        result.add(m);
      }
    }

    return result;
  }
  public ArrayList<Music> getMusicByArtist(Artist artist)
  {
    ArrayList<Music> result = new ArrayList<>();

    for (Music m : music)
    {
      for (Song s : m.getSongs())
      {
        if (s.getArtist() != null &&
            s.getArtist().equals(artist))
        {
          result.add(m);
          break;
        }
      }
    }

    return result;
  }
  public ArrayList<Music> getMusicByGenre(Genre genre)
  {
    ArrayList<Music> result = new ArrayList<>();

    for (Music m : music)
    {
      for (Song s : m.getSongs())
      {
        if (s.getGenre() != null &&
            s.getGenre().getGenreName().equals(genre.getGenreName()))
        {
          result.add(m);
          break;
        }
      }
    }

    return result;
  }
  public ArrayList<Music> getMusicByDate(Date date)
  {
    ArrayList<Music> result = new ArrayList<>();

    for (Music m : music)
    {
      for (Song s : m.getSongs())
      {
        Date songDate = s.getCreationDate();

        if (songDate != null &&
            songDate.getDay() == date.getDay() &&
            songDate.getMonth() == date.getMonth() &&
            songDate.getYear() == date.getYear())
        {
          result.add(m);
          break;
        }
      }
    }

    return result;
  }
  public ArrayList<Music> getMusicByTime(int time)
  {
    ArrayList<Music> result = new ArrayList<>();

    for (Music m : music)
    {
      for (Song s : m.getSongs())
      {
        if (s.getLength().getTotalTime() == time)
        {
          result.add(m);
          break;
        }
      }
    }

    return result;
  }

  public ArrayList<Music> getMusicBySong(Song song)
  {
    ArrayList<Music> result = new ArrayList<>();

    for (Music m : music)
    {
      for (Song s : m.getSongs())
      {
        if (s.getName().equals(song.getName()))
        {
          result.add(m);
          break;
        }
      }
    }

    return result;
  }
  public ArrayList<Music> getMusicByMusicComposer(String musicComposer)
  {
    ArrayList<Music> result = new ArrayList<>();

    for (Music m : music)
    {
      if (m.getMusicComposer() != null &&
              m.getMusicComposer().getStageName().equals(musicComposer))
      {
        result.add(m);
      }
    }

    return result;
  }
  public Music getMusicByIndex(int index)
  {
    return music.get(index);
  }
  public void setListTitle(String listTitle)
  {
    this.listTitle = listTitle;
  }
  public void setMusic(ArrayList<Music> music)
  {
    this.music = music;
  }
  public void removeMusic(Music musicPiece)
  {
    for(int i = 0; i<music.size();i++)
    {
      if(music.get(i).equals(musicPiece))
      {
        music.remove(i);
        return;
      }
    }
  }
  public Tag getTag()
  {
    return tag;
  }
  public void setTag(Tag tag)
  {
    this.tag = tag;
  }
  @Override public String toString()
  {
    return super.toString();
  }
  public String getDescription()
  {
    return description;
  }

  public void setDescription(String description)
  {
    this.description = description;
  }

  public String getCoverImagePath()
  {
    return coverImagePath;
  }

  public void setCoverImagePath(String coverPath)
  {
    this.coverImagePath = coverPath;
  }
}
