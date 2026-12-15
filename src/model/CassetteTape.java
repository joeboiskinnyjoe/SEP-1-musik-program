package model;

public class CassetteTape extends Music
{
  private int tapeLength;

  // Bruges af Jackson til LOAD
  public CassetteTape()
  {
    super("");
  }

  // Bruges når du opretter et kassettebånd
  public CassetteTape(String title, int tapeLength)
  {
    super(title);

    if (tapeLength <= 0)
    {
      throw new IllegalArgumentException(
          "Tape length must be greater than 0");
    }

    this.tapeLength = tapeLength;
  }

  public int getTapeLength()
  {
    return tapeLength;
  }

  public void setTapeLength(int tapeLength)
  {
    if (tapeLength <= 0)
    {
      throw new IllegalArgumentException(
          "Tape length must be greater than 0");
    }

    this.tapeLength = tapeLength;
  }

  @Override
  public String toString()
  {
    return super.toString();
  }
}