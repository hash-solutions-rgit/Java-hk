package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import java.lang.reflect.Type;

public class CharArrayDeserializer implements ObjectDeserializer {
  public static final CharArrayDeserializer instance = new CharArrayDeserializer();
  
  public static <T> T deserialze(DefaultJSONParser paramDefaultJSONParser) {
    Number number;
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.token() == 4) {
      String str = jSONLexer.stringVal();
      jSONLexer.nextToken(16);
      return (T)str.toCharArray();
    } 
    if (jSONLexer.token() == 2) {
      number = jSONLexer.integerValue();
      jSONLexer.nextToken(16);
      return (T)number.toString().toCharArray();
    } 
    Object object = number.parse();
    return (T)((object == null) ? null : JSON.toJSONString(object).toCharArray());
  }
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    return deserialze(paramDefaultJSONParser);
  }
  
  public int getFastMatchToken() {
    return 4;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\CharArrayDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */