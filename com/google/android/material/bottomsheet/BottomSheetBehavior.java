package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import com.google.android.material.R;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
  private static final int CORNER_ANIMATION_DURATION = 500;
  
  private static final int DEF_STYLE_RES = R.style.Widget_Design_BottomSheet_Modal;
  
  private static final float HIDE_FRICTION = 0.1F;
  
  private static final float HIDE_THRESHOLD = 0.5F;
  
  public static final int PEEK_HEIGHT_AUTO = -1;
  
  public static final int SAVE_ALL = -1;
  
  public static final int SAVE_FIT_TO_CONTENTS = 2;
  
  public static final int SAVE_HIDEABLE = 4;
  
  public static final int SAVE_NONE = 0;
  
  public static final int SAVE_PEEK_HEIGHT = 1;
  
  public static final int SAVE_SKIP_COLLAPSED = 8;
  
  private static final int SIGNIFICANT_VEL_THRESHOLD = 500;
  
  public static final int STATE_COLLAPSED = 4;
  
  public static final int STATE_DRAGGING = 1;
  
  public static final int STATE_EXPANDED = 3;
  
  public static final int STATE_HALF_EXPANDED = 6;
  
  public static final int STATE_HIDDEN = 5;
  
  public static final int STATE_SETTLING = 2;
  
  private static final String TAG = "BottomSheetBehavior";
  
  int activePointerId;
  
  private final ArrayList<BottomSheetCallback> callbacks = new ArrayList<BottomSheetCallback>();
  
  private int childHeight;
  
  int collapsedOffset;
  
  private final ViewDragHelper.Callback dragCallback = new ViewDragHelper.Callback() {
      final BottomSheetBehavior this$0;
      
      private boolean releasedLow(View param1View) {
        boolean bool;
        if (param1View.getTop() > (BottomSheetBehavior.this.parentHeight + BottomSheetBehavior.this.getExpandedOffset()) / 2) {
          bool = true;
        } else {
          bool = false;
        } 
        return bool;
      }
      
      public int clampViewPositionHorizontal(View param1View, int param1Int1, int param1Int2) {
        return param1View.getLeft();
      }
      
      public int clampViewPositionVertical(View param1View, int param1Int1, int param1Int2) {
        int i = BottomSheetBehavior.this.getExpandedOffset();
        if (BottomSheetBehavior.this.hideable) {
          param1Int2 = BottomSheetBehavior.this.parentHeight;
        } else {
          param1Int2 = BottomSheetBehavior.this.collapsedOffset;
        } 
        return MathUtils.clamp(param1Int1, i, param1Int2);
      }
      
      public int getViewVerticalDragRange(View param1View) {
        return BottomSheetBehavior.this.hideable ? BottomSheetBehavior.this.parentHeight : BottomSheetBehavior.this.collapsedOffset;
      }
      
      public void onViewDragStateChanged(int param1Int) {
        if (param1Int == 1 && BottomSheetBehavior.this.draggable)
          BottomSheetBehavior.this.setStateInternal(1); 
      }
      
      public void onViewPositionChanged(View param1View, int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
        BottomSheetBehavior.this.dispatchOnSlide(param1Int2);
      }
      
      public void onViewReleased(View param1View, float param1Float1, float param1Float2) {
        byte b = 4;
        if (param1Float2 < 0.0F) {
          if (BottomSheetBehavior.this.fitToContents) {
            int i = BottomSheetBehavior.this.fitToContentsOffset;
          } else {
            if (param1View.getTop() > BottomSheetBehavior.this.halfExpandedOffset) {
              int i = BottomSheetBehavior.this.halfExpandedOffset;
            } else {
              int i = BottomSheetBehavior.this.expandedOffset;
              b = 3;
            } 
            b = 6;
          } 
        } else {
          int i;
          if (BottomSheetBehavior.this.hideable && BottomSheetBehavior.this.shouldHide(param1View, param1Float2)) {
            if ((Math.abs(param1Float1) < Math.abs(param1Float2) && param1Float2 > 500.0F) || releasedLow(param1View)) {
              i = BottomSheetBehavior.this.parentHeight;
              b = 5;
            } else {
              if (BottomSheetBehavior.this.fitToContents) {
                i = BottomSheetBehavior.this.fitToContentsOffset;
              } else if (Math.abs(param1View.getTop() - BottomSheetBehavior.this.expandedOffset) < Math.abs(param1View.getTop() - BottomSheetBehavior.this.halfExpandedOffset)) {
                i = BottomSheetBehavior.this.expandedOffset;
              } else {
                i = BottomSheetBehavior.this.halfExpandedOffset;
                b = 6;
              } 
              b = 3;
            } 
          } else {
            if (param1Float2 == 0.0F || Math.abs(param1Float1) > Math.abs(param1Float2)) {
              i = param1View.getTop();
              if (BottomSheetBehavior.this.fitToContents) {
                if (Math.abs(i - BottomSheetBehavior.this.fitToContentsOffset) < Math.abs(i - BottomSheetBehavior.this.collapsedOffset)) {
                  i = BottomSheetBehavior.this.fitToContentsOffset;
                } else {
                  i = BottomSheetBehavior.this.collapsedOffset;
                  BottomSheetBehavior.this.startSettlingAnimation(param1View, b, i, true);
                } 
              } else if (i < BottomSheetBehavior.this.halfExpandedOffset) {
                if (i < Math.abs(i - BottomSheetBehavior.this.collapsedOffset)) {
                  i = BottomSheetBehavior.this.expandedOffset;
                } else {
                  i = BottomSheetBehavior.this.halfExpandedOffset;
                  b = 6;
                } 
              } else {
                if (Math.abs(i - BottomSheetBehavior.this.halfExpandedOffset) < Math.abs(i - BottomSheetBehavior.this.collapsedOffset)) {
                  i = BottomSheetBehavior.this.halfExpandedOffset;
                } else {
                  i = BottomSheetBehavior.this.collapsedOffset;
                  BottomSheetBehavior.this.startSettlingAnimation(param1View, b, i, true);
                } 
                b = 6;
              } 
            } else {
              if (BottomSheetBehavior.this.fitToContents) {
                i = BottomSheetBehavior.this.collapsedOffset;
              } else {
                i = param1View.getTop();
                if (Math.abs(i - BottomSheetBehavior.this.halfExpandedOffset) < Math.abs(i - BottomSheetBehavior.this.collapsedOffset)) {
                  i = BottomSheetBehavior.this.halfExpandedOffset;
                } else {
                  i = BottomSheetBehavior.this.collapsedOffset;
                  BottomSheetBehavior.this.startSettlingAnimation(param1View, b, i, true);
                } 
                b = 6;
              } 
              BottomSheetBehavior.this.startSettlingAnimation(param1View, b, i, true);
            } 
            b = 3;
          } 
          BottomSheetBehavior.this.startSettlingAnimation(param1View, b, i, true);
        } 
        b = 3;
      }
      
      public boolean tryCaptureView(View param1View, int param1Int) {
        int i = BottomSheetBehavior.this.state;
        boolean bool = true;
        if (i == 1)
          return false; 
        if (BottomSheetBehavior.this.touchingScrollingChild)
          return false; 
        if (BottomSheetBehavior.this.state == 3 && BottomSheetBehavior.this.activePointerId == param1Int) {
          View view;
          if (BottomSheetBehavior.this.nestedScrollingChildRef != null) {
            view = BottomSheetBehavior.this.nestedScrollingChildRef.get();
          } else {
            view = null;
          } 
          if (view != null && view.canScrollVertically(-1))
            return false; 
        } 
        if (BottomSheetBehavior.this.viewRef == null || BottomSheetBehavior.this.viewRef.get() != param1View)
          bool = false; 
        return bool;
      }
    };
  
  private boolean draggable = true;
  
  float elevation = -1.0F;
  
  private int expandHalfwayActionId = -1;
  
  int expandedOffset;
  
  private boolean fitToContents = true;
  
  int fitToContentsOffset;
  
  private int gestureInsetBottom;
  
  private boolean gestureInsetBottomIgnored;
  
  int halfExpandedOffset;
  
  float halfExpandedRatio = 0.5F;
  
  boolean hideable;
  
  private boolean ignoreEvents;
  
  private Map<View, Integer> importantForAccessibilityMap;
  
  private int initialY;
  
  private ValueAnimator interpolatorAnimator;
  
  private boolean isShapeExpanded;
  
  private int lastNestedScrollDy;
  
  private MaterialShapeDrawable materialShapeDrawable;
  
  private float maximumVelocity;
  
  private boolean nestedScrolled;
  
  WeakReference<View> nestedScrollingChildRef;
  
  int parentHeight;
  
  int parentWidth;
  
  private int peekHeight;
  
  private boolean peekHeightAuto;
  
  private int peekHeightGestureInsetBuffer;
  
  private int peekHeightMin;
  
  private int saveFlags = 0;
  
  private SettleRunnable settleRunnable = null;
  
  private ShapeAppearanceModel shapeAppearanceModelDefault;
  
  private boolean shapeThemingEnabled;
  
  private boolean skipCollapsed;
  
  int state = 4;
  
  boolean touchingScrollingChild;
  
  private boolean updateImportantForAccessibilityOnSiblings = false;
  
  private VelocityTracker velocityTracker;
  
  ViewDragHelper viewDragHelper;
  
  WeakReference<V> viewRef;
  
  public BottomSheetBehavior() {}
  
  public BottomSheetBehavior(Context paramContext, AttributeSet paramAttributeSet) {
    super(paramContext, paramAttributeSet);
    this.peekHeightGestureInsetBuffer = paramContext.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
    TypedArray typedArray = paramContext.obtainStyledAttributes(paramAttributeSet, R.styleable.BottomSheetBehavior_Layout);
    this.shapeThemingEnabled = typedArray.hasValue(R.styleable.BottomSheetBehavior_Layout_shapeAppearance);
    boolean bool = typedArray.hasValue(R.styleable.BottomSheetBehavior_Layout_backgroundTint);
    if (bool) {
      createMaterialShapeDrawable(paramContext, paramAttributeSet, bool, MaterialResources.getColorStateList(paramContext, typedArray, R.styleable.BottomSheetBehavior_Layout_backgroundTint));
    } else {
      createMaterialShapeDrawable(paramContext, paramAttributeSet, bool);
    } 
    createShapeValueAnimator();
    if (Build.VERSION.SDK_INT >= 21)
      this.elevation = typedArray.getDimension(R.styleable.BottomSheetBehavior_Layout_android_elevation, -1.0F); 
    TypedValue typedValue = typedArray.peekValue(R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight);
    if (typedValue != null && typedValue.data == -1) {
      setPeekHeight(typedValue.data);
    } else {
      setPeekHeight(typedArray.getDimensionPixelSize(R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
    } 
    setHideable(typedArray.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
    setGestureInsetBottomIgnored(typedArray.getBoolean(R.styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
    setFitToContents(typedArray.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
    setSkipCollapsed(typedArray.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
    setDraggable(typedArray.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
    setSaveFlags(typedArray.getInt(R.styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
    setHalfExpandedRatio(typedArray.getFloat(R.styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5F));
    typedValue = typedArray.peekValue(R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset);
    if (typedValue != null && typedValue.type == 16) {
      setExpandedOffset(typedValue.data);
    } else {
      setExpandedOffset(typedArray.getDimensionPixelOffset(R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset, 0));
    } 
    typedArray.recycle();
    this.maximumVelocity = ViewConfiguration.get(paramContext).getScaledMaximumFlingVelocity();
  }
  
  private int addAccessibilityActionForState(V paramV, int paramInt1, int paramInt2) {
    return ViewCompat.addAccessibilityAction((View)paramV, paramV.getResources().getString(paramInt1), createAccessibilityViewCommandForState(paramInt2));
  }
  
  private void calculateCollapsedOffset() {
    int i = calculatePeekHeight();
    if (this.fitToContents) {
      this.collapsedOffset = Math.max(this.parentHeight - i, this.fitToContentsOffset);
    } else {
      this.collapsedOffset = this.parentHeight - i;
    } 
  }
  
  private void calculateHalfExpandedOffset() {
    this.halfExpandedOffset = (int)(this.parentHeight * (1.0F - this.halfExpandedRatio));
  }
  
  private int calculatePeekHeight() {
    if (this.peekHeightAuto)
      return Math.min(Math.max(this.peekHeightMin, this.parentHeight - this.parentWidth * 9 / 16), this.childHeight); 
    if (!this.gestureInsetBottomIgnored) {
      int i = this.gestureInsetBottom;
      if (i > 0)
        return Math.max(this.peekHeight, i + this.peekHeightGestureInsetBuffer); 
    } 
    return this.peekHeight;
  }
  
  private AccessibilityViewCommand createAccessibilityViewCommandForState(final int state) {
    return new AccessibilityViewCommand() {
        final BottomSheetBehavior this$0;
        
        final int val$state;
        
        public boolean perform(View param1View, AccessibilityViewCommand.CommandArguments param1CommandArguments) {
          BottomSheetBehavior.this.setState(state);
          return true;
        }
      };
  }
  
  private void createMaterialShapeDrawable(Context paramContext, AttributeSet paramAttributeSet, boolean paramBoolean) {
    createMaterialShapeDrawable(paramContext, paramAttributeSet, paramBoolean, null);
  }
  
  private void createMaterialShapeDrawable(Context paramContext, AttributeSet paramAttributeSet, boolean paramBoolean, ColorStateList paramColorStateList) {
    if (this.shapeThemingEnabled) {
      this.shapeAppearanceModelDefault = ShapeAppearanceModel.builder(paramContext, paramAttributeSet, R.attr.bottomSheetStyle, DEF_STYLE_RES).build();
      MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.shapeAppearanceModelDefault);
      this.materialShapeDrawable = materialShapeDrawable;
      materialShapeDrawable.initializeElevationOverlay(paramContext);
      if (paramBoolean && paramColorStateList != null) {
        this.materialShapeDrawable.setFillColor(paramColorStateList);
      } else {
        TypedValue typedValue = new TypedValue();
        paramContext.getTheme().resolveAttribute(16842801, typedValue, true);
        this.materialShapeDrawable.setTint(typedValue.data);
      } 
    } 
  }
  
  private void createShapeValueAnimator() {
    ValueAnimator valueAnimator = ValueAnimator.ofFloat(new float[] { 0.0F, 1.0F });
    this.interpolatorAnimator = valueAnimator;
    valueAnimator.setDuration(500L);
    this.interpolatorAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
          final BottomSheetBehavior this$0;
          
          public void onAnimationUpdate(ValueAnimator param1ValueAnimator) {
            float f = ((Float)param1ValueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.materialShapeDrawable != null)
              BottomSheetBehavior.this.materialShapeDrawable.setInterpolation(f); 
          }
        });
  }
  
  public static <V extends View> BottomSheetBehavior<V> from(V paramV) {
    ViewGroup.LayoutParams layoutParams = paramV.getLayoutParams();
    if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
      CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams)layoutParams).getBehavior();
      if (behavior instanceof BottomSheetBehavior)
        return (BottomSheetBehavior<V>)behavior; 
      throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    } 
    throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
  }
  
  private float getYVelocity() {
    VelocityTracker velocityTracker = this.velocityTracker;
    if (velocityTracker == null)
      return 0.0F; 
    velocityTracker.computeCurrentVelocity(1000, this.maximumVelocity);
    return this.velocityTracker.getYVelocity(this.activePointerId);
  }
  
  private void replaceAccessibilityActionForState(V paramV, AccessibilityNodeInfoCompat.AccessibilityActionCompat paramAccessibilityActionCompat, int paramInt) {
    ViewCompat.replaceAccessibilityAction((View)paramV, paramAccessibilityActionCompat, null, createAccessibilityViewCommandForState(paramInt));
  }
  
  private void reset() {
    this.activePointerId = -1;
    VelocityTracker velocityTracker = this.velocityTracker;
    if (velocityTracker != null) {
      velocityTracker.recycle();
      this.velocityTracker = null;
    } 
  }
  
  private void restoreOptionalState(SavedState paramSavedState) {
    int i = this.saveFlags;
    if (i == 0)
      return; 
    if (i == -1 || (i & 0x1) == 1)
      this.peekHeight = paramSavedState.peekHeight; 
    i = this.saveFlags;
    if (i == -1 || (i & 0x2) == 2)
      this.fitToContents = paramSavedState.fitToContents; 
    i = this.saveFlags;
    if (i == -1 || (i & 0x4) == 4)
      this.hideable = paramSavedState.hideable; 
    i = this.saveFlags;
    if (i == -1 || (i & 0x8) == 8)
      this.skipCollapsed = paramSavedState.skipCollapsed; 
  }
  
  private void setSystemGestureInsets(View paramView) {
    if (Build.VERSION.SDK_INT >= 29 && !isGestureInsetBottomIgnored() && !this.peekHeightAuto)
      ViewUtils.doOnApplyWindowInsets(paramView, new ViewUtils.OnApplyWindowInsetsListener() {
            final BottomSheetBehavior this$0;
            
            public WindowInsetsCompat onApplyWindowInsets(View param1View, WindowInsetsCompat param1WindowInsetsCompat, ViewUtils.RelativePadding param1RelativePadding) {
              BottomSheetBehavior.access$102(BottomSheetBehavior.this, (param1WindowInsetsCompat.getMandatorySystemGestureInsets()).bottom);
              BottomSheetBehavior.this.updatePeekHeight(false);
              return param1WindowInsetsCompat;
            }
          }); 
  }
  
  private void settleToStatePendingLayout(final int finalState) {
    final View child = (View)this.viewRef.get();
    if (view == null)
      return; 
    ViewParent viewParent = view.getParent();
    if (viewParent != null && viewParent.isLayoutRequested() && ViewCompat.isAttachedToWindow(view)) {
      view.post(new Runnable() {
            final BottomSheetBehavior this$0;
            
            final View val$child;
            
            final int val$finalState;
            
            public void run() {
              BottomSheetBehavior.this.settleToState(child, finalState);
            }
          });
    } else {
      settleToState(view, finalState);
    } 
  }
  
  private void updateAccessibilityActions() {
    WeakReference<V> weakReference = this.viewRef;
    if (weakReference == null)
      return; 
    View view = (View)weakReference.get();
    if (view == null)
      return; 
    ViewCompat.removeAccessibilityAction(view, 524288);
    ViewCompat.removeAccessibilityAction(view, 262144);
    ViewCompat.removeAccessibilityAction(view, 1048576);
    int i = this.expandHalfwayActionId;
    if (i != -1)
      ViewCompat.removeAccessibilityAction(view, i); 
    int j = this.state;
    i = 6;
    if (j != 6)
      this.expandHalfwayActionId = addAccessibilityActionForState((V)view, R.string.bottomsheet_action_expand_halfway, 6); 
    if (this.hideable && this.state != 5)
      replaceAccessibilityActionForState((V)view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS, 5); 
    j = this.state;
    if (j != 3) {
      if (j != 4) {
        if (j == 6) {
          replaceAccessibilityActionForState((V)view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE, 4);
          replaceAccessibilityActionForState((V)view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, 3);
        } 
      } else {
        if (this.fitToContents)
          i = 3; 
        replaceAccessibilityActionForState((V)view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, i);
      } 
    } else {
      if (this.fitToContents)
        i = 4; 
      replaceAccessibilityActionForState((V)view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE, i);
    } 
  }
  
  private void updateDrawableForTargetState(int paramInt) {
    boolean bool;
    if (paramInt == 2)
      return; 
    if (paramInt == 3) {
      bool = true;
    } else {
      bool = false;
    } 
    if (this.isShapeExpanded != bool) {
      this.isShapeExpanded = bool;
      if (this.materialShapeDrawable != null) {
        ValueAnimator valueAnimator = this.interpolatorAnimator;
        if (valueAnimator != null)
          if (valueAnimator.isRunning()) {
            this.interpolatorAnimator.reverse();
          } else {
            float f;
            if (bool) {
              f = 0.0F;
            } else {
              f = 1.0F;
            } 
            this.interpolatorAnimator.setFloatValues(new float[] { 1.0F - f, f });
            this.interpolatorAnimator.start();
          }  
      } 
    } 
  }
  
  private void updateImportantForAccessibility(boolean paramBoolean) {
    WeakReference<V> weakReference = this.viewRef;
    if (weakReference == null)
      return; 
    ViewParent viewParent = ((View)weakReference.get()).getParent();
    if (!(viewParent instanceof CoordinatorLayout))
      return; 
    CoordinatorLayout coordinatorLayout = (CoordinatorLayout)viewParent;
    int i = coordinatorLayout.getChildCount();
    if (Build.VERSION.SDK_INT >= 16 && paramBoolean)
      if (this.importantForAccessibilityMap == null) {
        this.importantForAccessibilityMap = new HashMap<View, Integer>(i);
      } else {
        return;
      }  
    for (byte b = 0; b < i; b++) {
      View view = coordinatorLayout.getChildAt(b);
      if (view != this.viewRef.get())
        if (paramBoolean) {
          if (Build.VERSION.SDK_INT >= 16)
            this.importantForAccessibilityMap.put(view, Integer.valueOf(view.getImportantForAccessibility())); 
          if (this.updateImportantForAccessibilityOnSiblings)
            ViewCompat.setImportantForAccessibility(view, 4); 
        } else if (this.updateImportantForAccessibilityOnSiblings) {
          Map<View, Integer> map = this.importantForAccessibilityMap;
          if (map != null && map.containsKey(view))
            ViewCompat.setImportantForAccessibility(view, ((Integer)this.importantForAccessibilityMap.get(view)).intValue()); 
        }  
    } 
    if (!paramBoolean) {
      this.importantForAccessibilityMap = null;
    } else if (this.updateImportantForAccessibilityOnSiblings) {
      ((View)this.viewRef.get()).sendAccessibilityEvent(8);
    } 
  }
  
  private void updatePeekHeight(boolean paramBoolean) {
    if (this.viewRef != null) {
      calculateCollapsedOffset();
      if (this.state == 4) {
        View view = (View)this.viewRef.get();
        if (view != null)
          if (paramBoolean) {
            settleToStatePendingLayout(this.state);
          } else {
            view.requestLayout();
          }  
      } 
    } 
  }
  
  public void addBottomSheetCallback(BottomSheetCallback paramBottomSheetCallback) {
    if (!this.callbacks.contains(paramBottomSheetCallback))
      this.callbacks.add(paramBottomSheetCallback); 
  }
  
  public void disableShapeAnimations() {
    this.interpolatorAnimator = null;
  }
  
  void dispatchOnSlide(int paramInt) {
    View view = (View)this.viewRef.get();
    if (view != null && !this.callbacks.isEmpty()) {
      float f1;
      float f2;
      int i = this.collapsedOffset;
      if (paramInt > i || i == getExpandedOffset()) {
        i = this.collapsedOffset;
        f1 = (i - paramInt);
        f2 = (this.parentHeight - i);
      } else {
        i = this.collapsedOffset;
        f1 = (i - paramInt);
        f2 = (i - getExpandedOffset());
      } 
      f1 /= f2;
      for (paramInt = 0; paramInt < this.callbacks.size(); paramInt++)
        ((BottomSheetCallback)this.callbacks.get(paramInt)).onSlide(view, f1); 
    } 
  }
  
  View findScrollingChild(View paramView) {
    if (ViewCompat.isNestedScrollingEnabled(paramView))
      return paramView; 
    if (paramView instanceof ViewGroup) {
      ViewGroup viewGroup = (ViewGroup)paramView;
      byte b = 0;
      int i = viewGroup.getChildCount();
      while (b < i) {
        View view = findScrollingChild(viewGroup.getChildAt(b));
        if (view != null)
          return view; 
        b++;
      } 
    } 
    return null;
  }
  
  public int getExpandedOffset() {
    int i;
    if (this.fitToContents) {
      i = this.fitToContentsOffset;
    } else {
      i = this.expandedOffset;
    } 
    return i;
  }
  
  public float getHalfExpandedRatio() {
    return this.halfExpandedRatio;
  }
  
  public int getPeekHeight() {
    int i;
    if (this.peekHeightAuto) {
      i = -1;
    } else {
      i = this.peekHeight;
    } 
    return i;
  }
  
  int getPeekHeightMin() {
    return this.peekHeightMin;
  }
  
  public int getSaveFlags() {
    return this.saveFlags;
  }
  
  public boolean getSkipCollapsed() {
    return this.skipCollapsed;
  }
  
  public int getState() {
    return this.state;
  }
  
  public boolean isDraggable() {
    return this.draggable;
  }
  
  public boolean isFitToContents() {
    return this.fitToContents;
  }
  
  public boolean isGestureInsetBottomIgnored() {
    return this.gestureInsetBottomIgnored;
  }
  
  public boolean isHideable() {
    return this.hideable;
  }
  
  public void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams paramLayoutParams) {
    super.onAttachedToLayoutParams(paramLayoutParams);
    this.viewRef = null;
    this.viewDragHelper = null;
  }
  
  public void onDetachedFromLayoutParams() {
    super.onDetachedFromLayoutParams();
    this.viewRef = null;
    this.viewDragHelper = null;
  }
  
  public boolean onInterceptTouchEvent(CoordinatorLayout paramCoordinatorLayout, V paramV, MotionEvent paramMotionEvent) {
    View view;
    boolean bool = paramV.isShown();
    boolean bool1 = false;
    if (!bool || !this.draggable) {
      this.ignoreEvents = true;
      return false;
    } 
    int i = paramMotionEvent.getActionMasked();
    if (i == 0)
      reset(); 
    if (this.velocityTracker == null)
      this.velocityTracker = VelocityTracker.obtain(); 
    this.velocityTracker.addMovement(paramMotionEvent);
    V v = null;
    if (i != 0) {
      if (i == 1 || i == 3) {
        this.touchingScrollingChild = false;
        this.activePointerId = -1;
        if (this.ignoreEvents) {
          this.ignoreEvents = false;
          return false;
        } 
      } 
    } else {
      int j = (int)paramMotionEvent.getX();
      this.initialY = (int)paramMotionEvent.getY();
      if (this.state != 2) {
        WeakReference<View> weakReference1 = this.nestedScrollingChildRef;
        if (weakReference1 != null) {
          View view1 = weakReference1.get();
        } else {
          weakReference1 = null;
        } 
        if (weakReference1 != null && paramCoordinatorLayout.isPointInChildBounds((View)weakReference1, j, this.initialY)) {
          this.activePointerId = paramMotionEvent.getPointerId(paramMotionEvent.getActionIndex());
          this.touchingScrollingChild = true;
        } 
      } 
      if (this.activePointerId == -1 && !paramCoordinatorLayout.isPointInChildBounds((View)paramV, j, this.initialY)) {
        bool = true;
      } else {
        bool = false;
      } 
      this.ignoreEvents = bool;
    } 
    if (!this.ignoreEvents) {
      ViewDragHelper viewDragHelper = this.viewDragHelper;
      if (viewDragHelper != null && viewDragHelper.shouldInterceptTouchEvent(paramMotionEvent))
        return true; 
    } 
    WeakReference<View> weakReference = this.nestedScrollingChildRef;
    paramV = v;
    if (weakReference != null)
      view = weakReference.get(); 
    bool = bool1;
    if (i == 2) {
      bool = bool1;
      if (view != null) {
        bool = bool1;
        if (!this.ignoreEvents) {
          bool = bool1;
          if (this.state != 1) {
            bool = bool1;
            if (!paramCoordinatorLayout.isPointInChildBounds(view, (int)paramMotionEvent.getX(), (int)paramMotionEvent.getY())) {
              bool = bool1;
              if (this.viewDragHelper != null) {
                bool = bool1;
                if (Math.abs(this.initialY - paramMotionEvent.getY()) > this.viewDragHelper.getTouchSlop())
                  bool = true; 
              } 
            } 
          } 
        } 
      } 
    } 
    return bool;
  }
  
  public boolean onLayoutChild(CoordinatorLayout paramCoordinatorLayout, V paramV, int paramInt) {
    if (ViewCompat.getFitsSystemWindows((View)paramCoordinatorLayout) && !ViewCompat.getFitsSystemWindows((View)paramV))
      paramV.setFitsSystemWindows(true); 
    if (this.viewRef == null) {
      this.peekHeightMin = paramCoordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
      setSystemGestureInsets((View)paramV);
      this.viewRef = new WeakReference<V>(paramV);
      if (this.shapeThemingEnabled) {
        MaterialShapeDrawable materialShapeDrawable1 = this.materialShapeDrawable;
        if (materialShapeDrawable1 != null)
          ViewCompat.setBackground((View)paramV, (Drawable)materialShapeDrawable1); 
      } 
      MaterialShapeDrawable materialShapeDrawable = this.materialShapeDrawable;
      if (materialShapeDrawable != null) {
        boolean bool;
        float f2 = this.elevation;
        float f1 = f2;
        if (f2 == -1.0F)
          f1 = ViewCompat.getElevation((View)paramV); 
        materialShapeDrawable.setElevation(f1);
        if (this.state == 3) {
          bool = true;
        } else {
          bool = false;
        } 
        this.isShapeExpanded = bool;
        materialShapeDrawable = this.materialShapeDrawable;
        if (bool) {
          f1 = 0.0F;
        } else {
          f1 = 1.0F;
        } 
        materialShapeDrawable.setInterpolation(f1);
      } 
      updateAccessibilityActions();
      if (ViewCompat.getImportantForAccessibility((View)paramV) == 0)
        ViewCompat.setImportantForAccessibility((View)paramV, 1); 
    } 
    if (this.viewDragHelper == null)
      this.viewDragHelper = ViewDragHelper.create((ViewGroup)paramCoordinatorLayout, this.dragCallback); 
    int i = paramV.getTop();
    paramCoordinatorLayout.onLayoutChild((View)paramV, paramInt);
    this.parentWidth = paramCoordinatorLayout.getWidth();
    this.parentHeight = paramCoordinatorLayout.getHeight();
    paramInt = paramV.getHeight();
    this.childHeight = paramInt;
    this.fitToContentsOffset = Math.max(0, this.parentHeight - paramInt);
    calculateHalfExpandedOffset();
    calculateCollapsedOffset();
    paramInt = this.state;
    if (paramInt == 3) {
      ViewCompat.offsetTopAndBottom((View)paramV, getExpandedOffset());
    } else if (paramInt == 6) {
      ViewCompat.offsetTopAndBottom((View)paramV, this.halfExpandedOffset);
    } else if (this.hideable && paramInt == 5) {
      ViewCompat.offsetTopAndBottom((View)paramV, this.parentHeight);
    } else if (paramInt == 4) {
      ViewCompat.offsetTopAndBottom((View)paramV, this.collapsedOffset);
    } else if (paramInt == 1 || paramInt == 2) {
      ViewCompat.offsetTopAndBottom((View)paramV, i - paramV.getTop());
    } 
    this.nestedScrollingChildRef = new WeakReference<View>(findScrollingChild((View)paramV));
    return true;
  }
  
  public boolean onNestedPreFling(CoordinatorLayout paramCoordinatorLayout, V paramV, View paramView, float paramFloat1, float paramFloat2) {
    WeakReference<View> weakReference = this.nestedScrollingChildRef;
    boolean bool = false;
    null = bool;
    if (weakReference != null) {
      null = bool;
      if (paramView == weakReference.get()) {
        if (this.state == 3) {
          null = bool;
          return super.onNestedPreFling(paramCoordinatorLayout, (View)paramV, paramView, paramFloat1, paramFloat2) ? true : null;
        } 
      } else {
        return null;
      } 
    } else {
      return null;
    } 
    return true;
  }
  
  public void onNestedPreScroll(CoordinatorLayout paramCoordinatorLayout, V paramV, View paramView, int paramInt1, int paramInt2, int[] paramArrayOfint, int paramInt3) {
    if (paramInt3 == 1)
      return; 
    WeakReference<View> weakReference = this.nestedScrollingChildRef;
    if (weakReference != null) {
      View view = weakReference.get();
    } else {
      weakReference = null;
    } 
    if (paramView != weakReference)
      return; 
    int i = paramV.getTop();
    paramInt1 = i - paramInt2;
    if (paramInt2 > 0) {
      if (paramInt1 < getExpandedOffset()) {
        paramArrayOfint[1] = i - getExpandedOffset();
        ViewCompat.offsetTopAndBottom((View)paramV, -paramArrayOfint[1]);
        setStateInternal(3);
      } else {
        if (!this.draggable)
          return; 
        paramArrayOfint[1] = paramInt2;
        ViewCompat.offsetTopAndBottom((View)paramV, -paramInt2);
        setStateInternal(1);
      } 
    } else if (paramInt2 < 0 && !paramView.canScrollVertically(-1)) {
      paramInt3 = this.collapsedOffset;
      if (paramInt1 <= paramInt3 || this.hideable) {
        if (!this.draggable)
          return; 
        paramArrayOfint[1] = paramInt2;
        ViewCompat.offsetTopAndBottom((View)paramV, -paramInt2);
        setStateInternal(1);
      } else {
        paramArrayOfint[1] = i - paramInt3;
        ViewCompat.offsetTopAndBottom((View)paramV, -paramArrayOfint[1]);
        setStateInternal(4);
      } 
    } 
    dispatchOnSlide(paramV.getTop());
    this.lastNestedScrollDy = paramInt2;
    this.nestedScrolled = true;
  }
  
  public void onNestedScroll(CoordinatorLayout paramCoordinatorLayout, V paramV, View paramView, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int[] paramArrayOfint) {}
  
  public void onRestoreInstanceState(CoordinatorLayout paramCoordinatorLayout, V paramV, Parcelable paramParcelable) {
    SavedState savedState = (SavedState)paramParcelable;
    super.onRestoreInstanceState(paramCoordinatorLayout, (View)paramV, savedState.getSuperState());
    restoreOptionalState(savedState);
    if (savedState.state == 1 || savedState.state == 2) {
      this.state = 4;
      return;
    } 
    this.state = savedState.state;
  }
  
  public Parcelable onSaveInstanceState(CoordinatorLayout paramCoordinatorLayout, V paramV) {
    return (Parcelable)new SavedState(super.onSaveInstanceState(paramCoordinatorLayout, (View)paramV), this);
  }
  
  public boolean onStartNestedScroll(CoordinatorLayout paramCoordinatorLayout, V paramV, View paramView1, View paramView2, int paramInt1, int paramInt2) {
    boolean bool = false;
    this.lastNestedScrollDy = 0;
    this.nestedScrolled = false;
    if ((paramInt1 & 0x2) != 0)
      bool = true; 
    return bool;
  }
  
  public void onStopNestedScroll(CoordinatorLayout paramCoordinatorLayout, V paramV, View paramView, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: invokevirtual getTop : ()I
    //   4: istore #4
    //   6: aload_0
    //   7: invokevirtual getExpandedOffset : ()I
    //   10: istore #6
    //   12: iconst_3
    //   13: istore #5
    //   15: iload #4
    //   17: iload #6
    //   19: if_icmpne -> 28
    //   22: aload_0
    //   23: iconst_3
    //   24: invokevirtual setStateInternal : (I)V
    //   27: return
    //   28: aload_0
    //   29: getfield nestedScrollingChildRef : Ljava/lang/ref/WeakReference;
    //   32: astore_1
    //   33: aload_1
    //   34: ifnull -> 371
    //   37: aload_3
    //   38: aload_1
    //   39: invokevirtual get : ()Ljava/lang/Object;
    //   42: if_acmpne -> 371
    //   45: aload_0
    //   46: getfield nestedScrolled : Z
    //   49: ifne -> 55
    //   52: goto -> 371
    //   55: aload_0
    //   56: getfield lastNestedScrollDy : I
    //   59: ifle -> 109
    //   62: aload_0
    //   63: getfield fitToContents : Z
    //   66: ifeq -> 78
    //   69: aload_0
    //   70: getfield fitToContentsOffset : I
    //   73: istore #4
    //   75: goto -> 356
    //   78: aload_2
    //   79: invokevirtual getTop : ()I
    //   82: istore #6
    //   84: aload_0
    //   85: getfield halfExpandedOffset : I
    //   88: istore #4
    //   90: iload #6
    //   92: iload #4
    //   94: if_icmple -> 100
    //   97: goto -> 340
    //   100: aload_0
    //   101: getfield expandedOffset : I
    //   104: istore #4
    //   106: goto -> 356
    //   109: aload_0
    //   110: getfield hideable : Z
    //   113: ifeq -> 140
    //   116: aload_0
    //   117: aload_2
    //   118: aload_0
    //   119: invokespecial getYVelocity : ()F
    //   122: invokevirtual shouldHide : (Landroid/view/View;F)Z
    //   125: ifeq -> 140
    //   128: aload_0
    //   129: getfield parentHeight : I
    //   132: istore #4
    //   134: iconst_5
    //   135: istore #5
    //   137: goto -> 356
    //   140: aload_0
    //   141: getfield lastNestedScrollDy : I
    //   144: ifne -> 286
    //   147: aload_2
    //   148: invokevirtual getTop : ()I
    //   151: istore #6
    //   153: aload_0
    //   154: getfield fitToContents : Z
    //   157: ifeq -> 201
    //   160: iload #6
    //   162: aload_0
    //   163: getfield fitToContentsOffset : I
    //   166: isub
    //   167: invokestatic abs : (I)I
    //   170: iload #6
    //   172: aload_0
    //   173: getfield collapsedOffset : I
    //   176: isub
    //   177: invokestatic abs : (I)I
    //   180: if_icmpge -> 192
    //   183: aload_0
    //   184: getfield fitToContentsOffset : I
    //   187: istore #4
    //   189: goto -> 356
    //   192: aload_0
    //   193: getfield collapsedOffset : I
    //   196: istore #4
    //   198: goto -> 299
    //   201: aload_0
    //   202: getfield halfExpandedOffset : I
    //   205: istore #4
    //   207: iload #6
    //   209: iload #4
    //   211: if_icmpge -> 247
    //   214: iload #6
    //   216: iload #6
    //   218: aload_0
    //   219: getfield collapsedOffset : I
    //   222: isub
    //   223: invokestatic abs : (I)I
    //   226: if_icmpge -> 238
    //   229: aload_0
    //   230: getfield expandedOffset : I
    //   233: istore #4
    //   235: goto -> 356
    //   238: aload_0
    //   239: getfield halfExpandedOffset : I
    //   242: istore #4
    //   244: goto -> 340
    //   247: iload #6
    //   249: iload #4
    //   251: isub
    //   252: invokestatic abs : (I)I
    //   255: iload #6
    //   257: aload_0
    //   258: getfield collapsedOffset : I
    //   261: isub
    //   262: invokestatic abs : (I)I
    //   265: if_icmpge -> 277
    //   268: aload_0
    //   269: getfield halfExpandedOffset : I
    //   272: istore #4
    //   274: goto -> 340
    //   277: aload_0
    //   278: getfield collapsedOffset : I
    //   281: istore #4
    //   283: goto -> 299
    //   286: aload_0
    //   287: getfield fitToContents : Z
    //   290: ifeq -> 305
    //   293: aload_0
    //   294: getfield collapsedOffset : I
    //   297: istore #4
    //   299: iconst_4
    //   300: istore #5
    //   302: goto -> 356
    //   305: aload_2
    //   306: invokevirtual getTop : ()I
    //   309: istore #4
    //   311: iload #4
    //   313: aload_0
    //   314: getfield halfExpandedOffset : I
    //   317: isub
    //   318: invokestatic abs : (I)I
    //   321: iload #4
    //   323: aload_0
    //   324: getfield collapsedOffset : I
    //   327: isub
    //   328: invokestatic abs : (I)I
    //   331: if_icmpge -> 347
    //   334: aload_0
    //   335: getfield halfExpandedOffset : I
    //   338: istore #4
    //   340: bipush #6
    //   342: istore #5
    //   344: goto -> 356
    //   347: aload_0
    //   348: getfield collapsedOffset : I
    //   351: istore #4
    //   353: goto -> 299
    //   356: aload_0
    //   357: aload_2
    //   358: iload #5
    //   360: iload #4
    //   362: iconst_0
    //   363: invokevirtual startSettlingAnimation : (Landroid/view/View;IIZ)V
    //   366: aload_0
    //   367: iconst_0
    //   368: putfield nestedScrolled : Z
    //   371: return
  }
  
  public boolean onTouchEvent(CoordinatorLayout paramCoordinatorLayout, V paramV, MotionEvent paramMotionEvent) {
    if (!paramV.isShown())
      return false; 
    int i = paramMotionEvent.getActionMasked();
    if (this.state == 1 && i == 0)
      return true; 
    ViewDragHelper viewDragHelper = this.viewDragHelper;
    if (viewDragHelper != null)
      viewDragHelper.processTouchEvent(paramMotionEvent); 
    if (i == 0)
      reset(); 
    if (this.velocityTracker == null)
      this.velocityTracker = VelocityTracker.obtain(); 
    this.velocityTracker.addMovement(paramMotionEvent);
    if (this.viewDragHelper != null && i == 2 && !this.ignoreEvents && Math.abs(this.initialY - paramMotionEvent.getY()) > this.viewDragHelper.getTouchSlop())
      this.viewDragHelper.captureChildView((View)paramV, paramMotionEvent.getPointerId(paramMotionEvent.getActionIndex())); 
    return this.ignoreEvents ^ true;
  }
  
  public void removeBottomSheetCallback(BottomSheetCallback paramBottomSheetCallback) {
    this.callbacks.remove(paramBottomSheetCallback);
  }
  
  @Deprecated
  public void setBottomSheetCallback(BottomSheetCallback paramBottomSheetCallback) {
    Log.w("BottomSheetBehavior", "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.");
    this.callbacks.clear();
    if (paramBottomSheetCallback != null)
      this.callbacks.add(paramBottomSheetCallback); 
  }
  
  public void setDraggable(boolean paramBoolean) {
    this.draggable = paramBoolean;
  }
  
  public void setExpandedOffset(int paramInt) {
    if (paramInt >= 0) {
      this.expandedOffset = paramInt;
      return;
    } 
    throw new IllegalArgumentException("offset must be greater than or equal to 0");
  }
  
  public void setFitToContents(boolean paramBoolean) {
    int i;
    if (this.fitToContents == paramBoolean)
      return; 
    this.fitToContents = paramBoolean;
    if (this.viewRef != null)
      calculateCollapsedOffset(); 
    if (this.fitToContents && this.state == 6) {
      i = 3;
    } else {
      i = this.state;
    } 
    setStateInternal(i);
    updateAccessibilityActions();
  }
  
  public void setGestureInsetBottomIgnored(boolean paramBoolean) {
    this.gestureInsetBottomIgnored = paramBoolean;
  }
  
  public void setHalfExpandedRatio(float paramFloat) {
    if (paramFloat > 0.0F && paramFloat < 1.0F) {
      this.halfExpandedRatio = paramFloat;
      if (this.viewRef != null)
        calculateHalfExpandedOffset(); 
      return;
    } 
    throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
  }
  
  public void setHideable(boolean paramBoolean) {
    if (this.hideable != paramBoolean) {
      this.hideable = paramBoolean;
      if (!paramBoolean && this.state == 5)
        setState(4); 
      updateAccessibilityActions();
    } 
  }
  
  public void setPeekHeight(int paramInt) {
    setPeekHeight(paramInt, false);
  }
  
  public final void setPeekHeight(int paramInt, boolean paramBoolean) {
    // Byte code:
    //   0: iconst_1
    //   1: istore_3
    //   2: iload_1
    //   3: iconst_m1
    //   4: if_icmpne -> 24
    //   7: aload_0
    //   8: getfield peekHeightAuto : Z
    //   11: ifne -> 42
    //   14: aload_0
    //   15: iconst_1
    //   16: putfield peekHeightAuto : Z
    //   19: iload_3
    //   20: istore_1
    //   21: goto -> 63
    //   24: aload_0
    //   25: getfield peekHeightAuto : Z
    //   28: ifne -> 47
    //   31: aload_0
    //   32: getfield peekHeight : I
    //   35: iload_1
    //   36: if_icmpeq -> 42
    //   39: goto -> 47
    //   42: iconst_0
    //   43: istore_1
    //   44: goto -> 63
    //   47: aload_0
    //   48: iconst_0
    //   49: putfield peekHeightAuto : Z
    //   52: aload_0
    //   53: iconst_0
    //   54: iload_1
    //   55: invokestatic max : (II)I
    //   58: putfield peekHeight : I
    //   61: iload_3
    //   62: istore_1
    //   63: iload_1
    //   64: ifeq -> 72
    //   67: aload_0
    //   68: iload_2
    //   69: invokespecial updatePeekHeight : (Z)V
    //   72: return
  }
  
  public void setSaveFlags(int paramInt) {
    this.saveFlags = paramInt;
  }
  
  public void setSkipCollapsed(boolean paramBoolean) {
    this.skipCollapsed = paramBoolean;
  }
  
  public void setState(int paramInt) {
    if (paramInt == this.state)
      return; 
    if (this.viewRef == null) {
      if (paramInt == 4 || paramInt == 3 || paramInt == 6 || (this.hideable && paramInt == 5))
        this.state = paramInt; 
      return;
    } 
    settleToStatePendingLayout(paramInt);
  }
  
  void setStateInternal(int paramInt) {
    if (this.state == paramInt)
      return; 
    this.state = paramInt;
    WeakReference<V> weakReference = this.viewRef;
    if (weakReference == null)
      return; 
    View view = (View)weakReference.get();
    if (view == null)
      return; 
    byte b = 0;
    if (paramInt == 3) {
      updateImportantForAccessibility(true);
    } else if (paramInt == 6 || paramInt == 5 || paramInt == 4) {
      updateImportantForAccessibility(false);
    } 
    updateDrawableForTargetState(paramInt);
    while (b < this.callbacks.size()) {
      ((BottomSheetCallback)this.callbacks.get(b)).onStateChanged(view, paramInt);
      b++;
    } 
    updateAccessibilityActions();
  }
  
  public void setUpdateImportantForAccessibilityOnSiblings(boolean paramBoolean) {
    this.updateImportantForAccessibilityOnSiblings = paramBoolean;
  }
  
  void settleToState(View paramView, int paramInt) {
    // Byte code:
    //   0: iload_2
    //   1: iconst_4
    //   2: if_icmpne -> 13
    //   5: aload_0
    //   6: getfield collapsedOffset : I
    //   9: istore_3
    //   10: goto -> 84
    //   13: iload_2
    //   14: bipush #6
    //   16: if_icmpne -> 54
    //   19: aload_0
    //   20: getfield halfExpandedOffset : I
    //   23: istore #4
    //   25: aload_0
    //   26: getfield fitToContents : Z
    //   29: ifeq -> 48
    //   32: aload_0
    //   33: getfield fitToContentsOffset : I
    //   36: istore_3
    //   37: iload #4
    //   39: iload_3
    //   40: if_icmpgt -> 48
    //   43: iconst_3
    //   44: istore_2
    //   45: goto -> 84
    //   48: iload #4
    //   50: istore_3
    //   51: goto -> 84
    //   54: iload_2
    //   55: iconst_3
    //   56: if_icmpne -> 67
    //   59: aload_0
    //   60: invokevirtual getExpandedOffset : ()I
    //   63: istore_3
    //   64: goto -> 84
    //   67: aload_0
    //   68: getfield hideable : Z
    //   71: ifeq -> 93
    //   74: iload_2
    //   75: iconst_5
    //   76: if_icmpne -> 93
    //   79: aload_0
    //   80: getfield parentHeight : I
    //   83: istore_3
    //   84: aload_0
    //   85: aload_1
    //   86: iload_2
    //   87: iload_3
    //   88: iconst_0
    //   89: invokevirtual startSettlingAnimation : (Landroid/view/View;IIZ)V
    //   92: return
    //   93: new java/lang/StringBuilder
    //   96: dup
    //   97: invokespecial <init> : ()V
    //   100: astore_1
    //   101: aload_1
    //   102: ldc_w 'Illegal state argument: '
    //   105: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   108: pop
    //   109: aload_1
    //   110: iload_2
    //   111: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   114: pop
    //   115: new java/lang/IllegalArgumentException
    //   118: dup
    //   119: aload_1
    //   120: invokevirtual toString : ()Ljava/lang/String;
    //   123: invokespecial <init> : (Ljava/lang/String;)V
    //   126: athrow
  }
  
  boolean shouldHide(View paramView, float paramFloat) {
    boolean bool1 = this.skipCollapsed;
    boolean bool = true;
    if (bool1)
      return true; 
    if (paramView.getTop() < this.collapsedOffset)
      return false; 
    int i = calculatePeekHeight();
    if (Math.abs(paramView.getTop() + paramFloat * 0.1F - this.collapsedOffset) / i <= 0.5F)
      bool = false; 
    return bool;
  }
  
  void startSettlingAnimation(View paramView, int paramInt1, int paramInt2, boolean paramBoolean) {
    ViewDragHelper viewDragHelper = this.viewDragHelper;
    if (viewDragHelper != null && (paramBoolean ? viewDragHelper.settleCapturedViewAt(paramView.getLeft(), paramInt2) : viewDragHelper.smoothSlideViewTo(paramView, paramView.getLeft(), paramInt2))) {
      paramInt2 = 1;
    } else {
      paramInt2 = 0;
    } 
    if (paramInt2 != 0) {
      setStateInternal(2);
      updateDrawableForTargetState(paramInt1);
      if (this.settleRunnable == null)
        this.settleRunnable = new SettleRunnable(paramView, paramInt1); 
      if (!this.settleRunnable.isPosted) {
        this.settleRunnable.targetState = paramInt1;
        ViewCompat.postOnAnimation(paramView, this.settleRunnable);
        SettleRunnable.access$302(this.settleRunnable, true);
      } else {
        this.settleRunnable.targetState = paramInt1;
      } 
    } else {
      setStateInternal(paramInt1);
    } 
  }
  
  public static abstract class BottomSheetCallback {
    public abstract void onSlide(View param1View, float param1Float);
    
    public abstract void onStateChanged(View param1View, int param1Int);
  }
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface SaveFlags {}
  
  protected static class SavedState extends AbsSavedState {
    public static final Parcelable.Creator<SavedState> CREATOR = (Parcelable.Creator<SavedState>)new Parcelable.ClassLoaderCreator<SavedState>() {
        public BottomSheetBehavior.SavedState createFromParcel(Parcel param2Parcel) {
          return new BottomSheetBehavior.SavedState(param2Parcel, null);
        }
        
        public BottomSheetBehavior.SavedState createFromParcel(Parcel param2Parcel, ClassLoader param2ClassLoader) {
          return new BottomSheetBehavior.SavedState(param2Parcel, param2ClassLoader);
        }
        
        public BottomSheetBehavior.SavedState[] newArray(int param2Int) {
          return new BottomSheetBehavior.SavedState[param2Int];
        }
      };
    
    boolean fitToContents;
    
    boolean hideable;
    
    int peekHeight;
    
    boolean skipCollapsed;
    
    final int state;
    
    public SavedState(Parcel param1Parcel) {
      this(param1Parcel, (ClassLoader)null);
    }
    
    public SavedState(Parcel param1Parcel, ClassLoader param1ClassLoader) {
      super(param1Parcel, param1ClassLoader);
      this.state = param1Parcel.readInt();
      this.peekHeight = param1Parcel.readInt();
      int i = param1Parcel.readInt();
      boolean bool2 = false;
      if (i == 1) {
        bool1 = true;
      } else {
        bool1 = false;
      } 
      this.fitToContents = bool1;
      if (param1Parcel.readInt() == 1) {
        bool1 = true;
      } else {
        bool1 = false;
      } 
      this.hideable = bool1;
      boolean bool1 = bool2;
      if (param1Parcel.readInt() == 1)
        bool1 = true; 
      this.skipCollapsed = bool1;
    }
    
    @Deprecated
    public SavedState(Parcelable param1Parcelable, int param1Int) {
      super(param1Parcelable);
      this.state = param1Int;
    }
    
    public SavedState(Parcelable param1Parcelable, BottomSheetBehavior<?> param1BottomSheetBehavior) {
      super(param1Parcelable);
      this.state = param1BottomSheetBehavior.state;
      this.peekHeight = param1BottomSheetBehavior.peekHeight;
      this.fitToContents = param1BottomSheetBehavior.fitToContents;
      this.hideable = param1BottomSheetBehavior.hideable;
      this.skipCollapsed = param1BottomSheetBehavior.skipCollapsed;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      super.writeToParcel(param1Parcel, param1Int);
      param1Parcel.writeInt(this.state);
      param1Parcel.writeInt(this.peekHeight);
      param1Parcel.writeInt(this.fitToContents);
      param1Parcel.writeInt(this.hideable);
      param1Parcel.writeInt(this.skipCollapsed);
    }
  }
  
  static final class null implements Parcelable.ClassLoaderCreator<SavedState> {
    public BottomSheetBehavior.SavedState createFromParcel(Parcel param1Parcel) {
      return new BottomSheetBehavior.SavedState(param1Parcel, null);
    }
    
    public BottomSheetBehavior.SavedState createFromParcel(Parcel param1Parcel, ClassLoader param1ClassLoader) {
      return new BottomSheetBehavior.SavedState(param1Parcel, param1ClassLoader);
    }
    
    public BottomSheetBehavior.SavedState[] newArray(int param1Int) {
      return new BottomSheetBehavior.SavedState[param1Int];
    }
  }
  
  private class SettleRunnable implements Runnable {
    private boolean isPosted;
    
    int targetState;
    
    final BottomSheetBehavior this$0;
    
    private final View view;
    
    SettleRunnable(View param1View, int param1Int) {
      this.view = param1View;
      this.targetState = param1Int;
    }
    
    public void run() {
      if (BottomSheetBehavior.this.viewDragHelper != null && BottomSheetBehavior.this.viewDragHelper.continueSettling(true)) {
        ViewCompat.postOnAnimation(this.view, this);
      } else {
        BottomSheetBehavior.this.setStateInternal(this.targetState);
      } 
      this.isPosted = false;
    }
  }
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface State {}
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\bottomsheet\BottomSheetBehavior.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */