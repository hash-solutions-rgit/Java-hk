package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

public class BaselineLayout extends ViewGroup {
  private int baseline = -1;
  
  public BaselineLayout(Context paramContext) {
    super(paramContext, null, 0);
  }
  
  public BaselineLayout(Context paramContext, AttributeSet paramAttributeSet) {
    super(paramContext, paramAttributeSet, 0);
  }
  
  public BaselineLayout(Context paramContext, AttributeSet paramAttributeSet, int paramInt) {
    super(paramContext, paramAttributeSet, paramInt);
  }
  
  public int getBaseline() {
    return this.baseline;
  }
  
  protected void onLayout(boolean paramBoolean, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    int k = getChildCount();
    int j = getPaddingLeft();
    int m = getPaddingRight();
    int i = getPaddingTop();
    for (paramInt2 = 0; paramInt2 < k; paramInt2++) {
      View view = getChildAt(paramInt2);
      if (view.getVisibility() != 8) {
        int n = view.getMeasuredWidth();
        int i1 = view.getMeasuredHeight();
        int i2 = (paramInt3 - paramInt1 - m - j - n) / 2 + j;
        if (this.baseline != -1 && view.getBaseline() != -1) {
          paramInt4 = this.baseline + i - view.getBaseline();
        } else {
          paramInt4 = i;
        } 
        view.layout(i2, paramInt4, n + i2, i1 + paramInt4);
      } 
    } 
  }
  
  protected void onMeasure(int paramInt1, int paramInt2) {
    int i2 = getChildCount();
    byte b = 0;
    int j = -1;
    int i = -1;
    int k = 0;
    int i1 = 0;
    int n = i1;
    while (b < i2) {
      View view = getChildAt(b);
      if (view.getVisibility() != 8) {
        measureChild(view, paramInt1, paramInt2);
        int i5 = view.getBaseline();
        int i4 = j;
        int i3 = i;
        if (i5 != -1) {
          i4 = Math.max(j, i5);
          i3 = Math.max(i, view.getMeasuredHeight() - i5);
        } 
        i1 = Math.max(i1, view.getMeasuredWidth());
        k = Math.max(k, view.getMeasuredHeight());
        n = View.combineMeasuredStates(n, view.getMeasuredState());
        i = i3;
        j = i4;
      } 
      b++;
    } 
    int m = k;
    if (j != -1) {
      m = Math.max(k, Math.max(i, getPaddingBottom()) + j);
      this.baseline = j;
    } 
    i = Math.max(m, getSuggestedMinimumHeight());
    setMeasuredDimension(View.resolveSizeAndState(Math.max(i1, getSuggestedMinimumWidth()), paramInt1, n), View.resolveSizeAndState(i, paramInt2, n << 16));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\internal\BaselineLayout.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */