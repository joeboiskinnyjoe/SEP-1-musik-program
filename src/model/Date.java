package model;

import java.time.LocalDate;
import java.time.DateTimeException;

public class Date
{
  private int day;
  private int month;
  private int year;

  // Bruges af Jackson til LOAD
  public Date()
  {
  }

  public Date(int day, int month, int year)
  {
    this.day = day;
    this.month = month;
    this.year = year;
  }
  private void validateDate(int day, int month, int year)
  {
    try
    {
      LocalDate.of(year, month, day);
    }
    catch (DateTimeException e)
    {
      throw new IllegalArgumentException(
          "Invalid date. Please enter a valid day, month and year.");
    }
  }
  public int getDay()
  {
    return day;
  }

  public int getMonth()
  {
    return month;
  }

  public int getYear()
  {
    return year;
  }

  public void setDay(int day)
  {
    this.day = day;
  }

  public void setMonth(int month)
  {
    this.month = month;
  }

  public void setYear(int year)
  {
    this.year = year;
  }

  @Override
  public String toString()
  {
    return String.format("%02d/%02d/%04d", day, month, year);
  }
}
