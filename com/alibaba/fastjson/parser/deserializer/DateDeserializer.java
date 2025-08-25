package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONScanner;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateDeserializer extends AbstractDateDeserializer implements ObjectDeserializer {
  public static final DateDeserializer instance = new DateDeserializer();
  
  protected <T> T cast(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject1, Object paramObject2) {
    if (paramObject2 == null)
      return null; 
    if (paramObject2 instanceof Date)
      return (T)paramObject2; 
    if (paramObject2 instanceof Number)
      return (T)new Date(((Number)paramObject2).longValue()); 
    if (paramObject2 instanceof String) {
      paramObject1 = paramObject2;
      if (paramObject1.length() == 0)
        return null; 
      paramObject2 = new JSONScanner((String)paramObject1);
      try {
        Date date;
        if (paramObject2.scanISO8601DateIfMatch(false)) {
          Calendar calendar = paramObject2.getCalendar();
          if (paramType == Calendar.class)
            return (T)calendar; 
          date = calendar.getTime();
          return (T)date;
        } 
        paramObject2.close();
        DateFormat dateFormat = date.getDateFormat();
      } finally {
        paramObject2.close();
      } 
    } 
    throw new JSONException("parse error");
  }
  
  public int getFastMatchToken() {
    return 2;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\DateDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */