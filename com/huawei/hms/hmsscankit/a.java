package com.huawei.hms.hmsscankit;

import android.graphics.Point;
import android.util.SparseArray;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.p.aa;
import com.huawei.hms.scankit.p.dt;
import com.huawei.hms.scankit.p.f;
import com.huawei.hms.scankit.p.z;
import com.huawei.hms.scankit.util.b;

public class a {
  private static final SparseArray<f> a;
  
  private static boolean b = false;
  
  static {
    sparseArray.put(4096, f.a);
    sparseArray.put(8, f.b);
    sparseArray.put(2, f.c);
    sparseArray.put(4, f.d);
    sparseArray.put(1, f.e);
    sparseArray.put(16, f.f);
    sparseArray.put(64, f.g);
    sparseArray.put(32, f.h);
    sparseArray.put(128, f.i);
    sparseArray.put(2048, f.j);
    sparseArray.put(256, f.k);
    sparseArray.put(512, f.l);
    sparseArray.put(1024, f.m);
  }
  
  public static int a(int paramInt) {
    int i = paramInt;
    if (b)
      i = b.b(paramInt); 
    return i;
  }
  
  public static void a() {
    com.huawei.hms.scankit.util.a.b("Compatibility", "use 3.0.3 hms");
    b = true;
  }
  
  public static void a(HmsScan[] paramArrayOfHmsScan) {
    if (b && paramArrayOfHmsScan != null && paramArrayOfHmsScan.length > 0) {
      HmsScan hmsScan = paramArrayOfHmsScan[0];
      if (hmsScan != null)
        paramArrayOfHmsScan[0] = dt.c(new z(hmsScan.getOriginalValue(), hmsScan.getOriginValueByte(), a(hmsScan.getCornerPoints()), b(hmsScan.getScanType()))); 
    } 
  }
  
  private static aa[] a(Point[] paramArrayOfPoint) {
    byte b = 0;
    if (paramArrayOfPoint == null || paramArrayOfPoint.length <= 0)
      return new aa[0]; 
    aa[] arrayOfAa = new aa[paramArrayOfPoint.length];
    while (b < paramArrayOfPoint.length) {
      if (paramArrayOfPoint[b] != null)
        arrayOfAa[b] = new aa((paramArrayOfPoint[b]).x, (paramArrayOfPoint[b]).y); 
      b++;
    } 
    return arrayOfAa;
  }
  
  private static f b(int paramInt) {
    return (f)a.get(paramInt);
  }
  
  static {
    SparseArray<f> sparseArray = new SparseArray();
    a = sparseArray;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\a.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */