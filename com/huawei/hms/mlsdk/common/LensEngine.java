package com.huawei.hms.mlsdk.common;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import com.huawei.hms.common.size.Size;
import com.huawei.hms.mlsdk.common.internal.client.SmartLog;
import com.huawei.hms.mlsdk.common.lens.LensRequest;
import com.huawei.hms.mlsdk.common.lens.LensResponse;
import com.huawei.hms.mlsdk.common.lens.MLLensSelector;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.IdentityHashMap;
import java.util.Map;

public class LensEngine {
  public static final int BACK_LENS = 0;
  
  public static final int FRONT_LENS = 1;
  
  private Map<byte[], FrameMetadataHolder> a = (Map)new IdentityHashMap<byte, FrameMetadataHolder>();
  
  private Context b;
  
  private LensRequest c;
  
  private MLLensSelector d;
  
  private LensResponse e;
  
  private Map<byte[], ByteBuffer> f = (Map)new IdentityHashMap<byte, ByteBuffer>();
  
  private Thread g;
  
  private LensAnalyzerRunable h;
  
  private LensEngine() {}
  
  private LensEngine a(SurfaceWrapper paramSurfaceWrapper) throws IOException {
    LensResponse lensResponse = this.e;
    if (lensResponse != null && lensResponse.getLens() != null)
      return this; 
    lensResponse = this.d.selectLens(this.b, this.c);
    this.e = lensResponse;
    if (lensResponse != null && lensResponse.getLens() != null) {
      this.e.getLens().setPreviewCallbackWithBuffer(new LensPreviewer((byte)0));
      Camera camera = this.e.getLens();
      Camera.Parameters parameters = camera.getParameters();
      for (byte b = 0; b < 4; b++) {
        byte[] arrayOfByte = a(new Size((parameters.getPreviewSize()).width, (parameters.getPreviewSize()).height));
        FrameMetadataHolder frameMetadataHolder = new FrameMetadataHolder((byte)0);
        frameMetadataHolder.width = (parameters.getPreviewSize()).width;
        frameMetadataHolder.height = (parameters.getPreviewSize()).height;
        frameMetadataHolder.quadrant = this.e.getQuadrant();
        frameMetadataHolder.facing = this.c.getLensType();
        this.a.put(arrayOfByte, frameMetadataHolder);
        camera.addCallbackBuffer(arrayOfByte);
      } 
      if (paramSurfaceWrapper.getSurfaceType() == 1) {
        camera.setPreviewDisplay(paramSurfaceWrapper.getSurfaceHolder());
      } else {
        camera.setPreviewTexture(paramSurfaceWrapper.getSurfaceTexture());
      } 
      camera.startPreview();
      this.g = new Thread(this.h);
      this.h.setActive(true);
      this.g.start();
      return this;
    } 
    throw new IOException("Failed to select a suitable lens");
  }
  
  private byte[] a(Size paramSize) {
    int i = ImageFormat.getBitsPerPixel(17);
    byte[] arrayOfByte = new byte[(int)Math.ceil((paramSize.getHeight() * paramSize.getWidth() * i) / 8.0D) + 1];
    ByteBuffer byteBuffer = ByteBuffer.wrap(arrayOfByte);
    if (byteBuffer.hasArray() && byteBuffer.array() == arrayOfByte) {
      this.f.put(arrayOfByte, byteBuffer);
      return arrayOfByte;
    } 
    throw new IllegalStateException("Failed to create frame buffer with specified size.");
  }
  
  public void close() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield h : Lcom/huawei/hms/mlsdk/common/LensEngine$LensAnalyzerRunable;
    //   6: iconst_0
    //   7: invokevirtual setActive : (Z)V
    //   10: aload_0
    //   11: getfield g : Ljava/lang/Thread;
    //   14: astore_1
    //   15: aload_1
    //   16: ifnull -> 41
    //   19: aload_1
    //   20: invokevirtual join : ()V
    //   23: goto -> 36
    //   26: astore_1
    //   27: ldc_w 'LensEngine'
    //   30: ldc_w 'Analyse thread interrupted.'
    //   33: invokestatic e : (Ljava/lang/String;Ljava/lang/String;)V
    //   36: aload_0
    //   37: aconst_null
    //   38: putfield g : Ljava/lang/Thread;
    //   41: aload_0
    //   42: getfield e : Lcom/huawei/hms/mlsdk/common/lens/LensResponse;
    //   45: invokevirtual getLens : ()Landroid/hardware/Camera;
    //   48: astore_1
    //   49: aload_1
    //   50: ifnull -> 108
    //   53: aload_1
    //   54: invokevirtual stopPreview : ()V
    //   57: aload_1
    //   58: aconst_null
    //   59: invokevirtual setPreviewCallbackWithBuffer : (Landroid/hardware/Camera$PreviewCallback;)V
    //   62: getstatic android/os/Build$VERSION.SDK_INT : I
    //   65: bipush #11
    //   67: if_icmplt -> 78
    //   70: aload_1
    //   71: aconst_null
    //   72: invokevirtual setPreviewTexture : (Landroid/graphics/SurfaceTexture;)V
    //   75: goto -> 96
    //   78: aload_1
    //   79: aconst_null
    //   80: invokevirtual setPreviewDisplay : (Landroid/view/SurfaceHolder;)V
    //   83: goto -> 96
    //   86: astore_2
    //   87: ldc_w 'LensEngine'
    //   90: ldc_w 'Failed to stop lens'
    //   93: invokestatic e : (Ljava/lang/String;Ljava/lang/String;)V
    //   96: aload_1
    //   97: invokevirtual release : ()V
    //   100: aload_0
    //   101: getfield e : Lcom/huawei/hms/mlsdk/common/lens/LensResponse;
    //   104: aconst_null
    //   105: invokevirtual setLens : (Landroid/hardware/Camera;)V
    //   108: aload_0
    //   109: getfield f : Ljava/util/Map;
    //   112: invokeinterface clear : ()V
    //   117: aload_0
    //   118: monitorexit
    //   119: return
    //   120: astore_1
    //   121: aload_0
    //   122: monitorexit
    //   123: aload_1
    //   124: athrow
    // Exception table:
    //   from	to	target	type
    //   2	15	120	finally
    //   19	23	26	java/lang/InterruptedException
    //   19	23	120	finally
    //   27	36	120	finally
    //   36	41	120	finally
    //   41	49	120	finally
    //   53	62	120	finally
    //   62	75	86	java/io/IOException
    //   62	75	120	finally
    //   78	83	86	java/io/IOException
    //   78	83	120	finally
    //   87	96	120	finally
    //   96	108	120	finally
    //   108	117	120	finally
  }
  
  public int doZoom(float paramFloat) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield e : Lcom/huawei/hms/mlsdk/common/lens/LensResponse;
    //   6: invokevirtual getLens : ()Landroid/hardware/Camera;
    //   9: astore #6
    //   11: iconst_0
    //   12: istore_2
    //   13: aload #6
    //   15: ifnonnull -> 22
    //   18: aload_0
    //   19: monitorexit
    //   20: iconst_0
    //   21: ireturn
    //   22: aload_0
    //   23: getfield e : Lcom/huawei/hms/mlsdk/common/lens/LensResponse;
    //   26: invokevirtual getLens : ()Landroid/hardware/Camera;
    //   29: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   32: astore #6
    //   34: aload #6
    //   36: invokevirtual isZoomSupported : ()Z
    //   39: istore #5
    //   41: iload #5
    //   43: ifne -> 50
    //   46: aload_0
    //   47: monitorexit
    //   48: iconst_0
    //   49: ireturn
    //   50: aload #6
    //   52: invokevirtual getMaxZoom : ()I
    //   55: istore_3
    //   56: aload #6
    //   58: invokevirtual getZoom : ()I
    //   61: iconst_1
    //   62: iadd
    //   63: istore #4
    //   65: fload_1
    //   66: fconst_1
    //   67: fcmpl
    //   68: ifle -> 87
    //   71: iload #4
    //   73: i2f
    //   74: fload_1
    //   75: iload_3
    //   76: i2f
    //   77: fmul
    //   78: ldc_w 10.0
    //   81: fdiv
    //   82: fadd
    //   83: fstore_1
    //   84: goto -> 93
    //   87: iload #4
    //   89: i2f
    //   90: fload_1
    //   91: fmul
    //   92: fstore_1
    //   93: fload_1
    //   94: invokestatic round : (F)I
    //   97: iconst_1
    //   98: isub
    //   99: istore #4
    //   101: iload #4
    //   103: ifge -> 109
    //   106: goto -> 123
    //   109: iload #4
    //   111: iload_3
    //   112: if_icmple -> 120
    //   115: iload_3
    //   116: istore_2
    //   117: goto -> 123
    //   120: iload #4
    //   122: istore_2
    //   123: aload #6
    //   125: iload_2
    //   126: invokevirtual setZoom : (I)V
    //   129: aload_0
    //   130: getfield e : Lcom/huawei/hms/mlsdk/common/lens/LensResponse;
    //   133: invokevirtual getLens : ()Landroid/hardware/Camera;
    //   136: aload #6
    //   138: invokevirtual setParameters : (Landroid/hardware/Camera$Parameters;)V
    //   141: aload_0
    //   142: monitorexit
    //   143: iload_2
    //   144: ireturn
    //   145: astore #6
    //   147: aload_0
    //   148: monitorexit
    //   149: aload #6
    //   151: athrow
    // Exception table:
    //   from	to	target	type
    //   2	11	145	finally
    //   22	41	145	finally
    //   50	65	145	finally
    //   93	101	145	finally
    //   123	141	145	finally
  }
  
  public Size getDisplayDimension() {
    Camera camera = getLens();
    if (camera != null) {
      Camera.Size size = camera.getParameters().getPreviewSize();
      return new Size(size.width, size.height);
    } 
    return new Size(640, 480);
  }
  
  public Camera getLens() {
    LensResponse lensResponse = this.e;
    return (lensResponse != null) ? lensResponse.getLens() : null;
  }
  
  public int getLensType() {
    return this.c.getLensType();
  }
  
  public void photograph(ShutterListener paramShutterListener, PhotographListener paramPhotographListener) {
    LensResponse lensResponse = this.e;
    if (lensResponse != null && lensResponse.getLens() != null)
      this.e.getLens().takePicture(new LensShutter(paramShutterListener, (byte)0), null, null, new LensPhotograph(paramPhotographListener, (byte)0)); 
  }
  
  public void release() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield g : Ljava/lang/Thread;
    //   6: ifnull -> 20
    //   9: aload_0
    //   10: invokevirtual close : ()V
    //   13: aload_0
    //   14: getfield h : Lcom/huawei/hms/mlsdk/common/LensEngine$LensAnalyzerRunable;
    //   17: invokevirtual release : ()V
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
    //   2	20	23	finally
  }
  
  public LensEngine run() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: getstatic android/os/Build$VERSION.SDK_INT : I
    //   5: bipush #11
    //   7: if_icmplt -> 30
    //   10: new android/graphics/SurfaceTexture
    //   13: astore_1
    //   14: aload_1
    //   15: bipush #100
    //   17: invokespecial <init> : (I)V
    //   20: aload_0
    //   21: aload_1
    //   22: invokevirtual run : (Landroid/graphics/SurfaceTexture;)Lcom/huawei/hms/mlsdk/common/LensEngine;
    //   25: astore_1
    //   26: aload_0
    //   27: monitorexit
    //   28: aload_1
    //   29: areturn
    //   30: new android/view/SurfaceView
    //   33: astore_1
    //   34: aload_1
    //   35: aload_0
    //   36: getfield b : Landroid/content/Context;
    //   39: invokespecial <init> : (Landroid/content/Context;)V
    //   42: aload_0
    //   43: aload_1
    //   44: invokevirtual getHolder : ()Landroid/view/SurfaceHolder;
    //   47: invokevirtual run : (Landroid/view/SurfaceHolder;)Lcom/huawei/hms/mlsdk/common/LensEngine;
    //   50: astore_1
    //   51: aload_0
    //   52: monitorexit
    //   53: aload_1
    //   54: areturn
    //   55: astore_1
    //   56: aload_0
    //   57: monitorexit
    //   58: aload_1
    //   59: athrow
    // Exception table:
    //   from	to	target	type
    //   2	26	55	finally
    //   30	51	55	finally
  }
  
  public LensEngine run(SurfaceTexture paramSurfaceTexture) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: new com/huawei/hms/mlsdk/common/LensEngine$SurfaceWrapper
    //   5: astore_2
    //   6: aload_2
    //   7: iconst_0
    //   8: invokespecial <init> : (B)V
    //   11: aload_2
    //   12: aload_1
    //   13: invokevirtual setSurfaceTexture : (Landroid/graphics/SurfaceTexture;)V
    //   16: aload_0
    //   17: aload_2
    //   18: invokespecial a : (Lcom/huawei/hms/mlsdk/common/LensEngine$SurfaceWrapper;)Lcom/huawei/hms/mlsdk/common/LensEngine;
    //   21: astore_1
    //   22: aload_0
    //   23: monitorexit
    //   24: aload_1
    //   25: areturn
    //   26: astore_1
    //   27: aload_0
    //   28: monitorexit
    //   29: aload_1
    //   30: athrow
    // Exception table:
    //   from	to	target	type
    //   2	22	26	finally
  }
  
  public LensEngine run(SurfaceHolder paramSurfaceHolder) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: new com/huawei/hms/mlsdk/common/LensEngine$SurfaceWrapper
    //   5: astore_2
    //   6: aload_2
    //   7: iconst_0
    //   8: invokespecial <init> : (B)V
    //   11: aload_2
    //   12: aload_1
    //   13: invokevirtual setSurfaceHolder : (Landroid/view/SurfaceHolder;)V
    //   16: aload_0
    //   17: aload_2
    //   18: invokespecial a : (Lcom/huawei/hms/mlsdk/common/LensEngine$SurfaceWrapper;)Lcom/huawei/hms/mlsdk/common/LensEngine;
    //   21: astore_1
    //   22: aload_0
    //   23: monitorexit
    //   24: aload_1
    //   25: areturn
    //   26: astore_1
    //   27: aload_0
    //   28: monitorexit
    //   29: aload_1
    //   30: athrow
    // Exception table:
    //   from	to	target	type
    //   2	22	26	finally
  }
  
  public static class Creator {
    private MLAnalyzer<?> a;
    
    private LensEngine b = new LensEngine((byte)0);
    
    public Creator(Context param1Context, MLAnalyzer<?> param1MLAnalyzer) {
      this(param1Context, param1MLAnalyzer, null, null);
    }
    
    public Creator(Context param1Context, MLAnalyzer<?> param1MLAnalyzer, LensRequest param1LensRequest) {
      this(param1Context, param1MLAnalyzer, param1LensRequest, null);
    }
    
    public Creator(Context param1Context, MLAnalyzer<?> param1MLAnalyzer, LensRequest param1LensRequest, MLLensSelector param1MLLensSelector) {
      if (param1Context != null) {
        if (param1MLAnalyzer != null) {
          LensRequest lensRequest = param1LensRequest;
          if (param1LensRequest == null) {
            lensRequest = new LensRequest();
            lensRequest.setLensType(0);
            lensRequest.setFps(20);
            lensRequest.setDisplaySize(new Size(640, 480));
            lensRequest.setFocusMode("continuous-video");
            lensRequest.setFlashMode("auto");
          } 
          MLLensSelector mLLensSelector = param1MLLensSelector;
          if (param1MLLensSelector == null)
            mLLensSelector = new MLLensSelector(); 
          LensEngine.a(this.b, param1Context);
          LensEngine.a(this.b, lensRequest);
          LensEngine.a(this.b, mLLensSelector);
          this.a = param1MLAnalyzer;
          return;
        } 
        throw new IllegalArgumentException("Not any analyzer specified.");
      } 
      throw new IllegalArgumentException("Not any context specified.");
    }
    
    public Creator applyDisplayDimension(int param1Int1, int param1Int2) {
      if (param1Int1 > 0 && param1Int1 <= 1000000 && param1Int2 > 0 && param1Int2 <= 1000000) {
        LensEngine.a(this.b).setDisplaySize(new Size(param1Int1, param1Int2));
        return this;
      } 
      StringBuilder stringBuilder = new StringBuilder(45);
      stringBuilder.append("Invalid display dimension, width=");
      stringBuilder.append(param1Int1);
      stringBuilder.append(", height=");
      stringBuilder.append(param1Int2);
      throw new IllegalArgumentException(stringBuilder.toString());
    }
    
    public Creator applyFps(float param1Float) {
      if (param1Float > 0.0F) {
        LensEngine.a(this.b).setFps((int)param1Float);
        return this;
      } 
      StringBuilder stringBuilder = new StringBuilder(28);
      stringBuilder.append("Invalid fps: ");
      stringBuilder.append(param1Float);
      throw new IllegalArgumentException(stringBuilder.toString());
    }
    
    public LensEngine create() {
      LensEngine lensEngine = this.b;
      lensEngine.getClass();
      LensEngine.a(lensEngine, new LensEngine.LensAnalyzerRunable(lensEngine, this.a));
      return this.b;
    }
    
    public Creator enableAutomaticFocus(boolean param1Boolean) {
      if (param1Boolean)
        LensEngine.a(this.b).setFocusMode("continuous-video"); 
      return this;
    }
    
    public Creator setFlashMode(String param1String) {
      if ("auto".equals(param1String) || "on".equals(param1String) || "off".equals(param1String)) {
        LensEngine.a(this.b).setFlashMode(param1String);
        return this;
      } 
      StringBuilder stringBuilder = new StringBuilder(27);
      stringBuilder.append("Invalid flash mode: ");
      stringBuilder.append(param1String);
      throw new IllegalArgumentException(stringBuilder.toString());
    }
    
    public Creator setFocusMode(String param1String) {
      if ("continuous-picture".equals(param1String) || "continuous-video".equals(param1String)) {
        LensEngine.a(this.b).setFocusMode(param1String);
        return this;
      } 
      StringBuilder stringBuilder = new StringBuilder(27);
      stringBuilder.append("Invalid focus mode: ");
      stringBuilder.append(param1String);
      throw new IllegalArgumentException(stringBuilder.toString());
    }
    
    public Creator setLensType(int param1Int) {
      if (param1Int == 0 || param1Int == 1) {
        LensEngine.a(this.b).setLensType(param1Int);
        return this;
      } 
      StringBuilder stringBuilder = new StringBuilder(27);
      stringBuilder.append("Invalid lens type: ");
      stringBuilder.append(param1Int);
      throw new IllegalArgumentException(stringBuilder.toString());
    }
  }
  
  static class FrameMetadataHolder {
    public int facing;
    
    public int height;
    
    public int quadrant;
    
    public int width;
    
    private FrameMetadataHolder() {}
  }
  
  class LensAnalyzerRunable implements Runnable {
    final LensEngine a;
    
    private final Object b = new Object();
    
    private MLAnalyzer<?> c;
    
    private long d = SystemClock.elapsedRealtime();
    
    private long e;
    
    private boolean f = true;
    
    private int g = 0;
    
    private ByteBuffer h;
    
    public LensAnalyzerRunable(LensEngine this$0, MLAnalyzer<?> param1MLAnalyzer) {
      this.c = param1MLAnalyzer;
    }
    
    public void processNextFrame(byte[] param1ArrayOfbyte, Camera param1Camera) {
      synchronized (this.b) {
        ByteBuffer byteBuffer = this.h;
        if (byteBuffer != null) {
          this.h = null;
          byteBuffer.clear();
          param1Camera.addCallbackBuffer(byteBuffer.array());
        } 
        if (LensEngine.d(this.a).containsKey(param1ArrayOfbyte)) {
          this.e = SystemClock.elapsedRealtime() - this.d;
          this.g++;
          this.h = (ByteBuffer)LensEngine.d(this.a).get(param1ArrayOfbyte);
          this.b.notifyAll();
        } 
        return;
      } 
    }
    
    public void release() {
      MLAnalyzer<?> mLAnalyzer = this.c;
      if (mLAnalyzer != null) {
        mLAnalyzer.destroy();
        this.c = null;
      } 
    }
    
    public void run() {
      while (true) {
        synchronized (this.b) {
          boolean bool;
          while (true) {
            bool = this.f;
            if (bool) {
              ByteBuffer byteBuffer1 = this.h;
              if (byteBuffer1 == null) {
                try {
                  this.b.wait();
                } catch (InterruptedException interruptedException) {
                  SmartLog.e("LensAnalyzerRunable", "Frame analyzing interrupted.", interruptedException);
                  return;
                } 
                continue;
              } 
            } 
            break;
          } 
          if (!bool) {
            this.h = null;
            return;
          } 
          Camera.Parameters parameters = LensEngine.c(this.a).getLens().getParameters();
          MLFrame.Property.Ext.Creator creator = new MLFrame.Property.Ext.Creator();
          this();
          MLFrame.Property.Ext ext = creator.setZoom(parameters.getZoom()).setMaxZoom(parameters.getMaxZoom()).build();
          MLFrame.Creator creator1 = new MLFrame.Creator();
          this();
          MLFrame mLFrame = creator1.writeByteBufferData(this.h, (parameters.getPreviewSize()).width, (parameters.getPreviewSize()).height, 17).setItemIdentity(this.g).setTimestamp(this.e).setQuadrant(LensEngine.c(this.a).getQuadrant()).setFramePropertyExt(ext).create();
          ByteBuffer byteBuffer = this.h;
          this.h = null;
          try {
            Camera.Size size = LensEngine.c(this.a).getLens().getParameters().getPreviewSize();
            int i = LensEngine.c(this.a).getQuadrant();
            int j = size.width * size.height * 3 / 2;
            null = LensEngine.e(this.a).get(byteBuffer.array());
            if (this.f && null != null && ((LensEngine.FrameMetadataHolder)null).facing == LensEngine.a(this.a).getLensType() && ((LensEngine.FrameMetadataHolder)null).width == size.width && ((LensEngine.FrameMetadataHolder)null).height == size.height && ((LensEngine.FrameMetadataHolder)null).quadrant == i && (byteBuffer.array()).length == j + 1)
              this.c.obtainPicture(mLFrame); 
            byteBuffer.clear();
          } finally {
            null = null;
          } 
        } 
      } 
    }
    
    public void setActive(boolean param1Boolean) {
      synchronized (this.b) {
        this.f = param1Boolean;
        this.b.notifyAll();
        return;
      } 
    }
  }
  
  class LensPhotograph implements Camera.PictureCallback {
    final LensEngine a;
    
    private LensEngine.PhotographListener b;
    
    private LensPhotograph(LensEngine this$0, LensEngine.PhotographListener param1PhotographListener) {
      this.b = param1PhotographListener;
    }
    
    public void onPictureTaken(byte[] param1ArrayOfbyte, Camera param1Camera) {
      LensEngine.PhotographListener photographListener = this.b;
      if (photographListener != null)
        photographListener.takenPhotograph(param1ArrayOfbyte); 
      if (LensEngine.c(this.a).getLens() != null)
        LensEngine.c(this.a).getLens().startPreview(); 
    }
  }
  
  static class LensPhotographListener implements PhotographListener {
    public void takenPhotograph(byte[] param1ArrayOfbyte) {}
  }
  
  class LensPreviewer implements Camera.PreviewCallback {
    final LensEngine a;
    
    private LensPreviewer(LensEngine this$0) {}
    
    public void onPreviewFrame(byte[] param1ArrayOfbyte, Camera param1Camera) {
      LensEngine.b(this.a).processNextFrame(param1ArrayOfbyte, param1Camera);
    }
  }
  
  static class LensShutter implements Camera.ShutterCallback {
    private LensEngine.ShutterListener a;
    
    private LensShutter(LensEngine.ShutterListener param1ShutterListener) {
      this.a = param1ShutterListener;
    }
    
    public void onShutter() {
      LensEngine.ShutterListener shutterListener = this.a;
      if (shutterListener != null)
        shutterListener.clickShutter(); 
    }
  }
  
  static class LensShutterListener implements ShutterListener {
    public void clickShutter() {}
  }
  
  public static interface PhotographListener {
    void takenPhotograph(byte[] param1ArrayOfbyte);
  }
  
  public static interface ShutterListener {
    void clickShutter();
  }
  
  static class SurfaceWrapper {
    private SurfaceHolder a;
    
    private SurfaceTexture b;
    
    private SurfaceWrapper() {}
    
    public SurfaceHolder getSurfaceHolder() {
      return this.a;
    }
    
    public SurfaceTexture getSurfaceTexture() {
      return this.b;
    }
    
    public int getSurfaceType() {
      return (this.a != null) ? 1 : 2;
    }
    
    public void setSurfaceHolder(SurfaceHolder param1SurfaceHolder) {
      this.a = param1SurfaceHolder;
    }
    
    public void setSurfaceTexture(SurfaceTexture param1SurfaceTexture) {
      this.b = param1SurfaceTexture;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\LensEngine.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */