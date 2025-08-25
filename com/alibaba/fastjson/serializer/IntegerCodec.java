package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;

public class IntegerCodec implements ObjectSerializer, ObjectDeserializer {
  public static IntegerCodec instance = new IntegerCodec();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    Integer integer;
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.token() == 8) {
      jSONLexer.nextToken(16);
      return null;
    } 
    if (jSONLexer.token() == 2) {
      int i = jSONLexer.intValue();
      jSONLexer.nextToken(16);
      integer = Integer.valueOf(i);
    } else if (jSONLexer.token() == 3) {
      BigDecimal bigDecimal = jSONLexer.decimalValue();
      jSONLexer.nextToken(16);
      integer = Integer.valueOf(bigDecimal.intValue());
    } else {
      integer = TypeUtils.castToInt(integer.parse());
    } 
    return (T)integer;
  }
  
  public int getFastMatchToken() {
    return 2;
  }
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    paramObject2 = paramJSONSerializer.getWriter();
    paramObject1 = paramObject1;
    if (paramObject1 == null) {
      if (paramObject2.isEnabled(SerializerFeature.WriteNullNumberAsZero)) {
        paramObject2.write('0');
      } else {
        paramObject2.writeNull();
      } 
      return;
    } 
    paramObject2.writeInt(paramObject1.intValue());
    if (paramJSONSerializer.isEnabled(SerializerFeature.WriteClassName)) {
      Class<?> clazz = paramObject1.getClass();
      if (clazz == Byte.class) {
        paramObject2.write('B');
      } else if (clazz == Short.class) {
        paramObject2.write('S');
      } 
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\IntegerCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */