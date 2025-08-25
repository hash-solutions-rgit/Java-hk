package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.util.FieldInfo;
import java.util.Collection;

public class ObjectFieldSerializer extends FieldSerializer {
  private String format;
  
  private RuntimeSerializerInfo runtimeInfo;
  
  boolean writeEnumUsingToString;
  
  boolean writeNullBooleanAsFalse;
  
  boolean writeNullListAsEmpty;
  
  boolean writeNullStringAsEmpty;
  
  boolean writeNumberAsZero;
  
  public ObjectFieldSerializer(FieldInfo paramFieldInfo) {
    super(paramFieldInfo);
    byte b = 0;
    this.writeNumberAsZero = false;
    this.writeNullStringAsEmpty = false;
    this.writeNullBooleanAsFalse = false;
    this.writeNullListAsEmpty = false;
    this.writeEnumUsingToString = false;
    JSONField jSONField = (JSONField)paramFieldInfo.getAnnotation(JSONField.class);
    if (jSONField != null) {
      String str = jSONField.format();
      this.format = str;
      if (str.trim().length() == 0)
        this.format = null; 
      SerializerFeature[] arrayOfSerializerFeature = jSONField.serialzeFeatures();
      int i = arrayOfSerializerFeature.length;
      while (b < i) {
        SerializerFeature serializerFeature = arrayOfSerializerFeature[b];
        if (serializerFeature == SerializerFeature.WriteNullNumberAsZero) {
          this.writeNumberAsZero = true;
        } else if (serializerFeature == SerializerFeature.WriteNullStringAsEmpty) {
          this.writeNullStringAsEmpty = true;
        } else if (serializerFeature == SerializerFeature.WriteNullBooleanAsFalse) {
          this.writeNullBooleanAsFalse = true;
        } else if (serializerFeature == SerializerFeature.WriteNullListAsEmpty) {
          this.writeNullListAsEmpty = true;
        } else if (serializerFeature == SerializerFeature.WriteEnumUsingToString) {
          this.writeEnumUsingToString = true;
        } 
        b++;
      } 
    } 
  }
  
  public void writeProperty(JSONSerializer paramJSONSerializer, Object paramObject) throws Exception {
    writePrefix(paramJSONSerializer);
    writeValue(paramJSONSerializer, paramObject);
  }
  
  public void writeValue(JSONSerializer paramJSONSerializer, Object paramObject) throws Exception {
    String str = this.format;
    if (str != null) {
      paramJSONSerializer.writeWithFormat(paramObject, str);
      return;
    } 
    if (this.runtimeInfo == null) {
      Class<?> clazz1;
      if (paramObject == null) {
        clazz1 = this.fieldInfo.getFieldClass();
      } else {
        clazz1 = paramObject.getClass();
      } 
      this.runtimeInfo = new RuntimeSerializerInfo(paramJSONSerializer.getObjectWriter(clazz1), clazz1);
    } 
    RuntimeSerializerInfo runtimeSerializerInfo = this.runtimeInfo;
    if (paramObject == null) {
      if (this.writeNumberAsZero && Number.class.isAssignableFrom(runtimeSerializerInfo.runtimeFieldClass)) {
        paramJSONSerializer.getWriter().write('0');
        return;
      } 
      if (this.writeNullStringAsEmpty && String.class == runtimeSerializerInfo.runtimeFieldClass) {
        paramJSONSerializer.getWriter().write("\"\"");
        return;
      } 
      if (this.writeNullBooleanAsFalse && Boolean.class == runtimeSerializerInfo.runtimeFieldClass) {
        paramJSONSerializer.getWriter().write("false");
        return;
      } 
      if (this.writeNullListAsEmpty && Collection.class.isAssignableFrom(runtimeSerializerInfo.runtimeFieldClass)) {
        paramJSONSerializer.getWriter().write("[]");
        return;
      } 
      runtimeSerializerInfo.fieldSerializer.write(paramJSONSerializer, null, this.fieldInfo.getName(), null);
      return;
    } 
    if (this.writeEnumUsingToString == true && runtimeSerializerInfo.runtimeFieldClass.isEnum()) {
      paramJSONSerializer.getWriter().writeString(((Enum)paramObject).name());
      return;
    } 
    Class<?> clazz = paramObject.getClass();
    if (clazz == runtimeSerializerInfo.runtimeFieldClass) {
      runtimeSerializerInfo.fieldSerializer.write(paramJSONSerializer, paramObject, this.fieldInfo.getName(), this.fieldInfo.getFieldType());
      return;
    } 
    paramJSONSerializer.getObjectWriter(clazz).write(paramJSONSerializer, paramObject, this.fieldInfo.getName(), this.fieldInfo.getFieldType());
  }
  
  static class RuntimeSerializerInfo {
    ObjectSerializer fieldSerializer;
    
    Class<?> runtimeFieldClass;
    
    public RuntimeSerializerInfo(ObjectSerializer param1ObjectSerializer, Class<?> param1Class) {
      this.fieldSerializer = param1ObjectSerializer;
      this.runtimeFieldClass = param1Class;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\ObjectFieldSerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */