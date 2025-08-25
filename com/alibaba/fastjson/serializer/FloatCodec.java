package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;

public class FloatCodec implements ObjectSerializer, ObjectDeserializer {
  public static FloatCodec instance = new FloatCodec();
  
  public static <T> T deserialze(DefaultJSONParser paramDefaultJSONParser) {
    String str;
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.token() == 2) {
      str = jSONLexer.numberString();
      jSONLexer.nextToken(16);
      return (T)Float.valueOf(Float.parseFloat(str));
    } 
    if (jSONLexer.token() == 3) {
      float f = jSONLexer.floatValue();
      jSONLexer.nextToken(16);
      return (T)Float.valueOf(f);
    } 
    Object object = str.parse();
    return (T)((object == null) ? null : TypeUtils.castToFloat(object));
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
      if (paramJSONSerializer.isEnabled(SerializerFeature.WriteNullNumberAsZero)) {
        serializeWriter.write('0');
      } else {
        serializeWriter.writeNull();
      } 
      return;
    } 
    float f = ((Float)paramObject1).floatValue();
    if (Float.isNaN(f)) {
      serializeWriter.writeNull();
    } else if (Float.isInfinite(f)) {
      serializeWriter.writeNull();
    } else {
      paramObject2 = Float.toString(f);
      paramObject1 = paramObject2;
      if (paramObject2.endsWith(".0"))
        paramObject1 = paramObject2.substring(0, paramObject2.length() - 2); 
      serializeWriter.write((String)paramObject1);
      if (paramJSONSerializer.isEnabled(SerializerFeature.WriteClassName))
        serializeWriter.write('F'); 
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\FloatCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */