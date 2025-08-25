package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

public interface JSONSerializable {
  void write(JSONSerializer paramJSONSerializer, Object paramObject, Type paramType) throws IOException;
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\JSONSerializable.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */