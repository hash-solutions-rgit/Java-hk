package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.yanzhenjie.recyclerview.x.R;
import java.lang.reflect.Field;
import java.util.List;

class AdapterWrapper extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
  private static final int BASE_ITEM_TYPE_FOOTER = 200000;
  
  private static final int BASE_ITEM_TYPE_HEADER = 100000;
  
  private RecyclerView.Adapter mAdapter;
  
  private SparseArrayCompat<View> mFootViews = new SparseArrayCompat();
  
  private SparseArrayCompat<View> mHeaderViews = new SparseArrayCompat();
  
  private LayoutInflater mInflater;
  
  private OnItemClickListener mOnItemClickListener;
  
  private OnItemLongClickListener mOnItemLongClickListener;
  
  private OnItemMenuClickListener mOnItemMenuClickListener;
  
  private SwipeMenuCreator mSwipeMenuCreator;
  
  AdapterWrapper(Context paramContext, RecyclerView.Adapter paramAdapter) {
    this.mInflater = LayoutInflater.from(paramContext);
    this.mAdapter = paramAdapter;
  }
  
  private int getContentItemCount() {
    return this.mAdapter.getItemCount();
  }
  
  private Class<?> getSupperClass(Class<?> paramClass) {
    Class<?> clazz2 = paramClass.getSuperclass();
    Class<?> clazz1 = paramClass;
    if (clazz2 != null) {
      clazz1 = paramClass;
      if (!clazz2.equals(Object.class))
        clazz1 = getSupperClass(clazz2); 
    } 
    return clazz1;
  }
  
  public void addFooterView(View paramView) {
    this.mFootViews.put(getFooterCount() + 200000, paramView);
  }
  
  public void addFooterViewAndNotify(View paramView) {
    addFooterView(paramView);
    notifyItemInserted(getHeaderCount() + getContentItemCount() + getFooterCount() - 1);
  }
  
  public void addHeaderView(View paramView) {
    this.mHeaderViews.put(getHeaderCount() + 100000, paramView);
  }
  
  public void addHeaderViewAndNotify(View paramView) {
    addHeaderView(paramView);
    notifyItemInserted(getHeaderCount() - 1);
  }
  
  public int getFooterCount() {
    return this.mFootViews.size();
  }
  
  public int getHeaderCount() {
    return this.mHeaderViews.size();
  }
  
  public int getItemCount() {
    return getHeaderCount() + getContentItemCount() + getFooterCount();
  }
  
  public long getItemId(int paramInt) {
    if (isHeaderOrFooter(paramInt))
      return (-paramInt - 1); 
    int i = getHeaderCount();
    return this.mAdapter.getItemId(paramInt - i);
  }
  
  public int getItemViewType(int paramInt) {
    return isHeader(paramInt) ? this.mHeaderViews.keyAt(paramInt) : (isFooter(paramInt) ? this.mFootViews.keyAt(paramInt - getHeaderCount() - getContentItemCount()) : this.mAdapter.getItemViewType(paramInt - getHeaderCount()));
  }
  
  public RecyclerView.Adapter getOriginAdapter() {
    return this.mAdapter;
  }
  
  public boolean isFooter(int paramInt) {
    boolean bool;
    if (paramInt >= getHeaderCount() + getContentItemCount()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isHeader(int paramInt) {
    boolean bool;
    if (paramInt >= 0 && paramInt < getHeaderCount()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isHeaderOrFooter(int paramInt) {
    return (isHeader(paramInt) || isFooter(paramInt));
  }
  
  public boolean isHeaderOrFooter(RecyclerView.ViewHolder paramViewHolder) {
    return (paramViewHolder instanceof ViewHolder) ? true : isHeaderOrFooter(paramViewHolder.getAdapterPosition());
  }
  
  public void onAttachedToRecyclerView(RecyclerView paramRecyclerView) {
    this.mAdapter.onAttachedToRecyclerView(paramRecyclerView);
    RecyclerView.LayoutManager layoutManager = paramRecyclerView.getLayoutManager();
    if (layoutManager instanceof GridLayoutManager) {
      final GridLayoutManager glm = (GridLayoutManager)layoutManager;
      gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            final AdapterWrapper this$0;
            
            final GridLayoutManager val$glm;
            
            final GridLayoutManager.SpanSizeLookup val$originLookup;
            
            public int getSpanSize(int param1Int) {
              if (AdapterWrapper.this.isHeaderOrFooter(param1Int))
                return glm.getSpanCount(); 
              GridLayoutManager.SpanSizeLookup spanSizeLookup = originLookup;
              return (spanSizeLookup != null) ? spanSizeLookup.getSpanSize(param1Int) : 1;
            }
          });
    } 
  }
  
  public final void onBindViewHolder(RecyclerView.ViewHolder paramViewHolder, int paramInt) {}
  
  public final void onBindViewHolder(RecyclerView.ViewHolder paramViewHolder, int paramInt, List<Object> paramList) {
    if (isHeaderOrFooter(paramViewHolder))
      return; 
    View view = paramViewHolder.itemView;
    paramInt -= getHeaderCount();
    if (view instanceof SwipeMenuLayout && this.mSwipeMenuCreator != null) {
      SwipeMenuLayout swipeMenuLayout = (SwipeMenuLayout)view;
      SwipeMenu swipeMenu2 = new SwipeMenu(swipeMenuLayout);
      SwipeMenu swipeMenu1 = new SwipeMenu(swipeMenuLayout);
      this.mSwipeMenuCreator.onCreateMenu(swipeMenu2, swipeMenu1, paramInt);
      SwipeMenuView swipeMenuView2 = (SwipeMenuView)swipeMenuLayout.getChildAt(0);
      if (swipeMenu2.hasMenuItems()) {
        swipeMenuView2.setOrientation(swipeMenu2.getOrientation());
        swipeMenuView2.createMenu(paramViewHolder, swipeMenu2, swipeMenuLayout, 1, this.mOnItemMenuClickListener);
      } else if (swipeMenuView2.getChildCount() > 0) {
        swipeMenuView2.removeAllViews();
      } 
      SwipeMenuView swipeMenuView1 = (SwipeMenuView)swipeMenuLayout.getChildAt(2);
      if (swipeMenu1.hasMenuItems()) {
        swipeMenuView1.setOrientation(swipeMenu1.getOrientation());
        swipeMenuView1.createMenu(paramViewHolder, swipeMenu1, swipeMenuLayout, -1, this.mOnItemMenuClickListener);
      } else if (swipeMenuView1.getChildCount() > 0) {
        swipeMenuView1.removeAllViews();
      } 
    } 
    this.mAdapter.onBindViewHolder(paramViewHolder, paramInt, paramList);
  }
  
  public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup paramViewGroup, int paramInt) {
    View view1 = (View)this.mHeaderViews.get(paramInt);
    if (view1 != null)
      return new ViewHolder(view1); 
    view1 = (View)this.mFootViews.get(paramInt);
    if (view1 != null)
      return new ViewHolder(view1); 
    final RecyclerView.ViewHolder viewHolder = this.mAdapter.onCreateViewHolder(paramViewGroup, paramInt);
    if (this.mOnItemClickListener != null)
      viewHolder.itemView.setOnClickListener(new View.OnClickListener() {
            final AdapterWrapper this$0;
            
            final RecyclerView.ViewHolder val$viewHolder;
            
            public void onClick(View param1View) {
              AdapterWrapper.this.mOnItemClickListener.onItemClick(param1View, viewHolder.getAdapterPosition());
            }
          }); 
    if (this.mOnItemLongClickListener != null)
      viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            final AdapterWrapper this$0;
            
            final RecyclerView.ViewHolder val$viewHolder;
            
            public boolean onLongClick(View param1View) {
              AdapterWrapper.this.mOnItemLongClickListener.onItemLongClick(param1View, viewHolder.getAdapterPosition());
              return true;
            }
          }); 
    if (this.mSwipeMenuCreator == null)
      return viewHolder; 
    View view2 = this.mInflater.inflate(R.layout.x_recycler_view_item, paramViewGroup, false);
    ((ViewGroup)view2.findViewById(R.id.swipe_content)).addView(viewHolder.itemView);
    try {
      Field field = getSupperClass(viewHolder.getClass()).getDeclaredField("itemView");
      if (!field.isAccessible())
        field.setAccessible(true); 
      field.set(viewHolder, view2);
    } catch (Exception exception) {}
    return viewHolder;
  }
  
  public void onDetachedFromRecyclerView(RecyclerView paramRecyclerView) {
    this.mAdapter.onDetachedFromRecyclerView(paramRecyclerView);
  }
  
  public boolean onFailedToRecycleView(RecyclerView.ViewHolder paramViewHolder) {
    return !isHeaderOrFooter(paramViewHolder) ? this.mAdapter.onFailedToRecycleView(paramViewHolder) : false;
  }
  
  public void onViewAttachedToWindow(RecyclerView.ViewHolder paramViewHolder) {
    ViewGroup.LayoutParams layoutParams;
    if (isHeaderOrFooter(paramViewHolder)) {
      layoutParams = paramViewHolder.itemView.getLayoutParams();
      if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)
        ((StaggeredGridLayoutManager.LayoutParams)layoutParams).setFullSpan(true); 
    } else {
      this.mAdapter.onViewAttachedToWindow((RecyclerView.ViewHolder)layoutParams);
    } 
  }
  
  public void onViewDetachedFromWindow(RecyclerView.ViewHolder paramViewHolder) {
    if (!isHeaderOrFooter(paramViewHolder))
      this.mAdapter.onViewDetachedFromWindow(paramViewHolder); 
  }
  
  public void onViewRecycled(RecyclerView.ViewHolder paramViewHolder) {
    if (!isHeaderOrFooter(paramViewHolder))
      this.mAdapter.onViewRecycled(paramViewHolder); 
  }
  
  public void registerAdapterDataObserver(RecyclerView.AdapterDataObserver paramAdapterDataObserver) {
    super.registerAdapterDataObserver(paramAdapterDataObserver);
  }
  
  public void removeFooterViewAndNotify(View paramView) {
    int i = this.mFootViews.indexOfValue(paramView);
    if (i == -1)
      return; 
    this.mFootViews.removeAt(i);
    notifyItemRemoved(getHeaderCount() + getContentItemCount() + i);
  }
  
  public void removeHeaderViewAndNotify(View paramView) {
    int i = this.mHeaderViews.indexOfValue(paramView);
    if (i == -1)
      return; 
    this.mHeaderViews.removeAt(i);
    notifyItemRemoved(i);
  }
  
  public final void setHasStableIds(boolean paramBoolean) {
    super.setHasStableIds(paramBoolean);
  }
  
  void setOnItemClickListener(OnItemClickListener paramOnItemClickListener) {
    this.mOnItemClickListener = paramOnItemClickListener;
  }
  
  void setOnItemLongClickListener(OnItemLongClickListener paramOnItemLongClickListener) {
    this.mOnItemLongClickListener = paramOnItemLongClickListener;
  }
  
  void setOnItemMenuClickListener(OnItemMenuClickListener paramOnItemMenuClickListener) {
    this.mOnItemMenuClickListener = paramOnItemMenuClickListener;
  }
  
  void setSwipeMenuCreator(SwipeMenuCreator paramSwipeMenuCreator) {
    this.mSwipeMenuCreator = paramSwipeMenuCreator;
  }
  
  public void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver paramAdapterDataObserver) {
    super.unregisterAdapterDataObserver(paramAdapterDataObserver);
  }
  
  static class ViewHolder extends RecyclerView.ViewHolder {
    public ViewHolder(View param1View) {
      super(param1View);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\AdapterWrapper.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */