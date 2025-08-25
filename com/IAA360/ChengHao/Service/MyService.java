package com.IAA360.ChengHao.Service;

import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.le.ScanCallback;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.Other.Global;
import java.util.Iterator;
import java.util.UUID;

public class MyService extends Service {
  private static final String TAG = "Scent";
  
  private static final String characteristicUUID = "0000fff6-0000-1000-8000-00805f9b34fb";
  
  private static final String descriptorUUID = "00002902-0000-1000-8000-00805f9b34fb";
  
  private static final String serviceUUID = "0000fff0-0000-1000-8000-00805f9b34fb";
  
  private BluetoothAdapter bluetoothAdapter;
  
  private final BluetoothBinder bluetoothBinder = new BluetoothBinder();
  
  private BluetoothGatt bluetoothGatt;
  
  private BluetoothManager bluetoothManager;
  
  private final BluetoothGattCallback callback = new BluetoothGattCallback() {
      final MyService this$0;
      
      public void onCharacteristicChanged(BluetoothGatt param1BluetoothGatt, BluetoothGattCharacteristic param1BluetoothGattCharacteristic) {
        super.onCharacteristicChanged(param1BluetoothGatt, param1BluetoothGattCharacteristic);
        final byte[] bytes = param1BluetoothGattCharacteristic.getValue();
        ((AppCompatActivity)(Global.getInstance()).activities.get((Global.getInstance()).activities.size() - 1)).runOnUiThread(new Runnable() {
              final MyService.null this$1;
              
              final byte[] val$bytes;
              
              public void run() {
                MyService.this.bluetoothManager.deviceBackDevice(bytes);
              }
            });
      }
      
      public void onCharacteristicWrite(BluetoothGatt param1BluetoothGatt, BluetoothGattCharacteristic param1BluetoothGattCharacteristic, int param1Int) {
        super.onCharacteristicWrite(param1BluetoothGatt, param1BluetoothGattCharacteristic, param1Int);
      }
      
      public void onConnectionStateChange(BluetoothGatt param1BluetoothGatt, int param1Int1, int param1Int2) {
        super.onConnectionStateChange(param1BluetoothGatt, param1Int1, param1Int2);
        if (param1Int2 == 2) {
          Log.d("Scent", "连接成功");
          MyService.this.bluetoothGatt.requestMtu(128);
        } else if (param1Int2 == 0) {
          Log.d("Scent", "断开连接");
          MyService.this.bluetoothGatt.close();
          MyService.access$102(MyService.this, null);
          MyService.access$302(MyService.this, null);
          MyService.this.bluetoothManager.connectionState(false);
        } 
      }
      
      public void onMtuChanged(BluetoothGatt param1BluetoothGatt, int param1Int1, int param1Int2) {
        super.onMtuChanged(param1BluetoothGatt, param1Int1, param1Int2);
        param1BluetoothGatt.discoverServices();
      }
      
      public void onServicesDiscovered(BluetoothGatt param1BluetoothGatt, int param1Int) {
        super.onServicesDiscovered(param1BluetoothGatt, param1Int);
        if (param1Int == 0) {
          Iterator<BluetoothGattService> iterator = param1BluetoothGatt.getServices().iterator();
          while (iterator.hasNext()) {
            BluetoothGattService bluetoothGattService = iterator.next();
            if (bluetoothGattService.getUuid().toString().equals("0000fff0-0000-1000-8000-00805f9b34fb")) {
              iterator = bluetoothGattService.getCharacteristics().iterator();
              while (iterator.hasNext()) {
                BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic)iterator.next();
                if (bluetoothGattCharacteristic.getUuid().toString().equals("0000fff6-0000-1000-8000-00805f9b34fb")) {
                  MyService.access$302(MyService.this, bluetoothGattCharacteristic);
                  MyService.this.bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true);
                  BluetoothGattDescriptor bluetoothGattDescriptor = bluetoothGattCharacteristic.getDescriptor(UUID.fromString("00002902-0000-1000-8000-00805f9b34fb"));
                  bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                  MyService.this.bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
                  Log.d("Scent", "注册监听");
                  (new Thread(new Runnable() {
                        final MyService.null this$1;
                        
                        public void run() {
                          try {
                            Thread.sleep(500L);
                            MyService.this.bluetoothManager.connectionState(true);
                          } catch (InterruptedException interruptedException) {
                            interruptedException.printStackTrace();
                          } 
                        }
                      })).start();
                  break;
                } 
              } 
              break;
            } 
          } 
        } 
      }
    };
  
  private BluetoothGattCharacteristic gattCharacteristic;
  
  public IBinder onBind(Intent paramIntent) {
    return (IBinder)this.bluetoothBinder;
  }
  
  public void onCreate() {
    super.onCreate();
    Log.d("Scent", "创建服务");
    this.bluetoothManager = BluetoothManager.getInstance();
    this.bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
  }
  
  public void onDestroy() {
    super.onDestroy();
    Log.d("Scent", "服务销毁");
  }
  
  public int onStartCommand(Intent paramIntent, int paramInt1, int paramInt2) {
    Log.d("Scent", "服务启动");
    return super.onStartCommand(paramIntent, paramInt1, paramInt2);
  }
  
  public class BluetoothBinder extends Binder {
    final MyService this$0;
    
    public void connectDevice(BluetoothDevice param1BluetoothDevice) {
      MyService myService = MyService.this;
      MyService.access$102(myService, param1BluetoothDevice.connectGatt((Context)myService, false, myService.callback));
    }
    
    public void disconnect() {
      if (MyService.this.bluetoothGatt != null)
        MyService.this.bluetoothGatt.disconnect(); 
    }
    
    public void searchDevice(ScanCallback param1ScanCallback) {
      if (MyService.this.bluetoothAdapter != null)
        if (MyService.this.bluetoothAdapter.isEnabled()) {
          if (Build.VERSION.SDK_INT >= 31) {
            if (MyService.this.checkSelfPermission("android.permission.BLUETOOTH_SCAN") == 0)
              MyService.this.bluetoothAdapter.getBluetoothLeScanner().startScan(param1ScanCallback); 
          } else {
            MyService.this.bluetoothAdapter.getBluetoothLeScanner().startScan(param1ScanCallback);
          } 
        } else {
          MyService.this.bluetoothAdapter.enable();
        }  
    }
    
    public void stopSearch(ScanCallback param1ScanCallback) {
      MyService.this.bluetoothAdapter.getBluetoothLeScanner().stopScan(param1ScanCallback);
    }
    
    public void writeData(byte[] param1ArrayOfbyte) {
      if (MyService.this.gattCharacteristic != null && MyService.this.bluetoothGatt != null && param1ArrayOfbyte.length > 0) {
        MyService.this.gattCharacteristic.setValue(param1ArrayOfbyte);
        MyService.this.bluetoothGatt.writeCharacteristic(MyService.this.gattCharacteristic);
      } 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Service\MyService.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */