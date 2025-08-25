package com.yanzhenjie.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

class Drawer {
  private final Drawable mDivider;
  
  private final int mHeight;
  
  private final int mWidth;
  
  public Drawer(Drawable paramDrawable, int paramInt1, int paramInt2) {
    this.mDivider = paramDrawable;
    this.mWidth = paramInt1;
    this.mHeight = paramInt2;
  }
  
  public void drawBottom(View paramView, Canvas paramCanvas) {
    int k = paramView.getLeft();
    int i1 = this.mWidth;
    int i = paramView.getBottom();
    int m = paramView.getRight();
    int j = this.mWidth;
    int n = this.mHeight;
    this.mDivider.setBounds(k - i1, i, m + j, n + i);
    this.mDivider.draw(paramCanvas);
  }
  
  public void drawLeft(View paramView, Canvas paramCanvas) {
    int i1 = paramView.getLeft() - this.mWidth;
    int j = paramView.getTop();
    int m = this.mHeight;
    int n = this.mWidth;
    int k = paramView.getBottom();
    int i = this.mHeight;
    this.mDivider.setBounds(i1, j - m, n + i1, k + i);
    this.mDivider.draw(paramCanvas);
  }
  
  public void drawRight(View paramView, Canvas paramCanvas) {
    int i1 = paramView.getRight();
    int i = paramView.getTop();
    int m = this.mHeight;
    int n = this.mWidth;
    int k = paramView.getBottom();
    int j = this.mHeight;
    this.mDivider.setBounds(i1, i - m, n + i1, k + j);
    this.mDivider.draw(paramCanvas);
  }
  
  public void drawTop(View paramView, Canvas paramCanvas) {
    int i1 = paramView.getLeft();
    int i = this.mWidth;
    int k = paramView.getTop() - this.mHeight;
    int j = paramView.getRight();
    int m = this.mWidth;
    int n = this.mHeight;
    this.mDivider.setBounds(i1 - i, k, j + m, n + k);
    this.mDivider.draw(paramCanvas);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\widget\Drawer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */