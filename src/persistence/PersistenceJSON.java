package persistence;

import model.MusicList;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;

public class PersistenceJSON implements MusicHandlerPersistence
{
  private String filePath;

  public PersistenceJSON(String filePath)
  {
    this.filePath = filePath;
  }

  @Override public void save(MusicList allMusic, List<MusicList> albums)
  {
    try
    {
      ObjectMapper mapper = new ObjectMapper();

      MusicData data = new MusicData();
      data.setAllMusic(allMusic);
      data.setAlbums(albums);

      mapper.writerWithDefaultPrettyPrinter()
          .writeValue(new File(filePath), data);

      System.out.println("Music saved successfully!");
    }
    catch (IOException e)
    {
      throw new RuntimeException("Could not save music data", e);
    }
  }

  @Override public MusicData load()
  {
    File file = new File(filePath);
    System.out.println("Loading from: " + file.getAbsolutePath());

    // Hvis JSON-filen ikke findes endnu
    if (!file.exists())
    {
      return new MusicData();
    }

    try
    {
      ObjectMapper mapper = new ObjectMapper();

      // Ignorer ekstra felter i ældre JSON-filer
      mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,
          false);

      MusicData data = mapper.readValue(file, MusicData.class);

      System.out.println("Music loaded successfully!");

      return data;
    }
    catch (IOException e)
    {
      throw new RuntimeException("Could not load music data", e);
    }
  }
}