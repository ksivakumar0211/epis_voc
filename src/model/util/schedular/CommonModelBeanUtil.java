package model.util.schedular;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.io.Serializable;

public class CommonModelBeanUtil implements Serializable 
{
  private String dateFormat = "dd-MM-yyyy";
  private String datetimeFormat = "dd-MM-yyyy HH:mm";
  
  public CommonModelBeanUtil()
  {
  }
  
  public String getDecimalPad(String s, int pad)
  {
    if(s==null || s.length()==0)return s;
    StringBuffer buffer = new StringBuffer(s);
    if(buffer.indexOf(".")==-1)buffer.append(".");
    for(int ii=0;ii<pad;ii++)
    {
      if(buffer.length()-buffer.indexOf(".")==ii+1)buffer.append("0");
    }
    return buffer.toString();
  }
  
  private String getFormat(String str)
  {
    String format = "";
    if(str.indexOf("-")>0)
    {
      if(str.indexOf(":")>0)format=datetimeFormat;
      else format = dateFormat;
    }
    else if(str.indexOf("/")>0)
    {
      if(str.indexOf(":")>0)format=datetimeFormat.replaceAll("[-]","/");
      else format = dateFormat.replaceAll("[-]","/") ;
    }
    return format;
  }

  public String getDateString(Date date)
  {
    if(date==null)return null;
    DateFormat formatter = new SimpleDateFormat(dateFormat);
    return formatter.format(date);
  }
  public Date setDateString(String str)
  {
    try
    {
      SimpleDateFormat sdf = new SimpleDateFormat(getFormat(str));
      return sdf.parse(str);
    }
    catch (Exception e)
    {
      return null;
    }
  }

  public String getDateTimeString(Date date)
  {
    if(date==null)return null;
    DateFormat formatter = new SimpleDateFormat(datetimeFormat);
    return formatter.format(date);
  }
  public Date setDateTimeString(String str)
  {
    try
    {
      SimpleDateFormat sdf = new SimpleDateFormat(getFormat(str));
      return sdf.parse(str);
    }
    catch (Exception e)
    {
      return null;
    }
  }

  public String formatVoyageNo(String voyageNo)
  {
    return "V/"+voyageNo.substring(0,4)+voyageNo.substring(4,6)+"/"+voyageNo.substring(6,voyageNo.length());
  }  

  public String rightPad(String s, int length, char pad) 
  {
    StringBuffer buffer = new StringBuffer(s);
    while (buffer.length() < length) {
      buffer.insert(0, pad);
    }
    return buffer.toString();
  }
  
}