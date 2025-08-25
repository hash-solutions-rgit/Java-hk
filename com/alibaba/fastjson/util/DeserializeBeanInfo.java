package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class DeserializeBeanInfo {
  private Constructor<?> creatorConstructor;
  
  private Constructor<?> defaultConstructor;
  
  private Method factoryMethod;
  
  private final List<FieldInfo> fieldList = new ArrayList<FieldInfo>();
  
  private int parserFeatures = 0;
  
  private final List<FieldInfo> sortedFieldList = new ArrayList<FieldInfo>();
  
  public DeserializeBeanInfo(Class<?> paramClass) {
    this.parserFeatures = TypeUtils.getParserFeatures(paramClass);
  }
  
  public static DeserializeBeanInfo computeSetters(Class<?> paramClass, Type paramType) {
    StringBuilder stringBuilder;
    DeserializeBeanInfo deserializeBeanInfo = new DeserializeBeanInfo(paramClass);
    Constructor<?> constructor = getDefaultConstructor(paramClass);
    if (constructor != null) {
      TypeUtils.setAccessible(constructor);
      deserializeBeanInfo.setDefaultConstructor(constructor);
    } else if (constructor == null && !paramClass.isInterface() && !Modifier.isAbstract(paramClass.getModifiers())) {
      constructor = getCreatorConstructor(paramClass);
      if (constructor != null) {
        TypeUtils.setAccessible(constructor);
        deserializeBeanInfo.setCreatorConstructor(constructor);
        byte b = 0;
        while (b < (constructor.getParameterTypes()).length) {
          Annotation[] arrayOfAnnotation = constructor.getParameterAnnotations()[b];
          int m = arrayOfAnnotation.length;
          int k = 0;
          while (true) {
            if (k < m) {
              Annotation annotation = arrayOfAnnotation[k];
              if (annotation instanceof JSONField) {
                JSONField jSONField = (JSONField)annotation;
                break;
              } 
              k++;
              continue;
            } 
            arrayOfAnnotation = null;
            break;
          } 
          if (arrayOfAnnotation != null) {
            Class<?> clazz = constructor.getParameterTypes()[b];
            Type type = constructor.getGenericParameterTypes()[b];
            Field field = TypeUtils.getField(paramClass, arrayOfAnnotation.name());
            m = arrayOfAnnotation.ordinal();
            k = SerializerFeature.of(arrayOfAnnotation.serialzeFeatures());
            deserializeBeanInfo.add(new FieldInfo(arrayOfAnnotation.name(), paramClass, clazz, type, field, m, k));
            b++;
            continue;
          } 
          throw new JSONException("illegal json creator");
        } 
        return deserializeBeanInfo;
      } 
      Method method = getFactoryMethod(paramClass);
      if (method != null) {
        TypeUtils.setAccessible(method);
        deserializeBeanInfo.setFactoryMethod(method);
        byte b = 0;
        while (b < (method.getParameterTypes()).length) {
          Annotation[] arrayOfAnnotation = method.getParameterAnnotations()[b];
          int m = arrayOfAnnotation.length;
          int k = 0;
          while (true) {
            if (k < m) {
              Annotation annotation = arrayOfAnnotation[k];
              if (annotation instanceof JSONField) {
                JSONField jSONField = (JSONField)annotation;
                break;
              } 
              k++;
              continue;
            } 
            arrayOfAnnotation = null;
            break;
          } 
          if (arrayOfAnnotation != null) {
            Class<?> clazz = method.getParameterTypes()[b];
            Type type = method.getGenericParameterTypes()[b];
            Field field = TypeUtils.getField(paramClass, arrayOfAnnotation.name());
            k = arrayOfAnnotation.ordinal();
            m = SerializerFeature.of(arrayOfAnnotation.serialzeFeatures());
            deserializeBeanInfo.add(new FieldInfo(arrayOfAnnotation.name(), paramClass, clazz, type, field, k, m));
            b++;
            continue;
          } 
          throw new JSONException("illegal json creator");
        } 
        return deserializeBeanInfo;
      } 
      stringBuilder = new StringBuilder();
      stringBuilder.append("default constructor not found. ");
      stringBuilder.append(paramClass);
      throw new JSONException(stringBuilder.toString());
    } 
    Method[] arrayOfMethod = paramClass.getMethods();
    int j = arrayOfMethod.length;
    for (int i = 0;; i++) {
      null = 1;
      if (i < j) {
        int k;
        String str1;
        Method method = arrayOfMethod[i];
        String str2 = method.getName();
        if (str2.length() < 4 || Modifier.isStatic(method.getModifiers()) || (!method.getReturnType().equals(void.class) && !method.getReturnType().equals(paramClass)) || (method.getParameterTypes()).length != 1)
          continue; 
        JSONField jSONField2 = method.<JSONField>getAnnotation(JSONField.class);
        JSONField jSONField1 = jSONField2;
        if (jSONField2 == null)
          jSONField1 = TypeUtils.getSupperMethodAnnotation(paramClass, method); 
        if (jSONField1 != null) {
          if (!jSONField1.deserialize())
            continue; 
          k = jSONField1.ordinal();
          null = SerializerFeature.of(jSONField1.serialzeFeatures());
          if (jSONField1.name().length() != 0) {
            deserializeBeanInfo.add(new FieldInfo(jSONField1.name(), method, null, paramClass, (Type)stringBuilder, k, null));
            TypeUtils.setAccessible(method);
            continue;
          } 
        } else {
          k = 0;
          null = 0;
        } 
        if (!str2.startsWith("set"))
          continue; 
        char c = str2.charAt(3);
        if (Character.isUpperCase(c)) {
          if (TypeUtils.compatibleWithJavaBean) {
            str1 = TypeUtils.decapitalize(str2.substring(3));
          } else {
            StringBuilder stringBuilder1 = new StringBuilder();
            stringBuilder1.append(Character.toLowerCase(str2.charAt(3)));
            stringBuilder1.append(str2.substring(4));
            str1 = stringBuilder1.toString();
          } 
        } else if (c == '_') {
          str1 = str2.substring(4);
        } else if (c == 'f') {
          str1 = str2.substring(3);
        } else if (str2.length() >= 5 && Character.isUpperCase(str2.charAt(4))) {
          str1 = TypeUtils.decapitalize(str2.substring(3));
        } else {
          continue;
        } 
        Field field2 = TypeUtils.getField(paramClass, str1);
        Field field1 = field2;
        if (field2 == null) {
          field1 = field2;
          if (method.getParameterTypes()[0] == boolean.class) {
            StringBuilder stringBuilder1 = new StringBuilder();
            stringBuilder1.append("is");
            stringBuilder1.append(Character.toUpperCase(str1.charAt(0)));
            stringBuilder1.append(str1.substring(1));
            field1 = TypeUtils.getField(paramClass, stringBuilder1.toString());
          } 
        } 
        if (field1 != null) {
          JSONField jSONField = field1.<JSONField>getAnnotation(JSONField.class);
          if (jSONField != null) {
            int n = jSONField.ordinal();
            int m = SerializerFeature.of(jSONField.serialzeFeatures());
            k = n;
            null = m;
            if (jSONField.name().length() != 0) {
              deserializeBeanInfo.add(new FieldInfo(jSONField.name(), method, field1, paramClass, (Type)stringBuilder, n, m));
              continue;
            } 
          } 
        } 
        deserializeBeanInfo.add(new FieldInfo(str1, method, null, paramClass, (Type)stringBuilder, k, null));
        TypeUtils.setAccessible(method);
        continue;
      } 
      for (Field field : paramClass.getFields()) {
        if (!Modifier.isStatic(field.getModifiers())) {
          Iterator<FieldInfo> iterator = deserializeBeanInfo.getFieldList().iterator();
          i = 0;
          while (iterator.hasNext()) {
            if (((FieldInfo)iterator.next()).getName().equals(field.getName()))
              i = null; 
          } 
          if (i == 0) {
            boolean bool;
            String str = field.getName();
            JSONField jSONField = field.<JSONField>getAnnotation(JSONField.class);
            if (jSONField != null) {
              i = jSONField.ordinal();
              bool = SerializerFeature.of(jSONField.serialzeFeatures());
              if (jSONField.name().length() != 0)
                str = jSONField.name(); 
            } else {
              i = 0;
              bool = false;
            } 
            deserializeBeanInfo.add(new FieldInfo(str, null, field, paramClass, (Type)stringBuilder, i, bool));
          } 
        } 
      } 
      for (Method method : paramClass.getMethods()) {
        String str = method.getName();
        if (str.length() >= 4 && !Modifier.isStatic(method.getModifiers()) && str.startsWith("get") && Character.isUpperCase(str.charAt(3)) && (method.getParameterTypes()).length == 0 && (Collection.class.isAssignableFrom(method.getReturnType()) || Map.class.isAssignableFrom(method.getReturnType()))) {
          JSONField jSONField = method.<JSONField>getAnnotation(JSONField.class);
          if (jSONField != null && jSONField.name().length() > 0) {
            str = jSONField.name();
          } else {
            StringBuilder stringBuilder1 = new StringBuilder();
            stringBuilder1.append(Character.toLowerCase(str.charAt(3)));
            stringBuilder1.append(str.substring(4));
            str = stringBuilder1.toString();
          } 
          deserializeBeanInfo.add(new FieldInfo(str, method, null, paramClass, (Type)stringBuilder));
          TypeUtils.setAccessible(method);
        } 
      } 
      return deserializeBeanInfo;
    } 
  }
  
  public static Constructor<?> getCreatorConstructor(Class<?> paramClass) {
    // Byte code:
    //   0: aload_0
    //   1: invokevirtual getDeclaredConstructors : ()[Ljava/lang/reflect/Constructor;
    //   4: astore_3
    //   5: aload_3
    //   6: arraylength
    //   7: istore_2
    //   8: iconst_0
    //   9: istore_1
    //   10: iload_1
    //   11: iload_2
    //   12: if_icmpge -> 41
    //   15: aload_3
    //   16: iload_1
    //   17: aaload
    //   18: astore_0
    //   19: aload_0
    //   20: ldc_w com/alibaba/fastjson/annotation/JSONCreator
    //   23: invokevirtual getAnnotation : (Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    //   26: checkcast com/alibaba/fastjson/annotation/JSONCreator
    //   29: ifnull -> 35
    //   32: goto -> 43
    //   35: iinc #1, 1
    //   38: goto -> 10
    //   41: aconst_null
    //   42: astore_0
    //   43: aload_0
    //   44: areturn
  }
  
  public static Constructor<?> getDefaultConstructor(Class<?> paramClass) {
    Constructor<?> constructor1;
    boolean bool = Modifier.isAbstract(paramClass.getModifiers());
    Constructor<?> constructor2 = null;
    if (bool)
      return null; 
    Constructor[] arrayOfConstructor = (Constructor[])paramClass.getDeclaredConstructors();
    int i = arrayOfConstructor.length;
    byte b = 0;
    while (true) {
      constructor1 = constructor2;
      if (b < i) {
        constructor1 = arrayOfConstructor[b];
        if ((constructor1.getParameterTypes()).length == 0)
          break; 
        b++;
        continue;
      } 
      break;
    } 
    constructor2 = constructor1;
    if (constructor1 == null) {
      constructor2 = constructor1;
      if (paramClass.isMemberClass()) {
        constructor2 = constructor1;
        if (!Modifier.isStatic(paramClass.getModifiers())) {
          arrayOfConstructor = (Constructor[])paramClass.getDeclaredConstructors();
          i = arrayOfConstructor.length;
          b = 0;
          while (true) {
            constructor2 = constructor1;
            if (b < i) {
              constructor2 = arrayOfConstructor[b];
              if ((constructor2.getParameterTypes()).length == 1 && constructor2.getParameterTypes()[0].equals(paramClass.getDeclaringClass()))
                break; 
              b++;
              continue;
            } 
            break;
          } 
        } 
      } 
    } 
    return constructor2;
  }
  
  public static Method getFactoryMethod(Class<?> paramClass) {
    Method[] arrayOfMethod = paramClass.getDeclaredMethods();
    int i = arrayOfMethod.length;
    byte b = 0;
    while (true) {
      if (b < i) {
        Method method = arrayOfMethod[b];
        if (Modifier.isStatic(method.getModifiers()) && paramClass.isAssignableFrom(method.getReturnType()) && (JSONCreator)method.<JSONCreator>getAnnotation(JSONCreator.class) != null) {
          Method method1 = method;
          break;
        } 
        b++;
        continue;
      } 
      paramClass = null;
      break;
    } 
    return (Method)paramClass;
  }
  
  public boolean add(FieldInfo paramFieldInfo) {
    for (FieldInfo fieldInfo : this.fieldList) {
      if (!fieldInfo.getName().equals(paramFieldInfo.getName()) || (fieldInfo.isGetOnly() && !paramFieldInfo.isGetOnly()))
        continue; 
      return false;
    } 
    this.fieldList.add(paramFieldInfo);
    this.sortedFieldList.add(paramFieldInfo);
    Collections.sort(this.sortedFieldList);
    return true;
  }
  
  public Constructor<?> getCreatorConstructor() {
    return this.creatorConstructor;
  }
  
  public Constructor<?> getDefaultConstructor() {
    return this.defaultConstructor;
  }
  
  public Method getFactoryMethod() {
    return this.factoryMethod;
  }
  
  public List<FieldInfo> getFieldList() {
    return this.fieldList;
  }
  
  public int getParserFeatures() {
    return this.parserFeatures;
  }
  
  public List<FieldInfo> getSortedFieldList() {
    return this.sortedFieldList;
  }
  
  public void setCreatorConstructor(Constructor<?> paramConstructor) {
    this.creatorConstructor = paramConstructor;
  }
  
  public void setDefaultConstructor(Constructor<?> paramConstructor) {
    this.defaultConstructor = paramConstructor;
  }
  
  public void setFactoryMethod(Method paramMethod) {
    this.factoryMethod = paramMethod;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjso\\util\DeserializeBeanInfo.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */