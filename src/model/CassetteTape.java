package model;

public class CassetteTape extends Music
{
  private int tapeLength;

  public CassetteTape(String title, int tapeLength)
  {
    if (tapeLength <= 0)
    {
      throw new IllegalArgumentException("Tape length must be greater than 0");
    }
    this.tapeLength = tapeLength;
    super(title);
  }

  public int getTapeLength()
  {
    return tapeLength;
  }

  public void setTapeLength(int tapeLength)
  {
    this.tapeLength = tapeLength;
  }

  @Override public String toString()
  {
    return super.toString();
  }
}
