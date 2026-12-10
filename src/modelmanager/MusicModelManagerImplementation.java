package modelmanager;

import model.MusicList;
import persistence.MusicHandlerPersistence;

import java.util.ArrayList;
import java.util.List;

public class MusicModelManagerImplementation implements MusicModelManager
{
  private MusicList musicList;
  private List<MusicList> albums = new ArrayList<>();
  private MusicHandlerPersistence persistence;
}
