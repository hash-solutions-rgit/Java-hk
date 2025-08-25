package com.IAA360.ChengHao.BlueVersion.Activity;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothInterface;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.Device.Activity.DeviceControlActivity;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;
import com.IAA360.ChengHao.Device.Data.PasswordModel;
import java.nio.charset.StandardCharsets;

public class CheckPasswordActivity extends BaseActivity implements View.OnClickListener {
  private boolean backData;
  
  private boolean isConnect;
  
  private Button loginButton;
  
  private int loginState;
  
  private EditText passwordText;
  
  private ImageView rememberImageView;
  
  private void initializeAppearance() {
    findViewById(2131230867).setVisibility(8);
    this.passwordText = (EditText)findViewById(2131231133);
    this.loginButton = (Button)findViewById(2131230866);
    this.rememberImageView = (ImageView)findViewById(2131231155);
    this.loginButton.setOnClickListener(this);
    findViewById(2131231154).setOnClickListener(this);
  }
  
  private void initializeDataSource() {
    boolean bool = false;
    SharedPreferences sharedPreferences = getSharedPreferences("appData", 0);
    this.titleView.setTitleText(getIntent().getStringExtra("name"));
    this.passwordText.setText(sharedPreferences.getString("password", ""));
    ImageView imageView = this.rememberImageView;
    if (this.passwordText.getText().toString().length() > 0)
      bool = true; 
    imageView.setSelected(bool);
    this.bluetoothManager.setLoginData(new BluetoothInterface.LoginData() {
          final CheckPasswordActivity this$0;
          
          public void loginData(PasswordModel param1PasswordModel) {
            CheckPasswordActivity.this.dismissLoading();
            CheckPasswordActivity.this.loginButton.setEnabled(true);
            CheckPasswordActivity.access$102(CheckPasswordActivity.this, true);
            CheckPasswordActivity.access$202(CheckPasswordActivity.this, param1PasswordModel.loginState);
            if (CheckPasswordActivity.this.loginState == 0) {
              CheckPasswordActivity.this.bluetoothManager.writeData(CheckPasswordActivity.this.deviceInfo.getTime());
              if (CheckPasswordActivity.this.deviceInfo.blueVersion == 2.0D)
                (new Thread(new Runnable() {
                      final CheckPasswordActivity.null this$1;
                      
                      public void run() {
                        try {
                          Thread.sleep(100L);
                          BluetoothManager.getInstance().writeData(new byte[] { -125, 1 });
                        } catch (InterruptedException interruptedException) {
                          interruptedException.printStackTrace();
                        } 
                      }
                    })).start(); 
            } else if (CheckPasswordActivity.this.loginState == 3) {
              CheckPasswordActivity.this.sendLoginData(DeviceInfoModel.pairCode);
            } else {
              Toast.makeText((Context)CheckPasswordActivity.this, 2131624129, 1).show();
            } 
          }
        });
    this.bluetoothManager.setDeviceType(new BluetoothInterface.DeviceType() {
          final CheckPasswordActivity this$0;
          
          public void deviceType(byte[] param1ArrayOfbyte) {
            if (CheckPasswordActivity.this.loginState == 0) {
              String str;
              SharedPreferences.Editor editor = CheckPasswordActivity.this.getSharedPreferences("appData", 0).edit();
              if (CheckPasswordActivity.this.rememberImageView.isSelected()) {
                str = CheckPasswordActivity.this.passwordText.getText().toString();
              } else {
                str = "";
              } 
              editor.putString("password", str);
              editor.apply();
              Intent intent = new Intent((Context)CheckPasswordActivity.this, DeviceControlActivity.class);
              CheckPasswordActivity.this.startActivity(intent);
            } 
          }
        });
  }
  
  private void sendLoginData(String paramString) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(this.passwordText.getText().toString());
    stringBuilder.append(paramString);
    byte[] arrayOfByte2 = stringBuilder.toString().getBytes(StandardCharsets.UTF_8);
    byte[] arrayOfByte1 = new byte[arrayOfByte2.length + 1];
    arrayOfByte1[0] = -113;
    System.arraycopy(arrayOfByte2, 0, arrayOfByte1, 1, arrayOfByte2.length);
    this.bluetoothManager.writeData(arrayOfByte1);
    (new Thread(new Runnable() {
          final CheckPasswordActivity this$0;
          
          public void run() {
            try {
              Thread.sleep(500L);
              if (!CheckPasswordActivity.this.backData) {
                CheckPasswordActivity.access$102(CheckPasswordActivity.this, true);
                CheckPasswordActivity.this.sendLoginData(DeviceInfoModel.pairCode);
              } 
            } catch (InterruptedException interruptedException) {
              interruptedException.printStackTrace();
            } 
          }
        })).start();
  }
  
  public void bluetoothConnectSuccess() {
    this.isConnect = true;
    sendLoginData("");
  }
  
  public void onClick(View paramView) {
    if (paramView.getId() == 2131230866) {
      if (this.passwordText.getText().toString().length() == 4 && this.loginState != 1) {
        this.loginButton.setEnabled(false);
        this.backData = false;
        showLoading();
        if (!this.isConnect) {
          this.bluetoothManager.connectDevice((BluetoothDevice)getIntent().getParcelableExtra("device"));
        } else {
          sendLoginData("");
        } 
      } else {
        Toast.makeText((Context)this, 2131624129, 1).show();
      } 
    } else if (paramView.getId() == 2131231154) {
      ImageView imageView = this.rememberImageView;
      imageView.setSelected(imageView.isSelected() ^ true);
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427373);
    initializeAppearance();
    initializeDataSource();
  }
  
  protected void onPause() {
    super.onPause();
    this.bluetoothManager.setDeviceType(null);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\BlueVersion\Activity\CheckPasswordActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */