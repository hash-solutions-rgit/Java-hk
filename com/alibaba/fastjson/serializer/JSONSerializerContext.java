package com.alibaba.fastjson.serializer;

public final class JSONSerializerContext {
  public static final int DEFAULT_TABLE_SIZE = 128;
  
  private final Entry[] buckets;
  
  private final int indexMask;
  
  public JSONSerializerContext() {
    this(128);
  }
  
  public JSONSerializerContext(int paramInt) {
    this.indexMask = paramInt - 1;
    this.buckets = new Entry[paramInt];
  }
  
  public final boolean put(Object paramObject) {
    int i = System.identityHashCode(paramObject);
    int j = this.indexMask & i;
    for (Entry entry = this.buckets[j]; entry != null; entry = entry.next) {
      if (paramObject == entry.object)
        return true; 
    } 
    paramObject = new Entry(paramObject, i, this.buckets[j]);
    this.buckets[j] = (Entry)paramObject;
    return false;
  }
  
  protected static final class Entry {
    public final int hashCode;
    
    public Entry next;
    
    public final Object object;
    
    public Entry(Object param1Object, int param1Int, Entry param1Entry) {
      this.object = param1Object;
      this.next = param1Entry;
      this.hashCode = param1Int;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\JSONSerializerContext.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */