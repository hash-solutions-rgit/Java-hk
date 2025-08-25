package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;

public class LongCodec implements ObjectSerializer, ObjectDeserializer {
  public static LongCodec instance = new LongCodec();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    Object object;
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.token() == 2) {
      long l = jSONLexer.longValue();
      jSONLexer.nextToken(16);
      object = Long.valueOf(l);
    } else {
      object = object.parse();
      if (object == null)
        return null; 
      object = TypeUtils.castToLong(object);
    } 
    return (T)object;
  }
  
  public int getFastMatchToken() {
    return 2;
  }
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    paramObject2 = paramJSONSerializer.getWriter();
    if (paramObject1 == null) {
      if (paramObject2.isEnabled(SerializerFeature.WriteNullNumberAsZero)) {
        paramObject2.write('0');
      } else {
        paramObject2.writeNull();
      } 
      return;
    } 
    long l = ((Long)paramObject1).longValue();
    paramObject2.writeLong(l);
    if (paramJSONSerializer.isEnabled(SerializerFeature.WriteClassName) && l <= 2147483647L && l >= -2147483648L && paramType != Long.class)
      paramObject2.write('L'); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\LongCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */