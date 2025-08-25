package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.Map;

public class LongFieldDeserializer extends FieldDeserializer {
  private final ObjectDeserializer fieldValueDeserilizer;
  
  public LongFieldDeserializer(ParserConfig paramParserConfig, Class<?> paramClass, FieldInfo paramFieldInfo) {
    super(paramClass, paramFieldInfo);
    this.fieldValueDeserilizer = paramParserConfig.getDeserializer(paramFieldInfo);
  }
  
  public int getFastMatchToken() {
    return this.fieldValueDeserilizer.getFastMatchToken();
  }
  
  public void parseField(DefaultJSONParser paramDefaultJSONParser, Object paramObject, Type paramType, Map<String, Object> paramMap) {
    Long long_;
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.token() == 2) {
      long l = jSONLexer.longValue();
      jSONLexer.nextToken(16);
      if (paramObject == null) {
        paramMap.put(this.fieldInfo.getName(), Long.valueOf(l));
      } else {
        setValue(paramObject, l);
      } 
      return;
    } 
    if (jSONLexer.token() == 8) {
      paramDefaultJSONParser = null;
      jSONLexer.nextToken(16);
    } else {
      long_ = TypeUtils.castToLong(paramDefaultJSONParser.parse());
    } 
    if (long_ == null && getFieldClass() == long.class)
      return; 
    if (paramObject == null) {
      paramMap.put(this.fieldInfo.getName(), long_);
    } else {
      setValue(paramObject, long_);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\LongFieldDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */