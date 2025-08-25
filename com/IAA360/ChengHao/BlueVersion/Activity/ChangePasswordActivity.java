package com.IAA360.ChengHao.BlueVersion.Activity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothInterface;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;
import java.nio.charset.StandardCharsets;

public class ChangePasswordActivity extends BaseActivity {
  private EditText confirmPasswordText;
  
  private EditText passwordText;
  
  private void initializeAppearance() {
    findViewById(2131231154).setVisibility(8);
    this.passwordText = (EditText)findViewById(2131231133);
    this.confirmPasswordText = (EditText)findViewById(2131230867);
    Button button = (Button)findViewById(2131230866);
    button.setText(2131623994);
    button.setOnClickListener(new View.OnClickListener() {
          final ChangePasswordActivity this$0;
          
          public void onClick(View param1View) {
            if (ChangePasswordActivity.this.passwordText.getText().toString().length() == 4) {
              if (ChangePasswordActivity.this.passwordText.getText().toString().equals(ChangePasswordActivity.this.confirmPasswordText.getText().toString())) {
                String str2 = ChangePasswordActivity.this.passwordText.getText().toString();
                String str1 = str2;
                if (ChangePasswordActivity.this.deviceInfo.blueVersion == 3.0D) {
                  StringBuilder stringBuilder = new StringBuilder();
                  stringBuilder.append(str2);
                  stringBuilder.append(DeviceInfoModel.pairCode);
                  str1 = stringBuilder.toString();
                } 
                byte[] arrayOfByte1 = str1.getBytes(StandardCharsets.UTF_8);
                byte[] arrayOfByte2 = new byte[arrayOfByte1.length + 1];
                int i = 0;
                arrayOfByte2[0] = 15;
                while (i < arrayOfByte1.length) {
                  int j = i + 1;
                  arrayOfByte2[j] = arrayOfByte1[i];
                  i = j;
                } 
                ChangePasswordActivity.this.bluetoothManager.writeData(arrayOfByte2);
              } else {
                Toast.makeText((Context)ChangePasswordActivity.this, 2131624118, 1).show();
              } 
            } else {
              Toast.makeText((Context)ChangePasswordActivity.this, 2131624114, 1).show();
            } 
          }
        });
  }
  
  private void initializeDataSource() {
    this.titleView.setTitleText(2131623988);
    this.passwordText.setHint(2131624114);
    this.bluetoothManager.setChangePassword(new BluetoothInterface.ChangePassword() {
          final ChangePasswordActivity this$0;
          
          public void changePassword(final byte[] bytes) {
            ChangePasswordActivity.this.passwordText.post(new Runnable() {
                  final ChangePasswordActivity.null this$1;
                  
                  final byte[] val$bytes;
                  
                  public void run() {
                    int i = bytes.length;
                    byte b = 1;
                    byte[] arrayOfByte = new byte[i - 1];
                    while (true) {
                      byte[] arrayOfByte1 = bytes;
                      if (b < arrayOfByte1.length) {
                        arrayOfByte[b - 1] = arrayOfByte1[b];
                        b++;
                        continue;
                      } 
                      if ((new String(arrayOfByte, StandardCharsets.UTF_8)).contains(ChangePasswordActivity.this.passwordText.getText().toString()))
                        ChangePasswordActivity.this.bluetoothManager.disconnect(); 
                      return;
                    } 
                  }
                });
          }
        });
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427373);
    initializeAppearance();
    initializeDataSource();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\BlueVersion\Activity\ChangePasswordActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */