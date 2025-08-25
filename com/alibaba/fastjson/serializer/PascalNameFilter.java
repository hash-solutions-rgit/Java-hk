package com.alibaba.fastjson.serializer;

public class PascalNameFilter implements NameFilter {
  public String process(Object paramObject1, String paramString, Object paramObject2) {
    paramObject1 = paramString;
    if (paramString != null)
      if (paramString.length() == 0) {
        paramObject1 = paramString;
      } else {
        paramObject1 = paramString.toCharArray();
        paramObject1[0] = Character.toUpperCase(paramObject1[0]);
        paramObject1 = new String((char[])paramObject1);
      }  
    return (String)paramObject1;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\PascalNameFilter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */