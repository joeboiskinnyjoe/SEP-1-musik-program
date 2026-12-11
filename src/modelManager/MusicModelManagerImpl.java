package modelManager;

import model.Music;
import model.MusicList;
import persistence.MusicHandlerPersistence;

import java.util.ArrayList;
import java.util.List;

public class MusicModelManagerImpl implements MusicModelManager
{
  private MusicList musicList;
  private List<MusicList> albums = new ArrayList<>();
  private MusicHandlerPersistence persistence;

  public MusicModelManagerImpl(MusicHandlerPersistence persistence)
  {
    this.persistence = persistence;
    musicList = new MusicList("All music");
  }

  @Override public void removeMusicFromAlbum(MusicList album,
      List<Music> musicToRemove)
  {
    for (Music piece : musicToRemove)
    {
      album.removeMusic(piece);
    }
  }

  @Override public void removeMusic(List<Music> musicToRemove)
  {
    for (Music piece : musicToRemove)
    {
      musicList.removeMusic(piece);        // fjern fra listen med al musik
      for (MusicList album : albums)
      {
        album.removeMusic(piece);          // fjern også fra alle albums
      }
    }
  }

}
