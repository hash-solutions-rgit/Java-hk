package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;

public class BigDecimalCodec implements ObjectSerializer, ObjectDeserializer {
  public static final BigDecimalCodec instance = new BigDecimalCodec();
  
  public static <T> T deserialze(DefaultJSONParser paramDefaultJSONParser) {
    BigDecimal bigDecimal;
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.token() == 2) {
      long l = jSONLexer.longValue();
      jSONLexer.nextToken(16);
      return (T)new BigDecimal(l);
    } 
    if (jSONLexer.token() == 3) {
      bigDecimal = jSONLexer.decimalValue();
      jSONLexer.nextToken(16);
      return (T)bigDecimal;
    } 
    Object object = bigDecimal.parse();
    return (T)((object == null) ? null : TypeUtils.castToBigDecimal(object));
  }
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    return deserialze(paramDefaultJSONParser);
  }
  
  public int getFastMatchToken() {
    return 2;
  }
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    SerializeWriter serializeWriter = paramJSONSerializer.getWriter();
    if (paramObject1 == null) {
      if (serializeWriter.isEnabled(SerializerFeature.WriteNullNumberAsZero)) {
        serializeWriter.write('0');
      } else {
        serializeWriter.writeNull();
      } 
      return;
    } 
    paramObject1 = paramObject1;
    serializeWriter.write(paramObject1.toString());
    if (serializeWriter.isEnabled(SerializerFeature.WriteClassName) && paramType != BigDecimal.class && paramObject1.scale() == 0)
      serializeWriter.write('.'); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\BigDecimalCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */