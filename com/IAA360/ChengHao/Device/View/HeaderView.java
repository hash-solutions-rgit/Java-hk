package com.IAA360.ChengHao.Device.View;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothInterface;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.Device.Data.BtDataModel;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;
import com.IAA360.ChengHao.Device.Data.WifiDataModel;
import com.IAA360.ChengHao.Other.Global;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class HeaderView extends LinearLayout {
  private final Context context;
  
  private final DeviceInfoModel deviceInfoModel;
  
  private EditText locationText;
  
  private EditText nameText;
  
  public OilView oilView;
  
  public TotalControlView totalControlView;
  
  public HeaderView(Context paramContext) {
    super(paramContext);
    this.context = paramContext;
    LayoutInflater.from(paramContext).inflate(2131427500, (ViewGroup)this);
    this.deviceInfoModel = DeviceInfoModel.getInstance();
    initializeAppearance();
    initializeDataSource();
  }
  
  private void initializeAppearance() {
    LinearLayout linearLayout2 = (LinearLayout)findViewById(2131231319);
    LinearLayout linearLayout1 = (LinearLayout)findViewById(2131231119);
    this.nameText = (EditText)findViewById(2131230927);
    this.locationText = (EditText)findViewById(2131230926);
    this.oilView = new OilView(this.context, (View)linearLayout1);
    this.totalControlView = new TotalControlView(this.context, linearLayout2);
    if (this.deviceInfoModel.manyAroma) {
      linearLayout1.setVisibility(8);
    } else {
      if (this.deviceInfoModel.oil || (this.deviceInfoModel.battery && this.deviceInfoModel.roundBattery)) {
        linearLayout2.setVisibility(8);
        this.totalControlView = this.oilView.totalControlView;
        return;
      } 
      linearLayout1.setVisibility(8);
      this.totalControlView.hidLayout();
    } 
  }
  
  private void initializeDataSource() {
    this.nameText.setText(this.deviceInfoModel.deviceName);
    this.locationText.setText(this.deviceInfoModel.deviceLabel);
    BluetoothManager.getInstance().setDeviceNameData(new BluetoothInterface.DeviceNameData() {
          final HeaderView this$0;
          
          public void deviceLabelData(byte[] param1ArrayOfbyte) {
            HeaderView.this.locationText.setText(HeaderView.this.deviceInfoModel.deviceLabel);
          }
          
          public void deviceNameData(byte[] param1ArrayOfbyte) {
            HeaderView.this.nameText.setText(HeaderView.this.deviceInfoModel.deviceName);
          }
        });
    BluetoothManager.getInstance().setTotalControl(new BluetoothInterface.TotalControl() {
          final HeaderView this$0;
          
          public void totalControl(byte[] param1ArrayOfbyte) {
            HeaderView.this.totalControlView.powerSwitch.setChecked(HeaderView.this.deviceInfoModel.controlModel.onOff);
          }
        });
    BluetoothManager.getInstance().setLampData(new BluetoothInterface.LampData() {
          final HeaderView this$0;
          
          public void lampData(byte[] param1ArrayOfbyte) {
            boolean bool;
            CheckBox checkBox = HeaderView.this.totalControlView.lampSwitch;
            if (HeaderView.this.deviceInfoModel.lampModel.state > 0) {
              bool = true;
            } else {
              bool = false;
            } 
            checkBox.setChecked(bool);
          }
        });
  }
  
  public List<byte[]> saveName() {
    ArrayList<byte[]> arrayList = new ArrayList();
    boolean bool = this.nameText.getText().toString().equals(this.deviceInfoModel.deviceName);
    String str2 = "B";
    if (!bool) {
      String str;
      this.deviceInfoModel.deviceName = this.nameText.getText().toString();
      if ((this.deviceInfoModel.deviceName.getBytes(StandardCharsets.UTF_8)).length <= 16) {
        byte[] arrayOfByte = BtDataModel.writeDeviceName();
        if (arrayOfByte != null)
          arrayList.add(arrayOfByte); 
        str = "B";
      } else {
        Toast.makeText(this.context, 2131624053, 1).show();
        str = "";
      } 
      if (!this.locationText.getText().toString().equals(this.deviceInfoModel.deviceLabel)) {
        this.deviceInfoModel.deviceLabel = this.locationText.getText().toString();
        if ((this.deviceInfoModel.deviceLabel.getBytes(StandardCharsets.UTF_8)).length <= 126) {
          arrayList.addAll(BtDataModel.writeDeviceLabel());
          str = str2;
        } else {
          Toast.makeText(this.context, 2131624190, 1).show();
          str = "";
        } 
      } 
      if (!str.isEmpty() && (Global.getInstance()).version > 1)
        WifiDataModel.writeWifiData(str); 
      return (List<byte[]>)arrayList;
    } 
    String str1 = "";
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\View\HeaderView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */