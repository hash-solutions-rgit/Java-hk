package com.huawei.hms.scankit;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.api.IOnLightCallback;
import com.huawei.hms.hmsscankit.api.IOnResultCallback;
import com.huawei.hms.hmsscankit.api.IRemoteViewDelegate;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.p.dd;
import com.huawei.hms.scankit.util.a;
import com.huawei.hms.scankit.util.b;

public class j extends IRemoteViewDelegate.Stub implements SensorEventListener, n {
  private static final String q = "j";
  
  protected int a = 0;
  
  protected Context b;
  
  protected ProviderRemoteView c;
  
  protected SurfaceView d;
  
  protected c e;
  
  protected IOnResultCallback f;
  
  protected SensorManager g;
  
  protected View.OnClickListener h;
  
  protected boolean i = false;
  
  protected final Float j = Float.valueOf(40.0F);
  
  protected Boolean k;
  
  protected AlertDialog l;
  
  protected boolean m = false;
  
  protected IOnLightCallback n;
  
  protected LinearLayout o;
  
  boolean p = false;
  
  private volatile dd r = null;
  
  private Rect s;
  
  private IObjectWrapper t;
  
  public j(Context paramContext, int paramInt, Object paramObject, IObjectWrapper paramIObjectWrapper, boolean paramBoolean) {
    this.b = paramContext;
    this.a = paramInt;
    this.t = paramIObjectWrapper;
    if (paramObject instanceof Rect) {
      this.s = (Rect)paramObject;
    } else {
      this.s = null;
    } 
    this.m = paramBoolean;
  }
  
  private HmsScan[] a(IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) {
    boolean bool1;
    boolean bool2;
    if (paramIObjectWrapper1 == null) {
      a.d("ScankitRemoteS", "bitmap is null");
      return new HmsScan[0];
    } 
    if (paramIObjectWrapper2 != null && ObjectWrapper.unwrap(paramIObjectWrapper2) instanceof Bundle) {
      boolean bool;
      int i = ((Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2)).getInt("FormatValue");
      if (((Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2)).getInt("TransType", 0) >= 2) {
        bool = true;
      } else {
        bool = false;
      } 
      bool1 = i;
      bool2 = bool;
      if (bool) {
        bool1 = b.b(i);
        bool2 = bool;
      } 
    } else {
      bool2 = false;
      bool1 = false;
    } 
    HmsScan[] arrayOfHmsScan2 = q.a().a((Bitmap)ObjectWrapper.unwrap(paramIObjectWrapper1), bool1, true, this.r);
    HmsScan[] arrayOfHmsScan1 = arrayOfHmsScan2;
    if (!bool2)
      arrayOfHmsScan1 = b.a(arrayOfHmsScan2); 
    if (arrayOfHmsScan1.length == 0) {
      c();
    } else if (arrayOfHmsScan1[0] != null && TextUtils.isEmpty((arrayOfHmsScan1[0]).originalValue)) {
      c();
    } 
    return arrayOfHmsScan1;
  }
  
  protected void a() {
    Context context;
    if (DynamicModuleInitializer.getContext() == null) {
      context = this.b;
    } else {
      context = DynamicModuleInitializer.getContext();
    } 
    ProviderRemoteView providerRemoteView = new ProviderRemoteView(context, true);
    this.c = providerRemoteView;
    this.d = (SurfaceView)providerRemoteView.findViewById(R.id.surfaceView);
    this.e = new c(this.b, this.d, null, this.s, this.a, this.t, this.m, "CustomizedView");
    try {
      ObjectAnimator objectAnimator = ObjectAnimator.ofInt(this.d, "backgroundColor", new int[] { -16777216, 0 });
      objectAnimator.setDuration(900L);
      ArgbEvaluator argbEvaluator = new ArgbEvaluator();
      this();
      objectAnimator.setEvaluator((TypeEvaluator)argbEvaluator);
      objectAnimator.start();
    } catch (RuntimeException runtimeException) {
    
    } catch (Exception exception) {
    
    } finally {
      providerRemoteView = null;
      this.d.setBackground(null);
    } 
  }
  
  public boolean a(HmsScan[] paramArrayOfHmsScan) {
    if (paramArrayOfHmsScan != null && paramArrayOfHmsScan.length > 0) {
      AlertDialog alertDialog = this.l;
      if (alertDialog != null && alertDialog.isShowing())
        this.l.dismiss(); 
    } 
    return false;
  }
  
  protected void b() {
    try {
      if ((this.b.getResources().getConfiguration()).orientation == 1) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this.d.getLayoutParams();
        if (this.b.getSystemService("window") != null) {
          Display display = ((WindowManager)this.b.getSystemService("window")).getDefaultDisplay();
          Point point = new Point();
          this();
          display.getRealSize(point);
          float f4 = point.x;
          float f3 = point.y;
          float f2 = f4 / 1080.0F;
          float f1 = f3 / 1920.0F;
          if (f2 > f1) {
            int i = (int)(f2 * 1920.0F);
            layoutParams.width = -1;
            layoutParams.height = i;
            i = (int)(-(i - f3) / 2.0F);
            if (i < 0)
              layoutParams.topMargin = i; 
          } else {
            int i = (int)(f1 * 1080.0F);
            layoutParams.width = i;
            layoutParams.height = -1;
            i = (int)(-(i - f4) / 2.0F);
            if (i < 0)
              layoutParams.leftMargin = i; 
          } 
        } 
      } 
    } catch (NullPointerException nullPointerException) {
      a.c(q, "initSurfaceView: nullpoint");
    } catch (Exception exception) {
      a.c(q, "initSurfaceView: Exception");
    } 
  }
  
  protected void c() {
    Context context;
    AlertDialog alertDialog = (new AlertDialog.Builder(this.b)).create();
    this.l = alertDialog;
    alertDialog.show();
    if (DynamicModuleInitializer.getContext() == null) {
      context = this.b;
    } else {
      context = DynamicModuleInitializer.getContext();
    } 
    View view = LayoutInflater.from(context).inflate(R.layout.scankit_dialog_layout, null);
    Window window = this.l.getWindow();
    WindowManager.LayoutParams layoutParams = window.getAttributes();
    layoutParams.y = 60;
    window.setAttributes(layoutParams);
    window.setBackgroundDrawable((Drawable)new ColorDrawable(0));
    window.setContentView(view);
    window.setGravity(80);
    view.findViewById(R.id.dialog_sure_btn).setOnClickListener(new View.OnClickListener(this) {
          final j a;
          
          public void onClick(View param1View) {
            this.a.l.dismiss();
          }
        });
  }
  
  protected void d() {
    Object object = this.b.getSystemService("sensor");
    if (object instanceof SensorManager) {
      object = object;
      this.g = (SensorManager)object;
      object = object.getSensorList(-1).iterator();
      while (object.hasNext()) {
        if (5 == ((Sensor)object.next()).getType()) {
          this.i = true;
          break;
        } 
      } 
    } 
  }
  
  public HmsScan[] decodeWithBitmap(IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) throws RemoteException {
    Bundle bundle;
    if (paramIObjectWrapper2 != null && ObjectWrapper.unwrap(paramIObjectWrapper2) instanceof Bundle) {
      bundle = (Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2);
    } else {
      bundle = new Bundle();
    } 
    if (this.r == null)
      try {
        dd dd1 = new dd();
        this(bundle, "PhotoMode");
        this.r = dd1;
      } catch (RuntimeException runtimeException) {
        a.d(q, "RuntimeException");
      } catch (Exception exception) {
        a.d(q, "Exception");
      }  
    return a(paramIObjectWrapper1, paramIObjectWrapper2);
  }
  
  protected void e() {
    c c1 = this.e;
    if (c1 != null && c1.h() != null)
      this.e.h().setTorchStatus("off"); 
  }
  
  protected boolean f() {
    return this.e.h().getTorchStatus().equals("torch");
  }
  
  public void g() {
    c c1 = this.e;
    if (c1 != null && c1.h() != null)
      this.e.h().setTorchStatus("torch"); 
  }
  
  public boolean getLightStatus() throws RemoteException {
    return f();
  }
  
  public IObjectWrapper getView() {
    return ObjectWrapper.wrap(this.c);
  }
  
  public boolean h() {
    return this.p;
  }
  
  public void onAccuracyChanged(Sensor paramSensor, int paramInt) {}
  
  public void onCreate(Bundle paramBundle) {
    a();
    this.e.a(this);
    this.c.setOnTouchListener(new View.OnTouchListener(this) {
          final j a;
          
          public boolean onTouch(View param1View, MotionEvent param1MotionEvent) {
            this.a.e.a(param1MotionEvent);
            return true;
          }
        });
    IOnResultCallback iOnResultCallback = this.f;
    if (iOnResultCallback != null)
      this.e.a(iOnResultCallback); 
    this.e.a();
  }
  
  public void onDestroy() {
    this.e.f();
  }
  
  public void onPause() {
    this.e.e();
    this.g.unregisterListener(this);
  }
  
  public void onResume() {
    this.e.c();
    SensorManager sensorManager = this.g;
    sensorManager.registerListener(this, sensorManager.getDefaultSensor(5), 2);
  }
  
  public void onSensorChanged(SensorEvent paramSensorEvent) {
    if (this.i && paramSensorEvent.sensor.getType() == 5) {
      boolean bool;
      if (paramSensorEvent.values[0] > this.j.floatValue()) {
        bool = true;
      } else {
        bool = false;
      } 
      Boolean bool1 = Boolean.valueOf(bool);
      this.k = bool1;
      if (!bool1.booleanValue()) {
        LinearLayout linearLayout = this.o;
        if (linearLayout != null)
          linearLayout.setVisibility(0); 
        IOnLightCallback iOnLightCallback = this.n;
        if (iOnLightCallback != null)
          try {
            iOnLightCallback.onVisibleChanged(true);
          } catch (RemoteException remoteException) {
            a.c(q, "onSensorChanged RemoteException");
          }  
      } else if (((SensorEvent)remoteException).values[0] > 600.0F) {
        if (this.o != null && !f())
          this.o.setVisibility(8); 
        IOnLightCallback iOnLightCallback = this.n;
        if (iOnLightCallback != null)
          try {
            iOnLightCallback.onVisibleChanged(false);
          } catch (RemoteException remoteException1) {
            a.c(q, "onSensorChanged RemoteException");
          }  
      } 
    } 
  }
  
  public void onStart() {
    this.e.b();
  }
  
  public void onStop() {
    this.e.d();
  }
  
  public void pauseContinuouslyScan() throws RemoteException {
    c c1 = this.e;
    if (c1 != null)
      c1.g(); 
    this.p = true;
  }
  
  public void resumeContinuouslyScan() throws RemoteException {
    this.p = false;
  }
  
  public void setOnClickListener(IObjectWrapper paramIObjectWrapper) {
    if (paramIObjectWrapper != null)
      this.h = (View.OnClickListener)ObjectWrapper.unwrap(paramIObjectWrapper); 
  }
  
  public void setOnLightVisbleCallBack(IOnLightCallback paramIOnLightCallback) throws RemoteException {
    this.n = paramIOnLightCallback;
  }
  
  public void setOnResultCallback(IOnResultCallback paramIOnResultCallback) {
    this.f = paramIOnResultCallback;
    c c1 = this.e;
    if (c1 != null)
      c1.a(paramIOnResultCallback); 
  }
  
  public void turnOffLight() throws RemoteException {
    e();
  }
  
  public void turnOnLight() throws RemoteException {
    g();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\j.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */