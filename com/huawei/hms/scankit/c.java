package com.huawei.hms.scankit;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.api.IOnResultCallback;
import com.huawei.hms.ml.camera.CameraConfig;
import com.huawei.hms.ml.camera.CameraManager;
import com.huawei.hms.ml.camera.CameraMeteringData;
import com.huawei.hms.ml.camera.CameraZoomData;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.p.cw;
import com.huawei.hms.scankit.p.cx;
import com.huawei.hms.scankit.p.dc;
import com.huawei.hms.scankit.p.dd;
import com.huawei.hms.scankit.p.f;
import com.huawei.hms.scankit.p.h;
import com.huawei.hms.scankit.util.a;
import com.huawei.hms.scankit.util.b;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

public class c {
  public static final String a = "c";
  
  public static volatile dd c;
  
  private IObjectWrapper A;
  
  private n B;
  
  private IOnResultCallback C;
  
  public volatile dc b = null;
  
  private final Rect d;
  
  private final int e;
  
  private final boolean f;
  
  private Context g;
  
  private b h;
  
  private o i;
  
  private CameraManager j;
  
  private a k;
  
  private ViewfinderView l;
  
  private SurfaceHolder m;
  
  private SurfaceHolder.Callback n;
  
  private Collection<f> o;
  
  private Map<h, ?> p;
  
  private String q;
  
  private boolean r;
  
  private String s;
  
  private boolean t = true;
  
  private float u;
  
  private boolean v = true;
  
  private boolean w = false;
  
  private boolean x = true;
  
  private boolean y;
  
  private boolean z;
  
  public c(Context paramContext, SurfaceView paramSurfaceView, ViewfinderView paramViewfinderView, Rect paramRect, int paramInt, IObjectWrapper paramIObjectWrapper, boolean paramBoolean, String paramString) {
    this.g = paramContext;
    this.l = paramViewfinderView;
    this.A = paramIObjectWrapper;
    this.m = paramSurfaceView.getHolder();
    this.r = false;
    this.d = paramRect;
    this.e = paramInt;
    this.f = paramBoolean;
    this.s = paramString;
  }
  
  private void a(SurfaceHolder paramSurfaceHolder) {
    if (paramSurfaceHolder == null || paramSurfaceHolder.getSurface() == null) {
      a.c(a, "initCamera() no surface view");
      return;
    } 
    try {
      boolean bool;
      this.j.initScanCamera(paramSurfaceHolder);
      if (cx.a(PreferenceManager.getDefaultSharedPreferences(this.g)) == cx.c) {
        bool = true;
      } else {
        bool = false;
      } 
      CameraManager cameraManager = this.j;
      CameraMeteringData.Area area = new CameraMeteringData.Area();
      Rect rect = new Rect();
      this(-150, -150, 150, 150);
      this(rect, 1000);
      cameraManager.setCameraMeteringArea(Collections.singletonList(area));
      cw.a(this.j, bool);
      try {
        this.j.preSetCameraCallback();
      } catch (Exception exception) {
        a.d(a, "initCamera() get exception");
      } 
      if (this.h == null) {
        b b1 = new b();
        this(this.g, this.l, this.i, this.o, this.p, this.q, this.j, this.d, this.e);
        this.h = b1;
        b1.a(this.y);
        this.h.b(this.z);
        this.h.c(this.v);
        this.h.a(this.B);
      } 
    } catch (IOException iOException) {
      if (this.b != null)
        this.b.c(-1002); 
      a.a(a, "initCamera IOException", iOException);
    } 
  }
  
  private void a(boolean paramBoolean, CameraManager paramCameraManager) {
    CameraZoomData cameraZoomData = paramCameraManager.getCameraZoomData();
    if (paramCameraManager.isSupportZoom()) {
      int j = cameraZoomData.getMaxZoomIndex();
      int i = cameraZoomData.getCurrentZoomIndex();
      if (paramBoolean && i < j) {
        i++;
      } else if (i > 0) {
        i--;
      } else {
        a.b(a, "handleZoom  zoom not change");
      } 
      paramCameraManager.setCameraZoomValue(i);
    } else {
      a.b(a, "zoom not supported");
    } 
  }
  
  private float b(MotionEvent paramMotionEvent) {
    float f1 = paramMotionEvent.getX(0) - paramMotionEvent.getX(1);
    float f2 = paramMotionEvent.getY(0) - paramMotionEvent.getY(1);
    return BigDecimal.valueOf(Math.sqrt((f1 * f1 + f2 * f2))).floatValue();
  }
  
  public c a(n paramn) {
    this.B = paramn;
    return this;
  }
  
  public void a() {
    try {
      Bundle bundle = (Bundle)ObjectWrapper.unwrap(this.A);
      dd dd1 = new dd();
      this(bundle, this.s);
      c = dd1;
      c.a("single");
    } catch (RuntimeException runtimeException) {
      a.d(a, "RuntimeException");
    } catch (Exception exception) {
      a.d(a, "Exception");
    } 
    this.k = new a(this.g);
    CameraConfig cameraConfig = (new CameraConfig.Factory()).setCameraExpectSize(new Point(1920, 1080)).setCameraMode(1).setCameraOrientation(90).create();
    this.j = new CameraManager(this.g, cameraConfig);
    this.n = new SurfaceHolder.Callback(this) {
        final c a;
        
        public void surfaceChanged(SurfaceHolder param1SurfaceHolder, int param1Int1, int param1Int2, int param1Int3) {}
        
        public void surfaceCreated(SurfaceHolder param1SurfaceHolder) {
          if (param1SurfaceHolder == null)
            a.d(c.a, "*** WARNING *** surfaceCreated() gave us a null surface!"); 
          if (!c.a(this.a)) {
            c.a(this.a, true);
            if (c.b(this.a).checkPermission("android.permission.CAMERA", Process.myPid(), Process.myUid()) == 0) {
              c.a(this.a, param1SurfaceHolder);
            } else if (c.b(this.a) instanceof Activity && Build.VERSION.SDK_INT >= 23) {
              ((Activity)c.b(this.a)).requestPermissions(new String[] { "android.permission.CAMERA" }, 1);
            } 
          } 
        }
        
        public void surfaceDestroyed(SurfaceHolder param1SurfaceHolder) {
          c.a(this.a, false);
        }
      };
    this.i = new o(this) {
        final c a;
        
        public void a(HmsScan[] param1ArrayOfHmsScan, Bitmap param1Bitmap, float param1Float) {
          this.a.a(param1ArrayOfHmsScan);
        }
      };
  }
  
  public void a(IOnResultCallback paramIOnResultCallback) {
    this.C = paramIOnResultCallback;
  }
  
  public void a(HmsScan[] paramArrayOfHmsScan) {
    if (this.B.h())
      return; 
    if (this.b != null)
      this.b.a(paramArrayOfHmsScan); 
    HmsScan[] arrayOfHmsScan = paramArrayOfHmsScan;
    if (!this.f)
      arrayOfHmsScan = b.a(paramArrayOfHmsScan); 
    n n1 = this.B;
    if (n1 != null)
      n1.a(arrayOfHmsScan); 
    IOnResultCallback iOnResultCallback = this.C;
    if (iOnResultCallback != null)
      try {
        iOnResultCallback.onResult(arrayOfHmsScan);
      } catch (RemoteException remoteException) {
        if (this.b != null)
          this.b.c(-1003); 
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onResult  RemoteException  e:");
        stringBuilder.append(remoteException);
        a.c("CaptureHelper", stringBuilder.toString());
      }  
  }
  
  public boolean a(MotionEvent paramMotionEvent) {
    if (this.t && this.j.getCameraState().getValue() >= CameraManager.CameraState.CAMERA_OPENED.getValue() && paramMotionEvent.getPointerCount() > 1) {
      int i = paramMotionEvent.getAction() & 0xFF;
      if (i != 2) {
        if (i == 5)
          this.u = b(paramMotionEvent); 
      } else {
        float f1 = b(paramMotionEvent);
        float f2 = this.u;
        if (f1 > f2 + 6.0F) {
          a(true, this.j);
        } else if (f1 < f2 - 6.0F) {
          a(false, this.j);
        } else {
          a.b("CaptureHelper", "MotionEvent.ACTION_MOVE no handleZoom");
        } 
        this.u = f1;
      } 
      return true;
    } 
    return false;
  }
  
  public void b() {}
  
  public void c() {
    try {
      Bundle bundle = (Bundle)ObjectWrapper.unwrap(this.A);
      dc dc1 = new dc();
      this(bundle, this.s);
      this.b = dc1;
      this.b.b();
    } catch (RuntimeException runtimeException) {
      a.d(a, "RuntimeException");
    } catch (Exception exception) {
      a.d(a, "Exception");
    } 
    this.k.a(this.j);
    SurfaceHolder surfaceHolder = this.m;
    if (surfaceHolder != null) {
      surfaceHolder.addCallback(this.n);
      if (this.r) {
        a(this.m);
      } else {
        this.m.addCallback(this.n);
      } 
    } 
  }
  
  public void d() {
    if (this.b != null)
      this.b.c(); 
  }
  
  public void e() {
    b b1 = this.h;
    if (b1 != null) {
      b1.c();
      this.h = null;
    } 
    this.k.a();
    this.j.onPause();
    if (!this.r)
      this.m.removeCallback(this.n); 
  }
  
  public void f() {
    this.j.onDestroy();
  }
  
  public void g() {
    try {
      CameraManager cameraManager = this.j;
      if (cameraManager != null)
        cameraManager.setCameraZoomValue(1); 
    } catch (RuntimeException runtimeException) {
      a.d(a, "RuntimeException in reset zoomValue");
    } catch (Exception exception) {
      a.d(a, "Exception in reset zoomValue");
    } 
  }
  
  public CameraManager h() {
    return this.j;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\c.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */