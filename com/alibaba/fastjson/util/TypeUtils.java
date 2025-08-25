package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONScanner;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.AccessControlException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class TypeUtils {
  public static boolean compatibleWithJavaBean = false;
  
  private static ConcurrentMap<String, Class<?>> mappings = new ConcurrentHashMap<String, Class<?>>();
  
  private static boolean setAccessibleEnable = true;
  
  static {
    addBaseClassMappings();
  }
  
  public static void addBaseClassMappings() {
    mappings.put("byte", byte.class);
    mappings.put("short", short.class);
    mappings.put("int", int.class);
    mappings.put("long", long.class);
    mappings.put("float", float.class);
    mappings.put("double", double.class);
    mappings.put("boolean", boolean.class);
    mappings.put("char", char.class);
    mappings.put("[byte", byte[].class);
    mappings.put("[short", short[].class);
    mappings.put("[int", int[].class);
    mappings.put("[long", long[].class);
    mappings.put("[float", float[].class);
    mappings.put("[double", double[].class);
    mappings.put("[boolean", boolean[].class);
    mappings.put("[char", char[].class);
    mappings.put(HashMap.class.getName(), HashMap.class);
  }
  
  public static void addClassMapping(String paramString, Class<?> paramClass) {
    String str = paramString;
    if (paramString == null)
      str = paramClass.getName(); 
    mappings.put(str, paramClass);
  }
  
  public static final <T> T cast(Object paramObject, Class<T> paramClass, ParserConfig paramParserConfig) {
    if (paramObject == null)
      return null; 
    if (paramClass != null) {
      if (paramClass == paramObject.getClass())
        return (T)paramObject; 
      if (paramObject instanceof Map) {
        if (paramClass == Map.class)
          return (T)paramObject; 
        Map<String, Object> map = (Map)paramObject;
        return (T)((paramClass == Object.class && !map.containsKey(JSON.DEFAULT_TYPE_KEY)) ? paramObject : (Object)castToJavaBean(map, paramClass, paramParserConfig));
      } 
      if (paramClass.isArray()) {
        if (paramObject instanceof Collection) {
          Collection collection = (Collection)paramObject;
          byte b = 0;
          paramObject = Array.newInstance(paramClass.getComponentType(), collection.size());
          Iterator iterator = collection.iterator();
          while (iterator.hasNext()) {
            Array.set(paramObject, b, cast(iterator.next(), paramClass.getComponentType(), paramParserConfig));
            b++;
          } 
          return (T)paramObject;
        } 
        if (paramClass == byte[].class)
          return (T)castToBytes(paramObject); 
      } 
      if (paramClass.isAssignableFrom(paramObject.getClass()))
        return (T)paramObject; 
      if (paramClass == boolean.class || paramClass == Boolean.class)
        return (T)castToBoolean(paramObject); 
      if (paramClass == byte.class || paramClass == Byte.class)
        return (T)castToByte(paramObject); 
      if (paramClass == short.class || paramClass == Short.class)
        return (T)castToShort(paramObject); 
      if (paramClass == int.class || paramClass == Integer.class)
        return (T)castToInt(paramObject); 
      if (paramClass == long.class || paramClass == Long.class)
        return (T)castToLong(paramObject); 
      if (paramClass == float.class || paramClass == Float.class)
        return (T)castToFloat(paramObject); 
      if (paramClass == double.class || paramClass == Double.class)
        return (T)castToDouble(paramObject); 
      if (paramClass == String.class)
        return (T)castToString(paramObject); 
      if (paramClass == BigDecimal.class)
        return (T)castToBigDecimal(paramObject); 
      if (paramClass == BigInteger.class)
        return (T)castToBigInteger(paramObject); 
      if (paramClass == Date.class)
        return (T)castToDate(paramObject); 
      if (paramClass == Date.class)
        return (T)castToSqlDate(paramObject); 
      if (paramClass == Timestamp.class)
        return (T)castToTimestamp(paramObject); 
      if (paramClass.isEnum())
        return castToEnum(paramObject, paramClass, paramParserConfig); 
      if (Calendar.class.isAssignableFrom(paramClass)) {
        StringBuilder stringBuilder1;
        Date date = castToDate(paramObject);
        if (paramClass == Calendar.class) {
          paramObject = Calendar.getInstance();
        } else {
          try {
            paramObject = (Calendar)paramClass.newInstance();
            paramObject.setTime(date);
            return (T)paramObject;
          } catch (Exception exception) {
            stringBuilder1 = new StringBuilder();
            stringBuilder1.append("can not cast to : ");
            stringBuilder1.append(paramClass.getName());
            throw new JSONException(stringBuilder1.toString(), exception);
          } 
        } 
        exception.setTime((Date)stringBuilder1);
        return (T)exception;
      } 
      if (exception instanceof String && ((String)exception).length() == 0)
        return null; 
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("can not cast to : ");
      stringBuilder.append(paramClass.getName());
      throw new JSONException(stringBuilder.toString());
    } 
    throw new IllegalArgumentException("clazz is null");
  }
  
  public static final <T> T cast(Object paramObject, ParameterizedType paramParameterizedType, ParserConfig paramParserConfig) {
    ArrayList arrayList;
    HashMap<Object, Object> hashMap;
    Type type = paramParameterizedType.getRawType();
    if (type == Set.class || type == HashSet.class || type == TreeSet.class || type == List.class || type == ArrayList.class) {
      Type type1 = paramParameterizedType.getActualTypeArguments()[0];
      if (paramObject instanceof Iterable) {
        if (type == Set.class || type == HashSet.class) {
          HashSet hashSet = new HashSet();
        } else if (type == TreeSet.class) {
          TreeSet treeSet = new TreeSet();
        } else {
          arrayList = new ArrayList();
        } 
        paramObject = ((Iterable)paramObject).iterator();
        while (paramObject.hasNext())
          arrayList.add(cast(paramObject.next(), type1, paramParserConfig)); 
        return (T)arrayList;
      } 
    } 
    if (type == Map.class || type == HashMap.class) {
      Type type1 = arrayList.getActualTypeArguments()[0];
      Type type2 = arrayList.getActualTypeArguments()[1];
      if (paramObject instanceof Map) {
        hashMap = new HashMap<Object, Object>();
        for (Object paramObject : ((Map)paramObject).entrySet())
          hashMap.put(cast(paramObject.getKey(), type1, paramParserConfig), cast(paramObject.getValue(), type2, paramParserConfig)); 
        return (T)hashMap;
      } 
    } 
    if (paramObject instanceof String && ((String)paramObject).length() == 0)
      return null; 
    if ((hashMap.getActualTypeArguments()).length == 1 && hashMap.getActualTypeArguments()[0] instanceof java.lang.reflect.WildcardType)
      return cast(paramObject, type, paramParserConfig); 
    paramObject = new StringBuilder();
    paramObject.append("can not cast to : ");
    paramObject.append(hashMap);
    throw new JSONException(paramObject.toString());
  }
  
  public static final <T> T cast(Object paramObject, Type paramType, ParserConfig paramParserConfig) {
    if (paramObject == null)
      return null; 
    if (paramType instanceof Class)
      return cast(paramObject, (Class<T>)paramType, paramParserConfig); 
    if (paramType instanceof ParameterizedType)
      return cast(paramObject, (ParameterizedType)paramType, paramParserConfig); 
    if (paramObject instanceof String && ((String)paramObject).length() == 0)
      return null; 
    if (paramType instanceof java.lang.reflect.TypeVariable)
      return (T)paramObject; 
    paramObject = new StringBuilder();
    paramObject.append("can not cast to : ");
    paramObject.append(paramType);
    throw new JSONException(paramObject.toString());
  }
  
  public static final BigDecimal castToBigDecimal(Object paramObject) {
    if (paramObject == null)
      return null; 
    if (paramObject instanceof BigDecimal)
      return (BigDecimal)paramObject; 
    if (paramObject instanceof BigInteger)
      return new BigDecimal((BigInteger)paramObject); 
    paramObject = paramObject.toString();
    return (paramObject.length() == 0) ? null : new BigDecimal((String)paramObject);
  }
  
  public static final BigInteger castToBigInteger(Object paramObject) {
    if (paramObject == null)
      return null; 
    if (paramObject instanceof BigInteger)
      return (BigInteger)paramObject; 
    if (paramObject instanceof Float || paramObject instanceof Double)
      return BigInteger.valueOf(((Number)paramObject).longValue()); 
    paramObject = paramObject.toString();
    return (paramObject.length() == 0) ? null : new BigInteger((String)paramObject);
  }
  
  public static final Boolean castToBoolean(Object paramObject) {
    if (paramObject == null)
      return null; 
    if (paramObject instanceof Boolean)
      return (Boolean)paramObject; 
    if (paramObject instanceof Number) {
      int i = ((Number)paramObject).intValue();
      boolean bool = true;
      if (i != 1)
        bool = false; 
      return Boolean.valueOf(bool);
    } 
    if (paramObject instanceof String) {
      String str = (String)paramObject;
      if (str.length() == 0)
        return null; 
      if ("true".equalsIgnoreCase(str))
        return Boolean.TRUE; 
      if ("false".equalsIgnoreCase(str))
        return Boolean.FALSE; 
      if ("1".equals(str))
        return Boolean.TRUE; 
      if ("0".equals(str))
        return Boolean.FALSE; 
      if ("null".equals(str))
        return null; 
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("can not cast to int, value : ");
    stringBuilder.append(paramObject);
    throw new JSONException(stringBuilder.toString());
  }
  
  public static final Byte castToByte(Object paramObject) {
    if (paramObject == null)
      return null; 
    if (paramObject instanceof Number)
      return Byte.valueOf(((Number)paramObject).byteValue()); 
    if (paramObject instanceof String) {
      paramObject = paramObject;
      return (paramObject.length() == 0) ? null : ("null".equals(paramObject) ? null : Byte.valueOf(Byte.parseByte((String)paramObject)));
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("can not cast to byte, value : ");
    stringBuilder.append(paramObject);
    throw new JSONException(stringBuilder.toString());
  }
  
  public static final byte[] castToBytes(Object paramObject) {
    if (paramObject instanceof byte[])
      return (byte[])paramObject; 
    if (paramObject instanceof String)
      return Base64.decodeFast((String)paramObject); 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("can not cast to int, value : ");
    stringBuilder.append(paramObject);
    throw new JSONException(stringBuilder.toString());
  }
  
  public static final Character castToChar(Object paramObject) {
    if (paramObject == null)
      return null; 
    if (paramObject instanceof Character)
      return (Character)paramObject; 
    if (paramObject instanceof String) {
      String str = (String)paramObject;
      if (str.length() == 0)
        return null; 
      if (str.length() == 1)
        return Character.valueOf(str.charAt(0)); 
      StringBuilder stringBuilder1 = new StringBuilder();
      stringBuilder1.append("can not cast to byte, value : ");
      stringBuilder1.append(paramObject);
      throw new JSONException(stringBuilder1.toString());
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("can not cast to byte, value : ");
    stringBuilder.append(paramObject);
    throw new JSONException(stringBuilder.toString());
  }
  
  public static final Date castToDate(Object paramObject) {
    StringBuilder stringBuilder1;
    if (paramObject == null)
      return null; 
    if (paramObject instanceof Calendar)
      return ((Calendar)paramObject).getTime(); 
    if (paramObject instanceof Date)
      return (Date)paramObject; 
    long l = -1L;
    if (paramObject instanceof Number)
      l = ((Number)paramObject).longValue(); 
    if (paramObject instanceof String) {
      String str = (String)paramObject;
      if (str.indexOf('-') != -1) {
        if (str.length() == JSON.DEFFAULT_DATE_FORMAT.length()) {
          paramObject = JSON.DEFFAULT_DATE_FORMAT;
        } else if (str.length() == 10) {
          paramObject = "yyyy-MM-dd";
        } else if (str.length() == 19) {
          paramObject = "yyyy-MM-dd HH:mm:ss";
        } else {
          paramObject = "yyyy-MM-dd HH:mm:ss.SSS";
        } 
        paramObject = new SimpleDateFormat((String)paramObject);
        try {
          return paramObject.parse(str);
        } catch (ParseException parseException) {
          stringBuilder1 = new StringBuilder();
          stringBuilder1.append("can not cast to Date, value : ");
          stringBuilder1.append(str);
          throw new JSONException(stringBuilder1.toString());
        } 
      } 
      if (str.length() == 0)
        return null; 
      l = Long.parseLong(str);
    } 
    if (l >= 0L)
      return new Date(l); 
    StringBuilder stringBuilder2 = new StringBuilder();
    stringBuilder2.append("can not cast to Date, value : ");
    stringBuilder2.append(stringBuilder1);
    throw new JSONException(stringBuilder2.toString());
  }
  
  public static final Double castToDouble(Object paramObject) {
    if (paramObject == null)
      return null; 
    if (paramObject instanceof Number)
      return Double.valueOf(((Number)paramObject).doubleValue()); 
    if (paramObject instanceof String) {
      paramObject = paramObject.toString();
      return (paramObject.length() == 0) ? null : ("null".equals(paramObject) ? null : Double.valueOf(Double.parseDouble((String)paramObject)));
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("can not cast to double, value : ");
    stringBuilder.append(paramObject);
    throw new JSONException(stringBuilder.toString());
  }
  
  public static final <T> T castToEnum(Object paramObject, Class<T> paramClass, ParserConfig paramParserConfig) {
    try {
      if (paramObject instanceof String) {
        paramObject = paramObject;
        return (T)((paramObject.length() == 0) ? null : Enum.valueOf((Class)paramClass, (String)paramObject));
      } 
      if (paramObject instanceof Number) {
        int i = ((Number)paramObject).intValue();
        byte b = 0;
        paramObject = paramClass.getMethod("values", new Class[0]).invoke(null, new Object[0]);
        int j = paramObject.length;
        while (b < j) {
          Enum enum_ = (Enum)paramObject[b];
          int k = enum_.ordinal();
          if (k == i)
            return (T)enum_; 
          b++;
        } 
      } 
      paramObject = new StringBuilder();
      paramObject.append("can not cast to : ");
      paramObject.append(paramClass.getName());
      throw new JSONException(paramObject.toString());
    } catch (Exception exception) {
      paramObject = new StringBuilder();
      paramObject.append("can not cast to : ");
      paramObject.append(paramClass.getName());
      throw new JSONException(paramObject.toString(), exception);
    } 
  }
  
  public static final Float castToFloat(Object paramObject) {
    if (paramObject == null)
      return null; 
    if (paramObject instanceof Number)
      return Float.valueOf(((Number)paramObject).floatValue()); 
    if (paramObject instanceof String) {
      paramObject = paramObject.toString();
      return (paramObject.length() == 0) ? null : ("null".equals(paramObject) ? null : Float.valueOf(Float.parseFloat((String)paramObject)));
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("can not cast to float, value : ");
    stringBuilder.append(paramObject);
    throw new JSONException(stringBuilder.toString());
  }
  
  public static final Integer castToInt(Object paramObject) {
    if (paramObject == null)
      return null; 
    if (paramObject instanceof Integer)
      return (Integer)paramObject; 
    if (paramObject instanceof Number)
      return Integer.valueOf(((Number)paramObject).intValue()); 
    if (paramObject instanceof String) {
      paramObject = paramObject;
      return (paramObject.length() == 0) ? null : ("null".equals(paramObject) ? null : Integer.valueOf(Integer.parseInt((String)paramObject)));
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("can not cast to int, value : ");
    stringBuilder.append(paramObject);
    throw new JSONException(stringBuilder.toString());
  }
  
  public static final <T> T castToJavaBean(Object paramObject, Class<T> paramClass) {
    return cast(paramObject, paramClass, ParserConfig.getGlobalInstance());
  }
  
  public static final <T> T castToJavaBean(Map<String, Object> paramMap, Class<T> paramClass, ParserConfig paramParserConfig) {
    JSONObject jSONObject;
    String str1;
    StringBuilder stringBuilder;
    String str2;
    int i = 0;
    if (paramClass == StackTraceElement.class)
      try {
        str2 = (String)paramMap.get("className");
        String str = (String)paramMap.get("methodName");
        str1 = (String)paramMap.get("fileName");
        Number number = (Number)paramMap.get("lineNumber");
        if (number != null)
          i = number.intValue(); 
        return (T)new StackTraceElement(str2, str, str1, i);
      } catch (Exception exception) {
        throw new JSONException(exception.getMessage(), exception);
      }  
    Object object = exception.get(JSON.DEFAULT_TYPE_KEY);
    if (object instanceof String) {
      object = object;
      Class<?> clazz = loadClass((String)object);
      if (clazz != null) {
        if (!clazz.equals(str1))
          return castToJavaBean((Map<String, Object>)exception, (Class)clazz, (ParserConfig)str2); 
      } else {
        exception = new ClassNotFoundException();
        stringBuilder = new StringBuilder();
        this();
        stringBuilder.append((String)object);
        stringBuilder.append(" not found");
        super(stringBuilder.toString());
        throw exception;
      } 
    } 
    if (stringBuilder.isInterface()) {
      if (exception instanceof JSONObject) {
        jSONObject = (JSONObject)exception;
      } else {
        jSONObject = new JSONObject((Map)jSONObject);
      } 
      return (T)Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[] { (Class)stringBuilder }, (InvocationHandler)jSONObject);
    } 
    object = str2;
    if (str2 == null)
      object = ParserConfig.getGlobalInstance(); 
    Map map = object.getFieldDeserializers((Class)stringBuilder);
    Constructor<Constructor> constructor = stringBuilder.getDeclaredConstructor(new Class[0]);
    if (!constructor.isAccessible())
      constructor.setAccessible(true); 
    constructor = constructor.newInstance(new Object[0]);
    for (Map.Entry entry : map.entrySet()) {
      String str = (String)entry.getKey();
      FieldDeserializer fieldDeserializer = (FieldDeserializer)entry.getValue();
      if (jSONObject.containsKey(str)) {
        str = (String)jSONObject.get(str);
        Method method = fieldDeserializer.getMethod();
        if (method != null) {
          method.invoke(constructor, new Object[] { cast(str, method.getGenericParameterTypes()[0], (ParserConfig)object) });
          continue;
        } 
        Field field = fieldDeserializer.getField();
        field.set(constructor, cast(str, field.getGenericType(), (ParserConfig)object));
      } 
    } 
    return (T)constructor;
  }
  
  public static final Long castToLong(Object paramObject) {
    Calendar calendar = null;
    if (paramObject == null)
      return null; 
    if (paramObject instanceof Number)
      return Long.valueOf(((Number)paramObject).longValue()); 
    if (paramObject instanceof String) {
      String str = (String)paramObject;
      if (str.length() == 0)
        return null; 
      if ("null".equals(str))
        return null; 
      try {
        long l = Long.parseLong(str);
        return Long.valueOf(l);
      } catch (NumberFormatException numberFormatException) {
        JSONScanner jSONScanner = new JSONScanner(str);
        if (jSONScanner.scanISO8601DateIfMatch(false))
          calendar = jSONScanner.getCalendar(); 
        jSONScanner.close();
        if (calendar != null)
          return Long.valueOf(calendar.getTimeInMillis()); 
      } 
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("can not cast to long, value : ");
    stringBuilder.append(paramObject);
    throw new JSONException(stringBuilder.toString());
  }
  
  public static final Short castToShort(Object paramObject) {
    if (paramObject == null)
      return null; 
    if (paramObject instanceof Number)
      return Short.valueOf(((Number)paramObject).shortValue()); 
    if (paramObject instanceof String) {
      paramObject = paramObject;
      return (paramObject.length() == 0) ? null : ("null".equals(paramObject) ? null : Short.valueOf(Short.parseShort((String)paramObject)));
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("can not cast to short, value : ");
    stringBuilder.append(paramObject);
    throw new JSONException(stringBuilder.toString());
  }
  
  public static final Date castToSqlDate(Object paramObject) {
    long l;
    if (paramObject == null)
      return null; 
    if (paramObject instanceof Calendar)
      return new Date(((Calendar)paramObject).getTimeInMillis()); 
    if (paramObject instanceof Date)
      return (Date)paramObject; 
    if (paramObject instanceof Date)
      return new Date(((Date)paramObject).getTime()); 
    if (paramObject instanceof Number) {
      l = ((Number)paramObject).longValue();
    } else {
      l = 0L;
    } 
    if (paramObject instanceof String) {
      String str = (String)paramObject;
      if (str.length() == 0)
        return null; 
      l = Long.parseLong(str);
    } 
    if (l > 0L)
      return new Date(l); 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("can not cast to Date, value : ");
    stringBuilder.append(paramObject);
    throw new JSONException(stringBuilder.toString());
  }
  
  public static final String castToString(Object paramObject) {
    return (paramObject == null) ? null : paramObject.toString();
  }
  
  public static final Timestamp castToTimestamp(Object paramObject) {
    long l;
    if (paramObject == null)
      return null; 
    if (paramObject instanceof Calendar)
      return new Timestamp(((Calendar)paramObject).getTimeInMillis()); 
    if (paramObject instanceof Timestamp)
      return (Timestamp)paramObject; 
    if (paramObject instanceof Date)
      return new Timestamp(((Date)paramObject).getTime()); 
    if (paramObject instanceof Number) {
      l = ((Number)paramObject).longValue();
    } else {
      l = 0L;
    } 
    if (paramObject instanceof String) {
      String str = (String)paramObject;
      if (str.length() == 0)
        return null; 
      l = Long.parseLong(str);
    } 
    if (l > 0L)
      return new Timestamp(l); 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("can not cast to Date, value : ");
    stringBuilder.append(paramObject);
    throw new JSONException(stringBuilder.toString());
  }
  
  public static void clearClassMapping() {
    mappings.clear();
    addBaseClassMappings();
  }
  
  public static List<FieldInfo> computeGetters(Class<?> paramClass, Map<String, String> paramMap) {
    return computeGetters(paramClass, paramMap, true);
  }
  
  public static List<FieldInfo> computeGetters(Class<?> paramClass, Map<String, String> paramMap, boolean paramBoolean) {
    // Byte code:
    //   0: new java/util/LinkedHashMap
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: astore #13
    //   9: aload_0
    //   10: invokevirtual getMethods : ()[Ljava/lang/reflect/Method;
    //   13: astore #14
    //   15: aload #14
    //   17: arraylength
    //   18: istore #9
    //   20: iconst_0
    //   21: istore #8
    //   23: iload #8
    //   25: iload #9
    //   27: if_icmpge -> 1102
    //   30: aload #14
    //   32: iload #8
    //   34: aaload
    //   35: astore #15
    //   37: aload #15
    //   39: invokevirtual getName : ()Ljava/lang/String;
    //   42: astore #16
    //   44: aload #15
    //   46: invokevirtual getModifiers : ()I
    //   49: invokestatic isStatic : (I)Z
    //   52: ifeq -> 58
    //   55: goto -> 1096
    //   58: aload #15
    //   60: invokevirtual getReturnType : ()Ljava/lang/Class;
    //   63: getstatic java/lang/Void.TYPE : Ljava/lang/Class;
    //   66: invokevirtual equals : (Ljava/lang/Object;)Z
    //   69: ifeq -> 75
    //   72: goto -> 1096
    //   75: aload #15
    //   77: invokevirtual getParameterTypes : ()[Ljava/lang/Class;
    //   80: arraylength
    //   81: ifeq -> 87
    //   84: goto -> 1096
    //   87: aload #15
    //   89: invokevirtual getReturnType : ()Ljava/lang/Class;
    //   92: ldc_w java/lang/ClassLoader
    //   95: if_acmpne -> 101
    //   98: goto -> 1096
    //   101: aload #15
    //   103: invokevirtual getName : ()Ljava/lang/String;
    //   106: ldc_w 'getMetaClass'
    //   109: invokevirtual equals : (Ljava/lang/Object;)Z
    //   112: ifeq -> 135
    //   115: aload #15
    //   117: invokevirtual getReturnType : ()Ljava/lang/Class;
    //   120: invokevirtual getName : ()Ljava/lang/String;
    //   123: ldc_w 'groovy.lang.MetaClass'
    //   126: invokevirtual equals : (Ljava/lang/Object;)Z
    //   129: ifeq -> 135
    //   132: goto -> 1096
    //   135: aload #15
    //   137: ldc_w com/alibaba/fastjson/annotation/JSONField
    //   140: invokevirtual getAnnotation : (Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    //   143: checkcast com/alibaba/fastjson/annotation/JSONField
    //   146: astore #11
    //   148: aload #11
    //   150: astore #10
    //   152: aload #11
    //   154: ifnonnull -> 165
    //   157: aload_0
    //   158: aload #15
    //   160: invokestatic getSupperMethodAnnotation : (Ljava/lang/Class;Ljava/lang/reflect/Method;)Lcom/alibaba/fastjson/annotation/JSONField;
    //   163: astore #10
    //   165: aload #10
    //   167: ifnull -> 296
    //   170: aload #10
    //   172: invokeinterface serialize : ()Z
    //   177: ifne -> 183
    //   180: goto -> 1096
    //   183: aload #10
    //   185: invokeinterface ordinal : ()I
    //   190: istore #6
    //   192: aload #10
    //   194: invokeinterface serialzeFeatures : ()[Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   199: invokestatic of : ([Lcom/alibaba/fastjson/serializer/SerializerFeature;)I
    //   202: istore #7
    //   204: iload #6
    //   206: istore #5
    //   208: iload #7
    //   210: istore #4
    //   212: aload #10
    //   214: invokeinterface name : ()Ljava/lang/String;
    //   219: invokevirtual length : ()I
    //   222: ifeq -> 302
    //   225: aload #10
    //   227: invokeinterface name : ()Ljava/lang/String;
    //   232: astore #11
    //   234: aload #11
    //   236: astore #10
    //   238: aload_1
    //   239: ifnull -> 267
    //   242: aload_1
    //   243: aload #11
    //   245: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   250: checkcast java/lang/String
    //   253: astore #11
    //   255: aload #11
    //   257: astore #10
    //   259: aload #11
    //   261: ifnonnull -> 267
    //   264: goto -> 1096
    //   267: aload #13
    //   269: aload #10
    //   271: new com/alibaba/fastjson/util/FieldInfo
    //   274: dup
    //   275: aload #10
    //   277: aload #15
    //   279: aconst_null
    //   280: iload #6
    //   282: iload #7
    //   284: invokespecial <init> : (Ljava/lang/String;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;II)V
    //   287: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   292: pop
    //   293: goto -> 1096
    //   296: iconst_0
    //   297: istore #5
    //   299: iconst_0
    //   300: istore #4
    //   302: iload #5
    //   304: istore #7
    //   306: iload #4
    //   308: istore #6
    //   310: aload #16
    //   312: ldc_w 'get'
    //   315: invokevirtual startsWith : (Ljava/lang/String;)Z
    //   318: ifeq -> 737
    //   321: aload #16
    //   323: invokevirtual length : ()I
    //   326: iconst_4
    //   327: if_icmpge -> 333
    //   330: goto -> 1096
    //   333: aload #16
    //   335: ldc_w 'getClass'
    //   338: invokevirtual equals : (Ljava/lang/Object;)Z
    //   341: ifeq -> 347
    //   344: goto -> 1096
    //   347: aload #16
    //   349: iconst_3
    //   350: invokevirtual charAt : (I)C
    //   353: istore_3
    //   354: iload_3
    //   355: invokestatic isUpperCase : (C)Z
    //   358: ifeq -> 427
    //   361: getstatic com/alibaba/fastjson/util/TypeUtils.compatibleWithJavaBean : Z
    //   364: ifeq -> 381
    //   367: aload #16
    //   369: iconst_3
    //   370: invokevirtual substring : (I)Ljava/lang/String;
    //   373: invokestatic decapitalize : (Ljava/lang/String;)Ljava/lang/String;
    //   376: astore #10
    //   378: goto -> 493
    //   381: new java/lang/StringBuilder
    //   384: dup
    //   385: invokespecial <init> : ()V
    //   388: astore #10
    //   390: aload #10
    //   392: aload #16
    //   394: iconst_3
    //   395: invokevirtual charAt : (I)C
    //   398: invokestatic toLowerCase : (C)C
    //   401: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   404: pop
    //   405: aload #10
    //   407: aload #16
    //   409: iconst_4
    //   410: invokevirtual substring : (I)Ljava/lang/String;
    //   413: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   416: pop
    //   417: aload #10
    //   419: invokevirtual toString : ()Ljava/lang/String;
    //   422: astore #10
    //   424: goto -> 493
    //   427: iload_3
    //   428: bipush #95
    //   430: if_icmpne -> 444
    //   433: aload #16
    //   435: iconst_4
    //   436: invokevirtual substring : (I)Ljava/lang/String;
    //   439: astore #10
    //   441: goto -> 493
    //   444: iload_3
    //   445: bipush #102
    //   447: if_icmpne -> 461
    //   450: aload #16
    //   452: iconst_3
    //   453: invokevirtual substring : (I)Ljava/lang/String;
    //   456: astore #10
    //   458: goto -> 493
    //   461: aload #16
    //   463: invokevirtual length : ()I
    //   466: iconst_5
    //   467: if_icmplt -> 1096
    //   470: aload #16
    //   472: iconst_4
    //   473: invokevirtual charAt : (I)C
    //   476: invokestatic isUpperCase : (C)Z
    //   479: ifeq -> 1096
    //   482: aload #16
    //   484: iconst_3
    //   485: invokevirtual substring : (I)Ljava/lang/String;
    //   488: invokestatic decapitalize : (Ljava/lang/String;)Ljava/lang/String;
    //   491: astore #10
    //   493: aload_0
    //   494: aload #10
    //   496: invokestatic isJSONTypeIgnore : (Ljava/lang/Class;Ljava/lang/String;)Z
    //   499: ifeq -> 505
    //   502: goto -> 1096
    //   505: aload_0
    //   506: aload #10
    //   508: invokestatic getField : (Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    //   511: astore #12
    //   513: aload #10
    //   515: astore #11
    //   517: iload #5
    //   519: istore #7
    //   521: iload #4
    //   523: istore #6
    //   525: aload #12
    //   527: ifnull -> 677
    //   530: aload #12
    //   532: ldc_w com/alibaba/fastjson/annotation/JSONField
    //   535: invokevirtual getAnnotation : (Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    //   538: checkcast com/alibaba/fastjson/annotation/JSONField
    //   541: astore #17
    //   543: aload #10
    //   545: astore #11
    //   547: iload #5
    //   549: istore #7
    //   551: iload #4
    //   553: istore #6
    //   555: aload #17
    //   557: ifnull -> 677
    //   560: aload #17
    //   562: invokeinterface serialize : ()Z
    //   567: ifne -> 573
    //   570: goto -> 1096
    //   573: aload #17
    //   575: invokeinterface ordinal : ()I
    //   580: istore #5
    //   582: aload #17
    //   584: invokeinterface serialzeFeatures : ()[Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   589: invokestatic of : ([Lcom/alibaba/fastjson/serializer/SerializerFeature;)I
    //   592: istore #4
    //   594: aload #10
    //   596: astore #11
    //   598: iload #5
    //   600: istore #7
    //   602: iload #4
    //   604: istore #6
    //   606: aload #17
    //   608: invokeinterface name : ()Ljava/lang/String;
    //   613: invokevirtual length : ()I
    //   616: ifeq -> 677
    //   619: aload #17
    //   621: invokeinterface name : ()Ljava/lang/String;
    //   626: astore #10
    //   628: aload #10
    //   630: astore #11
    //   632: iload #5
    //   634: istore #7
    //   636: iload #4
    //   638: istore #6
    //   640: aload_1
    //   641: ifnull -> 677
    //   644: aload_1
    //   645: aload #10
    //   647: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   652: checkcast java/lang/String
    //   655: astore #10
    //   657: aload #10
    //   659: astore #11
    //   661: iload #5
    //   663: istore #7
    //   665: iload #4
    //   667: istore #6
    //   669: aload #10
    //   671: ifnonnull -> 677
    //   674: goto -> 1096
    //   677: aload #11
    //   679: astore #10
    //   681: aload_1
    //   682: ifnull -> 710
    //   685: aload_1
    //   686: aload #11
    //   688: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   693: checkcast java/lang/String
    //   696: astore #11
    //   698: aload #11
    //   700: astore #10
    //   702: aload #11
    //   704: ifnonnull -> 710
    //   707: goto -> 1096
    //   710: aload #13
    //   712: aload #10
    //   714: new com/alibaba/fastjson/util/FieldInfo
    //   717: dup
    //   718: aload #10
    //   720: aload #15
    //   722: aload #12
    //   724: iload #7
    //   726: iload #6
    //   728: invokespecial <init> : (Ljava/lang/String;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;II)V
    //   731: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   736: pop
    //   737: aload #16
    //   739: ldc_w 'is'
    //   742: invokevirtual startsWith : (Ljava/lang/String;)Z
    //   745: ifeq -> 1096
    //   748: aload #16
    //   750: invokevirtual length : ()I
    //   753: iconst_3
    //   754: if_icmpge -> 760
    //   757: goto -> 1096
    //   760: aload #16
    //   762: iconst_2
    //   763: invokevirtual charAt : (I)C
    //   766: istore_3
    //   767: iload_3
    //   768: invokestatic isUpperCase : (C)Z
    //   771: ifeq -> 840
    //   774: getstatic com/alibaba/fastjson/util/TypeUtils.compatibleWithJavaBean : Z
    //   777: ifeq -> 794
    //   780: aload #16
    //   782: iconst_2
    //   783: invokevirtual substring : (I)Ljava/lang/String;
    //   786: invokestatic decapitalize : (Ljava/lang/String;)Ljava/lang/String;
    //   789: astore #10
    //   791: goto -> 871
    //   794: new java/lang/StringBuilder
    //   797: dup
    //   798: invokespecial <init> : ()V
    //   801: astore #10
    //   803: aload #10
    //   805: aload #16
    //   807: iconst_2
    //   808: invokevirtual charAt : (I)C
    //   811: invokestatic toLowerCase : (C)C
    //   814: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   817: pop
    //   818: aload #10
    //   820: aload #16
    //   822: iconst_3
    //   823: invokevirtual substring : (I)Ljava/lang/String;
    //   826: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   829: pop
    //   830: aload #10
    //   832: invokevirtual toString : ()Ljava/lang/String;
    //   835: astore #10
    //   837: goto -> 871
    //   840: iload_3
    //   841: bipush #95
    //   843: if_icmpne -> 857
    //   846: aload #16
    //   848: iconst_3
    //   849: invokevirtual substring : (I)Ljava/lang/String;
    //   852: astore #10
    //   854: goto -> 871
    //   857: iload_3
    //   858: bipush #102
    //   860: if_icmpne -> 1096
    //   863: aload #16
    //   865: iconst_2
    //   866: invokevirtual substring : (I)Ljava/lang/String;
    //   869: astore #10
    //   871: aload_0
    //   872: aload #10
    //   874: invokestatic getField : (Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    //   877: astore #11
    //   879: aload #11
    //   881: astore #12
    //   883: aload #11
    //   885: ifnonnull -> 896
    //   888: aload_0
    //   889: aload #16
    //   891: invokestatic getField : (Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    //   894: astore #12
    //   896: aload #10
    //   898: astore #11
    //   900: iload #7
    //   902: istore #5
    //   904: iload #6
    //   906: istore #4
    //   908: aload #12
    //   910: ifnull -> 1036
    //   913: aload #12
    //   915: ldc_w com/alibaba/fastjson/annotation/JSONField
    //   918: invokevirtual getAnnotation : (Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    //   921: checkcast com/alibaba/fastjson/annotation/JSONField
    //   924: astore #16
    //   926: aload #10
    //   928: astore #11
    //   930: iload #7
    //   932: istore #5
    //   934: iload #6
    //   936: istore #4
    //   938: aload #16
    //   940: ifnull -> 1036
    //   943: aload #16
    //   945: invokeinterface serialize : ()Z
    //   950: ifne -> 956
    //   953: goto -> 1096
    //   956: aload #16
    //   958: invokeinterface ordinal : ()I
    //   963: istore #5
    //   965: aload #16
    //   967: invokeinterface serialzeFeatures : ()[Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   972: invokestatic of : ([Lcom/alibaba/fastjson/serializer/SerializerFeature;)I
    //   975: istore #4
    //   977: aload #16
    //   979: invokeinterface name : ()Ljava/lang/String;
    //   984: invokevirtual length : ()I
    //   987: ifeq -> 1032
    //   990: aload #16
    //   992: invokeinterface name : ()Ljava/lang/String;
    //   997: astore #11
    //   999: aload #11
    //   1001: astore #10
    //   1003: aload_1
    //   1004: ifnull -> 1032
    //   1007: aload_1
    //   1008: aload #11
    //   1010: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1015: checkcast java/lang/String
    //   1018: astore #11
    //   1020: aload #11
    //   1022: astore #10
    //   1024: aload #11
    //   1026: ifnonnull -> 1032
    //   1029: goto -> 1096
    //   1032: aload #10
    //   1034: astore #11
    //   1036: aload #11
    //   1038: astore #10
    //   1040: aload_1
    //   1041: ifnull -> 1069
    //   1044: aload_1
    //   1045: aload #11
    //   1047: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1052: checkcast java/lang/String
    //   1055: astore #11
    //   1057: aload #11
    //   1059: astore #10
    //   1061: aload #11
    //   1063: ifnonnull -> 1069
    //   1066: goto -> 1096
    //   1069: aload #13
    //   1071: aload #10
    //   1073: new com/alibaba/fastjson/util/FieldInfo
    //   1076: dup
    //   1077: aload #10
    //   1079: aload #15
    //   1081: aload #12
    //   1083: iload #5
    //   1085: iload #4
    //   1087: invokespecial <init> : (Ljava/lang/String;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;II)V
    //   1090: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1095: pop
    //   1096: iinc #8, 1
    //   1099: goto -> 23
    //   1102: aload_0
    //   1103: invokevirtual getFields : ()[Ljava/lang/reflect/Field;
    //   1106: astore #12
    //   1108: aload #12
    //   1110: arraylength
    //   1111: istore #7
    //   1113: iconst_0
    //   1114: istore #4
    //   1116: iload #4
    //   1118: iload #7
    //   1120: if_icmpge -> 1311
    //   1123: aload #12
    //   1125: iload #4
    //   1127: aaload
    //   1128: astore #14
    //   1130: aload #14
    //   1132: invokevirtual getModifiers : ()I
    //   1135: invokestatic isStatic : (I)Z
    //   1138: ifeq -> 1144
    //   1141: goto -> 1305
    //   1144: aload #14
    //   1146: ldc_w com/alibaba/fastjson/annotation/JSONField
    //   1149: invokevirtual getAnnotation : (Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    //   1152: checkcast com/alibaba/fastjson/annotation/JSONField
    //   1155: astore #11
    //   1157: aload #14
    //   1159: invokevirtual getName : ()Ljava/lang/String;
    //   1162: astore #10
    //   1164: aload #11
    //   1166: ifnull -> 1228
    //   1169: aload #11
    //   1171: invokeinterface serialize : ()Z
    //   1176: ifne -> 1182
    //   1179: goto -> 1305
    //   1182: aload #11
    //   1184: invokeinterface ordinal : ()I
    //   1189: istore #6
    //   1191: aload #11
    //   1193: invokeinterface serialzeFeatures : ()[Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   1198: invokestatic of : ([Lcom/alibaba/fastjson/serializer/SerializerFeature;)I
    //   1201: istore #5
    //   1203: aload #11
    //   1205: invokeinterface name : ()Ljava/lang/String;
    //   1210: invokevirtual length : ()I
    //   1213: ifeq -> 1225
    //   1216: aload #11
    //   1218: invokeinterface name : ()Ljava/lang/String;
    //   1223: astore #10
    //   1225: goto -> 1234
    //   1228: iconst_0
    //   1229: istore #6
    //   1231: iconst_0
    //   1232: istore #5
    //   1234: aload #10
    //   1236: astore #11
    //   1238: aload_1
    //   1239: ifnull -> 1267
    //   1242: aload_1
    //   1243: aload #10
    //   1245: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1250: checkcast java/lang/String
    //   1253: astore #10
    //   1255: aload #10
    //   1257: astore #11
    //   1259: aload #10
    //   1261: ifnonnull -> 1267
    //   1264: goto -> 1305
    //   1267: aload #13
    //   1269: aload #11
    //   1271: invokeinterface containsKey : (Ljava/lang/Object;)Z
    //   1276: ifne -> 1305
    //   1279: aload #13
    //   1281: aload #11
    //   1283: new com/alibaba/fastjson/util/FieldInfo
    //   1286: dup
    //   1287: aload #11
    //   1289: aconst_null
    //   1290: aload #14
    //   1292: iload #6
    //   1294: iload #5
    //   1296: invokespecial <init> : (Ljava/lang/String;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;II)V
    //   1299: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1304: pop
    //   1305: iinc #4, 1
    //   1308: goto -> 1116
    //   1311: new java/util/ArrayList
    //   1314: dup
    //   1315: invokespecial <init> : ()V
    //   1318: astore #10
    //   1320: aconst_null
    //   1321: astore_1
    //   1322: aload_0
    //   1323: ldc_w com/alibaba/fastjson/annotation/JSONType
    //   1326: invokevirtual getAnnotation : (Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    //   1329: checkcast com/alibaba/fastjson/annotation/JSONType
    //   1332: astore #11
    //   1334: aload_1
    //   1335: astore_0
    //   1336: aload #11
    //   1338: ifnull -> 1416
    //   1341: aload #11
    //   1343: invokeinterface orders : ()[Ljava/lang/String;
    //   1348: astore_1
    //   1349: aload_1
    //   1350: astore_0
    //   1351: aload_1
    //   1352: ifnull -> 1416
    //   1355: aload_1
    //   1356: astore_0
    //   1357: aload_1
    //   1358: arraylength
    //   1359: aload #13
    //   1361: invokeinterface size : ()I
    //   1366: if_icmpne -> 1416
    //   1369: aload_1
    //   1370: arraylength
    //   1371: istore #5
    //   1373: iconst_0
    //   1374: istore #4
    //   1376: iload #4
    //   1378: iload #5
    //   1380: if_icmpge -> 1408
    //   1383: aload #13
    //   1385: aload_1
    //   1386: iload #4
    //   1388: aaload
    //   1389: invokeinterface containsKey : (Ljava/lang/Object;)Z
    //   1394: ifne -> 1402
    //   1397: aload_1
    //   1398: astore_0
    //   1399: goto -> 1416
    //   1402: iinc #4, 1
    //   1405: goto -> 1376
    //   1408: iconst_1
    //   1409: istore #4
    //   1411: aload_1
    //   1412: astore_0
    //   1413: goto -> 1419
    //   1416: iconst_0
    //   1417: istore #4
    //   1419: iload #4
    //   1421: ifeq -> 1466
    //   1424: aload_0
    //   1425: arraylength
    //   1426: istore #5
    //   1428: iconst_0
    //   1429: istore #4
    //   1431: iload #4
    //   1433: iload #5
    //   1435: if_icmpge -> 1517
    //   1438: aload #10
    //   1440: aload #13
    //   1442: aload_0
    //   1443: iload #4
    //   1445: aaload
    //   1446: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1451: checkcast com/alibaba/fastjson/util/FieldInfo
    //   1454: invokeinterface add : (Ljava/lang/Object;)Z
    //   1459: pop
    //   1460: iinc #4, 1
    //   1463: goto -> 1431
    //   1466: aload #13
    //   1468: invokeinterface values : ()Ljava/util/Collection;
    //   1473: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1478: astore_0
    //   1479: aload_0
    //   1480: invokeinterface hasNext : ()Z
    //   1485: ifeq -> 1508
    //   1488: aload #10
    //   1490: aload_0
    //   1491: invokeinterface next : ()Ljava/lang/Object;
    //   1496: checkcast com/alibaba/fastjson/util/FieldInfo
    //   1499: invokeinterface add : (Ljava/lang/Object;)Z
    //   1504: pop
    //   1505: goto -> 1479
    //   1508: iload_2
    //   1509: ifeq -> 1517
    //   1512: aload #10
    //   1514: invokestatic sort : (Ljava/util/List;)V
    //   1517: aload #10
    //   1519: areturn
  }
  
  public static String decapitalize(String paramString) {
    if (paramString == null || paramString.length() == 0)
      return paramString; 
    if (paramString.length() > 1 && Character.isUpperCase(paramString.charAt(1)) && Character.isUpperCase(paramString.charAt(0)))
      return paramString; 
    char[] arrayOfChar = paramString.toCharArray();
    arrayOfChar[0] = Character.toLowerCase(arrayOfChar[0]);
    return new String(arrayOfChar);
  }
  
  public static Class<?> getClass(Type paramType) {
    return (paramType.getClass() == Class.class) ? (Class)paramType : ((paramType instanceof ParameterizedType) ? getClass(((ParameterizedType)paramType).getRawType()) : Object.class);
  }
  
  public static Field getField(Class<?> paramClass, String paramString) {
    for (Field field : paramClass.getDeclaredFields()) {
      if (paramString.equals(field.getName()))
        return field; 
    } 
    paramClass = paramClass.getSuperclass();
    return (paramClass != null && paramClass != Object.class) ? getField(paramClass, paramString) : null;
  }
  
  public static Type getGenericParamType(Type paramType) {
    if (paramType instanceof ParameterizedType)
      return paramType; 
    Type type = paramType;
    if (paramType instanceof Class)
      type = getGenericParamType(((Class)paramType).getGenericSuperclass()); 
    return type;
  }
  
  public static int getParserFeatures(Class<?> paramClass) {
    JSONType jSONType = paramClass.<JSONType>getAnnotation(JSONType.class);
    return (jSONType == null) ? 0 : Feature.of(jSONType.parseFeatures());
  }
  
  public static int getSerializeFeatures(Class<?> paramClass) {
    JSONType jSONType = paramClass.<JSONType>getAnnotation(JSONType.class);
    return (jSONType == null) ? 0 : SerializerFeature.of(jSONType.serialzeFeatures());
  }
  
  public static JSONField getSupperMethodAnnotation(Class<?> paramClass, Method paramMethod) {
    Class[] arrayOfClass = paramClass.getInterfaces();
    int i = arrayOfClass.length;
    for (byte b = 0; b < i; b++) {
      for (Method method : arrayOfClass[b].getMethods()) {
        if (method.getName().equals(paramMethod.getName()) && (method.getParameterTypes()).length == (paramMethod.getParameterTypes()).length) {
          byte b1 = 0;
          while (true) {
            if (b1 < (method.getParameterTypes()).length) {
              if (!method.getParameterTypes()[b1].equals(paramMethod.getParameterTypes()[b1])) {
                b1 = 0;
                break;
              } 
              b1++;
              continue;
            } 
            b1 = 1;
            break;
          } 
          if (b1 != 0) {
            JSONField jSONField = method.<JSONField>getAnnotation(JSONField.class);
            if (jSONField != null)
              return jSONField; 
          } 
        } 
      } 
    } 
    return null;
  }
  
  public static boolean isGenericParamType(Type paramType) {
    return (paramType instanceof ParameterizedType) ? true : ((paramType instanceof Class) ? isGenericParamType(((Class)paramType).getGenericSuperclass()) : false);
  }
  
  private static boolean isJSONTypeIgnore(Class<?> paramClass, String paramString) {
    JSONType jSONType = paramClass.<JSONType>getAnnotation(JSONType.class);
    if (jSONType != null && jSONType.ignores() != null) {
      String[] arrayOfString = jSONType.ignores();
      int i = arrayOfString.length;
      for (byte b = 0; b < i; b++) {
        if (paramString.equalsIgnoreCase(arrayOfString[b]))
          return true; 
      } 
    } 
    return (paramClass.getSuperclass() != Object.class && paramClass.getSuperclass() != null && isJSONTypeIgnore(paramClass.getSuperclass(), paramString));
  }
  
  public static Class<?> loadClass(String paramString) {
    if (paramString == null || paramString.length() == 0)
      return null; 
    Class<?> clazz2 = mappings.get(paramString);
    if (clazz2 != null)
      return clazz2; 
    if (paramString.charAt(0) == '[')
      return Array.newInstance(loadClass(paramString.substring(1)), 0).getClass(); 
    if (paramString.startsWith("L") && paramString.endsWith(";"))
      return loadClass(paramString.substring(1, paramString.length() - 1)); 
    Class<?> clazz1 = clazz2;
    try {
      ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
      clazz1 = clazz2;
      if (classLoader != null) {
        clazz1 = clazz2;
        clazz2 = classLoader.loadClass(paramString);
        clazz1 = clazz2;
        addClassMapping(paramString, clazz2);
        return clazz2;
      } 
    } finally {}
    try {
      clazz2 = Class.forName(paramString);
      clazz1 = clazz2;
      addClassMapping(paramString, clazz2);
      clazz1 = clazz2;
    } finally {}
  }
  
  static void setAccessible(AccessibleObject paramAccessibleObject) {
    if (!setAccessibleEnable)
      return; 
    if (paramAccessibleObject.isAccessible())
      return; 
    try {
      paramAccessibleObject.setAccessible(true);
    } catch (AccessControlException accessControlException) {
      setAccessibleEnable = false;
    } 
  }
  
  public static Type unwrap(Type<char[]> paramType) {
    Type<char[]> type = paramType;
    if (paramType instanceof GenericArrayType) {
      Type type1 = ((GenericArrayType)paramType).getGenericComponentType();
      if (type1 == byte.class)
        return byte[].class; 
      type = paramType;
      if (type1 == char.class)
        type = char[].class; 
    } 
    return type;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjso\\util\TypeUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */