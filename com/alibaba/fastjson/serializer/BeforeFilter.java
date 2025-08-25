package com.alibaba.fastjson.serializer;

public abstract class BeforeFilter implements SerializeFilter {
  private static final Character COMMA;
  
  private static final ThreadLocal<Character> seperatorLocal;
  
  private static final ThreadLocal<JSONSerializer> serializerLocal = new ThreadLocal<JSONSerializer>();
  
  static {
    seperatorLocal = new ThreadLocal<Character>();
    COMMA = Character.valueOf(',');
  }
  
  final char writeBefore(JSONSerializer paramJSONSerializer, Object paramObject, char paramChar) {
    ThreadLocal<JSONSerializer> threadLocal1 = serializerLocal;
    threadLocal1.set(paramJSONSerializer);
    ThreadLocal<Character> threadLocal = seperatorLocal;
    threadLocal.set(Character.valueOf(paramChar));
    writeBefore(paramObject);
    threadLocal1.set(null);
    return ((Character)threadLocal.get()).charValue();
  }
  
  public abstract void writeBefore(Object paramObject);
  
  protected final void writeKeyValue(String paramString, Object paramObject) {
    JSONSerializer jSONSerializer = serializerLocal.get();
    ThreadLocal<Character> threadLocal = seperatorLocal;
    char c = ((Character)threadLocal.get()).charValue();
    jSONSerializer.writeKeyValue(c, paramString, paramObject);
    if (c != ',')
      threadLocal.set(COMMA); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\BeforeFilter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */