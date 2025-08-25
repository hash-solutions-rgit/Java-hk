package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.Toolbar;
import androidx.appcompat.R;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class CollapsingToolbarLayout extends FrameLayout {
  private static final int DEFAULT_SCRIM_ANIMATION_DURATION = 600;
  
  private static final int DEF_STYLE_RES = R.style.Widget_Design_CollapsingToolbar;
  
  final CollapsingTextHelper collapsingTextHelper;
  
  private boolean collapsingTitleEnabled;
  
  private Drawable contentScrim;
  
  int currentOffset;
  
  private boolean drawCollapsingTitle;
  
  private View dummyView;
  
  private int expandedMarginBottom;
  
  private int expandedMarginEnd;
  
  private int expandedMarginStart;
  
  private int expandedMarginTop;
  
  WindowInsetsCompat lastInsets;
  
  private AppBarLayout.OnOffsetChangedListener onOffsetChangedListener;
  
  private boolean refreshToolbar = true;
  
  private int scrimAlpha;
  
  private long scrimAnimationDuration;
  
  private ValueAnimator scrimAnimator;
  
  private int scrimVisibleHeightTrigger = -1;
  
  private boolean scrimsAreShown;
  
  Drawable statusBarScrim;
  
  private final Rect tmpRect = new Rect();
  
  private ViewGroup toolbar;
  
  private View toolbarDirectChild;
  
  private int toolbarId;
  
  public CollapsingToolbarLayout(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public CollapsingToolbarLayout(Context paramContext, AttributeSet paramAttributeSet) {
    this(paramContext, paramAttributeSet, R.attr.collapsingToolbarLayoutStyle);
  }
  
  public CollapsingToolbarLayout(Context paramContext, AttributeSet paramAttributeSet, int paramInt) {
    super(MaterialThemeOverlay.wrap(paramContext, paramAttributeSet, paramInt, i), paramAttributeSet, paramInt);
    Context context = getContext();
    CollapsingTextHelper collapsingTextHelper = new CollapsingTextHelper((View)this);
    this.collapsingTextHelper = collapsingTextHelper;
    collapsingTextHelper.setTextSizeInterpolator(AnimationUtils.DECELERATE_INTERPOLATOR);
    TypedArray typedArray = ThemeEnforcement.obtainStyledAttributes(context, paramAttributeSet, R.styleable.CollapsingToolbarLayout, paramInt, i, new int[0]);
    collapsingTextHelper.setExpandedTextGravity(typedArray.getInt(R.styleable.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
    collapsingTextHelper.setCollapsedTextGravity(typedArray.getInt(R.styleable.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
    paramInt = typedArray.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMargin, 0);
    this.expandedMarginBottom = paramInt;
    this.expandedMarginEnd = paramInt;
    this.expandedMarginTop = paramInt;
    this.expandedMarginStart = paramInt;
    if (typedArray.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart))
      this.expandedMarginStart = typedArray.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart, 0); 
    if (typedArray.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd))
      this.expandedMarginEnd = typedArray.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd, 0); 
    if (typedArray.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop))
      this.expandedMarginTop = typedArray.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop, 0); 
    if (typedArray.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom))
      this.expandedMarginBottom = typedArray.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom, 0); 
    this.collapsingTitleEnabled = typedArray.getBoolean(R.styleable.CollapsingToolbarLayout_titleEnabled, true);
    setTitle(typedArray.getText(R.styleable.CollapsingToolbarLayout_title));
    collapsingTextHelper.setExpandedTextAppearance(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
    collapsingTextHelper.setCollapsedTextAppearance(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
    if (typedArray.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance))
      collapsingTextHelper.setExpandedTextAppearance(typedArray.getResourceId(R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance, 0)); 
    if (typedArray.hasValue(R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance))
      collapsingTextHelper.setCollapsedTextAppearance(typedArray.getResourceId(R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0)); 
    this.scrimVisibleHeightTrigger = typedArray.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
    if (typedArray.hasValue(R.styleable.CollapsingToolbarLayout_maxLines))
      collapsingTextHelper.setMaxLines(typedArray.getInt(R.styleable.CollapsingToolbarLayout_maxLines, 1)); 
    this.scrimAnimationDuration = typedArray.getInt(R.styleable.CollapsingToolbarLayout_scrimAnimationDuration, 600);
    setContentScrim(typedArray.getDrawable(R.styleable.CollapsingToolbarLayout_contentScrim));
    setStatusBarScrim(typedArray.getDrawable(R.styleable.CollapsingToolbarLayout_statusBarScrim));
    this.toolbarId = typedArray.getResourceId(R.styleable.CollapsingToolbarLayout_toolbarId, -1);
    typedArray.recycle();
    setWillNotDraw(false);
    ViewCompat.setOnApplyWindowInsetsListener((View)this, new OnApplyWindowInsetsListener() {
          final CollapsingToolbarLayout this$0;
          
          public WindowInsetsCompat onApplyWindowInsets(View param1View, WindowInsetsCompat param1WindowInsetsCompat) {
            return CollapsingToolbarLayout.this.onWindowInsetChanged(param1WindowInsetsCompat);
          }
        });
  }
  
  private void animateScrim(int paramInt) {
    TimeInterpolator timeInterpolator;
    ensureToolbar();
    ValueAnimator valueAnimator = this.scrimAnimator;
    if (valueAnimator == null) {
      valueAnimator = new ValueAnimator();
      this.scrimAnimator = valueAnimator;
      valueAnimator.setDuration(this.scrimAnimationDuration);
      ValueAnimator valueAnimator1 = this.scrimAnimator;
      if (paramInt > this.scrimAlpha) {
        timeInterpolator = AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR;
      } else {
        timeInterpolator = AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR;
      } 
      valueAnimator1.setInterpolator(timeInterpolator);
      this.scrimAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            final CollapsingToolbarLayout this$0;
            
            public void onAnimationUpdate(ValueAnimator param1ValueAnimator) {
              CollapsingToolbarLayout.this.setScrimAlpha(((Integer)param1ValueAnimator.getAnimatedValue()).intValue());
            }
          });
    } else if (timeInterpolator.isRunning()) {
      this.scrimAnimator.cancel();
    } 
    this.scrimAnimator.setIntValues(new int[] { this.scrimAlpha, paramInt });
    this.scrimAnimator.start();
  }
  
  private void ensureToolbar() {
    if (!this.refreshToolbar)
      return; 
    View view = null;
    this.toolbar = null;
    this.toolbarDirectChild = null;
    int i = this.toolbarId;
    if (i != -1) {
      ViewGroup viewGroup = (ViewGroup)findViewById(i);
      this.toolbar = viewGroup;
      if (viewGroup != null)
        this.toolbarDirectChild = findDirectChild((View)viewGroup); 
    } 
    if (this.toolbar == null) {
      ViewGroup viewGroup;
      int j = getChildCount();
      i = 0;
      while (true) {
        View view1 = view;
        if (i < j) {
          view1 = getChildAt(i);
          if (isToolbar(view1)) {
            viewGroup = (ViewGroup)view1;
            break;
          } 
          i++;
          continue;
        } 
        break;
      } 
      this.toolbar = viewGroup;
    } 
    updateDummyView();
    this.refreshToolbar = false;
  }
  
  private View findDirectChild(View paramView) {
    ViewParent viewParent2 = paramView.getParent();
    View view = paramView;
    for (ViewParent viewParent1 = viewParent2; viewParent1 != this && viewParent1 != null; viewParent1 = viewParent1.getParent()) {
      if (viewParent1 instanceof View)
        view = (View)viewParent1; 
    } 
    return view;
  }
  
  private static int getHeightWithMargins(View paramView) {
    ViewGroup.LayoutParams layoutParams = paramView.getLayoutParams();
    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
      ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)layoutParams;
      return paramView.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    } 
    return paramView.getMeasuredHeight();
  }
  
  private static CharSequence getToolbarTitle(View paramView) {
    return (paramView instanceof Toolbar) ? ((Toolbar)paramView).getTitle() : ((Build.VERSION.SDK_INT >= 21 && paramView instanceof Toolbar) ? ((Toolbar)paramView).getTitle() : null);
  }
  
  static ViewOffsetHelper getViewOffsetHelper(View paramView) {
    ViewOffsetHelper viewOffsetHelper2 = (ViewOffsetHelper)paramView.getTag(R.id.view_offset_helper);
    ViewOffsetHelper viewOffsetHelper1 = viewOffsetHelper2;
    if (viewOffsetHelper2 == null) {
      viewOffsetHelper1 = new ViewOffsetHelper(paramView);
      paramView.setTag(R.id.view_offset_helper, viewOffsetHelper1);
    } 
    return viewOffsetHelper1;
  }
  
  private static boolean isToolbar(View paramView) {
    return (paramView instanceof Toolbar || (Build.VERSION.SDK_INT >= 21 && paramView instanceof Toolbar));
  }
  
  private boolean isToolbarChild(View paramView) {
    View view = this.toolbarDirectChild;
    boolean bool = true;
    if ((view == this) ? (paramView == this.toolbar) : (paramView == view))
      bool = false; 
    return bool;
  }
  
  private void updateCollapsedBounds(boolean paramBoolean) {
    // Byte code:
    //   0: aload_0
    //   1: getfield toolbarDirectChild : Landroid/view/View;
    //   4: astore #12
    //   6: aload #12
    //   8: ifnull -> 14
    //   11: goto -> 20
    //   14: aload_0
    //   15: getfield toolbar : Landroid/view/ViewGroup;
    //   18: astore #12
    //   20: aload_0
    //   21: aload #12
    //   23: invokevirtual getMaxOffsetForPinChild : (Landroid/view/View;)I
    //   26: istore #7
    //   28: aload_0
    //   29: aload_0
    //   30: getfield dummyView : Landroid/view/View;
    //   33: aload_0
    //   34: getfield tmpRect : Landroid/graphics/Rect;
    //   37: invokestatic getDescendantRect : (Landroid/view/ViewGroup;Landroid/view/View;Landroid/graphics/Rect;)V
    //   40: aload_0
    //   41: getfield toolbar : Landroid/view/ViewGroup;
    //   44: astore #12
    //   46: aload #12
    //   48: instanceof androidx/appcompat/widget/Toolbar
    //   51: istore #11
    //   53: iconst_0
    //   54: istore_3
    //   55: iload #11
    //   57: ifeq -> 96
    //   60: aload #12
    //   62: checkcast androidx/appcompat/widget/Toolbar
    //   65: astore #12
    //   67: aload #12
    //   69: invokevirtual getTitleMarginStart : ()I
    //   72: istore_3
    //   73: aload #12
    //   75: invokevirtual getTitleMarginEnd : ()I
    //   78: istore_2
    //   79: aload #12
    //   81: invokevirtual getTitleMarginTop : ()I
    //   84: istore #5
    //   86: aload #12
    //   88: invokevirtual getTitleMarginBottom : ()I
    //   91: istore #4
    //   93: goto -> 162
    //   96: getstatic android/os/Build$VERSION.SDK_INT : I
    //   99: bipush #24
    //   101: if_icmplt -> 154
    //   104: aload_0
    //   105: getfield toolbar : Landroid/view/ViewGroup;
    //   108: astore #12
    //   110: aload #12
    //   112: instanceof android/widget/Toolbar
    //   115: ifeq -> 154
    //   118: aload #12
    //   120: checkcast android/widget/Toolbar
    //   123: astore #12
    //   125: aload #12
    //   127: invokevirtual getTitleMarginStart : ()I
    //   130: istore_3
    //   131: aload #12
    //   133: invokevirtual getTitleMarginEnd : ()I
    //   136: istore_2
    //   137: aload #12
    //   139: invokevirtual getTitleMarginTop : ()I
    //   142: istore #5
    //   144: aload #12
    //   146: invokevirtual getTitleMarginBottom : ()I
    //   149: istore #4
    //   151: goto -> 162
    //   154: iconst_0
    //   155: istore #4
    //   157: iconst_0
    //   158: istore_2
    //   159: iload_2
    //   160: istore #5
    //   162: aload_0
    //   163: getfield collapsingTextHelper : Lcom/google/android/material/internal/CollapsingTextHelper;
    //   166: astore #12
    //   168: aload_0
    //   169: getfield tmpRect : Landroid/graphics/Rect;
    //   172: getfield left : I
    //   175: istore #8
    //   177: iload_1
    //   178: ifeq -> 187
    //   181: iload_2
    //   182: istore #6
    //   184: goto -> 190
    //   187: iload_3
    //   188: istore #6
    //   190: aload_0
    //   191: getfield tmpRect : Landroid/graphics/Rect;
    //   194: getfield top : I
    //   197: istore #10
    //   199: aload_0
    //   200: getfield tmpRect : Landroid/graphics/Rect;
    //   203: getfield right : I
    //   206: istore #9
    //   208: iload_1
    //   209: ifeq -> 215
    //   212: goto -> 217
    //   215: iload_2
    //   216: istore_3
    //   217: aload #12
    //   219: iload #8
    //   221: iload #6
    //   223: iadd
    //   224: iload #10
    //   226: iload #7
    //   228: iadd
    //   229: iload #5
    //   231: iadd
    //   232: iload #9
    //   234: iload_3
    //   235: isub
    //   236: aload_0
    //   237: getfield tmpRect : Landroid/graphics/Rect;
    //   240: getfield bottom : I
    //   243: iload #7
    //   245: iadd
    //   246: iload #4
    //   248: isub
    //   249: invokevirtual setCollapsedBounds : (IIII)V
    //   252: return
  }
  
  private void updateContentDescriptionFromTitle() {
    setContentDescription(getTitle());
  }
  
  private void updateDummyView() {
    if (!this.collapsingTitleEnabled) {
      View view = this.dummyView;
      if (view != null) {
        ViewParent viewParent = view.getParent();
        if (viewParent instanceof ViewGroup)
          ((ViewGroup)viewParent).removeView(this.dummyView); 
      } 
    } 
    if (this.collapsingTitleEnabled && this.toolbar != null) {
      if (this.dummyView == null)
        this.dummyView = new View(getContext()); 
      if (this.dummyView.getParent() == null)
        this.toolbar.addView(this.dummyView, -1, -1); 
    } 
  }
  
  protected boolean checkLayoutParams(ViewGroup.LayoutParams paramLayoutParams) {
    return paramLayoutParams instanceof LayoutParams;
  }
  
  public void draw(Canvas paramCanvas) {
    super.draw(paramCanvas);
    ensureToolbar();
    if (this.toolbar == null) {
      Drawable drawable = this.contentScrim;
      if (drawable != null && this.scrimAlpha > 0) {
        drawable.mutate().setAlpha(this.scrimAlpha);
        this.contentScrim.draw(paramCanvas);
      } 
    } 
    if (this.collapsingTitleEnabled && this.drawCollapsingTitle)
      this.collapsingTextHelper.draw(paramCanvas); 
    if (this.statusBarScrim != null && this.scrimAlpha > 0) {
      byte b;
      WindowInsetsCompat windowInsetsCompat = this.lastInsets;
      if (windowInsetsCompat != null) {
        b = windowInsetsCompat.getSystemWindowInsetTop();
      } else {
        b = 0;
      } 
      if (b) {
        this.statusBarScrim.setBounds(0, -this.currentOffset, getWidth(), b - this.currentOffset);
        this.statusBarScrim.mutate().setAlpha(this.scrimAlpha);
        this.statusBarScrim.draw(paramCanvas);
      } 
    } 
  }
  
  protected boolean drawChild(Canvas paramCanvas, View paramView, long paramLong) {
    boolean bool1;
    Drawable drawable = this.contentScrim;
    boolean bool3 = true;
    if (drawable != null && this.scrimAlpha > 0 && isToolbarChild(paramView)) {
      this.contentScrim.mutate().setAlpha(this.scrimAlpha);
      this.contentScrim.draw(paramCanvas);
      bool1 = true;
    } else {
      bool1 = false;
    } 
    boolean bool2 = bool3;
    if (!super.drawChild(paramCanvas, paramView, paramLong))
      if (bool1) {
        bool2 = bool3;
      } else {
        bool2 = false;
      }  
    return bool2;
  }
  
  protected void drawableStateChanged() {
    boolean bool1;
    super.drawableStateChanged();
    int[] arrayOfInt = getDrawableState();
    Drawable drawable = this.statusBarScrim;
    int i = 0;
    int j = i;
    if (drawable != null) {
      j = i;
      if (drawable.isStateful())
        j = false | drawable.setState(arrayOfInt); 
    } 
    drawable = this.contentScrim;
    i = j;
    if (drawable != null) {
      i = j;
      if (drawable.isStateful())
        bool1 = j | drawable.setState(arrayOfInt); 
    } 
    CollapsingTextHelper collapsingTextHelper = this.collapsingTextHelper;
    boolean bool2 = bool1;
    if (collapsingTextHelper != null)
      bool2 = bool1 | collapsingTextHelper.setState(arrayOfInt); 
    if (bool2)
      invalidate(); 
  }
  
  protected LayoutParams generateDefaultLayoutParams() {
    return new LayoutParams(-1, -1);
  }
  
  public FrameLayout.LayoutParams generateLayoutParams(AttributeSet paramAttributeSet) {
    return new LayoutParams(getContext(), paramAttributeSet);
  }
  
  protected FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams paramLayoutParams) {
    return new LayoutParams(paramLayoutParams);
  }
  
  public int getCollapsedTitleGravity() {
    return this.collapsingTextHelper.getCollapsedTextGravity();
  }
  
  public Typeface getCollapsedTitleTypeface() {
    return this.collapsingTextHelper.getCollapsedTypeface();
  }
  
  public Drawable getContentScrim() {
    return this.contentScrim;
  }
  
  public int getExpandedTitleGravity() {
    return this.collapsingTextHelper.getExpandedTextGravity();
  }
  
  public int getExpandedTitleMarginBottom() {
    return this.expandedMarginBottom;
  }
  
  public int getExpandedTitleMarginEnd() {
    return this.expandedMarginEnd;
  }
  
  public int getExpandedTitleMarginStart() {
    return this.expandedMarginStart;
  }
  
  public int getExpandedTitleMarginTop() {
    return this.expandedMarginTop;
  }
  
  public Typeface getExpandedTitleTypeface() {
    return this.collapsingTextHelper.getExpandedTypeface();
  }
  
  public int getMaxLines() {
    return this.collapsingTextHelper.getMaxLines();
  }
  
  final int getMaxOffsetForPinChild(View paramView) {
    ViewOffsetHelper viewOffsetHelper = getViewOffsetHelper(paramView);
    LayoutParams layoutParams = (LayoutParams)paramView.getLayoutParams();
    return getHeight() - viewOffsetHelper.getLayoutTop() - paramView.getHeight() - layoutParams.bottomMargin;
  }
  
  int getScrimAlpha() {
    return this.scrimAlpha;
  }
  
  public long getScrimAnimationDuration() {
    return this.scrimAnimationDuration;
  }
  
  public int getScrimVisibleHeightTrigger() {
    int i = this.scrimVisibleHeightTrigger;
    if (i >= 0)
      return i; 
    WindowInsetsCompat windowInsetsCompat = this.lastInsets;
    if (windowInsetsCompat != null) {
      i = windowInsetsCompat.getSystemWindowInsetTop();
    } else {
      i = 0;
    } 
    int j = ViewCompat.getMinimumHeight((View)this);
    return (j > 0) ? Math.min(j * 2 + i, getHeight()) : (getHeight() / 3);
  }
  
  public Drawable getStatusBarScrim() {
    return this.statusBarScrim;
  }
  
  public CharSequence getTitle() {
    CharSequence charSequence;
    if (this.collapsingTitleEnabled) {
      charSequence = this.collapsingTextHelper.getText();
    } else {
      charSequence = null;
    } 
    return charSequence;
  }
  
  public boolean isTitleEnabled() {
    return this.collapsingTitleEnabled;
  }
  
  protected void onAttachedToWindow() {
    super.onAttachedToWindow();
    ViewParent viewParent = getParent();
    if (viewParent instanceof AppBarLayout) {
      ViewCompat.setFitsSystemWindows((View)this, ViewCompat.getFitsSystemWindows((View)viewParent));
      if (this.onOffsetChangedListener == null)
        this.onOffsetChangedListener = new OffsetUpdateListener(); 
      ((AppBarLayout)viewParent).addOnOffsetChangedListener(this.onOffsetChangedListener);
      ViewCompat.requestApplyInsets((View)this);
    } 
  }
  
  protected void onDetachedFromWindow() {
    ViewParent viewParent = getParent();
    AppBarLayout.OnOffsetChangedListener onOffsetChangedListener = this.onOffsetChangedListener;
    if (onOffsetChangedListener != null && viewParent instanceof AppBarLayout)
      ((AppBarLayout)viewParent).removeOnOffsetChangedListener(onOffsetChangedListener); 
    super.onDetachedFromWindow();
  }
  
  protected void onLayout(boolean paramBoolean, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    super.onLayout(paramBoolean, paramInt1, paramInt2, paramInt3, paramInt4);
    WindowInsetsCompat windowInsetsCompat = this.lastInsets;
    boolean bool = false;
    if (windowInsetsCompat != null) {
      int m = windowInsetsCompat.getSystemWindowInsetTop();
      int k = getChildCount();
      for (byte b = 0; b < k; b++) {
        View view = getChildAt(b);
        if (!ViewCompat.getFitsSystemWindows(view) && view.getTop() < m)
          ViewCompat.offsetTopAndBottom(view, m); 
      } 
    } 
    int j = getChildCount();
    int i;
    for (i = 0; i < j; i++)
      getViewOffsetHelper(getChildAt(i)).onViewLayout(); 
    if (this.collapsingTitleEnabled) {
      View view = this.dummyView;
      if (view != null) {
        paramBoolean = ViewCompat.isAttachedToWindow(view);
        boolean bool1 = true;
        if (paramBoolean && this.dummyView.getVisibility() == 0) {
          paramBoolean = true;
        } else {
          paramBoolean = false;
        } 
        this.drawCollapsingTitle = paramBoolean;
        if (paramBoolean) {
          if (ViewCompat.getLayoutDirection((View)this) == 1) {
            paramBoolean = bool1;
          } else {
            paramBoolean = false;
          } 
          updateCollapsedBounds(paramBoolean);
          CollapsingTextHelper collapsingTextHelper = this.collapsingTextHelper;
          if (paramBoolean) {
            i = this.expandedMarginEnd;
          } else {
            i = this.expandedMarginStart;
          } 
          int k = this.tmpRect.top;
          int m = this.expandedMarginTop;
          if (paramBoolean) {
            j = this.expandedMarginStart;
          } else {
            j = this.expandedMarginEnd;
          } 
          collapsingTextHelper.setExpandedBounds(i, k + m, paramInt3 - paramInt1 - j, paramInt4 - paramInt2 - this.expandedMarginBottom);
          this.collapsingTextHelper.recalculate();
        } 
      } 
    } 
    if (this.toolbar != null && this.collapsingTitleEnabled && TextUtils.isEmpty(this.collapsingTextHelper.getText()))
      setTitle(getToolbarTitle((View)this.toolbar)); 
    updateScrimVisibility();
    paramInt2 = getChildCount();
    for (paramInt1 = bool; paramInt1 < paramInt2; paramInt1++)
      getViewOffsetHelper(getChildAt(paramInt1)).applyOffsets(); 
  }
  
  protected void onMeasure(int paramInt1, int paramInt2) {
    ensureToolbar();
    super.onMeasure(paramInt1, paramInt2);
    int i = View.MeasureSpec.getMode(paramInt2);
    WindowInsetsCompat windowInsetsCompat = this.lastInsets;
    if (windowInsetsCompat != null) {
      paramInt2 = windowInsetsCompat.getSystemWindowInsetTop();
    } else {
      paramInt2 = 0;
    } 
    if (i == 0 && paramInt2 > 0)
      super.onMeasure(paramInt1, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + paramInt2, 1073741824)); 
    ViewGroup viewGroup = this.toolbar;
    if (viewGroup != null) {
      View view = this.toolbarDirectChild;
      if (view == null || view == this) {
        setMinimumHeight(getHeightWithMargins((View)viewGroup));
        return;
      } 
      setMinimumHeight(getHeightWithMargins(view));
    } 
  }
  
  protected void onSizeChanged(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    super.onSizeChanged(paramInt1, paramInt2, paramInt3, paramInt4);
    Drawable drawable = this.contentScrim;
    if (drawable != null)
      drawable.setBounds(0, 0, paramInt1, paramInt2); 
  }
  
  WindowInsetsCompat onWindowInsetChanged(WindowInsetsCompat paramWindowInsetsCompat) {
    WindowInsetsCompat windowInsetsCompat;
    if (ViewCompat.getFitsSystemWindows((View)this)) {
      windowInsetsCompat = paramWindowInsetsCompat;
    } else {
      windowInsetsCompat = null;
    } 
    if (!ObjectsCompat.equals(this.lastInsets, windowInsetsCompat)) {
      this.lastInsets = windowInsetsCompat;
      requestLayout();
    } 
    return paramWindowInsetsCompat.consumeSystemWindowInsets();
  }
  
  public void setCollapsedTitleGravity(int paramInt) {
    this.collapsingTextHelper.setCollapsedTextGravity(paramInt);
  }
  
  public void setCollapsedTitleTextAppearance(int paramInt) {
    this.collapsingTextHelper.setCollapsedTextAppearance(paramInt);
  }
  
  public void setCollapsedTitleTextColor(int paramInt) {
    setCollapsedTitleTextColor(ColorStateList.valueOf(paramInt));
  }
  
  public void setCollapsedTitleTextColor(ColorStateList paramColorStateList) {
    this.collapsingTextHelper.setCollapsedTextColor(paramColorStateList);
  }
  
  public void setCollapsedTitleTypeface(Typeface paramTypeface) {
    this.collapsingTextHelper.setCollapsedTypeface(paramTypeface);
  }
  
  public void setContentScrim(Drawable paramDrawable) {
    Drawable drawable = this.contentScrim;
    if (drawable != paramDrawable) {
      Drawable drawable1 = null;
      if (drawable != null)
        drawable.setCallback(null); 
      if (paramDrawable != null)
        drawable1 = paramDrawable.mutate(); 
      this.contentScrim = drawable1;
      if (drawable1 != null) {
        drawable1.setBounds(0, 0, getWidth(), getHeight());
        this.contentScrim.setCallback((Drawable.Callback)this);
        this.contentScrim.setAlpha(this.scrimAlpha);
      } 
      ViewCompat.postInvalidateOnAnimation((View)this);
    } 
  }
  
  public void setContentScrimColor(int paramInt) {
    setContentScrim((Drawable)new ColorDrawable(paramInt));
  }
  
  public void setContentScrimResource(int paramInt) {
    setContentScrim(ContextCompat.getDrawable(getContext(), paramInt));
  }
  
  public void setExpandedTitleColor(int paramInt) {
    setExpandedTitleTextColor(ColorStateList.valueOf(paramInt));
  }
  
  public void setExpandedTitleGravity(int paramInt) {
    this.collapsingTextHelper.setExpandedTextGravity(paramInt);
  }
  
  public void setExpandedTitleMargin(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    this.expandedMarginStart = paramInt1;
    this.expandedMarginTop = paramInt2;
    this.expandedMarginEnd = paramInt3;
    this.expandedMarginBottom = paramInt4;
    requestLayout();
  }
  
  public void setExpandedTitleMarginBottom(int paramInt) {
    this.expandedMarginBottom = paramInt;
    requestLayout();
  }
  
  public void setExpandedTitleMarginEnd(int paramInt) {
    this.expandedMarginEnd = paramInt;
    requestLayout();
  }
  
  public void setExpandedTitleMarginStart(int paramInt) {
    this.expandedMarginStart = paramInt;
    requestLayout();
  }
  
  public void setExpandedTitleMarginTop(int paramInt) {
    this.expandedMarginTop = paramInt;
    requestLayout();
  }
  
  public void setExpandedTitleTextAppearance(int paramInt) {
    this.collapsingTextHelper.setExpandedTextAppearance(paramInt);
  }
  
  public void setExpandedTitleTextColor(ColorStateList paramColorStateList) {
    this.collapsingTextHelper.setExpandedTextColor(paramColorStateList);
  }
  
  public void setExpandedTitleTypeface(Typeface paramTypeface) {
    this.collapsingTextHelper.setExpandedTypeface(paramTypeface);
  }
  
  public void setMaxLines(int paramInt) {
    this.collapsingTextHelper.setMaxLines(paramInt);
  }
  
  void setScrimAlpha(int paramInt) {
    if (paramInt != this.scrimAlpha) {
      if (this.contentScrim != null) {
        ViewGroup viewGroup = this.toolbar;
        if (viewGroup != null)
          ViewCompat.postInvalidateOnAnimation((View)viewGroup); 
      } 
      this.scrimAlpha = paramInt;
      ViewCompat.postInvalidateOnAnimation((View)this);
    } 
  }
  
  public void setScrimAnimationDuration(long paramLong) {
    this.scrimAnimationDuration = paramLong;
  }
  
  public void setScrimVisibleHeightTrigger(int paramInt) {
    if (this.scrimVisibleHeightTrigger != paramInt) {
      this.scrimVisibleHeightTrigger = paramInt;
      updateScrimVisibility();
    } 
  }
  
  public void setScrimsShown(boolean paramBoolean) {
    boolean bool;
    if (ViewCompat.isLaidOut((View)this) && !isInEditMode()) {
      bool = true;
    } else {
      bool = false;
    } 
    setScrimsShown(paramBoolean, bool);
  }
  
  public void setScrimsShown(boolean paramBoolean1, boolean paramBoolean2) {
    if (this.scrimsAreShown != paramBoolean1) {
      char c = 'ÿ';
      if (paramBoolean2) {
        if (!paramBoolean1)
          c = Character.MIN_VALUE; 
        animateScrim(c);
      } else {
        if (!paramBoolean1)
          c = Character.MIN_VALUE; 
        setScrimAlpha(c);
      } 
      this.scrimsAreShown = paramBoolean1;
    } 
  }
  
  public void setStatusBarScrim(Drawable paramDrawable) {
    Drawable drawable = this.statusBarScrim;
    if (drawable != paramDrawable) {
      Drawable drawable1 = null;
      if (drawable != null)
        drawable.setCallback(null); 
      if (paramDrawable != null)
        drawable1 = paramDrawable.mutate(); 
      this.statusBarScrim = drawable1;
      if (drawable1 != null) {
        boolean bool;
        if (drawable1.isStateful())
          this.statusBarScrim.setState(getDrawableState()); 
        DrawableCompat.setLayoutDirection(this.statusBarScrim, ViewCompat.getLayoutDirection((View)this));
        paramDrawable = this.statusBarScrim;
        if (getVisibility() == 0) {
          bool = true;
        } else {
          bool = false;
        } 
        paramDrawable.setVisible(bool, false);
        this.statusBarScrim.setCallback((Drawable.Callback)this);
        this.statusBarScrim.setAlpha(this.scrimAlpha);
      } 
      ViewCompat.postInvalidateOnAnimation((View)this);
    } 
  }
  
  public void setStatusBarScrimColor(int paramInt) {
    setStatusBarScrim((Drawable)new ColorDrawable(paramInt));
  }
  
  public void setStatusBarScrimResource(int paramInt) {
    setStatusBarScrim(ContextCompat.getDrawable(getContext(), paramInt));
  }
  
  public void setTitle(CharSequence paramCharSequence) {
    this.collapsingTextHelper.setText(paramCharSequence);
    updateContentDescriptionFromTitle();
  }
  
  public void setTitleEnabled(boolean paramBoolean) {
    if (paramBoolean != this.collapsingTitleEnabled) {
      this.collapsingTitleEnabled = paramBoolean;
      updateContentDescriptionFromTitle();
      updateDummyView();
      requestLayout();
    } 
  }
  
  public void setVisibility(int paramInt) {
    boolean bool;
    super.setVisibility(paramInt);
    if (paramInt == 0) {
      bool = true;
    } else {
      bool = false;
    } 
    Drawable drawable = this.statusBarScrim;
    if (drawable != null && drawable.isVisible() != bool)
      this.statusBarScrim.setVisible(bool, false); 
    drawable = this.contentScrim;
    if (drawable != null && drawable.isVisible() != bool)
      this.contentScrim.setVisible(bool, false); 
  }
  
  final void updateScrimVisibility() {
    if (this.contentScrim != null || this.statusBarScrim != null) {
      boolean bool;
      if (getHeight() + this.currentOffset < getScrimVisibleHeightTrigger()) {
        bool = true;
      } else {
        bool = false;
      } 
      setScrimsShown(bool);
    } 
  }
  
  protected boolean verifyDrawable(Drawable paramDrawable) {
    return (super.verifyDrawable(paramDrawable) || paramDrawable == this.contentScrim || paramDrawable == this.statusBarScrim);
  }
  
  public static class LayoutParams extends FrameLayout.LayoutParams {
    public static final int COLLAPSE_MODE_OFF = 0;
    
    public static final int COLLAPSE_MODE_PARALLAX = 2;
    
    public static final int COLLAPSE_MODE_PIN = 1;
    
    private static final float DEFAULT_PARALLAX_MULTIPLIER = 0.5F;
    
    int collapseMode = 0;
    
    float parallaxMult = 0.5F;
    
    public LayoutParams(int param1Int1, int param1Int2) {
      super(param1Int1, param1Int2);
    }
    
    public LayoutParams(int param1Int1, int param1Int2, int param1Int3) {
      super(param1Int1, param1Int2, param1Int3);
    }
    
    public LayoutParams(Context param1Context, AttributeSet param1AttributeSet) {
      super(param1Context, param1AttributeSet);
      TypedArray typedArray = param1Context.obtainStyledAttributes(param1AttributeSet, R.styleable.CollapsingToolbarLayout_Layout);
      this.collapseMode = typedArray.getInt(R.styleable.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
      setParallaxMultiplier(typedArray.getFloat(R.styleable.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5F));
      typedArray.recycle();
    }
    
    public LayoutParams(ViewGroup.LayoutParams param1LayoutParams) {
      super(param1LayoutParams);
    }
    
    public LayoutParams(ViewGroup.MarginLayoutParams param1MarginLayoutParams) {
      super(param1MarginLayoutParams);
    }
    
    public LayoutParams(FrameLayout.LayoutParams param1LayoutParams) {
      super(param1LayoutParams);
    }
    
    public int getCollapseMode() {
      return this.collapseMode;
    }
    
    public float getParallaxMultiplier() {
      return this.parallaxMult;
    }
    
    public void setCollapseMode(int param1Int) {
      this.collapseMode = param1Int;
    }
    
    public void setParallaxMultiplier(float param1Float) {
      this.parallaxMult = param1Float;
    }
  }
  
  private class OffsetUpdateListener implements AppBarLayout.OnOffsetChangedListener {
    final CollapsingToolbarLayout this$0;
    
    public void onOffsetChanged(AppBarLayout param1AppBarLayout, int param1Int) {
      byte b;
      CollapsingToolbarLayout.this.currentOffset = param1Int;
      if (CollapsingToolbarLayout.this.lastInsets != null) {
        b = CollapsingToolbarLayout.this.lastInsets.getSystemWindowInsetTop();
      } else {
        b = 0;
      } 
      int j = CollapsingToolbarLayout.this.getChildCount();
      int i;
      for (i = 0; i < j; i++) {
        View view = CollapsingToolbarLayout.this.getChildAt(i);
        CollapsingToolbarLayout.LayoutParams layoutParams = (CollapsingToolbarLayout.LayoutParams)view.getLayoutParams();
        ViewOffsetHelper viewOffsetHelper = CollapsingToolbarLayout.getViewOffsetHelper(view);
        int k = layoutParams.collapseMode;
        if (k != 1) {
          if (k == 2)
            viewOffsetHelper.setTopAndBottomOffset(Math.round(-param1Int * layoutParams.parallaxMult)); 
        } else {
          viewOffsetHelper.setTopAndBottomOffset(MathUtils.clamp(-param1Int, 0, CollapsingToolbarLayout.this.getMaxOffsetForPinChild(view)));
        } 
      } 
      CollapsingToolbarLayout.this.updateScrimVisibility();
      if (CollapsingToolbarLayout.this.statusBarScrim != null && b)
        ViewCompat.postInvalidateOnAnimation((View)CollapsingToolbarLayout.this); 
      i = CollapsingToolbarLayout.this.getHeight();
      j = ViewCompat.getMinimumHeight((View)CollapsingToolbarLayout.this);
      CollapsingToolbarLayout.this.collapsingTextHelper.setExpansionFraction(Math.abs(param1Int) / (i - j - b));
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\appbar\CollapsingToolbarLayout.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */