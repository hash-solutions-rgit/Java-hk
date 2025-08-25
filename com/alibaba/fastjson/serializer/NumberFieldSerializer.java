package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.util.FieldInfo;

final class NumberFieldSerializer extends FieldSerializer {
  public NumberFieldSerializer(FieldInfo paramFieldInfo) {
    super(paramFieldInfo);
  }
  
  public void writeProperty(JSONSerializer paramJSONSerializer, Object paramObject) throws Exception {
    writePrefix(paramJSONSerializer);
    writeValue(paramJSONSerializer, paramObject);
  }
  
  public void writeValue(JSONSerializer paramJSONSerializer, Object paramObject) throws Exception {
    SerializeWriter serializeWriter = paramJSONSerializer.getWriter();
    if (paramObject == null) {
      if (serializeWriter.isEnabled(SerializerFeature.WriteNullNumberAsZero)) {
        serializeWriter.write('0');
      } else {
        serializeWriter.writeNull();
      } 
      return;
    } 
    serializeWriter.append(paramObject.toString());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\NumberFieldSerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */