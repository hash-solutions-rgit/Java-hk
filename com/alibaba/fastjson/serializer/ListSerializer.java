package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;

public final class ListSerializer implements ObjectSerializer {
  public static final ListSerializer instance = new ListSerializer();
  
  public final void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    boolean bool = paramJSONSerializer.isEnabled(SerializerFeature.WriteClassName);
    SerializeWriter serializeWriter = paramJSONSerializer.getWriter();
    if (bool && paramType instanceof ParameterizedType) {
      paramType = ((ParameterizedType)paramType).getActualTypeArguments()[0];
    } else {
      paramType = null;
    } 
    if (paramObject1 == null) {
      if (serializeWriter.isEnabled(SerializerFeature.WriteNullListAsEmpty)) {
        serializeWriter.write("[]");
      } else {
        serializeWriter.writeNull();
      } 
      return;
    } 
    List list = (List)paramObject1;
    if (list.size() == 0) {
      serializeWriter.append("[]");
      return;
    } 
    SerialContext serialContext = paramJSONSerializer.getContext();
    paramJSONSerializer.setContext(serialContext, paramObject1, paramObject2, 0);
    try {
      Iterator<Object> iterator1;
      if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
        serializeWriter.append('[');
        paramJSONSerializer.incrementIndent();
        iterator1 = list.iterator();
        for (byte b1 = 0; iterator1.hasNext(); b1++) {
          Object object = iterator1.next();
          if (b1)
            serializeWriter.append(','); 
          paramJSONSerializer.println();
          if (object != null) {
            if (paramJSONSerializer.containsReference(object)) {
              paramJSONSerializer.writeReference(object);
            } else {
              ObjectSerializer objectSerializer = paramJSONSerializer.getObjectWriter(object.getClass());
              SerialContext serialContext1 = new SerialContext();
              this(serialContext, paramObject1, paramObject2, 0);
              paramJSONSerializer.setContext(serialContext1);
              objectSerializer.write(paramJSONSerializer, object, Integer.valueOf(b1), paramType);
            } 
          } else {
            paramJSONSerializer.getWriter().writeNull();
          } 
        } 
        paramJSONSerializer.decrementIdent();
        paramJSONSerializer.println();
        serializeWriter.append(']');
        return;
      } 
      serializeWriter.append('[');
      Iterator<Object> iterator2 = iterator1.iterator();
      for (byte b = 0; iterator2.hasNext(); b++) {
        iterator1 = (Iterator<Object>)iterator2.next();
        if (b)
          serializeWriter.append(','); 
        if (iterator1 == null) {
          serializeWriter.append("null");
        } else {
          Class<?> clazz = iterator1.getClass();
          if (clazz == Integer.class) {
            serializeWriter.writeInt(((Integer)iterator1).intValue());
          } else if (clazz == Long.class) {
            long l = ((Long)iterator1).longValue();
            if (bool) {
              serializeWriter.writeLongAndChar(l, 'L');
            } else {
              serializeWriter.writeLong(l);
            } 
          } else {
            SerialContext serialContext1 = new SerialContext();
            this(serialContext, paramObject1, paramObject2, 0);
            paramJSONSerializer.setContext(serialContext1);
            if (paramJSONSerializer.containsReference(iterator1)) {
              paramJSONSerializer.writeReference(iterator1);
            } else {
              paramJSONSerializer.getObjectWriter(iterator1.getClass()).write(paramJSONSerializer, iterator1, Integer.valueOf(b), paramType);
            } 
          } 
        } 
      } 
      serializeWriter.append(']');
      return;
    } finally {
      paramJSONSerializer.setContext(serialContext);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\ListSerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */