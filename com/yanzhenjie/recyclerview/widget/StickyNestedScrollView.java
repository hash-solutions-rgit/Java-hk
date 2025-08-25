package com.yanzhenjie.recyclerview.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.List;

public class StickyNestedScrollView extends NestedScrollView {
  private static final int DEFAULT_SHADOW_HEIGHT = 10;
  
  public static final String FLAG_HASTRANSPARENCY = "-hastransparency";
  
  public static final String FLAG_NONCONSTANT = "-nonconstant";
  
  public static final String STICKY_TAG = "sticky";
  
  private boolean clipToPaddingHasBeenSet;
  
  private boolean clippingToPadding;
  
  private View currentlyStickingView;
  
  private boolean hasNotDoneActionDown = true;
  
  private final Runnable invalidateRunnable = new Runnable() {
      final StickyNestedScrollView this$0;
      
      public void run() {
        if (StickyNestedScrollView.this.currentlyStickingView != null) {
          StickyNestedScrollView stickyNestedScrollView = StickyNestedScrollView.this;
          int k = stickyNestedScrollView.getLeftForViewRelativeOnlyChild(stickyNestedScrollView.currentlyStickingView);
          stickyNestedScrollView = StickyNestedScrollView.this;
          int j = stickyNestedScrollView.getBottomForViewRelativeOnlyChild(stickyNestedScrollView.currentlyStickingView);
          stickyNestedScrollView = StickyNestedScrollView.this;
          int m = stickyNestedScrollView.getRightForViewRelativeOnlyChild(stickyNestedScrollView.currentlyStickingView);
          int i = (int)(StickyNestedScrollView.this.getScrollY() + StickyNestedScrollView.this.currentlyStickingView.getHeight() + StickyNestedScrollView.this.stickyViewTopOffset);
          StickyNestedScrollView.this.invalidate(k, j, m, i);
        } 
        StickyNestedScrollView.this.postDelayed(this, 16L);
      }
    };
  
  private List<OnViewStickyListener> mOnViewStickyListeners;
  
  private Drawable mShadowDrawable;
  
  private int mShadowHeight = 10;
  
  private boolean redirectTouchesToStickyView;
  
  private int stickyViewLeftOffset;
  
  private float stickyViewTopOffset;
  
  private ArrayList<View> stickyViews;
  
  public StickyNestedScrollView(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public StickyNestedScrollView(Context paramContext, AttributeSet paramAttributeSet) {
    this(paramContext, paramAttributeSet, 16842880);
  }
  
  public StickyNestedScrollView(Context paramContext, AttributeSet paramAttributeSet, int paramInt) {
    super(paramContext, paramAttributeSet, paramInt);
    setup();
  }
  
  private boolean detainStickyView(View paramView) {
    if (getStringTagForView(paramView).contains("sticky")) {
      this.stickyViews.add(paramView);
      return true;
    } 
    return false;
  }
  
  private void doTheStickyThing() {
    // Byte code:
    //   0: aload_0
    //   1: getfield stickyViews : Ljava/util/ArrayList;
    //   4: invokevirtual iterator : ()Ljava/util/Iterator;
    //   7: astore #11
    //   9: aconst_null
    //   10: astore #8
    //   12: aconst_null
    //   13: astore #9
    //   15: aload #11
    //   17: invokeinterface hasNext : ()Z
    //   22: istore #7
    //   24: iconst_0
    //   25: istore #4
    //   27: iconst_0
    //   28: istore_3
    //   29: iload #7
    //   31: ifeq -> 200
    //   34: aload #11
    //   36: invokeinterface next : ()Ljava/lang/Object;
    //   41: checkcast android/view/View
    //   44: astore #10
    //   46: aload_0
    //   47: aload #10
    //   49: invokespecial getTopForViewRelativeOnlyChild : (Landroid/view/View;)I
    //   52: istore #6
    //   54: aload_0
    //   55: invokevirtual getScrollY : ()I
    //   58: istore #5
    //   60: aload_0
    //   61: getfield clippingToPadding : Z
    //   64: ifeq -> 72
    //   67: iconst_0
    //   68: istore_2
    //   69: goto -> 77
    //   72: aload_0
    //   73: invokevirtual getPaddingTop : ()I
    //   76: istore_2
    //   77: iload #6
    //   79: iload #5
    //   81: isub
    //   82: iload_2
    //   83: iadd
    //   84: istore #5
    //   86: iload #5
    //   88: ifgt -> 146
    //   91: aload #8
    //   93: ifnull -> 139
    //   96: aload_0
    //   97: aload #8
    //   99: invokespecial getTopForViewRelativeOnlyChild : (Landroid/view/View;)I
    //   102: istore #6
    //   104: aload_0
    //   105: invokevirtual getScrollY : ()I
    //   108: istore #4
    //   110: aload_0
    //   111: getfield clippingToPadding : Z
    //   114: ifeq -> 122
    //   117: iload_3
    //   118: istore_2
    //   119: goto -> 127
    //   122: aload_0
    //   123: invokevirtual getPaddingTop : ()I
    //   126: istore_2
    //   127: iload #5
    //   129: iload #6
    //   131: iload #4
    //   133: isub
    //   134: iload_2
    //   135: iadd
    //   136: if_icmple -> 15
    //   139: aload #10
    //   141: astore #8
    //   143: goto -> 15
    //   146: aload #9
    //   148: ifnull -> 193
    //   151: aload_0
    //   152: aload #9
    //   154: invokespecial getTopForViewRelativeOnlyChild : (Landroid/view/View;)I
    //   157: istore_3
    //   158: aload_0
    //   159: invokevirtual getScrollY : ()I
    //   162: istore #6
    //   164: aload_0
    //   165: getfield clippingToPadding : Z
    //   168: ifeq -> 177
    //   171: iload #4
    //   173: istore_2
    //   174: goto -> 182
    //   177: aload_0
    //   178: invokevirtual getPaddingTop : ()I
    //   181: istore_2
    //   182: iload #5
    //   184: iload_3
    //   185: iload #6
    //   187: isub
    //   188: iload_2
    //   189: iadd
    //   190: if_icmpge -> 15
    //   193: aload #10
    //   195: astore #9
    //   197: goto -> 15
    //   200: aload #8
    //   202: ifnull -> 410
    //   205: aload #9
    //   207: ifnonnull -> 215
    //   210: fconst_0
    //   211: fstore_1
    //   212: goto -> 263
    //   215: aload_0
    //   216: aload #9
    //   218: invokespecial getTopForViewRelativeOnlyChild : (Landroid/view/View;)I
    //   221: istore_3
    //   222: aload_0
    //   223: invokevirtual getScrollY : ()I
    //   226: istore #4
    //   228: aload_0
    //   229: getfield clippingToPadding : Z
    //   232: ifeq -> 240
    //   235: iconst_0
    //   236: istore_2
    //   237: goto -> 245
    //   240: aload_0
    //   241: invokevirtual getPaddingTop : ()I
    //   244: istore_2
    //   245: iconst_0
    //   246: iload_3
    //   247: iload #4
    //   249: isub
    //   250: iload_2
    //   251: iadd
    //   252: aload #8
    //   254: invokevirtual getHeight : ()I
    //   257: isub
    //   258: invokestatic min : (II)I
    //   261: i2f
    //   262: fstore_1
    //   263: aload_0
    //   264: fload_1
    //   265: putfield stickyViewTopOffset : F
    //   268: aload_0
    //   269: getfield currentlyStickingView : Landroid/view/View;
    //   272: astore #9
    //   274: aload #8
    //   276: aload #9
    //   278: if_acmpeq -> 473
    //   281: aload #9
    //   283: ifnull -> 342
    //   286: aload_0
    //   287: getfield mOnViewStickyListeners : Ljava/util/List;
    //   290: astore #9
    //   292: aload #9
    //   294: ifnull -> 338
    //   297: aload #9
    //   299: invokeinterface iterator : ()Ljava/util/Iterator;
    //   304: astore #9
    //   306: aload #9
    //   308: invokeinterface hasNext : ()Z
    //   313: ifeq -> 338
    //   316: aload #9
    //   318: invokeinterface next : ()Ljava/lang/Object;
    //   323: checkcast com/yanzhenjie/recyclerview/widget/StickyNestedScrollView$OnViewStickyListener
    //   326: aload_0
    //   327: getfield currentlyStickingView : Landroid/view/View;
    //   330: invokeinterface onUnSticky : (Landroid/view/View;)V
    //   335: goto -> 306
    //   338: aload_0
    //   339: invokespecial stopStickingCurrentlyStickingView : ()V
    //   342: aload_0
    //   343: aload_0
    //   344: aload #8
    //   346: invokespecial getLeftForViewRelativeOnlyChild : (Landroid/view/View;)I
    //   349: putfield stickyViewLeftOffset : I
    //   352: aload_0
    //   353: aload #8
    //   355: invokespecial startStickingView : (Landroid/view/View;)V
    //   358: aload_0
    //   359: getfield mOnViewStickyListeners : Ljava/util/List;
    //   362: astore #8
    //   364: aload #8
    //   366: ifnull -> 473
    //   369: aload #8
    //   371: invokeinterface iterator : ()Ljava/util/Iterator;
    //   376: astore #8
    //   378: aload #8
    //   380: invokeinterface hasNext : ()Z
    //   385: ifeq -> 473
    //   388: aload #8
    //   390: invokeinterface next : ()Ljava/lang/Object;
    //   395: checkcast com/yanzhenjie/recyclerview/widget/StickyNestedScrollView$OnViewStickyListener
    //   398: aload_0
    //   399: getfield currentlyStickingView : Landroid/view/View;
    //   402: invokeinterface onSticky : (Landroid/view/View;)V
    //   407: goto -> 378
    //   410: aload_0
    //   411: getfield currentlyStickingView : Landroid/view/View;
    //   414: ifnull -> 473
    //   417: aload_0
    //   418: getfield mOnViewStickyListeners : Ljava/util/List;
    //   421: astore #8
    //   423: aload #8
    //   425: ifnull -> 469
    //   428: aload #8
    //   430: invokeinterface iterator : ()Ljava/util/Iterator;
    //   435: astore #8
    //   437: aload #8
    //   439: invokeinterface hasNext : ()Z
    //   444: ifeq -> 469
    //   447: aload #8
    //   449: invokeinterface next : ()Ljava/lang/Object;
    //   454: checkcast com/yanzhenjie/recyclerview/widget/StickyNestedScrollView$OnViewStickyListener
    //   457: aload_0
    //   458: getfield currentlyStickingView : Landroid/view/View;
    //   461: invokeinterface onUnSticky : (Landroid/view/View;)V
    //   466: goto -> 437
    //   469: aload_0
    //   470: invokespecial stopStickingCurrentlyStickingView : ()V
    //   473: return
  }
  
  private void findStickyViews(View paramView) {
    if (!detainStickyView(paramView) && paramView instanceof ViewGroup) {
      ViewGroup viewGroup = (ViewGroup)paramView;
      for (byte b = 0; b < viewGroup.getChildCount(); b++)
        findStickyViews(viewGroup.getChildAt(b)); 
    } 
  }
  
  private int getBottomForViewRelativeOnlyChild(View paramView) {
    int i;
    for (i = paramView.getBottom(); paramView.getParent() != null && paramView.getParent() != getChildAt(0); i += paramView.getBottom())
      paramView = (View)paramView.getParent(); 
    return i;
  }
  
  private int getLeftForViewRelativeOnlyChild(View paramView) {
    int i;
    for (i = paramView.getLeft(); paramView.getParent() != null && paramView.getParent() != getChildAt(0); i += paramView.getLeft())
      paramView = (View)paramView.getParent(); 
    return i;
  }
  
  private int getRightForViewRelativeOnlyChild(View paramView) {
    int i;
    for (i = paramView.getRight(); paramView.getParent() != null && paramView.getParent() != getChildAt(0); i += paramView.getRight())
      paramView = (View)paramView.getParent(); 
    return i;
  }
  
  private String getStringTagForView(View paramView) {
    return String.valueOf(paramView.getTag());
  }
  
  private int getTopForViewRelativeOnlyChild(View paramView) {
    int i;
    for (i = paramView.getTop(); paramView.getParent() != null && paramView.getParent() != getChildAt(0); i += paramView.getTop())
      paramView = (View)paramView.getParent(); 
    return i;
  }
  
  private void hideView(View paramView) {
    paramView.setAlpha(0.0F);
  }
  
  private void notifyHierarchyChanged() {
    if (this.currentlyStickingView != null)
      stopStickingCurrentlyStickingView(); 
    this.stickyViews.clear();
    findStickyViews(getChildAt(0));
    doTheStickyThing();
    invalidate();
  }
  
  private void showView(View paramView) {
    paramView.setAlpha(1.0F);
  }
  
  private void startStickingView(View paramView) {
    this.currentlyStickingView = paramView;
    if (paramView != null) {
      if (getStringTagForView(paramView).contains("-hastransparency"))
        hideView(this.currentlyStickingView); 
      if (getStringTagForView(this.currentlyStickingView).contains("-nonconstant"))
        post(this.invalidateRunnable); 
    } 
  }
  
  private void stopStickingCurrentlyStickingView() {
    if (getStringTagForView(this.currentlyStickingView).contains("-hastransparency"))
      showView(this.currentlyStickingView); 
    this.currentlyStickingView = null;
    removeCallbacks(this.invalidateRunnable);
  }
  
  public void addOnViewStickyListener(OnViewStickyListener paramOnViewStickyListener) {
    if (this.mOnViewStickyListeners == null)
      this.mOnViewStickyListeners = new ArrayList<OnViewStickyListener>(); 
    this.mOnViewStickyListeners.add(paramOnViewStickyListener);
  }
  
  public void addView(View paramView) {
    super.addView(paramView);
    findStickyViews(paramView);
  }
  
  public void addView(View paramView, int paramInt) {
    super.addView(paramView, paramInt);
    findStickyViews(paramView);
  }
  
  public void addView(View paramView, int paramInt1, int paramInt2) {
    super.addView(paramView, paramInt1, paramInt2);
    findStickyViews(paramView);
  }
  
  public void addView(View paramView, int paramInt, ViewGroup.LayoutParams paramLayoutParams) {
    super.addView(paramView, paramInt, paramLayoutParams);
    findStickyViews(paramView);
  }
  
  public void addView(View paramView, ViewGroup.LayoutParams paramLayoutParams) {
    super.addView(paramView, paramLayoutParams);
    findStickyViews(paramView);
  }
  
  public void clearOnViewStickyListener() {
    List<OnViewStickyListener> list = this.mOnViewStickyListeners;
    if (list != null)
      list.clear(); 
  }
  
  protected void dispatchDraw(Canvas paramCanvas) {
    super.dispatchDraw(paramCanvas);
    if (this.currentlyStickingView != null) {
      int i;
      paramCanvas.save();
      float f2 = (getPaddingLeft() + this.stickyViewLeftOffset);
      float f3 = getScrollY();
      float f1 = this.stickyViewTopOffset;
      if (this.clippingToPadding) {
        i = getPaddingTop();
      } else {
        i = 0;
      } 
      paramCanvas.translate(f2, f3 + f1 + i);
      if (this.clippingToPadding) {
        f1 = -this.stickyViewTopOffset;
      } else {
        f1 = 0.0F;
      } 
      paramCanvas.clipRect(0.0F, f1, (getWidth() - this.stickyViewLeftOffset), (this.currentlyStickingView.getHeight() + this.mShadowHeight + 1));
      if (this.mShadowDrawable != null) {
        int k = this.currentlyStickingView.getHeight();
        int j = this.currentlyStickingView.getWidth();
        int m = this.currentlyStickingView.getHeight();
        i = this.mShadowHeight;
        this.mShadowDrawable.setBounds(0, k, j, m + i);
        this.mShadowDrawable.draw(paramCanvas);
      } 
      if (this.clippingToPadding) {
        f1 = -this.stickyViewTopOffset;
      } else {
        f1 = 0.0F;
      } 
      paramCanvas.clipRect(0.0F, f1, getWidth(), this.currentlyStickingView.getHeight());
      if (getStringTagForView(this.currentlyStickingView).contains("-hastransparency")) {
        showView(this.currentlyStickingView);
        this.currentlyStickingView.draw(paramCanvas);
        hideView(this.currentlyStickingView);
      } else {
        this.currentlyStickingView.draw(paramCanvas);
      } 
      paramCanvas.restore();
    } 
  }
  
  public boolean dispatchTouchEvent(MotionEvent paramMotionEvent) {
    int i = paramMotionEvent.getAction();
    boolean bool = true;
    if (i == 0)
      this.redirectTouchesToStickyView = true; 
    if (this.redirectTouchesToStickyView) {
      boolean bool1;
      if (this.currentlyStickingView != null) {
        bool1 = true;
      } else {
        bool1 = false;
      } 
      this.redirectTouchesToStickyView = bool1;
      if (bool1) {
        if (paramMotionEvent.getY() <= this.currentlyStickingView.getHeight() + this.stickyViewTopOffset && paramMotionEvent.getX() >= getLeftForViewRelativeOnlyChild(this.currentlyStickingView) && paramMotionEvent.getX() <= getRightForViewRelativeOnlyChild(this.currentlyStickingView)) {
          bool1 = bool;
        } else {
          bool1 = false;
        } 
        this.redirectTouchesToStickyView = bool1;
      } 
    } else if (this.currentlyStickingView == null) {
      this.redirectTouchesToStickyView = false;
    } 
    if (this.redirectTouchesToStickyView)
      paramMotionEvent.offsetLocation(0.0F, (getScrollY() + this.stickyViewTopOffset - getTopForViewRelativeOnlyChild(this.currentlyStickingView)) * -1.0F); 
    return super.dispatchTouchEvent(paramMotionEvent);
  }
  
  public void notifyStickyAttributeChanged() {
    notifyHierarchyChanged();
  }
  
  protected void onDetachedFromWindow() {
    removeCallbacks(this.invalidateRunnable);
    super.onDetachedFromWindow();
  }
  
  protected void onLayout(boolean paramBoolean, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    super.onLayout(paramBoolean, paramInt1, paramInt2, paramInt3, paramInt4);
    if (!this.clipToPaddingHasBeenSet)
      this.clippingToPadding = true; 
    notifyHierarchyChanged();
  }
  
  protected void onScrollChanged(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    super.onScrollChanged(paramInt1, paramInt2, paramInt3, paramInt4);
    doTheStickyThing();
  }
  
  public boolean onTouchEvent(MotionEvent paramMotionEvent) {
    if (this.redirectTouchesToStickyView)
      paramMotionEvent.offsetLocation(0.0F, getScrollY() + this.stickyViewTopOffset - getTopForViewRelativeOnlyChild(this.currentlyStickingView)); 
    if (paramMotionEvent.getAction() == 0)
      this.hasNotDoneActionDown = false; 
    if (this.hasNotDoneActionDown) {
      MotionEvent motionEvent = MotionEvent.obtain(paramMotionEvent);
      motionEvent.setAction(0);
      super.onTouchEvent(motionEvent);
      this.hasNotDoneActionDown = false;
    } 
    if (paramMotionEvent.getAction() == 1 || paramMotionEvent.getAction() == 3)
      this.hasNotDoneActionDown = true; 
    return super.onTouchEvent(paramMotionEvent);
  }
  
  public void removeOnViewStickyListener(OnViewStickyListener paramOnViewStickyListener) {
    List<OnViewStickyListener> list = this.mOnViewStickyListeners;
    if (list != null)
      list.remove(paramOnViewStickyListener); 
  }
  
  public void setClipToPadding(boolean paramBoolean) {
    super.setClipToPadding(paramBoolean);
    this.clippingToPadding = paramBoolean;
    this.clipToPaddingHasBeenSet = true;
  }
  
  public void setShadowDrawable(Drawable paramDrawable) {
    this.mShadowDrawable = paramDrawable;
  }
  
  public void setShadowHeight(int paramInt) {
    this.mShadowHeight = paramInt;
  }
  
  public void setup() {
    this.stickyViews = new ArrayList<View>();
  }
  
  public static interface OnViewStickyListener {
    void onSticky(View param1View);
    
    void onUnSticky(View param1View);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\widget\StickyNestedScrollView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */