package com.alibaba.fastjson.parser.deserializer;

import java.lang.reflect.Type;

public interface ExtraTypeProvider extends ParseProcess {
  Type getExtraType(Object paramObject, String paramString);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\ExtraTypeProvider.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */