package com.huawei.hms.ml.camera;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Message;
import android.util.Log;
import android.view.SurfaceHolder;
import com.huawei.hms.mlkit.common.ha.HianalyticsLogProvider;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;

public class CameraManager {
  private static final String CAMERA_MODULE_NAME = "MLKitCamera";
  
  private static final String TAG = "CameraManager";
  
  private d autoFocusManager;
  
  private Camera camera;
  
  private CameraSizeListener cameraSizeListener;
  
  private CameraState cameraState = CameraState.CAMERA_CLOSED;
  
  private CameraStatusListener cameraStatusListener;
  
  private b configImpl;
  
  private c exposureManager;
  
  private h hiAnalyticsThread;
  
  private boolean isHiAnalyticsThreadStarted = false;
  
  private int lastDelayTime = -1;
  
  private e meteringManager;
  
  private Camera.PictureCallback pictureCallback;
  
  private Camera.PreviewCallback previewCallback;
  
  private CameraConfig setting;
  
  private String torchStatus;
  
  private WeakReference<Context> weakContext;
  
  private f zoomManager;
  
  public CameraManager(Context paramContext, CameraConfig paramCameraConfig) {
    if (paramContext != null && paramCameraConfig != null) {
      this.weakContext = new WeakReference<Context>(paramContext);
      this.setting = paramCameraConfig;
      this.torchStatus = paramCameraConfig.getTorchMode();
      this.configImpl = new b();
      this.exposureManager = new c();
      this.zoomManager = new f();
      this.meteringManager = new e();
      this.hiAnalyticsThread = new h(paramContext);
      initialHaTimer();
      return;
    } 
    throw new IllegalArgumentException("CameraManager constructor param invalid");
  }
  
  private void closeHaTimer() {
    if (!HianalyticsLogProvider.getInstance().sdkForbiddenHiLog(this.weakContext.get())) {
      HianalyticsLogProvider.getInstance().reportAndCancelTimer("MLKitCamera");
      if (this.isHiAnalyticsThreadStarted) {
        h h1 = this.hiAnalyticsThread;
        if (h1.a != null)
          Message.obtain(h1.a, R.id.mlkit_camera_ha_quit).sendToTarget(); 
        this.isHiAnalyticsThreadStarted = false;
        return;
      } 
    } else {
      Log.w("CameraManager", "CameraManager::closeHaTimer failed");
    } 
  }
  
  private int findCameraId(int paramInt) {
    if (paramInt != 0 && paramInt != 1)
      return 0; 
    int i = Camera.getNumberOfCameras();
    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
    for (byte b1 = 0; b1 < i; b1++) {
      Camera.getCameraInfo(b1, cameraInfo);
      if (cameraInfo.facing == paramInt) {
        Log.i("CameraManager", "findCameraId: ".concat(String.valueOf(b1)));
        return b1;
      } 
    } 
    return 0;
  }
  
  private void initialHaTimer() {
    if (!HianalyticsLogProvider.getInstance().sdkForbiddenHiLog(this.weakContext.get())) {
      HianalyticsLogProvider.getInstance().initTimer("MLKitCamera");
      if (!this.isHiAnalyticsThreadStarted) {
        this.hiAnalyticsThread.start();
        this.isHiAnalyticsThreadStarted = true;
        return;
      } 
    } else {
      Log.w("CameraManager", "CameraManager::initialHaTimer failed");
    } 
  }
  
  public void cancelAutoFocus() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield autoFocusManager : Lcom/huawei/hms/ml/camera/d;
    //   6: astore_1
    //   7: aload_1
    //   8: ifnull -> 20
    //   11: aload_1
    //   12: invokevirtual b : ()V
    //   15: aload_0
    //   16: aconst_null
    //   17: putfield autoFocusManager : Lcom/huawei/hms/ml/camera/d;
    //   20: aload_0
    //   21: monitorexit
    //   22: return
    //   23: astore_1
    //   24: aload_0
    //   25: monitorexit
    //   26: aload_1
    //   27: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	23	finally
    //   11	20	23	finally
  }
  
  public void captureImage() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield setting : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   6: invokevirtual getCameraMode : ()I
    //   9: ifeq -> 23
    //   12: ldc 'CameraManager'
    //   14: ldc 'CameraManager::captureImage camera mode is not CAMERA_PICTURE_MODE'
    //   16: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   19: pop
    //   20: aload_0
    //   21: monitorexit
    //   22: return
    //   23: aload_0
    //   24: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   27: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.PREVIEW_STARTED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   30: if_acmpeq -> 44
    //   33: ldc 'CameraManager'
    //   35: ldc 'CameraManager::captureImage camera is not start preview yet'
    //   37: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   40: pop
    //   41: aload_0
    //   42: monitorexit
    //   43: return
    //   44: aload_0
    //   45: getfield camera : Landroid/hardware/Camera;
    //   48: aconst_null
    //   49: aconst_null
    //   50: aload_0
    //   51: getfield pictureCallback : Landroid/hardware/Camera$PictureCallback;
    //   54: invokevirtual takePicture : (Landroid/hardware/Camera$ShutterCallback;Landroid/hardware/Camera$PictureCallback;Landroid/hardware/Camera$PictureCallback;)V
    //   57: aload_0
    //   58: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.PREVIEW_STOPPED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   61: putfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   64: aload_0
    //   65: monitorexit
    //   66: return
    //   67: astore_1
    //   68: aload_0
    //   69: monitorexit
    //   70: aload_1
    //   71: athrow
    // Exception table:
    //   from	to	target	type
    //   2	20	67	finally
    //   23	41	67	finally
    //   44	64	67	finally
  }
  
  public CameraExposureData getCameraExposureData() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield exposureManager : Lcom/huawei/hms/ml/camera/c;
    //   6: invokevirtual a : ()Lcom/huawei/hms/ml/camera/CameraExposureData;
    //   9: astore_1
    //   10: aload_0
    //   11: monitorexit
    //   12: aload_1
    //   13: areturn
    //   14: astore_1
    //   15: aload_0
    //   16: monitorexit
    //   17: aload_1
    //   18: athrow
    // Exception table:
    //   from	to	target	type
    //   2	10	14	finally
  }
  
  public String getCameraFocusMode() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield camera : Landroid/hardware/Camera;
    //   6: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   9: invokevirtual getFocusMode : ()Ljava/lang/String;
    //   12: astore_1
    //   13: aload_0
    //   14: monitorexit
    //   15: aload_1
    //   16: areturn
    //   17: astore_1
    //   18: aload_0
    //   19: monitorexit
    //   20: aload_1
    //   21: athrow
    // Exception table:
    //   from	to	target	type
    //   2	13	17	finally
  }
  
  public CameraMeteringData getCameraMeteringData() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield meteringManager : Lcom/huawei/hms/ml/camera/e;
    //   6: invokevirtual a : ()Lcom/huawei/hms/ml/camera/CameraMeteringData;
    //   9: astore_1
    //   10: aload_0
    //   11: monitorexit
    //   12: aload_1
    //   13: areturn
    //   14: astore_1
    //   15: aload_0
    //   16: monitorexit
    //   17: aload_1
    //   18: athrow
    // Exception table:
    //   from	to	target	type
    //   2	10	14	finally
  }
  
  public int getCameraOrientation() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield setting : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   6: invokevirtual getCameraOrientation : ()I
    //   9: istore_1
    //   10: aload_0
    //   11: monitorexit
    //   12: iload_1
    //   13: ireturn
    //   14: astore_2
    //   15: aload_0
    //   16: monitorexit
    //   17: aload_2
    //   18: athrow
    // Exception table:
    //   from	to	target	type
    //   2	10	14	finally
  }
  
  public Point getCameraSize() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield configImpl : Lcom/huawei/hms/ml/camera/b;
    //   6: getfield b : Landroid/graphics/Point;
    //   9: astore_1
    //   10: aload_0
    //   11: monitorexit
    //   12: aload_1
    //   13: areturn
    //   14: astore_1
    //   15: aload_0
    //   16: monitorexit
    //   17: aload_1
    //   18: athrow
    // Exception table:
    //   from	to	target	type
    //   2	10	14	finally
  }
  
  public CameraState getCameraState() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   6: astore_1
    //   7: aload_0
    //   8: monitorexit
    //   9: aload_1
    //   10: areturn
    //   11: astore_1
    //   12: aload_0
    //   13: monitorexit
    //   14: aload_1
    //   15: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	11	finally
  }
  
  public CameraZoomData getCameraZoomData() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield zoomManager : Lcom/huawei/hms/ml/camera/f;
    //   6: invokevirtual a : ()Lcom/huawei/hms/ml/camera/CameraZoomData;
    //   9: astore_1
    //   10: aload_0
    //   11: monitorexit
    //   12: aload_1
    //   13: areturn
    //   14: astore_1
    //   15: aload_0
    //   16: monitorexit
    //   17: aload_1
    //   18: athrow
    // Exception table:
    //   from	to	target	type
    //   2	10	14	finally
  }
  
  public String getTorchStatus() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield torchStatus : Ljava/lang/String;
    //   6: astore_1
    //   7: aload_0
    //   8: monitorexit
    //   9: aload_1
    //   10: areturn
    //   11: astore_1
    //   12: aload_0
    //   13: monitorexit
    //   14: aload_1
    //   15: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	11	finally
  }
  
  public void initCamera(SurfaceHolder paramSurfaceHolder) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_1
    //   3: ifnull -> 432
    //   6: aload_0
    //   7: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   10: invokevirtual getValue : ()I
    //   13: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.CAMERA_OPENED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   16: invokevirtual getValue : ()I
    //   19: if_icmpeq -> 35
    //   22: ldc 'CameraManager'
    //   24: ldc_w 'CameraManager::initCamera camera is not opened yet'
    //   27: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   30: pop
    //   31: aload_0
    //   32: invokevirtual onResume : ()V
    //   35: aload_0
    //   36: getfield exposureManager : Lcom/huawei/hms/ml/camera/c;
    //   39: aload_0
    //   40: getfield camera : Landroid/hardware/Camera;
    //   43: invokevirtual a : (Landroid/hardware/Camera;)V
    //   46: aload_0
    //   47: getfield zoomManager : Lcom/huawei/hms/ml/camera/f;
    //   50: aload_0
    //   51: getfield camera : Landroid/hardware/Camera;
    //   54: invokevirtual a : (Landroid/hardware/Camera;)V
    //   57: aload_0
    //   58: getfield meteringManager : Lcom/huawei/hms/ml/camera/e;
    //   61: aload_0
    //   62: getfield camera : Landroid/hardware/Camera;
    //   65: invokevirtual a : (Landroid/hardware/Camera;)V
    //   68: aload_0
    //   69: getfield camera : Landroid/hardware/Camera;
    //   72: aload_1
    //   73: invokevirtual setPreviewDisplay : (Landroid/view/SurfaceHolder;)V
    //   76: aload_0
    //   77: getfield configImpl : Lcom/huawei/hms/ml/camera/b;
    //   80: astore_1
    //   81: aload_0
    //   82: getfield camera : Landroid/hardware/Camera;
    //   85: astore_3
    //   86: aload_0
    //   87: getfield setting : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   90: astore_2
    //   91: aload_3
    //   92: ifnull -> 415
    //   95: aload_2
    //   96: ifnull -> 415
    //   99: aload_3
    //   100: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   103: astore #5
    //   105: aload_1
    //   106: aload_2
    //   107: putfield a : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   110: aload_1
    //   111: aload #5
    //   113: aload_2
    //   114: invokevirtual getCameraExpectSize : ()Landroid/graphics/Point;
    //   117: iconst_0
    //   118: invokestatic a : (Landroid/hardware/Camera$Parameters;Landroid/graphics/Point;Z)Landroid/graphics/Point;
    //   121: putfield b : Landroid/graphics/Point;
    //   124: new java/lang/StringBuilder
    //   127: astore #4
    //   129: aload #4
    //   131: ldc_w 'initCameraParameters previewCameraSize: '
    //   134: invokespecial <init> : (Ljava/lang/String;)V
    //   137: aload #4
    //   139: aload_1
    //   140: getfield b : Landroid/graphics/Point;
    //   143: invokevirtual toString : ()Ljava/lang/String;
    //   146: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   149: pop
    //   150: ldc 'CameraManager'
    //   152: aload #4
    //   154: invokevirtual toString : ()Ljava/lang/String;
    //   157: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)I
    //   160: pop
    //   161: aload_2
    //   162: invokevirtual getCameraMode : ()I
    //   165: ifne -> 215
    //   168: aload_1
    //   169: aload #5
    //   171: aload_2
    //   172: invokevirtual getCameraExpectSize : ()Landroid/graphics/Point;
    //   175: iconst_1
    //   176: invokestatic a : (Landroid/hardware/Camera$Parameters;Landroid/graphics/Point;Z)Landroid/graphics/Point;
    //   179: putfield c : Landroid/graphics/Point;
    //   182: new java/lang/StringBuilder
    //   185: astore_2
    //   186: aload_2
    //   187: ldc_w 'initCameraParameters pictureCameraSize: '
    //   190: invokespecial <init> : (Ljava/lang/String;)V
    //   193: aload_2
    //   194: aload_1
    //   195: getfield c : Landroid/graphics/Point;
    //   198: invokevirtual toString : ()Ljava/lang/String;
    //   201: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   204: pop
    //   205: ldc 'CameraManager'
    //   207: aload_2
    //   208: invokevirtual toString : ()Ljava/lang/String;
    //   211: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)I
    //   214: pop
    //   215: aload_1
    //   216: getfield b : Landroid/graphics/Point;
    //   219: astore #5
    //   221: aload_1
    //   222: getfield c : Landroid/graphics/Point;
    //   225: astore_2
    //   226: aload_1
    //   227: getfield a : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   230: ifnull -> 369
    //   233: aload_3
    //   234: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   237: astore #4
    //   239: aload #4
    //   241: aload #5
    //   243: getfield x : I
    //   246: aload #5
    //   248: getfield y : I
    //   251: invokevirtual setPreviewSize : (II)V
    //   254: aload_1
    //   255: getfield a : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   258: invokevirtual getCameraMode : ()I
    //   261: ifne -> 277
    //   264: aload #4
    //   266: aload_2
    //   267: getfield x : I
    //   270: aload_2
    //   271: getfield y : I
    //   274: invokevirtual setPictureSize : (II)V
    //   277: aload_1
    //   278: getfield a : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   281: ifnull -> 326
    //   284: aload_1
    //   285: getfield a : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   288: invokevirtual getTorchMode : ()Ljava/lang/String;
    //   291: astore_2
    //   292: aload_2
    //   293: astore_1
    //   294: aload_2
    //   295: ldc_w 'off'
    //   298: invokevirtual equals : (Ljava/lang/Object;)Z
    //   301: ifne -> 320
    //   304: aload_2
    //   305: astore_1
    //   306: aload_2
    //   307: ldc_w 'torch'
    //   310: invokevirtual equals : (Ljava/lang/Object;)Z
    //   313: ifne -> 320
    //   316: ldc_w 'off'
    //   319: astore_1
    //   320: aload #4
    //   322: aload_1
    //   323: invokevirtual setFlashMode : (Ljava/lang/String;)V
    //   326: aload #4
    //   328: invokestatic a : (Landroid/hardware/Camera$Parameters;)V
    //   331: aload #4
    //   333: invokevirtual isZoomSupported : ()Z
    //   336: ifeq -> 348
    //   339: aload #4
    //   341: iconst_1
    //   342: invokevirtual setZoom : (I)V
    //   345: goto -> 357
    //   348: ldc 'CameraManager'
    //   350: ldc_w 'initCameraParameters::setDefaultZoom not support zoom'
    //   353: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   356: pop
    //   357: aload #4
    //   359: iconst_1
    //   360: invokevirtual setRecordingHint : (Z)V
    //   363: aload_3
    //   364: aload #4
    //   366: invokevirtual setParameters : (Landroid/hardware/Camera$Parameters;)V
    //   369: aload_0
    //   370: getfield camera : Landroid/hardware/Camera;
    //   373: aload_0
    //   374: getfield setting : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   377: invokevirtual getCameraOrientation : ()I
    //   380: invokevirtual setDisplayOrientation : (I)V
    //   383: aload_0
    //   384: getfield cameraSizeListener : Lcom/huawei/hms/ml/camera/CameraManager$CameraSizeListener;
    //   387: astore_1
    //   388: aload_1
    //   389: ifnull -> 405
    //   392: aload_1
    //   393: aload_0
    //   394: getfield configImpl : Lcom/huawei/hms/ml/camera/b;
    //   397: getfield b : Landroid/graphics/Point;
    //   400: invokeinterface postPreviewSize : (Landroid/graphics/Point;)V
    //   405: aload_0
    //   406: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.CAMERA_INITIALED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   409: putfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   412: aload_0
    //   413: monitorexit
    //   414: return
    //   415: new java/lang/IllegalArgumentException
    //   418: astore_1
    //   419: aload_1
    //   420: ldc_w 'initCameraParameters param is invalid'
    //   423: invokespecial <init> : (Ljava/lang/String;)V
    //   426: aload_1
    //   427: athrow
    //   428: astore_1
    //   429: goto -> 445
    //   432: new java/lang/IllegalArgumentException
    //   435: astore_1
    //   436: aload_1
    //   437: ldc_w 'CameraManager::initCamera SurfaceHolder is null'
    //   440: invokespecial <init> : (Ljava/lang/String;)V
    //   443: aload_1
    //   444: athrow
    //   445: aload_0
    //   446: monitorexit
    //   447: aload_1
    //   448: athrow
    // Exception table:
    //   from	to	target	type
    //   6	35	428	finally
    //   35	91	428	finally
    //   99	215	428	finally
    //   215	277	428	finally
    //   277	292	428	finally
    //   294	304	428	finally
    //   306	316	428	finally
    //   320	326	428	finally
    //   326	345	428	finally
    //   348	357	428	finally
    //   357	369	428	finally
    //   369	388	428	finally
    //   392	405	428	finally
    //   405	412	428	finally
    //   415	428	428	finally
    //   432	445	428	finally
  }
  
  public void initScanCamera(SurfaceHolder paramSurfaceHolder) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: aload_1
    //   4: invokevirtual initCamera : (Landroid/view/SurfaceHolder;)V
    //   7: aload_0
    //   8: monitorexit
    //   9: return
    //   10: astore_1
    //   11: aload_0
    //   12: monitorexit
    //   13: aload_1
    //   14: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	10	finally
  }
  
  public boolean isSupportZoom() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield zoomManager : Lcom/huawei/hms/ml/camera/f;
    //   6: invokevirtual b : ()Z
    //   9: istore_1
    //   10: aload_0
    //   11: monitorexit
    //   12: iload_1
    //   13: ireturn
    //   14: astore_2
    //   15: aload_0
    //   16: monitorexit
    //   17: aload_2
    //   18: athrow
    // Exception table:
    //   from	to	target	type
    //   2	10	14	finally
  }
  
  public void onDestroy() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   6: invokevirtual getValue : ()I
    //   9: istore_2
    //   10: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.CAMERA_OPENED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   13: invokevirtual getValue : ()I
    //   16: istore_1
    //   17: iload_2
    //   18: iload_1
    //   19: if_icmpge -> 25
    //   22: aload_0
    //   23: monitorexit
    //   24: return
    //   25: aload_0
    //   26: invokespecial closeHaTimer : ()V
    //   29: aload_0
    //   30: monitorexit
    //   31: return
    //   32: astore_3
    //   33: aload_0
    //   34: monitorexit
    //   35: aload_3
    //   36: athrow
    // Exception table:
    //   from	to	target	type
    //   2	17	32	finally
    //   25	29	32	finally
  }
  
  public void onPause() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   6: invokevirtual getValue : ()I
    //   9: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.PREVIEW_STARTED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   12: invokevirtual getValue : ()I
    //   15: if_icmpne -> 33
    //   18: aload_0
    //   19: invokevirtual cancelAutoFocus : ()V
    //   22: aload_0
    //   23: invokevirtual stopPreview : ()V
    //   26: aload_0
    //   27: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.PREVIEW_STOPPED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   30: putfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   33: aload_0
    //   34: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   37: invokevirtual getValue : ()I
    //   40: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.CAMERA_OPENED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   43: invokevirtual getValue : ()I
    //   46: if_icmplt -> 83
    //   49: aload_0
    //   50: getfield camera : Landroid/hardware/Camera;
    //   53: invokevirtual release : ()V
    //   56: aload_0
    //   57: aconst_null
    //   58: putfield camera : Landroid/hardware/Camera;
    //   61: aload_0
    //   62: getfield cameraStatusListener : Lcom/huawei/hms/ml/camera/CameraManager$CameraStatusListener;
    //   65: astore_1
    //   66: aload_1
    //   67: ifnull -> 76
    //   70: aload_1
    //   71: invokeinterface onClosed : ()V
    //   76: aload_0
    //   77: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.CAMERA_CLOSED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   80: putfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   83: aload_0
    //   84: monitorexit
    //   85: return
    //   86: astore_1
    //   87: aload_0
    //   88: monitorexit
    //   89: aload_1
    //   90: athrow
    // Exception table:
    //   from	to	target	type
    //   2	33	86	finally
    //   33	66	86	finally
    //   70	76	86	finally
    //   76	83	86	finally
  }
  
  public void onResume() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   6: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.CAMERA_CLOSED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   9: if_acmpeq -> 29
    //   12: aload_0
    //   13: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   16: astore_2
    //   17: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.PREVIEW_STOPPED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   20: astore_1
    //   21: aload_2
    //   22: aload_1
    //   23: if_acmpeq -> 29
    //   26: aload_0
    //   27: monitorexit
    //   28: return
    //   29: aload_0
    //   30: aload_0
    //   31: getfield setting : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   34: invokevirtual getCameraFacing : ()I
    //   37: invokespecial findCameraId : (I)I
    //   40: invokestatic open : (I)Landroid/hardware/Camera;
    //   43: astore_1
    //   44: aload_0
    //   45: aload_1
    //   46: putfield camera : Landroid/hardware/Camera;
    //   49: aload_1
    //   50: ifnonnull -> 80
    //   53: ldc 'CameraManager'
    //   55: ldc_w 'CameraManager::initCamera failed'
    //   58: invokestatic e : (Ljava/lang/String;Ljava/lang/String;)I
    //   61: pop
    //   62: aload_0
    //   63: getfield cameraStatusListener : Lcom/huawei/hms/ml/camera/CameraManager$CameraStatusListener;
    //   66: astore_1
    //   67: aload_1
    //   68: ifnull -> 102
    //   71: aload_1
    //   72: invokeinterface onFailed : ()V
    //   77: aload_0
    //   78: monitorexit
    //   79: return
    //   80: aload_0
    //   81: getfield cameraStatusListener : Lcom/huawei/hms/ml/camera/CameraManager$CameraStatusListener;
    //   84: astore_1
    //   85: aload_1
    //   86: ifnull -> 95
    //   89: aload_1
    //   90: invokeinterface onOpened : ()V
    //   95: aload_0
    //   96: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.CAMERA_OPENED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   99: putfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   102: aload_0
    //   103: monitorexit
    //   104: return
    //   105: astore_1
    //   106: aload_0
    //   107: monitorexit
    //   108: aload_1
    //   109: athrow
    // Exception table:
    //   from	to	target	type
    //   2	21	105	finally
    //   29	49	105	finally
    //   53	67	105	finally
    //   71	77	105	finally
    //   80	85	105	finally
    //   89	95	105	finally
    //   95	102	105	finally
  }
  
  public void preSetCameraCallback() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   6: invokevirtual getValue : ()I
    //   9: istore_1
    //   10: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.CAMERA_OPENED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   13: invokevirtual getValue : ()I
    //   16: istore_2
    //   17: iload_1
    //   18: iload_2
    //   19: if_icmpge -> 25
    //   22: aload_0
    //   23: monitorexit
    //   24: return
    //   25: aload_0
    //   26: getfield setting : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   29: invokevirtual getCameraMode : ()I
    //   32: ifeq -> 56
    //   35: aload_0
    //   36: getfield camera : Landroid/hardware/Camera;
    //   39: astore #4
    //   41: new com/huawei/hms/ml/camera/CameraManager$NativePreviewCallback
    //   44: astore_3
    //   45: aload_3
    //   46: aconst_null
    //   47: invokespecial <init> : (Lcom/huawei/hms/ml/camera/CameraManager$1;)V
    //   50: aload #4
    //   52: aload_3
    //   53: invokevirtual setPreviewCallback : (Landroid/hardware/Camera$PreviewCallback;)V
    //   56: aload_0
    //   57: monitorexit
    //   58: return
    //   59: astore_3
    //   60: aload_0
    //   61: monitorexit
    //   62: aload_3
    //   63: athrow
    // Exception table:
    //   from	to	target	type
    //   2	17	59	finally
    //   25	56	59	finally
  }
  
  public void requestFocus(int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   6: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.PREVIEW_STARTED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   9: if_acmpeq -> 24
    //   12: ldc 'CameraManager'
    //   14: ldc_w 'CameraManager::requestFocus camera is not start preview yet'
    //   17: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   20: pop
    //   21: aload_0
    //   22: monitorexit
    //   23: return
    //   24: aload_0
    //   25: getfield lastDelayTime : I
    //   28: istore_2
    //   29: iload_1
    //   30: iload_2
    //   31: if_icmpne -> 37
    //   34: aload_0
    //   35: monitorexit
    //   36: return
    //   37: aload_0
    //   38: iload_1
    //   39: putfield lastDelayTime : I
    //   42: aload_0
    //   43: getfield autoFocusManager : Lcom/huawei/hms/ml/camera/d;
    //   46: astore_3
    //   47: aload_3
    //   48: ifnonnull -> 83
    //   51: new com/huawei/hms/ml/camera/d
    //   54: astore_3
    //   55: aload_3
    //   56: aload_0
    //   57: getfield camera : Landroid/hardware/Camera;
    //   60: invokespecial <init> : (Landroid/hardware/Camera;)V
    //   63: aload_0
    //   64: aload_3
    //   65: putfield autoFocusManager : Lcom/huawei/hms/ml/camera/d;
    //   68: aload_3
    //   69: iload_1
    //   70: invokevirtual a : (I)V
    //   73: aload_0
    //   74: getfield autoFocusManager : Lcom/huawei/hms/ml/camera/d;
    //   77: invokevirtual a : ()V
    //   80: aload_0
    //   81: monitorexit
    //   82: return
    //   83: aload_3
    //   84: iload_1
    //   85: invokevirtual a : (I)V
    //   88: aload_0
    //   89: monitorexit
    //   90: return
    //   91: astore_3
    //   92: aload_0
    //   93: monitorexit
    //   94: aload_3
    //   95: athrow
    // Exception table:
    //   from	to	target	type
    //   2	21	91	finally
    //   24	29	91	finally
    //   37	47	91	finally
    //   51	80	91	finally
    //   83	88	91	finally
  }
  
  public void requestPreviewFrame() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   6: invokevirtual getValue : ()I
    //   9: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.PREVIEW_STARTED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   12: invokevirtual getValue : ()I
    //   15: if_icmpge -> 30
    //   18: ldc 'CameraManager'
    //   20: ldc_w 'CameraManager::requestPreviewFrame camera is not start preview yet'
    //   23: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   26: pop
    //   27: aload_0
    //   28: monitorexit
    //   29: return
    //   30: aload_0
    //   31: getfield setting : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   34: invokevirtual getCameraMode : ()I
    //   37: iconst_1
    //   38: if_icmpne -> 81
    //   41: ldc 'CameraManager'
    //   43: ldc_w 'CameraManager::requestPreviewFrame PREVIEW_ONE_SHOT'
    //   46: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)I
    //   49: pop
    //   50: aload_0
    //   51: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   54: astore_1
    //   55: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.PREVIEW_STOPPED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   58: astore_2
    //   59: aload_1
    //   60: aload_2
    //   61: if_acmpne -> 67
    //   64: aload_0
    //   65: monitorexit
    //   66: return
    //   67: aload_0
    //   68: getfield camera : Landroid/hardware/Camera;
    //   71: aload_0
    //   72: getfield previewCallback : Landroid/hardware/Camera$PreviewCallback;
    //   75: invokevirtual setOneShotPreviewCallback : (Landroid/hardware/Camera$PreviewCallback;)V
    //   78: aload_0
    //   79: monitorexit
    //   80: return
    //   81: aload_0
    //   82: getfield setting : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   85: invokevirtual getCameraMode : ()I
    //   88: ifne -> 117
    //   91: ldc 'CameraManager'
    //   93: ldc_w 'CameraManager::requestPreviewFrame PICTURE_MODE'
    //   96: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)I
    //   99: pop
    //   100: aload_0
    //   101: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   104: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.PREVIEW_STOPPED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   107: if_acmpne -> 177
    //   110: aload_0
    //   111: invokevirtual startPreview : ()V
    //   114: aload_0
    //   115: monitorexit
    //   116: return
    //   117: aload_0
    //   118: getfield setting : Lcom/huawei/hms/ml/camera/CameraConfig;
    //   121: invokevirtual getCameraMode : ()I
    //   124: iconst_2
    //   125: if_icmpne -> 168
    //   128: ldc 'CameraManager'
    //   130: ldc_w 'CameraManager::requestPreviewFrame PREVIEW_MULTI_SHOT'
    //   133: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)I
    //   136: pop
    //   137: aload_0
    //   138: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   141: astore_2
    //   142: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.PREVIEW_STOPPED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   145: astore_1
    //   146: aload_2
    //   147: aload_1
    //   148: if_acmpne -> 154
    //   151: aload_0
    //   152: monitorexit
    //   153: return
    //   154: aload_0
    //   155: getfield camera : Landroid/hardware/Camera;
    //   158: aload_0
    //   159: getfield previewCallback : Landroid/hardware/Camera$PreviewCallback;
    //   162: invokevirtual setPreviewCallback : (Landroid/hardware/Camera$PreviewCallback;)V
    //   165: aload_0
    //   166: monitorexit
    //   167: return
    //   168: ldc 'CameraManager'
    //   170: ldc_w 'CameraManager::requestPreviewFrame unknown mode'
    //   173: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   176: pop
    //   177: aload_0
    //   178: monitorexit
    //   179: return
    //   180: astore_1
    //   181: aload_0
    //   182: monitorexit
    //   183: aload_1
    //   184: athrow
    // Exception table:
    //   from	to	target	type
    //   2	27	180	finally
    //   30	59	180	finally
    //   67	78	180	finally
    //   81	114	180	finally
    //   117	146	180	finally
    //   154	165	180	finally
    //   168	177	180	finally
  }
  
  public void setCameraExposureValue(int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield exposureManager : Lcom/huawei/hms/ml/camera/c;
    //   6: iload_1
    //   7: invokevirtual a : (I)V
    //   10: aload_0
    //   11: monitorexit
    //   12: return
    //   13: astore_2
    //   14: aload_0
    //   15: monitorexit
    //   16: aload_2
    //   17: athrow
    // Exception table:
    //   from	to	target	type
    //   2	10	13	finally
  }
  
  public void setCameraMeteringArea(List<CameraMeteringData.Area> paramList) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield meteringManager : Lcom/huawei/hms/ml/camera/e;
    //   6: aload_1
    //   7: invokevirtual a : (Ljava/util/List;)V
    //   10: aload_0
    //   11: monitorexit
    //   12: return
    //   13: astore_1
    //   14: aload_0
    //   15: monitorexit
    //   16: aload_1
    //   17: athrow
    // Exception table:
    //   from	to	target	type
    //   2	10	13	finally
  }
  
  public void setCameraSizeListener(CameraSizeListener paramCameraSizeListener) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_1
    //   3: ifnull -> 18
    //   6: aload_0
    //   7: aload_1
    //   8: putfield cameraSizeListener : Lcom/huawei/hms/ml/camera/CameraManager$CameraSizeListener;
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: astore_1
    //   15: goto -> 31
    //   18: new java/lang/IllegalArgumentException
    //   21: astore_1
    //   22: aload_1
    //   23: ldc_w 'CameraManager::setCameraSizeListener param invalid'
    //   26: invokespecial <init> : (Ljava/lang/String;)V
    //   29: aload_1
    //   30: athrow
    //   31: aload_0
    //   32: monitorexit
    //   33: aload_1
    //   34: athrow
    // Exception table:
    //   from	to	target	type
    //   6	11	14	finally
    //   18	31	14	finally
  }
  
  public void setCameraStatusListener(CameraStatusListener paramCameraStatusListener) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_1
    //   3: ifnull -> 18
    //   6: aload_0
    //   7: aload_1
    //   8: putfield cameraStatusListener : Lcom/huawei/hms/ml/camera/CameraManager$CameraStatusListener;
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: astore_1
    //   15: goto -> 31
    //   18: new java/lang/IllegalArgumentException
    //   21: astore_1
    //   22: aload_1
    //   23: ldc_w 'CameraManager::setCameraStatusListener param invalid'
    //   26: invokespecial <init> : (Ljava/lang/String;)V
    //   29: aload_1
    //   30: athrow
    //   31: aload_0
    //   32: monitorexit
    //   33: aload_1
    //   34: athrow
    // Exception table:
    //   from	to	target	type
    //   6	11	14	finally
    //   18	31	14	finally
  }
  
  public void setCameraZoomValue(int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield zoomManager : Lcom/huawei/hms/ml/camera/f;
    //   6: iload_1
    //   7: invokevirtual a : (I)V
    //   10: aload_0
    //   11: monitorexit
    //   12: return
    //   13: astore_2
    //   14: aload_0
    //   15: monitorexit
    //   16: aload_2
    //   17: athrow
    // Exception table:
    //   from	to	target	type
    //   2	10	13	finally
  }
  
  public void setFrameCallback(FrameCallback paramFrameCallback) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_1
    //   3: ifnull -> 31
    //   6: new com/huawei/hms/ml/camera/j
    //   9: astore_2
    //   10: aload_2
    //   11: aload_0
    //   12: getfield hiAnalyticsThread : Lcom/huawei/hms/ml/camera/h;
    //   15: aload_1
    //   16: invokespecial <init> : (Lcom/huawei/hms/ml/camera/h;Lcom/huawei/hms/ml/camera/CameraManager$FrameCallback;)V
    //   19: aload_0
    //   20: aload_2
    //   21: putfield previewCallback : Landroid/hardware/Camera$PreviewCallback;
    //   24: aload_0
    //   25: monitorexit
    //   26: return
    //   27: astore_1
    //   28: goto -> 44
    //   31: new java/lang/IllegalArgumentException
    //   34: astore_1
    //   35: aload_1
    //   36: ldc_w 'CameraManager::setFrameCallback param invalid'
    //   39: invokespecial <init> : (Ljava/lang/String;)V
    //   42: aload_1
    //   43: athrow
    //   44: aload_0
    //   45: monitorexit
    //   46: aload_1
    //   47: athrow
    // Exception table:
    //   from	to	target	type
    //   6	24	27	finally
    //   31	44	27	finally
  }
  
  public void setImageCallback(ImageCallback paramImageCallback) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_1
    //   3: ifnull -> 31
    //   6: new com/huawei/hms/ml/camera/i
    //   9: astore_2
    //   10: aload_2
    //   11: aload_0
    //   12: getfield hiAnalyticsThread : Lcom/huawei/hms/ml/camera/h;
    //   15: aload_1
    //   16: invokespecial <init> : (Lcom/huawei/hms/ml/camera/h;Lcom/huawei/hms/ml/camera/CameraManager$ImageCallback;)V
    //   19: aload_0
    //   20: aload_2
    //   21: putfield pictureCallback : Landroid/hardware/Camera$PictureCallback;
    //   24: aload_0
    //   25: monitorexit
    //   26: return
    //   27: astore_1
    //   28: goto -> 44
    //   31: new java/lang/IllegalArgumentException
    //   34: astore_1
    //   35: aload_1
    //   36: ldc_w 'CameraManager::setImageCallback param invalid'
    //   39: invokespecial <init> : (Ljava/lang/String;)V
    //   42: aload_1
    //   43: athrow
    //   44: aload_0
    //   45: monitorexit
    //   46: aload_1
    //   47: athrow
    // Exception table:
    //   from	to	target	type
    //   6	24	27	finally
    //   31	44	27	finally
  }
  
  public void setTorchStatus(String paramString) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield camera : Landroid/hardware/Camera;
    //   6: astore_3
    //   7: aload_3
    //   8: ifnonnull -> 14
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: ldc_w 'off'
    //   17: aload_1
    //   18: invokevirtual equals : (Ljava/lang/Object;)Z
    //   21: ifne -> 39
    //   24: ldc_w 'torch'
    //   27: aload_1
    //   28: invokevirtual equals : (Ljava/lang/Object;)Z
    //   31: istore_2
    //   32: iload_2
    //   33: ifne -> 39
    //   36: aload_0
    //   37: monitorexit
    //   38: return
    //   39: aload_0
    //   40: getfield camera : Landroid/hardware/Camera;
    //   43: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   46: astore_3
    //   47: aload_3
    //   48: aload_1
    //   49: invokevirtual setFlashMode : (Ljava/lang/String;)V
    //   52: aload_0
    //   53: getfield camera : Landroid/hardware/Camera;
    //   56: aload_3
    //   57: invokevirtual setParameters : (Landroid/hardware/Camera$Parameters;)V
    //   60: aload_0
    //   61: aload_1
    //   62: putfield torchStatus : Ljava/lang/String;
    //   65: aload_0
    //   66: monitorexit
    //   67: return
    //   68: astore_1
    //   69: aload_0
    //   70: monitorexit
    //   71: aload_1
    //   72: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	68	finally
    //   14	32	68	finally
    //   39	65	68	finally
  }
  
  public void startPreview() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   6: invokevirtual getValue : ()I
    //   9: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.CAMERA_INITIALED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   12: invokevirtual getValue : ()I
    //   15: if_icmpge -> 30
    //   18: ldc 'CameraManager'
    //   20: ldc_w 'CameraManager::startPreview camera is not initialed yet'
    //   23: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   26: pop
    //   27: aload_0
    //   28: monitorexit
    //   29: return
    //   30: aload_0
    //   31: getfield camera : Landroid/hardware/Camera;
    //   34: invokevirtual startPreview : ()V
    //   37: aload_0
    //   38: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.PREVIEW_STARTED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   41: putfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   44: aload_0
    //   45: monitorexit
    //   46: return
    //   47: astore_1
    //   48: aload_0
    //   49: monitorexit
    //   50: aload_1
    //   51: athrow
    // Exception table:
    //   from	to	target	type
    //   2	27	47	finally
    //   30	44	47	finally
  }
  
  public void stopPreview() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   6: invokevirtual getValue : ()I
    //   9: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.PREVIEW_STARTED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   12: invokevirtual getValue : ()I
    //   15: if_icmpge -> 30
    //   18: ldc 'CameraManager'
    //   20: ldc_w 'CameraManager::startPreview camera is not startPreview yet'
    //   23: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   26: pop
    //   27: aload_0
    //   28: monitorexit
    //   29: return
    //   30: aload_0
    //   31: getfield camera : Landroid/hardware/Camera;
    //   34: invokevirtual stopPreview : ()V
    //   37: aload_0
    //   38: getstatic com/huawei/hms/ml/camera/CameraManager$CameraState.PREVIEW_STOPPED : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   41: putfield cameraState : Lcom/huawei/hms/ml/camera/CameraManager$CameraState;
    //   44: aload_0
    //   45: monitorexit
    //   46: return
    //   47: astore_1
    //   48: aload_0
    //   49: monitorexit
    //   50: aload_1
    //   51: athrow
    // Exception table:
    //   from	to	target	type
    //   2	27	47	finally
    //   30	44	47	finally
  }
  
  public static interface CameraSizeListener {
    void postPreviewSize(Point param1Point);
  }
  
  public enum CameraState {
    CAMERA_CLOSED, CAMERA_INITIALED, CAMERA_OPENED, PREVIEW_STARTED, PREVIEW_STOPPED;
    
    private static final CameraState[] $VALUES;
    
    private final int value;
    
    static {
      CameraState cameraState1 = new CameraState("CAMERA_CLOSED", 0, 1);
      CAMERA_CLOSED = cameraState1;
      CameraState cameraState3 = new CameraState("CAMERA_OPENED", 1, 2);
      CAMERA_OPENED = cameraState3;
      CameraState cameraState2 = new CameraState("CAMERA_INITIALED", 2, 3);
      CAMERA_INITIALED = cameraState2;
      CameraState cameraState5 = new CameraState("PREVIEW_STARTED", 3, 4);
      PREVIEW_STARTED = cameraState5;
      CameraState cameraState4 = new CameraState("PREVIEW_STOPPED", 4, 5);
      PREVIEW_STOPPED = cameraState4;
      $VALUES = new CameraState[] { cameraState1, cameraState3, cameraState2, cameraState5, cameraState4 };
    }
    
    CameraState(int param1Int1) {
      this.value = param1Int1;
    }
    
    public final int getValue() {
      return this.value;
    }
  }
  
  public static interface CameraStatusListener {
    void onClosed();
    
    void onFailed();
    
    void onOpened();
  }
  
  public static interface FrameCallback {
    void onFrame(byte[] param1ArrayOfbyte);
  }
  
  public static interface ImageCallback {
    void onImage(byte[] param1ArrayOfbyte);
  }
  
  static class NativePreviewCallback implements Camera.PreviewCallback {
    private NativePreviewCallback() {}
    
    public void onPreviewFrame(byte[] param1ArrayOfbyte, Camera param1Camera) {}
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\CameraManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */