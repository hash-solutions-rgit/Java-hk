package com.huawei.hms.scankit;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;

public class ProviderRemoteView extends LinearLayout {
  public ProviderRemoteView(Context paramContext, boolean paramBoolean) {
    super(paramContext);
    a(paramBoolean);
  }
  
  private void a(boolean paramBoolean) {
    if (paramBoolean) {
      LayoutInflater.from(getContext()).inflate(R.layout.scankit_zxl_capture_customed, (ViewGroup)this);
    } else {
      LayoutInflater.from(getContext()).inflate(R.layout.scankit_zxl_capture, (ViewGroup)this);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\ProviderRemoteView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */