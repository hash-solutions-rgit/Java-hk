package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;

public class TimestampDeserializer extends AbstractDateDeserializer implements ObjectDeserializer {
  public static final TimestampDeserializer instance = new TimestampDeserializer();
  
  protected <T> T cast(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject1, Object paramObject2) {
    if (paramObject2 == null)
      return null; 
    if (paramObject2 instanceof Date)
      return (T)new Timestamp(((Date)paramObject2).getTime()); 
    if (paramObject2 instanceof Number)
      return (T)new Timestamp(((Number)paramObject2).longValue()); 
    if (paramObject2 instanceof String) {
      String str = (String)paramObject2;
      if (str.length() == 0)
        return null; 
      DateFormat dateFormat = paramDefaultJSONParser.getDateFormat();
      try {
        return (T)new Timestamp(dateFormat.parse(str).getTime());
      } catch (ParseException parseException) {
        return (T)new Timestamp(Long.parseLong(str));
      } 
    } 
    throw new JSONException("parse error");
  }
  
  public int getFastMatchToken() {
    return 2;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\TimestampDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */