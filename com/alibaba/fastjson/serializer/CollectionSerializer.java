package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashSet;
import java.util.TreeSet;

public class CollectionSerializer implements ObjectSerializer {
  public static final CollectionSerializer instance = new CollectionSerializer();
  
  public void write(JSONSerializer paramJSONSerializer, Object<?> paramObject1, Object paramObject2, Type paramType) throws IOException {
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
    Collection collection = (Collection)paramObject1;
    SerialContext serialContext = paramJSONSerializer.getContext();
    paramJSONSerializer.setContext(serialContext, paramObject1, paramObject2, 0);
    if (paramJSONSerializer.isEnabled(SerializerFeature.WriteClassName))
      if (HashSet.class == collection.getClass()) {
        serializeWriter.append("Set");
      } else if (TreeSet.class == collection.getClass()) {
        serializeWriter.append("TreeSet");
      }  
    try {
      serializeWriter.append('[');
      for (Object paramObject2 : collection) {
        int j = i + 1;
        if (i != 0)
          serializeWriter.append(','); 
        if (paramObject2 == null) {
          serializeWriter.writeNull();
        } else {
          paramObject1 = (Object<?>)paramObject2.getClass();
          if (paramObject1 == Integer.class) {
            serializeWriter.writeInt(((Integer)paramObject2).intValue());
          } else if (paramObject1 == Long.class) {
            serializeWriter.writeLong(((Long)paramObject2).longValue());
            if (serializeWriter.isEnabled(SerializerFeature.WriteClassName))
              serializeWriter.write('L'); 
          } else {
            paramJSONSerializer.getObjectWriter((Class<?>)paramObject1).write(paramJSONSerializer, paramObject2, Integer.valueOf(j - 1), type1);
          } 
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


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\CollectionSerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */