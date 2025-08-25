package com.huawei.hianalytics.mn.no.qr;

import android.util.Log;
import com.huawei.hianalytics.mn.st.mn;

public class no {
  private boolean mn = false;
  
  private int no = 4;
  
  private static String mn() {
    StringBuilder stringBuilder = new StringBuilder("HiAnalyticsSDK_2.2.0.304");
    stringBuilder.append(mn.mn());
    return stringBuilder.toString();
  }
  
  public void mn(int paramInt) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append('\n');
    stringBuilder.append("=======================================\n ");
    stringBuilder.append(mn());
    stringBuilder.append("\n=======================================");
    Log.i("HiAnalyticsSDK", stringBuilder.toString());
    this.no = paramInt;
    this.mn = true;
  }
  
  public void mn(int paramInt, String paramString1, String paramString2) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(paramString1);
    stringBuilder.append("=> ");
    stringBuilder.append(paramString2);
    no(paramInt, "HiAnalyticsSDK", stringBuilder.toString());
  }
  
  public void no(int paramInt, String paramString1, String paramString2) {
    if (paramInt != 3) {
      if (paramInt != 4) {
        if (paramInt != 5) {
          if (paramInt != 6) {
            Log.i(paramString1, paramString2);
            return;
          } 
          Log.e(paramString1, paramString2);
          return;
        } 
        Log.w(paramString1, paramString2);
        return;
      } 
      Log.i(paramString1, paramString2);
      return;
    } 
    Log.d(paramString1, paramString2);
  }
  
  public boolean no(int paramInt) {
    return (this.mn && paramInt >= this.no);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\qr\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */