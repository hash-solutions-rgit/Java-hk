package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;

public class DateFormatDeserializer extends AbstractDateDeserializer implements ObjectDeserializer {
  public static final DateFormatDeserializer instance = new DateFormatDeserializer();
  
  protected <T> T cast(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject1, Object paramObject2) {
    if (paramObject2 == null)
      return null; 
    if (paramObject2 instanceof String) {
      String str = (String)paramObject2;
      return (T)((str.length() == 0) ? null : new SimpleDateFormat(str));
    } 
    throw new JSONException("parse error");
  }
  
  public int getFastMatchToken() {
    return 4;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\DateFormatDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */