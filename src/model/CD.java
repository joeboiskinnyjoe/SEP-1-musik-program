package model;

public class CD extends Music
{
  private String authenticType;
  private String type;

  // Bruges af Jackson ved LOAD
  public CD()
  {
    super("");
  }

  // Bruges når du opretter en CD i programmet
  public CD(String title, String type, String authenticType)
  {
    super(title);
    this.authenticType = authenticType;
    this.type = type;
  }

  public String getAuthenticType()
  {
    return authenticType;
  }

  public String getType()
  {
    return type;
  }

  public void setAuthenticType(String authenticType)
  {
    this.authenticType = authenticType;
  }

  public void setType(String type)
  {
    this.type = type;
  }

  public boolean isCD()
  {
    return true;
  }

  @Override
  public String toString()
  {
    return super.toString();
  }
}