package com.yanzhenjie.recyclerview;

import android.view.View;
import android.widget.OverScroller;

class RightHorizontal extends Horizontal {
  public RightHorizontal(View paramView) {
    super(-1, paramView);
  }
  
  public void autoCloseMenu(OverScroller paramOverScroller, int paramInt1, int paramInt2) {
    paramOverScroller.startScroll(-Math.abs(paramInt1), 0, Math.abs(paramInt1), 0, paramInt2);
  }
  
  public void autoOpenMenu(OverScroller paramOverScroller, int paramInt1, int paramInt2) {
    paramOverScroller.startScroll(Math.abs(paramInt1), 0, getMenuView().getWidth() - Math.abs(paramInt1), 0, paramInt2);
  }
  
  public Horizontal.Checker checkXY(int paramInt1, int paramInt2) {
    this.mChecker.x = paramInt1;
    this.mChecker.y = paramInt2;
    this.mChecker.shouldResetSwipe = false;
    if (this.mChecker.x == 0)
      this.mChecker.shouldResetSwipe = true; 
    if (this.mChecker.x < 0)
      this.mChecker.x = 0; 
    if (this.mChecker.x > getMenuView().getWidth())
      this.mChecker.x = getMenuView().getWidth(); 
    return this.mChecker;
  }
  
  public boolean isClickOnContentView(int paramInt, float paramFloat) {
    boolean bool;
    if (paramFloat < (paramInt - getMenuView().getWidth())) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isMenuOpen(int paramInt) {
    boolean bool;
    int i = -getMenuView().getWidth() * getDirection();
    if (paramInt >= i && i != 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isMenuOpenNotEqual(int paramInt) {
    boolean bool;
    if (paramInt > -getMenuView().getWidth() * getDirection()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\RightHorizontal.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */