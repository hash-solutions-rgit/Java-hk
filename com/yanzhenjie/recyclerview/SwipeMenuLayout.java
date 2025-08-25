package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.yanzhenjie.recyclerview.x.R;

public class SwipeMenuLayout extends FrameLayout implements Controller {
  public static final int DEFAULT_SCROLLER_DURATION = 200;
  
  private View mContentView;
  
  private int mContentViewId = 0;
  
  private int mDownX;
  
  private int mDownY;
  
  private boolean mDragging;
  
  private int mLastX;
  
  private int mLastY;
  
  private int mLeftViewId = 0;
  
  private float mOpenPercent = 0.5F;
  
  private int mRightViewId = 0;
  
  private int mScaledMaximumFlingVelocity;
  
  private int mScaledMinimumFlingVelocity;
  
  private int mScaledTouchSlop;
  
  private OverScroller mScroller;
  
  private int mScrollerDuration = 200;
  
  private Horizontal mSwipeCurrentHorizontal;
  
  private LeftHorizontal mSwipeLeftHorizontal;
  
  private RightHorizontal mSwipeRightHorizontal;
  
  private VelocityTracker mVelocityTracker;
  
  private boolean shouldResetSwipe;
  
  private boolean swipeEnable = true;
  
  public SwipeMenuLayout(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public SwipeMenuLayout(Context paramContext, AttributeSet paramAttributeSet) {
    this(paramContext, paramAttributeSet, 0);
  }
  
  public SwipeMenuLayout(Context paramContext, AttributeSet paramAttributeSet, int paramInt) {
    super(paramContext, paramAttributeSet, paramInt);
    setClickable(true);
    TypedArray typedArray = paramContext.obtainStyledAttributes(paramAttributeSet, R.styleable.SwipeMenuLayout);
    this.mLeftViewId = typedArray.getResourceId(R.styleable.SwipeMenuLayout_leftViewId, this.mLeftViewId);
    this.mContentViewId = typedArray.getResourceId(R.styleable.SwipeMenuLayout_contentViewId, this.mContentViewId);
    this.mRightViewId = typedArray.getResourceId(R.styleable.SwipeMenuLayout_rightViewId, this.mRightViewId);
    typedArray.recycle();
    ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
    this.mScaledTouchSlop = viewConfiguration.getScaledTouchSlop();
    this.mScaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
    this.mScaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
    this.mScroller = new OverScroller(getContext());
  }
  
  private int getSwipeDuration(MotionEvent paramMotionEvent, int paramInt) {
    int i = getScrollX();
    int k = (int)(paramMotionEvent.getX() - i);
    i = this.mSwipeCurrentHorizontal.getMenuWidth();
    int j = i / 2;
    float f2 = Math.abs(k);
    float f1 = i;
    float f3 = Math.min(1.0F, f2 * 1.0F / f1);
    f2 = j;
    f3 = distanceInfluenceForSnapDuration(f3);
    if (paramInt > 0) {
      paramInt = Math.round(Math.abs((f2 + f3 * f2) / paramInt) * 1000.0F) * 4;
    } else {
      paramInt = (int)((Math.abs(k) / f1 + 1.0F) * 100.0F);
    } 
    return Math.min(paramInt, this.mScrollerDuration);
  }
  
  private void judgeOpenClose(int paramInt1, int paramInt2) {
    if (this.mSwipeCurrentHorizontal != null)
      if (Math.abs(getScrollX()) >= this.mSwipeCurrentHorizontal.getMenuView().getWidth() * this.mOpenPercent) {
        if (Math.abs(paramInt1) > this.mScaledTouchSlop || Math.abs(paramInt2) > this.mScaledTouchSlop) {
          if (isMenuOpenNotEqual()) {
            smoothCloseMenu();
          } else {
            smoothOpenMenu();
          } 
          return;
        } 
        if (isMenuOpen()) {
          smoothCloseMenu();
        } else {
          smoothOpenMenu();
        } 
      } else {
        smoothCloseMenu();
      }  
  }
  
  private void smoothOpenMenu(int paramInt) {
    Horizontal horizontal = this.mSwipeCurrentHorizontal;
    if (horizontal != null) {
      horizontal.autoOpenMenu(this.mScroller, getScrollX(), paramInt);
      invalidate();
    } 
  }
  
  public void computeScroll() {
    if (this.mScroller.computeScrollOffset()) {
      Horizontal horizontal = this.mSwipeCurrentHorizontal;
      if (horizontal != null)
        if (horizontal instanceof RightHorizontal) {
          scrollTo(Math.abs(this.mScroller.getCurrX()), 0);
          invalidate();
        } else {
          scrollTo(-Math.abs(this.mScroller.getCurrX()), 0);
          invalidate();
        }  
    } 
  }
  
  float distanceInfluenceForSnapDuration(float paramFloat) {
    return (float)Math.sin((float)((paramFloat - 0.5F) * 0.4712389167638204D));
  }
  
  public float getOpenPercent() {
    return this.mOpenPercent;
  }
  
  public boolean hasLeftMenu() {
    boolean bool;
    LeftHorizontal leftHorizontal = this.mSwipeLeftHorizontal;
    if (leftHorizontal != null && leftHorizontal.canSwipe()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean hasRightMenu() {
    boolean bool;
    RightHorizontal rightHorizontal = this.mSwipeRightHorizontal;
    if (rightHorizontal != null && rightHorizontal.canSwipe()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isCompleteOpen() {
    return (isLeftCompleteOpen() || isRightMenuOpen());
  }
  
  public boolean isLeftCompleteOpen() {
    boolean bool;
    LeftHorizontal leftHorizontal = this.mSwipeLeftHorizontal;
    if (leftHorizontal != null && !leftHorizontal.isCompleteClose(getScrollX())) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isLeftMenuOpen() {
    boolean bool;
    LeftHorizontal leftHorizontal = this.mSwipeLeftHorizontal;
    if (leftHorizontal != null && leftHorizontal.isMenuOpen(getScrollX())) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isLeftMenuOpenNotEqual() {
    boolean bool;
    LeftHorizontal leftHorizontal = this.mSwipeLeftHorizontal;
    if (leftHorizontal != null && leftHorizontal.isMenuOpenNotEqual(getScrollX())) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isMenuOpen() {
    return (isLeftMenuOpen() || isRightMenuOpen());
  }
  
  public boolean isMenuOpenNotEqual() {
    return (isLeftMenuOpenNotEqual() || isRightMenuOpenNotEqual());
  }
  
  public boolean isRightCompleteOpen() {
    boolean bool;
    RightHorizontal rightHorizontal = this.mSwipeRightHorizontal;
    if (rightHorizontal != null && !rightHorizontal.isCompleteClose(getScrollX())) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isRightMenuOpen() {
    boolean bool;
    RightHorizontal rightHorizontal = this.mSwipeRightHorizontal;
    if (rightHorizontal != null && rightHorizontal.isMenuOpen(getScrollX())) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isRightMenuOpenNotEqual() {
    boolean bool;
    RightHorizontal rightHorizontal = this.mSwipeRightHorizontal;
    if (rightHorizontal != null && rightHorizontal.isMenuOpenNotEqual(getScrollX())) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isSwipeEnable() {
    return this.swipeEnable;
  }
  
  protected void onFinishInflate() {
    super.onFinishInflate();
    int i = this.mLeftViewId;
    if (i != 0 && this.mSwipeLeftHorizontal == null)
      this.mSwipeLeftHorizontal = new LeftHorizontal(findViewById(i)); 
    i = this.mRightViewId;
    if (i != 0 && this.mSwipeRightHorizontal == null)
      this.mSwipeRightHorizontal = new RightHorizontal(findViewById(i)); 
    i = this.mContentViewId;
    if (i != 0 && this.mContentView == null) {
      this.mContentView = findViewById(i);
    } else {
      TextView textView = new TextView(getContext());
      textView.setClickable(true);
      textView.setGravity(17);
      textView.setTextSize(16.0F);
      textView.setText("You may not have set the ContentView.");
      this.mContentView = (View)textView;
      addView((View)textView);
    } 
  }
  
  public boolean onInterceptTouchEvent(MotionEvent paramMotionEvent) {
    boolean bool = super.onInterceptTouchEvent(paramMotionEvent);
    if (!isSwipeEnable())
      return bool; 
    int i = paramMotionEvent.getAction();
    boolean bool1 = false;
    if (i != 0) {
      if (i != 1) {
        if (i != 2) {
          if (i != 3)
            return bool; 
          if (!this.mScroller.isFinished())
            this.mScroller.abortAnimation(); 
          return false;
        } 
        int j = (int)(paramMotionEvent.getX() - this.mDownX);
        i = (int)(paramMotionEvent.getY() - this.mDownY);
        bool = bool1;
        if (Math.abs(j) > this.mScaledTouchSlop) {
          bool = bool1;
          if (Math.abs(j) > Math.abs(i))
            bool = true; 
        } 
        return bool;
      } 
      Horizontal horizontal = this.mSwipeCurrentHorizontal;
      if (horizontal != null && horizontal.isClickOnContentView(getWidth(), paramMotionEvent.getX())) {
        i = 1;
      } else {
        i = 0;
      } 
      if (isMenuOpen() && i != 0) {
        smoothCloseMenu();
        return true;
      } 
      return false;
    } 
    i = (int)paramMotionEvent.getX();
    this.mLastX = i;
    this.mDownX = i;
    this.mDownY = (int)paramMotionEvent.getY();
    return false;
  }
  
  protected void onLayout(boolean paramBoolean, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    View view = this.mContentView;
    if (view != null) {
      paramInt1 = view.getMeasuredWidthAndState();
      paramInt4 = this.mContentView.getMeasuredHeightAndState();
      FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this.mContentView.getLayoutParams();
      paramInt2 = getPaddingLeft();
      paramInt3 = getPaddingTop() + layoutParams.topMargin;
      this.mContentView.layout(paramInt2, paramInt3, paramInt1 + paramInt2, paramInt4 + paramInt3);
    } 
    LeftHorizontal leftHorizontal = this.mSwipeLeftHorizontal;
    if (leftHorizontal != null) {
      View view1 = leftHorizontal.getMenuView();
      paramInt1 = view1.getMeasuredWidthAndState();
      paramInt2 = view1.getMeasuredHeightAndState();
      FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)view1.getLayoutParams();
      paramInt3 = getPaddingTop() + layoutParams.topMargin;
      view1.layout(-paramInt1, paramInt3, 0, paramInt2 + paramInt3);
    } 
    RightHorizontal rightHorizontal = this.mSwipeRightHorizontal;
    if (rightHorizontal != null) {
      View view1 = rightHorizontal.getMenuView();
      paramInt3 = view1.getMeasuredWidthAndState();
      paramInt4 = view1.getMeasuredHeightAndState();
      FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)view1.getLayoutParams();
      paramInt1 = getPaddingTop() + layoutParams.topMargin;
      paramInt2 = getMeasuredWidthAndState();
      view1.layout(paramInt2, paramInt1, paramInt3 + paramInt2, paramInt4 + paramInt1);
    } 
  }
  
  public boolean onTouchEvent(MotionEvent paramMotionEvent) {
    if (!isSwipeEnable())
      return super.onTouchEvent(paramMotionEvent); 
    if (this.mVelocityTracker == null)
      this.mVelocityTracker = VelocityTracker.obtain(); 
    this.mVelocityTracker.addMovement(paramMotionEvent);
    int i = paramMotionEvent.getAction();
    if (i != 0) {
      if (i != 1) {
        if (i != 2) {
          if (i == 3) {
            this.mDragging = false;
            if (!this.mScroller.isFinished()) {
              this.mScroller.abortAnimation();
            } else {
              judgeOpenClose((int)(this.mDownX - paramMotionEvent.getX()), (int)(this.mDownY - paramMotionEvent.getY()));
            } 
          } 
        } else {
          i = (int)(this.mLastX - paramMotionEvent.getX());
          int j = (int)(this.mLastY - paramMotionEvent.getY());
          if (!this.mDragging && Math.abs(i) > this.mScaledTouchSlop && Math.abs(i) > Math.abs(j))
            this.mDragging = true; 
          if (this.mDragging) {
            if (this.mSwipeCurrentHorizontal == null || this.shouldResetSwipe)
              if (i < 0) {
                LeftHorizontal leftHorizontal = this.mSwipeLeftHorizontal;
                if (leftHorizontal != null) {
                  this.mSwipeCurrentHorizontal = leftHorizontal;
                } else {
                  this.mSwipeCurrentHorizontal = this.mSwipeRightHorizontal;
                } 
              } else {
                RightHorizontal rightHorizontal = this.mSwipeRightHorizontal;
                if (rightHorizontal != null) {
                  this.mSwipeCurrentHorizontal = rightHorizontal;
                } else {
                  this.mSwipeCurrentHorizontal = this.mSwipeLeftHorizontal;
                } 
              }  
            scrollBy(i, 0);
            this.mLastX = (int)paramMotionEvent.getX();
            this.mLastY = (int)paramMotionEvent.getY();
            this.shouldResetSwipe = false;
          } 
        } 
      } else {
        int j = (int)(this.mDownX - paramMotionEvent.getX());
        int m = (int)(this.mDownY - paramMotionEvent.getY());
        this.mDragging = false;
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mScaledMaximumFlingVelocity);
        i = (int)this.mVelocityTracker.getXVelocity();
        int k = Math.abs(i);
        if (k > this.mScaledMinimumFlingVelocity) {
          if (this.mSwipeCurrentHorizontal != null) {
            j = getSwipeDuration(paramMotionEvent, k);
            if (this.mSwipeCurrentHorizontal instanceof RightHorizontal) {
              if (i < 0) {
                smoothOpenMenu(j);
              } else {
                smoothCloseMenu(j);
              } 
            } else if (i > 0) {
              smoothOpenMenu(j);
            } else {
              smoothCloseMenu(j);
            } 
            ViewCompat.postInvalidateOnAnimation((View)this);
          } 
        } else {
          judgeOpenClose(j, m);
        } 
        this.mVelocityTracker.clear();
        this.mVelocityTracker.recycle();
        this.mVelocityTracker = null;
        if (Math.abs(this.mDownX - paramMotionEvent.getX()) > this.mScaledTouchSlop || Math.abs(this.mDownY - paramMotionEvent.getY()) > this.mScaledTouchSlop || isLeftMenuOpen() || isRightMenuOpen()) {
          paramMotionEvent.setAction(3);
          super.onTouchEvent(paramMotionEvent);
          return true;
        } 
      } 
    } else {
      this.mLastX = (int)paramMotionEvent.getX();
      this.mLastY = (int)paramMotionEvent.getY();
    } 
    return super.onTouchEvent(paramMotionEvent);
  }
  
  public void scrollTo(int paramInt1, int paramInt2) {
    Horizontal horizontal = this.mSwipeCurrentHorizontal;
    if (horizontal == null) {
      super.scrollTo(paramInt1, paramInt2);
    } else {
      Horizontal.Checker checker = horizontal.checkXY(paramInt1, paramInt2);
      this.shouldResetSwipe = checker.shouldResetSwipe;
      if (checker.x != getScrollX())
        super.scrollTo(checker.x, checker.y); 
    } 
  }
  
  public void setOpenPercent(float paramFloat) {
    this.mOpenPercent = paramFloat;
  }
  
  public void setScrollerDuration(int paramInt) {
    this.mScrollerDuration = paramInt;
  }
  
  public void setSwipeEnable(boolean paramBoolean) {
    this.swipeEnable = paramBoolean;
  }
  
  public void smoothCloseLeftMenu() {
    LeftHorizontal leftHorizontal = this.mSwipeLeftHorizontal;
    if (leftHorizontal != null) {
      this.mSwipeCurrentHorizontal = leftHorizontal;
      smoothCloseMenu();
    } 
  }
  
  public void smoothCloseMenu() {
    smoothCloseMenu(this.mScrollerDuration);
  }
  
  public void smoothCloseMenu(int paramInt) {
    Horizontal horizontal = this.mSwipeCurrentHorizontal;
    if (horizontal != null) {
      horizontal.autoCloseMenu(this.mScroller, getScrollX(), paramInt);
      invalidate();
    } 
  }
  
  public void smoothCloseRightMenu() {
    RightHorizontal rightHorizontal = this.mSwipeRightHorizontal;
    if (rightHorizontal != null) {
      this.mSwipeCurrentHorizontal = rightHorizontal;
      smoothCloseMenu();
    } 
  }
  
  public void smoothOpenLeftMenu() {
    smoothOpenLeftMenu(this.mScrollerDuration);
  }
  
  public void smoothOpenLeftMenu(int paramInt) {
    LeftHorizontal leftHorizontal = this.mSwipeLeftHorizontal;
    if (leftHorizontal != null) {
      this.mSwipeCurrentHorizontal = leftHorizontal;
      smoothOpenMenu(paramInt);
    } 
  }
  
  public void smoothOpenMenu() {
    smoothOpenMenu(this.mScrollerDuration);
  }
  
  public void smoothOpenRightMenu() {
    smoothOpenRightMenu(this.mScrollerDuration);
  }
  
  public void smoothOpenRightMenu(int paramInt) {
    RightHorizontal rightHorizontal = this.mSwipeRightHorizontal;
    if (rightHorizontal != null) {
      this.mSwipeCurrentHorizontal = rightHorizontal;
      smoothOpenMenu(paramInt);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\SwipeMenuLayout.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */