package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.a;

public class cz {
  public static boolean a = true;
  
  public static boolean b = true;
  
  public static boolean c = false;
  
  public static boolean d = false;
  
  public static float e = -1.0F;
  
  public static int f = 0;
  
  public static boolean g = false;
  
  public static boolean h = false;
  
  static {
    a.b("BUILDING FLAG", "use lite sdk");
  }
  
  public static void a() {
    d = false;
    e = -1.0F;
    f = 0;
    g = false;
    h = false;
  }
  
  public static void a(int paramInt) {
    if (paramInt % 2 == 1)
      g = true; 
    if (paramInt % 3 == 2)
      h = true; 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cz.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */