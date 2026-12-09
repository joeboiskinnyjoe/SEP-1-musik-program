package model;

public class CD extends Music
{
  private String authenticType;
  private String type;

  public CD(String title, String type, String authenticType)
  {
    this.authenticType = authenticType;
    this.type = type;
    super(title);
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

  @Override public String toString()
  {
    return super.toString();
  }
}
