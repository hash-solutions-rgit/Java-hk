package com.huawei.hianalytics.mn.no.b;

import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import com.huawei.hianalytics.mn.mn.no;

public class st {
  private static st mn = new st();
  
  private boolean no = false;
  
  private Context op = no.a();
  
  public static st mn() {
    return mn;
  }
  
  public boolean no() {
    if (!this.no) {
      boolean bool;
      if (this.op == null)
        return false; 
      if (Build.VERSION.SDK_INT >= 24) {
        UserManager userManager = (UserManager)this.op.getSystemService("user");
        if (userManager != null) {
          bool = userManager.isUserUnlocked();
        } else {
          this.no = false;
          return this.no;
        } 
      } else {
        bool = true;
      } 
      this.no = bool;
    } 
    return this.no;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\b\st.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */