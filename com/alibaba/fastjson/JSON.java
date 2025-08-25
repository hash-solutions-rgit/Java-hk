package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.ParseProcess;
import com.alibaba.fastjson.serializer.AfterFilter;
import com.alibaba.fastjson.serializer.BeforeFilter;
import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.NameFilter;
import com.alibaba.fastjson.serializer.PropertyFilter;
import com.alibaba.fastjson.serializer.PropertyPreFilter;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.SerializeFilter;
import com.alibaba.fastjson.serializer.SerializeWriter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.ValueFilter;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public abstract class JSON implements JSONStreamAware, JSONAware {
  public static int DEFAULT_GENERATE_FEATURE = 0;
  
  public static int DEFAULT_PARSER_FEATURE = Feature.AutoCloseSource.getMask() | 0x0 | Feature.InternFieldNames.getMask() | Feature.UseBigDecimal.getMask() | Feature.AllowUnQuotedFieldNames.getMask() | Feature.AllowSingleQuotes.getMask() | Feature.AllowArbitraryCommas.getMask() | Feature.SortFeidFastMatch.getMask() | Feature.IgnoreNotMatch.getMask();
  
  public static String DEFAULT_TYPE_KEY = "@type";
  
  public static String DEFFAULT_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
  
  public static String DUMP_CLASS;
  
  public static final String VERSION = "1.1.46";
  
  static {
    DEFAULT_GENERATE_FEATURE = SerializerFeature.QuoteFieldNames.getMask() | 0x0 | SerializerFeature.SkipTransientField.getMask() | SerializerFeature.WriteEnumUsingToString.getMask() | SerializerFeature.SortField.getMask();
  }
  
  public static final Object parse(String paramString) {
    return parse(paramString, DEFAULT_PARSER_FEATURE);
  }
  
  public static final Object parse(String paramString, int paramInt) {
    if (paramString == null)
      return null; 
    DefaultJSONParser defaultJSONParser = new DefaultJSONParser(paramString, ParserConfig.getGlobalInstance(), paramInt);
    Object object = defaultJSONParser.parse();
    defaultJSONParser.handleResovleTask(object);
    defaultJSONParser.close();
    return object;
  }
  
  public static final Object parse(String paramString, Feature... paramVarArgs) {
    int i = DEFAULT_PARSER_FEATURE;
    int j = paramVarArgs.length;
    for (byte b = 0; b < j; b++)
      i = Feature.config(i, paramVarArgs[b], true); 
    return parse(paramString, i);
  }
  
  public static final Object parse(byte[] paramArrayOfbyte, Feature... paramVarArgs) {
    try {
      String str = new String();
      this(paramArrayOfbyte, "UTF-8");
      return parseObject(str, paramVarArgs);
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      throw new JSONException("parseObject error", unsupportedEncodingException);
    } 
  }
  
  public static final JSONArray parseArray(String paramString) {
    JSONArray jSONArray;
    JSONLexer jSONLexer2 = null;
    if (paramString == null)
      return null; 
    DefaultJSONParser defaultJSONParser = new DefaultJSONParser(paramString, ParserConfig.getGlobalInstance());
    JSONLexer jSONLexer1 = defaultJSONParser.getLexer();
    if (jSONLexer1.token() == 8) {
      jSONLexer1.nextToken();
      jSONLexer1 = jSONLexer2;
    } else if (jSONLexer1.token() == 20) {
      jSONLexer1 = jSONLexer2;
    } else {
      jSONArray = new JSONArray();
      defaultJSONParser.parseArray(jSONArray);
      defaultJSONParser.handleResovleTask(jSONArray);
    } 
    defaultJSONParser.close();
    return jSONArray;
  }
  
  public static final <T> List<T> parseArray(String paramString, Class<T> paramClass) {
    ArrayList<T> arrayList;
    JSONLexer jSONLexer2 = null;
    if (paramString == null)
      return null; 
    DefaultJSONParser defaultJSONParser = new DefaultJSONParser(paramString, ParserConfig.getGlobalInstance());
    JSONLexer jSONLexer1 = defaultJSONParser.getLexer();
    if (jSONLexer1.token() == 8) {
      jSONLexer1.nextToken();
      jSONLexer1 = jSONLexer2;
    } else {
      arrayList = new ArrayList();
      defaultJSONParser.parseArray(paramClass, arrayList);
      defaultJSONParser.handleResovleTask(arrayList);
    } 
    defaultJSONParser.close();
    return arrayList;
  }
  
  public static final List<Object> parseArray(String paramString, Type[] paramArrayOfType) {
    List<Object> list;
    Object[] arrayOfObject2 = null;
    if (paramString == null)
      return null; 
    DefaultJSONParser defaultJSONParser = new DefaultJSONParser(paramString, ParserConfig.getGlobalInstance());
    Object[] arrayOfObject1 = defaultJSONParser.parseArray(paramArrayOfType);
    if (arrayOfObject1 == null) {
      arrayOfObject1 = arrayOfObject2;
    } else {
      list = Arrays.asList(arrayOfObject1);
    } 
    defaultJSONParser.handleResovleTask(list);
    defaultJSONParser.close();
    return list;
  }
  
  public static final JSONObject parseObject(String paramString) {
    Object object = parse(paramString);
    return (object instanceof JSONObject) ? (JSONObject)object : (JSONObject)toJSON(object);
  }
  
  public static final JSONObject parseObject(String paramString, Feature... paramVarArgs) {
    return (JSONObject)parse(paramString, paramVarArgs);
  }
  
  public static final <T> T parseObject(String paramString, TypeReference<T> paramTypeReference, Feature... paramVarArgs) {
    return parseObject(paramString, paramTypeReference.getType(), ParserConfig.getGlobalInstance(), DEFAULT_PARSER_FEATURE, paramVarArgs);
  }
  
  public static final <T> T parseObject(String paramString, Class<T> paramClass) {
    return parseObject(paramString, paramClass, new Feature[0]);
  }
  
  public static final <T> T parseObject(String paramString, Class<T> paramClass, ParseProcess paramParseProcess, Feature... paramVarArgs) {
    return parseObject(paramString, paramClass, ParserConfig.getGlobalInstance(), paramParseProcess, DEFAULT_PARSER_FEATURE, paramVarArgs);
  }
  
  public static final <T> T parseObject(String paramString, Class<T> paramClass, Feature... paramVarArgs) {
    return parseObject(paramString, paramClass, ParserConfig.getGlobalInstance(), DEFAULT_PARSER_FEATURE, paramVarArgs);
  }
  
  public static final <T> T parseObject(String paramString, Type paramType, int paramInt, Feature... paramVarArgs) {
    if (paramString == null)
      return null; 
    int j = paramVarArgs.length;
    boolean bool = false;
    int i = paramInt;
    for (paramInt = bool; paramInt < j; paramInt++)
      i = Feature.config(i, paramVarArgs[paramInt], true); 
    DefaultJSONParser defaultJSONParser = new DefaultJSONParser(paramString, ParserConfig.getGlobalInstance(), i);
    Object object = defaultJSONParser.parseObject(paramType);
    defaultJSONParser.handleResovleTask(object);
    defaultJSONParser.close();
    return (T)object;
  }
  
  public static final <T> T parseObject(String paramString, Type paramType, ParserConfig paramParserConfig, int paramInt, Feature... paramVarArgs) {
    return parseObject(paramString, paramType, paramParserConfig, null, paramInt, paramVarArgs);
  }
  
  public static final <T> T parseObject(String paramString, Type paramType, ParserConfig paramParserConfig, ParseProcess paramParseProcess, int paramInt, Feature... paramVarArgs) {
    if (paramString == null)
      return null; 
    int i = paramVarArgs.length;
    for (byte b = 0; b < i; b++)
      paramInt = Feature.config(paramInt, paramVarArgs[b], true); 
    DefaultJSONParser defaultJSONParser = new DefaultJSONParser(paramString, paramParserConfig, paramInt);
    if (paramParseProcess instanceof ExtraTypeProvider)
      defaultJSONParser.getExtraTypeProviders().add((ExtraTypeProvider)paramParseProcess); 
    if (paramParseProcess instanceof ExtraProcessor)
      defaultJSONParser.getExtraProcessors().add((ExtraProcessor)paramParseProcess); 
    Object object = defaultJSONParser.parseObject(paramType);
    defaultJSONParser.handleResovleTask(object);
    defaultJSONParser.close();
    return (T)object;
  }
  
  public static final <T> T parseObject(String paramString, Type paramType, ParseProcess paramParseProcess, Feature... paramVarArgs) {
    return parseObject(paramString, paramType, ParserConfig.getGlobalInstance(), DEFAULT_PARSER_FEATURE, paramVarArgs);
  }
  
  public static final <T> T parseObject(String paramString, Type paramType, Feature... paramVarArgs) {
    return parseObject(paramString, paramType, ParserConfig.getGlobalInstance(), DEFAULT_PARSER_FEATURE, paramVarArgs);
  }
  
  public static final <T> T parseObject(byte[] paramArrayOfbyte, Type paramType, Feature... paramVarArgs) {
    try {
      String str = new String();
      this(paramArrayOfbyte, "UTF-8");
      return (T)parseObject(str, paramType, paramVarArgs);
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      throw new JSONException("parseObject error", unsupportedEncodingException);
    } 
  }
  
  public static final <T> T parseObject(char[] paramArrayOfchar, int paramInt, Type paramType, Feature... paramVarArgs) {
    if (paramArrayOfchar == null || paramArrayOfchar.length == 0)
      return null; 
    int i = DEFAULT_PARSER_FEATURE;
    int j = paramVarArgs.length;
    for (byte b = 0; b < j; b++)
      i = Feature.config(i, paramVarArgs[b], true); 
    DefaultJSONParser defaultJSONParser = new DefaultJSONParser(paramArrayOfchar, paramInt, ParserConfig.getGlobalInstance(), i);
    Object object = defaultJSONParser.parseObject(paramType);
    defaultJSONParser.handleResovleTask(object);
    defaultJSONParser.close();
    return (T)object;
  }
  
  private static void setFilter(JSONSerializer paramJSONSerializer, SerializeFilter paramSerializeFilter) {
    if (paramSerializeFilter == null)
      return; 
    if (paramSerializeFilter instanceof PropertyPreFilter)
      paramJSONSerializer.getPropertyPreFilters().add((PropertyPreFilter)paramSerializeFilter); 
    if (paramSerializeFilter instanceof NameFilter)
      paramJSONSerializer.getNameFilters().add((NameFilter)paramSerializeFilter); 
    if (paramSerializeFilter instanceof ValueFilter)
      paramJSONSerializer.getValueFilters().add((ValueFilter)paramSerializeFilter); 
    if (paramSerializeFilter instanceof PropertyFilter)
      paramJSONSerializer.getPropertyFilters().add((PropertyFilter)paramSerializeFilter); 
    if (paramSerializeFilter instanceof BeforeFilter)
      paramJSONSerializer.getBeforeFilters().add((BeforeFilter)paramSerializeFilter); 
    if (paramSerializeFilter instanceof AfterFilter)
      paramJSONSerializer.getAfterFilters().add((AfterFilter)paramSerializeFilter); 
  }
  
  private static void setFilter(JSONSerializer paramJSONSerializer, SerializeFilter... paramVarArgs) {
    int i = paramVarArgs.length;
    for (byte b = 0; b < i; b++)
      setFilter(paramJSONSerializer, paramVarArgs[b]); 
  }
  
  public static final Object toJSON(Object paramObject) {
    return toJSON(paramObject, ParserConfig.getGlobalInstance());
  }
  
  public static final Object toJSON(Object paramObject, ParserConfig paramParserConfig) {
    JSONArray jSONArray;
    if (paramObject == null)
      return null; 
    if (paramObject instanceof JSON)
      return paramObject; 
    if (paramObject instanceof Map) {
      Map map = (Map)paramObject;
      paramObject = new JSONObject(map.size());
      for (Map.Entry entry : map.entrySet())
        paramObject.put(TypeUtils.castToString(entry.getKey()), toJSON(entry.getValue())); 
      return paramObject;
    } 
    if (paramObject instanceof Collection) {
      Collection collection = (Collection)paramObject;
      paramObject = new JSONArray(collection.size());
      Iterator iterator = collection.iterator();
      while (iterator.hasNext())
        paramObject.add(toJSON(iterator.next())); 
      return paramObject;
    } 
    Class<?> clazz = paramObject.getClass();
    if (clazz.isEnum())
      return ((Enum)paramObject).name(); 
    if (clazz.isArray()) {
      int i = Array.getLength(paramObject);
      jSONArray = new JSONArray(i);
      for (byte b = 0; b < i; b++)
        jSONArray.add(toJSON(Array.get(paramObject, b))); 
      return jSONArray;
    } 
    if (jSONArray.isPrimitive(clazz))
      return paramObject; 
    try {
      List list = TypeUtils.computeGetters(clazz, null);
      JSONObject jSONObject = new JSONObject();
      this(list.size());
      for (FieldInfo fieldInfo : list) {
        Object object = toJSON(fieldInfo.get(paramObject));
        jSONObject.put(fieldInfo.getName(), object);
      } 
      return jSONObject;
    } catch (IllegalAccessException illegalAccessException) {
      throw new JSONException("toJSON error", illegalAccessException);
    } catch (InvocationTargetException invocationTargetException) {
      throw new JSONException("toJSON error", invocationTargetException);
    } 
  }
  
  public static final byte[] toJSONBytes(Object paramObject, SerializeConfig paramSerializeConfig, SerializerFeature... paramVarArgs) {
    SerializeWriter serializeWriter = new SerializeWriter();
    try {
      JSONSerializer jSONSerializer = new JSONSerializer();
      this(serializeWriter, paramSerializeConfig);
      int i = paramVarArgs.length;
      for (byte b = 0; b < i; b++)
        jSONSerializer.config(paramVarArgs[b], true); 
      jSONSerializer.write(paramObject);
      paramObject = serializeWriter.toBytes("UTF-8");
      return (byte[])paramObject;
    } finally {
      serializeWriter.close();
    } 
  }
  
  public static final byte[] toJSONBytes(Object paramObject, SerializerFeature... paramVarArgs) {
    SerializeWriter serializeWriter = new SerializeWriter();
    try {
      JSONSerializer jSONSerializer = new JSONSerializer();
      this(serializeWriter);
      int i = paramVarArgs.length;
      for (byte b = 0; b < i; b++)
        jSONSerializer.config(paramVarArgs[b], true); 
      jSONSerializer.write(paramObject);
      paramObject = serializeWriter.toBytes("UTF-8");
      return (byte[])paramObject;
    } finally {
      serializeWriter.close();
    } 
  }
  
  public static final String toJSONString(Object paramObject) {
    return toJSONString(paramObject, new SerializerFeature[0]);
  }
  
  public static final String toJSONString(Object paramObject, SerializeConfig paramSerializeConfig, SerializeFilter paramSerializeFilter, SerializerFeature... paramVarArgs) {
    SerializeWriter serializeWriter = new SerializeWriter();
    try {
      JSONSerializer jSONSerializer = new JSONSerializer();
      this(serializeWriter, paramSerializeConfig);
      int i = paramVarArgs.length;
      for (byte b = 0; b < i; b++)
        jSONSerializer.config(paramVarArgs[b], true); 
      setFilter(jSONSerializer, paramSerializeFilter);
      jSONSerializer.write(paramObject);
      paramObject = serializeWriter.toString();
      return (String)paramObject;
    } finally {
      serializeWriter.close();
    } 
  }
  
  public static final String toJSONString(Object paramObject, SerializeConfig paramSerializeConfig, SerializeFilter[] paramArrayOfSerializeFilter, SerializerFeature... paramVarArgs) {
    SerializeWriter serializeWriter = new SerializeWriter();
    try {
      JSONSerializer jSONSerializer = new JSONSerializer();
      this(serializeWriter, paramSerializeConfig);
      int i = paramVarArgs.length;
      for (byte b = 0; b < i; b++)
        jSONSerializer.config(paramVarArgs[b], true); 
      setFilter(jSONSerializer, paramArrayOfSerializeFilter);
      jSONSerializer.write(paramObject);
      paramObject = serializeWriter.toString();
      return (String)paramObject;
    } finally {
      serializeWriter.close();
    } 
  }
  
  public static final String toJSONString(Object paramObject, SerializeConfig paramSerializeConfig, SerializerFeature... paramVarArgs) {
    return toJSONString(paramObject, paramSerializeConfig, (SerializeFilter)null, paramVarArgs);
  }
  
  public static final String toJSONString(Object paramObject, SerializeFilter paramSerializeFilter, SerializerFeature... paramVarArgs) {
    SerializeWriter serializeWriter = new SerializeWriter();
    try {
      JSONSerializer jSONSerializer = new JSONSerializer();
      this(serializeWriter);
      int i = paramVarArgs.length;
      for (byte b = 0; b < i; b++)
        jSONSerializer.config(paramVarArgs[b], true); 
      jSONSerializer.config(SerializerFeature.WriteDateUseDateFormat, true);
      setFilter(jSONSerializer, paramSerializeFilter);
      jSONSerializer.write(paramObject);
      paramObject = serializeWriter.toString();
      return (String)paramObject;
    } finally {
      serializeWriter.close();
    } 
  }
  
  public static final String toJSONString(Object paramObject, boolean paramBoolean) {
    return !paramBoolean ? toJSONString(paramObject) : toJSONString(paramObject, new SerializerFeature[] { SerializerFeature.PrettyFormat });
  }
  
  public static final String toJSONString(Object paramObject, SerializeFilter[] paramArrayOfSerializeFilter, SerializerFeature... paramVarArgs) {
    SerializeWriter serializeWriter = new SerializeWriter();
    try {
      JSONSerializer jSONSerializer = new JSONSerializer();
      this(serializeWriter);
      int i = paramVarArgs.length;
      for (byte b = 0; b < i; b++)
        jSONSerializer.config(paramVarArgs[b], true); 
      jSONSerializer.config(SerializerFeature.WriteDateUseDateFormat, true);
      setFilter(jSONSerializer, paramArrayOfSerializeFilter);
      jSONSerializer.write(paramObject);
      paramObject = serializeWriter.toString();
      return (String)paramObject;
    } finally {
      serializeWriter.close();
    } 
  }
  
  public static final String toJSONString(Object paramObject, SerializerFeature... paramVarArgs) {
    SerializeWriter serializeWriter = new SerializeWriter();
    try {
      JSONSerializer jSONSerializer = new JSONSerializer();
      this(serializeWriter);
      int i = paramVarArgs.length;
      for (byte b = 0; b < i; b++)
        jSONSerializer.config(paramVarArgs[b], true); 
      jSONSerializer.write(paramObject);
      paramObject = serializeWriter.toString();
      return (String)paramObject;
    } finally {
      serializeWriter.close();
    } 
  }
  
  public static final String toJSONStringWithDateFormat(Object paramObject, String paramString, SerializerFeature... paramVarArgs) {
    SerializeWriter serializeWriter = new SerializeWriter();
    try {
      JSONSerializer jSONSerializer = new JSONSerializer();
      this(serializeWriter);
      int i = paramVarArgs.length;
      for (byte b = 0; b < i; b++)
        jSONSerializer.config(paramVarArgs[b], true); 
      jSONSerializer.config(SerializerFeature.WriteDateUseDateFormat, true);
      if (paramString != null)
        jSONSerializer.setDateFormat(paramString); 
      jSONSerializer.write(paramObject);
      paramObject = serializeWriter.toString();
      return (String)paramObject;
    } finally {
      serializeWriter.close();
    } 
  }
  
  public static final String toJSONStringZ(Object paramObject, SerializeConfig paramSerializeConfig, SerializerFeature... paramVarArgs) {
    SerializeWriter serializeWriter = new SerializeWriter(paramVarArgs);
    try {
      JSONSerializer jSONSerializer = new JSONSerializer();
      this(serializeWriter, paramSerializeConfig);
      jSONSerializer.write(paramObject);
      paramObject = serializeWriter.toString();
      return (String)paramObject;
    } finally {
      serializeWriter.close();
    } 
  }
  
  public static final <T> T toJavaObject(JSON paramJSON, Class<T> paramClass) {
    return (T)TypeUtils.cast(paramJSON, paramClass, ParserConfig.getGlobalInstance());
  }
  
  public static final void writeJSONStringTo(Object paramObject, Writer paramWriter, SerializerFeature... paramVarArgs) {
    SerializeWriter serializeWriter = new SerializeWriter(paramWriter);
    try {
      JSONSerializer jSONSerializer = new JSONSerializer();
      this(serializeWriter);
      int i = paramVarArgs.length;
      for (byte b = 0; b < i; b++)
        jSONSerializer.config(paramVarArgs[b], true); 
      jSONSerializer.write(paramObject);
      return;
    } finally {
      serializeWriter.close();
    } 
  }
  
  public String toJSONString() {
    SerializeWriter serializeWriter = new SerializeWriter();
    try {
      JSONSerializer jSONSerializer = new JSONSerializer();
      this(serializeWriter);
      jSONSerializer.write(this);
      return serializeWriter.toString();
    } finally {
      serializeWriter.close();
    } 
  }
  
  public String toString() {
    return toJSONString();
  }
  
  public void writeJSONString(Appendable paramAppendable) {
    SerializeWriter serializeWriter = new SerializeWriter();
    try {
      JSONSerializer jSONSerializer = new JSONSerializer();
      this(serializeWriter);
      jSONSerializer.write(this);
      paramAppendable.append(serializeWriter.toString());
      serializeWriter.close();
      return;
    } catch (IOException iOException) {
      JSONException jSONException = new JSONException();
      this(iOException.getMessage(), iOException);
      throw jSONException;
    } finally {}
    serializeWriter.close();
    throw paramAppendable;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\JSON.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */