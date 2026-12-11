package persistence;

import model.MusicList;

import java.util.List;

public interface MusicHandlerPersistence
{
  void save(MusicList allMusic, List<MusicList> albums);
}