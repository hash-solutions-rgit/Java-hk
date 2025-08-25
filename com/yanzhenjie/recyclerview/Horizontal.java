package com.yanzhenjie.recyclerview;

import android.view.View;
import android.view.ViewGroup;
import android.widget.OverScroller;

abstract class Horizontal {
  private int direction;
  
  protected Checker mChecker;
  
  private View menuView;
  
  public Horizontal(int paramInt, View paramView) {
    this.direction = paramInt;
    this.menuView = paramView;
    this.mChecker = new Checker();
  }
  
  public abstract void autoCloseMenu(OverScroller paramOverScroller, int paramInt1, int paramInt2);
  
  public abstract void autoOpenMenu(OverScroller paramOverScroller, int paramInt1, int paramInt2);
  
  public boolean canSwipe() {
    View view = this.menuView;
    boolean bool = view instanceof ViewGroup;
    boolean bool2 = false;
    boolean bool1 = bool2;
    if (bool) {
      bool1 = bool2;
      if (((ViewGroup)view).getChildCount() > 0)
        bool1 = true; 
    } 
    return bool1;
  }
  
  public abstract Checker checkXY(int paramInt1, int paramInt2);
  
  public int getDirection() {
    return this.direction;
  }
  
  public View getMenuView() {
    return this.menuView;
  }
  
  public int getMenuWidth() {
    return this.menuView.getWidth();
  }
  
  public abstract boolean isClickOnContentView(int paramInt, float paramFloat);
  
  public boolean isCompleteClose(int paramInt) {
    boolean bool;
    int i = -getMenuView().getWidth();
    int j = getDirection();
    if (paramInt == 0 && i * j != 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public abstract boolean isMenuOpen(int paramInt);
  
  public abstract boolean isMenuOpenNotEqual(int paramInt);
  
  public static final class Checker {
    public boolean shouldResetSwipe;
    
    public int x;
    
    public int y;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\Horizontal.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */