package com.huawei.hms.scankit.p;

import android.content.SharedPreferences;

public enum cx {
  a, b, c;
  
  private static final cx[] d;
  
  static {
    cx cx2 = new cx("ON", 0);
    a = cx2;
    cx cx3 = new cx("AUTO", 1);
    b = cx3;
    cx cx1 = new cx("OFF", 2);
    c = cx1;
    d = new cx[] { cx2, cx3, cx1 };
  }
  
  public static cx a(SharedPreferences paramSharedPreferences) {
    return a(paramSharedPreferences.getString("preferences_front_light_mode", c.toString()));
  }
  
  private static cx a(String paramString) {
    cx cx1;
    if (paramString == null) {
      cx1 = c;
    } else {
      cx1 = valueOf((String)cx1);
    } 
    return cx1;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cx.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */