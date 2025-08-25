package com.alibaba.fastjson.serializer;

public interface PropertyPreFilter extends SerializeFilter {
  boolean apply(JSONSerializer paramJSONSerializer, Object paramObject, String paramString);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\PropertyPreFilter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */