package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.deserializer.ArrayDeserializer;
import com.alibaba.fastjson.parser.deserializer.ArrayListTypeFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.BooleanFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.CharArrayDeserializer;
import com.alibaba.fastjson.parser.deserializer.ClassDerializer;
import com.alibaba.fastjson.parser.deserializer.CollectionDeserializer;
import com.alibaba.fastjson.parser.deserializer.DateDeserializer;
import com.alibaba.fastjson.parser.deserializer.DateFormatDeserializer;
import com.alibaba.fastjson.parser.deserializer.DefaultFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.EnumDeserializer;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.IntegerFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.JSONArrayDeserializer;
import com.alibaba.fastjson.parser.deserializer.JSONObjectDeserializer;
import com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer;
import com.alibaba.fastjson.parser.deserializer.JavaObjectDeserializer;
import com.alibaba.fastjson.parser.deserializer.LongFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.MapDeserializer;
import com.alibaba.fastjson.parser.deserializer.NumberDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.parser.deserializer.SqlDateDeserializer;
import com.alibaba.fastjson.parser.deserializer.StackTraceElementDeserializer;
import com.alibaba.fastjson.parser.deserializer.StringFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ThrowableDeserializer;
import com.alibaba.fastjson.parser.deserializer.TimeDeserializer;
import com.alibaba.fastjson.parser.deserializer.TimestampDeserializer;
import com.alibaba.fastjson.serializer.BigDecimalCodec;
import com.alibaba.fastjson.serializer.BigIntegerCodec;
import com.alibaba.fastjson.serializer.BooleanCodec;
import com.alibaba.fastjson.serializer.CalendarCodec;
import com.alibaba.fastjson.serializer.CharacterCodec;
import com.alibaba.fastjson.serializer.CharsetCodec;
import com.alibaba.fastjson.serializer.CurrencyCodec;
import com.alibaba.fastjson.serializer.FloatCodec;
import com.alibaba.fastjson.serializer.InetAddressCodec;
import com.alibaba.fastjson.serializer.InetSocketAddressCodec;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.LocaleCodec;
import com.alibaba.fastjson.serializer.LongCodec;
import com.alibaba.fastjson.serializer.PatternCodec;
import com.alibaba.fastjson.serializer.StringCodec;
import com.alibaba.fastjson.serializer.TimeZoneCodec;
import com.alibaba.fastjson.serializer.URICodec;
import com.alibaba.fastjson.serializer.URLCodec;
import com.alibaba.fastjson.serializer.UUIDCodec;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.IdentityHashMap;
import java.io.Closeable;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;

public class ParserConfig {
  private static ParserConfig global = new ParserConfig();
  
  private final IdentityHashMap<Type, ObjectDeserializer> derializers;
  
  private final Set<Class<?>> primitiveClasses;
  
  protected final SymbolTable symbolTable;
  
  public ParserConfig() {
    HashSet<Class<?>> hashSet = new HashSet();
    this.primitiveClasses = hashSet;
    IdentityHashMap<Type, ObjectDeserializer> identityHashMap = new IdentityHashMap();
    this.derializers = identityHashMap;
    this.symbolTable = new SymbolTable();
    hashSet.add(boolean.class);
    hashSet.add(Boolean.class);
    hashSet.add(char.class);
    hashSet.add(Character.class);
    hashSet.add(byte.class);
    hashSet.add(Byte.class);
    hashSet.add(short.class);
    hashSet.add(Short.class);
    hashSet.add(int.class);
    hashSet.add(Integer.class);
    hashSet.add(long.class);
    hashSet.add(Long.class);
    hashSet.add(float.class);
    hashSet.add(Float.class);
    hashSet.add(double.class);
    hashSet.add(Double.class);
    hashSet.add(BigInteger.class);
    hashSet.add(BigDecimal.class);
    hashSet.add(String.class);
    hashSet.add(Date.class);
    hashSet.add(Date.class);
    hashSet.add(Time.class);
    hashSet.add(Timestamp.class);
    identityHashMap.put(SimpleDateFormat.class, DateFormatDeserializer.instance);
    identityHashMap.put(Timestamp.class, TimestampDeserializer.instance);
    identityHashMap.put(Date.class, SqlDateDeserializer.instance);
    identityHashMap.put(Time.class, TimeDeserializer.instance);
    identityHashMap.put(Date.class, DateDeserializer.instance);
    identityHashMap.put(Calendar.class, CalendarCodec.instance);
    identityHashMap.put(JSONObject.class, JSONObjectDeserializer.instance);
    identityHashMap.put(JSONArray.class, JSONArrayDeserializer.instance);
    identityHashMap.put(Map.class, MapDeserializer.instance);
    identityHashMap.put(HashMap.class, MapDeserializer.instance);
    identityHashMap.put(LinkedHashMap.class, MapDeserializer.instance);
    identityHashMap.put(TreeMap.class, MapDeserializer.instance);
    identityHashMap.put(ConcurrentMap.class, MapDeserializer.instance);
    identityHashMap.put(ConcurrentHashMap.class, MapDeserializer.instance);
    identityHashMap.put(Collection.class, CollectionDeserializer.instance);
    identityHashMap.put(List.class, CollectionDeserializer.instance);
    identityHashMap.put(ArrayList.class, CollectionDeserializer.instance);
    identityHashMap.put(Object.class, JavaObjectDeserializer.instance);
    identityHashMap.put(String.class, StringCodec.instance);
    identityHashMap.put(char.class, CharacterCodec.instance);
    identityHashMap.put(Character.class, CharacterCodec.instance);
    identityHashMap.put(byte.class, NumberDeserializer.instance);
    identityHashMap.put(Byte.class, NumberDeserializer.instance);
    identityHashMap.put(short.class, NumberDeserializer.instance);
    identityHashMap.put(Short.class, NumberDeserializer.instance);
    identityHashMap.put(int.class, IntegerCodec.instance);
    identityHashMap.put(Integer.class, IntegerCodec.instance);
    identityHashMap.put(long.class, LongCodec.instance);
    identityHashMap.put(Long.class, LongCodec.instance);
    identityHashMap.put(BigInteger.class, BigIntegerCodec.instance);
    identityHashMap.put(BigDecimal.class, BigDecimalCodec.instance);
    identityHashMap.put(float.class, FloatCodec.instance);
    identityHashMap.put(Float.class, FloatCodec.instance);
    identityHashMap.put(double.class, NumberDeserializer.instance);
    identityHashMap.put(Double.class, NumberDeserializer.instance);
    identityHashMap.put(boolean.class, BooleanCodec.instance);
    identityHashMap.put(Boolean.class, BooleanCodec.instance);
    identityHashMap.put(Class.class, ClassDerializer.instance);
    identityHashMap.put(char[].class, CharArrayDeserializer.instance);
    identityHashMap.put(UUID.class, UUIDCodec.instance);
    identityHashMap.put(TimeZone.class, TimeZoneCodec.instance);
    identityHashMap.put(Locale.class, LocaleCodec.instance);
    identityHashMap.put(Currency.class, CurrencyCodec.instance);
    identityHashMap.put(InetAddress.class, InetAddressCodec.instance);
    identityHashMap.put(Inet4Address.class, InetAddressCodec.instance);
    identityHashMap.put(Inet6Address.class, InetAddressCodec.instance);
    identityHashMap.put(InetSocketAddress.class, InetSocketAddressCodec.instance);
    identityHashMap.put(URI.class, URICodec.instance);
    identityHashMap.put(URL.class, URLCodec.instance);
    identityHashMap.put(Pattern.class, PatternCodec.instance);
    identityHashMap.put(Charset.class, CharsetCodec.instance);
    identityHashMap.put(Number.class, NumberDeserializer.instance);
    identityHashMap.put(StackTraceElement.class, StackTraceElementDeserializer.instance);
    identityHashMap.put(Serializable.class, JavaObjectDeserializer.instance);
    identityHashMap.put(Cloneable.class, JavaObjectDeserializer.instance);
    identityHashMap.put(Comparable.class, JavaObjectDeserializer.instance);
    identityHashMap.put(Closeable.class, JavaObjectDeserializer.instance);
  }
  
  public static Field getField(Class<?> paramClass, String paramString) {
    Field field2 = getField0(paramClass, paramString);
    Field field1 = field2;
    if (field2 == null) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("_");
      stringBuilder.append(paramString);
      field1 = getField0(paramClass, stringBuilder.toString());
    } 
    field2 = field1;
    if (field1 == null) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("m_");
      stringBuilder.append(paramString);
      field2 = getField0(paramClass, stringBuilder.toString());
    } 
    return field2;
  }
  
  private static Field getField0(Class<?> paramClass, String paramString) {
    for (Field field : paramClass.getDeclaredFields()) {
      if (paramString.equals(field.getName()))
        return field; 
    } 
    return (paramClass.getSuperclass() != null && paramClass.getSuperclass() != Object.class) ? getField(paramClass.getSuperclass(), paramString) : null;
  }
  
  public static ParserConfig getGlobalInstance() {
    return global;
  }
  
  public FieldDeserializer createFieldDeserializer(ParserConfig paramParserConfig, Class<?> paramClass, FieldInfo paramFieldInfo) {
    Class<boolean> clazz = paramFieldInfo.getFieldClass();
    return (FieldDeserializer)((clazz == boolean.class || clazz == Boolean.class) ? new BooleanFieldDeserializer(paramParserConfig, paramClass, paramFieldInfo) : ((clazz == int.class || clazz == Integer.class) ? new IntegerFieldDeserializer(paramParserConfig, paramClass, paramFieldInfo) : ((clazz == long.class || clazz == Long.class) ? new LongFieldDeserializer(paramParserConfig, paramClass, paramFieldInfo) : ((clazz == String.class) ? new StringFieldDeserializer(paramParserConfig, paramClass, paramFieldInfo) : ((clazz == List.class || clazz == ArrayList.class) ? new ArrayListTypeFieldDeserializer(paramParserConfig, paramClass, paramFieldInfo) : new DefaultFieldDeserializer(paramParserConfig, paramClass, paramFieldInfo))))));
  }
  
  public ObjectDeserializer createJavaBeanDeserializer(Class<?> paramClass, Type paramType) {
    return (ObjectDeserializer)new JavaBeanDeserializer(this, paramClass, paramType);
  }
  
  public IdentityHashMap<Type, ObjectDeserializer> getDerializers() {
    return this.derializers;
  }
  
  public ObjectDeserializer getDeserializer(FieldInfo paramFieldInfo) {
    return getDeserializer(paramFieldInfo.getFieldClass(), paramFieldInfo.getFieldType());
  }
  
  public ObjectDeserializer getDeserializer(Class<?> paramClass, Type<?> paramType) {
    EnumDeserializer enumDeserializer;
    ObjectDeserializer objectDeserializer1;
    ObjectDeserializer objectDeserializer3 = (ObjectDeserializer)this.derializers.get(paramType);
    if (objectDeserializer3 != null)
      return objectDeserializer3; 
    Type<?> type = paramType;
    if (paramType == null)
      type = paramClass; 
    ObjectDeserializer objectDeserializer2 = (ObjectDeserializer)this.derializers.get(type);
    if (objectDeserializer2 != null)
      return objectDeserializer2; 
    JSONType jSONType = paramClass.<JSONType>getAnnotation(JSONType.class);
    if (jSONType != null) {
      Class<Void> clazz = jSONType.mappingTo();
      if (clazz != Void.class)
        return getDeserializer(clazz, clazz); 
    } 
    if (type instanceof java.lang.reflect.WildcardType || type instanceof java.lang.reflect.TypeVariable || type instanceof ParameterizedType)
      objectDeserializer2 = (ObjectDeserializer)this.derializers.get(paramClass); 
    if (objectDeserializer2 != null)
      return objectDeserializer2; 
    objectDeserializer2 = (ObjectDeserializer)this.derializers.get(type);
    if (objectDeserializer2 != null)
      return objectDeserializer2; 
    if (paramClass.isEnum()) {
      enumDeserializer = new EnumDeserializer(paramClass);
    } else {
      ArrayDeserializer arrayDeserializer;
      if (enumDeserializer.isArray()) {
        arrayDeserializer = ArrayDeserializer.instance;
      } else {
        CollectionDeserializer collectionDeserializer;
        if (arrayDeserializer == Set.class || arrayDeserializer == HashSet.class || arrayDeserializer == Collection.class || arrayDeserializer == List.class || arrayDeserializer == ArrayList.class) {
          collectionDeserializer = CollectionDeserializer.instance;
          putDeserializer(type, (ObjectDeserializer)collectionDeserializer);
          return (ObjectDeserializer)collectionDeserializer;
        } 
        if (Collection.class.isAssignableFrom((Class<?>)collectionDeserializer)) {
          collectionDeserializer = CollectionDeserializer.instance;
        } else {
          MapDeserializer mapDeserializer;
          if (Map.class.isAssignableFrom((Class<?>)collectionDeserializer)) {
            mapDeserializer = MapDeserializer.instance;
          } else {
            ThrowableDeserializer throwableDeserializer;
            if (Throwable.class.isAssignableFrom((Class<?>)mapDeserializer)) {
              throwableDeserializer = new ThrowableDeserializer(this, (Class)mapDeserializer);
            } else {
              objectDeserializer1 = createJavaBeanDeserializer((Class<?>)throwableDeserializer, type);
            } 
          } 
        } 
      } 
    } 
    putDeserializer(type, objectDeserializer1);
    return objectDeserializer1;
  }
  
  public ObjectDeserializer getDeserializer(Type paramType) {
    ObjectDeserializer objectDeserializer = (ObjectDeserializer)this.derializers.get(paramType);
    if (objectDeserializer != null)
      return objectDeserializer; 
    if (paramType instanceof Class)
      return getDeserializer((Class)paramType, paramType); 
    if (paramType instanceof ParameterizedType) {
      Type type = ((ParameterizedType)paramType).getRawType();
      return (type instanceof Class) ? getDeserializer((Class)type, paramType) : getDeserializer(type);
    } 
    return (ObjectDeserializer)JavaObjectDeserializer.instance;
  }
  
  public Map<String, FieldDeserializer> getFieldDeserializers(Class<?> paramClass) {
    ObjectDeserializer objectDeserializer = getDeserializer(paramClass);
    return (objectDeserializer instanceof JavaBeanDeserializer) ? ((JavaBeanDeserializer)objectDeserializer).getFieldDeserializerMap() : Collections.emptyMap();
  }
  
  public SymbolTable getSymbolTable() {
    return this.symbolTable;
  }
  
  public boolean isPrimitive(Class<?> paramClass) {
    return this.primitiveClasses.contains(paramClass);
  }
  
  public void putDeserializer(Type paramType, ObjectDeserializer paramObjectDeserializer) {
    this.derializers.put(paramType, paramObjectDeserializer);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\ParserConfig.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */