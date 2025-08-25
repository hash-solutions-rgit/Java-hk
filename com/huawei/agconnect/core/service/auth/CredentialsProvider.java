package com.huawei.agconnect.core.service.auth;

import com.huawei.hmf.tasks.Task;

public interface CredentialsProvider {
  Task<Token> getTokens();
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\core\service\auth\CredentialsProvider.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */