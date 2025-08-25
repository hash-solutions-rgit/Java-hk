package com.alibaba.fastjson.serializer;

public interface PropertyFilter extends SerializeFilter {
  boolean apply(Object paramObject1, String paramString, Object paramObject2);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\PropertyFilter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */