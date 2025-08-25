package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

public class FloatArraySerializer implements ObjectSerializer {
  public static final FloatArraySerializer instance = new FloatArraySerializer();
  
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
    int i = paramObject1.length - 1;
    if (i == -1) {
      serializeWriter.append("[]");
      return;
    } 
    serializeWriter.append('[');
    for (byte b = 0; b < i; b++) {
      Object object1 = paramObject1[b];
      if (Float.isNaN(object1)) {
        serializeWriter.writeNull();
      } else {
        serializeWriter.append(Float.toString(object1));
      } 
      serializeWriter.append(',');
    } 
    Object object = paramObject1[i];
    if (Float.isNaN(object)) {
      serializeWriter.writeNull();
    } else {
      serializeWriter.append(Float.toString(object));
    } 
    serializeWriter.append(']');
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\FloatArraySerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */