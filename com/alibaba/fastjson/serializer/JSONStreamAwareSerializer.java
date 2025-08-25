package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONStreamAware;
import java.io.IOException;
import java.lang.reflect.Type;

public class JSONStreamAwareSerializer implements ObjectSerializer {
  public static JSONStreamAwareSerializer instance = new JSONStreamAwareSerializer();
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    SerializeWriter serializeWriter = paramJSONSerializer.getWriter();
    ((JSONStreamAware)paramObject1).writeJSONString(serializeWriter);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\JSONStreamAwareSerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */