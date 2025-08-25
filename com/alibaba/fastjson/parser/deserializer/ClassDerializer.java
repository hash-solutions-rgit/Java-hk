package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Type;

public class ClassDerializer implements ObjectDeserializer {
  public static final ClassDerializer instance = new ClassDerializer();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.token() == 8) {
      jSONLexer.nextToken();
      return null;
    } 
    if (jSONLexer.token() == 4) {
      String str = jSONLexer.stringVal();
      jSONLexer.nextToken(16);
      return (T)TypeUtils.loadClass(str);
    } 
    throw new JSONException("expect className");
  }
  
  public int getFastMatchToken() {
    return 4;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\ClassDerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */