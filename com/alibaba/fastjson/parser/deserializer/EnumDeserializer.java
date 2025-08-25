package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

public class EnumDeserializer implements ObjectDeserializer {
  private final Class<?> enumClass;
  
  private final Map<String, Enum> nameMap = new HashMap<String, Enum>();
  
  private final Map<Integer, Enum> ordinalMap = new HashMap<Integer, Enum>();
  
  public EnumDeserializer(Class<?> paramClass) {
    this.enumClass = paramClass;
    byte b = 0;
    try {
      Object[] arrayOfObject = (Object[])paramClass.getMethod("values", new Class[0]).invoke(null, new Object[0]);
      int i = arrayOfObject.length;
      while (b < i) {
        Enum enum_ = (Enum)arrayOfObject[b];
        this.ordinalMap.put(Integer.valueOf(enum_.ordinal()), enum_);
        this.nameMap.put(enum_.name(), enum_);
        b++;
      } 
      return;
    } catch (Exception exception) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("init enum values error, ");
      stringBuilder.append(paramClass.getName());
      throw new JSONException(stringBuilder.toString());
    } 
  }
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    try {
      String str;
      StringBuilder stringBuilder;
      JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
      int i = jSONLexer.token();
      if (i == 2) {
        Integer integer = Integer.valueOf(jSONLexer.intValue());
        jSONLexer.nextToken(16);
        jSONLexer = (JSONLexer)this.ordinalMap.get(integer);
        if (jSONLexer != null)
          return (T)jSONLexer; 
        paramObject = new JSONException();
        stringBuilder = new StringBuilder();
        this();
        stringBuilder.append("parse enum ");
        stringBuilder.append(this.enumClass.getName());
        stringBuilder.append(" error, value : ");
        stringBuilder.append(integer);
        super(stringBuilder.toString());
        throw paramObject;
      } 
      if (stringBuilder.token() == 4) {
        str = stringBuilder.stringVal();
        stringBuilder.nextToken(16);
        if (str.length() == 0)
          return null; 
        return (T)Enum.valueOf(this.enumClass, str);
      } 
      if (stringBuilder.token() == 8)
        return null; 
      Object object = str.parse();
      JSONException jSONException = new JSONException();
      paramObject = new StringBuilder();
      super();
      paramObject.append("parse enum ");
      paramObject.append(this.enumClass.getName());
      paramObject.append(" error, value : ");
      paramObject.append(object);
      this(paramObject.toString());
      throw jSONException;
    } catch (JSONException jSONException) {
      throw jSONException;
    } finally {
      paramDefaultJSONParser = null;
    } 
  }
  
  public int getFastMatchToken() {
    return 2;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\EnumDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */