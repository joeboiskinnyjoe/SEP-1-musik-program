package persistence;

import model.MusicList;

import java.util.List;

public class PersistenceJSON implements MusicHandlerPersistence
{
  private String filePath;

  public PersistenceJSON(String filePath)
  {
    this.filePath = filePath;
  }

  @Override public void save(MusicList allMusic, List<MusicList> albums)
  {
    // TODO: skriv allMusic og albums til filePath
  }
}