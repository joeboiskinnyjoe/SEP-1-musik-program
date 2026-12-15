package persistence;

import model.MusicList;
import java.util.ArrayList;
import java.util.List;

public class MusicData
{
  private MusicList allMusic;
  private List<MusicList> albums;

  public MusicData()
  {
    this.allMusic = new MusicList("All music");
    this.albums = new ArrayList<>();
  }

  public MusicList getAllMusic()
  {
    return allMusic;
  }

  public void setAllMusic(MusicList allMusic)
  {
    this.allMusic = allMusic;
  }

  public List<MusicList> getAlbums()
  {
    return albums;
  }

  public void setAlbums(List<MusicList> albums)
  {
    this.albums = albums;
  }
}