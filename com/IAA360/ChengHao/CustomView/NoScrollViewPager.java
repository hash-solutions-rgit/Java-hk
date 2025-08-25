package com.IAA360.ChengHao.CustomView;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

public class NoScrollViewPager extends ViewPager {
  private boolean isCanScroll = false;
  
  public NoScrollViewPager(Context paramContext) {
    super(paramContext);
  }
  
  public NoScrollViewPager(Context paramContext, AttributeSet paramAttributeSet) {
    super(paramContext, paramAttributeSet);
  }
  
  public boolean onInterceptTouchEvent(MotionEvent paramMotionEvent) {
    boolean bool;
    if (this.isCanScroll && super.onInterceptTouchEvent(paramMotionEvent)) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean onTouchEvent(MotionEvent paramMotionEvent) {
    boolean bool;
    if (this.isCanScroll && super.onTouchEvent(paramMotionEvent)) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public void setCanScroll(boolean paramBoolean) {
    this.isCanScroll = paramBoolean;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\CustomView\NoScrollViewPager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */