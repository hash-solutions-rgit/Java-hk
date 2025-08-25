package com.huawei.hms.mlsdk.common.Provider;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.huawei.hms.api.HuaweiMobileServicesUtil;
import com.huawei.hms.mlsdk.common.internal.client.SmartLog;

public class MLInitializerProvider extends ContentProvider {
  private static final String a = "MLInitializerProvider";
  
  public int delete(Uri paramUri, String paramString, String[] paramArrayOfString) {
    return 0;
  }
  
  public String getType(Uri paramUri) {
    return null;
  }
  
  public Uri insert(Uri paramUri, ContentValues paramContentValues) {
    return null;
  }
  
  public boolean onCreate() {
    try {
      HuaweiMobileServicesUtil.setApplication((Application)getContext().getApplicationContext());
      SmartLog.e(a, "MLInitializerProvider Done");
    } finally {
      Exception exception = null;
    } 
  }
  
  public Cursor query(Uri paramUri, String[] paramArrayOfString1, String paramString1, String[] paramArrayOfString2, String paramString2) {
    return null;
  }
  
  public int update(Uri paramUri, ContentValues paramContentValues, String paramString, String[] paramArrayOfString) {
    return 0;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\Provider\MLInitializerProvider.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */