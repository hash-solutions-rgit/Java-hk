package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.util.FieldInfo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;

public abstract class FieldDeserializer {
  protected final Class<?> clazz;
  
  protected final FieldInfo fieldInfo;
  
  public FieldDeserializer(Class<?> paramClass, FieldInfo paramFieldInfo) {
    this.clazz = paramClass;
    this.fieldInfo = paramFieldInfo;
  }
  
  public int getFastMatchToken() {
    return 0;
  }
  
  public Field getField() {
    return this.fieldInfo.getField();
  }
  
  public Class<?> getFieldClass() {
    return this.fieldInfo.getFieldClass();
  }
  
  public Type getFieldType() {
    return this.fieldInfo.getFieldType();
  }
  
  public Method getMethod() {
    return this.fieldInfo.getMethod();
  }
  
  public abstract void parseField(DefaultJSONParser paramDefaultJSONParser, Object paramObject, Type paramType, Map<String, Object> paramMap);
  
  public void setValue(Object paramObject, int paramInt) {
    setValue(paramObject, Integer.valueOf(paramInt));
  }
  
  public void setValue(Object paramObject, long paramLong) {
    setValue(paramObject, Long.valueOf(paramLong));
  }
  
  public void setValue(Object paramObject1, Object paramObject2) {
    Method method = this.fieldInfo.getMethod();
    if (method != null)
      try {
        if (this.fieldInfo.isGetOnly()) {
          if (Map.class.isAssignableFrom(method.getReturnType())) {
            paramObject1 = method.invoke(paramObject1, new Object[0]);
            if (paramObject1 != null)
              paramObject1.putAll((Map)paramObject2); 
          } else {
            paramObject1 = method.invoke(paramObject1, new Object[0]);
            if (paramObject1 != null)
              paramObject1.addAll((Collection)paramObject2); 
          } 
        } else {
          if (paramObject2 == null && this.fieldInfo.getFieldClass().isPrimitive())
            return; 
          method.invoke(paramObject1, new Object[] { paramObject2 });
        } 
        return;
      } catch (Exception exception) {
        paramObject2 = new StringBuilder();
        paramObject2.append("set property error, ");
        paramObject2.append(this.fieldInfo.getName());
        throw new JSONException(paramObject2.toString(), exception);
      }  
    Field field = this.fieldInfo.getField();
    if (field != null)
      try {
        field.set(exception, paramObject2);
      } catch (Exception exception1) {
        paramObject2 = new StringBuilder();
        paramObject2.append("set property error, ");
        paramObject2.append(this.fieldInfo.getName());
        throw new JSONException(paramObject2.toString(), exception1);
      }  
  }
  
  public void setValue(Object paramObject, String paramString) {
    setValue(paramObject, paramString);
  }
  
  public void setValue(Object paramObject, boolean paramBoolean) {
    setValue(paramObject, Boolean.valueOf(paramBoolean));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\FieldDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */