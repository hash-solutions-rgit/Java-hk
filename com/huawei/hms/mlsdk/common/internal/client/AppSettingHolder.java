package com.huawei.hms.mlsdk.common.internal.client;

import java.util.Arrays;
import java.util.Objects;

public final class AppSettingHolder<T> {
  private final String persistenceKey;
  
  private final T setting;
  
  private AppSettingHolder(String paramString, T paramT) {
    Objects.requireNonNull(paramString, "Null PersistentKey");
    Objects.requireNonNull(paramT, "Null setting");
    this.persistenceKey = paramString;
    this.setting = paramT;
  }
  
  public static <T> AppSettingHolder<T> create(String paramString, T paramT) {
    return new AppSettingHolder<T>(paramString, paramT);
  }
  
  public final boolean equals(Object paramObject) {
    if (paramObject == this)
      return true; 
    if (paramObject instanceof AppSettingHolder) {
      paramObject = paramObject;
      if (this.persistenceKey.equals(((AppSettingHolder)paramObject).persistenceKey) && this.setting.equals(((AppSettingHolder)paramObject).setting))
        return true; 
    } 
    return false;
  }
  
  public final int hashCode() {
    return Arrays.hashCode(new Object[] { this.persistenceKey, this.setting });
  }
  
  public final String toString() {
    String str1 = this.persistenceKey;
    String str2 = String.valueOf(this.setting);
    StringBuilder stringBuilder = new StringBuilder(String.valueOf(str1).length() + 97 + String.valueOf(str2).length());
    stringBuilder.append("MlModelDriverInstanceKey{persistentKey=");
    stringBuilder.append(str1);
    stringBuilder.append(", setting=");
    stringBuilder.append(this.setting);
    stringBuilder.append("}");
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\internal\client\AppSettingHolder.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */