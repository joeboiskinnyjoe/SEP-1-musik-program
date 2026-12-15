package model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Time
{
  private int seconds;
  private int minutes;
  private int hours;

  // Bruges af Jackson til LOAD
  public Time()
  {
  }

  public Time(int seconds, int minutes, int hours)
  {
    setSeconds(seconds);
    setMinutes(minutes);
    setHours(hours);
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

  @JsonIgnore
  public int getTotalTime()
  {
    return (hours * 3600) + (minutes * 60) + seconds;
  }

  @Override
  public String toString()
  {
    return String.format("%02d:%02d:%02d",
        hours, minutes, seconds);
  }

  public void setHours(int hours)
  {
    if (hours < 0 || hours > 23)
    {
      throw new IllegalArgumentException("Invalid hours");
    }

    this.hours = hours;
  }

  public void setMinutes(int minutes)
  {
    if (minutes < 0 || minutes > 59)
    {
      throw new IllegalArgumentException("Invalid minutes");
    }

    this.minutes = minutes;
  }

  public void setSeconds(int seconds)
  {
    if (seconds < 0 || seconds > 59)
    {
      throw new IllegalArgumentException("Invalid seconds");
    }

    this.seconds = seconds;
  }
}