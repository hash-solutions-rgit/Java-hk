package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Pools;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.DecorView;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

@DecorView
public class TabLayout extends HorizontalScrollView {
  private static final int ANIMATION_DURATION = 300;
  
  static final int DEFAULT_GAP_TEXT_ICON = 8;
  
  private static final int DEFAULT_HEIGHT = 48;
  
  private static final int DEFAULT_HEIGHT_WITH_TEXT_ICON = 72;
  
  private static final int DEF_STYLE_RES = R.style.Widget_Design_TabLayout;
  
  static final int FIXED_WRAP_GUTTER_MIN = 16;
  
  public static final int GRAVITY_CENTER = 1;
  
  public static final int GRAVITY_FILL = 0;
  
  public static final int GRAVITY_START = 2;
  
  public static final int INDICATOR_ANIMATION_MODE_ELASTIC = 1;
  
  public static final int INDICATOR_ANIMATION_MODE_LINEAR = 0;
  
  public static final int INDICATOR_GRAVITY_BOTTOM = 0;
  
  public static final int INDICATOR_GRAVITY_CENTER = 1;
  
  public static final int INDICATOR_GRAVITY_STRETCH = 3;
  
  public static final int INDICATOR_GRAVITY_TOP = 2;
  
  private static final int INVALID_WIDTH = -1;
  
  private static final String LOG_TAG = "TabLayout";
  
  public static final int MODE_AUTO = 2;
  
  public static final int MODE_FIXED = 1;
  
  public static final int MODE_SCROLLABLE = 0;
  
  public static final int TAB_LABEL_VISIBILITY_LABELED = 1;
  
  public static final int TAB_LABEL_VISIBILITY_UNLABELED = 0;
  
  private static final int TAB_MIN_WIDTH_MARGIN = 56;
  
  private static final Pools.Pool<Tab> tabPool = (Pools.Pool<Tab>)new Pools.SynchronizedPool(16);
  
  private AdapterChangeListener adapterChangeListener;
  
  private int contentInsetStart;
  
  private BaseOnTabSelectedListener currentVpSelectedListener;
  
  boolean inlineLabel;
  
  int mode;
  
  private TabLayoutOnPageChangeListener pageChangeListener;
  
  private PagerAdapter pagerAdapter;
  
  private DataSetObserver pagerAdapterObserver;
  
  private final int requestedTabMaxWidth;
  
  private final int requestedTabMinWidth;
  
  private ValueAnimator scrollAnimator;
  
  private final int scrollableTabMinWidth;
  
  private BaseOnTabSelectedListener selectedListener;
  
  private final ArrayList<BaseOnTabSelectedListener> selectedListeners = new ArrayList<BaseOnTabSelectedListener>();
  
  private Tab selectedTab;
  
  private boolean setupViewPagerImplicitly;
  
  final SlidingTabIndicator slidingTabIndicator;
  
  final int tabBackgroundResId;
  
  int tabGravity;
  
  ColorStateList tabIconTint;
  
  PorterDuff.Mode tabIconTintMode;
  
  int tabIndicatorAnimationDuration;
  
  int tabIndicatorAnimationMode;
  
  boolean tabIndicatorFullWidth;
  
  int tabIndicatorGravity;
  
  private TabIndicatorInterpolator tabIndicatorInterpolator;
  
  int tabMaxWidth = Integer.MAX_VALUE;
  
  int tabPaddingBottom;
  
  int tabPaddingEnd;
  
  int tabPaddingStart;
  
  int tabPaddingTop;
  
  ColorStateList tabRippleColorStateList;
  
  Drawable tabSelectedIndicator = (Drawable)new GradientDrawable();
  
  private int tabSelectedIndicatorColor = 0;
  
  int tabTextAppearance;
  
  ColorStateList tabTextColors;
  
  float tabTextMultiLineSize;
  
  float tabTextSize;
  
  private final Pools.Pool<TabView> tabViewPool = (Pools.Pool<TabView>)new Pools.SimplePool(12);
  
  private final ArrayList<Tab> tabs = new ArrayList<Tab>();
  
  boolean unboundedRipple;
  
  ViewPager viewPager;
  
  public TabLayout(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public TabLayout(Context paramContext, AttributeSet paramAttributeSet) {
    this(paramContext, paramAttributeSet, R.attr.tabStyle);
  }
  
  public TabLayout(Context paramContext, AttributeSet paramAttributeSet, int paramInt) {
    super(MaterialThemeOverlay.wrap(paramContext, paramAttributeSet, paramInt, i), paramAttributeSet, paramInt);
    paramContext = getContext();
    setHorizontalScrollBarEnabled(false);
    SlidingTabIndicator slidingTabIndicator = new SlidingTabIndicator(paramContext);
    this.slidingTabIndicator = slidingTabIndicator;
    super.addView((View)slidingTabIndicator, 0, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-2, -1));
    TypedArray typedArray1 = ThemeEnforcement.obtainStyledAttributes(paramContext, paramAttributeSet, R.styleable.TabLayout, paramInt, i, new int[] { R.styleable.TabLayout_tabTextAppearance });
    if (getBackground() instanceof ColorDrawable) {
      ColorDrawable colorDrawable = (ColorDrawable)getBackground();
      MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
      materialShapeDrawable.setFillColor(ColorStateList.valueOf(colorDrawable.getColor()));
      materialShapeDrawable.initializeElevationOverlay(paramContext);
      materialShapeDrawable.setElevation(ViewCompat.getElevation((View)this));
      ViewCompat.setBackground((View)this, (Drawable)materialShapeDrawable);
    } 
    setSelectedTabIndicator(MaterialResources.getDrawable(paramContext, typedArray1, R.styleable.TabLayout_tabIndicator));
    setSelectedTabIndicatorColor(typedArray1.getColor(R.styleable.TabLayout_tabIndicatorColor, 0));
    slidingTabIndicator.setSelectedIndicatorHeight(typedArray1.getDimensionPixelSize(R.styleable.TabLayout_tabIndicatorHeight, -1));
    setSelectedTabIndicatorGravity(typedArray1.getInt(R.styleable.TabLayout_tabIndicatorGravity, 0));
    setTabIndicatorFullWidth(typedArray1.getBoolean(R.styleable.TabLayout_tabIndicatorFullWidth, true));
    setTabIndicatorAnimationMode(typedArray1.getInt(R.styleable.TabLayout_tabIndicatorAnimationMode, 0));
    paramInt = typedArray1.getDimensionPixelSize(R.styleable.TabLayout_tabPadding, 0);
    this.tabPaddingBottom = paramInt;
    this.tabPaddingEnd = paramInt;
    this.tabPaddingTop = paramInt;
    this.tabPaddingStart = paramInt;
    this.tabPaddingStart = typedArray1.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingStart, this.tabPaddingStart);
    this.tabPaddingTop = typedArray1.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingTop, this.tabPaddingTop);
    this.tabPaddingEnd = typedArray1.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingEnd, this.tabPaddingEnd);
    this.tabPaddingBottom = typedArray1.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingBottom, this.tabPaddingBottom);
    paramInt = typedArray1.getResourceId(R.styleable.TabLayout_tabTextAppearance, R.style.TextAppearance_Design_Tab);
    this.tabTextAppearance = paramInt;
    TypedArray typedArray2 = paramContext.obtainStyledAttributes(paramInt, R.styleable.TextAppearance);
    try {
      this.tabTextSize = typedArray2.getDimensionPixelSize(R.styleable.TextAppearance_android_textSize, 0);
      this.tabTextColors = MaterialResources.getColorStateList(paramContext, typedArray2, R.styleable.TextAppearance_android_textColor);
      typedArray2.recycle();
      if (typedArray1.hasValue(R.styleable.TabLayout_tabTextColor))
        this.tabTextColors = MaterialResources.getColorStateList(paramContext, typedArray1, R.styleable.TabLayout_tabTextColor); 
      if (typedArray1.hasValue(R.styleable.TabLayout_tabSelectedTextColor)) {
        paramInt = typedArray1.getColor(R.styleable.TabLayout_tabSelectedTextColor, 0);
        this.tabTextColors = createColorStateList(this.tabTextColors.getDefaultColor(), paramInt);
      } 
      this.tabIconTint = MaterialResources.getColorStateList(paramContext, typedArray1, R.styleable.TabLayout_tabIconTint);
      this.tabIconTintMode = ViewUtils.parseTintMode(typedArray1.getInt(R.styleable.TabLayout_tabIconTintMode, -1), null);
      this.tabRippleColorStateList = MaterialResources.getColorStateList(paramContext, typedArray1, R.styleable.TabLayout_tabRippleColor);
      this.tabIndicatorAnimationDuration = typedArray1.getInt(R.styleable.TabLayout_tabIndicatorAnimationDuration, 300);
      this.requestedTabMinWidth = typedArray1.getDimensionPixelSize(R.styleable.TabLayout_tabMinWidth, -1);
      this.requestedTabMaxWidth = typedArray1.getDimensionPixelSize(R.styleable.TabLayout_tabMaxWidth, -1);
      this.tabBackgroundResId = typedArray1.getResourceId(R.styleable.TabLayout_tabBackground, 0);
      this.contentInsetStart = typedArray1.getDimensionPixelSize(R.styleable.TabLayout_tabContentStart, 0);
      this.mode = typedArray1.getInt(R.styleable.TabLayout_tabMode, 1);
      this.tabGravity = typedArray1.getInt(R.styleable.TabLayout_tabGravity, 0);
      this.inlineLabel = typedArray1.getBoolean(R.styleable.TabLayout_tabInlineLabel, false);
      this.unboundedRipple = typedArray1.getBoolean(R.styleable.TabLayout_tabUnboundedRipple, false);
      typedArray1.recycle();
      Resources resources = getResources();
      this.tabTextMultiLineSize = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
      this.scrollableTabMinWidth = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
      return;
    } finally {
      typedArray2.recycle();
    } 
  }
  
  private void addTabFromItemView(TabItem paramTabItem) {
    Tab tab = newTab();
    if (paramTabItem.text != null)
      tab.setText(paramTabItem.text); 
    if (paramTabItem.icon != null)
      tab.setIcon(paramTabItem.icon); 
    if (paramTabItem.customLayout != 0)
      tab.setCustomView(paramTabItem.customLayout); 
    if (!TextUtils.isEmpty(paramTabItem.getContentDescription()))
      tab.setContentDescription(paramTabItem.getContentDescription()); 
    addTab(tab);
  }
  
  private void addTabView(Tab paramTab) {
    TabView tabView = paramTab.view;
    tabView.setSelected(false);
    tabView.setActivated(false);
    this.slidingTabIndicator.addView((View)tabView, paramTab.getPosition(), (ViewGroup.LayoutParams)createLayoutParamsForTabs());
  }
  
  private void addViewInternal(View paramView) {
    if (paramView instanceof TabItem) {
      addTabFromItemView((TabItem)paramView);
      return;
    } 
    throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
  }
  
  private void animateToTab(int paramInt) {
    if (paramInt == -1)
      return; 
    if (getWindowToken() == null || !ViewCompat.isLaidOut((View)this) || this.slidingTabIndicator.childrenNeedLayout()) {
      setScrollPosition(paramInt, 0.0F, true);
      return;
    } 
    int i = getScrollX();
    int j = calculateScrollXForTab(paramInt, 0.0F);
    if (i != j) {
      ensureScrollAnimator();
      this.scrollAnimator.setIntValues(new int[] { i, j });
      this.scrollAnimator.start();
    } 
    this.slidingTabIndicator.animateIndicatorToPosition(paramInt, this.tabIndicatorAnimationDuration);
  }
  
  private void applyGravityForModeScrollable(int paramInt) {
    if (paramInt != 0) {
      if (paramInt != 1) {
        if (paramInt != 2)
          return; 
      } else {
        this.slidingTabIndicator.setGravity(1);
        return;
      } 
    } else {
      Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
    } 
    this.slidingTabIndicator.setGravity(8388611);
  }
  
  private void applyModeAndGravity() {
    int i = this.mode;
    if (i == 0 || i == 2) {
      i = Math.max(0, this.contentInsetStart - this.tabPaddingStart);
    } else {
      i = 0;
    } 
    ViewCompat.setPaddingRelative((View)this.slidingTabIndicator, i, 0, 0, 0);
    i = this.mode;
    if (i != 0) {
      if (i == 1 || i == 2) {
        if (this.tabGravity == 2)
          Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead"); 
        this.slidingTabIndicator.setGravity(1);
      } 
    } else {
      applyGravityForModeScrollable(this.tabGravity);
    } 
    updateTabViews(true);
  }
  
  private int calculateScrollXForTab(int paramInt, float paramFloat) {
    int j = this.mode;
    int i = 0;
    if (j == 0 || j == 2) {
      View view1;
      View view2 = this.slidingTabIndicator.getChildAt(paramInt);
      if (++paramInt < this.slidingTabIndicator.getChildCount()) {
        view1 = this.slidingTabIndicator.getChildAt(paramInt);
      } else {
        view1 = null;
      } 
      if (view2 != null) {
        paramInt = view2.getWidth();
      } else {
        paramInt = 0;
      } 
      if (view1 != null)
        i = view1.getWidth(); 
      j = view2.getLeft() + paramInt / 2 - getWidth() / 2;
      paramInt = (int)((paramInt + i) * 0.5F * paramFloat);
      if (ViewCompat.getLayoutDirection((View)this) == 0) {
        paramInt = j + paramInt;
      } else {
        paramInt = j - paramInt;
      } 
      return paramInt;
    } 
    return 0;
  }
  
  private void configureTab(Tab paramTab, int paramInt) {
    paramTab.setPosition(paramInt);
    this.tabs.add(paramInt, paramTab);
    int i = this.tabs.size();
    while (++paramInt < i)
      ((Tab)this.tabs.get(paramInt)).setPosition(paramInt); 
  }
  
  private static ColorStateList createColorStateList(int paramInt1, int paramInt2) {
    return new ColorStateList(new int[][] { SELECTED_STATE_SET, EMPTY_STATE_SET }, new int[] { paramInt2, paramInt1 });
  }
  
  private LinearLayout.LayoutParams createLayoutParamsForTabs() {
    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
    updateTabViewLayoutParams(layoutParams);
    return layoutParams;
  }
  
  private TabView createTabView(Tab paramTab) {
    TabView tabView;
    Pools.Pool<TabView> pool1 = this.tabViewPool;
    if (pool1 != null) {
      TabView tabView1 = (TabView)pool1.acquire();
    } else {
      pool1 = null;
    } 
    Pools.Pool<TabView> pool2 = pool1;
    if (pool1 == null)
      tabView = new TabView(getContext()); 
    tabView.setTab(paramTab);
    tabView.setFocusable(true);
    tabView.setMinimumWidth(getTabMinWidth());
    if (TextUtils.isEmpty(paramTab.contentDesc)) {
      tabView.setContentDescription(paramTab.text);
    } else {
      tabView.setContentDescription(paramTab.contentDesc);
    } 
    return tabView;
  }
  
  private void dispatchTabReselected(Tab paramTab) {
    for (int i = this.selectedListeners.size() - 1; i >= 0; i--)
      ((BaseOnTabSelectedListener<Tab>)this.selectedListeners.get(i)).onTabReselected(paramTab); 
  }
  
  private void dispatchTabSelected(Tab paramTab) {
    for (int i = this.selectedListeners.size() - 1; i >= 0; i--)
      ((BaseOnTabSelectedListener<Tab>)this.selectedListeners.get(i)).onTabSelected(paramTab); 
  }
  
  private void dispatchTabUnselected(Tab paramTab) {
    for (int i = this.selectedListeners.size() - 1; i >= 0; i--)
      ((BaseOnTabSelectedListener<Tab>)this.selectedListeners.get(i)).onTabUnselected(paramTab); 
  }
  
  private void ensureScrollAnimator() {
    if (this.scrollAnimator == null) {
      ValueAnimator valueAnimator = new ValueAnimator();
      this.scrollAnimator = valueAnimator;
      valueAnimator.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
      this.scrollAnimator.setDuration(this.tabIndicatorAnimationDuration);
      this.scrollAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            final TabLayout this$0;
            
            public void onAnimationUpdate(ValueAnimator param1ValueAnimator) {
              TabLayout.this.scrollTo(((Integer)param1ValueAnimator.getAnimatedValue()).intValue(), 0);
            }
          });
    } 
  }
  
  private int getDefaultHeight() {
    byte b1;
    int i = this.tabs.size();
    byte b3 = 0;
    byte b2 = 0;
    while (true) {
      b1 = b3;
      if (b2 < i) {
        Tab tab = this.tabs.get(b2);
        if (tab != null && tab.getIcon() != null && !TextUtils.isEmpty(tab.getText())) {
          b1 = 1;
          break;
        } 
        b2++;
        continue;
      } 
      break;
    } 
    if (b1 && !this.inlineLabel) {
      b1 = 72;
    } else {
      b1 = 48;
    } 
    return b1;
  }
  
  private int getTabMinWidth() {
    null = this.requestedTabMinWidth;
    if (null != -1)
      return null; 
    null = this.mode;
    return (null == 0 || null == 2) ? this.scrollableTabMinWidth : 0;
  }
  
  private int getTabScrollRange() {
    return Math.max(0, this.slidingTabIndicator.getWidth() - getWidth() - getPaddingLeft() - getPaddingRight());
  }
  
  private void removeTabViewAt(int paramInt) {
    TabView tabView = (TabView)this.slidingTabIndicator.getChildAt(paramInt);
    this.slidingTabIndicator.removeViewAt(paramInt);
    if (tabView != null) {
      tabView.reset();
      this.tabViewPool.release(tabView);
    } 
    requestLayout();
  }
  
  private void setSelectedTabView(int paramInt) {
    int i = this.slidingTabIndicator.getChildCount();
    if (paramInt < i)
      for (byte b = 0; b < i; b++) {
        boolean bool1;
        View view = this.slidingTabIndicator.getChildAt(b);
        boolean bool2 = true;
        if (b == paramInt) {
          bool1 = true;
        } else {
          bool1 = false;
        } 
        view.setSelected(bool1);
        if (b == paramInt) {
          bool1 = bool2;
        } else {
          bool1 = false;
        } 
        view.setActivated(bool1);
      }  
  }
  
  private void setupWithViewPager(ViewPager paramViewPager, boolean paramBoolean1, boolean paramBoolean2) {
    ViewPager viewPager = this.viewPager;
    if (viewPager != null) {
      TabLayoutOnPageChangeListener tabLayoutOnPageChangeListener = this.pageChangeListener;
      if (tabLayoutOnPageChangeListener != null)
        viewPager.removeOnPageChangeListener(tabLayoutOnPageChangeListener); 
      AdapterChangeListener adapterChangeListener = this.adapterChangeListener;
      if (adapterChangeListener != null)
        this.viewPager.removeOnAdapterChangeListener(adapterChangeListener); 
    } 
    BaseOnTabSelectedListener baseOnTabSelectedListener = this.currentVpSelectedListener;
    if (baseOnTabSelectedListener != null) {
      removeOnTabSelectedListener(baseOnTabSelectedListener);
      this.currentVpSelectedListener = null;
    } 
    if (paramViewPager != null) {
      this.viewPager = paramViewPager;
      if (this.pageChangeListener == null)
        this.pageChangeListener = new TabLayoutOnPageChangeListener(this); 
      this.pageChangeListener.reset();
      paramViewPager.addOnPageChangeListener(this.pageChangeListener);
      baseOnTabSelectedListener = new ViewPagerOnTabSelectedListener(paramViewPager);
      this.currentVpSelectedListener = baseOnTabSelectedListener;
      addOnTabSelectedListener(baseOnTabSelectedListener);
      PagerAdapter pagerAdapter = paramViewPager.getAdapter();
      if (pagerAdapter != null)
        setPagerAdapter(pagerAdapter, paramBoolean1); 
      if (this.adapterChangeListener == null)
        this.adapterChangeListener = new AdapterChangeListener(); 
      this.adapterChangeListener.setAutoRefresh(paramBoolean1);
      paramViewPager.addOnAdapterChangeListener(this.adapterChangeListener);
      setScrollPosition(paramViewPager.getCurrentItem(), 0.0F, true);
    } else {
      this.viewPager = null;
      setPagerAdapter((PagerAdapter)null, false);
    } 
    this.setupViewPagerImplicitly = paramBoolean2;
  }
  
  private void updateAllTabs() {
    int i = this.tabs.size();
    for (byte b = 0; b < i; b++)
      ((Tab)this.tabs.get(b)).updateView(); 
  }
  
  private void updateTabViewLayoutParams(LinearLayout.LayoutParams paramLayoutParams) {
    if (this.mode == 1 && this.tabGravity == 0) {
      paramLayoutParams.width = 0;
      paramLayoutParams.weight = 1.0F;
    } else {
      paramLayoutParams.width = -2;
      paramLayoutParams.weight = 0.0F;
    } 
  }
  
  @Deprecated
  public void addOnTabSelectedListener(BaseOnTabSelectedListener paramBaseOnTabSelectedListener) {
    if (!this.selectedListeners.contains(paramBaseOnTabSelectedListener))
      this.selectedListeners.add(paramBaseOnTabSelectedListener); 
  }
  
  public void addOnTabSelectedListener(OnTabSelectedListener paramOnTabSelectedListener) {
    addOnTabSelectedListener(paramOnTabSelectedListener);
  }
  
  public void addTab(Tab paramTab) {
    addTab(paramTab, this.tabs.isEmpty());
  }
  
  public void addTab(Tab paramTab, int paramInt) {
    addTab(paramTab, paramInt, this.tabs.isEmpty());
  }
  
  public void addTab(Tab paramTab, int paramInt, boolean paramBoolean) {
    if (paramTab.parent == this) {
      configureTab(paramTab, paramInt);
      addTabView(paramTab);
      if (paramBoolean)
        paramTab.select(); 
      return;
    } 
    throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
  }
  
  public void addTab(Tab paramTab, boolean paramBoolean) {
    addTab(paramTab, this.tabs.size(), paramBoolean);
  }
  
  public void addView(View paramView) {
    addViewInternal(paramView);
  }
  
  public void addView(View paramView, int paramInt) {
    addViewInternal(paramView);
  }
  
  public void addView(View paramView, int paramInt, ViewGroup.LayoutParams paramLayoutParams) {
    addViewInternal(paramView);
  }
  
  public void addView(View paramView, ViewGroup.LayoutParams paramLayoutParams) {
    addViewInternal(paramView);
  }
  
  public void clearOnTabSelectedListeners() {
    this.selectedListeners.clear();
  }
  
  protected Tab createTabFromPool() {
    Tab tab2 = (Tab)tabPool.acquire();
    Tab tab1 = tab2;
    if (tab2 == null)
      tab1 = new Tab(); 
    return tab1;
  }
  
  public FrameLayout.LayoutParams generateLayoutParams(AttributeSet paramAttributeSet) {
    return generateDefaultLayoutParams();
  }
  
  public int getSelectedTabPosition() {
    byte b;
    Tab tab = this.selectedTab;
    if (tab != null) {
      b = tab.getPosition();
    } else {
      b = -1;
    } 
    return b;
  }
  
  public Tab getTabAt(int paramInt) {
    return (paramInt < 0 || paramInt >= getTabCount()) ? null : this.tabs.get(paramInt);
  }
  
  public int getTabCount() {
    return this.tabs.size();
  }
  
  public int getTabGravity() {
    return this.tabGravity;
  }
  
  public ColorStateList getTabIconTint() {
    return this.tabIconTint;
  }
  
  public int getTabIndicatorAnimationMode() {
    return this.tabIndicatorAnimationMode;
  }
  
  public int getTabIndicatorGravity() {
    return this.tabIndicatorGravity;
  }
  
  int getTabMaxWidth() {
    return this.tabMaxWidth;
  }
  
  public int getTabMode() {
    return this.mode;
  }
  
  public ColorStateList getTabRippleColor() {
    return this.tabRippleColorStateList;
  }
  
  public Drawable getTabSelectedIndicator() {
    return this.tabSelectedIndicator;
  }
  
  public ColorStateList getTabTextColors() {
    return this.tabTextColors;
  }
  
  public boolean hasUnboundedRipple() {
    return this.unboundedRipple;
  }
  
  public boolean isInlineLabel() {
    return this.inlineLabel;
  }
  
  public boolean isTabIndicatorFullWidth() {
    return this.tabIndicatorFullWidth;
  }
  
  public Tab newTab() {
    Tab tab = createTabFromPool();
    tab.parent = this;
    tab.view = createTabView(tab);
    if (tab.id != -1)
      tab.view.setId(tab.id); 
    return tab;
  }
  
  protected void onAttachedToWindow() {
    super.onAttachedToWindow();
    MaterialShapeUtils.setParentAbsoluteElevation((View)this);
    if (this.viewPager == null) {
      ViewParent viewParent = getParent();
      if (viewParent instanceof ViewPager)
        setupWithViewPager((ViewPager)viewParent, true, true); 
    } 
  }
  
  protected void onDetachedFromWindow() {
    super.onDetachedFromWindow();
    if (this.setupViewPagerImplicitly) {
      setupWithViewPager((ViewPager)null);
      this.setupViewPagerImplicitly = false;
    } 
  }
  
  protected void onDraw(Canvas paramCanvas) {
    for (byte b = 0; b < this.slidingTabIndicator.getChildCount(); b++) {
      View view = this.slidingTabIndicator.getChildAt(b);
      if (view instanceof TabView)
        ((TabView)view).drawBackground(paramCanvas); 
    } 
    super.onDraw(paramCanvas);
  }
  
  public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo paramAccessibilityNodeInfo) {
    super.onInitializeAccessibilityNodeInfo(paramAccessibilityNodeInfo);
    AccessibilityNodeInfoCompat.wrap(paramAccessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, getTabCount(), false, 1));
  }
  
  protected void onMeasure(int paramInt1, int paramInt2) {
    // Byte code:
    //   0: aload_0
    //   1: invokevirtual getContext : ()Landroid/content/Context;
    //   4: aload_0
    //   5: invokespecial getDefaultHeight : ()I
    //   8: invokestatic dpToPx : (Landroid/content/Context;I)F
    //   11: invokestatic round : (F)I
    //   14: istore #5
    //   16: iload_2
    //   17: invokestatic getMode : (I)I
    //   20: istore_3
    //   21: iconst_0
    //   22: istore #4
    //   24: iload_3
    //   25: ldc_w -2147483648
    //   28: if_icmpeq -> 62
    //   31: iload_3
    //   32: ifeq -> 40
    //   35: iload_2
    //   36: istore_3
    //   37: goto -> 95
    //   40: iload #5
    //   42: aload_0
    //   43: invokevirtual getPaddingTop : ()I
    //   46: iadd
    //   47: aload_0
    //   48: invokevirtual getPaddingBottom : ()I
    //   51: iadd
    //   52: ldc_w 1073741824
    //   55: invokestatic makeMeasureSpec : (II)I
    //   58: istore_3
    //   59: goto -> 95
    //   62: iload_2
    //   63: istore_3
    //   64: aload_0
    //   65: invokevirtual getChildCount : ()I
    //   68: iconst_1
    //   69: if_icmpne -> 95
    //   72: iload_2
    //   73: istore_3
    //   74: iload_2
    //   75: invokestatic getSize : (I)I
    //   78: iload #5
    //   80: if_icmplt -> 95
    //   83: aload_0
    //   84: iconst_0
    //   85: invokevirtual getChildAt : (I)Landroid/view/View;
    //   88: iload #5
    //   90: invokevirtual setMinimumHeight : (I)V
    //   93: iload_2
    //   94: istore_3
    //   95: iload_1
    //   96: invokestatic getSize : (I)I
    //   99: istore #5
    //   101: iload_1
    //   102: invokestatic getMode : (I)I
    //   105: ifeq -> 140
    //   108: aload_0
    //   109: getfield requestedTabMaxWidth : I
    //   112: istore_2
    //   113: iload_2
    //   114: ifle -> 120
    //   117: goto -> 135
    //   120: iload #5
    //   122: i2f
    //   123: aload_0
    //   124: invokevirtual getContext : ()Landroid/content/Context;
    //   127: bipush #56
    //   129: invokestatic dpToPx : (Landroid/content/Context;I)F
    //   132: fsub
    //   133: f2i
    //   134: istore_2
    //   135: aload_0
    //   136: iload_2
    //   137: putfield tabMaxWidth : I
    //   140: aload_0
    //   141: iload_1
    //   142: iload_3
    //   143: invokespecial onMeasure : (II)V
    //   146: aload_0
    //   147: invokevirtual getChildCount : ()I
    //   150: iconst_1
    //   151: if_icmpne -> 266
    //   154: aload_0
    //   155: iconst_0
    //   156: invokevirtual getChildAt : (I)Landroid/view/View;
    //   159: astore #6
    //   161: aload_0
    //   162: getfield mode : I
    //   165: istore_1
    //   166: iload_1
    //   167: ifeq -> 206
    //   170: iload_1
    //   171: iconst_1
    //   172: if_icmpeq -> 186
    //   175: iload_1
    //   176: iconst_2
    //   177: if_icmpeq -> 206
    //   180: iload #4
    //   182: istore_1
    //   183: goto -> 224
    //   186: iload #4
    //   188: istore_1
    //   189: aload #6
    //   191: invokevirtual getMeasuredWidth : ()I
    //   194: aload_0
    //   195: invokevirtual getMeasuredWidth : ()I
    //   198: if_icmpeq -> 224
    //   201: iconst_1
    //   202: istore_1
    //   203: goto -> 224
    //   206: iload #4
    //   208: istore_1
    //   209: aload #6
    //   211: invokevirtual getMeasuredWidth : ()I
    //   214: aload_0
    //   215: invokevirtual getMeasuredWidth : ()I
    //   218: if_icmpge -> 224
    //   221: goto -> 201
    //   224: iload_1
    //   225: ifeq -> 266
    //   228: iload_3
    //   229: aload_0
    //   230: invokevirtual getPaddingTop : ()I
    //   233: aload_0
    //   234: invokevirtual getPaddingBottom : ()I
    //   237: iadd
    //   238: aload #6
    //   240: invokevirtual getLayoutParams : ()Landroid/view/ViewGroup$LayoutParams;
    //   243: getfield height : I
    //   246: invokestatic getChildMeasureSpec : (III)I
    //   249: istore_1
    //   250: aload #6
    //   252: aload_0
    //   253: invokevirtual getMeasuredWidth : ()I
    //   256: ldc_w 1073741824
    //   259: invokestatic makeMeasureSpec : (II)I
    //   262: iload_1
    //   263: invokevirtual measure : (II)V
    //   266: return
  }
  
  void populateFromPagerAdapter() {
    removeAllTabs();
    PagerAdapter pagerAdapter = this.pagerAdapter;
    if (pagerAdapter != null) {
      int j = pagerAdapter.getCount();
      int i;
      for (i = 0; i < j; i++)
        addTab(newTab().setText(this.pagerAdapter.getPageTitle(i)), false); 
      ViewPager viewPager = this.viewPager;
      if (viewPager != null && j > 0) {
        i = viewPager.getCurrentItem();
        if (i != getSelectedTabPosition() && i < getTabCount())
          selectTab(getTabAt(i)); 
      } 
    } 
  }
  
  protected boolean releaseFromTabPool(Tab paramTab) {
    return tabPool.release(paramTab);
  }
  
  public void removeAllTabs() {
    for (int i = this.slidingTabIndicator.getChildCount() - 1; i >= 0; i--)
      removeTabViewAt(i); 
    Iterator<Tab> iterator = this.tabs.iterator();
    while (iterator.hasNext()) {
      Tab tab = iterator.next();
      iterator.remove();
      tab.reset();
      releaseFromTabPool(tab);
    } 
    this.selectedTab = null;
  }
  
  @Deprecated
  public void removeOnTabSelectedListener(BaseOnTabSelectedListener paramBaseOnTabSelectedListener) {
    this.selectedListeners.remove(paramBaseOnTabSelectedListener);
  }
  
  public void removeOnTabSelectedListener(OnTabSelectedListener paramOnTabSelectedListener) {
    removeOnTabSelectedListener(paramOnTabSelectedListener);
  }
  
  public void removeTab(Tab paramTab) {
    if (paramTab.parent == this) {
      removeTabAt(paramTab.getPosition());
      return;
    } 
    throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
  }
  
  public void removeTabAt(int paramInt) {
    int i;
    Tab tab = this.selectedTab;
    if (tab != null) {
      i = tab.getPosition();
    } else {
      i = 0;
    } 
    removeTabViewAt(paramInt);
    tab = this.tabs.remove(paramInt);
    if (tab != null) {
      tab.reset();
      releaseFromTabPool(tab);
    } 
    int k = this.tabs.size();
    for (int j = paramInt; j < k; j++)
      ((Tab)this.tabs.get(j)).setPosition(j); 
    if (i == paramInt) {
      if (this.tabs.isEmpty()) {
        tab = null;
      } else {
        tab = this.tabs.get(Math.max(0, paramInt - 1));
      } 
      selectTab(tab);
    } 
  }
  
  public void selectTab(Tab paramTab) {
    selectTab(paramTab, true);
  }
  
  public void selectTab(Tab paramTab, boolean paramBoolean) {
    Tab tab = this.selectedTab;
    if (tab == paramTab) {
      if (tab != null) {
        dispatchTabReselected(paramTab);
        animateToTab(paramTab.getPosition());
      } 
    } else {
      byte b;
      if (paramTab != null) {
        b = paramTab.getPosition();
      } else {
        b = -1;
      } 
      if (paramBoolean) {
        if ((tab == null || tab.getPosition() == -1) && b != -1) {
          setScrollPosition(b, 0.0F, true);
        } else {
          animateToTab(b);
        } 
        if (b != -1)
          setSelectedTabView(b); 
      } 
      this.selectedTab = paramTab;
      if (tab != null)
        dispatchTabUnselected(tab); 
      if (paramTab != null)
        dispatchTabSelected(paramTab); 
    } 
  }
  
  public void setElevation(float paramFloat) {
    super.setElevation(paramFloat);
    MaterialShapeUtils.setElevation((View)this, paramFloat);
  }
  
  public void setInlineLabel(boolean paramBoolean) {
    if (this.inlineLabel != paramBoolean) {
      this.inlineLabel = paramBoolean;
      for (byte b = 0; b < this.slidingTabIndicator.getChildCount(); b++) {
        View view = this.slidingTabIndicator.getChildAt(b);
        if (view instanceof TabView)
          ((TabView)view).updateOrientation(); 
      } 
      applyModeAndGravity();
    } 
  }
  
  public void setInlineLabelResource(int paramInt) {
    setInlineLabel(getResources().getBoolean(paramInt));
  }
  
  @Deprecated
  public void setOnTabSelectedListener(BaseOnTabSelectedListener paramBaseOnTabSelectedListener) {
    BaseOnTabSelectedListener baseOnTabSelectedListener = this.selectedListener;
    if (baseOnTabSelectedListener != null)
      removeOnTabSelectedListener(baseOnTabSelectedListener); 
    this.selectedListener = paramBaseOnTabSelectedListener;
    if (paramBaseOnTabSelectedListener != null)
      addOnTabSelectedListener(paramBaseOnTabSelectedListener); 
  }
  
  @Deprecated
  public void setOnTabSelectedListener(OnTabSelectedListener paramOnTabSelectedListener) {
    setOnTabSelectedListener(paramOnTabSelectedListener);
  }
  
  void setPagerAdapter(PagerAdapter paramPagerAdapter, boolean paramBoolean) {
    PagerAdapter pagerAdapter = this.pagerAdapter;
    if (pagerAdapter != null) {
      DataSetObserver dataSetObserver = this.pagerAdapterObserver;
      if (dataSetObserver != null)
        pagerAdapter.unregisterDataSetObserver(dataSetObserver); 
    } 
    this.pagerAdapter = paramPagerAdapter;
    if (paramBoolean && paramPagerAdapter != null) {
      if (this.pagerAdapterObserver == null)
        this.pagerAdapterObserver = new PagerAdapterObserver(); 
      paramPagerAdapter.registerDataSetObserver(this.pagerAdapterObserver);
    } 
    populateFromPagerAdapter();
  }
  
  void setScrollAnimatorListener(Animator.AnimatorListener paramAnimatorListener) {
    ensureScrollAnimator();
    this.scrollAnimator.addListener(paramAnimatorListener);
  }
  
  public void setScrollPosition(int paramInt, float paramFloat, boolean paramBoolean) {
    setScrollPosition(paramInt, paramFloat, paramBoolean, true);
  }
  
  public void setScrollPosition(int paramInt, float paramFloat, boolean paramBoolean1, boolean paramBoolean2) {
    int i = Math.round(paramInt + paramFloat);
    if (i >= 0 && i < this.slidingTabIndicator.getChildCount()) {
      if (paramBoolean2)
        this.slidingTabIndicator.setIndicatorPositionFromTabPosition(paramInt, paramFloat); 
      ValueAnimator valueAnimator = this.scrollAnimator;
      if (valueAnimator != null && valueAnimator.isRunning())
        this.scrollAnimator.cancel(); 
      scrollTo(calculateScrollXForTab(paramInt, paramFloat), 0);
      if (paramBoolean1)
        setSelectedTabView(i); 
    } 
  }
  
  public void setSelectedTabIndicator(int paramInt) {
    if (paramInt != 0) {
      setSelectedTabIndicator(AppCompatResources.getDrawable(getContext(), paramInt));
    } else {
      setSelectedTabIndicator((Drawable)null);
    } 
  }
  
  public void setSelectedTabIndicator(Drawable paramDrawable) {
    if (this.tabSelectedIndicator != paramDrawable) {
      GradientDrawable gradientDrawable;
      if (paramDrawable == null)
        gradientDrawable = new GradientDrawable(); 
      this.tabSelectedIndicator = (Drawable)gradientDrawable;
    } 
  }
  
  public void setSelectedTabIndicatorColor(int paramInt) {
    this.tabSelectedIndicatorColor = paramInt;
  }
  
  public void setSelectedTabIndicatorGravity(int paramInt) {
    if (this.tabIndicatorGravity != paramInt) {
      this.tabIndicatorGravity = paramInt;
      ViewCompat.postInvalidateOnAnimation((View)this.slidingTabIndicator);
    } 
  }
  
  @Deprecated
  public void setSelectedTabIndicatorHeight(int paramInt) {
    this.slidingTabIndicator.setSelectedIndicatorHeight(paramInt);
  }
  
  public void setTabGravity(int paramInt) {
    if (this.tabGravity != paramInt) {
      this.tabGravity = paramInt;
      applyModeAndGravity();
    } 
  }
  
  public void setTabIconTint(ColorStateList paramColorStateList) {
    if (this.tabIconTint != paramColorStateList) {
      this.tabIconTint = paramColorStateList;
      updateAllTabs();
    } 
  }
  
  public void setTabIconTintResource(int paramInt) {
    setTabIconTint(AppCompatResources.getColorStateList(getContext(), paramInt));
  }
  
  public void setTabIndicatorAnimationMode(int paramInt) {
    this.tabIndicatorAnimationMode = paramInt;
    if (paramInt != 0) {
      if (paramInt == 1) {
        this.tabIndicatorInterpolator = new ElasticTabIndicatorInterpolator();
      } else {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(paramInt);
        stringBuilder.append(" is not a valid TabIndicatorAnimationMode");
        throw new IllegalArgumentException(stringBuilder.toString());
      } 
    } else {
      this.tabIndicatorInterpolator = new TabIndicatorInterpolator();
    } 
  }
  
  public void setTabIndicatorFullWidth(boolean paramBoolean) {
    this.tabIndicatorFullWidth = paramBoolean;
    ViewCompat.postInvalidateOnAnimation((View)this.slidingTabIndicator);
  }
  
  public void setTabMode(int paramInt) {
    if (paramInt != this.mode) {
      this.mode = paramInt;
      applyModeAndGravity();
    } 
  }
  
  public void setTabRippleColor(ColorStateList paramColorStateList) {
    if (this.tabRippleColorStateList != paramColorStateList) {
      this.tabRippleColorStateList = paramColorStateList;
      for (byte b = 0; b < this.slidingTabIndicator.getChildCount(); b++) {
        View view = this.slidingTabIndicator.getChildAt(b);
        if (view instanceof TabView)
          ((TabView)view).updateBackgroundDrawable(getContext()); 
      } 
    } 
  }
  
  public void setTabRippleColorResource(int paramInt) {
    setTabRippleColor(AppCompatResources.getColorStateList(getContext(), paramInt));
  }
  
  public void setTabTextColors(int paramInt1, int paramInt2) {
    setTabTextColors(createColorStateList(paramInt1, paramInt2));
  }
  
  public void setTabTextColors(ColorStateList paramColorStateList) {
    if (this.tabTextColors != paramColorStateList) {
      this.tabTextColors = paramColorStateList;
      updateAllTabs();
    } 
  }
  
  @Deprecated
  public void setTabsFromPagerAdapter(PagerAdapter paramPagerAdapter) {
    setPagerAdapter(paramPagerAdapter, false);
  }
  
  public void setUnboundedRipple(boolean paramBoolean) {
    if (this.unboundedRipple != paramBoolean) {
      this.unboundedRipple = paramBoolean;
      for (byte b = 0; b < this.slidingTabIndicator.getChildCount(); b++) {
        View view = this.slidingTabIndicator.getChildAt(b);
        if (view instanceof TabView)
          ((TabView)view).updateBackgroundDrawable(getContext()); 
      } 
    } 
  }
  
  public void setUnboundedRippleResource(int paramInt) {
    setUnboundedRipple(getResources().getBoolean(paramInt));
  }
  
  public void setupWithViewPager(ViewPager paramViewPager) {
    setupWithViewPager(paramViewPager, true);
  }
  
  public void setupWithViewPager(ViewPager paramViewPager, boolean paramBoolean) {
    setupWithViewPager(paramViewPager, paramBoolean, false);
  }
  
  public boolean shouldDelayChildPressedState() {
    boolean bool;
    if (getTabScrollRange() > 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  void updateTabViews(boolean paramBoolean) {
    for (byte b = 0; b < this.slidingTabIndicator.getChildCount(); b++) {
      View view = this.slidingTabIndicator.getChildAt(b);
      view.setMinimumWidth(getTabMinWidth());
      updateTabViewLayoutParams((LinearLayout.LayoutParams)view.getLayoutParams());
      if (paramBoolean)
        view.requestLayout(); 
    } 
  }
  
  private class AdapterChangeListener implements ViewPager.OnAdapterChangeListener {
    private boolean autoRefresh;
    
    final TabLayout this$0;
    
    public void onAdapterChanged(ViewPager param1ViewPager, PagerAdapter param1PagerAdapter1, PagerAdapter param1PagerAdapter2) {
      if (TabLayout.this.viewPager == param1ViewPager)
        TabLayout.this.setPagerAdapter(param1PagerAdapter2, this.autoRefresh); 
    }
    
    void setAutoRefresh(boolean param1Boolean) {
      this.autoRefresh = param1Boolean;
    }
  }
  
  @Deprecated
  public static interface BaseOnTabSelectedListener<T extends Tab> {
    void onTabReselected(T param1T);
    
    void onTabSelected(T param1T);
    
    void onTabUnselected(T param1T);
  }
  
  public static @interface LabelVisibility {}
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface Mode {}
  
  public static interface OnTabSelectedListener extends BaseOnTabSelectedListener<Tab> {}
  
  private class PagerAdapterObserver extends DataSetObserver {
    final TabLayout this$0;
    
    public void onChanged() {
      TabLayout.this.populateFromPagerAdapter();
    }
    
    public void onInvalidated() {
      TabLayout.this.populateFromPagerAdapter();
    }
  }
  
  class SlidingTabIndicator extends LinearLayout {
    ValueAnimator indicatorAnimator;
    
    private int layoutDirection = -1;
    
    int selectedPosition = -1;
    
    float selectionOffset;
    
    final TabLayout this$0;
    
    SlidingTabIndicator(Context param1Context) {
      super(param1Context);
      setWillNotDraw(false);
    }
    
    private void jumpIndicatorToSelectedPosition() {
      View view = getChildAt(this.selectedPosition);
      TabIndicatorInterpolator tabIndicatorInterpolator = TabLayout.this.tabIndicatorInterpolator;
      TabLayout tabLayout = TabLayout.this;
      tabIndicatorInterpolator.setIndicatorBoundsForTab(tabLayout, view, tabLayout.tabSelectedIndicator);
    }
    
    private void tweenIndicatorPosition(View param1View1, View param1View2, float param1Float) {
      boolean bool;
      if (param1View1 != null && param1View1.getWidth() > 0) {
        bool = true;
      } else {
        bool = false;
      } 
      if (bool) {
        TabIndicatorInterpolator tabIndicatorInterpolator = TabLayout.this.tabIndicatorInterpolator;
        TabLayout tabLayout = TabLayout.this;
        tabIndicatorInterpolator.setIndicatorBoundsForOffset(tabLayout, param1View1, param1View2, param1Float, tabLayout.tabSelectedIndicator);
      } else {
        TabLayout.this.tabSelectedIndicator.setBounds(-1, (TabLayout.this.tabSelectedIndicator.getBounds()).top, -1, (TabLayout.this.tabSelectedIndicator.getBounds()).bottom);
      } 
      ViewCompat.postInvalidateOnAnimation((View)this);
    }
    
    private void updateOrRecreateIndicatorAnimation(boolean param1Boolean, final int position, int param1Int2) {
      final View currentView = getChildAt(this.selectedPosition);
      final View targetView = getChildAt(position);
      if (view2 == null) {
        jumpIndicatorToSelectedPosition();
        return;
      } 
      ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() {
          final TabLayout.SlidingTabIndicator this$1;
          
          final View val$currentView;
          
          final View val$targetView;
          
          public void onAnimationUpdate(ValueAnimator param2ValueAnimator) {
            TabLayout.SlidingTabIndicator.this.tweenIndicatorPosition(currentView, targetView, param2ValueAnimator.getAnimatedFraction());
          }
        };
      if (param1Boolean) {
        ValueAnimator valueAnimator = new ValueAnimator();
        this.indicatorAnimator = valueAnimator;
        valueAnimator.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
        valueAnimator.setDuration(param1Int2);
        valueAnimator.setFloatValues(new float[] { 0.0F, 1.0F });
        valueAnimator.addUpdateListener(animatorUpdateListener);
        valueAnimator.addListener((Animator.AnimatorListener)new AnimatorListenerAdapter() {
              final TabLayout.SlidingTabIndicator this$1;
              
              final int val$position;
              
              public void onAnimationEnd(Animator param2Animator) {
                TabLayout.SlidingTabIndicator.this.selectedPosition = position;
              }
              
              public void onAnimationStart(Animator param2Animator) {
                TabLayout.SlidingTabIndicator.this.selectedPosition = position;
              }
            });
        valueAnimator.start();
      } else {
        this.indicatorAnimator.removeAllUpdateListeners();
        this.indicatorAnimator.addUpdateListener(animatorUpdateListener);
      } 
    }
    
    void animateIndicatorToPosition(int param1Int1, int param1Int2) {
      ValueAnimator valueAnimator = this.indicatorAnimator;
      if (valueAnimator != null && valueAnimator.isRunning())
        this.indicatorAnimator.cancel(); 
      updateOrRecreateIndicatorAnimation(true, param1Int1, param1Int2);
    }
    
    boolean childrenNeedLayout() {
      int i = getChildCount();
      for (byte b = 0; b < i; b++) {
        if (getChildAt(b).getWidth() <= 0)
          return true; 
      } 
      return false;
    }
    
    public void draw(Canvas param1Canvas) {
      int j = TabLayout.this.tabSelectedIndicator.getBounds().height();
      int i = j;
      if (j < 0)
        i = TabLayout.this.tabSelectedIndicator.getIntrinsicHeight(); 
      int k = TabLayout.this.tabIndicatorGravity;
      boolean bool = false;
      if (k != 0) {
        if (k != 1) {
          j = bool;
          if (k != 2)
            if (k != 3) {
              i = 0;
              j = bool;
            } else {
              i = getHeight();
              j = bool;
            }  
        } else {
          j = (getHeight() - i) / 2;
          i = (getHeight() + i) / 2;
        } 
      } else {
        j = getHeight() - i;
        i = getHeight();
      } 
      if (TabLayout.this.tabSelectedIndicator.getBounds().width() > 0) {
        Rect rect = TabLayout.this.tabSelectedIndicator.getBounds();
        TabLayout.this.tabSelectedIndicator.setBounds(rect.left, j, rect.right, i);
        Drawable drawable2 = TabLayout.this.tabSelectedIndicator;
        Drawable drawable1 = drawable2;
        if (TabLayout.this.tabSelectedIndicatorColor != 0) {
          drawable1 = DrawableCompat.wrap(drawable2);
          if (Build.VERSION.SDK_INT == 21) {
            drawable1.setColorFilter(TabLayout.this.tabSelectedIndicatorColor, PorterDuff.Mode.SRC_IN);
          } else {
            DrawableCompat.setTint(drawable1, TabLayout.this.tabSelectedIndicatorColor);
          } 
        } 
        drawable1.draw(param1Canvas);
      } 
      super.draw(param1Canvas);
    }
    
    float getIndicatorPosition() {
      return this.selectedPosition + this.selectionOffset;
    }
    
    protected void onLayout(boolean param1Boolean, int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
      super.onLayout(param1Boolean, param1Int1, param1Int2, param1Int3, param1Int4);
      ValueAnimator valueAnimator = this.indicatorAnimator;
      if (valueAnimator != null && valueAnimator.isRunning()) {
        updateOrRecreateIndicatorAnimation(false, this.selectedPosition, -1);
      } else {
        jumpIndicatorToSelectedPosition();
      } 
    }
    
    protected void onMeasure(int param1Int1, int param1Int2) {
      super.onMeasure(param1Int1, param1Int2);
      if (View.MeasureSpec.getMode(param1Int1) != 1073741824)
        return; 
      int i = TabLayout.this.tabGravity;
      boolean bool = true;
      if (i == 1 || TabLayout.this.mode == 2) {
        int k = getChildCount();
        boolean bool1 = false;
        byte b = 0;
        int j;
        for (j = 0; b < k; j = i) {
          View view = getChildAt(b);
          i = j;
          if (view.getVisibility() == 0)
            i = Math.max(j, view.getMeasuredWidth()); 
          b++;
        } 
        if (j <= 0)
          return; 
        i = (int)ViewUtils.dpToPx(getContext(), 16);
        if (j * k <= getMeasuredWidth() - i * 2) {
          i = 0;
          for (b = bool1; b < k; b++) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams)getChildAt(b).getLayoutParams();
            if (layoutParams.width != j || layoutParams.weight != 0.0F) {
              layoutParams.width = j;
              layoutParams.weight = 0.0F;
              i = 1;
            } 
          } 
        } else {
          TabLayout.this.tabGravity = 0;
          TabLayout.this.updateTabViews(false);
          i = bool;
        } 
        if (i != 0)
          super.onMeasure(param1Int1, param1Int2); 
      } 
    }
    
    public void onRtlPropertiesChanged(int param1Int) {
      super.onRtlPropertiesChanged(param1Int);
      if (Build.VERSION.SDK_INT < 23 && this.layoutDirection != param1Int) {
        requestLayout();
        this.layoutDirection = param1Int;
      } 
    }
    
    void setIndicatorPositionFromTabPosition(int param1Int, float param1Float) {
      ValueAnimator valueAnimator = this.indicatorAnimator;
      if (valueAnimator != null && valueAnimator.isRunning())
        this.indicatorAnimator.cancel(); 
      this.selectedPosition = param1Int;
      this.selectionOffset = param1Float;
      tweenIndicatorPosition(getChildAt(param1Int), getChildAt(this.selectedPosition + 1), this.selectionOffset);
    }
    
    void setSelectedIndicatorHeight(int param1Int) {
      Rect rect = TabLayout.this.tabSelectedIndicator.getBounds();
      TabLayout.this.tabSelectedIndicator.setBounds(rect.left, 0, rect.right, param1Int);
      requestLayout();
    }
  }
  
  class null implements ValueAnimator.AnimatorUpdateListener {
    final TabLayout.SlidingTabIndicator this$1;
    
    final View val$currentView;
    
    final View val$targetView;
    
    public void onAnimationUpdate(ValueAnimator param1ValueAnimator) {
      this.this$1.tweenIndicatorPosition(currentView, targetView, param1ValueAnimator.getAnimatedFraction());
    }
  }
  
  class null extends AnimatorListenerAdapter {
    final TabLayout.SlidingTabIndicator this$1;
    
    final int val$position;
    
    public void onAnimationEnd(Animator param1Animator) {
      this.this$1.selectedPosition = position;
    }
    
    public void onAnimationStart(Animator param1Animator) {
      this.this$1.selectedPosition = position;
    }
  }
  
  public static class Tab {
    public static final int INVALID_POSITION = -1;
    
    private CharSequence contentDesc;
    
    private View customView;
    
    private Drawable icon;
    
    private int id = -1;
    
    private int labelVisibilityMode = 1;
    
    public TabLayout parent;
    
    private int position = -1;
    
    private Object tag;
    
    private CharSequence text;
    
    public TabLayout.TabView view;
    
    public BadgeDrawable getBadge() {
      return this.view.getBadge();
    }
    
    public CharSequence getContentDescription() {
      CharSequence charSequence;
      TabLayout.TabView tabView = this.view;
      if (tabView == null) {
        tabView = null;
      } else {
        charSequence = tabView.getContentDescription();
      } 
      return charSequence;
    }
    
    public View getCustomView() {
      return this.customView;
    }
    
    public Drawable getIcon() {
      return this.icon;
    }
    
    public int getId() {
      return this.id;
    }
    
    public BadgeDrawable getOrCreateBadge() {
      return this.view.getOrCreateBadge();
    }
    
    public int getPosition() {
      return this.position;
    }
    
    public int getTabLabelVisibility() {
      return this.labelVisibilityMode;
    }
    
    public Object getTag() {
      return this.tag;
    }
    
    public CharSequence getText() {
      return this.text;
    }
    
    public boolean isSelected() {
      TabLayout tabLayout = this.parent;
      if (tabLayout != null) {
        boolean bool;
        if (tabLayout.getSelectedTabPosition() == this.position) {
          bool = true;
        } else {
          bool = false;
        } 
        return bool;
      } 
      throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }
    
    public void removeBadge() {
      this.view.removeBadge();
    }
    
    void reset() {
      this.parent = null;
      this.view = null;
      this.tag = null;
      this.icon = null;
      this.id = -1;
      this.text = null;
      this.contentDesc = null;
      this.position = -1;
      this.customView = null;
    }
    
    public void select() {
      TabLayout tabLayout = this.parent;
      if (tabLayout != null) {
        tabLayout.selectTab(this);
        return;
      } 
      throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }
    
    public Tab setContentDescription(int param1Int) {
      TabLayout tabLayout = this.parent;
      if (tabLayout != null)
        return setContentDescription(tabLayout.getResources().getText(param1Int)); 
      throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }
    
    public Tab setContentDescription(CharSequence param1CharSequence) {
      this.contentDesc = param1CharSequence;
      updateView();
      return this;
    }
    
    public Tab setCustomView(int param1Int) {
      return setCustomView(LayoutInflater.from(this.view.getContext()).inflate(param1Int, (ViewGroup)this.view, false));
    }
    
    public Tab setCustomView(View param1View) {
      this.customView = param1View;
      updateView();
      return this;
    }
    
    public Tab setIcon(int param1Int) {
      TabLayout tabLayout = this.parent;
      if (tabLayout != null)
        return setIcon(AppCompatResources.getDrawable(tabLayout.getContext(), param1Int)); 
      throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }
    
    public Tab setIcon(Drawable param1Drawable) {
      this.icon = param1Drawable;
      if (this.parent.tabGravity == 1 || this.parent.mode == 2)
        this.parent.updateTabViews(true); 
      updateView();
      if (BadgeUtils.USE_COMPAT_PARENT && this.view.hasBadgeDrawable() && this.view.badgeDrawable.isVisible())
        this.view.invalidate(); 
      return this;
    }
    
    public Tab setId(int param1Int) {
      this.id = param1Int;
      TabLayout.TabView tabView = this.view;
      if (tabView != null)
        tabView.setId(param1Int); 
      return this;
    }
    
    void setPosition(int param1Int) {
      this.position = param1Int;
    }
    
    public Tab setTabLabelVisibility(int param1Int) {
      this.labelVisibilityMode = param1Int;
      if (this.parent.tabGravity == 1 || this.parent.mode == 2)
        this.parent.updateTabViews(true); 
      updateView();
      if (BadgeUtils.USE_COMPAT_PARENT && this.view.hasBadgeDrawable() && this.view.badgeDrawable.isVisible())
        this.view.invalidate(); 
      return this;
    }
    
    public Tab setTag(Object param1Object) {
      this.tag = param1Object;
      return this;
    }
    
    public Tab setText(int param1Int) {
      TabLayout tabLayout = this.parent;
      if (tabLayout != null)
        return setText(tabLayout.getResources().getText(param1Int)); 
      throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }
    
    public Tab setText(CharSequence param1CharSequence) {
      if (TextUtils.isEmpty(this.contentDesc) && !TextUtils.isEmpty(param1CharSequence))
        this.view.setContentDescription(param1CharSequence); 
      this.text = param1CharSequence;
      updateView();
      return this;
    }
    
    void updateView() {
      TabLayout.TabView tabView = this.view;
      if (tabView != null)
        tabView.update(); 
    }
  }
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface TabGravity {}
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface TabIndicatorAnimationMode {}
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface TabIndicatorGravity {}
  
  public static class TabLayoutOnPageChangeListener implements ViewPager.OnPageChangeListener {
    private int previousScrollState;
    
    private int scrollState;
    
    private final WeakReference<TabLayout> tabLayoutRef;
    
    public TabLayoutOnPageChangeListener(TabLayout param1TabLayout) {
      this.tabLayoutRef = new WeakReference<TabLayout>(param1TabLayout);
    }
    
    public void onPageScrollStateChanged(int param1Int) {
      this.previousScrollState = this.scrollState;
      this.scrollState = param1Int;
    }
    
    public void onPageScrolled(int param1Int1, float param1Float, int param1Int2) {
      TabLayout tabLayout = this.tabLayoutRef.get();
      if (tabLayout != null) {
        boolean bool1;
        param1Int2 = this.scrollState;
        boolean bool2 = false;
        if (param1Int2 != 2 || this.previousScrollState == 1) {
          bool1 = true;
        } else {
          bool1 = false;
        } 
        if (param1Int2 != 2 || this.previousScrollState != 0)
          bool2 = true; 
        tabLayout.setScrollPosition(param1Int1, param1Float, bool1, bool2);
      } 
    }
    
    public void onPageSelected(int param1Int) {
      TabLayout tabLayout = this.tabLayoutRef.get();
      if (tabLayout != null && tabLayout.getSelectedTabPosition() != param1Int && param1Int < tabLayout.getTabCount()) {
        boolean bool;
        int i = this.scrollState;
        if (i == 0 || (i == 2 && this.previousScrollState == 0)) {
          bool = true;
        } else {
          bool = false;
        } 
        tabLayout.selectTab(tabLayout.getTabAt(param1Int), bool);
      } 
    }
    
    void reset() {
      this.scrollState = 0;
      this.previousScrollState = 0;
    }
  }
  
  public final class TabView extends LinearLayout {
    private View badgeAnchorView;
    
    private BadgeDrawable badgeDrawable;
    
    private Drawable baseBackgroundDrawable;
    
    private ImageView customIconView;
    
    private TextView customTextView;
    
    private View customView;
    
    private int defaultMaxLines = 2;
    
    private ImageView iconView;
    
    private TabLayout.Tab tab;
    
    private TextView textView;
    
    final TabLayout this$0;
    
    public TabView(Context param1Context) {
      super(param1Context);
      updateBackgroundDrawable(param1Context);
      ViewCompat.setPaddingRelative((View)this, TabLayout.this.tabPaddingStart, TabLayout.this.tabPaddingTop, TabLayout.this.tabPaddingEnd, TabLayout.this.tabPaddingBottom);
      setGravity(17);
      setOrientation(TabLayout.this.inlineLabel ^ true);
      setClickable(true);
      ViewCompat.setPointerIcon((View)this, PointerIconCompat.getSystemIcon(getContext(), 1002));
    }
    
    private void addOnLayoutChangeListener(final View view) {
      if (view == null)
        return; 
      view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            final TabLayout.TabView this$1;
            
            final View val$view;
            
            public void onLayoutChange(View param2View, int param2Int1, int param2Int2, int param2Int3, int param2Int4, int param2Int5, int param2Int6, int param2Int7, int param2Int8) {
              if (view.getVisibility() == 0)
                TabLayout.TabView.this.tryUpdateBadgeDrawableBounds(view); 
            }
          });
    }
    
    private float approximateLineWidth(Layout param1Layout, int param1Int, float param1Float) {
      return param1Layout.getLineWidth(param1Int) * param1Float / param1Layout.getPaint().getTextSize();
    }
    
    private void clipViewToPaddingForBadge(boolean param1Boolean) {
      setClipChildren(param1Boolean);
      setClipToPadding(param1Boolean);
      ViewGroup viewGroup = (ViewGroup)getParent();
      if (viewGroup != null) {
        viewGroup.setClipChildren(param1Boolean);
        viewGroup.setClipToPadding(param1Boolean);
      } 
    }
    
    private FrameLayout createPreApi18BadgeAnchorRoot() {
      FrameLayout frameLayout = new FrameLayout(getContext());
      frameLayout.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-2, -2));
      return frameLayout;
    }
    
    private void drawBackground(Canvas param1Canvas) {
      Drawable drawable = this.baseBackgroundDrawable;
      if (drawable != null) {
        drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
        this.baseBackgroundDrawable.draw(param1Canvas);
      } 
    }
    
    private BadgeDrawable getBadge() {
      return this.badgeDrawable;
    }
    
    private FrameLayout getCustomParentForBadge(View param1View) {
      ImageView imageView = this.iconView;
      FrameLayout frameLayout = null;
      if (param1View != imageView && param1View != this.textView)
        return null; 
      if (BadgeUtils.USE_COMPAT_PARENT)
        frameLayout = (FrameLayout)param1View.getParent(); 
      return frameLayout;
    }
    
    private BadgeDrawable getOrCreateBadge() {
      if (this.badgeDrawable == null)
        this.badgeDrawable = BadgeDrawable.create(getContext()); 
      tryUpdateBadgeAnchor();
      BadgeDrawable badgeDrawable = this.badgeDrawable;
      if (badgeDrawable != null)
        return badgeDrawable; 
      throw new IllegalStateException("Unable to create badge");
    }
    
    private boolean hasBadgeDrawable() {
      boolean bool;
      if (this.badgeDrawable != null) {
        bool = true;
      } else {
        bool = false;
      } 
      return bool;
    }
    
    private void inflateAndAddDefaultIconView() {
      TabView tabView;
      if (BadgeUtils.USE_COMPAT_PARENT) {
        FrameLayout frameLayout = createPreApi18BadgeAnchorRoot();
        addView((View)frameLayout, 0);
      } else {
        tabView = this;
      } 
      ImageView imageView = (ImageView)LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_icon, (ViewGroup)tabView, false);
      this.iconView = imageView;
      tabView.addView((View)imageView, 0);
    }
    
    private void inflateAndAddDefaultTextView() {
      TabView tabView;
      if (BadgeUtils.USE_COMPAT_PARENT) {
        FrameLayout frameLayout = createPreApi18BadgeAnchorRoot();
        addView((View)frameLayout);
      } else {
        tabView = this;
      } 
      TextView textView = (TextView)LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_text, (ViewGroup)tabView, false);
      this.textView = textView;
      tabView.addView((View)textView);
    }
    
    private void removeBadge() {
      if (this.badgeAnchorView != null)
        tryRemoveBadgeFromAnchor(); 
      this.badgeDrawable = null;
    }
    
    private void tryAttachBadgeToAnchor(View param1View) {
      if (!hasBadgeDrawable())
        return; 
      if (param1View != null) {
        clipViewToPaddingForBadge(false);
        BadgeUtils.attachBadgeDrawable(this.badgeDrawable, param1View, getCustomParentForBadge(param1View));
        this.badgeAnchorView = param1View;
      } 
    }
    
    private void tryRemoveBadgeFromAnchor() {
      if (!hasBadgeDrawable())
        return; 
      clipViewToPaddingForBadge(true);
      View view = this.badgeAnchorView;
      if (view != null) {
        BadgeUtils.detachBadgeDrawable(this.badgeDrawable, view);
        this.badgeAnchorView = null;
      } 
    }
    
    private void tryUpdateBadgeAnchor() {
      if (!hasBadgeDrawable())
        return; 
      if (this.customView != null) {
        tryRemoveBadgeFromAnchor();
      } else {
        if (this.iconView != null) {
          TabLayout.Tab tab = this.tab;
          if (tab != null && tab.getIcon() != null) {
            View view = this.badgeAnchorView;
            ImageView imageView = this.iconView;
            if (view != imageView) {
              tryRemoveBadgeFromAnchor();
              tryAttachBadgeToAnchor((View)this.iconView);
            } else {
              tryUpdateBadgeDrawableBounds((View)imageView);
            } 
            return;
          } 
        } 
        if (this.textView != null) {
          TabLayout.Tab tab = this.tab;
          if (tab != null && tab.getTabLabelVisibility() == 1) {
            View view = this.badgeAnchorView;
            TextView textView = this.textView;
            if (view != textView) {
              tryRemoveBadgeFromAnchor();
              tryAttachBadgeToAnchor((View)this.textView);
            } else {
              tryUpdateBadgeDrawableBounds((View)textView);
            } 
            return;
          } 
        } 
        tryRemoveBadgeFromAnchor();
      } 
    }
    
    private void tryUpdateBadgeDrawableBounds(View param1View) {
      if (hasBadgeDrawable() && param1View == this.badgeAnchorView)
        BadgeUtils.setBadgeDrawableBounds(this.badgeDrawable, param1View, getCustomParentForBadge(param1View)); 
    }
    
    private void updateBackgroundDrawable(Context param1Context) {
      LayerDrawable layerDrawable;
      int i = TabLayout.this.tabBackgroundResId;
      GradientDrawable gradientDrawable3 = null;
      if (i != 0) {
        Drawable drawable = AppCompatResources.getDrawable(param1Context, TabLayout.this.tabBackgroundResId);
        this.baseBackgroundDrawable = drawable;
        if (drawable != null && drawable.isStateful())
          this.baseBackgroundDrawable.setState(getDrawableState()); 
      } else {
        this.baseBackgroundDrawable = null;
      } 
      GradientDrawable gradientDrawable2 = new GradientDrawable();
      gradientDrawable2.setColor(0);
      GradientDrawable gradientDrawable1 = gradientDrawable2;
      if (TabLayout.this.tabRippleColorStateList != null) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(1.0E-5F);
        gradientDrawable.setColor(-1);
        ColorStateList colorStateList = RippleUtils.convertToRippleDrawableColor(TabLayout.this.tabRippleColorStateList);
        if (Build.VERSION.SDK_INT >= 21) {
          gradientDrawable1 = gradientDrawable2;
          if (TabLayout.this.unboundedRipple)
            gradientDrawable1 = null; 
          if (TabLayout.this.unboundedRipple) {
            gradientDrawable2 = gradientDrawable3;
          } else {
            gradientDrawable2 = gradientDrawable;
          } 
          RippleDrawable rippleDrawable = new RippleDrawable(colorStateList, (Drawable)gradientDrawable1, (Drawable)gradientDrawable2);
        } else {
          Drawable drawable = DrawableCompat.wrap((Drawable)gradientDrawable);
          DrawableCompat.setTintList(drawable, colorStateList);
          layerDrawable = new LayerDrawable(new Drawable[] { (Drawable)gradientDrawable2, drawable });
        } 
      } 
      ViewCompat.setBackground((View)this, (Drawable)layerDrawable);
      TabLayout.this.invalidate();
    }
    
    private void updateTextAndIcon(TextView param1TextView, ImageView param1ImageView) {
      CharSequence charSequence1;
      CharSequence charSequence2;
      Drawable drawable;
      TabLayout.Tab tab2 = this.tab;
      TextView textView = null;
      if (tab2 != null && tab2.getIcon() != null) {
        drawable = DrawableCompat.wrap(this.tab.getIcon()).mutate();
      } else {
        drawable = null;
      } 
      tab2 = this.tab;
      if (tab2 != null) {
        charSequence2 = tab2.getText();
      } else {
        tab2 = null;
      } 
      if (param1ImageView != null)
        if (drawable != null) {
          param1ImageView.setImageDrawable(drawable);
          param1ImageView.setVisibility(0);
          setVisibility(0);
        } else {
          param1ImageView.setVisibility(8);
          param1ImageView.setImageDrawable(null);
        }  
      int i = TextUtils.isEmpty((CharSequence)tab2) ^ true;
      if (param1TextView != null)
        if (i != 0) {
          param1TextView.setText((CharSequence)tab2);
          if (this.tab.labelVisibilityMode == 1) {
            param1TextView.setVisibility(0);
          } else {
            param1TextView.setVisibility(8);
          } 
          setVisibility(0);
        } else {
          param1TextView.setVisibility(8);
          param1TextView.setText(null);
        }  
      if (param1ImageView != null) {
        boolean bool;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)param1ImageView.getLayoutParams();
        if (i != 0 && param1ImageView.getVisibility() == 0) {
          bool = (int)ViewUtils.dpToPx(getContext(), 8);
        } else {
          bool = false;
        } 
        if (TabLayout.this.inlineLabel) {
          if (bool != MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams)) {
            MarginLayoutParamsCompat.setMarginEnd(marginLayoutParams, bool);
            marginLayoutParams.bottomMargin = 0;
            param1ImageView.setLayoutParams((ViewGroup.LayoutParams)marginLayoutParams);
            param1ImageView.requestLayout();
          } 
        } else if (bool != marginLayoutParams.bottomMargin) {
          marginLayoutParams.bottomMargin = bool;
          MarginLayoutParamsCompat.setMarginEnd(marginLayoutParams, 0);
          param1ImageView.setLayoutParams((ViewGroup.LayoutParams)marginLayoutParams);
          param1ImageView.requestLayout();
        } 
      } 
      TabLayout.Tab tab1 = this.tab;
      param1TextView = textView;
      if (tab1 != null)
        charSequence1 = tab1.contentDesc; 
      if (i == 0)
        charSequence2 = charSequence1; 
      TooltipCompat.setTooltipText((View)this, charSequence2);
    }
    
    protected void drawableStateChanged() {
      super.drawableStateChanged();
      int[] arrayOfInt = getDrawableState();
      Drawable drawable = this.baseBackgroundDrawable;
      byte b = 0;
      int i = b;
      if (drawable != null) {
        i = b;
        if (drawable.isStateful())
          i = false | this.baseBackgroundDrawable.setState(arrayOfInt); 
      } 
      if (i != 0) {
        invalidate();
        TabLayout.this.invalidate();
      } 
    }
    
    int getContentHeight() {
      TextView textView = this.textView;
      byte b = 0;
      ImageView imageView = this.iconView;
      View view = this.customView;
      int j = 0;
      int k = 0;
      for (int i = k; b < 3; i = n) {
        (new View[3])[0] = (View)textView;
        (new View[3])[1] = (View)imageView;
        (new View[3])[2] = view;
        View view1 = (new View[3])[b];
        int i1 = j;
        int m = k;
        int n = i;
        if (view1 != null) {
          i1 = j;
          m = k;
          n = i;
          if (view1.getVisibility() == 0) {
            if (i) {
              m = Math.min(k, view1.getTop());
            } else {
              m = view1.getTop();
            } 
            if (i != 0) {
              i = Math.max(j, view1.getBottom());
            } else {
              i = view1.getBottom();
            } 
            n = 1;
            i1 = i;
          } 
        } 
        b++;
        j = i1;
        k = m;
      } 
      return j - k;
    }
    
    int getContentWidth() {
      TextView textView = this.textView;
      byte b = 0;
      ImageView imageView = this.iconView;
      View view = this.customView;
      int j = 0;
      int k = 0;
      for (int i = k; b < 3; i = n) {
        (new View[3])[0] = (View)textView;
        (new View[3])[1] = (View)imageView;
        (new View[3])[2] = view;
        View view1 = (new View[3])[b];
        int i1 = j;
        int m = k;
        int n = i;
        if (view1 != null) {
          i1 = j;
          m = k;
          n = i;
          if (view1.getVisibility() == 0) {
            if (i) {
              m = Math.min(k, view1.getLeft());
            } else {
              m = view1.getLeft();
            } 
            if (i != 0) {
              i = Math.max(j, view1.getRight());
            } else {
              i = view1.getRight();
            } 
            n = 1;
            i1 = i;
          } 
        } 
        b++;
        j = i1;
        k = m;
      } 
      return j - k;
    }
    
    public TabLayout.Tab getTab() {
      return this.tab;
    }
    
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo param1AccessibilityNodeInfo) {
      super.onInitializeAccessibilityNodeInfo(param1AccessibilityNodeInfo);
      BadgeDrawable badgeDrawable = this.badgeDrawable;
      if (badgeDrawable != null && badgeDrawable.isVisible()) {
        CharSequence charSequence = getContentDescription();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(charSequence);
        stringBuilder.append(", ");
        stringBuilder.append(this.badgeDrawable.getContentDescription());
        param1AccessibilityNodeInfo.setContentDescription(stringBuilder.toString());
      } 
      AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = AccessibilityNodeInfoCompat.wrap(param1AccessibilityNodeInfo);
      accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, this.tab.getPosition(), 1, false, isSelected()));
      if (isSelected()) {
        accessibilityNodeInfoCompat.setClickable(false);
        accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
      } 
      accessibilityNodeInfoCompat.setRoleDescription(getResources().getString(R.string.item_view_role_description));
    }
    
    public void onMeasure(int param1Int1, int param1Int2) {
      // Byte code:
      //   0: iload_1
      //   1: invokestatic getSize : (I)I
      //   4: istore #7
      //   6: iload_1
      //   7: invokestatic getMode : (I)I
      //   10: istore #6
      //   12: aload_0
      //   13: getfield this$0 : Lcom/google/android/material/tabs/TabLayout;
      //   16: invokevirtual getTabMaxWidth : ()I
      //   19: istore #8
      //   21: iload_1
      //   22: istore #5
      //   24: iload #8
      //   26: ifle -> 59
      //   29: iload #6
      //   31: ifeq -> 44
      //   34: iload_1
      //   35: istore #5
      //   37: iload #7
      //   39: iload #8
      //   41: if_icmple -> 59
      //   44: aload_0
      //   45: getfield this$0 : Lcom/google/android/material/tabs/TabLayout;
      //   48: getfield tabMaxWidth : I
      //   51: ldc_w -2147483648
      //   54: invokestatic makeMeasureSpec : (II)I
      //   57: istore #5
      //   59: aload_0
      //   60: iload #5
      //   62: iload_2
      //   63: invokespecial onMeasure : (II)V
      //   66: aload_0
      //   67: getfield textView : Landroid/widget/TextView;
      //   70: ifnull -> 321
      //   73: aload_0
      //   74: getfield this$0 : Lcom/google/android/material/tabs/TabLayout;
      //   77: getfield tabTextSize : F
      //   80: fstore #4
      //   82: aload_0
      //   83: getfield defaultMaxLines : I
      //   86: istore #6
      //   88: aload_0
      //   89: getfield iconView : Landroid/widget/ImageView;
      //   92: astore #10
      //   94: iconst_1
      //   95: istore #7
      //   97: aload #10
      //   99: ifnull -> 118
      //   102: aload #10
      //   104: invokevirtual getVisibility : ()I
      //   107: ifne -> 118
      //   110: iconst_1
      //   111: istore_1
      //   112: fload #4
      //   114: fstore_3
      //   115: goto -> 161
      //   118: aload_0
      //   119: getfield textView : Landroid/widget/TextView;
      //   122: astore #10
      //   124: fload #4
      //   126: fstore_3
      //   127: iload #6
      //   129: istore_1
      //   130: aload #10
      //   132: ifnull -> 161
      //   135: fload #4
      //   137: fstore_3
      //   138: iload #6
      //   140: istore_1
      //   141: aload #10
      //   143: invokevirtual getLineCount : ()I
      //   146: iconst_1
      //   147: if_icmple -> 161
      //   150: aload_0
      //   151: getfield this$0 : Lcom/google/android/material/tabs/TabLayout;
      //   154: getfield tabTextMultiLineSize : F
      //   157: fstore_3
      //   158: iload #6
      //   160: istore_1
      //   161: aload_0
      //   162: getfield textView : Landroid/widget/TextView;
      //   165: invokevirtual getTextSize : ()F
      //   168: fstore #4
      //   170: aload_0
      //   171: getfield textView : Landroid/widget/TextView;
      //   174: invokevirtual getLineCount : ()I
      //   177: istore #9
      //   179: aload_0
      //   180: getfield textView : Landroid/widget/TextView;
      //   183: invokestatic getMaxLines : (Landroid/widget/TextView;)I
      //   186: istore #6
      //   188: fload_3
      //   189: fload #4
      //   191: fcmpl
      //   192: istore #8
      //   194: iload #8
      //   196: ifne -> 210
      //   199: iload #6
      //   201: iflt -> 321
      //   204: iload_1
      //   205: iload #6
      //   207: if_icmpeq -> 321
      //   210: iload #7
      //   212: istore #6
      //   214: aload_0
      //   215: getfield this$0 : Lcom/google/android/material/tabs/TabLayout;
      //   218: getfield mode : I
      //   221: iconst_1
      //   222: if_icmpne -> 292
      //   225: iload #7
      //   227: istore #6
      //   229: iload #8
      //   231: ifle -> 292
      //   234: iload #7
      //   236: istore #6
      //   238: iload #9
      //   240: iconst_1
      //   241: if_icmpne -> 292
      //   244: aload_0
      //   245: getfield textView : Landroid/widget/TextView;
      //   248: invokevirtual getLayout : ()Landroid/text/Layout;
      //   251: astore #10
      //   253: aload #10
      //   255: ifnull -> 289
      //   258: iload #7
      //   260: istore #6
      //   262: aload_0
      //   263: aload #10
      //   265: iconst_0
      //   266: fload_3
      //   267: invokespecial approximateLineWidth : (Landroid/text/Layout;IF)F
      //   270: aload_0
      //   271: invokevirtual getMeasuredWidth : ()I
      //   274: aload_0
      //   275: invokevirtual getPaddingLeft : ()I
      //   278: isub
      //   279: aload_0
      //   280: invokevirtual getPaddingRight : ()I
      //   283: isub
      //   284: i2f
      //   285: fcmpl
      //   286: ifle -> 292
      //   289: iconst_0
      //   290: istore #6
      //   292: iload #6
      //   294: ifeq -> 321
      //   297: aload_0
      //   298: getfield textView : Landroid/widget/TextView;
      //   301: iconst_0
      //   302: fload_3
      //   303: invokevirtual setTextSize : (IF)V
      //   306: aload_0
      //   307: getfield textView : Landroid/widget/TextView;
      //   310: iload_1
      //   311: invokevirtual setMaxLines : (I)V
      //   314: aload_0
      //   315: iload #5
      //   317: iload_2
      //   318: invokespecial onMeasure : (II)V
      //   321: return
    }
    
    public boolean performClick() {
      boolean bool2 = super.performClick();
      boolean bool1 = bool2;
      if (this.tab != null) {
        if (!bool2)
          playSoundEffect(0); 
        this.tab.select();
        bool1 = true;
      } 
      return bool1;
    }
    
    void reset() {
      setTab((TabLayout.Tab)null);
      setSelected(false);
    }
    
    public void setSelected(boolean param1Boolean) {
      boolean bool;
      if (isSelected() != param1Boolean) {
        bool = true;
      } else {
        bool = false;
      } 
      super.setSelected(param1Boolean);
      if (bool && param1Boolean && Build.VERSION.SDK_INT < 16)
        sendAccessibilityEvent(4); 
      TextView textView = this.textView;
      if (textView != null)
        textView.setSelected(param1Boolean); 
      ImageView imageView = this.iconView;
      if (imageView != null)
        imageView.setSelected(param1Boolean); 
      View view = this.customView;
      if (view != null)
        view.setSelected(param1Boolean); 
    }
    
    void setTab(TabLayout.Tab param1Tab) {
      if (param1Tab != this.tab) {
        this.tab = param1Tab;
        update();
      } 
    }
    
    final void update() {
      boolean bool;
      View view1;
      TabLayout.Tab tab = this.tab;
      View view2 = null;
      if (tab != null) {
        view1 = tab.getCustomView();
      } else {
        view1 = null;
      } 
      if (view1 != null) {
        ViewParent viewParent = view1.getParent();
        if (viewParent != this) {
          if (viewParent != null)
            ((ViewGroup)viewParent).removeView(view1); 
          addView(view1);
        } 
        this.customView = view1;
        TextView textView2 = this.textView;
        if (textView2 != null)
          textView2.setVisibility(8); 
        ImageView imageView = this.iconView;
        if (imageView != null) {
          imageView.setVisibility(8);
          this.iconView.setImageDrawable(null);
        } 
        TextView textView1 = (TextView)view1.findViewById(16908308);
        this.customTextView = textView1;
        if (textView1 != null)
          this.defaultMaxLines = TextViewCompat.getMaxLines(textView1); 
        this.customIconView = (ImageView)view1.findViewById(16908294);
      } else {
        view1 = this.customView;
        if (view1 != null) {
          removeView(view1);
          this.customView = null;
        } 
        this.customTextView = null;
        this.customIconView = null;
      } 
      if (this.customView == null) {
        Drawable drawable;
        if (this.iconView == null)
          inflateAndAddDefaultIconView(); 
        view1 = view2;
        if (tab != null) {
          view1 = view2;
          if (tab.getIcon() != null)
            drawable = DrawableCompat.wrap(tab.getIcon()).mutate(); 
        } 
        if (drawable != null) {
          DrawableCompat.setTintList(drawable, TabLayout.this.tabIconTint);
          if (TabLayout.this.tabIconTintMode != null)
            DrawableCompat.setTintMode(drawable, TabLayout.this.tabIconTintMode); 
        } 
        if (this.textView == null) {
          inflateAndAddDefaultTextView();
          this.defaultMaxLines = TextViewCompat.getMaxLines(this.textView);
        } 
        TextViewCompat.setTextAppearance(this.textView, TabLayout.this.tabTextAppearance);
        if (TabLayout.this.tabTextColors != null)
          this.textView.setTextColor(TabLayout.this.tabTextColors); 
        updateTextAndIcon(this.textView, this.iconView);
        tryUpdateBadgeAnchor();
        addOnLayoutChangeListener((View)this.iconView);
        addOnLayoutChangeListener((View)this.textView);
      } else {
        TextView textView = this.customTextView;
        if (textView != null || this.customIconView != null)
          updateTextAndIcon(textView, this.customIconView); 
      } 
      if (tab != null && !TextUtils.isEmpty(tab.contentDesc))
        setContentDescription(tab.contentDesc); 
      if (tab != null && tab.isSelected()) {
        bool = true;
      } else {
        bool = false;
      } 
      setSelected(bool);
    }
    
    final void updateOrientation() {
      setOrientation(TabLayout.this.inlineLabel ^ true);
      TextView textView = this.customTextView;
      if (textView != null || this.customIconView != null) {
        updateTextAndIcon(textView, this.customIconView);
        return;
      } 
      updateTextAndIcon(this.textView, this.iconView);
    }
  }
  
  class null implements View.OnLayoutChangeListener {
    final TabLayout.TabView this$1;
    
    final View val$view;
    
    public void onLayoutChange(View param1View, int param1Int1, int param1Int2, int param1Int3, int param1Int4, int param1Int5, int param1Int6, int param1Int7, int param1Int8) {
      if (view.getVisibility() == 0)
        this.this$1.tryUpdateBadgeDrawableBounds(view); 
    }
  }
  
  public static class ViewPagerOnTabSelectedListener implements OnTabSelectedListener {
    private final ViewPager viewPager;
    
    public ViewPagerOnTabSelectedListener(ViewPager param1ViewPager) {
      this.viewPager = param1ViewPager;
    }
    
    public void onTabReselected(TabLayout.Tab param1Tab) {}
    
    public void onTabSelected(TabLayout.Tab param1Tab) {
      this.viewPager.setCurrentItem(param1Tab.getPosition());
    }
    
    public void onTabUnselected(TabLayout.Tab param1Tab) {}
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\tabs\TabLayout.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */