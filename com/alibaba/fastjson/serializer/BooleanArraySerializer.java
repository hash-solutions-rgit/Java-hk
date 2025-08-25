package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

public class BooleanArraySerializer implements ObjectSerializer {
  public static BooleanArraySerializer instance = new BooleanArraySerializer();
  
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
    paramObject1 = paramObject1;
    serializeWriter.write('[');
    for (byte b = 0; b < paramObject1.length; b++) {
      if (b != 0)
        serializeWriter.write(','); 
      serializeWriter.write(paramObject1[b]);
    } 
    serializeWriter.write(']');
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\BooleanArraySerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */