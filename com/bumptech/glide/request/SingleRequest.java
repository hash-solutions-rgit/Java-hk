package com.bumptech.glide.request;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.core.util.Pools;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.drawable.DrawableDecoderCompat;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.TransitionFactory;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

public final class SingleRequest<R> implements Request, SizeReadyCallback, ResourceCallback, FactoryPools.Poolable {
  private static final String GLIDE_TAG = "Glide";
  
  private static final boolean IS_VERBOSE_LOGGABLE;
  
  private static final Pools.Pool<SingleRequest<?>> POOL = FactoryPools.threadSafe(150, new FactoryPools.Factory<SingleRequest<?>>() {
        public SingleRequest<?> create() {
          return new SingleRequest();
        }
      });
  
  private static final String TAG = "Request";
  
  private TransitionFactory<? super R> animationFactory;
  
  private Executor callbackExecutor;
  
  private Context context;
  
  private Engine engine;
  
  private Drawable errorDrawable;
  
  private Drawable fallbackDrawable;
  
  private GlideContext glideContext;
  
  private int height;
  
  private boolean isCallingCallbacks;
  
  private Engine.LoadStatus loadStatus;
  
  private Object model;
  
  private int overrideHeight;
  
  private int overrideWidth;
  
  private Drawable placeholderDrawable;
  
  private Priority priority;
  
  private RequestCoordinator requestCoordinator;
  
  private List<RequestListener<R>> requestListeners;
  
  private BaseRequestOptions<?> requestOptions;
  
  private RuntimeException requestOrigin;
  
  private Resource<R> resource;
  
  private long startTime;
  
  private final StateVerifier stateVerifier;
  
  private Status status;
  
  private final String tag;
  
  private Target<R> target;
  
  private RequestListener<R> targetListener;
  
  private Class<R> transcodeClass;
  
  private int width;
  
  static {
    IS_VERBOSE_LOGGABLE = Log.isLoggable("Request", 2);
  }
  
  SingleRequest() {
    String str;
    if (IS_VERBOSE_LOGGABLE) {
      str = String.valueOf(hashCode());
    } else {
      str = null;
    } 
    this.tag = str;
    this.stateVerifier = StateVerifier.newInstance();
  }
  
  private void assertNotCallingCallbacks() {
    if (!this.isCallingCallbacks)
      return; 
    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
  }
  
  private boolean canNotifyCleared() {
    RequestCoordinator requestCoordinator = this.requestCoordinator;
    return (requestCoordinator == null || requestCoordinator.canNotifyCleared(this));
  }
  
  private boolean canNotifyStatusChanged() {
    RequestCoordinator requestCoordinator = this.requestCoordinator;
    return (requestCoordinator == null || requestCoordinator.canNotifyStatusChanged(this));
  }
  
  private boolean canSetResource() {
    RequestCoordinator requestCoordinator = this.requestCoordinator;
    return (requestCoordinator == null || requestCoordinator.canSetImage(this));
  }
  
  private void cancel() {
    assertNotCallingCallbacks();
    this.stateVerifier.throwIfRecycled();
    this.target.removeCallback(this);
    Engine.LoadStatus loadStatus = this.loadStatus;
    if (loadStatus != null) {
      loadStatus.cancel();
      this.loadStatus = null;
    } 
  }
  
  private Drawable getErrorDrawable() {
    if (this.errorDrawable == null) {
      Drawable drawable = this.requestOptions.getErrorPlaceholder();
      this.errorDrawable = drawable;
      if (drawable == null && this.requestOptions.getErrorId() > 0)
        this.errorDrawable = loadDrawable(this.requestOptions.getErrorId()); 
    } 
    return this.errorDrawable;
  }
  
  private Drawable getFallbackDrawable() {
    if (this.fallbackDrawable == null) {
      Drawable drawable = this.requestOptions.getFallbackDrawable();
      this.fallbackDrawable = drawable;
      if (drawable == null && this.requestOptions.getFallbackId() > 0)
        this.fallbackDrawable = loadDrawable(this.requestOptions.getFallbackId()); 
    } 
    return this.fallbackDrawable;
  }
  
  private Drawable getPlaceholderDrawable() {
    if (this.placeholderDrawable == null) {
      Drawable drawable = this.requestOptions.getPlaceholderDrawable();
      this.placeholderDrawable = drawable;
      if (drawable == null && this.requestOptions.getPlaceholderId() > 0)
        this.placeholderDrawable = loadDrawable(this.requestOptions.getPlaceholderId()); 
    } 
    return this.placeholderDrawable;
  }
  
  private void init(Context paramContext, GlideContext paramGlideContext, Object paramObject, Class<R> paramClass, BaseRequestOptions<?> paramBaseRequestOptions, int paramInt1, int paramInt2, Priority paramPriority, Target<R> paramTarget, RequestListener<R> paramRequestListener, List<RequestListener<R>> paramList, RequestCoordinator paramRequestCoordinator, Engine paramEngine, TransitionFactory<? super R> paramTransitionFactory, Executor paramExecutor) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: aload_1
    //   4: putfield context : Landroid/content/Context;
    //   7: aload_0
    //   8: aload_2
    //   9: putfield glideContext : Lcom/bumptech/glide/GlideContext;
    //   12: aload_0
    //   13: aload_3
    //   14: putfield model : Ljava/lang/Object;
    //   17: aload_0
    //   18: aload #4
    //   20: putfield transcodeClass : Ljava/lang/Class;
    //   23: aload_0
    //   24: aload #5
    //   26: putfield requestOptions : Lcom/bumptech/glide/request/BaseRequestOptions;
    //   29: aload_0
    //   30: iload #6
    //   32: putfield overrideWidth : I
    //   35: aload_0
    //   36: iload #7
    //   38: putfield overrideHeight : I
    //   41: aload_0
    //   42: aload #8
    //   44: putfield priority : Lcom/bumptech/glide/Priority;
    //   47: aload_0
    //   48: aload #9
    //   50: putfield target : Lcom/bumptech/glide/request/target/Target;
    //   53: aload_0
    //   54: aload #10
    //   56: putfield targetListener : Lcom/bumptech/glide/request/RequestListener;
    //   59: aload_0
    //   60: aload #11
    //   62: putfield requestListeners : Ljava/util/List;
    //   65: aload_0
    //   66: aload #12
    //   68: putfield requestCoordinator : Lcom/bumptech/glide/request/RequestCoordinator;
    //   71: aload_0
    //   72: aload #13
    //   74: putfield engine : Lcom/bumptech/glide/load/engine/Engine;
    //   77: aload_0
    //   78: aload #14
    //   80: putfield animationFactory : Lcom/bumptech/glide/request/transition/TransitionFactory;
    //   83: aload_0
    //   84: aload #15
    //   86: putfield callbackExecutor : Ljava/util/concurrent/Executor;
    //   89: aload_0
    //   90: getstatic com/bumptech/glide/request/SingleRequest$Status.PENDING : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   93: putfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   96: aload_0
    //   97: getfield requestOrigin : Ljava/lang/RuntimeException;
    //   100: ifnonnull -> 125
    //   103: aload_2
    //   104: invokevirtual isLoggingRequestOriginsEnabled : ()Z
    //   107: ifeq -> 125
    //   110: new java/lang/RuntimeException
    //   113: astore_1
    //   114: aload_1
    //   115: ldc 'Glide request origin trace'
    //   117: invokespecial <init> : (Ljava/lang/String;)V
    //   120: aload_0
    //   121: aload_1
    //   122: putfield requestOrigin : Ljava/lang/RuntimeException;
    //   125: aload_0
    //   126: monitorexit
    //   127: return
    //   128: astore_1
    //   129: aload_0
    //   130: monitorexit
    //   131: aload_1
    //   132: athrow
    // Exception table:
    //   from	to	target	type
    //   2	125	128	finally
  }
  
  private boolean isFirstReadyResource() {
    RequestCoordinator requestCoordinator = this.requestCoordinator;
    return (requestCoordinator == null || !requestCoordinator.isAnyResourceSet());
  }
  
  private boolean listenerCountEquals(SingleRequest<?> paramSingleRequest) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_1
    //   3: monitorenter
    //   4: aload_0
    //   5: getfield requestListeners : Ljava/util/List;
    //   8: astore #5
    //   10: iconst_0
    //   11: istore #4
    //   13: aload #5
    //   15: ifnonnull -> 23
    //   18: iconst_0
    //   19: istore_2
    //   20: goto -> 31
    //   23: aload #5
    //   25: invokeinterface size : ()I
    //   30: istore_2
    //   31: aload_1
    //   32: getfield requestListeners : Ljava/util/List;
    //   35: astore #5
    //   37: aload #5
    //   39: ifnonnull -> 47
    //   42: iconst_0
    //   43: istore_3
    //   44: goto -> 55
    //   47: aload #5
    //   49: invokeinterface size : ()I
    //   54: istore_3
    //   55: iload_2
    //   56: iload_3
    //   57: if_icmpne -> 63
    //   60: iconst_1
    //   61: istore #4
    //   63: aload_1
    //   64: monitorexit
    //   65: aload_0
    //   66: monitorexit
    //   67: iload #4
    //   69: ireturn
    //   70: astore #5
    //   72: aload_1
    //   73: monitorexit
    //   74: aload #5
    //   76: athrow
    //   77: astore_1
    //   78: aload_0
    //   79: monitorexit
    //   80: aload_1
    //   81: athrow
    // Exception table:
    //   from	to	target	type
    //   2	4	77	finally
    //   4	10	70	finally
    //   23	31	70	finally
    //   31	37	70	finally
    //   47	55	70	finally
    //   63	65	70	finally
    //   72	74	70	finally
    //   74	77	77	finally
  }
  
  private Drawable loadDrawable(int paramInt) {
    Resources.Theme theme;
    if (this.requestOptions.getTheme() != null) {
      theme = this.requestOptions.getTheme();
    } else {
      theme = this.context.getTheme();
    } 
    return DrawableDecoderCompat.getDrawable((Context)this.glideContext, paramInt, theme);
  }
  
  private void logV(String paramString) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(paramString);
    stringBuilder.append(" this: ");
    stringBuilder.append(this.tag);
    Log.v("Request", stringBuilder.toString());
  }
  
  private static int maybeApplySizeMultiplier(int paramInt, float paramFloat) {
    if (paramInt != Integer.MIN_VALUE)
      paramInt = Math.round(paramFloat * paramInt); 
    return paramInt;
  }
  
  private void notifyLoadFailed() {
    RequestCoordinator requestCoordinator = this.requestCoordinator;
    if (requestCoordinator != null)
      requestCoordinator.onRequestFailed(this); 
  }
  
  private void notifyLoadSuccess() {
    RequestCoordinator requestCoordinator = this.requestCoordinator;
    if (requestCoordinator != null)
      requestCoordinator.onRequestSuccess(this); 
  }
  
  public static <R> SingleRequest<R> obtain(Context paramContext, GlideContext paramGlideContext, Object paramObject, Class<R> paramClass, BaseRequestOptions<?> paramBaseRequestOptions, int paramInt1, int paramInt2, Priority paramPriority, Target<R> paramTarget, RequestListener<R> paramRequestListener, List<RequestListener<R>> paramList, RequestCoordinator paramRequestCoordinator, Engine paramEngine, TransitionFactory<? super R> paramTransitionFactory, Executor paramExecutor) {
    SingleRequest<R> singleRequest2 = (SingleRequest)POOL.acquire();
    SingleRequest<R> singleRequest1 = singleRequest2;
    if (singleRequest2 == null)
      singleRequest1 = new SingleRequest(); 
    singleRequest1.init(paramContext, paramGlideContext, paramObject, paramClass, paramBaseRequestOptions, paramInt1, paramInt2, paramPriority, paramTarget, paramRequestListener, paramList, paramRequestCoordinator, paramEngine, paramTransitionFactory, paramExecutor);
    return singleRequest1;
  }
  
  private void onLoadFailed(GlideException paramGlideException, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield stateVerifier : Lcom/bumptech/glide/util/pool/StateVerifier;
    //   6: invokevirtual throwIfRecycled : ()V
    //   9: aload_1
    //   10: aload_0
    //   11: getfield requestOrigin : Ljava/lang/RuntimeException;
    //   14: invokevirtual setOrigin : (Ljava/lang/Exception;)V
    //   17: aload_0
    //   18: getfield glideContext : Lcom/bumptech/glide/GlideContext;
    //   21: invokevirtual getLogLevel : ()I
    //   24: istore_3
    //   25: iload_3
    //   26: iload_2
    //   27: if_icmpgt -> 129
    //   30: new java/lang/StringBuilder
    //   33: astore #5
    //   35: aload #5
    //   37: invokespecial <init> : ()V
    //   40: aload #5
    //   42: ldc_w 'Load failed for '
    //   45: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   48: pop
    //   49: aload #5
    //   51: aload_0
    //   52: getfield model : Ljava/lang/Object;
    //   55: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   58: pop
    //   59: aload #5
    //   61: ldc_w ' with size ['
    //   64: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   67: pop
    //   68: aload #5
    //   70: aload_0
    //   71: getfield width : I
    //   74: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   77: pop
    //   78: aload #5
    //   80: ldc_w 'x'
    //   83: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   86: pop
    //   87: aload #5
    //   89: aload_0
    //   90: getfield height : I
    //   93: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   96: pop
    //   97: aload #5
    //   99: ldc_w ']'
    //   102: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   105: pop
    //   106: ldc 'Glide'
    //   108: aload #5
    //   110: invokevirtual toString : ()Ljava/lang/String;
    //   113: aload_1
    //   114: invokestatic w : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    //   117: pop
    //   118: iload_3
    //   119: iconst_4
    //   120: if_icmpgt -> 129
    //   123: aload_1
    //   124: ldc 'Glide'
    //   126: invokevirtual logRootCauses : (Ljava/lang/String;)V
    //   129: aload_0
    //   130: aconst_null
    //   131: putfield loadStatus : Lcom/bumptech/glide/load/engine/Engine$LoadStatus;
    //   134: aload_0
    //   135: getstatic com/bumptech/glide/request/SingleRequest$Status.FAILED : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   138: putfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   141: iconst_1
    //   142: istore #4
    //   144: aload_0
    //   145: iconst_1
    //   146: putfield isCallingCallbacks : Z
    //   149: aload_0
    //   150: getfield requestListeners : Ljava/util/List;
    //   153: astore #5
    //   155: aload #5
    //   157: ifnull -> 217
    //   160: aload #5
    //   162: invokeinterface iterator : ()Ljava/util/Iterator;
    //   167: astore #5
    //   169: iconst_0
    //   170: istore_2
    //   171: iload_2
    //   172: istore_3
    //   173: aload #5
    //   175: invokeinterface hasNext : ()Z
    //   180: ifeq -> 219
    //   183: iload_2
    //   184: aload #5
    //   186: invokeinterface next : ()Ljava/lang/Object;
    //   191: checkcast com/bumptech/glide/request/RequestListener
    //   194: aload_1
    //   195: aload_0
    //   196: getfield model : Ljava/lang/Object;
    //   199: aload_0
    //   200: getfield target : Lcom/bumptech/glide/request/target/Target;
    //   203: aload_0
    //   204: invokespecial isFirstReadyResource : ()Z
    //   207: invokeinterface onLoadFailed : (Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lcom/bumptech/glide/request/target/Target;Z)Z
    //   212: ior
    //   213: istore_2
    //   214: goto -> 171
    //   217: iconst_0
    //   218: istore_3
    //   219: aload_0
    //   220: getfield targetListener : Lcom/bumptech/glide/request/RequestListener;
    //   223: astore #5
    //   225: aload #5
    //   227: ifnull -> 259
    //   230: aload #5
    //   232: aload_1
    //   233: aload_0
    //   234: getfield model : Ljava/lang/Object;
    //   237: aload_0
    //   238: getfield target : Lcom/bumptech/glide/request/target/Target;
    //   241: aload_0
    //   242: invokespecial isFirstReadyResource : ()Z
    //   245: invokeinterface onLoadFailed : (Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lcom/bumptech/glide/request/target/Target;Z)Z
    //   250: ifeq -> 259
    //   253: iload #4
    //   255: istore_2
    //   256: goto -> 261
    //   259: iconst_0
    //   260: istore_2
    //   261: iload_3
    //   262: iload_2
    //   263: ior
    //   264: ifne -> 271
    //   267: aload_0
    //   268: invokespecial setErrorPlaceholder : ()V
    //   271: aload_0
    //   272: iconst_0
    //   273: putfield isCallingCallbacks : Z
    //   276: aload_0
    //   277: invokespecial notifyLoadFailed : ()V
    //   280: aload_0
    //   281: monitorexit
    //   282: return
    //   283: astore_1
    //   284: aload_0
    //   285: iconst_0
    //   286: putfield isCallingCallbacks : Z
    //   289: aload_1
    //   290: athrow
    //   291: astore_1
    //   292: aload_0
    //   293: monitorexit
    //   294: aload_1
    //   295: athrow
    // Exception table:
    //   from	to	target	type
    //   2	25	291	finally
    //   30	118	291	finally
    //   123	129	291	finally
    //   129	141	291	finally
    //   144	149	291	finally
    //   149	155	283	finally
    //   160	169	283	finally
    //   173	214	283	finally
    //   219	225	283	finally
    //   230	253	283	finally
    //   267	271	283	finally
    //   271	280	291	finally
    //   284	291	291	finally
  }
  
  private void onResourceReady(Resource<R> paramResource, R paramR, DataSource paramDataSource) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokespecial isFirstReadyResource : ()Z
    //   6: istore #7
    //   8: aload_0
    //   9: getstatic com/bumptech/glide/request/SingleRequest$Status.COMPLETE : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   12: putfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   15: aload_0
    //   16: aload_1
    //   17: putfield resource : Lcom/bumptech/glide/load/engine/Resource;
    //   20: aload_0
    //   21: getfield glideContext : Lcom/bumptech/glide/GlideContext;
    //   24: invokevirtual getLogLevel : ()I
    //   27: iconst_3
    //   28: if_icmpgt -> 162
    //   31: new java/lang/StringBuilder
    //   34: astore_1
    //   35: aload_1
    //   36: invokespecial <init> : ()V
    //   39: aload_1
    //   40: ldc_w 'Finished loading '
    //   43: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   46: pop
    //   47: aload_1
    //   48: aload_2
    //   49: invokevirtual getClass : ()Ljava/lang/Class;
    //   52: invokevirtual getSimpleName : ()Ljava/lang/String;
    //   55: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   58: pop
    //   59: aload_1
    //   60: ldc_w ' from '
    //   63: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   66: pop
    //   67: aload_1
    //   68: aload_3
    //   69: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   72: pop
    //   73: aload_1
    //   74: ldc_w ' for '
    //   77: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   80: pop
    //   81: aload_1
    //   82: aload_0
    //   83: getfield model : Ljava/lang/Object;
    //   86: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   89: pop
    //   90: aload_1
    //   91: ldc_w ' with size ['
    //   94: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   97: pop
    //   98: aload_1
    //   99: aload_0
    //   100: getfield width : I
    //   103: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   106: pop
    //   107: aload_1
    //   108: ldc_w 'x'
    //   111: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   114: pop
    //   115: aload_1
    //   116: aload_0
    //   117: getfield height : I
    //   120: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   123: pop
    //   124: aload_1
    //   125: ldc_w '] in '
    //   128: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   131: pop
    //   132: aload_1
    //   133: aload_0
    //   134: getfield startTime : J
    //   137: invokestatic getElapsedMillis : (J)D
    //   140: invokevirtual append : (D)Ljava/lang/StringBuilder;
    //   143: pop
    //   144: aload_1
    //   145: ldc_w ' ms'
    //   148: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   151: pop
    //   152: ldc 'Glide'
    //   154: aload_1
    //   155: invokevirtual toString : ()Ljava/lang/String;
    //   158: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)I
    //   161: pop
    //   162: iconst_1
    //   163: istore #6
    //   165: aload_0
    //   166: iconst_1
    //   167: putfield isCallingCallbacks : Z
    //   170: aload_0
    //   171: getfield requestListeners : Ljava/util/List;
    //   174: astore_1
    //   175: aload_1
    //   176: ifnull -> 236
    //   179: aload_1
    //   180: invokeinterface iterator : ()Ljava/util/Iterator;
    //   185: astore_1
    //   186: iconst_0
    //   187: istore #4
    //   189: iload #4
    //   191: istore #5
    //   193: aload_1
    //   194: invokeinterface hasNext : ()Z
    //   199: ifeq -> 239
    //   202: iload #4
    //   204: aload_1
    //   205: invokeinterface next : ()Ljava/lang/Object;
    //   210: checkcast com/bumptech/glide/request/RequestListener
    //   213: aload_2
    //   214: aload_0
    //   215: getfield model : Ljava/lang/Object;
    //   218: aload_0
    //   219: getfield target : Lcom/bumptech/glide/request/target/Target;
    //   222: aload_3
    //   223: iload #7
    //   225: invokeinterface onResourceReady : (Ljava/lang/Object;Ljava/lang/Object;Lcom/bumptech/glide/request/target/Target;Lcom/bumptech/glide/load/DataSource;Z)Z
    //   230: ior
    //   231: istore #4
    //   233: goto -> 189
    //   236: iconst_0
    //   237: istore #5
    //   239: aload_0
    //   240: getfield targetListener : Lcom/bumptech/glide/request/RequestListener;
    //   243: astore_1
    //   244: aload_1
    //   245: ifnull -> 276
    //   248: aload_1
    //   249: aload_2
    //   250: aload_0
    //   251: getfield model : Ljava/lang/Object;
    //   254: aload_0
    //   255: getfield target : Lcom/bumptech/glide/request/target/Target;
    //   258: aload_3
    //   259: iload #7
    //   261: invokeinterface onResourceReady : (Ljava/lang/Object;Ljava/lang/Object;Lcom/bumptech/glide/request/target/Target;Lcom/bumptech/glide/load/DataSource;Z)Z
    //   266: ifeq -> 276
    //   269: iload #6
    //   271: istore #4
    //   273: goto -> 279
    //   276: iconst_0
    //   277: istore #4
    //   279: iload #4
    //   281: iload #5
    //   283: ior
    //   284: ifne -> 311
    //   287: aload_0
    //   288: getfield animationFactory : Lcom/bumptech/glide/request/transition/TransitionFactory;
    //   291: aload_3
    //   292: iload #7
    //   294: invokeinterface build : (Lcom/bumptech/glide/load/DataSource;Z)Lcom/bumptech/glide/request/transition/Transition;
    //   299: astore_1
    //   300: aload_0
    //   301: getfield target : Lcom/bumptech/glide/request/target/Target;
    //   304: aload_2
    //   305: aload_1
    //   306: invokeinterface onResourceReady : (Ljava/lang/Object;Lcom/bumptech/glide/request/transition/Transition;)V
    //   311: aload_0
    //   312: iconst_0
    //   313: putfield isCallingCallbacks : Z
    //   316: aload_0
    //   317: invokespecial notifyLoadSuccess : ()V
    //   320: aload_0
    //   321: monitorexit
    //   322: return
    //   323: astore_1
    //   324: aload_0
    //   325: iconst_0
    //   326: putfield isCallingCallbacks : Z
    //   329: aload_1
    //   330: athrow
    //   331: astore_1
    //   332: aload_0
    //   333: monitorexit
    //   334: aload_1
    //   335: athrow
    // Exception table:
    //   from	to	target	type
    //   2	162	331	finally
    //   165	170	331	finally
    //   170	175	323	finally
    //   179	186	323	finally
    //   193	233	323	finally
    //   239	244	323	finally
    //   248	269	323	finally
    //   287	311	323	finally
    //   311	320	331	finally
    //   324	331	331	finally
  }
  
  private void releaseResource(Resource<?> paramResource) {
    this.engine.release(paramResource);
    this.resource = null;
  }
  
  private void setErrorPlaceholder() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokespecial canNotifyStatusChanged : ()Z
    //   6: istore_1
    //   7: iload_1
    //   8: ifne -> 14
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: aconst_null
    //   15: astore_3
    //   16: aload_0
    //   17: getfield model : Ljava/lang/Object;
    //   20: ifnonnull -> 28
    //   23: aload_0
    //   24: invokespecial getFallbackDrawable : ()Landroid/graphics/drawable/Drawable;
    //   27: astore_3
    //   28: aload_3
    //   29: astore_2
    //   30: aload_3
    //   31: ifnonnull -> 39
    //   34: aload_0
    //   35: invokespecial getErrorDrawable : ()Landroid/graphics/drawable/Drawable;
    //   38: astore_2
    //   39: aload_2
    //   40: astore_3
    //   41: aload_2
    //   42: ifnonnull -> 50
    //   45: aload_0
    //   46: invokespecial getPlaceholderDrawable : ()Landroid/graphics/drawable/Drawable;
    //   49: astore_3
    //   50: aload_0
    //   51: getfield target : Lcom/bumptech/glide/request/target/Target;
    //   54: aload_3
    //   55: invokeinterface onLoadFailed : (Landroid/graphics/drawable/Drawable;)V
    //   60: aload_0
    //   61: monitorexit
    //   62: return
    //   63: astore_2
    //   64: aload_0
    //   65: monitorexit
    //   66: aload_2
    //   67: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	63	finally
    //   16	28	63	finally
    //   34	39	63	finally
    //   45	50	63	finally
    //   50	60	63	finally
  }
  
  public void begin() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokespecial assertNotCallingCallbacks : ()V
    //   6: aload_0
    //   7: getfield stateVerifier : Lcom/bumptech/glide/util/pool/StateVerifier;
    //   10: invokevirtual throwIfRecycled : ()V
    //   13: aload_0
    //   14: invokestatic getLogTime : ()J
    //   17: putfield startTime : J
    //   20: aload_0
    //   21: getfield model : Ljava/lang/Object;
    //   24: ifnonnull -> 91
    //   27: aload_0
    //   28: getfield overrideWidth : I
    //   31: aload_0
    //   32: getfield overrideHeight : I
    //   35: invokestatic isValidDimensions : (II)Z
    //   38: ifeq -> 57
    //   41: aload_0
    //   42: aload_0
    //   43: getfield overrideWidth : I
    //   46: putfield width : I
    //   49: aload_0
    //   50: aload_0
    //   51: getfield overrideHeight : I
    //   54: putfield height : I
    //   57: aload_0
    //   58: invokespecial getFallbackDrawable : ()Landroid/graphics/drawable/Drawable;
    //   61: ifnonnull -> 69
    //   64: iconst_5
    //   65: istore_1
    //   66: goto -> 71
    //   69: iconst_3
    //   70: istore_1
    //   71: new com/bumptech/glide/load/engine/GlideException
    //   74: astore_2
    //   75: aload_2
    //   76: ldc_w 'Received null model'
    //   79: invokespecial <init> : (Ljava/lang/String;)V
    //   82: aload_0
    //   83: aload_2
    //   84: iload_1
    //   85: invokespecial onLoadFailed : (Lcom/bumptech/glide/load/engine/GlideException;I)V
    //   88: aload_0
    //   89: monitorexit
    //   90: return
    //   91: aload_0
    //   92: getfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   95: getstatic com/bumptech/glide/request/SingleRequest$Status.RUNNING : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   98: if_acmpeq -> 256
    //   101: aload_0
    //   102: getfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   105: getstatic com/bumptech/glide/request/SingleRequest$Status.COMPLETE : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   108: if_acmpne -> 125
    //   111: aload_0
    //   112: aload_0
    //   113: getfield resource : Lcom/bumptech/glide/load/engine/Resource;
    //   116: getstatic com/bumptech/glide/load/DataSource.MEMORY_CACHE : Lcom/bumptech/glide/load/DataSource;
    //   119: invokevirtual onResourceReady : (Lcom/bumptech/glide/load/engine/Resource;Lcom/bumptech/glide/load/DataSource;)V
    //   122: aload_0
    //   123: monitorexit
    //   124: return
    //   125: aload_0
    //   126: getstatic com/bumptech/glide/request/SingleRequest$Status.WAITING_FOR_SIZE : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   129: putfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   132: aload_0
    //   133: getfield overrideWidth : I
    //   136: aload_0
    //   137: getfield overrideHeight : I
    //   140: invokestatic isValidDimensions : (II)Z
    //   143: ifeq -> 161
    //   146: aload_0
    //   147: aload_0
    //   148: getfield overrideWidth : I
    //   151: aload_0
    //   152: getfield overrideHeight : I
    //   155: invokevirtual onSizeReady : (II)V
    //   158: goto -> 171
    //   161: aload_0
    //   162: getfield target : Lcom/bumptech/glide/request/target/Target;
    //   165: aload_0
    //   166: invokeinterface getSize : (Lcom/bumptech/glide/request/target/SizeReadyCallback;)V
    //   171: aload_0
    //   172: getfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   175: getstatic com/bumptech/glide/request/SingleRequest$Status.RUNNING : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   178: if_acmpeq -> 191
    //   181: aload_0
    //   182: getfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   185: getstatic com/bumptech/glide/request/SingleRequest$Status.WAITING_FOR_SIZE : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   188: if_acmpne -> 211
    //   191: aload_0
    //   192: invokespecial canNotifyStatusChanged : ()Z
    //   195: ifeq -> 211
    //   198: aload_0
    //   199: getfield target : Lcom/bumptech/glide/request/target/Target;
    //   202: aload_0
    //   203: invokespecial getPlaceholderDrawable : ()Landroid/graphics/drawable/Drawable;
    //   206: invokeinterface onLoadStarted : (Landroid/graphics/drawable/Drawable;)V
    //   211: getstatic com/bumptech/glide/request/SingleRequest.IS_VERBOSE_LOGGABLE : Z
    //   214: ifeq -> 253
    //   217: new java/lang/StringBuilder
    //   220: astore_2
    //   221: aload_2
    //   222: invokespecial <init> : ()V
    //   225: aload_2
    //   226: ldc_w 'finished run method in '
    //   229: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   232: pop
    //   233: aload_2
    //   234: aload_0
    //   235: getfield startTime : J
    //   238: invokestatic getElapsedMillis : (J)D
    //   241: invokevirtual append : (D)Ljava/lang/StringBuilder;
    //   244: pop
    //   245: aload_0
    //   246: aload_2
    //   247: invokevirtual toString : ()Ljava/lang/String;
    //   250: invokespecial logV : (Ljava/lang/String;)V
    //   253: aload_0
    //   254: monitorexit
    //   255: return
    //   256: new java/lang/IllegalArgumentException
    //   259: astore_2
    //   260: aload_2
    //   261: ldc_w 'Cannot restart a running request'
    //   264: invokespecial <init> : (Ljava/lang/String;)V
    //   267: aload_2
    //   268: athrow
    //   269: astore_2
    //   270: aload_0
    //   271: monitorexit
    //   272: aload_2
    //   273: athrow
    // Exception table:
    //   from	to	target	type
    //   2	57	269	finally
    //   57	64	269	finally
    //   71	88	269	finally
    //   91	122	269	finally
    //   125	158	269	finally
    //   161	171	269	finally
    //   171	191	269	finally
    //   191	211	269	finally
    //   211	253	269	finally
    //   256	269	269	finally
  }
  
  public void clear() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokespecial assertNotCallingCallbacks : ()V
    //   6: aload_0
    //   7: getfield stateVerifier : Lcom/bumptech/glide/util/pool/StateVerifier;
    //   10: invokevirtual throwIfRecycled : ()V
    //   13: aload_0
    //   14: getfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   17: astore_1
    //   18: getstatic com/bumptech/glide/request/SingleRequest$Status.CLEARED : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   21: astore_2
    //   22: aload_1
    //   23: aload_2
    //   24: if_acmpne -> 30
    //   27: aload_0
    //   28: monitorexit
    //   29: return
    //   30: aload_0
    //   31: invokespecial cancel : ()V
    //   34: aload_0
    //   35: getfield resource : Lcom/bumptech/glide/load/engine/Resource;
    //   38: astore_1
    //   39: aload_1
    //   40: ifnull -> 48
    //   43: aload_0
    //   44: aload_1
    //   45: invokespecial releaseResource : (Lcom/bumptech/glide/load/engine/Resource;)V
    //   48: aload_0
    //   49: invokespecial canNotifyCleared : ()Z
    //   52: ifeq -> 68
    //   55: aload_0
    //   56: getfield target : Lcom/bumptech/glide/request/target/Target;
    //   59: aload_0
    //   60: invokespecial getPlaceholderDrawable : ()Landroid/graphics/drawable/Drawable;
    //   63: invokeinterface onLoadCleared : (Landroid/graphics/drawable/Drawable;)V
    //   68: aload_0
    //   69: getstatic com/bumptech/glide/request/SingleRequest$Status.CLEARED : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   72: putfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   75: aload_0
    //   76: monitorexit
    //   77: return
    //   78: astore_1
    //   79: aload_0
    //   80: monitorexit
    //   81: aload_1
    //   82: athrow
    // Exception table:
    //   from	to	target	type
    //   2	22	78	finally
    //   30	39	78	finally
    //   43	48	78	finally
    //   48	68	78	finally
    //   68	75	78	finally
  }
  
  public StateVerifier getVerifier() {
    return this.stateVerifier;
  }
  
  public boolean isCleared() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   6: astore_2
    //   7: getstatic com/bumptech/glide/request/SingleRequest$Status.CLEARED : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   10: astore_3
    //   11: aload_2
    //   12: aload_3
    //   13: if_acmpne -> 21
    //   16: iconst_1
    //   17: istore_1
    //   18: goto -> 23
    //   21: iconst_0
    //   22: istore_1
    //   23: aload_0
    //   24: monitorexit
    //   25: iload_1
    //   26: ireturn
    //   27: astore_2
    //   28: aload_0
    //   29: monitorexit
    //   30: aload_2
    //   31: athrow
    // Exception table:
    //   from	to	target	type
    //   2	11	27	finally
  }
  
  public boolean isComplete() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   6: astore_2
    //   7: getstatic com/bumptech/glide/request/SingleRequest$Status.COMPLETE : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   10: astore_3
    //   11: aload_2
    //   12: aload_3
    //   13: if_acmpne -> 21
    //   16: iconst_1
    //   17: istore_1
    //   18: goto -> 23
    //   21: iconst_0
    //   22: istore_1
    //   23: aload_0
    //   24: monitorexit
    //   25: iload_1
    //   26: ireturn
    //   27: astore_2
    //   28: aload_0
    //   29: monitorexit
    //   30: aload_2
    //   31: athrow
    // Exception table:
    //   from	to	target	type
    //   2	11	27	finally
  }
  
  public boolean isEquivalentTo(Request paramRequest) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_1
    //   3: instanceof com/bumptech/glide/request/SingleRequest
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: iload_2
    //   10: ifeq -> 132
    //   13: aload_1
    //   14: checkcast com/bumptech/glide/request/SingleRequest
    //   17: astore_1
    //   18: aload_1
    //   19: monitorenter
    //   20: iload_3
    //   21: istore_2
    //   22: aload_0
    //   23: getfield overrideWidth : I
    //   26: aload_1
    //   27: getfield overrideWidth : I
    //   30: if_icmpne -> 119
    //   33: iload_3
    //   34: istore_2
    //   35: aload_0
    //   36: getfield overrideHeight : I
    //   39: aload_1
    //   40: getfield overrideHeight : I
    //   43: if_icmpne -> 119
    //   46: iload_3
    //   47: istore_2
    //   48: aload_0
    //   49: getfield model : Ljava/lang/Object;
    //   52: aload_1
    //   53: getfield model : Ljava/lang/Object;
    //   56: invokestatic bothModelsNullEquivalentOrEquals : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   59: ifeq -> 119
    //   62: iload_3
    //   63: istore_2
    //   64: aload_0
    //   65: getfield transcodeClass : Ljava/lang/Class;
    //   68: aload_1
    //   69: getfield transcodeClass : Ljava/lang/Class;
    //   72: invokevirtual equals : (Ljava/lang/Object;)Z
    //   75: ifeq -> 119
    //   78: iload_3
    //   79: istore_2
    //   80: aload_0
    //   81: getfield requestOptions : Lcom/bumptech/glide/request/BaseRequestOptions;
    //   84: aload_1
    //   85: getfield requestOptions : Lcom/bumptech/glide/request/BaseRequestOptions;
    //   88: invokevirtual equals : (Ljava/lang/Object;)Z
    //   91: ifeq -> 119
    //   94: iload_3
    //   95: istore_2
    //   96: aload_0
    //   97: getfield priority : Lcom/bumptech/glide/Priority;
    //   100: aload_1
    //   101: getfield priority : Lcom/bumptech/glide/Priority;
    //   104: if_acmpne -> 119
    //   107: iload_3
    //   108: istore_2
    //   109: aload_0
    //   110: aload_1
    //   111: invokespecial listenerCountEquals : (Lcom/bumptech/glide/request/SingleRequest;)Z
    //   114: ifeq -> 119
    //   117: iconst_1
    //   118: istore_2
    //   119: aload_1
    //   120: monitorexit
    //   121: aload_0
    //   122: monitorexit
    //   123: iload_2
    //   124: ireturn
    //   125: astore #4
    //   127: aload_1
    //   128: monitorexit
    //   129: aload #4
    //   131: athrow
    //   132: aload_0
    //   133: monitorexit
    //   134: iconst_0
    //   135: ireturn
    //   136: astore_1
    //   137: aload_0
    //   138: monitorexit
    //   139: aload_1
    //   140: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	136	finally
    //   13	20	136	finally
    //   22	33	125	finally
    //   35	46	125	finally
    //   48	62	125	finally
    //   64	78	125	finally
    //   80	94	125	finally
    //   96	107	125	finally
    //   109	117	125	finally
    //   119	121	125	finally
    //   127	129	125	finally
    //   129	132	136	finally
  }
  
  public boolean isFailed() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   6: astore_3
    //   7: getstatic com/bumptech/glide/request/SingleRequest$Status.FAILED : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   10: astore_2
    //   11: aload_3
    //   12: aload_2
    //   13: if_acmpne -> 21
    //   16: iconst_1
    //   17: istore_1
    //   18: goto -> 23
    //   21: iconst_0
    //   22: istore_1
    //   23: aload_0
    //   24: monitorexit
    //   25: iload_1
    //   26: ireturn
    //   27: astore_2
    //   28: aload_0
    //   29: monitorexit
    //   30: aload_2
    //   31: athrow
    // Exception table:
    //   from	to	target	type
    //   2	11	27	finally
  }
  
  public boolean isResourceSet() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokevirtual isComplete : ()Z
    //   6: istore_1
    //   7: aload_0
    //   8: monitorexit
    //   9: iload_1
    //   10: ireturn
    //   11: astore_2
    //   12: aload_0
    //   13: monitorexit
    //   14: aload_2
    //   15: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	11	finally
  }
  
  public boolean isRunning() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   6: getstatic com/bumptech/glide/request/SingleRequest$Status.RUNNING : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   9: if_acmpeq -> 34
    //   12: aload_0
    //   13: getfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   16: astore_2
    //   17: getstatic com/bumptech/glide/request/SingleRequest$Status.WAITING_FOR_SIZE : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   20: astore_3
    //   21: aload_2
    //   22: aload_3
    //   23: if_acmpne -> 29
    //   26: goto -> 34
    //   29: iconst_0
    //   30: istore_1
    //   31: goto -> 36
    //   34: iconst_1
    //   35: istore_1
    //   36: aload_0
    //   37: monitorexit
    //   38: iload_1
    //   39: ireturn
    //   40: astore_2
    //   41: aload_0
    //   42: monitorexit
    //   43: aload_2
    //   44: athrow
    // Exception table:
    //   from	to	target	type
    //   2	21	40	finally
  }
  
  public void onLoadFailed(GlideException paramGlideException) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: aload_1
    //   4: iconst_5
    //   5: invokespecial onLoadFailed : (Lcom/bumptech/glide/load/engine/GlideException;I)V
    //   8: aload_0
    //   9: monitorexit
    //   10: return
    //   11: astore_1
    //   12: aload_0
    //   13: monitorexit
    //   14: aload_1
    //   15: athrow
    // Exception table:
    //   from	to	target	type
    //   2	8	11	finally
  }
  
  public void onResourceReady(Resource<?> paramResource, DataSource paramDataSource) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield stateVerifier : Lcom/bumptech/glide/util/pool/StateVerifier;
    //   6: invokevirtual throwIfRecycled : ()V
    //   9: aload_0
    //   10: aconst_null
    //   11: putfield loadStatus : Lcom/bumptech/glide/load/engine/Engine$LoadStatus;
    //   14: aload_1
    //   15: ifnonnull -> 71
    //   18: new com/bumptech/glide/load/engine/GlideException
    //   21: astore_2
    //   22: new java/lang/StringBuilder
    //   25: astore_1
    //   26: aload_1
    //   27: invokespecial <init> : ()V
    //   30: aload_1
    //   31: ldc_w 'Expected to receive a Resource<R> with an object of '
    //   34: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   37: pop
    //   38: aload_1
    //   39: aload_0
    //   40: getfield transcodeClass : Ljava/lang/Class;
    //   43: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   46: pop
    //   47: aload_1
    //   48: ldc_w ' inside, but instead got null.'
    //   51: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   54: pop
    //   55: aload_2
    //   56: aload_1
    //   57: invokevirtual toString : ()Ljava/lang/String;
    //   60: invokespecial <init> : (Ljava/lang/String;)V
    //   63: aload_0
    //   64: aload_2
    //   65: invokevirtual onLoadFailed : (Lcom/bumptech/glide/load/engine/GlideException;)V
    //   68: aload_0
    //   69: monitorexit
    //   70: return
    //   71: aload_1
    //   72: invokeinterface get : ()Ljava/lang/Object;
    //   77: astore #5
    //   79: aload #5
    //   81: ifnull -> 135
    //   84: aload_0
    //   85: getfield transcodeClass : Ljava/lang/Class;
    //   88: aload #5
    //   90: invokevirtual getClass : ()Ljava/lang/Class;
    //   93: invokevirtual isAssignableFrom : (Ljava/lang/Class;)Z
    //   96: ifne -> 102
    //   99: goto -> 135
    //   102: aload_0
    //   103: invokespecial canSetResource : ()Z
    //   106: ifne -> 124
    //   109: aload_0
    //   110: aload_1
    //   111: invokespecial releaseResource : (Lcom/bumptech/glide/load/engine/Resource;)V
    //   114: aload_0
    //   115: getstatic com/bumptech/glide/request/SingleRequest$Status.COMPLETE : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   118: putfield status : Lcom/bumptech/glide/request/SingleRequest$Status;
    //   121: aload_0
    //   122: monitorexit
    //   123: return
    //   124: aload_0
    //   125: aload_1
    //   126: aload #5
    //   128: aload_2
    //   129: invokespecial onResourceReady : (Lcom/bumptech/glide/load/engine/Resource;Ljava/lang/Object;Lcom/bumptech/glide/load/DataSource;)V
    //   132: aload_0
    //   133: monitorexit
    //   134: return
    //   135: aload_0
    //   136: aload_1
    //   137: invokespecial releaseResource : (Lcom/bumptech/glide/load/engine/Resource;)V
    //   140: new com/bumptech/glide/load/engine/GlideException
    //   143: astore_3
    //   144: new java/lang/StringBuilder
    //   147: astore #4
    //   149: aload #4
    //   151: invokespecial <init> : ()V
    //   154: aload #4
    //   156: ldc_w 'Expected to receive an object of '
    //   159: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   162: pop
    //   163: aload #4
    //   165: aload_0
    //   166: getfield transcodeClass : Ljava/lang/Class;
    //   169: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   172: pop
    //   173: aload #4
    //   175: ldc_w ' but instead got '
    //   178: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   181: pop
    //   182: aload #5
    //   184: ifnull -> 196
    //   187: aload #5
    //   189: invokevirtual getClass : ()Ljava/lang/Class;
    //   192: astore_2
    //   193: goto -> 200
    //   196: ldc_w ''
    //   199: astore_2
    //   200: aload #4
    //   202: aload_2
    //   203: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   206: pop
    //   207: aload #4
    //   209: ldc_w '{'
    //   212: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   215: pop
    //   216: aload #4
    //   218: aload #5
    //   220: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   223: pop
    //   224: aload #4
    //   226: ldc_w '} inside Resource{'
    //   229: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   232: pop
    //   233: aload #4
    //   235: aload_1
    //   236: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   239: pop
    //   240: aload #4
    //   242: ldc_w '}.'
    //   245: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   248: pop
    //   249: aload #5
    //   251: ifnull -> 261
    //   254: ldc_w ''
    //   257: astore_1
    //   258: goto -> 265
    //   261: ldc_w ' To indicate failure return a null Resource object, rather than a Resource object containing null data.'
    //   264: astore_1
    //   265: aload #4
    //   267: aload_1
    //   268: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   271: pop
    //   272: aload_3
    //   273: aload #4
    //   275: invokevirtual toString : ()Ljava/lang/String;
    //   278: invokespecial <init> : (Ljava/lang/String;)V
    //   281: aload_0
    //   282: aload_3
    //   283: invokevirtual onLoadFailed : (Lcom/bumptech/glide/load/engine/GlideException;)V
    //   286: aload_0
    //   287: monitorexit
    //   288: return
    //   289: astore_1
    //   290: aload_0
    //   291: monitorexit
    //   292: aload_1
    //   293: athrow
    // Exception table:
    //   from	to	target	type
    //   2	14	289	finally
    //   18	68	289	finally
    //   71	79	289	finally
    //   84	99	289	finally
    //   102	121	289	finally
    //   124	132	289	finally
    //   135	182	289	finally
    //   187	193	289	finally
    //   200	249	289	finally
    //   265	286	289	finally
  }
  
  public void onSizeReady(int paramInt1, int paramInt2) {
    Exception exception;
    /* monitor enter ThisExpression{ObjectType{com/bumptech/glide/request/SingleRequest}} */
    try {
      this.stateVerifier.throwIfRecycled();
      boolean bool4 = IS_VERBOSE_LOGGABLE;
      if (bool4) {
        StringBuilder stringBuilder = new StringBuilder();
        this();
        stringBuilder.append("Got onSizeReady in ");
        stringBuilder.append(LogTime.getElapsedMillis(this.startTime));
        logV(stringBuilder.toString());
      } 
      Status status2 = this.status;
      Status status1 = Status.WAITING_FOR_SIZE;
      if (status2 != status1) {
        /* monitor exit ThisExpression{ObjectType{com/bumptech/glide/request/SingleRequest}} */
        return;
      } 
      this.status = Status.RUNNING;
      float f = this.requestOptions.getSizeMultiplier();
      this.width = maybeApplySizeMultiplier(paramInt1, f);
      this.height = maybeApplySizeMultiplier(paramInt2, f);
      if (bool4) {
        StringBuilder stringBuilder = new StringBuilder();
        this();
        stringBuilder.append("finished setup for calling load in ");
        stringBuilder.append(LogTime.getElapsedMillis(this.startTime));
        logV(stringBuilder.toString());
      } 
      Engine engine = this.engine;
      GlideContext glideContext = this.glideContext;
      Object object = this.model;
      Key key = this.requestOptions.getSignature();
      paramInt2 = this.width;
      paramInt1 = this.height;
      Class<?> clazz1 = this.requestOptions.getResourceClass();
      Class<R> clazz = this.transcodeClass;
      Priority priority = this.priority;
      DiskCacheStrategy diskCacheStrategy = this.requestOptions.getDiskCacheStrategy();
      Map<Class<?>, Transformation<?>> map = this.requestOptions.getTransformations();
      boolean bool7 = this.requestOptions.isTransformationRequired();
      boolean bool6 = this.requestOptions.isScaleOnlyOrNoTransform();
      Options options = this.requestOptions.getOptions();
      boolean bool2 = this.requestOptions.isMemoryCacheable();
      boolean bool3 = this.requestOptions.getUseUnlimitedSourceGeneratorsPool();
      boolean bool1 = this.requestOptions.getUseAnimationPool();
      boolean bool5 = this.requestOptions.getOnlyRetrieveFromCache();
      Executor executor = this.callbackExecutor;
      try {
        Engine.LoadStatus loadStatus = engine.load(glideContext, object, key, paramInt2, paramInt1, clazz1, clazz, priority, diskCacheStrategy, map, bool7, bool6, options, bool2, bool3, bool1, bool5, this, executor);
        try {
          this.loadStatus = loadStatus;
          if (this.status != Status.RUNNING)
            this.loadStatus = null; 
          if (bool4) {
            StringBuilder stringBuilder = new StringBuilder();
            this();
            stringBuilder.append("finished onSizeReady in ");
            stringBuilder.append(LogTime.getElapsedMillis(this.startTime));
            logV(stringBuilder.toString());
          } 
          /* monitor exit ThisExpression{ObjectType{com/bumptech/glide/request/SingleRequest}} */
          return;
        } finally {}
      } finally {}
    } finally {}
    /* monitor exit ThisExpression{ObjectType{com/bumptech/glide/request/SingleRequest}} */
    throw exception;
  }
  
  public void recycle() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokespecial assertNotCallingCallbacks : ()V
    //   6: aload_0
    //   7: aconst_null
    //   8: putfield context : Landroid/content/Context;
    //   11: aload_0
    //   12: aconst_null
    //   13: putfield glideContext : Lcom/bumptech/glide/GlideContext;
    //   16: aload_0
    //   17: aconst_null
    //   18: putfield model : Ljava/lang/Object;
    //   21: aload_0
    //   22: aconst_null
    //   23: putfield transcodeClass : Ljava/lang/Class;
    //   26: aload_0
    //   27: aconst_null
    //   28: putfield requestOptions : Lcom/bumptech/glide/request/BaseRequestOptions;
    //   31: aload_0
    //   32: iconst_m1
    //   33: putfield overrideWidth : I
    //   36: aload_0
    //   37: iconst_m1
    //   38: putfield overrideHeight : I
    //   41: aload_0
    //   42: aconst_null
    //   43: putfield target : Lcom/bumptech/glide/request/target/Target;
    //   46: aload_0
    //   47: aconst_null
    //   48: putfield requestListeners : Ljava/util/List;
    //   51: aload_0
    //   52: aconst_null
    //   53: putfield targetListener : Lcom/bumptech/glide/request/RequestListener;
    //   56: aload_0
    //   57: aconst_null
    //   58: putfield requestCoordinator : Lcom/bumptech/glide/request/RequestCoordinator;
    //   61: aload_0
    //   62: aconst_null
    //   63: putfield animationFactory : Lcom/bumptech/glide/request/transition/TransitionFactory;
    //   66: aload_0
    //   67: aconst_null
    //   68: putfield loadStatus : Lcom/bumptech/glide/load/engine/Engine$LoadStatus;
    //   71: aload_0
    //   72: aconst_null
    //   73: putfield errorDrawable : Landroid/graphics/drawable/Drawable;
    //   76: aload_0
    //   77: aconst_null
    //   78: putfield placeholderDrawable : Landroid/graphics/drawable/Drawable;
    //   81: aload_0
    //   82: aconst_null
    //   83: putfield fallbackDrawable : Landroid/graphics/drawable/Drawable;
    //   86: aload_0
    //   87: iconst_m1
    //   88: putfield width : I
    //   91: aload_0
    //   92: iconst_m1
    //   93: putfield height : I
    //   96: aload_0
    //   97: aconst_null
    //   98: putfield requestOrigin : Ljava/lang/RuntimeException;
    //   101: getstatic com/bumptech/glide/request/SingleRequest.POOL : Landroidx/core/util/Pools$Pool;
    //   104: aload_0
    //   105: invokeinterface release : (Ljava/lang/Object;)Z
    //   110: pop
    //   111: aload_0
    //   112: monitorexit
    //   113: return
    //   114: astore_1
    //   115: aload_0
    //   116: monitorexit
    //   117: aload_1
    //   118: athrow
    // Exception table:
    //   from	to	target	type
    //   2	111	114	finally
  }
  
  private enum Status {
    CLEARED, COMPLETE, FAILED, PENDING, RUNNING, WAITING_FOR_SIZE;
    
    private static final Status[] $VALUES;
    
    static {
      Status status2 = new Status("PENDING", 0);
      PENDING = status2;
      Status status3 = new Status("RUNNING", 1);
      RUNNING = status3;
      Status status5 = new Status("WAITING_FOR_SIZE", 2);
      WAITING_FOR_SIZE = status5;
      Status status6 = new Status("COMPLETE", 3);
      COMPLETE = status6;
      Status status4 = new Status("FAILED", 4);
      FAILED = status4;
      Status status1 = new Status("CLEARED", 5);
      CLEARED = status1;
      $VALUES = new Status[] { status2, status3, status5, status6, status4, status1 };
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\request\SingleRequest.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */