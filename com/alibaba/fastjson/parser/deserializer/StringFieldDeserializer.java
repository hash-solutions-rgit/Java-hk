package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import java.lang.reflect.Type;
import java.util.Map;

public class StringFieldDeserializer extends FieldDeserializer {
  private final ObjectDeserializer fieldValueDeserilizer;
  
  public StringFieldDeserializer(ParserConfig paramParserConfig, Class<?> paramClass, FieldInfo paramFieldInfo) {
    super(paramClass, paramFieldInfo);
    this.fieldValueDeserilizer = paramParserConfig.getDeserializer(paramFieldInfo);
  }
  
  public int getFastMatchToken() {
    return this.fieldValueDeserilizer.getFastMatchToken();
  }
  
  public void parseField(DefaultJSONParser paramDefaultJSONParser, Object paramObject, Type paramType, Map<String, Object> paramMap) {
    Object object;
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.token() == 4) {
      object = jSONLexer.stringVal();
      jSONLexer.nextToken(16);
    } else {
      object = object.parse();
      if (object == null) {
        object = null;
      } else {
        object = object.toString();
      } 
    } 
    if (paramObject == null) {
      paramMap.put(this.fieldInfo.getName(), object);
    } else {
      setValue(paramObject, (String)object);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\StringFieldDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */