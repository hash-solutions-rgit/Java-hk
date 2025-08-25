package com.huawei.hms.scankit;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.huawei.hms.ml.camera.CameraExposureData;
import com.huawei.hms.ml.camera.CameraManager;
import com.huawei.hms.ml.camera.CameraMeteringData;
import com.huawei.hms.ml.camera.CameraZoomData;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.p.dd;
import com.huawei.hms.scankit.p.dt;
import com.huawei.hms.scankit.p.h;
import com.huawei.hms.scankit.p.u;
import com.huawei.hms.scankit.p.z;
import com.huawei.hms.scankit.util.a;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

final class e extends Handler {
  private static final String a = "e";
  
  private final Context b;
  
  private final CameraManager c;
  
  private final b d;
  
  private boolean e = true;
  
  private int f = 50;
  
  private a g;
  
  private f h;
  
  private int i = 0;
  
  e(Context paramContext, CameraManager paramCameraManager, b paramb, Map<h, Object> paramMap, f paramf) {
    this.b = paramContext;
    this.c = paramCameraManager;
    this.d = paramb;
    this.h = paramf;
    if (this.g == null) {
      a a1 = new a(this);
      this.g = a1;
      a1.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
    } 
  }
  
  private u a(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, boolean paramBoolean) {
    u u;
    if (paramBoolean) {
      byte[] arrayOfByte = new byte[paramArrayOfbyte.length];
      for (byte b1 = 0; b1 < paramInt2; b1++) {
        for (byte b2 = 0; b2 < paramInt1; b2++)
          arrayOfByte[b2 * paramInt2 + paramInt2 - b1 - 1] = paramArrayOfbyte[b1 * paramInt1 + b2]; 
      } 
      u = this.h.a(arrayOfByte, paramInt2, paramInt1);
    } else {
      u = this.h.a((byte[])u, paramInt1, paramInt2);
    } 
    return u;
  }
  
  private static void a(u paramu, Bundle paramBundle) {
    int[] arrayOfInt = paramu.d();
    int i = paramu.e();
    Bitmap bitmap = Bitmap.createBitmap(arrayOfInt, 0, i, i, paramu.f(), Bitmap.Config.ARGB_8888);
    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
    bitmap.compress(Bitmap.CompressFormat.JPEG, 50, byteArrayOutputStream);
    paramBundle.putByteArray("barcode_bitmap", byteArrayOutputStream.toByteArray());
    float f1 = paramu.e();
    if (paramu.b() != 0)
      paramBundle.putFloat("barcode_scaled_factor", f1 / paramu.b()); 
  }
  
  private void a(byte[] paramArrayOfbyte, boolean paramBoolean) {
    int i = (this.c.getCameraSize()).x;
    int j = (this.c.getCameraSize()).y;
    u u = a(paramArrayOfbyte, i, j, paramBoolean);
    if (this.d != null && u != null) {
      if (c.c != null) {
        dd.a a1 = c.c.a(false, u.c() * u.b());
      } else {
        paramArrayOfbyte = null;
      } 
      byte[] arrayOfByte = u.a();
      s s = new s(u.b(), u.c(), this.d.a());
      int k = this.i;
      this.i = k + 1;
      z[] arrayOfZ = g.a(arrayOfByte, s.a(k));
      if (arrayOfZ.length > 0 && arrayOfZ[0] != null) {
        if (this.d.f() && arrayOfZ[0].a() != 1.0F && a(arrayOfZ[0].a(), arrayOfZ, u, (dd.a)paramArrayOfbyte))
          return; 
        if (arrayOfZ[0].d() == null) {
          this.g.a(arrayOfZ[0].b());
          this.g.a(arrayOfZ[0].c(), i, j, paramBoolean);
        } 
        a(arrayOfZ, u, (dd.a)paramArrayOfbyte);
      } else {
        this.d.sendEmptyMessageDelayed(R.id.scankit_decode_failed, 200L);
        if (c.c != null)
          c.c.a(null, (dd.a)paramArrayOfbyte); 
      } 
    } 
  }
  
  private void a(z[] paramArrayOfz, u paramu, dd.a parama) {
    if (this.d != null) {
      HmsScan[] arrayOfHmsScan = dt.a(paramArrayOfz);
      Message message = Message.obtain(this.d, R.id.scankit_decode_succeeded, arrayOfHmsScan);
      if (c.c != null)
        c.c.a(arrayOfHmsScan, parama); 
      if (this.d.e()) {
        Bundle bundle = new Bundle();
        a(paramu, bundle);
        message.setData(bundle);
      } 
      message.sendToTarget();
    } 
  }
  
  private boolean a(float paramFloat, z[] paramArrayOfz, u paramu, dd.a parama) {
    if (a(paramFloat)) {
      Message message = Message.obtain();
      message.what = R.id.scankit_decode_succeeded;
      HmsScan[] arrayOfHmsScan = dt.a(paramArrayOfz);
      message.obj = arrayOfHmsScan;
      if (c.c != null)
        c.c.a(arrayOfHmsScan, parama); 
      if (this.d.e()) {
        Bundle bundle = new Bundle();
        a(paramu, bundle);
        message.setData(bundle);
      } 
      this.d.sendMessageDelayed(message, 300L);
      return true;
    } 
    return false;
  }
  
  private boolean d() {
    Object object = this.b.getSystemService("window");
    boolean bool1 = object instanceof WindowManager;
    boolean bool = true;
    if (bool1) {
      Display display = ((WindowManager)object).getDefaultDisplay();
      object = new Point();
      display.getSize((Point)object);
      if (((Point)object).x >= ((Point)object).y)
        bool = false; 
      return bool;
    } 
    a.b(a, "isScreenPortrait  getSystemService  WINDOW_SERVICE  error!!!");
    return true;
  }
  
  public float a() {
    List<Integer> list = b();
    return (list == null) ? 1.0F : Math.round(((Integer)list.get(list.size() - 1)).intValue() / 100.0F);
  }
  
  public void a(int paramInt, List<CameraMeteringData.Area> paramList) {
    CameraExposureData cameraExposureData = this.c.getCameraExposureData();
    int i = cameraExposureData.getMaxValue();
    int j = cameraExposureData.getMinValue();
    int k = cameraExposureData.getCurrentValue();
    if (paramInt == 0)
      return; 
    paramInt = k + paramInt;
    if (paramInt > i) {
      paramInt = i;
    } else if (paramInt < j) {
      paramInt = j;
    } 
    this.c.setCameraExposureValue(paramInt);
    CameraMeteringData cameraMeteringData = this.c.getCameraMeteringData();
    Rect rect = cameraMeteringData.getMeteringArea();
    if (cameraMeteringData.getMaxNumMeteringAreas() > 0)
      if (cameraMeteringData.getMaxNumMeteringAreas() == 1) {
        i = rect.centerX();
        paramInt = rect.centerY();
        if (Math.sqrt(((i - ((CameraMeteringData.Area)paramList.get(0)).rect.centerX()) * (i - ((CameraMeteringData.Area)paramList.get(0)).rect.centerX()) + paramInt - ((CameraMeteringData.Area)paramList.get(0)).rect.centerY() + paramInt - ((CameraMeteringData.Area)paramList.get(0)).rect.centerY())) > this.f) {
          paramList.set(0, new CameraMeteringData.Area(((CameraMeteringData.Area)paramList.get(0)).rect, 1000));
          this.c.setCameraMeteringArea(paramList.subList(0, 1));
        } 
      } else {
        this.c.setCameraMeteringArea(paramList);
      }  
  }
  
  public boolean a(float paramFloat) {
    b b1 = this.d;
    boolean bool1 = false;
    boolean bool2 = false;
    if (b1 != null && b1.b())
      return false; 
    CameraZoomData cameraZoomData = this.c.getCameraZoomData();
    int j = cameraZoomData.getMaxZoomIndex();
    int i = cameraZoomData.getCurrentZoomIndex();
    List<Integer> list = cameraZoomData.getAllZoomRations();
    float f1 = ((Integer)list.get(i)).intValue() * 1.0F / 100.0F * paramFloat;
    paramFloat = f1;
    if ((int)(f1 * 100.0F) > ((Integer)list.get(j)).intValue())
      paramFloat = j * 1.0F / 100.0F; 
    if (this.c.isSupportZoom()) {
      j = b(paramFloat);
      if (j > i) {
        this.c.setCameraZoomValue(j);
        bool1 = true;
      } else {
        this.c.setCameraZoomValue(i);
        bool1 = bool2;
      } 
      this.c.setCameraMeteringArea(Collections.singletonList(new CameraMeteringData.Area(new Rect(-150, -150, 150, 150), 1000)));
    } else {
      a.b(a, "Zoom not supported");
    } 
    return bool1;
  }
  
  public int b(float paramFloat) {
    List<Integer> list = b();
    if (list == null)
      return -3; 
    if (list.size() <= 0)
      return -4; 
    if (paramFloat == 1.0F)
      return 0; 
    float f1 = a();
    byte b1 = 1;
    if (paramFloat == f1)
      return list.size() - 1; 
    while (b1 < list.size()) {
      float f2 = ((Integer)list.get(b1)).intValue();
      f1 = 100.0F * paramFloat;
      if (f2 >= f1 && ((Integer)list.get(b1 - 1)).intValue() <= f1)
        return b1; 
      b1++;
    } 
    return -1;
  }
  
  public List<Integer> b() {
    return this.c.getCameraZoomData().getAllZoomRations();
  }
  
  public void handleMessage(Message paramMessage) {
    if (paramMessage != null && this.e) {
      Object object;
      if (paramMessage.what == R.id.scankit_decode) {
        object = paramMessage.obj;
        if (object instanceof byte[])
          a((byte[])object, d()); 
      } else if (((Message)object).what == R.id.scankit_quit) {
        this.e = false;
        object = this.g;
        if (object != null) {
          a.a((a)object, true);
          this.g.cancel(true);
        } 
        Looper.myLooper().quit();
      } else {
        String str = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("handleMessage  message.what:");
        stringBuilder.append(((Message)object).what);
        a.b(str, stringBuilder.toString());
      } 
    } 
  }
  
  private static class a extends AsyncTask<Object, Object, Object> {
    private WeakReference<e> a;
    
    private boolean b = true;
    
    private boolean c = false;
    
    private int d = 0;
    
    private List<CameraMeteringData.Area> e;
    
    private int f = 0;
    
    public a(e param1e) {
      this.a = new WeakReference<e>(param1e);
    }
    
    private void a() {
      this.d = 0;
      this.f = 0;
    }
    
    public void a(int param1Int) {
      this.d += param1Int;
      this.f++;
    }
    
    public void a(List<Rect> param1List, int param1Int1, int param1Int2, boolean param1Boolean) {
      if (param1List.size() == 0) {
        this.e = Collections.singletonList(new CameraMeteringData.Area(new Rect(-100, -100, 100, 100), 1000));
      } else {
        this.e = new ArrayList<CameraMeteringData.Area>();
        if (param1Boolean) {
          int i;
          if (param1Int2 > param1Int1) {
            i = param1Int2 - param1Int1;
          } else {
            i = param1Int1 - param1Int2;
          } 
          for (Rect rect : param1List) {
            int k = (rect.centerY() + (i >> 1)) * 2000 / param1Int1 - 1000;
            int m = rect.centerX() * 2000 / param1Int2 - 1000;
            int j = rect.height() * 2000 / param1Int1 / 2;
            int n = rect.width() * 2000 / param1Int2 / 2;
            this.e.add(new CameraMeteringData.Area(new Rect(k - j / 2, m - n / 2, k + j, m + n), 1000 / param1List.size()));
          } 
        } else {
          for (Rect rect : param1List) {
            int j = rect.centerX() * 2000 / param1Int1 - 1000;
            int m = rect.centerY() * 2000 / param1Int2 - 1000;
            int i = rect.width() * 2000 / param1Int1 / 2;
            int k = rect.height() * 2000 / param1Int2 / 2;
            this.e.add(new CameraMeteringData.Area(new Rect(j - i / 2, m - k / 2, j + i, m + k), 1000 / param1List.size()));
          } 
          param1List.clear();
        } 
      } 
    }
    
    protected Object doInBackground(Object... param1VarArgs) {
      Log.i(e.c(), "doInBackground: ");
      while (true) {
        if (this.c)
          return null; 
        if (this.b) {
          try {
            Thread.sleep(400L);
          } catch (InterruptedException interruptedException) {
            a.b(e.c(), "doInBackground  get InterruptedException  error!!!");
          } 
          this.b = false;
          continue;
        } 
        e e = this.a.get();
        int i = this.f;
        if (i == 0) {
          this.b = true;
          continue;
        } 
        if (e != null)
          try {
            e.a(this.d / i, this.e);
            a();
            this.b = true;
          } catch (RuntimeException runtimeException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("RuntimeException: ");
            stringBuilder.append(runtimeException.getMessage());
            a.d("DecodeHandler", stringBuilder.toString());
          } catch (Exception exception) {
            a.d("DecodeHandler", "Exception");
          }  
      } 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\e.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */