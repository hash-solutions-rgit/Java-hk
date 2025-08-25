package com.huawei.hms.scankit;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.ml.camera.CameraManager;
import com.huawei.hms.scankit.p.ab;
import com.huawei.hms.scankit.p.f;
import com.huawei.hms.scankit.p.h;
import com.huawei.hms.scankit.util.a;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

final class i extends Thread {
  private final Context a;
  
  private final CameraManager b;
  
  private final Map<h, Object> c;
  
  private Handler d;
  
  private b e;
  
  private final CountDownLatch f;
  
  private f g;
  
  i(Context paramContext, CameraManager paramCameraManager, b paramb, Collection<f> paramCollection, Map<h, ?> paramMap, String paramString, ab paramab) {
    // Byte code:
    //   0: aload_0
    //   1: invokespecial <init> : ()V
    //   4: aload_0
    //   5: aload_1
    //   6: putfield a : Landroid/content/Context;
    //   9: aload_0
    //   10: aload_2
    //   11: putfield b : Lcom/huawei/hms/ml/camera/CameraManager;
    //   14: aload_0
    //   15: aload_3
    //   16: putfield e : Lcom/huawei/hms/scankit/b;
    //   19: aload_0
    //   20: new java/util/concurrent/CountDownLatch
    //   23: dup
    //   24: iconst_1
    //   25: invokespecial <init> : (I)V
    //   28: putfield f : Ljava/util/concurrent/CountDownLatch;
    //   31: new java/util/EnumMap
    //   34: dup
    //   35: ldc com/huawei/hms/scankit/p/h
    //   37: invokespecial <init> : (Ljava/lang/Class;)V
    //   40: astore_3
    //   41: aload_0
    //   42: aload_3
    //   43: putfield c : Ljava/util/Map;
    //   46: aload #5
    //   48: ifnull -> 59
    //   51: aload_3
    //   52: aload #5
    //   54: invokeinterface putAll : (Ljava/util/Map;)V
    //   59: aload #4
    //   61: ifnull -> 77
    //   64: aload #4
    //   66: astore_2
    //   67: aload #4
    //   69: invokeinterface isEmpty : ()Z
    //   74: ifeq -> 231
    //   77: aload_1
    //   78: invokestatic getDefaultSharedPreferences : (Landroid/content/Context;)Landroid/content/SharedPreferences;
    //   81: astore #4
    //   83: ldc com/huawei/hms/scankit/p/f
    //   85: invokestatic noneOf : (Ljava/lang/Class;)Ljava/util/EnumSet;
    //   88: astore_1
    //   89: aload #4
    //   91: ldc 'preferences_decode_1D_product'
    //   93: iconst_1
    //   94: invokeinterface getBoolean : (Ljava/lang/String;Z)Z
    //   99: ifeq -> 112
    //   102: aload_1
    //   103: getstatic com/huawei/hms/scankit/d.a : Ljava/util/Set;
    //   106: invokeinterface addAll : (Ljava/util/Collection;)Z
    //   111: pop
    //   112: aload #4
    //   114: ldc 'preferences_decode_1D_industrial'
    //   116: iconst_1
    //   117: invokeinterface getBoolean : (Ljava/lang/String;Z)Z
    //   122: ifeq -> 135
    //   125: aload_1
    //   126: getstatic com/huawei/hms/scankit/d.b : Ljava/util/Set;
    //   129: invokeinterface addAll : (Ljava/util/Collection;)Z
    //   134: pop
    //   135: aload #4
    //   137: ldc 'preferences_decode_QR'
    //   139: iconst_1
    //   140: invokeinterface getBoolean : (Ljava/lang/String;Z)Z
    //   145: ifeq -> 158
    //   148: aload_1
    //   149: getstatic com/huawei/hms/scankit/d.d : Ljava/util/Set;
    //   152: invokeinterface addAll : (Ljava/util/Collection;)Z
    //   157: pop
    //   158: aload #4
    //   160: ldc 'preferences_decode_Data_Matrix'
    //   162: iconst_1
    //   163: invokeinterface getBoolean : (Ljava/lang/String;Z)Z
    //   168: ifeq -> 181
    //   171: aload_1
    //   172: getstatic com/huawei/hms/scankit/d.e : Ljava/util/Set;
    //   175: invokeinterface addAll : (Ljava/util/Collection;)Z
    //   180: pop
    //   181: aload #4
    //   183: ldc 'preferences_decode_Aztec'
    //   185: iconst_0
    //   186: invokeinterface getBoolean : (Ljava/lang/String;Z)Z
    //   191: ifeq -> 204
    //   194: aload_1
    //   195: getstatic com/huawei/hms/scankit/d.f : Ljava/util/Set;
    //   198: invokeinterface addAll : (Ljava/util/Collection;)Z
    //   203: pop
    //   204: aload_1
    //   205: astore_2
    //   206: aload #4
    //   208: ldc 'preferences_decode_PDF417'
    //   210: iconst_0
    //   211: invokeinterface getBoolean : (Ljava/lang/String;Z)Z
    //   216: ifeq -> 231
    //   219: aload_1
    //   220: getstatic com/huawei/hms/scankit/d.g : Ljava/util/Set;
    //   223: invokeinterface addAll : (Ljava/util/Collection;)Z
    //   228: pop
    //   229: aload_1
    //   230: astore_2
    //   231: aload_3
    //   232: getstatic com/huawei/hms/scankit/p/h.b : Lcom/huawei/hms/scankit/p/h;
    //   235: aload_2
    //   236: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   241: pop
    //   242: aload #6
    //   244: ifnull -> 259
    //   247: aload_3
    //   248: getstatic com/huawei/hms/scankit/p/h.f : Lcom/huawei/hms/scankit/p/h;
    //   251: aload #6
    //   253: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   258: pop
    //   259: aload_3
    //   260: getstatic com/huawei/hms/scankit/p/h.h : Lcom/huawei/hms/scankit/p/h;
    //   263: aload #7
    //   265: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   270: pop
    //   271: new java/lang/StringBuilder
    //   274: dup
    //   275: invokespecial <init> : ()V
    //   278: astore_1
    //   279: aload_1
    //   280: ldc 'Hints: '
    //   282: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   285: pop
    //   286: aload_1
    //   287: aload_3
    //   288: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   291: pop
    //   292: ldc 'DecodeThread'
    //   294: aload_1
    //   295: invokevirtual toString : ()Ljava/lang/String;
    //   298: invokestatic b : (Ljava/lang/String;Ljava/lang/String;)V
    //   301: return
  }
  
  Handler a() {
    try {
      this.f.await();
    } catch (InterruptedException interruptedException) {
      a.d("exception", "InterruptedException");
    } 
    return this.d;
  }
  
  public void a(f paramf) {
    this.g = paramf;
  }
  
  public void run() {
    Looper.prepare();
    this.d = new e(this.a, this.b, this.e, this.c, this.g);
    this.f.countDown();
    Looper.loop();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\i.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */