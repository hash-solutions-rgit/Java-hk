package com.huawei.agconnect.core;

import android.content.Context;
import java.util.List;

public interface ServiceRegistrar {
  List<Service> getServices(Context paramContext);
  
  void initialize(Context paramContext);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\core\ServiceRegistrar.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */