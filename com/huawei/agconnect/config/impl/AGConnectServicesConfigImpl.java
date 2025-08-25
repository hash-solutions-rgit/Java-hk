package com.huawei.agconnect.config.impl;

import android.content.Context;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.LazyInputStream;
import java.io.InputStream;
import java.util.Objects;

public class AGConnectServicesConfigImpl extends AGConnectServicesConfig {
  private static final char PATH_SEPARATOR = '/';
  
  private volatile ConfigReader mConfigReader;
  
  private final Object mConfigReaderLock = new Object();
  
  private final Context mContext;
  
  private LazyInputStream mLazyInput;
  
  public AGConnectServicesConfigImpl(Context paramContext) {
    this.mContext = paramContext;
  }
  
  private static String fixPath(String paramString) {
    int i = paramString.length();
    byte b2 = 0;
    byte b1 = 0;
    if (i > 0)
      while (true) {
        b2 = b1;
        if (paramString.charAt(b1) == '/') {
          b1++;
          continue;
        } 
        break;
      }  
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append('/');
    stringBuilder.append(paramString.substring(b2));
    return stringBuilder.toString();
  }
  
  private static LazyInputStream newLazyInputStream(Context paramContext, final InputStream input) {
    return new LazyInputStream(paramContext) {
        final InputStream val$input;
        
        public InputStream get(Context param1Context) {
          return input;
        }
      };
  }
  
  public boolean getBoolean(String paramString) {
    return getBoolean(paramString, false);
  }
  
  public boolean getBoolean(String paramString, boolean paramBoolean) {
    return Boolean.parseBoolean(getString(paramString, String.valueOf(paramBoolean)));
  }
  
  public int getInt(String paramString) {
    return getInt(paramString, 0);
  }
  
  public int getInt(String paramString, int paramInt) {
    try {
      return Integer.parseInt(getString(paramString, String.valueOf(paramInt)));
    } catch (NumberFormatException numberFormatException) {
      return paramInt;
    } 
  }
  
  public String getString(String paramString) {
    return getString(paramString, null);
  }
  
  public String getString(String paramString1, String paramString2) {
    Objects.requireNonNull(paramString1, "path must not be null.");
    if (this.mConfigReader == null)
      synchronized (this.mConfigReaderLock) {
        if (this.mConfigReader == null) {
          LazyInputStream lazyInputStream = this.mLazyInput;
          if (lazyInputStream != null) {
            InputStream inputStream = lazyInputStream.loadInputStream();
            InputStreamReader inputStreamReader = new InputStreamReader();
            this(inputStream);
            this.mConfigReader = inputStreamReader;
            this.mLazyInput.close();
            this.mLazyInput = null;
          } else {
            SecurityResourcesReader securityResourcesReader = new SecurityResourcesReader();
            this(this.mContext);
            this.mConfigReader = securityResourcesReader;
          } 
        } 
      }  
    paramString1 = fixPath(paramString1);
    return this.mConfigReader.getString(paramString1, paramString2);
  }
  
  public void overlayWith(LazyInputStream paramLazyInputStream) {
    this.mLazyInput = paramLazyInputStream;
  }
  
  public void overlayWith(InputStream paramInputStream) {
    overlayWith(newLazyInputStream(this.mContext, paramInputStream));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\config\impl\AGConnectServicesConfigImpl.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */