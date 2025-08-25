package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.Map;

public class BooleanFieldDeserializer extends FieldDeserializer {
  public BooleanFieldDeserializer(ParserConfig paramParserConfig, Class<?> paramClass, FieldInfo paramFieldInfo) {
    super(paramClass, paramFieldInfo);
  }
  
  public int getFastMatchToken() {
    return 6;
  }
  
  public void parseField(DefaultJSONParser paramDefaultJSONParser, Object paramObject, Type paramType, Map<String, Object> paramMap) {
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    int i = jSONLexer.token();
    boolean bool1 = true;
    if (i == 6) {
      jSONLexer.nextToken(16);
      if (paramObject == null) {
        paramMap.put(this.fieldInfo.getName(), Boolean.TRUE);
      } else {
        setValue(paramObject, true);
      } 
      return;
    } 
    if (jSONLexer.token() == 2) {
      i = jSONLexer.intValue();
      jSONLexer.nextToken(16);
      if (i != 1)
        bool1 = false; 
      if (paramObject == null) {
        paramMap.put(this.fieldInfo.getName(), Boolean.valueOf(bool1));
      } else {
        setValue(paramObject, bool1);
      } 
      return;
    } 
    if (jSONLexer.token() == 8) {
      jSONLexer.nextToken(16);
      if (getFieldClass() == boolean.class)
        return; 
      if (paramObject != null)
        setValue(paramObject, (String)null); 
      return;
    } 
    if (jSONLexer.token() == 7) {
      jSONLexer.nextToken(16);
      if (paramObject == null) {
        paramMap.put(this.fieldInfo.getName(), Boolean.FALSE);
      } else {
        setValue(paramObject, false);
      } 
      return;
    } 
    Boolean bool = TypeUtils.castToBoolean(paramDefaultJSONParser.parse());
    if (bool == null && getFieldClass() == boolean.class)
      return; 
    if (paramObject == null) {
      paramMap.put(this.fieldInfo.getName(), bool);
    } else {
      setValue(paramObject, bool);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\BooleanFieldDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */