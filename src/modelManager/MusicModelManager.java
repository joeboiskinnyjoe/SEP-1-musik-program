package modelManager;

import model.Music;
import model.MusicList;

import java.util.List;

public interface MusicModelManager
{
  void removeMusicFromAlbum(MusicList album, List<Music> musicToRemove);
  void removeMusic(List<Music> musicToRemove);   // slet fra hele programmet
  List<MusicList> getAllAlbums();
  List<Music> searchMusic(String text);
  List<Music> getAllMusic();
  void removeAlbum(MusicList album);
  void addMusic(Music music);
  void addAlbum(MusicList album);
}
