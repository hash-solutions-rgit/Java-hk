package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public final class bf extends bg {
  private final bl[] a;
  
  public bf(Map<h, ?> paramMap) {
    Collection collection;
    if (paramMap == null) {
      paramMap = null;
    } else {
      collection = (Collection)paramMap.get(h.b);
    } 
    ArrayList<bb> arrayList = new ArrayList();
    if (collection != null) {
      if (collection.contains(f.h)) {
        arrayList.add(new bb());
      } else if (collection.contains(f.l)) {
        arrayList.add(new bh());
      } 
      if (collection.contains(f.g))
        arrayList.add(new bc()); 
      if (collection.contains(f.m))
        arrayList.add(new bm()); 
    } 
    if (arrayList.isEmpty()) {
      arrayList.add(new bb());
      arrayList.add(new bc());
      arrayList.add(new bm());
    } 
    this.a = arrayList.<bl>toArray(new bl[arrayList.size()]);
  }
  
  public z a(int paramInt, ai paramai, Map<h, ?> paramMap) throws e {
    int[] arrayOfInt = bl.a(paramai);
    bl[] arrayOfBl = this.a;
    int i = arrayOfBl.length;
    byte b = 0;
    while (b < i) {
      bl bl1 = arrayOfBl[b];
      try {
        boolean bool1;
        boolean bool2;
        Collection collection;
        z z = bl1.a(paramInt, paramai, arrayOfInt, paramMap);
        if (z.g() == f.h && z.d().charAt(0) == '0') {
          bool1 = true;
        } else {
          bool1 = false;
        } 
        if (paramMap == null) {
          bl1 = null;
        } else {
          collection = (Collection)paramMap.get(h.b);
        } 
        if (collection == null || collection.contains(f.l)) {
          bool2 = true;
        } else {
          bool2 = false;
        } 
        return (bool1 && bool2) ? new z(z.d().substring(1), z.e(), z.f(), f.l) : z;
      } catch (e e) {
        b++;
      } 
    } 
    throw e.a();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bf.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */