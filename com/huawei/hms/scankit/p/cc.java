package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Map;

public final class cc implements w {
  private static final z[] a = new z[0];
  
  private static int a(aa paramaa1, aa paramaa2) {
    return (paramaa1 == null || paramaa2 == null) ? 0 : (int)Math.abs(paramaa1.a() - paramaa2.a());
  }
  
  private static int a(aa[] paramArrayOfaa) {
    return Math.max(Math.max(a(paramArrayOfaa[0], paramArrayOfaa[4]), a(paramArrayOfaa[6], paramArrayOfaa[2]) * 17 / 18), Math.max(a(paramArrayOfaa[1], paramArrayOfaa[5]), a(paramArrayOfaa[7], paramArrayOfaa[3]) * 17 / 18));
  }
  
  private static z[] a(ah paramah, Map<h, ?> paramMap, boolean paramBoolean) throws e {
    ArrayList<z> arrayList = new ArrayList();
    cb cb = bv.a(paramah, paramMap, paramBoolean);
    for (aa[] arrayOfAa : cb.b()) {
      i i = ce.a(cb.a(), arrayOfAa[4], arrayOfAa[5], arrayOfAa[6], arrayOfAa[7], b(arrayOfAa), a(arrayOfAa), paramMap);
      if (bv.a())
        for (byte b = 0; b < arrayOfAa.length; b++) {
          if (arrayOfAa[b] != null)
            arrayOfAa[b] = new aa((paramah.a() - 1) - arrayOfAa[b].a(), (paramah.b() - 1) - arrayOfAa[b].b()); 
        }  
      if (arrayOfAa.length == 8) {
        if (arrayOfAa[0] == null && arrayOfAa[1] == null && arrayOfAa[4] == null && arrayOfAa[5] == null) {
          arrayOfAa[0] = arrayOfAa[6];
          arrayOfAa[1] = arrayOfAa[7];
          arrayOfAa[4] = arrayOfAa[2];
          arrayOfAa[5] = arrayOfAa[3];
        } else if (arrayOfAa[2] == null && arrayOfAa[3] == null && arrayOfAa[6] == null && arrayOfAa[7] == null) {
          arrayOfAa[2] = arrayOfAa[4];
          arrayOfAa[3] = arrayOfAa[5];
          arrayOfAa[6] = arrayOfAa[0];
          arrayOfAa[7] = arrayOfAa[1];
        } 
        arrayList.add(new z(i.c(), i.a(), arrayOfAa, f.j));
        continue;
      } 
      throw e.a("pdf417 points size incorrect!");
    } 
    return arrayList.<z>toArray(a);
  }
  
  private static int b(aa paramaa1, aa paramaa2) {
    return (paramaa1 == null || paramaa2 == null) ? Integer.MAX_VALUE : (int)Math.abs(paramaa1.a() - paramaa2.a());
  }
  
  private static int b(aa[] paramArrayOfaa) {
    return Math.min(Math.min(b(paramArrayOfaa[0], paramArrayOfaa[4]), b(paramArrayOfaa[6], paramArrayOfaa[2]) * 17 / 18), Math.min(b(paramArrayOfaa[1], paramArrayOfaa[5]), b(paramArrayOfaa[7], paramArrayOfaa[3]) * 17 / 18));
  }
  
  public z a(ah paramah, Map<h, ?> paramMap) throws e {
    z[] arrayOfZ = a(paramah, paramMap, false);
    if (arrayOfZ.length != 0 && arrayOfZ[0] != null)
      return arrayOfZ[0]; 
    throw e.a();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cc.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */