package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

public class ObjectArraySerializer implements ObjectSerializer {
  public static final ObjectArraySerializer instance = new ObjectArraySerializer();
  
  public final void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object<?> paramObject2, Type<?> paramType) throws IOException {
    SerializeWriter serializeWriter = paramJSONSerializer.getWriter();
    Object[] arrayOfObject = (Object[])paramObject1;
    if (paramObject1 == null) {
      if (serializeWriter.isEnabled(SerializerFeature.WriteNullListAsEmpty)) {
        serializeWriter.write("[]");
      } else {
        serializeWriter.writeNull();
      } 
      return;
    } 
    int i = arrayOfObject.length;
    int j = i - 1;
    if (j == -1) {
      serializeWriter.append("[]");
      return;
    } 
    SerialContext serialContext = paramJSONSerializer.getContext();
    byte b1 = 0;
    byte b2 = 0;
    paramJSONSerializer.setContext(serialContext, paramObject1, paramObject2, 0);
    try {
      serializeWriter.append('[');
      if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
        paramJSONSerializer.incrementIndent();
        paramJSONSerializer.println();
        for (b1 = b2; b1 < i; b1++) {
          if (b1 != 0) {
            serializeWriter.write(',');
            paramJSONSerializer.println();
          } 
          paramJSONSerializer.write(arrayOfObject[b1]);
        } 
        paramJSONSerializer.decrementIdent();
        paramJSONSerializer.println();
        serializeWriter.write(']');
        return;
      } 
      paramObject2 = null;
      paramObject1 = null;
      while (b1 < j) {
        Object object = arrayOfObject[b1];
        if (object == null) {
          serializeWriter.append("null,");
        } else {
          if (paramJSONSerializer.containsReference(object)) {
            paramJSONSerializer.writeReference(object);
          } else {
            paramType = object.getClass();
            if (paramType == paramObject2) {
              paramObject1.write(paramJSONSerializer, object, null, null);
            } else {
              paramObject1 = paramJSONSerializer.getObjectWriter((Class<?>)paramType);
              paramObject1.write(paramJSONSerializer, object, null, null);
              paramObject2 = (Object<?>)paramType;
            } 
          } 
          serializeWriter.append(',');
        } 
        b1++;
      } 
      paramObject1 = arrayOfObject[j];
      if (paramObject1 == null) {
        serializeWriter.append("null]");
      } else {
        if (paramJSONSerializer.containsReference(paramObject1)) {
          paramJSONSerializer.writeReference(paramObject1);
        } else {
          paramJSONSerializer.writeWithFieldName(paramObject1, Integer.valueOf(j));
        } 
        serializeWriter.append(']');
      } 
      return;
    } finally {
      paramJSONSerializer.setContext(serialContext);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\ObjectArraySerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */