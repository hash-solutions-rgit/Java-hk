package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class JavaBeanSerializer implements ObjectSerializer {
  private int features = 0;
  
  private final FieldSerializer[] getters;
  
  private final FieldSerializer[] sortedGetters;
  
  public JavaBeanSerializer(Class<?> paramClass) {
    this(paramClass, (Map<String, String>)null);
  }
  
  public JavaBeanSerializer(Class<?> paramClass, Map<String, String> paramMap) {
    this.features = TypeUtils.getSerializeFeatures(paramClass);
    ArrayList<FieldSerializer> arrayList2 = new ArrayList();
    Iterator<FieldInfo> iterator2 = TypeUtils.computeGetters(paramClass, paramMap, false).iterator();
    while (iterator2.hasNext())
      arrayList2.add(createFieldSerializer(iterator2.next())); 
    this.getters = arrayList2.<FieldSerializer>toArray(new FieldSerializer[arrayList2.size()]);
    ArrayList<FieldSerializer> arrayList1 = new ArrayList();
    Iterator<FieldInfo> iterator1 = TypeUtils.computeGetters(paramClass, paramMap, true).iterator();
    while (iterator1.hasNext())
      arrayList1.add(createFieldSerializer(iterator1.next())); 
    this.sortedGetters = arrayList1.<FieldSerializer>toArray(new FieldSerializer[arrayList1.size()]);
  }
  
  public JavaBeanSerializer(Class<?> paramClass, String... paramVarArgs) {
    this(paramClass, createAliasMap(paramVarArgs));
  }
  
  static Map<String, String> createAliasMap(String... paramVarArgs) {
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    int i = paramVarArgs.length;
    for (byte b = 0; b < i; b++) {
      String str = paramVarArgs[b];
      hashMap.put(str, str);
    } 
    return (Map)hashMap;
  }
  
  public FieldSerializer createFieldSerializer(FieldInfo paramFieldInfo) {
    return (FieldSerializer)((paramFieldInfo.getFieldClass() == Number.class) ? new NumberFieldSerializer(paramFieldInfo) : new ObjectFieldSerializer(paramFieldInfo));
  }
  
  public FieldSerializer[] getGetters() {
    return this.getters;
  }
  
  public boolean isWriteAsArray(JSONSerializer paramJSONSerializer) {
    return SerializerFeature.isEnabled(this.features, SerializerFeature.BeanToArray) ? true : paramJSONSerializer.isEnabled(SerializerFeature.BeanToArray);
  }
  
  protected boolean isWriteClassName(JSONSerializer paramJSONSerializer, Object paramObject1, Type paramType, Object paramObject2) {
    return paramJSONSerializer.isWriteClassName(paramType, paramObject1);
  }
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    byte b1;
    byte b2;
    FieldSerializer[] arrayOfFieldSerializer;
    SerializeWriter serializeWriter = paramJSONSerializer.getWriter();
    if (paramObject1 == null) {
      serializeWriter.writeNull();
      return;
    } 
    if (writeReference(paramJSONSerializer, paramObject1))
      return; 
    if (serializeWriter.isEnabled(SerializerFeature.SortField)) {
      arrayOfFieldSerializer = this.sortedGetters;
    } else {
      arrayOfFieldSerializer = this.getters;
    } 
    SerialContext serialContext = paramJSONSerializer.getContext();
    paramJSONSerializer.setContext(serialContext, paramObject1, paramObject2, this.features);
    boolean bool = isWriteAsArray(paramJSONSerializer);
    if (bool) {
      b2 = 91;
    } else {
      b2 = 123;
    } 
    if (bool) {
      b1 = 93;
    } else {
      b1 = 125;
    } 
    try {
      boolean bool1;
      serializeWriter.append(b2);
      if (arrayOfFieldSerializer.length > 0 && serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
        paramJSONSerializer.incrementIndent();
        paramJSONSerializer.println();
      } 
      if (isWriteClassName(paramJSONSerializer, paramObject1, paramType, paramObject2) && paramObject1.getClass() != paramType) {
        serializeWriter.writeFieldName(JSON.DEFAULT_TYPE_KEY);
        paramJSONSerializer.write(paramObject1.getClass());
        bool1 = true;
      } else {
        bool1 = false;
      } 
      if (bool1) {
        b2 = 44;
      } else {
        b2 = 0;
      } 
      if (FilterUtils.writeBefore(paramJSONSerializer, paramObject1, b2) == ',') {
        bool1 = true;
      } else {
        bool1 = false;
      } 
      for (byte b = 0; b < arrayOfFieldSerializer.length; b++) {
        paramObject2 = arrayOfFieldSerializer[b];
        if (paramJSONSerializer.isEnabled(SerializerFeature.SkipTransientField)) {
          Field field = paramObject2.getField();
          if (field != null && Modifier.isTransient(field.getModifiers()))
            continue; 
        } 
        if (!FilterUtils.applyName(paramJSONSerializer, paramObject1, paramObject2.getName()))
          continue; 
        Object object1 = paramObject2.getPropertyValue(paramObject1);
        if (!FilterUtils.apply(paramJSONSerializer, paramObject1, paramObject2.getName(), object1))
          continue; 
        String str = FilterUtils.processKey(paramJSONSerializer, paramObject1, paramObject2.getName(), object1);
        Object object2 = FilterUtils.processValue(paramJSONSerializer, paramObject1, paramObject2.getName(), object1);
        if (object2 == null && !bool && !paramObject2.isWriteNull() && !paramJSONSerializer.isEnabled(SerializerFeature.WriteMapNullValue))
          continue; 
        if (object2 != null && paramJSONSerializer.isEnabled(SerializerFeature.NotWriteDefaultValue)) {
          Class<byte> clazz = ((FieldSerializer)paramObject2).fieldInfo.getFieldClass();
          if ((clazz == byte.class && object2 instanceof Byte && ((Byte)object2).byteValue() == 0) || (clazz == short.class && object2 instanceof Short && ((Short)object2).shortValue() == 0) || (clazz == int.class && object2 instanceof Integer && ((Integer)object2).intValue() == 0) || (clazz == long.class && object2 instanceof Long && ((Long)object2).longValue() == 0L) || (clazz == float.class && object2 instanceof Float && ((Float)object2).floatValue() == 0.0F) || (clazz == double.class && object2 instanceof Double && ((Double)object2).doubleValue() == 0.0D) || (clazz == boolean.class && object2 instanceof Boolean && !((Boolean)object2).booleanValue()))
            continue; 
        } 
        if (bool1) {
          serializeWriter.append(',');
          if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat))
            paramJSONSerializer.println(); 
        } 
        if (str != paramObject2.getName()) {
          if (!bool)
            serializeWriter.writeFieldName(str); 
          paramJSONSerializer.write(object2);
        } else if (object1 != object2) {
          if (!bool)
            paramObject2.writePrefix(paramJSONSerializer); 
          paramJSONSerializer.write(object2);
        } else if (!bool) {
          paramObject2.writeProperty(paramJSONSerializer, object2);
        } else {
          paramObject2.writeValue(paramJSONSerializer, object2);
        } 
        bool1 = true;
        continue;
      } 
      if (bool1) {
        b2 = 44;
      } else {
        b2 = 0;
      } 
      FilterUtils.writeAfter(paramJSONSerializer, paramObject1, b2);
      if (arrayOfFieldSerializer.length > 0 && serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
        paramJSONSerializer.decrementIdent();
        paramJSONSerializer.println();
      } 
      serializeWriter.append(b1);
      paramJSONSerializer.setContext(serialContext);
      return;
    } catch (Exception exception) {
      paramObject1 = new JSONException();
      super("write javaBean error", exception);
      throw paramObject1;
    } finally {}
    paramJSONSerializer.setContext(serialContext);
    throw paramObject1;
  }
  
  public boolean writeReference(JSONSerializer paramJSONSerializer, Object paramObject) {
    SerialContext serialContext = paramJSONSerializer.getContext();
    if (serialContext != null && serialContext.isEnabled(SerializerFeature.DisableCircularReferenceDetect))
      return false; 
    if (!paramJSONSerializer.containsReference(paramObject))
      return false; 
    paramJSONSerializer.writeReference(paramObject);
    return true;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\JavaBeanSerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */