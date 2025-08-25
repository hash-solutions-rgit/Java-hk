package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Locale;

public class LocaleCodec implements ObjectSerializer, ObjectDeserializer {
  public static final LocaleCodec instance = new LocaleCodec();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    String str = (String)paramDefaultJSONParser.parse();
    if (str == null)
      return null; 
    String[] arrayOfString = str.split("_");
    return (T)((arrayOfString.length == 1) ? new Locale(arrayOfString[0]) : ((arrayOfString.length == 2) ? new Locale(arrayOfString[0], arrayOfString[1]) : new Locale(arrayOfString[0], arrayOfString[1], arrayOfString[2])));
  }
  
  public int getFastMatchToken() {
    return 4;
  }
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    if (paramObject1 == null) {
      paramJSONSerializer.writeNull();
      return;
    } 
    paramJSONSerializer.write(((Locale)paramObject1).toString());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\LocaleCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */