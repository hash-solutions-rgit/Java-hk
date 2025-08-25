package com.alibaba.fastjson.util;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

public class FieldInfo implements Comparable<FieldInfo> {
  private final Class<?> declaringClass;
  
  private final Field field;
  
  private final Class<?> fieldClass;
  
  private final Type fieldType;
  
  private boolean getOnly;
  
  private final Method method;
  
  private final String name;
  
  private int ordinal;
  
  public FieldInfo(String paramString, Class<?> paramClass1, Class<?> paramClass2, Type paramType, Field paramField, int paramInt1, int paramInt2) {
    this.ordinal = 0;
    this.getOnly = false;
    this.name = paramString;
    this.declaringClass = paramClass1;
    this.fieldClass = paramClass2;
    this.fieldType = paramType;
    this.method = null;
    this.field = paramField;
    this.ordinal = paramInt1;
    if (paramField != null)
      TypeUtils.setAccessible(paramField); 
  }
  
  public FieldInfo(String paramString, Method paramMethod, Field paramField) {
    this(paramString, paramMethod, paramField, (Class<?>)null, (Type)null);
  }
  
  public FieldInfo(String paramString, Method paramMethod, Field paramField, int paramInt1, int paramInt2) {
    this(paramString, paramMethod, paramField, (Class<?>)null, (Type)null, paramInt1, paramInt2);
  }
  
  public FieldInfo(String paramString, Method paramMethod, Field paramField, Class<?> paramClass, Type paramType) {
    this(paramString, paramMethod, paramField, paramClass, paramType, 0, 0);
  }
  
  public FieldInfo(String paramString, Method paramMethod, Field paramField, Class<?> paramClass, Type paramType, int paramInt1, int paramInt2) {
    Class<?> clazz1;
    Type type1;
    this.ordinal = 0;
    this.getOnly = false;
    this.name = paramString;
    this.method = paramMethod;
    this.field = paramField;
    this.ordinal = paramInt1;
    if (paramMethod != null)
      TypeUtils.setAccessible(paramMethod); 
    if (paramField != null)
      TypeUtils.setAccessible(paramField); 
    if (paramMethod != null) {
      if ((paramMethod.getParameterTypes()).length == 1) {
        clazz1 = paramMethod.getParameterTypes()[0];
        type1 = paramMethod.getGenericParameterTypes()[0];
      } else {
        clazz1 = paramMethod.getReturnType();
        type1 = paramMethod.getGenericReturnType();
        this.getOnly = true;
      } 
      this.declaringClass = paramMethod.getDeclaringClass();
    } else {
      clazz1 = type1.getType();
      Type type = type1.getGenericType();
      this.declaringClass = type1.getDeclaringClass();
      type1 = type;
    } 
    if (paramClass != null && clazz1 == Object.class && type1 instanceof TypeVariable) {
      Type type = getInheritGenericType(paramClass, (TypeVariable)type1);
      if (type != null) {
        this.fieldClass = TypeUtils.getClass(type);
        this.fieldType = type;
        return;
      } 
    } 
    Type type2 = getFieldType(paramClass, paramType, type1);
    Class<?> clazz2 = clazz1;
    if (type2 != type1)
      if (type2 instanceof ParameterizedType) {
        clazz2 = TypeUtils.getClass(type2);
      } else {
        clazz2 = clazz1;
        if (type2 instanceof Class)
          clazz2 = TypeUtils.getClass(type2); 
      }  
    this.fieldType = type2;
    this.fieldClass = clazz2;
  }
  
  public static Type getFieldType(Class<?> paramClass, Type paramType1, Type paramType2) {
    if (paramClass != null && paramType1 != null) {
      Type type;
      if (paramType2 instanceof GenericArrayType) {
        Type type1 = ((GenericArrayType)paramType2).getGenericComponentType();
        type = getFieldType(paramClass, paramType1, type1);
        return (type1 != type) ? Array.newInstance(TypeUtils.getClass(type), 0).getClass() : paramType2;
      } 
      if (!TypeUtils.isGenericParamType(paramType1))
        return paramType2; 
      if (paramType2 instanceof TypeVariable) {
        ParameterizedType parameterizedType = (ParameterizedType)TypeUtils.getGenericParamType(paramType1);
        Class<?> clazz = TypeUtils.getClass(parameterizedType);
        TypeVariable typeVariable = (TypeVariable)paramType2;
        for (byte b = 0; b < (clazz.getTypeParameters()).length; b++) {
          if (clazz.getTypeParameters()[b].getName().equals(typeVariable.getName()))
            return parameterizedType.getActualTypeArguments()[b]; 
        } 
      } 
      if (paramType2 instanceof ParameterizedType) {
        ParameterizedType parameterizedType = (ParameterizedType)paramType2;
        Type[] arrayOfType = parameterizedType.getActualTypeArguments();
        byte b = 0;
        boolean bool;
        for (bool = false; b < arrayOfType.length; bool = bool1) {
          Type type1 = arrayOfType[b];
          boolean bool1 = bool;
          if (type1 instanceof TypeVariable) {
            type1 = type1;
            bool1 = bool;
            if (paramType1 instanceof ParameterizedType) {
              ParameterizedType parameterizedType1 = (ParameterizedType)paramType1;
              byte b1 = 0;
              while (true) {
                bool1 = bool;
                if (b1 < (type.getTypeParameters()).length) {
                  if (type.getTypeParameters()[b1].getName().equals(type1.getName())) {
                    arrayOfType[b] = parameterizedType1.getActualTypeArguments()[b1];
                    bool = true;
                  } 
                  b1++;
                  continue;
                } 
                break;
              } 
            } 
          } 
          b++;
        } 
        if (bool)
          return new ParameterizedTypeImpl(arrayOfType, parameterizedType.getOwnerType(), parameterizedType.getRawType()); 
      } 
    } 
    return paramType2;
  }
  
  public static Type getInheritGenericType(Class<?> paramClass, TypeVariable<?> paramTypeVariable) {
    Object object = paramTypeVariable.getGenericDeclaration();
    while (true) {
      Type type = paramClass.getGenericSuperclass();
      if (type == null)
        return null; 
      if (type instanceof ParameterizedType) {
        ParameterizedType parameterizedType = (ParameterizedType)type;
        if (parameterizedType.getRawType() == object) {
          object = object.getTypeParameters();
          Type[] arrayOfType = parameterizedType.getActualTypeArguments();
          for (byte b = 0; b < object.length; b++) {
            if (object[b] == paramTypeVariable)
              return arrayOfType[b]; 
          } 
          return null;
        } 
      } 
      paramClass = TypeUtils.getClass(type);
      if (type == null)
        return null; 
    } 
  }
  
  public int compareTo(FieldInfo paramFieldInfo) {
    int i = this.ordinal;
    int j = paramFieldInfo.ordinal;
    return (i < j) ? -1 : ((i > j) ? 1 : this.name.compareTo(paramFieldInfo.name));
  }
  
  public String gerQualifiedName() {
    Member member = getMember();
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(member.getDeclaringClass().getName());
    stringBuilder.append(".");
    stringBuilder.append(member.getName());
    return stringBuilder.toString();
  }
  
  public Object get(Object paramObject) throws IllegalAccessException, InvocationTargetException {
    Method method = this.method;
    return (method != null) ? method.invoke(paramObject, new Object[0]) : this.field.get(paramObject);
  }
  
  public <T extends java.lang.annotation.Annotation> T getAnnotation(Class<T> paramClass) {
    Method method1 = this.method;
    if (method1 != null) {
      method1 = method1.getAnnotation((Class)paramClass);
    } else {
      method1 = null;
    } 
    Method method2 = method1;
    if (method1 == null) {
      Field field = this.field;
      method2 = method1;
      if (field != null)
        method2 = field.getAnnotation((Class)paramClass); 
    } 
    return (T)method2;
  }
  
  public Class<?> getDeclaringClass() {
    return this.declaringClass;
  }
  
  public Field getField() {
    return this.field;
  }
  
  public Class<?> getFieldClass() {
    return this.fieldClass;
  }
  
  public Type getFieldType() {
    return this.fieldType;
  }
  
  public Member getMember() {
    Method method = this.method;
    return (Member)((method != null) ? method : this.field);
  }
  
  public Method getMethod() {
    return this.method;
  }
  
  public String getName() {
    return this.name;
  }
  
  public boolean isGetOnly() {
    return this.getOnly;
  }
  
  public void set(Object paramObject1, Object paramObject2) throws IllegalAccessException, InvocationTargetException {
    Method method = this.method;
    if (method != null) {
      method.invoke(paramObject1, new Object[] { paramObject2 });
      return;
    } 
    this.field.set(paramObject1, paramObject2);
  }
  
  public void setAccessible(boolean paramBoolean) throws SecurityException {
    Method method = this.method;
    if (method != null) {
      TypeUtils.setAccessible(method);
      return;
    } 
    TypeUtils.setAccessible(this.field);
  }
  
  public String toString() {
    return this.name;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjso\\util\FieldInfo.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */