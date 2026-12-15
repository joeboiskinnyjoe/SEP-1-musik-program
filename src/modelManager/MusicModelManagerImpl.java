package modelManager;

import model.Music;
import model.MusicList;
import persistence.MusicHandlerPersistence;
import persistence.MusicData;

import java.util.ArrayList;
import java.util.List;

public class MusicModelManagerImpl implements MusicModelManager
{
  private MusicList musicList;
  private List<MusicList> albums = new ArrayList<>();
  private MusicHandlerPersistence persistence;
  private void saveData()
  {
    persistence.save(musicList, albums);
  }

  public MusicModelManagerImpl(MusicHandlerPersistence persistence)
  {
    this.persistence = persistence;
    musicList = new MusicList("All music");

    MusicData data = persistence.load();

    if (data.getAllMusic() != null)
    {
      musicList = data.getAllMusic();
    }

    if (data.getAlbums() != null)
    {
      albums = new ArrayList<>(data.getAlbums());
    }
  }

  @Override public void removeMusicFromAlbum(MusicList album,
      List<Music> musicToRemove)
  {
    for (Music piece : musicToRemove)
    {
      album.removeMusic(piece);
    }
    saveData();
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
    saveData();
  }

  @Override
  public List<MusicList> getAllAlbums()
  {
    return albums;
  }

  @Override
  public List<Music> searchMusic(String text)
  {
    List<Music> result = new ArrayList<>();

    for (Music music : musicList.getMusic())
    {
      if (music.getTitle().toLowerCase()
          .contains(text.toLowerCase()))
      {
        result.add(music);
      }
    }

    return result;
  }

  @Override
  public List<Music> getAllMusic()
  {
    return musicList.getMusic();
  }

  @Override
  public void removeAlbum(MusicList album)
  {
    if (album == null)
    {
      throw new IllegalArgumentException("Album cannot be null");
    }

    albums.remove(album);
    saveData();
  }

  @Override
  public void addMusic(Music music)
  {
    musicList.addMusic(music);
    saveData();
  }

  @Override public void addAlbum(MusicList album)
  {
    if (album == null)
    {
      throw new IllegalArgumentException("Album cannot be null");
    }

    albums.add(album);
    saveData();
  }
}
