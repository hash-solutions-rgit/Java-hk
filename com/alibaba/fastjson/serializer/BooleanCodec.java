package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;

public class BooleanCodec implements ObjectSerializer, ObjectDeserializer {
  public static final BooleanCodec instance = new BooleanCodec();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    Object object;
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.token() == 6) {
      jSONLexer.nextToken(16);
      object = Boolean.TRUE;
    } else if (jSONLexer.token() == 7) {
      jSONLexer.nextToken(16);
      object = Boolean.FALSE;
    } else if (jSONLexer.token() == 2) {
      int i = jSONLexer.intValue();
      jSONLexer.nextToken(16);
      if (i == 1) {
        object = Boolean.TRUE;
      } else {
        object = Boolean.FALSE;
      } 
    } else {
      object = object.parse();
      if (object == null)
        return null; 
      object = TypeUtils.castToBoolean(object);
    } 
    return (T)object;
  }
  
  public int getFastMatchToken() {
    return 6;
  }
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    SerializeWriter serializeWriter = paramJSONSerializer.getWriter();
    paramObject1 = paramObject1;
    if (paramObject1 == null) {
      if (serializeWriter.isEnabled(SerializerFeature.WriteNullBooleanAsFalse)) {
        serializeWriter.write("false");
      } else {
        serializeWriter.writeNull();
      } 
      return;
    } 
    if (paramObject1.booleanValue()) {
      serializeWriter.write("true");
    } else {
      serializeWriter.write("false");
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\BooleanCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */