package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.net.MalformedURLException;
import java.net.URL;

public class URLCodec implements ObjectSerializer, ObjectDeserializer {
  public static final URLCodec instance = new URLCodec();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    String str = (String)paramDefaultJSONParser.parse();
    if (str == null)
      return null; 
    try {
      return (T)new URL(str);
    } catch (MalformedURLException malformedURLException) {
      throw new JSONException("create url error", malformedURLException);
    } 
  }
  
  public int getFastMatchToken() {
    return 4;
  }
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    if (paramObject1 == null) {
      paramJSONSerializer.writeNull();
      return;
    } 
    paramJSONSerializer.write(paramObject1.toString());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\URLCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */