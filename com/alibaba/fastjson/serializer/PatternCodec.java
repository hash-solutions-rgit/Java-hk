package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.regex.Pattern;

public class PatternCodec implements ObjectSerializer, ObjectDeserializer {
  public static final PatternCodec instance = new PatternCodec();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    Object object = paramDefaultJSONParser.parse();
    return (T)((object == null) ? null : Pattern.compile((String)object));
  }
  
  public int getFastMatchToken() {
    return 4;
  }
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    if (paramObject1 == null) {
      paramJSONSerializer.writeNull();
      return;
    } 
    paramJSONSerializer.write(((Pattern)paramObject1).pattern());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\PatternCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */