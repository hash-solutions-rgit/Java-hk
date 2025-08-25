package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.Arrays;

public class GridLayoutManager extends LinearLayoutManager {
  private static final boolean DEBUG = false;
  
  public static final int DEFAULT_SPAN_COUNT = -1;
  
  private static final String TAG = "GridLayoutManager";
  
  int[] mCachedBorders;
  
  final Rect mDecorInsets = new Rect();
  
  boolean mPendingSpanCountChange = false;
  
  final SparseIntArray mPreLayoutSpanIndexCache = new SparseIntArray();
  
  final SparseIntArray mPreLayoutSpanSizeCache = new SparseIntArray();
  
  View[] mSet;
  
  int mSpanCount = -1;
  
  SpanSizeLookup mSpanSizeLookup = new DefaultSpanSizeLookup();
  
  private boolean mUsingSpansToEstimateScrollBarDimensions;
  
  public GridLayoutManager(Context paramContext, int paramInt) {
    super(paramContext);
    setSpanCount(paramInt);
  }
  
  public GridLayoutManager(Context paramContext, int paramInt1, int paramInt2, boolean paramBoolean) {
    super(paramContext, paramInt2, paramBoolean);
    setSpanCount(paramInt1);
  }
  
  public GridLayoutManager(Context paramContext, AttributeSet paramAttributeSet, int paramInt1, int paramInt2) {
    super(paramContext, paramAttributeSet, paramInt1, paramInt2);
    setSpanCount((getProperties(paramContext, paramAttributeSet, paramInt1, paramInt2)).spanCount);
  }
  
  private void assignSpans(RecyclerView.Recycler paramRecycler, RecyclerView.State paramState, int paramInt, boolean paramBoolean) {
    byte b;
    int j = 0;
    int i = -1;
    if (paramBoolean) {
      b = 1;
      boolean bool = false;
      i = paramInt;
      paramInt = bool;
    } else {
      paramInt--;
      b = -1;
    } 
    while (paramInt != i) {
      View view = this.mSet[paramInt];
      LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
      layoutParams.mSpanSize = getSpanSize(paramRecycler, paramState, getPosition(view));
      layoutParams.mSpanIndex = j;
      j += layoutParams.mSpanSize;
      paramInt += b;
    } 
  }
  
  private void cachePreLayoutSpanMapping() {
    int i = getChildCount();
    for (byte b = 0; b < i; b++) {
      LayoutParams layoutParams = (LayoutParams)getChildAt(b).getLayoutParams();
      int j = layoutParams.getViewLayoutPosition();
      this.mPreLayoutSpanSizeCache.put(j, layoutParams.getSpanSize());
      this.mPreLayoutSpanIndexCache.put(j, layoutParams.getSpanIndex());
    } 
  }
  
  private void calculateItemBorders(int paramInt) {
    this.mCachedBorders = calculateItemBorders(this.mCachedBorders, this.mSpanCount, paramInt);
  }
  
  static int[] calculateItemBorders(int[] paramArrayOfint, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: iconst_1
    //   1: istore #4
    //   3: aload_0
    //   4: ifnull -> 28
    //   7: aload_0
    //   8: arraylength
    //   9: iload_1
    //   10: iconst_1
    //   11: iadd
    //   12: if_icmpne -> 28
    //   15: aload_0
    //   16: astore #8
    //   18: aload_0
    //   19: aload_0
    //   20: arraylength
    //   21: iconst_1
    //   22: isub
    //   23: iaload
    //   24: iload_2
    //   25: if_icmpeq -> 35
    //   28: iload_1
    //   29: iconst_1
    //   30: iadd
    //   31: newarray int
    //   33: astore #8
    //   35: iconst_0
    //   36: istore #5
    //   38: aload #8
    //   40: iconst_0
    //   41: iconst_0
    //   42: iastore
    //   43: iload_2
    //   44: iload_1
    //   45: idiv
    //   46: istore #6
    //   48: iload_2
    //   49: iload_1
    //   50: irem
    //   51: istore #7
    //   53: iconst_0
    //   54: istore_3
    //   55: iload #5
    //   57: istore_2
    //   58: iload #4
    //   60: iload_1
    //   61: if_icmpgt -> 115
    //   64: iload_2
    //   65: iload #7
    //   67: iadd
    //   68: istore_2
    //   69: iload_2
    //   70: ifle -> 94
    //   73: iload_1
    //   74: iload_2
    //   75: isub
    //   76: iload #7
    //   78: if_icmpge -> 94
    //   81: iload #6
    //   83: iconst_1
    //   84: iadd
    //   85: istore #5
    //   87: iload_2
    //   88: iload_1
    //   89: isub
    //   90: istore_2
    //   91: goto -> 98
    //   94: iload #6
    //   96: istore #5
    //   98: iload_3
    //   99: iload #5
    //   101: iadd
    //   102: istore_3
    //   103: aload #8
    //   105: iload #4
    //   107: iload_3
    //   108: iastore
    //   109: iinc #4, 1
    //   112: goto -> 58
    //   115: aload #8
    //   117: areturn
  }
  
  private void clearPreLayoutSpanMappingCache() {
    this.mPreLayoutSpanSizeCache.clear();
    this.mPreLayoutSpanIndexCache.clear();
  }
  
  private int computeScrollOffsetWithSpanInfo(RecyclerView.State paramState) {
    if (getChildCount() != 0 && paramState.getItemCount() != 0) {
      ensureLayoutState();
      boolean bool = isSmoothScrollbarEnabled();
      View view1 = findFirstVisibleChildClosestToStart(bool ^ true, true);
      View view2 = findFirstVisibleChildClosestToEnd(bool ^ true, true);
      if (view1 != null && view2 != null) {
        int k = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(view1), this.mSpanCount);
        int j = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(view2), this.mSpanCount);
        int i = Math.min(k, j);
        j = Math.max(k, j);
        k = this.mSpanSizeLookup.getCachedSpanGroupIndex(paramState.getItemCount() - 1, this.mSpanCount);
        if (this.mShouldReverseLayout) {
          i = Math.max(0, k + 1 - j - 1);
        } else {
          i = Math.max(0, i);
        } 
        if (!bool)
          return i; 
        k = Math.abs(this.mOrientationHelper.getDecoratedEnd(view2) - this.mOrientationHelper.getDecoratedStart(view1));
        j = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(view1), this.mSpanCount);
        int m = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(view2), this.mSpanCount);
        float f = k / (m - j + 1);
        return Math.round(i * f + (this.mOrientationHelper.getStartAfterPadding() - this.mOrientationHelper.getDecoratedStart(view1)));
      } 
    } 
    return 0;
  }
  
  private int computeScrollRangeWithSpanInfo(RecyclerView.State paramState) {
    if (getChildCount() != 0 && paramState.getItemCount() != 0) {
      ensureLayoutState();
      View view2 = findFirstVisibleChildClosestToStart(isSmoothScrollbarEnabled() ^ true, true);
      View view1 = findFirstVisibleChildClosestToEnd(isSmoothScrollbarEnabled() ^ true, true);
      if (view2 != null && view1 != null) {
        if (!isSmoothScrollbarEnabled())
          return this.mSpanSizeLookup.getCachedSpanGroupIndex(paramState.getItemCount() - 1, this.mSpanCount) + 1; 
        int i = this.mOrientationHelper.getDecoratedEnd(view1);
        int n = this.mOrientationHelper.getDecoratedStart(view2);
        int k = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(view2), this.mSpanCount);
        int j = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(view1), this.mSpanCount);
        int m = this.mSpanSizeLookup.getCachedSpanGroupIndex(paramState.getItemCount() - 1, this.mSpanCount);
        return (int)((i - n) / (j - k + 1) * (m + 1));
      } 
    } 
    return 0;
  }
  
  private void ensureAnchorIsInCorrectSpan(RecyclerView.Recycler paramRecycler, RecyclerView.State paramState, LinearLayoutManager.AnchorInfo paramAnchorInfo, int paramInt) {
    if (paramInt == 1) {
      paramInt = 1;
    } else {
      paramInt = 0;
    } 
    int i = getSpanIndex(paramRecycler, paramState, paramAnchorInfo.mPosition);
    if (paramInt != 0) {
      while (i > 0 && paramAnchorInfo.mPosition > 0) {
        paramAnchorInfo.mPosition--;
        i = getSpanIndex(paramRecycler, paramState, paramAnchorInfo.mPosition);
      } 
    } else {
      int j = paramState.getItemCount();
      paramInt = paramAnchorInfo.mPosition;
      while (paramInt < j - 1) {
        int m = paramInt + 1;
        int k = getSpanIndex(paramRecycler, paramState, m);
        if (k > i) {
          paramInt = m;
          i = k;
        } 
      } 
      paramAnchorInfo.mPosition = paramInt;
    } 
  }
  
  private void ensureViewSet() {
    View[] arrayOfView = this.mSet;
    if (arrayOfView == null || arrayOfView.length != this.mSpanCount)
      this.mSet = new View[this.mSpanCount]; 
  }
  
  private int getSpanGroupIndex(RecyclerView.Recycler paramRecycler, RecyclerView.State paramState, int paramInt) {
    if (!paramState.isPreLayout())
      return this.mSpanSizeLookup.getCachedSpanGroupIndex(paramInt, this.mSpanCount); 
    int i = paramRecycler.convertPreLayoutPositionToPostLayout(paramInt);
    if (i == -1) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("Cannot find span size for pre layout position. ");
      stringBuilder.append(paramInt);
      Log.w("GridLayoutManager", stringBuilder.toString());
      return 0;
    } 
    return this.mSpanSizeLookup.getCachedSpanGroupIndex(i, this.mSpanCount);
  }
  
  private int getSpanIndex(RecyclerView.Recycler paramRecycler, RecyclerView.State paramState, int paramInt) {
    if (!paramState.isPreLayout())
      return this.mSpanSizeLookup.getCachedSpanIndex(paramInt, this.mSpanCount); 
    int i = this.mPreLayoutSpanIndexCache.get(paramInt, -1);
    if (i != -1)
      return i; 
    i = paramRecycler.convertPreLayoutPositionToPostLayout(paramInt);
    if (i == -1) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
      stringBuilder.append(paramInt);
      Log.w("GridLayoutManager", stringBuilder.toString());
      return 0;
    } 
    return this.mSpanSizeLookup.getCachedSpanIndex(i, this.mSpanCount);
  }
  
  private int getSpanSize(RecyclerView.Recycler paramRecycler, RecyclerView.State paramState, int paramInt) {
    if (!paramState.isPreLayout())
      return this.mSpanSizeLookup.getSpanSize(paramInt); 
    int i = this.mPreLayoutSpanSizeCache.get(paramInt, -1);
    if (i != -1)
      return i; 
    i = paramRecycler.convertPreLayoutPositionToPostLayout(paramInt);
    if (i == -1) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
      stringBuilder.append(paramInt);
      Log.w("GridLayoutManager", stringBuilder.toString());
      return 1;
    } 
    return this.mSpanSizeLookup.getSpanSize(i);
  }
  
  private void guessMeasurement(float paramFloat, int paramInt) {
    calculateItemBorders(Math.max(Math.round(paramFloat * this.mSpanCount), paramInt));
  }
  
  private void measureChild(View paramView, int paramInt, boolean paramBoolean) {
    LayoutParams layoutParams = (LayoutParams)paramView.getLayoutParams();
    Rect rect = layoutParams.mDecorInsets;
    int j = rect.top + rect.bottom + layoutParams.topMargin + layoutParams.bottomMargin;
    int i = rect.left + rect.right + layoutParams.leftMargin + layoutParams.rightMargin;
    int k = getSpaceForSpanRange(layoutParams.mSpanIndex, layoutParams.mSpanSize);
    if (this.mOrientation == 1) {
      i = getChildMeasureSpec(k, paramInt, i, layoutParams.width, false);
      paramInt = getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), getHeightMode(), j, layoutParams.height, true);
    } else {
      paramInt = getChildMeasureSpec(k, paramInt, j, layoutParams.height, false);
      i = getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), getWidthMode(), i, layoutParams.width, true);
    } 
    measureChildWithDecorationsAndMargin(paramView, i, paramInt, paramBoolean);
  }
  
  private void measureChildWithDecorationsAndMargin(View paramView, int paramInt1, int paramInt2, boolean paramBoolean) {
    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams)paramView.getLayoutParams();
    if (paramBoolean) {
      paramBoolean = shouldReMeasureChild(paramView, paramInt1, paramInt2, layoutParams);
    } else {
      paramBoolean = shouldMeasureChild(paramView, paramInt1, paramInt2, layoutParams);
    } 
    if (paramBoolean)
      paramView.measure(paramInt1, paramInt2); 
  }
  
  private void updateMeasurements() {
    int i;
    int j;
    if (getOrientation() == 1) {
      i = getWidth() - getPaddingRight();
      j = getPaddingLeft();
    } else {
      i = getHeight() - getPaddingBottom();
      j = getPaddingTop();
    } 
    calculateItemBorders(i - j);
  }
  
  public boolean checkLayoutParams(RecyclerView.LayoutParams paramLayoutParams) {
    return paramLayoutParams instanceof LayoutParams;
  }
  
  void collectPrefetchPositionsForLayoutState(RecyclerView.State paramState, LinearLayoutManager.LayoutState paramLayoutState, RecyclerView.LayoutManager.LayoutPrefetchRegistry paramLayoutPrefetchRegistry) {
    int i = this.mSpanCount;
    for (byte b = 0; b < this.mSpanCount && paramLayoutState.hasMore(paramState) && i > 0; b++) {
      int j = paramLayoutState.mCurrentPosition;
      paramLayoutPrefetchRegistry.addPosition(j, Math.max(0, paramLayoutState.mScrollingOffset));
      i -= this.mSpanSizeLookup.getSpanSize(j);
      paramLayoutState.mCurrentPosition += paramLayoutState.mItemDirection;
    } 
  }
  
  public int computeHorizontalScrollOffset(RecyclerView.State paramState) {
    return this.mUsingSpansToEstimateScrollBarDimensions ? computeScrollOffsetWithSpanInfo(paramState) : super.computeHorizontalScrollOffset(paramState);
  }
  
  public int computeHorizontalScrollRange(RecyclerView.State paramState) {
    return this.mUsingSpansToEstimateScrollBarDimensions ? computeScrollRangeWithSpanInfo(paramState) : super.computeHorizontalScrollRange(paramState);
  }
  
  public int computeVerticalScrollOffset(RecyclerView.State paramState) {
    return this.mUsingSpansToEstimateScrollBarDimensions ? computeScrollOffsetWithSpanInfo(paramState) : super.computeVerticalScrollOffset(paramState);
  }
  
  public int computeVerticalScrollRange(RecyclerView.State paramState) {
    return this.mUsingSpansToEstimateScrollBarDimensions ? computeScrollRangeWithSpanInfo(paramState) : super.computeVerticalScrollRange(paramState);
  }
  
  View findReferenceChild(RecyclerView.Recycler paramRecycler, RecyclerView.State paramState, int paramInt1, int paramInt2, int paramInt3) {
    byte b;
    ensureLayoutState();
    int j = this.mOrientationHelper.getStartAfterPadding();
    int i = this.mOrientationHelper.getEndAfterPadding();
    if (paramInt2 > paramInt1) {
      b = 1;
    } else {
      b = -1;
    } 
    View view2 = null;
    View view1;
    for (view1 = null; paramInt1 != paramInt2; view1 = view3) {
      View view5 = getChildAt(paramInt1);
      int k = getPosition(view5);
      View view4 = view2;
      View view3 = view1;
      if (k >= 0) {
        view4 = view2;
        view3 = view1;
        if (k < paramInt3)
          if (getSpanIndex(paramRecycler, paramState, k) != 0) {
            view4 = view2;
            view3 = view1;
          } else if (((RecyclerView.LayoutParams)view5.getLayoutParams()).isItemRemoved()) {
            view4 = view2;
            view3 = view1;
            if (view1 == null) {
              view3 = view5;
              view4 = view2;
            } 
          } else if (this.mOrientationHelper.getDecoratedStart(view5) >= i || this.mOrientationHelper.getDecoratedEnd(view5) < j) {
            view4 = view2;
            view3 = view1;
            if (view2 == null) {
              view4 = view5;
              view3 = view1;
            } 
          } else {
            return view5;
          }  
      } 
      paramInt1 += b;
      view2 = view4;
    } 
    if (view2 == null)
      view2 = view1; 
    return view2;
  }
  
  public RecyclerView.LayoutParams generateDefaultLayoutParams() {
    return (this.mOrientation == 0) ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
  }
  
  public RecyclerView.LayoutParams generateLayoutParams(Context paramContext, AttributeSet paramAttributeSet) {
    return new LayoutParams(paramContext, paramAttributeSet);
  }
  
  public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams paramLayoutParams) {
    return (paramLayoutParams instanceof ViewGroup.MarginLayoutParams) ? new LayoutParams((ViewGroup.MarginLayoutParams)paramLayoutParams) : new LayoutParams(paramLayoutParams);
  }
  
  public int getColumnCountForAccessibility(RecyclerView.Recycler paramRecycler, RecyclerView.State paramState) {
    return (this.mOrientation == 1) ? this.mSpanCount : ((paramState.getItemCount() < 1) ? 0 : (getSpanGroupIndex(paramRecycler, paramState, paramState.getItemCount() - 1) + 1));
  }
  
  public int getRowCountForAccessibility(RecyclerView.Recycler paramRecycler, RecyclerView.State paramState) {
    return (this.mOrientation == 0) ? this.mSpanCount : ((paramState.getItemCount() < 1) ? 0 : (getSpanGroupIndex(paramRecycler, paramState, paramState.getItemCount() - 1) + 1));
  }
  
  int getSpaceForSpanRange(int paramInt1, int paramInt2) {
    if (this.mOrientation == 1 && isLayoutRTL()) {
      int[] arrayOfInt1 = this.mCachedBorders;
      int i = this.mSpanCount;
      return arrayOfInt1[i - paramInt1] - arrayOfInt1[i - paramInt1 - paramInt2];
    } 
    int[] arrayOfInt = this.mCachedBorders;
    return arrayOfInt[paramInt2 + paramInt1] - arrayOfInt[paramInt1];
  }
  
  public int getSpanCount() {
    return this.mSpanCount;
  }
  
  public SpanSizeLookup getSpanSizeLookup() {
    return this.mSpanSizeLookup;
  }
  
  public boolean isUsingSpansToEstimateScrollbarDimensions() {
    return this.mUsingSpansToEstimateScrollBarDimensions;
  }
  
  void layoutChunk(RecyclerView.Recycler paramRecycler, RecyclerView.State paramState, LinearLayoutManager.LayoutState paramLayoutState, LinearLayoutManager.LayoutChunkResult paramLayoutChunkResult) {
    StringBuilder stringBuilder;
    int k;
    int m;
    boolean bool;
    int n = this.mOrientationHelper.getModeInOther();
    if (n != 1073741824) {
      k = 1;
    } else {
      k = 0;
    } 
    if (getChildCount() > 0) {
      m = this.mCachedBorders[this.mSpanCount];
    } else {
      m = 0;
    } 
    if (k)
      updateMeasurements(); 
    if (paramLayoutState.mItemDirection == 1) {
      bool = true;
    } else {
      bool = false;
    } 
    int i = this.mSpanCount;
    if (!bool)
      i = getSpanIndex(paramRecycler, paramState, paramLayoutState.mCurrentPosition) + getSpanSize(paramRecycler, paramState, paramLayoutState.mCurrentPosition); 
    byte b1 = 0;
    while (b1 < this.mSpanCount && paramLayoutState.hasMore(paramState) && i > 0) {
      int i1 = paramLayoutState.mCurrentPosition;
      int i2 = getSpanSize(paramRecycler, paramState, i1);
      if (i2 <= this.mSpanCount) {
        i -= i2;
        if (i < 0)
          break; 
        View view = paramLayoutState.next(paramRecycler);
        if (view == null)
          break; 
        this.mSet[b1] = view;
        b1++;
        continue;
      } 
      stringBuilder = new StringBuilder();
      stringBuilder.append("Item at position ");
      stringBuilder.append(i1);
      stringBuilder.append(" requires ");
      stringBuilder.append(i2);
      stringBuilder.append(" spans but GridLayoutManager has only ");
      stringBuilder.append(this.mSpanCount);
      stringBuilder.append(" spans.");
      throw new IllegalArgumentException(stringBuilder.toString());
    } 
    if (b1 == 0) {
      paramLayoutChunkResult.mFinished = true;
      return;
    } 
    float f = 0.0F;
    assignSpans((RecyclerView.Recycler)stringBuilder, paramState, b1, bool);
    int j = 0;
    i = 0;
    while (j < b1) {
      View view = this.mSet[j];
      if (paramLayoutState.mScrapList == null) {
        if (bool) {
          addView(view);
        } else {
          addView(view, 0);
        } 
      } else if (bool) {
        addDisappearingView(view);
      } else {
        addDisappearingView(view, 0);
      } 
      calculateItemDecorationsForChild(view, this.mDecorInsets);
      measureChild(view, n, false);
      int i2 = this.mOrientationHelper.getDecoratedMeasurement(view);
      int i1 = i;
      if (i2 > i)
        i1 = i2; 
      LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
      float f2 = this.mOrientationHelper.getDecoratedMeasurementInOther(view) * 1.0F / layoutParams.mSpanSize;
      float f1 = f;
      if (f2 > f)
        f1 = f2; 
      j++;
      i = i1;
      f = f1;
    } 
    j = i;
    if (k) {
      guessMeasurement(f, m);
      k = 0;
      i = 0;
      while (true) {
        j = i;
        if (k < b1) {
          View view = this.mSet[k];
          measureChild(view, 1073741824, true);
          m = this.mOrientationHelper.getDecoratedMeasurement(view);
          j = i;
          if (m > i)
            j = m; 
          k++;
          i = j;
          continue;
        } 
        break;
      } 
    } 
    for (i = 0; i < b1; i++) {
      View view = this.mSet[i];
      if (this.mOrientationHelper.getDecoratedMeasurement(view) != j) {
        LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
        Rect rect = layoutParams.mDecorInsets;
        m = rect.top + rect.bottom + layoutParams.topMargin + layoutParams.bottomMargin;
        k = rect.left + rect.right + layoutParams.leftMargin + layoutParams.rightMargin;
        int i1 = getSpaceForSpanRange(layoutParams.mSpanIndex, layoutParams.mSpanSize);
        if (this.mOrientation == 1) {
          k = getChildMeasureSpec(i1, 1073741824, k, layoutParams.width, false);
          m = View.MeasureSpec.makeMeasureSpec(j - m, 1073741824);
        } else {
          k = View.MeasureSpec.makeMeasureSpec(j - k, 1073741824);
          m = getChildMeasureSpec(i1, 1073741824, m, layoutParams.height, false);
        } 
        measureChildWithDecorationsAndMargin(view, k, m, true);
      } 
    } 
    byte b2 = 0;
    paramLayoutChunkResult.mConsumed = j;
    if (this.mOrientation == 1) {
      if (paramLayoutState.mLayoutDirection == -1) {
        i = paramLayoutState.mOffset;
        j = i - j;
      } else {
        k = paramLayoutState.mOffset;
        i = k;
        k = j + k;
        j = i;
        i = k;
      } 
      m = 0;
      k = 0;
    } else if (paramLayoutState.mLayoutDirection == -1) {
      m = paramLayoutState.mOffset;
      k = m - j;
      j = 0;
      i = 0;
    } else {
      k = paramLayoutState.mOffset;
      m = j + k;
      i = 0;
      j = 0;
    } 
    while (true) {
      View view;
      if (b2 < b1) {
        int i1;
        view = this.mSet[b2];
        LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
        if (this.mOrientation == 1) {
          if (isLayoutRTL()) {
            m = getPaddingLeft() + this.mCachedBorders[this.mSpanCount - layoutParams.mSpanIndex];
            k = m - this.mOrientationHelper.getDecoratedMeasurementInOther(view);
            i1 = j;
          } else {
            k = getPaddingLeft() + this.mCachedBorders[layoutParams.mSpanIndex];
            m = this.mOrientationHelper.getDecoratedMeasurementInOther(view);
            i1 = k;
            m += k;
            k = j;
            j = i1;
            layoutDecoratedWithMargins(view, j, k, m, i);
          } 
        } else {
          i = getPaddingTop() + this.mCachedBorders[layoutParams.mSpanIndex];
          j = this.mOrientationHelper.getDecoratedMeasurementInOther(view);
          i1 = i;
          i = j + i;
        } 
        j = k;
        k = i1;
      } else {
        break;
      } 
      layoutDecoratedWithMargins(view, j, k, m, i);
    } 
    Arrays.fill((Object[])this.mSet, (Object)null);
  }
  
  void onAnchorReady(RecyclerView.Recycler paramRecycler, RecyclerView.State paramState, LinearLayoutManager.AnchorInfo paramAnchorInfo, int paramInt) {
    super.onAnchorReady(paramRecycler, paramState, paramAnchorInfo, paramInt);
    updateMeasurements();
    if (paramState.getItemCount() > 0 && !paramState.isPreLayout())
      ensureAnchorIsInCorrectSpan(paramRecycler, paramState, paramAnchorInfo, paramInt); 
    ensureViewSet();
  }
  
  public View onFocusSearchFailed(View paramView, int paramInt, RecyclerView.Recycler paramRecycler, RecyclerView.State paramState) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: invokevirtual findContainingItemView : (Landroid/view/View;)Landroid/view/View;
    //   5: astore #22
    //   7: aconst_null
    //   8: astore #21
    //   10: aload #22
    //   12: ifnonnull -> 17
    //   15: aconst_null
    //   16: areturn
    //   17: aload #22
    //   19: invokevirtual getLayoutParams : ()Landroid/view/ViewGroup$LayoutParams;
    //   22: checkcast androidx/recyclerview/widget/GridLayoutManager$LayoutParams
    //   25: astore #23
    //   27: aload #23
    //   29: getfield mSpanIndex : I
    //   32: istore #14
    //   34: aload #23
    //   36: getfield mSpanIndex : I
    //   39: aload #23
    //   41: getfield mSpanSize : I
    //   44: iadd
    //   45: istore #15
    //   47: aload_0
    //   48: aload_1
    //   49: iload_2
    //   50: aload_3
    //   51: aload #4
    //   53: invokespecial onFocusSearchFailed : (Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Landroid/view/View;
    //   56: ifnonnull -> 61
    //   59: aconst_null
    //   60: areturn
    //   61: aload_0
    //   62: iload_2
    //   63: invokevirtual convertFocusDirectionToLayoutDirection : (I)I
    //   66: iconst_1
    //   67: if_icmpne -> 76
    //   70: iconst_1
    //   71: istore #20
    //   73: goto -> 79
    //   76: iconst_0
    //   77: istore #20
    //   79: iload #20
    //   81: aload_0
    //   82: getfield mShouldReverseLayout : Z
    //   85: if_icmpeq -> 93
    //   88: iconst_1
    //   89: istore_2
    //   90: goto -> 95
    //   93: iconst_0
    //   94: istore_2
    //   95: iload_2
    //   96: ifeq -> 115
    //   99: aload_0
    //   100: invokevirtual getChildCount : ()I
    //   103: iconst_1
    //   104: isub
    //   105: istore_2
    //   106: iconst_m1
    //   107: istore #6
    //   109: iconst_m1
    //   110: istore #8
    //   112: goto -> 126
    //   115: aload_0
    //   116: invokevirtual getChildCount : ()I
    //   119: istore #6
    //   121: iconst_1
    //   122: istore #8
    //   124: iconst_0
    //   125: istore_2
    //   126: aload_0
    //   127: getfield mOrientation : I
    //   130: iconst_1
    //   131: if_icmpne -> 147
    //   134: aload_0
    //   135: invokevirtual isLayoutRTL : ()Z
    //   138: ifeq -> 147
    //   141: iconst_1
    //   142: istore #9
    //   144: goto -> 150
    //   147: iconst_0
    //   148: istore #9
    //   150: aload_0
    //   151: aload_3
    //   152: aload #4
    //   154: iload_2
    //   155: invokespecial getSpanGroupIndex : (Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;I)I
    //   158: istore #16
    //   160: iconst_m1
    //   161: istore #12
    //   163: iconst_m1
    //   164: istore #10
    //   166: iconst_0
    //   167: istore #7
    //   169: iconst_0
    //   170: istore #5
    //   172: iload_2
    //   173: istore #11
    //   175: aconst_null
    //   176: astore_1
    //   177: iload #10
    //   179: istore_2
    //   180: iload #6
    //   182: istore #10
    //   184: iload #7
    //   186: istore #6
    //   188: iload #11
    //   190: iload #10
    //   192: if_icmpeq -> 562
    //   195: aload_0
    //   196: aload_3
    //   197: aload #4
    //   199: iload #11
    //   201: invokespecial getSpanGroupIndex : (Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;I)I
    //   204: istore #7
    //   206: aload_0
    //   207: iload #11
    //   209: invokevirtual getChildAt : (I)Landroid/view/View;
    //   212: astore #23
    //   214: aload #23
    //   216: aload #22
    //   218: if_acmpne -> 224
    //   221: goto -> 562
    //   224: aload #23
    //   226: invokevirtual hasFocusable : ()Z
    //   229: ifeq -> 250
    //   232: iload #7
    //   234: iload #16
    //   236: if_icmpeq -> 250
    //   239: aload #21
    //   241: ifnull -> 247
    //   244: goto -> 562
    //   247: goto -> 552
    //   250: aload #23
    //   252: invokevirtual getLayoutParams : ()Landroid/view/ViewGroup$LayoutParams;
    //   255: checkcast androidx/recyclerview/widget/GridLayoutManager$LayoutParams
    //   258: astore #24
    //   260: aload #24
    //   262: getfield mSpanIndex : I
    //   265: istore #17
    //   267: aload #24
    //   269: getfield mSpanIndex : I
    //   272: aload #24
    //   274: getfield mSpanSize : I
    //   277: iadd
    //   278: istore #18
    //   280: aload #23
    //   282: invokevirtual hasFocusable : ()Z
    //   285: ifeq -> 305
    //   288: iload #17
    //   290: iload #14
    //   292: if_icmpne -> 305
    //   295: iload #18
    //   297: iload #15
    //   299: if_icmpne -> 305
    //   302: aload #23
    //   304: areturn
    //   305: aload #23
    //   307: invokevirtual hasFocusable : ()Z
    //   310: ifeq -> 318
    //   313: aload #21
    //   315: ifnull -> 330
    //   318: aload #23
    //   320: invokevirtual hasFocusable : ()Z
    //   323: ifne -> 336
    //   326: aload_1
    //   327: ifnonnull -> 336
    //   330: iconst_1
    //   331: istore #7
    //   333: goto -> 479
    //   336: iload #17
    //   338: iload #14
    //   340: invokestatic max : (II)I
    //   343: istore #7
    //   345: iload #18
    //   347: iload #15
    //   349: invokestatic min : (II)I
    //   352: iload #7
    //   354: isub
    //   355: istore #19
    //   357: aload #23
    //   359: invokevirtual hasFocusable : ()Z
    //   362: ifeq -> 408
    //   365: iload #19
    //   367: iload #6
    //   369: if_icmple -> 375
    //   372: goto -> 330
    //   375: iload #19
    //   377: iload #6
    //   379: if_icmpne -> 476
    //   382: iload #17
    //   384: iload #12
    //   386: if_icmple -> 395
    //   389: iconst_1
    //   390: istore #7
    //   392: goto -> 398
    //   395: iconst_0
    //   396: istore #7
    //   398: iload #9
    //   400: iload #7
    //   402: if_icmpne -> 476
    //   405: goto -> 330
    //   408: aload #21
    //   410: ifnonnull -> 476
    //   413: iconst_1
    //   414: istore #13
    //   416: iconst_1
    //   417: istore #7
    //   419: aload_0
    //   420: aload #23
    //   422: iconst_0
    //   423: iconst_1
    //   424: invokevirtual isViewPartiallyVisible : (Landroid/view/View;ZZ)Z
    //   427: ifeq -> 476
    //   430: iload #19
    //   432: iload #5
    //   434: if_icmple -> 444
    //   437: iload #13
    //   439: istore #7
    //   441: goto -> 479
    //   444: iload #19
    //   446: iload #5
    //   448: if_icmpne -> 473
    //   451: iload #17
    //   453: iload_2
    //   454: if_icmple -> 460
    //   457: goto -> 463
    //   460: iconst_0
    //   461: istore #7
    //   463: iload #9
    //   465: iload #7
    //   467: if_icmpne -> 476
    //   470: goto -> 330
    //   473: goto -> 476
    //   476: iconst_0
    //   477: istore #7
    //   479: iload #7
    //   481: ifeq -> 552
    //   484: aload #23
    //   486: invokevirtual hasFocusable : ()Z
    //   489: ifeq -> 523
    //   492: aload #24
    //   494: getfield mSpanIndex : I
    //   497: istore #12
    //   499: iload #18
    //   501: iload #15
    //   503: invokestatic min : (II)I
    //   506: iload #17
    //   508: iload #14
    //   510: invokestatic max : (II)I
    //   513: isub
    //   514: istore #6
    //   516: aload #23
    //   518: astore #21
    //   520: goto -> 552
    //   523: aload #24
    //   525: getfield mSpanIndex : I
    //   528: istore_2
    //   529: iload #18
    //   531: iload #15
    //   533: invokestatic min : (II)I
    //   536: iload #17
    //   538: iload #14
    //   540: invokestatic max : (II)I
    //   543: isub
    //   544: istore #5
    //   546: aload #23
    //   548: astore_1
    //   549: goto -> 552
    //   552: iload #11
    //   554: iload #8
    //   556: iadd
    //   557: istore #11
    //   559: goto -> 188
    //   562: aload #21
    //   564: ifnull -> 573
    //   567: aload #21
    //   569: astore_1
    //   570: goto -> 573
    //   573: aload_1
    //   574: areturn
  }
  
  public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Recycler paramRecycler, RecyclerView.State paramState, View paramView, AccessibilityNodeInfoCompat paramAccessibilityNodeInfoCompat) {
    ViewGroup.LayoutParams layoutParams1 = paramView.getLayoutParams();
    if (!(layoutParams1 instanceof LayoutParams)) {
      onInitializeAccessibilityNodeInfoForItem(paramView, paramAccessibilityNodeInfoCompat);
      return;
    } 
    LayoutParams layoutParams = (LayoutParams)layoutParams1;
    int i = getSpanGroupIndex(paramRecycler, paramState, layoutParams.getViewLayoutPosition());
    if (this.mOrientation == 0) {
      paramAccessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(layoutParams.getSpanIndex(), layoutParams.getSpanSize(), i, 1, false, false));
    } else {
      paramAccessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(i, 1, layoutParams.getSpanIndex(), layoutParams.getSpanSize(), false, false));
    } 
  }
  
  public void onItemsAdded(RecyclerView paramRecyclerView, int paramInt1, int paramInt2) {
    this.mSpanSizeLookup.invalidateSpanIndexCache();
    this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
  }
  
  public void onItemsChanged(RecyclerView paramRecyclerView) {
    this.mSpanSizeLookup.invalidateSpanIndexCache();
    this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
  }
  
  public void onItemsMoved(RecyclerView paramRecyclerView, int paramInt1, int paramInt2, int paramInt3) {
    this.mSpanSizeLookup.invalidateSpanIndexCache();
    this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
  }
  
  public void onItemsRemoved(RecyclerView paramRecyclerView, int paramInt1, int paramInt2) {
    this.mSpanSizeLookup.invalidateSpanIndexCache();
    this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
  }
  
  public void onItemsUpdated(RecyclerView paramRecyclerView, int paramInt1, int paramInt2, Object paramObject) {
    this.mSpanSizeLookup.invalidateSpanIndexCache();
    this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
  }
  
  public void onLayoutChildren(RecyclerView.Recycler paramRecycler, RecyclerView.State paramState) {
    if (paramState.isPreLayout())
      cachePreLayoutSpanMapping(); 
    super.onLayoutChildren(paramRecycler, paramState);
    clearPreLayoutSpanMappingCache();
  }
  
  public void onLayoutCompleted(RecyclerView.State paramState) {
    super.onLayoutCompleted(paramState);
    this.mPendingSpanCountChange = false;
  }
  
  public int scrollHorizontallyBy(int paramInt, RecyclerView.Recycler paramRecycler, RecyclerView.State paramState) {
    updateMeasurements();
    ensureViewSet();
    return super.scrollHorizontallyBy(paramInt, paramRecycler, paramState);
  }
  
  public int scrollVerticallyBy(int paramInt, RecyclerView.Recycler paramRecycler, RecyclerView.State paramState) {
    updateMeasurements();
    ensureViewSet();
    return super.scrollVerticallyBy(paramInt, paramRecycler, paramState);
  }
  
  public void setMeasuredDimension(Rect paramRect, int paramInt1, int paramInt2) {
    int[] arrayOfInt;
    if (this.mCachedBorders == null)
      super.setMeasuredDimension(paramRect, paramInt1, paramInt2); 
    int i = getPaddingLeft() + getPaddingRight();
    int j = getPaddingTop() + getPaddingBottom();
    if (this.mOrientation == 1) {
      paramInt2 = chooseSize(paramInt2, paramRect.height() + j, getMinimumHeight());
      arrayOfInt = this.mCachedBorders;
      i = chooseSize(paramInt1, arrayOfInt[arrayOfInt.length - 1] + i, getMinimumWidth());
      paramInt1 = paramInt2;
      paramInt2 = i;
    } else {
      paramInt1 = chooseSize(paramInt1, arrayOfInt.width() + i, getMinimumWidth());
      arrayOfInt = this.mCachedBorders;
      i = chooseSize(paramInt2, arrayOfInt[arrayOfInt.length - 1] + j, getMinimumHeight());
      paramInt2 = paramInt1;
      paramInt1 = i;
    } 
    setMeasuredDimension(paramInt2, paramInt1);
  }
  
  public void setSpanCount(int paramInt) {
    if (paramInt == this.mSpanCount)
      return; 
    this.mPendingSpanCountChange = true;
    if (paramInt >= 1) {
      this.mSpanCount = paramInt;
      this.mSpanSizeLookup.invalidateSpanIndexCache();
      requestLayout();
      return;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Span count should be at least 1. Provided ");
    stringBuilder.append(paramInt);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public void setSpanSizeLookup(SpanSizeLookup paramSpanSizeLookup) {
    this.mSpanSizeLookup = paramSpanSizeLookup;
  }
  
  public void setStackFromEnd(boolean paramBoolean) {
    if (!paramBoolean) {
      super.setStackFromEnd(false);
      return;
    } 
    throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
  }
  
  public void setUsingSpansToEstimateScrollbarDimensions(boolean paramBoolean) {
    this.mUsingSpansToEstimateScrollBarDimensions = paramBoolean;
  }
  
  public boolean supportsPredictiveItemAnimations() {
    boolean bool;
    if (this.mPendingSavedState == null && !this.mPendingSpanCountChange) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public static final class DefaultSpanSizeLookup extends SpanSizeLookup {
    public int getSpanIndex(int param1Int1, int param1Int2) {
      return param1Int1 % param1Int2;
    }
    
    public int getSpanSize(int param1Int) {
      return 1;
    }
  }
  
  public static class LayoutParams extends RecyclerView.LayoutParams {
    public static final int INVALID_SPAN_ID = -1;
    
    int mSpanIndex = -1;
    
    int mSpanSize = 0;
    
    public LayoutParams(int param1Int1, int param1Int2) {
      super(param1Int1, param1Int2);
    }
    
    public LayoutParams(Context param1Context, AttributeSet param1AttributeSet) {
      super(param1Context, param1AttributeSet);
    }
    
    public LayoutParams(ViewGroup.LayoutParams param1LayoutParams) {
      super(param1LayoutParams);
    }
    
    public LayoutParams(ViewGroup.MarginLayoutParams param1MarginLayoutParams) {
      super(param1MarginLayoutParams);
    }
    
    public LayoutParams(RecyclerView.LayoutParams param1LayoutParams) {
      super(param1LayoutParams);
    }
    
    public int getSpanIndex() {
      return this.mSpanIndex;
    }
    
    public int getSpanSize() {
      return this.mSpanSize;
    }
  }
  
  public static abstract class SpanSizeLookup {
    private boolean mCacheSpanGroupIndices = false;
    
    private boolean mCacheSpanIndices = false;
    
    final SparseIntArray mSpanGroupIndexCache = new SparseIntArray();
    
    final SparseIntArray mSpanIndexCache = new SparseIntArray();
    
    static int findFirstKeyLessThan(SparseIntArray param1SparseIntArray, int param1Int) {
      int j = param1SparseIntArray.size() - 1;
      int i = 0;
      while (i <= j) {
        int k = i + j >>> 1;
        if (param1SparseIntArray.keyAt(k) < param1Int) {
          i = k + 1;
          continue;
        } 
        j = k - 1;
      } 
      param1Int = i - 1;
      return (param1Int >= 0 && param1Int < param1SparseIntArray.size()) ? param1SparseIntArray.keyAt(param1Int) : -1;
    }
    
    int getCachedSpanGroupIndex(int param1Int1, int param1Int2) {
      if (!this.mCacheSpanGroupIndices)
        return getSpanGroupIndex(param1Int1, param1Int2); 
      int i = this.mSpanGroupIndexCache.get(param1Int1, -1);
      if (i != -1)
        return i; 
      param1Int2 = getSpanGroupIndex(param1Int1, param1Int2);
      this.mSpanGroupIndexCache.put(param1Int1, param1Int2);
      return param1Int2;
    }
    
    int getCachedSpanIndex(int param1Int1, int param1Int2) {
      if (!this.mCacheSpanIndices)
        return getSpanIndex(param1Int1, param1Int2); 
      int i = this.mSpanIndexCache.get(param1Int1, -1);
      if (i != -1)
        return i; 
      param1Int2 = getSpanIndex(param1Int1, param1Int2);
      this.mSpanIndexCache.put(param1Int1, param1Int2);
      return param1Int2;
    }
    
    public int getSpanGroupIndex(int param1Int1, int param1Int2) {
      // Byte code:
      //   0: aload_0
      //   1: getfield mCacheSpanGroupIndices : Z
      //   4: ifeq -> 82
      //   7: aload_0
      //   8: getfield mSpanGroupIndexCache : Landroid/util/SparseIntArray;
      //   11: iload_1
      //   12: invokestatic findFirstKeyLessThan : (Landroid/util/SparseIntArray;I)I
      //   15: istore_3
      //   16: iload_3
      //   17: iconst_m1
      //   18: if_icmpeq -> 82
      //   21: aload_0
      //   22: getfield mSpanGroupIndexCache : Landroid/util/SparseIntArray;
      //   25: iload_3
      //   26: invokevirtual get : (I)I
      //   29: istore #7
      //   31: iload_3
      //   32: iconst_1
      //   33: iadd
      //   34: istore #6
      //   36: aload_0
      //   37: iload_3
      //   38: iload_2
      //   39: invokevirtual getCachedSpanIndex : (II)I
      //   42: aload_0
      //   43: iload_3
      //   44: invokevirtual getSpanSize : (I)I
      //   47: iadd
      //   48: istore #8
      //   50: iload #7
      //   52: istore_3
      //   53: iload #6
      //   55: istore #5
      //   57: iload #8
      //   59: istore #4
      //   61: iload #8
      //   63: iload_2
      //   64: if_icmpne -> 91
      //   67: iload #7
      //   69: iconst_1
      //   70: iadd
      //   71: istore_3
      //   72: iconst_0
      //   73: istore #4
      //   75: iload #6
      //   77: istore #5
      //   79: goto -> 91
      //   82: iconst_0
      //   83: istore_3
      //   84: iconst_0
      //   85: istore #5
      //   87: iload #5
      //   89: istore #4
      //   91: aload_0
      //   92: iload_1
      //   93: invokevirtual getSpanSize : (I)I
      //   96: istore #9
      //   98: iload #4
      //   100: istore #7
      //   102: iload #5
      //   104: istore #6
      //   106: iload_3
      //   107: istore #4
      //   109: iload #6
      //   111: iload_1
      //   112: if_icmpge -> 182
      //   115: aload_0
      //   116: iload #6
      //   118: invokevirtual getSpanSize : (I)I
      //   121: istore #8
      //   123: iload #7
      //   125: iload #8
      //   127: iadd
      //   128: istore #7
      //   130: iload #7
      //   132: iload_2
      //   133: if_icmpne -> 147
      //   136: iload #4
      //   138: iconst_1
      //   139: iadd
      //   140: istore #5
      //   142: iconst_0
      //   143: istore_3
      //   144: goto -> 169
      //   147: iload #4
      //   149: istore #5
      //   151: iload #7
      //   153: istore_3
      //   154: iload #7
      //   156: iload_2
      //   157: if_icmple -> 169
      //   160: iload #4
      //   162: iconst_1
      //   163: iadd
      //   164: istore #5
      //   166: iload #8
      //   168: istore_3
      //   169: iinc #6, 1
      //   172: iload #5
      //   174: istore #4
      //   176: iload_3
      //   177: istore #7
      //   179: goto -> 109
      //   182: iload #4
      //   184: istore_1
      //   185: iload #7
      //   187: iload #9
      //   189: iadd
      //   190: iload_2
      //   191: if_icmple -> 199
      //   194: iload #4
      //   196: iconst_1
      //   197: iadd
      //   198: istore_1
      //   199: iload_1
      //   200: ireturn
    }
    
    public int getSpanIndex(int param1Int1, int param1Int2) {
      // Byte code:
      //   0: aload_0
      //   1: iload_1
      //   2: invokevirtual getSpanSize : (I)I
      //   5: istore #8
      //   7: iload #8
      //   9: iload_2
      //   10: if_icmpne -> 15
      //   13: iconst_0
      //   14: ireturn
      //   15: aload_0
      //   16: getfield mCacheSpanIndices : Z
      //   19: ifeq -> 57
      //   22: aload_0
      //   23: getfield mSpanIndexCache : Landroid/util/SparseIntArray;
      //   26: iload_1
      //   27: invokestatic findFirstKeyLessThan : (Landroid/util/SparseIntArray;I)I
      //   30: istore #5
      //   32: iload #5
      //   34: iflt -> 57
      //   37: aload_0
      //   38: getfield mSpanIndexCache : Landroid/util/SparseIntArray;
      //   41: iload #5
      //   43: invokevirtual get : (I)I
      //   46: aload_0
      //   47: iload #5
      //   49: invokevirtual getSpanSize : (I)I
      //   52: iadd
      //   53: istore_3
      //   54: goto -> 117
      //   57: iconst_0
      //   58: istore #4
      //   60: iconst_0
      //   61: istore_3
      //   62: iload #4
      //   64: iload_1
      //   65: if_icmpge -> 126
      //   68: aload_0
      //   69: iload #4
      //   71: invokevirtual getSpanSize : (I)I
      //   74: istore #6
      //   76: iload_3
      //   77: iload #6
      //   79: iadd
      //   80: istore #7
      //   82: iload #7
      //   84: iload_2
      //   85: if_icmpne -> 97
      //   88: iconst_0
      //   89: istore_3
      //   90: iload #4
      //   92: istore #5
      //   94: goto -> 117
      //   97: iload #4
      //   99: istore #5
      //   101: iload #7
      //   103: istore_3
      //   104: iload #7
      //   106: iload_2
      //   107: if_icmple -> 117
      //   110: iload #6
      //   112: istore_3
      //   113: iload #4
      //   115: istore #5
      //   117: iload #5
      //   119: iconst_1
      //   120: iadd
      //   121: istore #4
      //   123: goto -> 62
      //   126: iload #8
      //   128: iload_3
      //   129: iadd
      //   130: iload_2
      //   131: if_icmpgt -> 136
      //   134: iload_3
      //   135: ireturn
      //   136: iconst_0
      //   137: ireturn
    }
    
    public abstract int getSpanSize(int param1Int);
    
    public void invalidateSpanGroupIndexCache() {
      this.mSpanGroupIndexCache.clear();
    }
    
    public void invalidateSpanIndexCache() {
      this.mSpanIndexCache.clear();
    }
    
    public boolean isSpanGroupIndexCacheEnabled() {
      return this.mCacheSpanGroupIndices;
    }
    
    public boolean isSpanIndexCacheEnabled() {
      return this.mCacheSpanIndices;
    }
    
    public void setSpanGroupIndexCacheEnabled(boolean param1Boolean) {
      if (!param1Boolean)
        this.mSpanGroupIndexCache.clear(); 
      this.mCacheSpanGroupIndices = param1Boolean;
    }
    
    public void setSpanIndexCacheEnabled(boolean param1Boolean) {
      if (!param1Boolean)
        this.mSpanGroupIndexCache.clear(); 
      this.mCacheSpanIndices = param1Boolean;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\recyclerview\widget\GridLayoutManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */