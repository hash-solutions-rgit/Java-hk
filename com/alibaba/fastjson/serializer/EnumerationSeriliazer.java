package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Enumeration;

public class EnumerationSeriliazer implements ObjectSerializer {
  public static EnumerationSeriliazer instance = new EnumerationSeriliazer();
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    SerializeWriter serializeWriter = paramJSONSerializer.getWriter();
    if (paramObject1 == null) {
      if (serializeWriter.isEnabled(SerializerFeature.WriteNullListAsEmpty)) {
        serializeWriter.write("[]");
      } else {
        serializeWriter.writeNull();
      } 
      return;
    } 
    Type type2 = null;
    boolean bool = paramJSONSerializer.isEnabled(SerializerFeature.WriteClassName);
    int i = 0;
    Type type1 = type2;
    if (bool) {
      type1 = type2;
      if (paramType instanceof ParameterizedType)
        type1 = ((ParameterizedType)paramType).getActualTypeArguments()[0]; 
    } 
    Enumeration enumeration = (Enumeration)paramObject1;
    SerialContext serialContext = paramJSONSerializer.getContext();
    paramJSONSerializer.setContext(serialContext, paramObject1, paramObject2, 0);
    try {
      serializeWriter.append('[');
      while (enumeration.hasMoreElements()) {
        paramObject1 = enumeration.nextElement();
        int j = i + 1;
        if (i != 0)
          serializeWriter.append(','); 
        if (paramObject1 == null) {
          serializeWriter.writeNull();
        } else {
          paramJSONSerializer.getObjectWriter(paramObject1.getClass()).write(paramJSONSerializer, paramObject1, Integer.valueOf(j - 1), type1);
        } 
        i = j;
      } 
      serializeWriter.append(']');
      return;
    } finally {
      paramJSONSerializer.setContext(serialContext);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\EnumerationSeriliazer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */