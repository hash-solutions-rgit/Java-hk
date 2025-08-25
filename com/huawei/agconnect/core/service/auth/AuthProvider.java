package com.huawei.agconnect.core.service.auth;

import com.huawei.hmf.tasks.Task;

public interface AuthProvider {
  void addTokenListener(OnTokenListener paramOnTokenListener);
  
  Task<Token> getTokens();
  
  String getUid();
  
  void removeTokenListener(OnTokenListener paramOnTokenListener);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\core\service\auth\AuthProvider.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */