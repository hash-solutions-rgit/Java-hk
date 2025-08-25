package com.huawei.hms.scankit.p;

import android.os.Bundle;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.scankit.util.a;
import java.util.LinkedHashMap;

public final class de extends db {
  public de() {
    super(null, DynamicModuleInitializer.getContext());
  }
  
  public void a(Bundle paramBundle) {
    if (paramBundle != null && a())
      try {
        if (paramBundle.containsKey("scanType") && paramBundle.get("scanType") instanceof Integer)
          paramBundle.putString("scanType", a(paramBundle.getInt("scanType"))); 
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>() {
            final de a;
          };
        super(this);
        for (String str : paramBundle.keySet())
          linkedHashMap.put(str, String.valueOf(paramBundle.get(str))); 
        dg.a().a("60002", linkedHashMap);
      } catch (RuntimeException runtimeException) {
        a.d("HaLog60002", "RuntimeException");
      } catch (Exception exception) {
        a.d("HaLog60002", "Exception");
      }  
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\de.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */