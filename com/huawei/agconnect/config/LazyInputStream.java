package com.huawei.agconnect.config;

import android.content.Context;
import com.huawei.agconnect.config.impl.Utils;
import java.io.InputStream;

public abstract class LazyInputStream {
  private final Context mContext;
  
  private InputStream mInput;
  
  public LazyInputStream(Context paramContext) {
    this.mContext = paramContext;
  }
  
  public final void close() {
    Utils.closeQuietly(this.mInput);
  }
  
  public abstract InputStream get(Context paramContext);
  
  public InputStream loadInputStream() {
    if (this.mInput == null)
      this.mInput = get(this.mContext); 
    return this.mInput;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\config\LazyInputStream.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */