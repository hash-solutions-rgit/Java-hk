package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.Interpolator;

public class PagerSnapHelper extends SnapHelper {
  private static final int MAX_SCROLL_ON_FLING_DURATION = 100;
  
  private OrientationHelper mHorizontalHelper;
  
  private OrientationHelper mVerticalHelper;
  
  private int distanceToCenter(RecyclerView.LayoutManager paramLayoutManager, View paramView, OrientationHelper paramOrientationHelper) {
    return paramOrientationHelper.getDecoratedStart(paramView) + paramOrientationHelper.getDecoratedMeasurement(paramView) / 2 - paramOrientationHelper.getStartAfterPadding() + paramOrientationHelper.getTotalSpace() / 2;
  }
  
  private View findCenterView(RecyclerView.LayoutManager paramLayoutManager, OrientationHelper paramOrientationHelper) {
    int j = paramLayoutManager.getChildCount();
    View view = null;
    if (j == 0)
      return null; 
    int m = paramOrientationHelper.getStartAfterPadding();
    int k = paramOrientationHelper.getTotalSpace() / 2;
    int i = Integer.MAX_VALUE;
    byte b = 0;
    while (b < j) {
      View view1 = paramLayoutManager.getChildAt(b);
      int i1 = Math.abs(paramOrientationHelper.getDecoratedStart(view1) + paramOrientationHelper.getDecoratedMeasurement(view1) / 2 - m + k);
      int n = i;
      if (i1 < i) {
        view = view1;
        n = i1;
      } 
      b++;
      i = n;
    } 
    return view;
  }
  
  private OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager paramLayoutManager) {
    OrientationHelper orientationHelper = this.mHorizontalHelper;
    if (orientationHelper == null || orientationHelper.mLayoutManager != paramLayoutManager)
      this.mHorizontalHelper = OrientationHelper.createHorizontalHelper(paramLayoutManager); 
    return this.mHorizontalHelper;
  }
  
  private OrientationHelper getOrientationHelper(RecyclerView.LayoutManager paramLayoutManager) {
    return paramLayoutManager.canScrollVertically() ? getVerticalHelper(paramLayoutManager) : (paramLayoutManager.canScrollHorizontally() ? getHorizontalHelper(paramLayoutManager) : null);
  }
  
  private OrientationHelper getVerticalHelper(RecyclerView.LayoutManager paramLayoutManager) {
    OrientationHelper orientationHelper = this.mVerticalHelper;
    if (orientationHelper == null || orientationHelper.mLayoutManager != paramLayoutManager)
      this.mVerticalHelper = OrientationHelper.createVerticalHelper(paramLayoutManager); 
    return this.mVerticalHelper;
  }
  
  private boolean isForwardFling(RecyclerView.LayoutManager paramLayoutManager, int paramInt1, int paramInt2) {
    boolean bool = paramLayoutManager.canScrollHorizontally();
    boolean bool1 = true;
    boolean bool2 = true;
    if (bool) {
      if (paramInt1 > 0) {
        bool1 = bool2;
      } else {
        bool1 = false;
      } 
      return bool1;
    } 
    if (paramInt2 <= 0)
      bool1 = false; 
    return bool1;
  }
  
  private boolean isReverseLayout(RecyclerView.LayoutManager paramLayoutManager) {
    int i = paramLayoutManager.getItemCount();
    boolean bool1 = paramLayoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider;
    boolean bool = false;
    null = bool;
    if (bool1) {
      PointF pointF = ((RecyclerView.SmoothScroller.ScrollVectorProvider)paramLayoutManager).computeScrollVectorForPosition(i - 1);
      null = bool;
      if (pointF != null) {
        if (pointF.x >= 0.0F) {
          null = bool;
          return (pointF.y < 0.0F) ? true : null;
        } 
      } else {
        return null;
      } 
    } else {
      return null;
    } 
    return true;
  }
  
  public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager paramLayoutManager, View paramView) {
    int[] arrayOfInt = new int[2];
    if (paramLayoutManager.canScrollHorizontally()) {
      arrayOfInt[0] = distanceToCenter(paramLayoutManager, paramView, getHorizontalHelper(paramLayoutManager));
    } else {
      arrayOfInt[0] = 0;
    } 
    if (paramLayoutManager.canScrollVertically()) {
      arrayOfInt[1] = distanceToCenter(paramLayoutManager, paramView, getVerticalHelper(paramLayoutManager));
    } else {
      arrayOfInt[1] = 0;
    } 
    return arrayOfInt;
  }
  
  protected LinearSmoothScroller createSnapScroller(RecyclerView.LayoutManager paramLayoutManager) {
    return !(paramLayoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) ? null : new LinearSmoothScroller(this.mRecyclerView.getContext()) {
        final PagerSnapHelper this$0;
        
        protected float calculateSpeedPerPixel(DisplayMetrics param1DisplayMetrics) {
          return 100.0F / param1DisplayMetrics.densityDpi;
        }
        
        protected int calculateTimeForScrolling(int param1Int) {
          return Math.min(100, super.calculateTimeForScrolling(param1Int));
        }
        
        protected void onTargetFound(View param1View, RecyclerView.State param1State, RecyclerView.SmoothScroller.Action param1Action) {
          PagerSnapHelper pagerSnapHelper = PagerSnapHelper.this;
          int[] arrayOfInt = pagerSnapHelper.calculateDistanceToFinalSnap(pagerSnapHelper.mRecyclerView.getLayoutManager(), param1View);
          int j = arrayOfInt[0];
          int i = arrayOfInt[1];
          int k = calculateTimeForDeceleration(Math.max(Math.abs(j), Math.abs(i)));
          if (k > 0)
            param1Action.update(j, i, k, (Interpolator)this.mDecelerateInterpolator); 
        }
      };
  }
  
  public View findSnapView(RecyclerView.LayoutManager paramLayoutManager) {
    return paramLayoutManager.canScrollVertically() ? findCenterView(paramLayoutManager, getVerticalHelper(paramLayoutManager)) : (paramLayoutManager.canScrollHorizontally() ? findCenterView(paramLayoutManager, getHorizontalHelper(paramLayoutManager)) : null);
  }
  
  public int findTargetSnapPosition(RecyclerView.LayoutManager paramLayoutManager, int paramInt1, int paramInt2) {
    int k = paramLayoutManager.getItemCount();
    if (k == 0)
      return -1; 
    OrientationHelper orientationHelper = getOrientationHelper(paramLayoutManager);
    if (orientationHelper == null)
      return -1; 
    int i = Integer.MIN_VALUE;
    int j = Integer.MAX_VALUE;
    int m = paramLayoutManager.getChildCount();
    byte b = 0;
    View view2 = null;
    View view1 = null;
    while (b < m) {
      int n;
      View view4;
      View view3 = paramLayoutManager.getChildAt(b);
      if (view3 == null) {
        n = j;
        view4 = view2;
      } else {
        int i2 = distanceToCenter(paramLayoutManager, view3, orientationHelper);
        int i1 = i;
        View view = view1;
        if (i2 <= 0) {
          i1 = i;
          view = view1;
          if (i2 > i) {
            view = view3;
            i1 = i2;
          } 
        } 
        i = i1;
        n = j;
        view4 = view2;
        view1 = view;
        if (i2 >= 0) {
          i = i1;
          n = j;
          view4 = view2;
          view1 = view;
          if (i2 < j) {
            view1 = view;
            view4 = view3;
            n = i2;
            i = i1;
          } 
        } 
      } 
      b++;
      j = n;
      view2 = view4;
    } 
    boolean bool = isForwardFling(paramLayoutManager, paramInt1, paramInt2);
    if (bool && view2 != null)
      return paramLayoutManager.getPosition(view2); 
    if (!bool && view1 != null)
      return paramLayoutManager.getPosition(view1); 
    if (bool)
      view2 = view1; 
    if (view2 == null)
      return -1; 
    paramInt2 = paramLayoutManager.getPosition(view2);
    if (isReverseLayout(paramLayoutManager) == bool) {
      paramInt1 = -1;
    } else {
      paramInt1 = 1;
    } 
    paramInt1 = paramInt2 + paramInt1;
    return (paramInt1 < 0 || paramInt1 >= k) ? -1 : paramInt1;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\recyclerview\widget\PagerSnapHelper.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */