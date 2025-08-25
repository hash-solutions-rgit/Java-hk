package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONScanner;
import java.lang.reflect.Type;
import java.sql.Time;

public class TimeDeserializer implements ObjectDeserializer {
  public static final TimeDeserializer instance = new TimeDeserializer();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.token() == 16) {
      jSONLexer.nextToken(4);
      if (jSONLexer.token() == 4) {
        jSONLexer.nextTokenWithColon(2);
        if (jSONLexer.token() == 2) {
          long l = jSONLexer.longValue();
          jSONLexer.nextToken(13);
          if (jSONLexer.token() == 13) {
            jSONLexer.nextToken(16);
            return (T)new Time(l);
          } 
          throw new JSONException("syntax error");
        } 
        throw new JSONException("syntax error");
      } 
      throw new JSONException("syntax error");
    } 
    Object object = paramDefaultJSONParser.parse();
    if (object == null)
      return null; 
    if (object instanceof Time)
      return (T)object; 
    if (object instanceof Number)
      return (T)new Time(((Number)object).longValue()); 
    if (object instanceof String) {
      long l;
      object = object;
      if (object.length() == 0)
        return null; 
      JSONScanner jSONScanner = new JSONScanner((String)object);
      if (jSONScanner.scanISO8601DateIfMatch()) {
        l = jSONScanner.getCalendar().getTimeInMillis();
      } else {
        l = Long.parseLong((String)object);
      } 
      jSONScanner.close();
      return (T)new Time(l);
    } 
    throw new JSONException("parse error");
  }
  
  public int getFastMatchToken() {
    return 2;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\TimeDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */