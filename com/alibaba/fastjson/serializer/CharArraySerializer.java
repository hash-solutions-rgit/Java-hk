package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

public class CharArraySerializer implements ObjectSerializer {
  public static CharArraySerializer instance = new CharArraySerializer();
  
  public final void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    SerializeWriter serializeWriter = paramJSONSerializer.getWriter();
    if (paramObject1 == null) {
      if (serializeWriter.isEnabled(SerializerFeature.WriteNullListAsEmpty)) {
        serializeWriter.write("[]");
      } else {
        serializeWriter.writeNull();
      } 
      return;
    } 
    serializeWriter.writeString(new String((char[])paramObject1));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\CharArraySerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */