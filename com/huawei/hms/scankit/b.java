package com.huawei.hms.scankit;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.ml.camera.CameraManager;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.p.aa;
import com.huawei.hms.scankit.p.ab;
import com.huawei.hms.scankit.p.f;
import com.huawei.hms.scankit.p.h;
import com.huawei.hms.scankit.util.a;
import com.huawei.hms.scankit.util.c;
import java.util.Collection;
import java.util.Map;

public class b extends Handler implements ab {
  private final o a;
  
  private final i b;
  
  private final int c;
  
  private a d;
  
  private Context e;
  
  private final CameraManager f;
  
  private final ViewfinderView g;
  
  private boolean h;
  
  private boolean i;
  
  private boolean j;
  
  private n k;
  
  b(Context paramContext, ViewfinderView paramViewfinderView, o paramo, Collection<f> paramCollection, Map<h, ?> paramMap, String paramString, CameraManager paramCameraManager, Rect paramRect, int paramInt) {
    this.g = paramViewfinderView;
    this.a = paramo;
    this.c = paramInt;
    this.e = paramContext;
    f f = new f(paramCameraManager, c.a(paramContext), paramRect);
    i i1 = new i(paramContext, paramCameraManager, this, paramCollection, paramMap, paramString, this);
    this.b = i1;
    i1.a(f);
    i1.start();
    paramCameraManager.setFrameCallback(new p(i1));
    this.d = a.b;
    this.f = paramCameraManager;
    paramCameraManager.startPreview();
    d();
  }
  
  private aa b(aa paramaa) {
    float f1;
    float f2;
    int j;
    Point point1 = c.a(this.e);
    Point point2 = this.f.getCameraSize();
    if (point1.x < point1.y) {
      f1 = point1.x * 1.0F / point2.y;
      f2 = point1.y * 1.0F / point2.x;
      f1 = paramaa.a() * f1 - Math.max(point1.x, point2.y) / 2.0F;
      f2 = paramaa.b() * f2;
      j = Math.min(point1.y, point2.x);
    } else {
      f1 = point1.x * 1.0F / point2.x;
      f2 = point1.y * 1.0F / point2.y;
      f1 = paramaa.a() * f1 - Math.min(point1.y, point2.y) / 2.0F;
      f2 = paramaa.b() * f2;
      j = Math.max(point1.x, point2.x);
    } 
    return new aa(f1, f2 - j / 2.0F);
  }
  
  public int a() {
    return this.c;
  }
  
  public void a(n paramn) {
    this.k = paramn;
  }
  
  public void a(aa paramaa) {
    if (this.g != null) {
      paramaa = b(paramaa);
      this.g.a(paramaa);
    } 
  }
  
  public void a(boolean paramBoolean) {
    this.h = paramBoolean;
  }
  
  public void b(boolean paramBoolean) {
    this.i = paramBoolean;
  }
  
  public boolean b() {
    n n1 = this.k;
    return (n1 != null) ? n1.h() : false;
  }
  
  public void c() {
    this.d = a.c;
    this.f.stopPreview();
    Message.obtain(this.b.a(), R.id.scankit_quit).sendToTarget();
    try {
      this.b.join(500L);
    } catch (InterruptedException interruptedException) {
      a.c("CaptureHandler", "quitSynchronously   wait interrupt");
    } 
    removeMessages(R.id.scankit_decode_succeeded);
    removeMessages(R.id.scankit_decode_failed);
  }
  
  public void c(boolean paramBoolean) {
    this.j = paramBoolean;
  }
  
  public void d() {
    if (this.d == a.b) {
      this.d = a.a;
      this.f.requestFocus(100);
      this.f.requestPreviewFrame();
      this.f.requestFocus(800);
      ViewfinderView viewfinderView = this.g;
      if (viewfinderView != null)
        viewfinderView.a(); 
    } 
  }
  
  public boolean e() {
    return this.i;
  }
  
  public boolean f() {
    return this.j;
  }
  
  public void handleMessage(Message paramMessage) {
    if (paramMessage.what == R.id.scankit_restart_preview) {
      d();
    } else {
      Object object;
      if (paramMessage.what == R.id.scankit_decode_succeeded) {
        this.d = a.b;
        Bundle bundle = paramMessage.getData();
        float f = 1.0F;
        Bitmap bitmap1 = null;
        Bitmap bitmap2 = null;
        if (bundle != null) {
          byte[] arrayOfByte = bundle.getByteArray("barcode_bitmap");
          bitmap1 = bitmap2;
          if (arrayOfByte != null)
            bitmap1 = BitmapFactory.decodeByteArray(arrayOfByte, 0, arrayOfByte.length, null).copy(Bitmap.Config.ARGB_8888, true); 
          f = bundle.getFloat("barcode_scaled_factor");
        } 
        object = paramMessage.obj;
        if (object instanceof HmsScan[]) {
          object = object;
          if (object.length > 0 && object[0] != null && !TextUtils.isEmpty(((HmsScan)object[0]).originalValue)) {
            this.a.a((HmsScan[])object, bitmap1, f);
          } else {
            a.a("CaptureHandler", "retrieve  HmsScan lenth is 0");
          } 
          d();
        } 
      } else if (((Message)object).what == R.id.scankit_decode_failed) {
        this.d = a.a;
        this.f.requestPreviewFrame();
      } 
    } 
  }
  
  private enum a {
    a, b, c;
    
    private static final a[] d;
    
    static {
      a a3 = new a("PREVIEW", 0);
      a = a3;
      a a1 = new a("SUCCESS", 1);
      b = a1;
      a a2 = new a("DONE", 2);
      c = a2;
      d = new a[] { a3, a1, a2 };
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\b.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */