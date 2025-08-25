package com.alibaba.fastjson.util;

public class IdentityHashMap<K, V> {
  public static final int DEFAULT_TABLE_SIZE = 1024;
  
  private final Entry<K, V>[] buckets;
  
  private final int indexMask;
  
  public IdentityHashMap() {
    this(1024);
  }
  
  public IdentityHashMap(int paramInt) {
    this.indexMask = paramInt - 1;
    this.buckets = (Entry<K, V>[])new Entry[paramInt];
  }
  
  public final V get(K paramK) {
    int j = System.identityHashCode(paramK);
    int i = this.indexMask;
    for (Entry<K, V> entry = this.buckets[j & i]; entry != null; entry = entry.next) {
      if (paramK == entry.key)
        return entry.value; 
    } 
    return null;
  }
  
  public boolean put(K paramK, V paramV) {
    int j = System.identityHashCode(paramK);
    int i = this.indexMask & j;
    for (Entry<K, V> entry2 = this.buckets[i]; entry2 != null; entry2 = entry2.next) {
      if (paramK == entry2.key) {
        entry2.value = paramV;
        return true;
      } 
    } 
    Entry<K, V> entry1 = new Entry<K, V>(paramK, paramV, j, this.buckets[i]);
    this.buckets[i] = entry1;
    return false;
  }
  
  public int size() {
    byte b1 = 0;
    byte b2 = 0;
    while (true) {
      Entry<K, V>[] arrayOfEntry = this.buckets;
      if (b1 < arrayOfEntry.length) {
        for (Entry<K, V> entry = arrayOfEntry[b1]; entry != null; entry = entry.next)
          b2++; 
        b1++;
        continue;
      } 
      return b2;
    } 
  }
  
  protected static final class Entry<K, V> {
    public final int hashCode;
    
    public final K key;
    
    public final Entry<K, V> next;
    
    public V value;
    
    public Entry(K param1K, V param1V, int param1Int, Entry<K, V> param1Entry) {
      this.key = param1K;
      this.value = param1V;
      this.next = param1Entry;
      this.hashCode = param1Int;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjso\\util\IdentityHashMap.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */