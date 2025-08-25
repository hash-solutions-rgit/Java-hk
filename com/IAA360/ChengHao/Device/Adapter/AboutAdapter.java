package com.IAA360.ChengHao.Device.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothInterface;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;
import com.IAA360.ChengHao.Other.Global;

public class AboutAdapter extends BaseAdapter {
  private final Context context;
  
  private int[] titleId;
  
  private String[] version;
  
  public AboutAdapter(Context paramContext) {
    this.context = paramContext;
    initializeDataSource();
  }
  
  private void initializeDataSource() {
    final DeviceInfoModel deviceInfo = DeviceInfoModel.getInstance();
    if (deviceInfoModel.hidVersion) {
      this.titleId = new int[] { 2131624198 };
      this.version = new String[] { Global.getAppVersion(this.context) };
    } else {
      this.titleId = new int[] { 2131624196, 2131624197, 2131624198 };
      String[] arrayOfString = new String[3];
      this.version = arrayOfString;
      arrayOfString[2] = Global.getAppVersion(this.context);
      if ((Global.getInstance()).version > 1) {
        this.version[0] = deviceInfoModel.PCBVersion;
        this.version[1] = deviceInfoModel.equipmentVersion;
      } 
    } 
    BluetoothManager.getInstance().setVersionCodeData(new BluetoothInterface.VersionCodeData() {
          final AboutAdapter this$0;
          
          final DeviceInfoModel val$deviceInfo;
          
          public void versionData(byte[] param1ArrayOfbyte) {
            AboutAdapter.this.version[0] = deviceInfo.PCBVersion;
            AboutAdapter.this.version[1] = deviceInfo.equipmentVersion;
            AboutAdapter.this.notifyDataSetChanged();
          }
        });
  }
  
  public int getCount() {
    return this.titleId.length;
  }
  
  public Object getItem(int paramInt) {
    return null;
  }
  
  public long getItemId(int paramInt) {
    return paramInt;
  }
  
  public View getView(int paramInt, View paramView, ViewGroup paramViewGroup) {
    ViewHolder viewHolder;
    if (paramView == null) {
      paramView = LayoutInflater.from(this.context).inflate(2131427414, paramViewGroup, false);
      viewHolder = new ViewHolder();
      viewHolder.titleText = (TextView)paramView.findViewById(2131230737);
      viewHolder.versionText = (TextView)paramView.findViewById(2131230736);
      paramView.setTag(viewHolder);
    } else {
      viewHolder = (ViewHolder)paramView.getTag();
    } 
    viewHolder.titleText.setText(this.titleId[paramInt]);
    viewHolder.versionText.setText(this.version[paramInt]);
    return paramView;
  }
  
  static class ViewHolder {
    public TextView titleText;
    
    public TextView versionText;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Adapter\AboutAdapter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */