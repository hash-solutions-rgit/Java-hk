package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class LruBitmapPool implements BitmapPool {
  private static final Bitmap.Config DEFAULT_CONFIG = Bitmap.Config.ARGB_8888;
  
  private static final String TAG = "LruBitmapPool";
  
  private final Set<Bitmap.Config> allowedConfigs;
  
  private long currentSize;
  
  private int evictions;
  
  private int hits;
  
  private final long initialMaxSize;
  
  private long maxSize;
  
  private int misses;
  
  private int puts;
  
  private final LruPoolStrategy strategy;
  
  private final BitmapTracker tracker;
  
  public LruBitmapPool(long paramLong) {
    this(paramLong, getDefaultStrategy(), getDefaultAllowedConfigs());
  }
  
  LruBitmapPool(long paramLong, LruPoolStrategy paramLruPoolStrategy, Set<Bitmap.Config> paramSet) {
    this.initialMaxSize = paramLong;
    this.maxSize = paramLong;
    this.strategy = paramLruPoolStrategy;
    this.allowedConfigs = paramSet;
    this.tracker = new NullBitmapTracker();
  }
  
  public LruBitmapPool(long paramLong, Set<Bitmap.Config> paramSet) {
    this(paramLong, getDefaultStrategy(), paramSet);
  }
  
  private static void assertNotHardwareConfig(Bitmap.Config paramConfig) {
    if (Build.VERSION.SDK_INT < 26)
      return; 
    if (paramConfig != Bitmap.Config.HARDWARE)
      return; 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Cannot create a mutable Bitmap with config: ");
    stringBuilder.append(paramConfig);
    stringBuilder.append(". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  private static Bitmap createBitmap(int paramInt1, int paramInt2, Bitmap.Config paramConfig) {
    if (paramConfig == null)
      paramConfig = DEFAULT_CONFIG; 
    return Bitmap.createBitmap(paramInt1, paramInt2, paramConfig);
  }
  
  private void dump() {
    if (Log.isLoggable("LruBitmapPool", 2))
      dumpUnchecked(); 
  }
  
  private void dumpUnchecked() {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Hits=");
    stringBuilder.append(this.hits);
    stringBuilder.append(", misses=");
    stringBuilder.append(this.misses);
    stringBuilder.append(", puts=");
    stringBuilder.append(this.puts);
    stringBuilder.append(", evictions=");
    stringBuilder.append(this.evictions);
    stringBuilder.append(", currentSize=");
    stringBuilder.append(this.currentSize);
    stringBuilder.append(", maxSize=");
    stringBuilder.append(this.maxSize);
    stringBuilder.append("\nStrategy=");
    stringBuilder.append(this.strategy);
    Log.v("LruBitmapPool", stringBuilder.toString());
  }
  
  private void evict() {
    trimToSize(this.maxSize);
  }
  
  private static Set<Bitmap.Config> getDefaultAllowedConfigs() {
    HashSet<? extends Bitmap.Config> hashSet = new HashSet(Arrays.asList((Object[])Bitmap.Config.values()));
    if (Build.VERSION.SDK_INT >= 19)
      hashSet.add(null); 
    if (Build.VERSION.SDK_INT >= 26)
      hashSet.remove(Bitmap.Config.HARDWARE); 
    return Collections.unmodifiableSet(hashSet);
  }
  
  private static LruPoolStrategy getDefaultStrategy() {
    AttributeStrategy attributeStrategy;
    if (Build.VERSION.SDK_INT >= 19) {
      SizeConfigStrategy sizeConfigStrategy = new SizeConfigStrategy();
    } else {
      attributeStrategy = new AttributeStrategy();
    } 
    return attributeStrategy;
  }
  
  private Bitmap getDirtyOrNull(int paramInt1, int paramInt2, Bitmap.Config paramConfig) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_3
    //   3: invokestatic assertNotHardwareConfig : (Landroid/graphics/Bitmap$Config;)V
    //   6: aload_0
    //   7: getfield strategy : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruPoolStrategy;
    //   10: astore #5
    //   12: aload_3
    //   13: ifnull -> 22
    //   16: aload_3
    //   17: astore #4
    //   19: goto -> 27
    //   22: getstatic com/bumptech/glide/load/engine/bitmap_recycle/LruBitmapPool.DEFAULT_CONFIG : Landroid/graphics/Bitmap$Config;
    //   25: astore #4
    //   27: aload #5
    //   29: iload_1
    //   30: iload_2
    //   31: aload #4
    //   33: invokeinterface get : (IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;
    //   38: astore #4
    //   40: aload #4
    //   42: ifnonnull -> 114
    //   45: ldc 'LruBitmapPool'
    //   47: iconst_3
    //   48: invokestatic isLoggable : (Ljava/lang/String;I)Z
    //   51: ifeq -> 101
    //   54: new java/lang/StringBuilder
    //   57: astore #5
    //   59: aload #5
    //   61: invokespecial <init> : ()V
    //   64: aload #5
    //   66: ldc 'Missing bitmap='
    //   68: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   71: pop
    //   72: aload #5
    //   74: aload_0
    //   75: getfield strategy : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruPoolStrategy;
    //   78: iload_1
    //   79: iload_2
    //   80: aload_3
    //   81: invokeinterface logBitmap : (IILandroid/graphics/Bitmap$Config;)Ljava/lang/String;
    //   86: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   89: pop
    //   90: ldc 'LruBitmapPool'
    //   92: aload #5
    //   94: invokevirtual toString : ()Ljava/lang/String;
    //   97: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)I
    //   100: pop
    //   101: aload_0
    //   102: aload_0
    //   103: getfield misses : I
    //   106: iconst_1
    //   107: iadd
    //   108: putfield misses : I
    //   111: goto -> 161
    //   114: aload_0
    //   115: aload_0
    //   116: getfield hits : I
    //   119: iconst_1
    //   120: iadd
    //   121: putfield hits : I
    //   124: aload_0
    //   125: aload_0
    //   126: getfield currentSize : J
    //   129: aload_0
    //   130: getfield strategy : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruPoolStrategy;
    //   133: aload #4
    //   135: invokeinterface getSize : (Landroid/graphics/Bitmap;)I
    //   140: i2l
    //   141: lsub
    //   142: putfield currentSize : J
    //   145: aload_0
    //   146: getfield tracker : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruBitmapPool$BitmapTracker;
    //   149: aload #4
    //   151: invokeinterface remove : (Landroid/graphics/Bitmap;)V
    //   156: aload #4
    //   158: invokestatic normalize : (Landroid/graphics/Bitmap;)V
    //   161: ldc 'LruBitmapPool'
    //   163: iconst_2
    //   164: invokestatic isLoggable : (Ljava/lang/String;I)Z
    //   167: ifeq -> 217
    //   170: new java/lang/StringBuilder
    //   173: astore #5
    //   175: aload #5
    //   177: invokespecial <init> : ()V
    //   180: aload #5
    //   182: ldc 'Get bitmap='
    //   184: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   187: pop
    //   188: aload #5
    //   190: aload_0
    //   191: getfield strategy : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruPoolStrategy;
    //   194: iload_1
    //   195: iload_2
    //   196: aload_3
    //   197: invokeinterface logBitmap : (IILandroid/graphics/Bitmap$Config;)Ljava/lang/String;
    //   202: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   205: pop
    //   206: ldc 'LruBitmapPool'
    //   208: aload #5
    //   210: invokevirtual toString : ()Ljava/lang/String;
    //   213: invokestatic v : (Ljava/lang/String;Ljava/lang/String;)I
    //   216: pop
    //   217: aload_0
    //   218: invokespecial dump : ()V
    //   221: aload_0
    //   222: monitorexit
    //   223: aload #4
    //   225: areturn
    //   226: astore_3
    //   227: aload_0
    //   228: monitorexit
    //   229: aload_3
    //   230: athrow
    // Exception table:
    //   from	to	target	type
    //   2	12	226	finally
    //   22	27	226	finally
    //   27	40	226	finally
    //   45	101	226	finally
    //   101	111	226	finally
    //   114	161	226	finally
    //   161	217	226	finally
    //   217	221	226	finally
  }
  
  private static void maybeSetPreMultiplied(Bitmap paramBitmap) {
    if (Build.VERSION.SDK_INT >= 19)
      paramBitmap.setPremultiplied(true); 
  }
  
  private static void normalize(Bitmap paramBitmap) {
    paramBitmap.setHasAlpha(true);
    maybeSetPreMultiplied(paramBitmap);
  }
  
  private void trimToSize(long paramLong) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield currentSize : J
    //   6: lload_1
    //   7: lcmp
    //   8: ifle -> 160
    //   11: aload_0
    //   12: getfield strategy : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruPoolStrategy;
    //   15: invokeinterface removeLast : ()Landroid/graphics/Bitmap;
    //   20: astore #4
    //   22: aload #4
    //   24: ifnonnull -> 56
    //   27: ldc 'LruBitmapPool'
    //   29: iconst_5
    //   30: invokestatic isLoggable : (Ljava/lang/String;I)Z
    //   33: ifeq -> 48
    //   36: ldc 'LruBitmapPool'
    //   38: ldc 'Size mismatch, resetting'
    //   40: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   43: pop
    //   44: aload_0
    //   45: invokespecial dumpUnchecked : ()V
    //   48: aload_0
    //   49: lconst_0
    //   50: putfield currentSize : J
    //   53: aload_0
    //   54: monitorexit
    //   55: return
    //   56: aload_0
    //   57: getfield tracker : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruBitmapPool$BitmapTracker;
    //   60: aload #4
    //   62: invokeinterface remove : (Landroid/graphics/Bitmap;)V
    //   67: aload_0
    //   68: aload_0
    //   69: getfield currentSize : J
    //   72: aload_0
    //   73: getfield strategy : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruPoolStrategy;
    //   76: aload #4
    //   78: invokeinterface getSize : (Landroid/graphics/Bitmap;)I
    //   83: i2l
    //   84: lsub
    //   85: putfield currentSize : J
    //   88: aload_0
    //   89: aload_0
    //   90: getfield evictions : I
    //   93: iconst_1
    //   94: iadd
    //   95: putfield evictions : I
    //   98: ldc 'LruBitmapPool'
    //   100: iconst_3
    //   101: invokestatic isLoggable : (Ljava/lang/String;I)Z
    //   104: ifeq -> 148
    //   107: new java/lang/StringBuilder
    //   110: astore_3
    //   111: aload_3
    //   112: invokespecial <init> : ()V
    //   115: aload_3
    //   116: ldc 'Evicting bitmap='
    //   118: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   121: pop
    //   122: aload_3
    //   123: aload_0
    //   124: getfield strategy : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruPoolStrategy;
    //   127: aload #4
    //   129: invokeinterface logBitmap : (Landroid/graphics/Bitmap;)Ljava/lang/String;
    //   134: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   137: pop
    //   138: ldc 'LruBitmapPool'
    //   140: aload_3
    //   141: invokevirtual toString : ()Ljava/lang/String;
    //   144: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)I
    //   147: pop
    //   148: aload_0
    //   149: invokespecial dump : ()V
    //   152: aload #4
    //   154: invokevirtual recycle : ()V
    //   157: goto -> 2
    //   160: aload_0
    //   161: monitorexit
    //   162: return
    //   163: astore_3
    //   164: aload_0
    //   165: monitorexit
    //   166: aload_3
    //   167: athrow
    // Exception table:
    //   from	to	target	type
    //   2	22	163	finally
    //   27	48	163	finally
    //   48	53	163	finally
    //   56	148	163	finally
    //   148	157	163	finally
  }
  
  public void clearMemory() {
    if (Log.isLoggable("LruBitmapPool", 3))
      Log.d("LruBitmapPool", "clearMemory"); 
    trimToSize(0L);
  }
  
  public Bitmap get(int paramInt1, int paramInt2, Bitmap.Config paramConfig) {
    Bitmap bitmap1;
    Bitmap bitmap2 = getDirtyOrNull(paramInt1, paramInt2, paramConfig);
    if (bitmap2 != null) {
      bitmap2.eraseColor(0);
      bitmap1 = bitmap2;
    } else {
      bitmap1 = createBitmap(paramInt1, paramInt2, (Bitmap.Config)bitmap1);
    } 
    return bitmap1;
  }
  
  public Bitmap getDirty(int paramInt1, int paramInt2, Bitmap.Config paramConfig) {
    Bitmap bitmap2 = getDirtyOrNull(paramInt1, paramInt2, paramConfig);
    Bitmap bitmap1 = bitmap2;
    if (bitmap2 == null)
      bitmap1 = createBitmap(paramInt1, paramInt2, paramConfig); 
    return bitmap1;
  }
  
  public long getMaxSize() {
    return this.maxSize;
  }
  
  public void put(Bitmap paramBitmap) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_1
    //   3: ifnull -> 288
    //   6: aload_1
    //   7: invokevirtual isRecycled : ()Z
    //   10: ifne -> 271
    //   13: aload_1
    //   14: invokevirtual isMutable : ()Z
    //   17: ifeq -> 171
    //   20: aload_0
    //   21: getfield strategy : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruPoolStrategy;
    //   24: aload_1
    //   25: invokeinterface getSize : (Landroid/graphics/Bitmap;)I
    //   30: i2l
    //   31: aload_0
    //   32: getfield maxSize : J
    //   35: lcmp
    //   36: ifgt -> 171
    //   39: aload_0
    //   40: getfield allowedConfigs : Ljava/util/Set;
    //   43: aload_1
    //   44: invokevirtual getConfig : ()Landroid/graphics/Bitmap$Config;
    //   47: invokeinterface contains : (Ljava/lang/Object;)Z
    //   52: ifne -> 58
    //   55: goto -> 171
    //   58: aload_0
    //   59: getfield strategy : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruPoolStrategy;
    //   62: aload_1
    //   63: invokeinterface getSize : (Landroid/graphics/Bitmap;)I
    //   68: istore_2
    //   69: aload_0
    //   70: getfield strategy : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruPoolStrategy;
    //   73: aload_1
    //   74: invokeinterface put : (Landroid/graphics/Bitmap;)V
    //   79: aload_0
    //   80: getfield tracker : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruBitmapPool$BitmapTracker;
    //   83: aload_1
    //   84: invokeinterface add : (Landroid/graphics/Bitmap;)V
    //   89: aload_0
    //   90: aload_0
    //   91: getfield puts : I
    //   94: iconst_1
    //   95: iadd
    //   96: putfield puts : I
    //   99: aload_0
    //   100: aload_0
    //   101: getfield currentSize : J
    //   104: iload_2
    //   105: i2l
    //   106: ladd
    //   107: putfield currentSize : J
    //   110: ldc 'LruBitmapPool'
    //   112: iconst_2
    //   113: invokestatic isLoggable : (Ljava/lang/String;I)Z
    //   116: ifeq -> 160
    //   119: new java/lang/StringBuilder
    //   122: astore_3
    //   123: aload_3
    //   124: invokespecial <init> : ()V
    //   127: aload_3
    //   128: ldc_w 'Put bitmap in pool='
    //   131: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   134: pop
    //   135: aload_3
    //   136: aload_0
    //   137: getfield strategy : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruPoolStrategy;
    //   140: aload_1
    //   141: invokeinterface logBitmap : (Landroid/graphics/Bitmap;)Ljava/lang/String;
    //   146: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   149: pop
    //   150: ldc 'LruBitmapPool'
    //   152: aload_3
    //   153: invokevirtual toString : ()Ljava/lang/String;
    //   156: invokestatic v : (Ljava/lang/String;Ljava/lang/String;)I
    //   159: pop
    //   160: aload_0
    //   161: invokespecial dump : ()V
    //   164: aload_0
    //   165: invokespecial evict : ()V
    //   168: aload_0
    //   169: monitorexit
    //   170: return
    //   171: ldc 'LruBitmapPool'
    //   173: iconst_2
    //   174: invokestatic isLoggable : (Ljava/lang/String;I)Z
    //   177: ifeq -> 264
    //   180: new java/lang/StringBuilder
    //   183: astore_3
    //   184: aload_3
    //   185: invokespecial <init> : ()V
    //   188: aload_3
    //   189: ldc_w 'Reject bitmap from pool, bitmap: '
    //   192: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   195: pop
    //   196: aload_3
    //   197: aload_0
    //   198: getfield strategy : Lcom/bumptech/glide/load/engine/bitmap_recycle/LruPoolStrategy;
    //   201: aload_1
    //   202: invokeinterface logBitmap : (Landroid/graphics/Bitmap;)Ljava/lang/String;
    //   207: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   210: pop
    //   211: aload_3
    //   212: ldc_w ', is mutable: '
    //   215: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   218: pop
    //   219: aload_3
    //   220: aload_1
    //   221: invokevirtual isMutable : ()Z
    //   224: invokevirtual append : (Z)Ljava/lang/StringBuilder;
    //   227: pop
    //   228: aload_3
    //   229: ldc_w ', is allowed config: '
    //   232: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   235: pop
    //   236: aload_3
    //   237: aload_0
    //   238: getfield allowedConfigs : Ljava/util/Set;
    //   241: aload_1
    //   242: invokevirtual getConfig : ()Landroid/graphics/Bitmap$Config;
    //   245: invokeinterface contains : (Ljava/lang/Object;)Z
    //   250: invokevirtual append : (Z)Ljava/lang/StringBuilder;
    //   253: pop
    //   254: ldc 'LruBitmapPool'
    //   256: aload_3
    //   257: invokevirtual toString : ()Ljava/lang/String;
    //   260: invokestatic v : (Ljava/lang/String;Ljava/lang/String;)I
    //   263: pop
    //   264: aload_1
    //   265: invokevirtual recycle : ()V
    //   268: aload_0
    //   269: monitorexit
    //   270: return
    //   271: new java/lang/IllegalStateException
    //   274: astore_1
    //   275: aload_1
    //   276: ldc_w 'Cannot pool recycled bitmap'
    //   279: invokespecial <init> : (Ljava/lang/String;)V
    //   282: aload_1
    //   283: athrow
    //   284: astore_1
    //   285: goto -> 301
    //   288: new java/lang/NullPointerException
    //   291: astore_1
    //   292: aload_1
    //   293: ldc_w 'Bitmap must not be null'
    //   296: invokespecial <init> : (Ljava/lang/String;)V
    //   299: aload_1
    //   300: athrow
    //   301: aload_0
    //   302: monitorexit
    //   303: aload_1
    //   304: athrow
    // Exception table:
    //   from	to	target	type
    //   6	55	284	finally
    //   58	160	284	finally
    //   160	168	284	finally
    //   171	264	284	finally
    //   264	268	284	finally
    //   271	284	284	finally
    //   288	301	284	finally
  }
  
  public void setSizeMultiplier(float paramFloat) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: aload_0
    //   4: getfield initialMaxSize : J
    //   7: l2f
    //   8: fload_1
    //   9: fmul
    //   10: invokestatic round : (F)I
    //   13: i2l
    //   14: putfield maxSize : J
    //   17: aload_0
    //   18: invokespecial evict : ()V
    //   21: aload_0
    //   22: monitorexit
    //   23: return
    //   24: astore_2
    //   25: aload_0
    //   26: monitorexit
    //   27: aload_2
    //   28: athrow
    // Exception table:
    //   from	to	target	type
    //   2	21	24	finally
  }
  
  public void trimMemory(int paramInt) {
    if (Log.isLoggable("LruBitmapPool", 3)) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("trimMemory, level=");
      stringBuilder.append(paramInt);
      Log.d("LruBitmapPool", stringBuilder.toString());
    } 
    if (paramInt >= 40) {
      clearMemory();
    } else if (paramInt >= 20 || paramInt == 15) {
      trimToSize(getMaxSize() / 2L);
    } 
  }
  
  private static interface BitmapTracker {
    void add(Bitmap param1Bitmap);
    
    void remove(Bitmap param1Bitmap);
  }
  
  private static final class NullBitmapTracker implements BitmapTracker {
    public void add(Bitmap param1Bitmap) {}
    
    public void remove(Bitmap param1Bitmap) {}
  }
  
  private static class ThrowingBitmapTracker implements BitmapTracker {
    private final Set<Bitmap> bitmaps = Collections.synchronizedSet(new HashSet<Bitmap>());
    
    public void add(Bitmap param1Bitmap) {
      if (!this.bitmaps.contains(param1Bitmap)) {
        this.bitmaps.add(param1Bitmap);
        return;
      } 
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("Can't add already added bitmap: ");
      stringBuilder.append(param1Bitmap);
      stringBuilder.append(" [");
      stringBuilder.append(param1Bitmap.getWidth());
      stringBuilder.append("x");
      stringBuilder.append(param1Bitmap.getHeight());
      stringBuilder.append("]");
      throw new IllegalStateException(stringBuilder.toString());
    }
    
    public void remove(Bitmap param1Bitmap) {
      if (this.bitmaps.contains(param1Bitmap)) {
        this.bitmaps.remove(param1Bitmap);
        return;
      } 
      throw new IllegalStateException("Cannot remove bitmap not in tracker");
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\engine\bitmap_recycle\LruBitmapPool.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */