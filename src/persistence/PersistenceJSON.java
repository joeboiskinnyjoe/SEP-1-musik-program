package persistence;

import model.MusicList;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;

public class PersistenceJSON implements MusicHandlerPersistence
{
  private String filePath;

  public PersistenceJSON(String filePath)
  {
    this.filePath = filePath;
  }

  @Override
  public void save(MusicList allMusic, List<MusicList> albums)
  {
    try
    {
      ObjectMapper mapper = new ObjectMapper();

      Map<String, Object> data = new HashMap<>();

      data.put("allMusic", allMusic);
      data.put("albums", albums);

      mapper.writerWithDefaultPrettyPrinter()
          .writeValue(new File(filePath), data);

      System.out.println("Music saved successfully!");
    }
    catch (IOException e)
    {
      throw new RuntimeException(
          "Could not save music data", e);
    }
  }
}