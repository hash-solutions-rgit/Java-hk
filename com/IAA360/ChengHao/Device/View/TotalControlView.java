package com.IAA360.ChengHao.Device.View;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import com.IAA360.ChengHao.Device.Data.AromaModel;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;
import com.IAA360.ChengHao.Device.Data.WifiDataModel;
import com.IAA360.ChengHao.Other.Global;

public class TotalControlView implements View.OnClickListener {
  private AromaModel aromaModel;
  
  private final DeviceInfoModel deviceInfoModel;
  
  public CheckBox fanSwitch;
  
  private int lampState;
  
  public CheckBox lampSwitch;
  
  public CheckBox powerSwitch;
  
  private LinearLayout view;
  
  public TotalControlView(Context paramContext, LinearLayout paramLinearLayout) {
    this.view = paramLinearLayout;
    this.deviceInfoModel = DeviceInfoModel.getInstance();
    initializeAppearance();
  }
  
  private void initializeAppearance() {
    this.powerSwitch = (CheckBox)this.view.findViewById(2131231143);
    this.fanSwitch = (CheckBox)this.view.findViewById(2131230949);
    this.lampSwitch = (CheckBox)this.view.findViewById(2131231022);
    if (this.deviceInfoModel.controlModel.show) {
      this.powerSwitch.setChecked(this.deviceInfoModel.controlModel.onOff);
    } else {
      this.powerSwitch.setVisibility(8);
    } 
    if (this.deviceInfoModel.lampModel.show) {
      boolean bool;
      int i = this.deviceInfoModel.lampModel.state;
      this.lampState = i;
      CheckBox checkBox = this.lampSwitch;
      if (i > 0) {
        bool = true;
      } else {
        bool = false;
      } 
      checkBox.setChecked(bool);
    } else {
      this.lampSwitch.setVisibility(8);
    } 
    if (!this.deviceInfoModel.fan || this.deviceInfoModel.manyAroma)
      this.fanSwitch.setVisibility(8); 
    this.powerSwitch.setOnClickListener(this);
    this.fanSwitch.setOnClickListener(this);
    this.lampSwitch.setOnClickListener(this);
  }
  
  public void hidLayout() {
    byte b = 0;
    int i;
    for (i = 0; b < this.view.getChildCount(); i = j) {
      int j = i;
      if (this.view.getChildAt(b).getVisibility() == 8)
        j = i + 1; 
      b++;
    } 
    if (i == 3)
      this.view.setVisibility(8); 
  }
  
  public void onClick(View paramView) {
    if (paramView.getId() == 2131231143) {
      this.deviceInfoModel.controlModel.onOff = this.powerSwitch.isChecked();
      if ((Global.getInstance()).version == 1) {
        this.deviceInfoModel.controlModel.writeTotalControl();
      } else {
        WifiDataModel.writeWifiData("A");
      } 
    } else if (paramView.getId() == 2131230949) {
      this.aromaModel.totalFan = this.fanSwitch.isChecked();
      if ((Global.getInstance()).version == 1) {
        this.aromaModel.writeTotalOnOff();
      } else {
        WifiDataModel.writeWifiData("L");
      } 
    } else if (paramView.getId() == 2131231022) {
      if (this.lampSwitch.isChecked()) {
        int i = this.lampState + 1;
        this.lampState = i;
        if (i > 9)
          this.lampState = 1; 
        this.deviceInfoModel.lampModel.state = this.lampState;
      } else {
        this.deviceInfoModel.lampModel.state = 0;
      } 
      if ((Global.getInstance()).version == 1) {
        this.deviceInfoModel.lampModel.writeLamp();
      } else {
        WifiDataModel.writeWifiData("E");
      } 
    } 
  }
  
  public void setAromaModel(AromaModel paramAromaModel) {
    this.aromaModel = paramAromaModel;
    this.fanSwitch.setChecked(paramAromaModel.totalFan);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\View\TotalControlView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */