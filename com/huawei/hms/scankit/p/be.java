package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public final class be extends bg {
  private static final bg[] a = new bg[0];
  
  private final bg[] b;
  
  public be(Map<h, ?> paramMap) {
    Collection collection;
    if (paramMap == null) {
      collection = null;
    } else {
      collection = (Collection)paramMap.get(h.b);
    } 
    ArrayList<bf> arrayList = new ArrayList();
    if (collection != null) {
      if (collection.contains(f.h) || collection.contains(f.l) || collection.contains(f.g) || collection.contains(f.m))
        arrayList.add(new bf(paramMap)); 
      if (collection.contains(f.c))
        arrayList.add(new az(false)); 
      if (collection.contains(f.d))
        arrayList.add(new ba()); 
      if (collection.contains(f.e))
        arrayList.add(new ay()); 
      if (collection.contains(f.i))
        arrayList.add(new bd()); 
      if (collection.contains(f.b))
        arrayList.add(new ax()); 
    } 
    if (arrayList.isEmpty()) {
      arrayList.add(new bf(paramMap));
      arrayList.add(new az());
      arrayList.add(new ax());
      arrayList.add(new ba());
      arrayList.add(new ay());
      arrayList.add(new bd());
    } 
    this.b = arrayList.<bg>toArray(a);
  }
  
  public z a(int paramInt, ai paramai, Map<h, ?> paramMap) throws e {
    bg[] arrayOfBg = this.b;
    int i = arrayOfBg.length;
    byte b = 0;
    while (b < i) {
      bg bg1 = arrayOfBg[b];
      try {
        return bg1.a(paramInt, paramai, paramMap);
      } catch (e e) {
        b++;
      } 
    } 
    throw e.a();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\be.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */