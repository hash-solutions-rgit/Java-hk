package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.UUID;

public class UUIDCodec implements ObjectSerializer, ObjectDeserializer {
  public static final UUIDCodec instance = new UUIDCodec();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    String str = (String)paramDefaultJSONParser.parse();
    return (T)((str == null) ? null : UUID.fromString(str));
  }
  
  public int getFastMatchToken() {
    return 4;
  }
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    if (paramObject1 == null) {
      paramJSONSerializer.writeNull();
      return;
    } 
    paramJSONSerializer.write(((UUID)paramObject1).toString());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\UUIDCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */