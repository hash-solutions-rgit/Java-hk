package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.Map;

public class IntegerFieldDeserializer extends FieldDeserializer {
  public IntegerFieldDeserializer(ParserConfig paramParserConfig, Class<?> paramClass, FieldInfo paramFieldInfo) {
    super(paramClass, paramFieldInfo);
  }
  
  public int getFastMatchToken() {
    return 2;
  }
  
  public void parseField(DefaultJSONParser paramDefaultJSONParser, Object paramObject, Type paramType, Map<String, Object> paramMap) {
    Integer integer;
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.token() == 2) {
      int i = jSONLexer.intValue();
      jSONLexer.nextToken(16);
      if (paramObject == null) {
        paramMap.put(this.fieldInfo.getName(), Integer.valueOf(i));
      } else {
        setValue(paramObject, i);
      } 
      return;
    } 
    if (jSONLexer.token() == 8) {
      paramDefaultJSONParser = null;
      jSONLexer.nextToken(16);
    } else {
      integer = TypeUtils.castToInt(paramDefaultJSONParser.parse());
    } 
    if (integer == null && getFieldClass() == int.class)
      return; 
    if (paramObject == null) {
      paramMap.put(this.fieldInfo.getName(), integer);
    } else {
      setValue(paramObject, integer);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\IntegerFieldDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */