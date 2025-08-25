package com.huawei.hms.feature.dynamic;

import android.os.Bundle;
import com.huawei.hms.common.util.Logger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public final class c {
  private static final String b = "c";
  
  private static final c c = new c();
  
  public Set<String> a;
  
  public static c a() {
    return c;
  }
  
  public final void a(Bundle paramBundle) {
    ArrayList<? extends String> arrayList = paramBundle.getStringArrayList("installed_module_name");
    if (arrayList == null || arrayList.isEmpty()) {
      Logger.w(b, "Get installed module name failed.");
      this.a = new HashSet<String>();
      return;
    } 
    Logger.i(b, "Installed module name:".concat(String.valueOf(arrayList)));
    this.a = new HashSet<String>(arrayList);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\feature\dynamic\c.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */