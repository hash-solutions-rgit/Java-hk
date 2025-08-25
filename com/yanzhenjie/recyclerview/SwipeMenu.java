package com.yanzhenjie.recyclerview;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

public class SwipeMenu {
  public static final int HORIZONTAL = 0;
  
  public static final int VERTICAL = 1;
  
  private SwipeMenuLayout mMenuLayout;
  
  private int mOrientation;
  
  private List<SwipeMenuItem> mSwipeMenuItems;
  
  public SwipeMenu(SwipeMenuLayout paramSwipeMenuLayout) {
    this.mMenuLayout = paramSwipeMenuLayout;
    this.mOrientation = 0;
    this.mSwipeMenuItems = new ArrayList<SwipeMenuItem>(2);
  }
  
  public void addMenuItem(SwipeMenuItem paramSwipeMenuItem) {
    this.mSwipeMenuItems.add(paramSwipeMenuItem);
  }
  
  public List<SwipeMenuItem> getMenuItems() {
    return this.mSwipeMenuItems;
  }
  
  public int getOrientation() {
    return this.mOrientation;
  }
  
  public boolean hasMenuItems() {
    return this.mSwipeMenuItems.isEmpty() ^ true;
  }
  
  public void removeMenuItem(SwipeMenuItem paramSwipeMenuItem) {
    this.mSwipeMenuItems.remove(paramSwipeMenuItem);
  }
  
  public void setOpenPercent(float paramFloat) {
    this.mMenuLayout.setOpenPercent(paramFloat);
  }
  
  public void setOrientation(int paramInt) {
    this.mOrientation = paramInt;
  }
  
  public void setScrollerDuration(int paramInt) {
    this.mMenuLayout.setScrollerDuration(paramInt);
  }
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface OrientationMode {}
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\SwipeMenu.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */