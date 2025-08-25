package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

public class ArraySerializer implements ObjectSerializer {
  private final ObjectSerializer compObjectSerializer;
  
  private final Class<?> componentType;
  
  public ArraySerializer(Class<?> paramClass, ObjectSerializer paramObjectSerializer) {
    this.componentType = paramClass;
    this.compObjectSerializer = paramObjectSerializer;
  }
  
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
    Object[] arrayOfObject = (Object[])paramObject1;
    int i = arrayOfObject.length;
    SerialContext serialContext = paramJSONSerializer.getContext();
    byte b = 0;
    paramJSONSerializer.setContext(serialContext, paramObject1, paramObject2, 0);
    try {
      serializeWriter.append('[');
      while (b < i) {
        if (b != 0)
          serializeWriter.append(','); 
        paramObject1 = arrayOfObject[b];
        if (paramObject1 == null) {
          serializeWriter.append("null");
        } else if (paramObject1.getClass() == this.componentType) {
          this.compObjectSerializer.write(paramJSONSerializer, paramObject1, Integer.valueOf(b), null);
        } else {
          paramJSONSerializer.getObjectWriter(paramObject1.getClass()).write(paramJSONSerializer, paramObject1, Integer.valueOf(b), null);
        } 
        b++;
      } 
      serializeWriter.append(']');
      return;
    } finally {
      paramJSONSerializer.setContext(serialContext);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\ArraySerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */