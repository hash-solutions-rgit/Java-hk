package com.huawei.hms.scankit.p;

import java.util.List;

public class ae {
  public static float a(aa[] paramArrayOfaa1, aa[] paramArrayOfaa2) {
    int i = paramArrayOfaa1.length;
    boolean bool = false;
    float f9 = Float.MAX_VALUE;
    float f10 = Float.MIN_VALUE;
    byte b = 0;
    float f3 = Float.MAX_VALUE;
    float f1 = Float.MAX_VALUE;
    float f4 = Float.MIN_VALUE;
    float f2 = Float.MIN_VALUE;
    while (b < i) {
      aa aa1 = paramArrayOfaa1[b];
      float f13 = f4;
      if (aa1.a() > f4)
        f13 = aa1.a(); 
      float f14 = f3;
      if (aa1.a() < f3)
        f14 = aa1.a(); 
      float f15 = f2;
      if (aa1.b() > f2)
        f15 = aa1.b(); 
      float f16 = f1;
      if (aa1.b() < f1)
        f16 = aa1.b(); 
      b++;
      f4 = f13;
      f3 = f14;
      f2 = f15;
      f1 = f16;
    } 
    i = paramArrayOfaa2.length;
    float f6 = Float.MAX_VALUE;
    float f5 = Float.MIN_VALUE;
    float f8 = f10;
    float f7 = f9;
    b = bool;
    while (b < i) {
      aa aa1 = paramArrayOfaa2[b];
      f9 = f8;
      if (aa1.a() > f8)
        f9 = aa1.a(); 
      f8 = f7;
      if (aa1.a() < f7)
        f8 = aa1.a(); 
      f10 = f5;
      if (aa1.b() > f5)
        f10 = aa1.b(); 
      f5 = f6;
      if (aa1.b() < f6)
        f5 = aa1.b(); 
      b++;
      f6 = f5;
      f7 = f8;
      f8 = f9;
      f5 = f10;
    } 
    if (f8 < f4) {
      f9 = f8;
    } else {
      f9 = f4;
    } 
    if (f7 > f3) {
      f10 = f7;
    } else {
      f10 = f3;
    } 
    float f11 = f9 - f10;
    if (f5 < f2) {
      f9 = f5;
    } else {
      f9 = f2;
    } 
    if (f6 > f1) {
      f10 = f6;
    } else {
      f10 = f1;
    } 
    float f12 = f9 - f10;
    f9 = f11;
    if (f11 < 0.0F)
      f9 = 0.0F; 
    f10 = f12;
    if (f12 < 0.0F)
      f10 = 0.0F; 
    f9 *= f10;
    return f9 / ((f4 - f3) * (f2 - f1) + (f8 - f7) * (f5 - f6) - f9);
  }
  
  public static List<z> a(List<z> paramList) {
    for (byte b = 0; b < paramList.size() - 1; b++) {
      for (int i = paramList.size() - 1; i > b; i--) {
        z z1 = paramList.get(b);
        z z2 = paramList.get(i);
        if (z1.d().equals(z2.d()) && a(z1.f(), z2.f()) > 0.5D)
          paramList.remove(i); 
      } 
    } 
    return paramList;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ae.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */