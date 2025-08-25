package com.huawei.hms.scankit;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.preference.PreferenceManager;
import com.huawei.hms.ml.camera.CameraManager;
import com.huawei.hms.scankit.p.cw;
import com.huawei.hms.scankit.p.cx;

final class a implements SensorEventListener {
  private final Context a;
  
  private CameraManager b;
  
  private Sensor c;
  
  a(Context paramContext) {
    this.a = paramContext;
  }
  
  void a() {
    if (this.c != null) {
      ((SensorManager)this.a.getSystemService("sensor")).unregisterListener(this);
      this.b = null;
      this.c = null;
    } 
  }
  
  void a(CameraManager paramCameraManager) {
    this.b = paramCameraManager;
    if (cx.a(PreferenceManager.getDefaultSharedPreferences(this.a)) == cx.b) {
      SensorManager sensorManager = (SensorManager)this.a.getSystemService("sensor");
      Sensor sensor = sensorManager.getDefaultSensor(5);
      this.c = sensor;
      if (sensor != null)
        sensorManager.registerListener(this, sensor, 3); 
    } 
  }
  
  public void a(boolean paramBoolean) {
    synchronized (this.b) {
      this.b.cancelAutoFocus();
      cw.a(this.b, paramBoolean);
      this.b.requestFocus(800);
      return;
    } 
  }
  
  public void onAccuracyChanged(Sensor paramSensor, int paramInt) {}
  
  public void onSensorChanged(SensorEvent paramSensorEvent) {
    float f = paramSensorEvent.values[0];
    if (this.b != null)
      if (f <= 45.0F) {
        a(true);
      } else if (f >= 450.0F) {
        a(false);
      }  
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\a.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */