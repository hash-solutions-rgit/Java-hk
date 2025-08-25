package com.huawei.hms.scankit.p;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;

public final class z {
  private final String a;
  
  private final byte[] b;
  
  private final int c;
  
  private aa[] d;
  
  private final f e;
  
  private final long f;
  
  private boolean g = false;
  
  private final boolean h;
  
  private final float i;
  
  private int j;
  
  private List<Rect> k;
  
  public z(float paramFloat) {
    this.i = paramFloat;
    this.a = null;
    this.b = new byte[0];
    this.c = 0;
    this.d = new aa[0];
    this.e = f.o;
    this.f = 0L;
    this.h = false;
    this.j = 0;
    this.k = new ArrayList<Rect>();
  }
  
  public z(String paramString, byte[] paramArrayOfbyte, int paramInt, aa[] paramArrayOfaa, f paramf, long paramLong) {
    this.a = paramString;
    this.b = paramArrayOfbyte;
    this.c = paramInt;
    this.d = paramArrayOfaa;
    this.e = paramf;
    this.f = paramLong;
    this.i = 1.0F;
    this.h = false;
  }
  
  public z(String paramString, byte[] paramArrayOfbyte, aa[] paramArrayOfaa, f paramf) {
    this(paramString, paramArrayOfbyte, paramArrayOfaa, paramf, System.currentTimeMillis());
  }
  
  public z(String paramString, byte[] paramArrayOfbyte, aa[] paramArrayOfaa, f paramf, long paramLong) {
    this(paramString, paramArrayOfbyte, i, paramArrayOfaa, paramf, paramLong);
  }
  
  public float a() {
    return this.i;
  }
  
  public void a(float paramFloat) {
    if (paramFloat < 50.0F) {
      this.j = 2;
    } else if (paramFloat < 90.0F) {
      this.j = 1;
    } else if (paramFloat < 140.0F) {
      this.j = 0;
    } else if (paramFloat < 190.0F) {
      this.j = -1;
    } else if (paramFloat <= 255.0F) {
      this.j = -2;
    } 
  }
  
  public void a(List<au> paramList) {
    for (au au : paramList) {
      int j = (int)au.a();
      int i = (int)au.b();
      int k = (int)au.c();
      int m = (int)au.d();
      this.k.add(new Rect(j, i, k + j, m + i));
    } 
  }
  
  public void a(boolean paramBoolean) {
    this.g = paramBoolean;
  }
  
  public void a(aa[] paramArrayOfaa) {
    aa[] arrayOfAa = this.d;
    if (arrayOfAa == null) {
      this.d = paramArrayOfaa;
    } else if (paramArrayOfaa != null && paramArrayOfaa.length > 0) {
      aa[] arrayOfAa1 = new aa[arrayOfAa.length + paramArrayOfaa.length];
      System.arraycopy(arrayOfAa, 0, arrayOfAa1, 0, arrayOfAa.length);
      System.arraycopy(paramArrayOfaa, 0, arrayOfAa1, arrayOfAa.length, paramArrayOfaa.length);
      this.d = arrayOfAa1;
    } 
  }
  
  public int b() {
    return this.j;
  }
  
  public void b(aa[] paramArrayOfaa) {
    this.d = paramArrayOfaa;
  }
  
  public List<Rect> c() {
    return this.k;
  }
  
  public String d() {
    return this.a;
  }
  
  public byte[] e() {
    return this.b;
  }
  
  public aa[] f() {
    return this.d;
  }
  
  public f g() {
    return this.e;
  }
  
  public void h() {
    this.d = new aa[0];
  }
  
  public String toString() {
    return this.a;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\z.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */