package com.yanzhenjie.recyclerview;

import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public abstract class ExpandableAdapter<VH extends ExpandableAdapter.ViewHolder> extends RecyclerView.Adapter<VH> {
  private static final int TYPE_CHILD = 2;
  
  private static final int TYPE_PARENT = 1;
  
  private final SparseBooleanArray mExpandItemArray = new SparseBooleanArray();
  
  private final List<Integer> mParentViewType = new ArrayList<Integer>();
  
  private void checkViewType(int paramInt) {
    if (paramInt != 1 && paramInt != 2)
      return; 
    throw new IllegalArgumentException(String.format(Locale.US, "The value [%d] is reserved, please replace it with other values.", new Object[] { Integer.valueOf(paramInt) }));
  }
  
  private int positionFromChildPosition(int paramInt1, int paramInt2) {
    int j = parentItemCount();
    byte b = 0;
    int i = 0;
    while (b < j) {
      int k = i + 1;
      if (paramInt1 == b) {
        if (paramInt2 < childItemCount(paramInt1))
          return k + paramInt2 + 1 - 1; 
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append("The child position is invalid: ");
        stringBuilder1.append(paramInt2);
        throw new IllegalStateException(stringBuilder1.toString());
      } 
      i = k;
      if (isExpanded(b))
        i = k + childItemCount(b); 
      b++;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("The parent position is invalid: ");
    stringBuilder.append(paramInt1);
    throw new IllegalStateException(stringBuilder.toString());
  }
  
  private int positionFromParentPosition(int paramInt) {
    int j = parentItemCount();
    byte b = 0;
    int i = 0;
    while (b < j) {
      int k = i + 1;
      if (paramInt == b)
        return k - 1; 
      i = k;
      if (isExpanded(b))
        i = k + childItemCount(b); 
      b++;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("The parent position is invalid: ");
    stringBuilder.append(paramInt);
    throw new IllegalStateException(stringBuilder.toString());
  }
  
  public abstract void bindChildHolder(VH paramVH, int paramInt1, int paramInt2);
  
  public void bindChildHolder(VH paramVH, int paramInt1, int paramInt2, List<Object> paramList) {
    bindChildHolder(paramVH, paramInt1, paramInt2);
  }
  
  public abstract void bindParentHolder(VH paramVH, int paramInt);
  
  public void bindParentHolder(VH paramVH, int paramInt, List<Object> paramList) {
    bindParentHolder(paramVH, paramInt);
  }
  
  public abstract int childItemCount(int paramInt);
  
  public final int childItemPosition(int paramInt) {
    int j = parentItemCount();
    byte b = 0;
    int i = 0;
    while (b < j) {
      int k = i + 1;
      i = k;
      if (isExpanded(b)) {
        int m = childItemCount(b);
        k += m;
        i = k;
        if (paramInt < k)
          return m - k - paramInt; 
      } 
      b++;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("The adapter position is invalid: ");
    stringBuilder.append(paramInt);
    throw new IllegalStateException(stringBuilder.toString());
  }
  
  public int childItemViewType(int paramInt1, int paramInt2) {
    return 2;
  }
  
  public final void collapseParent(int paramInt) {
    if (isExpanded(paramInt)) {
      this.mExpandItemArray.append(paramInt, false);
      notifyItemRangeRemoved(positionFromParentPosition(paramInt) + 1, childItemCount(paramInt));
    } 
  }
  
  public abstract VH createChildHolder(ViewGroup paramViewGroup, int paramInt);
  
  public abstract VH createParentHolder(ViewGroup paramViewGroup, int paramInt);
  
  public final void expandParent(int paramInt) {
    if (!isExpanded(paramInt)) {
      this.mExpandItemArray.append(paramInt, true);
      notifyItemRangeInserted(positionFromParentPosition(paramInt) + 1, childItemCount(paramInt));
    } 
  }
  
  public final int getItemCount() {
    int i = parentItemCount();
    byte b = 0;
    while (b < i) {
      int j = i;
      if (isExpanded(b))
        j = i + childItemCount(b); 
      b++;
      i = j;
    } 
    return i;
  }
  
  public final int getItemViewType(int paramInt) {
    int i = parentItemPosition(paramInt);
    if (isParentItem(paramInt)) {
      paramInt = parentItemViewType(i);
      checkViewType(paramInt);
      if (!this.mParentViewType.contains(Integer.valueOf(paramInt)))
        this.mParentViewType.add(Integer.valueOf(paramInt)); 
      return paramInt;
    } 
    paramInt = childItemViewType(i, childItemPosition(paramInt));
    checkViewType(paramInt);
    return paramInt;
  }
  
  public final boolean isExpanded(int paramInt) {
    return this.mExpandItemArray.get(paramInt, false);
  }
  
  public final boolean isParentItem(int paramInt) {
    int j = parentItemCount();
    byte b = 0;
    int i = 0;
    while (b < j) {
      if (i == paramInt)
        return true; 
      int k = i + 1;
      i = k;
      if (isExpanded(b))
        i = k + childItemCount(b); 
      b++;
    } 
    return false;
  }
  
  public final void notifyChildChanged(int paramInt1, int paramInt2) {
    notifyItemChanged(positionFromChildPosition(paramInt1, paramInt2));
  }
  
  public final void notifyChildInserted(int paramInt1, int paramInt2) {
    notifyItemInserted(positionFromChildPosition(paramInt1, paramInt2));
  }
  
  public final void notifyChildRemoved(int paramInt1, int paramInt2) {
    notifyItemRemoved(positionFromChildPosition(paramInt1, paramInt2));
  }
  
  public final void notifyParentChanged(int paramInt) {
    notifyItemChanged(positionFromParentPosition(paramInt));
  }
  
  public final void notifyParentInserted(int paramInt) {
    notifyItemInserted(positionFromParentPosition(paramInt));
  }
  
  public final void notifyParentRemoved(int paramInt) {
    notifyItemRemoved(positionFromParentPosition(paramInt));
  }
  
  public void onAttachedToRecyclerView(RecyclerView paramRecyclerView) {
    RecyclerView.LayoutManager layoutManager = paramRecyclerView.getLayoutManager();
    if (layoutManager instanceof GridLayoutManager) {
      final GridLayoutManager glm = (GridLayoutManager)layoutManager;
      gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            final ExpandableAdapter this$0;
            
            final GridLayoutManager val$glm;
            
            final GridLayoutManager.SpanSizeLookup val$originLookup;
            
            public int getSpanSize(int param1Int) {
              if (ExpandableAdapter.this.isParentItem(param1Int))
                return glm.getSpanCount(); 
              GridLayoutManager.SpanSizeLookup spanSizeLookup = originLookup;
              return (spanSizeLookup != null) ? spanSizeLookup.getSpanSize(param1Int) : 1;
            }
          });
    } 
  }
  
  @Deprecated
  public final void onBindViewHolder(VH paramVH, int paramInt) {}
  
  public final void onBindViewHolder(VH paramVH, int paramInt, List<Object> paramList) {
    int i = parentItemPosition(paramInt);
    if (isParentItem(paramInt)) {
      bindParentHolder(paramVH, i, paramList);
    } else {
      bindChildHolder(paramVH, i, childItemPosition(paramInt), paramList);
    } 
  }
  
  public final VH onCreateViewHolder(ViewGroup paramViewGroup, int paramInt) {
    return this.mParentViewType.contains(Integer.valueOf(paramInt)) ? createParentHolder(paramViewGroup, paramInt) : createChildHolder(paramViewGroup, paramInt);
  }
  
  public void onViewAttachedToWindow(VH paramVH) {
    if (isParentItem(paramVH.getAdapterPosition())) {
      ViewGroup.LayoutParams layoutParams = ((ViewHolder)paramVH).itemView.getLayoutParams();
      if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)
        ((StaggeredGridLayoutManager.LayoutParams)layoutParams).setFullSpan(true); 
    } 
  }
  
  public abstract int parentItemCount();
  
  public final int parentItemPosition(int paramInt) {
    byte b = 0;
    int i = 0;
    while (b < parentItemCount()) {
      int j = i + 1;
      i = j;
      if (isExpanded(b))
        i = j + childItemCount(b); 
      if (paramInt < i)
        return b; 
      b++;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("The adapter position is not a parent type: ");
    stringBuilder.append(paramInt);
    throw new IllegalStateException(stringBuilder.toString());
  }
  
  public int parentItemViewType(int paramInt) {
    return 1;
  }
  
  public static abstract class ViewHolder extends RecyclerView.ViewHolder {
    private ExpandableAdapter mAdapter;
    
    public ViewHolder(View param1View, ExpandableAdapter param1ExpandableAdapter) {
      super(param1View);
      this.mAdapter = param1ExpandableAdapter;
    }
    
    public final int childItemPosition() {
      if (!isParentItem())
        return this.mAdapter.childItemPosition(getAdapterPosition()); 
      throw new IllegalStateException("This item is not a child item.");
    }
    
    public final boolean isParentExpanded() {
      return this.mAdapter.isExpanded(parentItemPosition());
    }
    
    public final boolean isParentItem() {
      return this.mAdapter.isParentItem(getAdapterPosition());
    }
    
    public final int parentItemPosition() {
      return this.mAdapter.parentItemPosition(getAdapterPosition());
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\ExpandableAdapter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */