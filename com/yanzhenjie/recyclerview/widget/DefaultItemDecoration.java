package com.yanzhenjie.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

public class DefaultItemDecoration extends RecyclerView.ItemDecoration {
  static final boolean $assertionsDisabled = false;
  
  private final Drawer mDrawer;
  
  private final int mHeight;
  
  private final int mWidth;
  
  public DefaultItemDecoration(int paramInt) {
    this(paramInt, 4, 4);
  }
  
  public DefaultItemDecoration(int paramInt1, int paramInt2, int paramInt3) {
    paramInt2 = Math.round(paramInt2 / 2.0F);
    this.mWidth = paramInt2;
    paramInt3 = Math.round(paramInt3 / 2.0F);
    this.mHeight = paramInt3;
    this.mDrawer = new ColorDrawer(paramInt1, paramInt2, paramInt3);
  }
  
  private void drawHorizontal(Canvas paramCanvas, View paramView, int paramInt1, int paramInt2, int paramInt3) {
    boolean bool2 = isFirstRaw(0, paramInt1, paramInt2, paramInt3);
    boolean bool1 = isLastRaw(0, paramInt1, paramInt2, paramInt3);
    boolean bool4 = isFirstColumn(0, paramInt1, paramInt2, paramInt3);
    boolean bool3 = isLastColumn(0, paramInt1, paramInt2, paramInt3);
    if (paramInt2 == 1) {
      if (!bool2 || !bool3)
        if (bool4) {
          this.mDrawer.drawRight(paramView, paramCanvas);
        } else if (bool3) {
          this.mDrawer.drawLeft(paramView, paramCanvas);
        } else {
          this.mDrawer.drawLeft(paramView, paramCanvas);
          this.mDrawer.drawRight(paramView, paramCanvas);
        }  
    } else if (bool4 && bool2) {
      this.mDrawer.drawRight(paramView, paramCanvas);
      this.mDrawer.drawBottom(paramView, paramCanvas);
    } else if (bool4 && bool1) {
      this.mDrawer.drawTop(paramView, paramCanvas);
      this.mDrawer.drawRight(paramView, paramCanvas);
    } else if (bool3 && bool2) {
      this.mDrawer.drawLeft(paramView, paramCanvas);
      this.mDrawer.drawBottom(paramView, paramCanvas);
    } else if (bool3 && bool1) {
      this.mDrawer.drawLeft(paramView, paramCanvas);
      this.mDrawer.drawTop(paramView, paramCanvas);
    } else if (bool4) {
      this.mDrawer.drawTop(paramView, paramCanvas);
      this.mDrawer.drawRight(paramView, paramCanvas);
      this.mDrawer.drawBottom(paramView, paramCanvas);
    } else if (bool3) {
      this.mDrawer.drawLeft(paramView, paramCanvas);
      this.mDrawer.drawTop(paramView, paramCanvas);
      this.mDrawer.drawBottom(paramView, paramCanvas);
    } else if (bool2) {
      this.mDrawer.drawLeft(paramView, paramCanvas);
      this.mDrawer.drawRight(paramView, paramCanvas);
      this.mDrawer.drawBottom(paramView, paramCanvas);
    } else if (bool1) {
      this.mDrawer.drawLeft(paramView, paramCanvas);
      this.mDrawer.drawTop(paramView, paramCanvas);
      this.mDrawer.drawRight(paramView, paramCanvas);
    } else {
      this.mDrawer.drawLeft(paramView, paramCanvas);
      this.mDrawer.drawTop(paramView, paramCanvas);
      this.mDrawer.drawRight(paramView, paramCanvas);
      this.mDrawer.drawBottom(paramView, paramCanvas);
    } 
  }
  
  private void drawVertical(Canvas paramCanvas, View paramView, int paramInt1, int paramInt2, int paramInt3) {
    boolean bool1 = isFirstRaw(1, paramInt1, paramInt2, paramInt3);
    boolean bool2 = isLastRaw(1, paramInt1, paramInt2, paramInt3);
    boolean bool3 = isFirstColumn(1, paramInt1, paramInt2, paramInt3);
    boolean bool4 = isLastColumn(1, paramInt1, paramInt2, paramInt3);
    if (paramInt2 == 1) {
      if (!bool1 || !bool2)
        if (bool1) {
          this.mDrawer.drawBottom(paramView, paramCanvas);
        } else if (bool2) {
          this.mDrawer.drawTop(paramView, paramCanvas);
        } else {
          this.mDrawer.drawTop(paramView, paramCanvas);
          this.mDrawer.drawBottom(paramView, paramCanvas);
        }  
    } else if (bool1 && bool3) {
      this.mDrawer.drawRight(paramView, paramCanvas);
      this.mDrawer.drawBottom(paramView, paramCanvas);
    } else if (bool1 && bool4) {
      this.mDrawer.drawLeft(paramView, paramCanvas);
      this.mDrawer.drawBottom(paramView, paramCanvas);
    } else if (bool2 && bool3) {
      this.mDrawer.drawTop(paramView, paramCanvas);
      this.mDrawer.drawRight(paramView, paramCanvas);
    } else if (bool2 && bool4) {
      this.mDrawer.drawLeft(paramView, paramCanvas);
      this.mDrawer.drawTop(paramView, paramCanvas);
    } else if (bool1) {
      this.mDrawer.drawLeft(paramView, paramCanvas);
      this.mDrawer.drawRight(paramView, paramCanvas);
      this.mDrawer.drawBottom(paramView, paramCanvas);
    } else if (bool2) {
      this.mDrawer.drawLeft(paramView, paramCanvas);
      this.mDrawer.drawTop(paramView, paramCanvas);
      this.mDrawer.drawRight(paramView, paramCanvas);
    } else if (bool3) {
      this.mDrawer.drawTop(paramView, paramCanvas);
      this.mDrawer.drawRight(paramView, paramCanvas);
      this.mDrawer.drawBottom(paramView, paramCanvas);
    } else if (bool4) {
      this.mDrawer.drawLeft(paramView, paramCanvas);
      this.mDrawer.drawTop(paramView, paramCanvas);
      this.mDrawer.drawBottom(paramView, paramCanvas);
    } else {
      this.mDrawer.drawLeft(paramView, paramCanvas);
      this.mDrawer.drawTop(paramView, paramCanvas);
      this.mDrawer.drawRight(paramView, paramCanvas);
      this.mDrawer.drawBottom(paramView, paramCanvas);
    } 
  }
  
  private int getOrientation(RecyclerView.LayoutManager paramLayoutManager) {
    return (paramLayoutManager instanceof LinearLayoutManager) ? ((LinearLayoutManager)paramLayoutManager).getOrientation() : ((paramLayoutManager instanceof StaggeredGridLayoutManager) ? ((StaggeredGridLayoutManager)paramLayoutManager).getOrientation() : 1);
  }
  
  private int getSpanCount(RecyclerView.LayoutManager paramLayoutManager) {
    return (paramLayoutManager instanceof GridLayoutManager) ? ((GridLayoutManager)paramLayoutManager).getSpanCount() : ((paramLayoutManager instanceof StaggeredGridLayoutManager) ? ((StaggeredGridLayoutManager)paramLayoutManager).getSpanCount() : 1);
  }
  
  private boolean isFirstColumn(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    boolean bool2 = false;
    boolean bool1 = false;
    if (paramInt1 == 1) {
      if (paramInt3 == 1)
        return true; 
      if (paramInt2 % paramInt3 == 0)
        bool1 = true; 
      return bool1;
    } 
    bool1 = bool2;
    if (paramInt2 < paramInt3)
      bool1 = true; 
    return bool1;
  }
  
  private boolean isFirstRaw(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    boolean bool2 = false;
    boolean bool1 = false;
    if (paramInt1 == 1) {
      if (paramInt2 < paramInt3)
        bool1 = true; 
      return bool1;
    } 
    if (paramInt3 == 1)
      return true; 
    bool1 = bool2;
    if (paramInt2 % paramInt3 == 0)
      bool1 = true; 
    return bool1;
  }
  
  private boolean isLastColumn(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    boolean bool1 = false;
    boolean bool4 = false;
    boolean bool2 = false;
    boolean bool3 = false;
    if (paramInt1 == 1) {
      if (paramInt3 == 1)
        return true; 
      bool1 = bool3;
      if ((paramInt2 + 1) % paramInt3 == 0)
        bool1 = true; 
      return bool1;
    } 
    if (paramInt3 == 1) {
      if (paramInt2 + 1 == paramInt4)
        bool1 = true; 
      return bool1;
    } 
    paramInt1 = paramInt4 % paramInt3;
    paramInt4 = (paramInt4 - paramInt1) / paramInt3;
    if (paramInt1 > 0) {
      paramInt1 = 1;
    } else {
      paramInt1 = 0;
    } 
    paramInt1 = paramInt4 + paramInt1;
    paramInt4 = ++paramInt2 % paramInt3;
    if (paramInt4 == 0) {
      bool1 = bool4;
      if (paramInt1 == paramInt2 / paramInt3)
        bool1 = true; 
      return bool1;
    } 
    bool1 = bool2;
    if (paramInt1 == (paramInt2 - paramInt4) / paramInt3 + 1)
      bool1 = true; 
    return bool1;
  }
  
  private boolean isLastRaw(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    boolean bool1 = false;
    boolean bool4 = false;
    boolean bool3 = false;
    boolean bool2 = false;
    if (paramInt1 == 1) {
      if (paramInt3 == 1) {
        bool1 = bool2;
        if (paramInt2 + 1 == paramInt4)
          bool1 = true; 
        return bool1;
      } 
      paramInt1 = paramInt4 % paramInt3;
      paramInt4 = (paramInt4 - paramInt1) / paramInt3;
      if (paramInt1 > 0) {
        paramInt1 = 1;
      } else {
        paramInt1 = 0;
      } 
      paramInt1 = paramInt4 + paramInt1;
      paramInt4 = ++paramInt2 % paramInt3;
      if (paramInt4 == 0) {
        if (paramInt1 == paramInt2 / paramInt3)
          bool1 = true; 
        return bool1;
      } 
      bool1 = bool4;
      if (paramInt1 == (paramInt2 - paramInt4) / paramInt3 + 1)
        bool1 = true; 
      return bool1;
    } 
    if (paramInt3 == 1)
      return true; 
    bool1 = bool3;
    if ((paramInt2 + 1) % paramInt3 == 0)
      bool1 = true; 
    return bool1;
  }
  
  private void offsetHorizontal(Rect paramRect, int paramInt1, int paramInt2, int paramInt3) {
    boolean bool3 = isFirstRaw(0, paramInt1, paramInt2, paramInt3);
    boolean bool2 = isLastRaw(0, paramInt1, paramInt2, paramInt3);
    boolean bool1 = isFirstColumn(0, paramInt1, paramInt2, paramInt3);
    boolean bool4 = isLastColumn(0, paramInt1, paramInt2, paramInt3);
    if (paramInt2 == 1) {
      if (bool1 && bool4) {
        paramRect.set(0, 0, 0, 0);
      } else if (bool1) {
        paramRect.set(0, 0, this.mWidth, 0);
      } else if (bool4) {
        paramRect.set(this.mWidth, 0, 0, 0);
      } else {
        paramInt1 = this.mWidth;
        paramRect.set(paramInt1, 0, paramInt1, 0);
      } 
    } else if (bool1 && bool3) {
      paramRect.set(0, 0, this.mWidth, this.mHeight);
    } else if (bool1 && bool2) {
      paramRect.set(0, this.mHeight, this.mWidth, 0);
    } else if (bool4 && bool3) {
      paramRect.set(this.mWidth, 0, 0, this.mHeight);
    } else if (bool4 && bool2) {
      paramRect.set(this.mWidth, this.mHeight, 0, 0);
    } else if (bool1) {
      paramInt1 = this.mHeight;
      paramRect.set(0, paramInt1, this.mWidth, paramInt1);
    } else if (bool4) {
      paramInt2 = this.mWidth;
      paramInt1 = this.mHeight;
      paramRect.set(paramInt2, paramInt1, 0, paramInt1);
    } else if (bool3) {
      paramInt1 = this.mWidth;
      paramRect.set(paramInt1, 0, paramInt1, this.mHeight);
    } else if (bool2) {
      paramInt1 = this.mWidth;
      paramRect.set(paramInt1, this.mHeight, paramInt1, 0);
    } else {
      paramInt1 = this.mWidth;
      paramInt2 = this.mHeight;
      paramRect.set(paramInt1, paramInt2, paramInt1, paramInt2);
    } 
  }
  
  private void offsetVertical(Rect paramRect, int paramInt1, int paramInt2, int paramInt3) {
    boolean bool1 = isFirstRaw(1, paramInt1, paramInt2, paramInt3);
    boolean bool3 = isLastRaw(1, paramInt1, paramInt2, paramInt3);
    boolean bool4 = isFirstColumn(1, paramInt1, paramInt2, paramInt3);
    boolean bool2 = isLastColumn(1, paramInt1, paramInt2, paramInt3);
    if (paramInt2 == 1) {
      if (bool1 && bool3) {
        paramRect.set(0, 0, 0, 0);
      } else if (bool1) {
        paramRect.set(0, 0, 0, this.mHeight);
      } else if (bool3) {
        paramRect.set(0, this.mHeight, 0, 0);
      } else {
        paramInt1 = this.mHeight;
        paramRect.set(0, paramInt1, 0, paramInt1);
      } 
    } else if (bool1 && bool4) {
      paramRect.set(0, 0, this.mWidth, this.mHeight);
    } else if (bool1 && bool2) {
      paramRect.set(this.mWidth, 0, 0, this.mHeight);
    } else if (bool3 && bool4) {
      paramRect.set(0, this.mHeight, this.mWidth, 0);
    } else if (bool3 && bool2) {
      paramRect.set(this.mWidth, this.mHeight, 0, 0);
    } else if (bool1) {
      paramInt1 = this.mWidth;
      paramRect.set(paramInt1, 0, paramInt1, this.mHeight);
    } else if (bool3) {
      paramInt1 = this.mWidth;
      paramRect.set(paramInt1, this.mHeight, paramInt1, 0);
    } else if (bool4) {
      paramInt1 = this.mHeight;
      paramRect.set(0, paramInt1, this.mWidth, paramInt1);
    } else if (bool2) {
      paramInt2 = this.mWidth;
      paramInt1 = this.mHeight;
      paramRect.set(paramInt2, paramInt1, 0, paramInt1);
    } else {
      paramInt1 = this.mWidth;
      paramInt2 = this.mHeight;
      paramRect.set(paramInt1, paramInt2, paramInt1, paramInt2);
    } 
  }
  
  public void getItemOffsets(Rect paramRect, View paramView, RecyclerView paramRecyclerView, RecyclerView.State paramState) {
    RecyclerView.LayoutManager layoutManager = paramRecyclerView.getLayoutManager();
    if (layoutManager instanceof LinearLayoutManager) {
      int k = getOrientation(layoutManager);
      int m = paramRecyclerView.getChildLayoutPosition(paramView);
      int i = getSpanCount(layoutManager);
      int j = layoutManager.getItemCount();
      if (k == 1) {
        offsetVertical(paramRect, m, i, j);
      } else {
        offsetHorizontal(paramRect, m, i, j);
      } 
    } else if (layoutManager instanceof StaggeredGridLayoutManager) {
      int i = this.mWidth;
      int j = this.mHeight;
      paramRect.set(i, j, i, j);
    } 
  }
  
  public void onDraw(Canvas paramCanvas, RecyclerView paramRecyclerView, RecyclerView.State paramState) {
    RecyclerView.LayoutManager layoutManager = paramRecyclerView.getLayoutManager();
    int j = getOrientation(layoutManager);
    int k = getSpanCount(layoutManager);
    int i = layoutManager.getChildCount();
    boolean bool = layoutManager instanceof LinearLayoutManager;
    byte b = 0;
    if (bool) {
      paramCanvas.save();
      for (b = 0; b < i; b++) {
        View view = layoutManager.getChildAt(b);
        int m = paramRecyclerView.getChildLayoutPosition(view);
        if (j == 1) {
          drawVertical(paramCanvas, view, m, k, i);
        } else {
          drawHorizontal(paramCanvas, view, m, k, i);
        } 
      } 
      paramCanvas.restore();
    } else if (layoutManager instanceof StaggeredGridLayoutManager) {
      paramCanvas.save();
      while (b < i) {
        View view = layoutManager.getChildAt(b);
        this.mDrawer.drawLeft(view, paramCanvas);
        this.mDrawer.drawTop(view, paramCanvas);
        this.mDrawer.drawRight(view, paramCanvas);
        this.mDrawer.drawBottom(view, paramCanvas);
        b++;
      } 
      paramCanvas.restore();
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\widget\DefaultItemDecoration.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */