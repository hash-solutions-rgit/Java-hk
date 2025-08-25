package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.DateDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Calendar;
import java.util.Date;

public class CalendarCodec implements ObjectSerializer, ObjectDeserializer {
  public static final CalendarCodec instance = new CalendarCodec();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    Object object = DateDeserializer.instance.deserialze(paramDefaultJSONParser, paramType, paramObject);
    if (object instanceof Calendar)
      return (T)object; 
    object = object;
    if (object == null)
      return null; 
    Calendar calendar = Calendar.getInstance();
    calendar.setTime((Date)object);
    return (T)calendar;
  }
  
  public int getFastMatchToken() {
    return 2;
  }
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    paramJSONSerializer.write(((Calendar)paramObject1).getTime());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\CalendarCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */