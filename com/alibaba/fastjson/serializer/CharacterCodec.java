package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;

public class CharacterCodec implements ObjectSerializer, ObjectDeserializer {
  public static final CharacterCodec instance = new CharacterCodec();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    Object object = paramDefaultJSONParser.parse();
    return (T)((object == null) ? null : TypeUtils.castToChar(object));
  }
  
  public int getFastMatchToken() {
    return 4;
  }
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    SerializeWriter serializeWriter = paramJSONSerializer.getWriter();
    paramObject1 = paramObject1;
    if (paramObject1 == null) {
      serializeWriter.writeString("");
      return;
    } 
    if (paramObject1.charValue() == '\000') {
      serializeWriter.writeString("\000");
    } else {
      serializeWriter.writeString(paramObject1.toString());
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\CharacterCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */