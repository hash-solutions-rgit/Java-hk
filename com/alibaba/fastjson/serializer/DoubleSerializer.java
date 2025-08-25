package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DecimalFormat;

public class DoubleSerializer implements ObjectSerializer {
  public static final DoubleSerializer instance = new DoubleSerializer();
  
  private DecimalFormat decimalFormat = null;
  
  public DoubleSerializer() {}
  
  public DoubleSerializer(String paramString) {
    this(new DecimalFormat(paramString));
  }
  
  public DoubleSerializer(DecimalFormat paramDecimalFormat) {
    this.decimalFormat = paramDecimalFormat;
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
    double d = ((Double)paramObject1).doubleValue();
    if (Double.isNaN(d)) {
      serializeWriter.writeNull();
    } else if (Double.isInfinite(d)) {
      serializeWriter.writeNull();
    } else {
      paramObject1 = this.decimalFormat;
      if (paramObject1 == null) {
        paramObject2 = Double.toString(d);
        paramObject1 = paramObject2;
        if (paramObject2.endsWith(".0"))
          paramObject1 = paramObject2.substring(0, paramObject2.length() - 2); 
      } else {
        paramObject1 = paramObject1.format(d);
      } 
      serializeWriter.append((CharSequence)paramObject1);
      if (paramJSONSerializer.isEnabled(SerializerFeature.WriteClassName))
        serializeWriter.write('D'); 
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\DoubleSerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */