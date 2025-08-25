package com.IAA360.ChengHao.WifiVersion.Activity.Device;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.Other.Permissions;

public class AddWayActivity extends BaseActivity {
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427359);
    this.titleView.setTitleText(2131623967);
    findViewById(2131231170).setOnClickListener(new View.OnClickListener() {
          final AddWayActivity this$0;
          
          public void onClick(View param1View) {
            if (Permissions.requestCameraPermissions((Context)AddWayActivity.this, 200))
              AddWayActivity.this.startActivity(new Intent((Context)AddWayActivity.this, ScanActivity.class)); 
          }
        });
    findViewById(2131231192).setOnClickListener(new View.OnClickListener() {
          final AddWayActivity this$0;
          
          public void onClick(View param1View) {
            AddWayActivity.this.startActivity(new Intent((Context)AddWayActivity.this, SIMDeviceActivity.class));
          }
        });
  }
  
  public void onRequestPermissionsResult(int paramInt, String[] paramArrayOfString, int[] paramArrayOfint) {
    super.onRequestPermissionsResult(paramInt, paramArrayOfString, paramArrayOfint);
    if (paramInt == 200 && paramArrayOfint[0] == 0 && Permissions.requestCameraPermissions((Context)this, 200))
      startActivity(new Intent((Context)this, ScanActivity.class)); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Device\AddWayActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */