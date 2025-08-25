package com.yanzhenjie.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public class BorderItemDecoration extends RecyclerView.ItemDecoration {
  static final boolean $assertionsDisabled = false;
  
  private final Drawer mDrawer;
  
  private final int mHeight;
  
  private final int mWidth;
  
  public BorderItemDecoration(int paramInt) {
    this(paramInt, 4, 4);
  }
  
  public BorderItemDecoration(int paramInt1, int paramInt2, int paramInt3) {
    paramInt2 = Math.round(paramInt2 / 2.0F);
    this.mWidth = paramInt2;
    paramInt3 = Math.round(paramInt3 / 2.0F);
    this.mHeight = paramInt3;
    this.mDrawer = new ColorDrawer(paramInt1, paramInt2, paramInt3);
  }
  
  public void getItemOffsets(Rect paramRect, View paramView, RecyclerView paramRecyclerView, RecyclerView.State paramState) {
    int i = this.mWidth;
    int j = this.mHeight;
    paramRect.set(i, j, i, j);
  }
  
  public void onDraw(Canvas paramCanvas, RecyclerView paramRecyclerView, RecyclerView.State paramState) {
    paramCanvas.save();
    RecyclerView.LayoutManager layoutManager = paramRecyclerView.getLayoutManager();
    int i = layoutManager.getChildCount();
    for (byte b = 0; b < i; b++) {
      View view = layoutManager.getChildAt(b);
      this.mDrawer.drawLeft(view, paramCanvas);
      this.mDrawer.drawTop(view, paramCanvas);
      this.mDrawer.drawRight(view, paramCanvas);
      this.mDrawer.drawBottom(view, paramCanvas);
    } 
    paramCanvas.restore();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\widget\BorderItemDecoration.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */