package persistence;

import model.MusicList;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;

public interface MusicHandlerPersistence
{
  void save(MusicList allMusic, List<MusicList> albums);
  MusicData load();
}