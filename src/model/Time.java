package model;

public class Time
{
  private int seconds;
  private int minutes;
  private int hours;

  public Time(int seconds, int minutes, int hours)
  {
    this.seconds = seconds;
    if (seconds < 0 || seconds > 59)
    {
      throw new IllegalArgumentException("Invalid seconds");
    }
    this.minutes = minutes;
    if (minutes < 0 || minutes > 59)
    {
      throw new IllegalArgumentException("Invalid minutes");
    }
    this.hours = hours;
    if (hours < 0 || hours > 23)
    {
      throw new IllegalArgumentException("Invalid hours");
    }
  }

  public int getSeconds()
  {
    return seconds;
  }

  public int getMinutes()
  {
    return minutes;
  }

  public int getHours()
  {
    return hours;
  }
  public int getTotalTime()
  {
    return (hours*3600)+(minutes*60)+seconds;
  }
  public String toString()
  {
    return String.format("%02d:%02d:%02d", hours, minutes, seconds);
  }

  public void setHours(int hours)
  {
    this.hours = hours;
  }

  public void setMinutes(int minutes)
  {
    this.minutes = minutes;
  }

  public void setSeconds(int seconds)
  {
    this.seconds = seconds;
  }
}
