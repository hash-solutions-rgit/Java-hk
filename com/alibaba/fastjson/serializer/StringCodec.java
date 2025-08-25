package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;

public class StringCodec implements ObjectSerializer, ObjectDeserializer {
  public static StringCodec instance = new StringCodec();
  
  public static <T> T deserialze(DefaultJSONParser paramDefaultJSONParser) {
    String str;
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.token() == 4) {
      str = jSONLexer.stringVal();
      jSONLexer.nextToken(16);
      return (T)str;
    } 
    if (jSONLexer.token() == 2) {
      str = jSONLexer.numberString();
      jSONLexer.nextToken(16);
      return (T)str;
    } 
    Object object = str.parse();
    return (T)((object == null) ? null : object.toString());
  }
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    return deserialze(paramDefaultJSONParser);
  }
  
  public int getFastMatchToken() {
    return 4;
  }
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    write(paramJSONSerializer, (String)paramObject1);
  }
  
  public void write(JSONSerializer paramJSONSerializer, String paramString) {
    SerializeWriter serializeWriter = paramJSONSerializer.getWriter();
    if (paramString == null) {
      if (serializeWriter.isEnabled(SerializerFeature.WriteNullStringAsEmpty)) {
        serializeWriter.writeString("");
      } else {
        serializeWriter.writeNull();
      } 
      return;
    } 
    serializeWriter.writeString(paramString);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\StringCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */