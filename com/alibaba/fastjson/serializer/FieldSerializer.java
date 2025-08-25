package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.util.FieldInfo;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public abstract class FieldSerializer {
  private final String double_quoted_fieldPrefix;
  
  protected final FieldInfo fieldInfo;
  
  private final String single_quoted_fieldPrefix;
  
  private final String un_quoted_fieldPrefix;
  
  private boolean writeNull;
  
  public FieldSerializer(FieldInfo paramFieldInfo) {
    byte b = 0;
    this.writeNull = false;
    this.fieldInfo = paramFieldInfo;
    paramFieldInfo.setAccessible(true);
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append('"');
    stringBuilder.append(paramFieldInfo.getName());
    stringBuilder.append("\":");
    this.double_quoted_fieldPrefix = stringBuilder.toString();
    stringBuilder = new StringBuilder();
    stringBuilder.append('\'');
    stringBuilder.append(paramFieldInfo.getName());
    stringBuilder.append("':");
    this.single_quoted_fieldPrefix = stringBuilder.toString();
    stringBuilder = new StringBuilder();
    stringBuilder.append(paramFieldInfo.getName());
    stringBuilder.append(":");
    this.un_quoted_fieldPrefix = stringBuilder.toString();
    JSONField jSONField = (JSONField)paramFieldInfo.getAnnotation(JSONField.class);
    if (jSONField != null) {
      SerializerFeature[] arrayOfSerializerFeature = jSONField.serialzeFeatures();
      int i = arrayOfSerializerFeature.length;
      while (b < i) {
        if (arrayOfSerializerFeature[b] == SerializerFeature.WriteMapNullValue)
          this.writeNull = true; 
        b++;
      } 
    } 
  }
  
  public Field getField() {
    return this.fieldInfo.getField();
  }
  
  public Method getMethod() {
    return this.fieldInfo.getMethod();
  }
  
  public String getName() {
    return this.fieldInfo.getName();
  }
  
  public Object getPropertyValue(Object paramObject) throws Exception {
    try {
      return this.fieldInfo.get(paramObject);
    } catch (Exception exception) {
      paramObject = new StringBuilder();
      paramObject.append("get property error。 ");
      paramObject.append(this.fieldInfo.gerQualifiedName());
      throw new JSONException(paramObject.toString(), exception);
    } 
  }
  
  public boolean isWriteNull() {
    return this.writeNull;
  }
  
  public void writePrefix(JSONSerializer paramJSONSerializer) throws IOException {
    SerializeWriter serializeWriter = paramJSONSerializer.getWriter();
    if (paramJSONSerializer.isEnabled(SerializerFeature.QuoteFieldNames)) {
      if (paramJSONSerializer.isEnabled(SerializerFeature.UseSingleQuotes)) {
        serializeWriter.write(this.single_quoted_fieldPrefix);
      } else {
        serializeWriter.write(this.double_quoted_fieldPrefix);
      } 
    } else {
      serializeWriter.write(this.un_quoted_fieldPrefix);
    } 
  }
  
  public abstract void writeProperty(JSONSerializer paramJSONSerializer, Object paramObject) throws Exception;
  
  public abstract void writeValue(JSONSerializer paramJSONSerializer, Object paramObject) throws Exception;
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\FieldSerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */