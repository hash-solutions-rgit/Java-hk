package com.huawei.hms.scankit;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.huawei.hms.scankit.p.aa;
import com.huawei.hms.scankit.util.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ViewfinderView extends View {
  public int a = 0;
  
  public int b = 0;
  
  private Paint c;
  
  private TextPaint d;
  
  private int e;
  
  private int f;
  
  private int g;
  
  private int h;
  
  private int i;
  
  private float j;
  
  private b k;
  
  private String l;
  
  private int m;
  
  private float n;
  
  private boolean o;
  
  private int p;
  
  private int q;
  
  private int r;
  
  private int s;
  
  private a t;
  
  private int u;
  
  private int v;
  
  private Rect w;
  
  private List<aa> x;
  
  private List<aa> y;
  
  public ViewfinderView(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public ViewfinderView(Context paramContext, AttributeSet paramAttributeSet) {
    this(paramContext, paramAttributeSet, 0);
  }
  
  public ViewfinderView(Context paramContext, AttributeSet paramAttributeSet, int paramInt) {
    super(paramContext, paramAttributeSet, paramInt);
    a(paramContext, paramAttributeSet);
  }
  
  public static int a(Context paramContext, int paramInt) {
    if (Build.VERSION.SDK_INT >= 23) {
      paramInt = paramContext.getColor(paramInt);
    } else {
      paramInt = paramContext.getResources().getColor(paramInt);
    } 
    return paramInt;
  }
  
  private void a(Context paramContext, AttributeSet paramAttributeSet) {
    TypedArray typedArray = paramContext.obtainStyledAttributes(paramAttributeSet, R.styleable.ViewfinderView);
    this.e = typedArray.getColor(R.styleable.ViewfinderView_scankit_maskColor, a(paramContext, R.color.scankit_viewfinder_mask));
    this.f = typedArray.getColor(R.styleable.ViewfinderView_scankit_frameColor, a(paramContext, R.color.scankit_viewfinder_frame));
    this.h = typedArray.getColor(R.styleable.ViewfinderView_scankit_cornerColor, a(paramContext, R.color.scankit_viewfinder_corner));
    this.g = typedArray.getColor(R.styleable.ViewfinderView_scankit_laserColor, a(paramContext, R.color.scankit_viewfinder_lasers));
    this.i = typedArray.getColor(R.styleable.ViewfinderView_scankit_resultPointColor, a(paramContext, R.color.scankit_viewfinder_result_point_color));
    this.l = typedArray.getString(R.styleable.ViewfinderView_scankit_labelText);
    this.m = typedArray.getColor(R.styleable.ViewfinderView_scankit_labelTextColor, a(paramContext, R.color.scankit_viewfinder_text_color));
    this.n = typedArray.getDimension(R.styleable.ViewfinderView_scankit_labelTextSize, TypedValue.applyDimension(2, 14.0F, getResources().getDisplayMetrics()));
    this.j = typedArray.getDimension(R.styleable.ViewfinderView_scankit_labelTextPadding, TypedValue.applyDimension(1, 24.0F, getResources().getDisplayMetrics()));
    this.k = b.a(typedArray.getInt(R.styleable.ViewfinderView_scankit_labelTextLocation, 0));
    this.o = typedArray.getBoolean(R.styleable.ViewfinderView_scankit_showResultPoint, false);
    this.r = typedArray.getDimensionPixelSize(R.styleable.ViewfinderView_scankit_frameWidth, 0);
    this.s = typedArray.getDimensionPixelSize(R.styleable.ViewfinderView_scankit_frameHeight, 0);
    this.t = a.a(typedArray.getInt(R.styleable.ViewfinderView_scankit_laserStyle, a.a(a.b)));
    this.u = typedArray.getInt(R.styleable.ViewfinderView_scankit_gridColumn, 20);
    this.v = (int)typedArray.getDimension(R.styleable.ViewfinderView_scankit_gridHeight, TypedValue.applyDimension(1, 40.0F, getResources().getDisplayMetrics()));
    typedArray.recycle();
    this.c = new Paint(1);
    this.d = new TextPaint(1);
    this.x = new ArrayList<aa>(5);
    this.y = null;
    if (!"HWTAH".equals(Build.DEVICE)) {
      this.p = (getDisplayMetrics()).widthPixels;
      int i = (getDisplayMetrics()).heightPixels;
      this.q = i;
      i = (int)(Math.min(this.p, i) * 0.694F);
      int j = this.r;
      if (j <= 0 || j > this.p)
        this.r = i; 
      j = this.s;
      if (j <= 0 || j > this.q)
        this.s = i; 
    } 
  }
  
  private void a(Canvas paramCanvas, Rect paramRect) {
    DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
    float f = displayMetrics.density;
    int i = displayMetrics.widthPixels;
    i = displayMetrics.heightPixels;
    if (!TextUtils.isEmpty(this.l)) {
      StaticLayout staticLayout;
      this.d.setColor(this.m);
      this.d.setTextSize(this.n);
      this.d.setTextAlign(Paint.Align.CENTER);
      if (Locale.getDefault() != null && ("ar".equals(Locale.getDefault().getLanguage()) || "ur".equals(Locale.getDefault().getLanguage()) || "ug".equals(Locale.getDefault().getLanguage()) || "iw".equals(Locale.getDefault().getLanguage()))) {
        staticLayout = new StaticLayout(this.l, this.d, paramCanvas.getWidth(), Layout.Alignment.ALIGN_OPPOSITE, 1.0F, 0.0F, true);
      } else {
        staticLayout = new StaticLayout(this.l, this.d, paramCanvas.getWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0F, 0.0F, true);
      } 
      if (this.k == b.b) {
        paramCanvas.translate((paramRect.left + paramRect.width() / 2), paramRect.bottom + this.j);
        staticLayout.draw(paramCanvas);
      } else {
        paramCanvas.translate((paramRect.left + paramRect.width() / 2), paramRect.top - this.j - staticLayout.getHeight());
        staticLayout.draw(paramCanvas);
      } 
    } 
  }
  
  private void a(Canvas paramCanvas, Rect paramRect, int paramInt1, int paramInt2) {
    this.c.setColor(this.e);
    float f = paramInt1;
    paramCanvas.drawRect(0.0F, 0.0F, f, paramRect.top, this.c);
    paramCanvas.drawRect(0.0F, paramRect.top, paramRect.left, (paramRect.bottom + 1), this.c);
    paramCanvas.drawRect((paramRect.right + 1), paramRect.top, f, (paramRect.bottom + 1), this.c);
    paramCanvas.drawRect(0.0F, (paramRect.bottom + 1), f, paramInt2, this.c);
  }
  
  private void b(Canvas paramCanvas, Rect paramRect) {
    this.c.setColor(this.h);
    paramCanvas.drawRect(paramRect.left, paramRect.top, (paramRect.left + 8), (paramRect.top + 40), this.c);
    paramCanvas.drawRect(paramRect.left, paramRect.top, (paramRect.left + 40), (paramRect.top + 8), this.c);
    paramCanvas.drawRect((paramRect.right - 8), paramRect.top, paramRect.right, (paramRect.top + 40), this.c);
    paramCanvas.drawRect((paramRect.right - 40), paramRect.top, paramRect.right, (paramRect.top + 8), this.c);
    paramCanvas.drawRect(paramRect.left, (paramRect.bottom - 8), (paramRect.left + 40), paramRect.bottom, this.c);
    paramCanvas.drawRect(paramRect.left, (paramRect.bottom - 40), (paramRect.left + 8), paramRect.bottom, this.c);
    paramCanvas.drawRect((paramRect.right - 8), (paramRect.bottom - 40), paramRect.right, paramRect.bottom, this.c);
    paramCanvas.drawRect((paramRect.right - 40), (paramRect.bottom - 8), paramRect.right, paramRect.bottom, this.c);
  }
  
  private void c(Canvas paramCanvas, Rect paramRect) {
    if (this.t != null) {
      this.c.setColor(this.g);
      int i = null.a[this.t.ordinal()];
      if (i != 1) {
        if (i == 2)
          e(paramCanvas, paramRect); 
      } else {
        d(paramCanvas, paramRect);
      } 
      this.c.setShader(null);
    } 
  }
  
  private void d(Canvas paramCanvas, Rect paramRect) {
    LinearGradient linearGradient = new LinearGradient(paramRect.left, this.a, paramRect.left, (this.a + 10), a(this.g), this.g, Shader.TileMode.MIRROR);
    this.c.setShader((Shader)linearGradient);
    if (this.a <= this.b) {
      paramCanvas.drawOval(new RectF((paramRect.left + 20), this.a, (paramRect.right - 20), (this.a + 10)), this.c);
      this.a += 8;
    } else {
      this.a = paramRect.top;
    } 
  }
  
  private void e(Canvas paramCanvas, Rect paramRect) {
    // Byte code:
    //   0: aload_0
    //   1: getfield c : Landroid/graphics/Paint;
    //   4: iconst_2
    //   5: i2f
    //   6: invokevirtual setStrokeWidth : (F)V
    //   9: aload_0
    //   10: getfield v : I
    //   13: ifle -> 56
    //   16: aload_0
    //   17: getfield a : I
    //   20: istore #7
    //   22: aload_2
    //   23: getfield top : I
    //   26: istore #9
    //   28: aload_0
    //   29: getfield v : I
    //   32: istore #8
    //   34: iload #7
    //   36: iload #9
    //   38: isub
    //   39: iload #8
    //   41: if_icmple -> 56
    //   44: aload_0
    //   45: getfield a : I
    //   48: iload #8
    //   50: isub
    //   51: istore #7
    //   53: goto -> 62
    //   56: aload_2
    //   57: getfield top : I
    //   60: istore #7
    //   62: aload_2
    //   63: getfield left : I
    //   66: aload_2
    //   67: invokevirtual width : ()I
    //   70: iconst_2
    //   71: idiv
    //   72: iadd
    //   73: i2f
    //   74: fstore_3
    //   75: iload #7
    //   77: i2f
    //   78: fstore #4
    //   80: aload_2
    //   81: getfield left : I
    //   84: aload_2
    //   85: invokevirtual width : ()I
    //   88: iconst_2
    //   89: idiv
    //   90: iadd
    //   91: i2f
    //   92: fstore #6
    //   94: aload_0
    //   95: getfield a : I
    //   98: i2f
    //   99: fstore #5
    //   101: aload_0
    //   102: aload_0
    //   103: getfield g : I
    //   106: invokevirtual a : (I)I
    //   109: istore #10
    //   111: iconst_0
    //   112: istore #8
    //   114: aload_0
    //   115: getfield g : I
    //   118: istore #9
    //   120: iconst_1
    //   121: istore #7
    //   123: getstatic android/graphics/Shader$TileMode.CLAMP : Landroid/graphics/Shader$TileMode;
    //   126: astore #11
    //   128: new android/graphics/LinearGradient
    //   131: dup
    //   132: fload_3
    //   133: fload #4
    //   135: fload #6
    //   137: fload #5
    //   139: iconst_2
    //   140: newarray int
    //   142: dup
    //   143: iconst_0
    //   144: iload #10
    //   146: iastore
    //   147: dup
    //   148: iconst_1
    //   149: iload #9
    //   151: iastore
    //   152: iconst_2
    //   153: newarray float
    //   155: dup
    //   156: iconst_0
    //   157: fconst_0
    //   158: fastore
    //   159: dup
    //   160: iconst_1
    //   161: fconst_1
    //   162: fastore
    //   163: aload #11
    //   165: invokespecial <init> : (FFFF[I[FLandroid/graphics/Shader$TileMode;)V
    //   168: astore #11
    //   170: aload_0
    //   171: getfield c : Landroid/graphics/Paint;
    //   174: aload #11
    //   176: invokevirtual setShader : (Landroid/graphics/Shader;)Landroid/graphics/Shader;
    //   179: pop
    //   180: aload_2
    //   181: invokevirtual width : ()I
    //   184: i2f
    //   185: fconst_1
    //   186: fmul
    //   187: aload_0
    //   188: getfield u : I
    //   191: i2f
    //   192: fdiv
    //   193: fstore_3
    //   194: iload #7
    //   196: aload_0
    //   197: getfield u : I
    //   200: if_icmpge -> 251
    //   203: aload_2
    //   204: getfield left : I
    //   207: i2f
    //   208: fstore #6
    //   210: iload #7
    //   212: i2f
    //   213: fload_3
    //   214: fmul
    //   215: fstore #5
    //   217: aload_1
    //   218: fload #6
    //   220: fload #5
    //   222: fadd
    //   223: fload #4
    //   225: aload_2
    //   226: getfield left : I
    //   229: i2f
    //   230: fload #5
    //   232: fadd
    //   233: aload_0
    //   234: getfield a : I
    //   237: i2f
    //   238: aload_0
    //   239: getfield c : Landroid/graphics/Paint;
    //   242: invokevirtual drawLine : (FFFFLandroid/graphics/Paint;)V
    //   245: iinc #7, 1
    //   248: goto -> 194
    //   251: aload_0
    //   252: getfield v : I
    //   255: ifle -> 289
    //   258: aload_0
    //   259: getfield a : I
    //   262: istore #9
    //   264: aload_2
    //   265: getfield top : I
    //   268: istore #10
    //   270: aload_0
    //   271: getfield v : I
    //   274: istore #7
    //   276: iload #9
    //   278: iload #10
    //   280: isub
    //   281: iload #7
    //   283: if_icmple -> 289
    //   286: goto -> 300
    //   289: aload_0
    //   290: getfield a : I
    //   293: aload_2
    //   294: getfield top : I
    //   297: isub
    //   298: istore #7
    //   300: iload #8
    //   302: i2f
    //   303: fstore #6
    //   305: fload #6
    //   307: iload #7
    //   309: i2f
    //   310: fload_3
    //   311: fdiv
    //   312: fcmpg
    //   313: ifgt -> 370
    //   316: aload_2
    //   317: getfield left : I
    //   320: i2f
    //   321: fstore #5
    //   323: aload_0
    //   324: getfield a : I
    //   327: i2f
    //   328: fstore #4
    //   330: fload #6
    //   332: fload_3
    //   333: fmul
    //   334: fstore #6
    //   336: aload_1
    //   337: fload #5
    //   339: fload #4
    //   341: fload #6
    //   343: fsub
    //   344: aload_2
    //   345: getfield right : I
    //   348: i2f
    //   349: aload_0
    //   350: getfield a : I
    //   353: i2f
    //   354: fload #6
    //   356: fsub
    //   357: aload_0
    //   358: getfield c : Landroid/graphics/Paint;
    //   361: invokevirtual drawLine : (FFFFLandroid/graphics/Paint;)V
    //   364: iinc #8, 1
    //   367: goto -> 300
    //   370: aload_0
    //   371: getfield a : I
    //   374: istore #7
    //   376: iload #7
    //   378: aload_0
    //   379: getfield b : I
    //   382: if_icmpge -> 397
    //   385: aload_0
    //   386: iload #7
    //   388: bipush #8
    //   390: iadd
    //   391: putfield a : I
    //   394: goto -> 405
    //   397: aload_0
    //   398: aload_2
    //   399: getfield top : I
    //   402: putfield a : I
    //   405: return
  }
  
  private void f(Canvas paramCanvas, Rect paramRect) {
    this.c.setColor(this.f);
    paramCanvas.drawRect(paramRect.left, paramRect.top, (paramRect.right + 1), (paramRect.top + 2), this.c);
    paramCanvas.drawRect(paramRect.left, (paramRect.top + 2), (paramRect.left + 2), (paramRect.bottom - 1), this.c);
    paramCanvas.drawRect((paramRect.right - 1), paramRect.top, (paramRect.right + 1), (paramRect.bottom - 1), this.c);
    paramCanvas.drawRect(paramRect.left, (paramRect.bottom - 1), (paramRect.right + 1), (paramRect.bottom + 1), this.c);
  }
  
  private void g(Canvas paramCanvas, Rect paramRect) {
    // Byte code:
    //   0: aload_0
    //   1: getfield o : Z
    //   4: ifne -> 8
    //   7: return
    //   8: aload_0
    //   9: getfield x : Ljava/util/List;
    //   12: astore_3
    //   13: aload_0
    //   14: getfield y : Ljava/util/List;
    //   17: astore_2
    //   18: aload_3
    //   19: invokeinterface isEmpty : ()Z
    //   24: ifeq -> 35
    //   27: aload_0
    //   28: aconst_null
    //   29: putfield y : Ljava/util/List;
    //   32: goto -> 131
    //   35: aload_0
    //   36: new java/util/ArrayList
    //   39: dup
    //   40: iconst_5
    //   41: invokespecial <init> : (I)V
    //   44: putfield x : Ljava/util/List;
    //   47: aload_0
    //   48: aload_3
    //   49: putfield y : Ljava/util/List;
    //   52: aload_0
    //   53: getfield c : Landroid/graphics/Paint;
    //   56: sipush #160
    //   59: invokevirtual setAlpha : (I)V
    //   62: aload_0
    //   63: getfield c : Landroid/graphics/Paint;
    //   66: aload_0
    //   67: getfield i : I
    //   70: invokevirtual setColor : (I)V
    //   73: aload_3
    //   74: monitorenter
    //   75: aload_3
    //   76: invokeinterface iterator : ()Ljava/util/Iterator;
    //   81: astore #5
    //   83: aload #5
    //   85: invokeinterface hasNext : ()Z
    //   90: ifeq -> 129
    //   93: aload #5
    //   95: invokeinterface next : ()Ljava/lang/Object;
    //   100: checkcast com/huawei/hms/scankit/p/aa
    //   103: astore #4
    //   105: aload_1
    //   106: aload #4
    //   108: invokevirtual a : ()F
    //   111: aload #4
    //   113: invokevirtual b : ()F
    //   116: ldc_w 10.0
    //   119: aload_0
    //   120: getfield c : Landroid/graphics/Paint;
    //   123: invokevirtual drawCircle : (FFFLandroid/graphics/Paint;)V
    //   126: goto -> 83
    //   129: aload_3
    //   130: monitorexit
    //   131: aload_2
    //   132: ifnull -> 218
    //   135: aload_0
    //   136: getfield c : Landroid/graphics/Paint;
    //   139: bipush #80
    //   141: invokevirtual setAlpha : (I)V
    //   144: aload_0
    //   145: getfield c : Landroid/graphics/Paint;
    //   148: aload_0
    //   149: getfield i : I
    //   152: invokevirtual setColor : (I)V
    //   155: aload_2
    //   156: monitorenter
    //   157: aload_2
    //   158: invokeinterface iterator : ()Ljava/util/Iterator;
    //   163: astore_3
    //   164: aload_3
    //   165: invokeinterface hasNext : ()Z
    //   170: ifeq -> 208
    //   173: aload_3
    //   174: invokeinterface next : ()Ljava/lang/Object;
    //   179: checkcast com/huawei/hms/scankit/p/aa
    //   182: astore #4
    //   184: aload_1
    //   185: aload #4
    //   187: invokevirtual a : ()F
    //   190: aload #4
    //   192: invokevirtual b : ()F
    //   195: ldc_w 10.0
    //   198: aload_0
    //   199: getfield c : Landroid/graphics/Paint;
    //   202: invokevirtual drawCircle : (FFFLandroid/graphics/Paint;)V
    //   205: goto -> 164
    //   208: aload_2
    //   209: monitorexit
    //   210: goto -> 218
    //   213: astore_1
    //   214: aload_2
    //   215: monitorexit
    //   216: aload_1
    //   217: athrow
    //   218: return
    //   219: astore_1
    //   220: aload_3
    //   221: monitorexit
    //   222: aload_1
    //   223: athrow
    // Exception table:
    //   from	to	target	type
    //   75	83	219	finally
    //   83	126	219	finally
    //   129	131	219	finally
    //   157	164	213	finally
    //   164	205	213	finally
    //   208	210	213	finally
    //   214	216	213	finally
    //   220	222	219	finally
  }
  
  private DisplayMetrics getDisplayMetrics() {
    return getResources().getDisplayMetrics();
  }
  
  public int a(int paramInt) {
    String str2 = Integer.toHexString(paramInt);
    paramInt = str2.length();
    String str1 = "01";
    if (paramInt > 2) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("01");
      stringBuilder.append(str2.substring(2));
      str1 = stringBuilder.toString();
    } else {
      a.d("ViewfinderView", "hax.length is small 2");
    } 
    return Integer.valueOf(str1, 16).intValue();
  }
  
  public void a() {
    invalidate();
  }
  
  public void a(aa paramaa) {
    if (this.o)
      synchronized (this.x) {
        null.add(paramaa);
        int i = null.size();
        if (i > 20)
          null.subList(0, i - 10).clear(); 
      }  
  }
  
  public void onDraw(Canvas paramCanvas) {
    Rect rect = this.w;
    if (rect == null)
      return; 
    if (this.a == 0 || this.b == 0) {
      this.a = rect.top;
      this.b = this.w.bottom - 10;
    } 
    int j = paramCanvas.getWidth();
    int i = paramCanvas.getHeight();
    a(paramCanvas, this.w, j, i);
    c(paramCanvas, this.w);
    f(paramCanvas, this.w);
    b(paramCanvas, this.w);
    a(paramCanvas, this.w);
    g(paramCanvas, this.w);
    postInvalidateDelayed(15L, this.w.left - 20, this.w.top - 20, this.w.right + 20, this.w.bottom + 20);
  }
  
  protected void onMeasure(int paramInt1, int paramInt2) {
    super.onMeasure(paramInt1, paramInt2);
    if (!"HWTAH".equals(Build.DEVICE)) {
      paramInt1 = (this.p - this.r) / 2 + getPaddingLeft() - getPaddingRight();
      paramInt2 = (this.q - this.s) / 2 + getPaddingTop() - getPaddingBottom();
      this.w = new Rect(paramInt1, paramInt2, this.r + paramInt1, this.s + paramInt2);
    } 
  }
  
  protected void onSizeChanged(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    super.onSizeChanged(paramInt1, paramInt2, paramInt3, paramInt4);
    if ("HWTAH".equals(Build.DEVICE))
      try {
        this.p = paramInt1;
        this.q = paramInt2;
        paramInt1 = (int)(Math.min(paramInt1, paramInt2) * 0.694F);
        paramInt2 = this.r;
        if (paramInt2 <= 0 || paramInt2 > this.p)
          this.r = paramInt1; 
        paramInt2 = this.s;
        if (paramInt2 <= 0 || paramInt2 > this.q)
          this.s = paramInt1; 
        paramInt1 = (this.p - this.r) / 2 + getPaddingLeft() - getPaddingRight();
        paramInt2 = (this.q - this.s) / 2 + getPaddingTop() - getPaddingBottom();
        Rect rect = new Rect();
        this(paramInt1, paramInt2, this.r + paramInt1, this.s + paramInt2);
        this.w = rect;
      } catch (RuntimeException runtimeException) {
        a.d("runTime", "RuntimeException");
      } catch (Exception exception) {
        a.d("Exception", "Exception");
      }  
  }
  
  public void setLabelText(String paramString) {
    this.l = paramString;
  }
  
  public void setLabelTextColor(int paramInt) {
    this.m = paramInt;
  }
  
  public void setLabelTextColorResource(int paramInt) {
    this.m = a(getContext(), paramInt);
  }
  
  public void setLabelTextSize(float paramFloat) {
    this.n = paramFloat;
  }
  
  public void setLaserStyle(a parama) {
    this.t = parama;
  }
  
  public void setShowResultPoint(boolean paramBoolean) {
    this.o = paramBoolean;
  }
  
  public enum a {
    a, b, c;
    
    private static final a[] e;
    
    private int d;
    
    static {
      a a3 = new a("NONE", 0, 0);
      a = a3;
      a a1 = new a("LINE", 1, 1);
      b = a1;
      a a2 = new a("GRID", 2, 2);
      c = a2;
      e = new a[] { a3, a1, a2 };
    }
    
    a(int param1Int1) {
      this.d = param1Int1;
    }
    
    private static a b(int param1Int) {
      for (a a1 : values()) {
        if (a1.d == param1Int)
          return a1; 
      } 
      return b;
    }
  }
  
  public enum b {
    a, b;
    
    private static final b[] d;
    
    private int c;
    
    static {
      b b1 = new b("TOP", 0, 0);
      a = b1;
      b b2 = new b("BOTTOM", 1, 1);
      b = b2;
      d = new b[] { b1, b2 };
    }
    
    b(int param1Int1) {
      this.c = param1Int1;
    }
    
    private static b b(int param1Int) {
      for (b b1 : values()) {
        if (b1.c == param1Int)
          return b1; 
      } 
      return a;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\ViewfinderView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */