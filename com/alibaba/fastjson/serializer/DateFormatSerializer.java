package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;

public class DateFormatSerializer implements ObjectSerializer {
  public static final DateFormatSerializer instance = new DateFormatSerializer();
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    paramObject2 = paramJSONSerializer.getWriter();
    if (paramObject1 == null) {
      paramObject2.writeNull();
      return;
    } 
    String str = ((SimpleDateFormat)paramObject1).toPattern();
    if (paramObject2.isEnabled(SerializerFeature.WriteClassName) && paramObject1.getClass() != paramType) {
      paramObject2.write('{');
      paramObject2.writeFieldName(JSON.DEFAULT_TYPE_KEY);
      paramJSONSerializer.write(paramObject1.getClass().getName());
      paramObject2.writeFieldValue(',', "val", str);
      paramObject2.write('}');
      return;
    } 
    paramObject2.writeString(str);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\DateFormatSerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */