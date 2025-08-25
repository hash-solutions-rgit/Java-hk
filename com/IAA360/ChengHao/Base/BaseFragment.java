package com.IAA360.ChengHao.Base;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;

public class BaseFragment extends Fragment {
  protected BluetoothManager bluetoothManager;
  
  protected Context context;
  
  protected DeviceInfoModel infoModel;
  
  public void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    this.context = (Context)getActivity();
    this.bluetoothManager = BluetoothManager.getInstance();
    this.infoModel = DeviceInfoModel.getInstance();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Base\BaseFragment.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */