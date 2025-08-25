package com.yanzhenjie.recyclerview.touch;

import android.graphics.Canvas;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

class ItemTouchHelperCallback extends ItemTouchHelper.Callback {
  private boolean isItemViewSwipeEnabled;
  
  private boolean isLongPressDragEnabled;
  
  private OnItemMoveListener onItemMoveListener;
  
  private OnItemMovementListener onItemMovementListener;
  
  private OnItemStateChangedListener onItemStateChangedListener;
  
  public void clearView(RecyclerView paramRecyclerView, RecyclerView.ViewHolder paramViewHolder) {
    super.clearView(paramRecyclerView, paramViewHolder);
    OnItemStateChangedListener onItemStateChangedListener = this.onItemStateChangedListener;
    if (onItemStateChangedListener != null)
      onItemStateChangedListener.onSelectedChanged(paramViewHolder, 0); 
  }
  
  public int getMovementFlags(RecyclerView paramRecyclerView, RecyclerView.ViewHolder paramViewHolder) {
    OnItemMovementListener onItemMovementListener = this.onItemMovementListener;
    if (onItemMovementListener != null)
      return makeMovementFlags(onItemMovementListener.onDragFlags(paramRecyclerView, paramViewHolder), this.onItemMovementListener.onSwipeFlags(paramRecyclerView, paramViewHolder)); 
    RecyclerView.LayoutManager layoutManager = paramRecyclerView.getLayoutManager();
    return (layoutManager instanceof androidx.recyclerview.widget.GridLayoutManager) ? ((((LinearLayoutManager)layoutManager).getOrientation() == 0) ? makeMovementFlags(15, 3) : makeMovementFlags(15, 12)) : ((layoutManager instanceof LinearLayoutManager) ? ((((LinearLayoutManager)layoutManager).getOrientation() == 0) ? makeMovementFlags(12, 3) : makeMovementFlags(3, 12)) : makeMovementFlags(0, 0));
  }
  
  public OnItemMoveListener getOnItemMoveListener() {
    return this.onItemMoveListener;
  }
  
  public OnItemMovementListener getOnItemMovementListener() {
    return this.onItemMovementListener;
  }
  
  public OnItemStateChangedListener getOnItemStateChangedListener() {
    return this.onItemStateChangedListener;
  }
  
  public boolean isItemViewSwipeEnabled() {
    return this.isItemViewSwipeEnabled;
  }
  
  public boolean isLongPressDragEnabled() {
    return this.isLongPressDragEnabled;
  }
  
  public void onChildDraw(Canvas paramCanvas, RecyclerView paramRecyclerView, RecyclerView.ViewHolder paramViewHolder, float paramFloat1, float paramFloat2, int paramInt, boolean paramBoolean) {
    // Byte code:
    //   0: iload #6
    //   2: iconst_1
    //   3: if_icmpne -> 113
    //   6: aload_2
    //   7: invokevirtual getLayoutManager : ()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;
    //   10: astore #12
    //   12: aload #12
    //   14: instanceof androidx/recyclerview/widget/LinearLayoutManager
    //   17: istore #11
    //   19: fconst_1
    //   20: fstore #9
    //   22: fload #9
    //   24: fstore #8
    //   26: iload #11
    //   28: ifeq -> 104
    //   31: aload #12
    //   33: checkcast androidx/recyclerview/widget/LinearLayoutManager
    //   36: invokevirtual getOrientation : ()I
    //   39: istore #10
    //   41: iload #10
    //   43: ifne -> 75
    //   46: fload #5
    //   48: invokestatic abs : (F)F
    //   51: fstore #8
    //   53: aload_3
    //   54: getfield itemView : Landroid/view/View;
    //   57: invokevirtual getHeight : ()I
    //   60: istore #10
    //   62: fconst_1
    //   63: fload #8
    //   65: iload #10
    //   67: i2f
    //   68: fdiv
    //   69: fsub
    //   70: fstore #8
    //   72: goto -> 104
    //   75: fload #9
    //   77: fstore #8
    //   79: iload #10
    //   81: iconst_1
    //   82: if_icmpne -> 104
    //   85: fload #4
    //   87: invokestatic abs : (F)F
    //   90: fstore #8
    //   92: aload_3
    //   93: getfield itemView : Landroid/view/View;
    //   96: invokevirtual getWidth : ()I
    //   99: istore #10
    //   101: goto -> 62
    //   104: aload_3
    //   105: getfield itemView : Landroid/view/View;
    //   108: fload #8
    //   110: invokevirtual setAlpha : (F)V
    //   113: aload_0
    //   114: aload_1
    //   115: aload_2
    //   116: aload_3
    //   117: fload #4
    //   119: fload #5
    //   121: iload #6
    //   123: iload #7
    //   125: invokespecial onChildDraw : (Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FFIZ)V
    //   128: return
  }
  
  public boolean onMove(RecyclerView paramRecyclerView, RecyclerView.ViewHolder paramViewHolder1, RecyclerView.ViewHolder paramViewHolder2) {
    OnItemMoveListener onItemMoveListener = this.onItemMoveListener;
    return (onItemMoveListener != null) ? onItemMoveListener.onItemMove(paramViewHolder1, paramViewHolder2) : false;
  }
  
  public void onSelectedChanged(RecyclerView.ViewHolder paramViewHolder, int paramInt) {
    super.onSelectedChanged(paramViewHolder, paramInt);
    OnItemStateChangedListener onItemStateChangedListener = this.onItemStateChangedListener;
    if (onItemStateChangedListener != null && paramInt != 0)
      onItemStateChangedListener.onSelectedChanged(paramViewHolder, paramInt); 
  }
  
  public void onSwiped(RecyclerView.ViewHolder paramViewHolder, int paramInt) {
    OnItemMoveListener onItemMoveListener = this.onItemMoveListener;
    if (onItemMoveListener != null)
      onItemMoveListener.onItemDismiss(paramViewHolder); 
  }
  
  public void setItemViewSwipeEnabled(boolean paramBoolean) {
    this.isItemViewSwipeEnabled = paramBoolean;
  }
  
  public void setLongPressDragEnabled(boolean paramBoolean) {
    this.isLongPressDragEnabled = paramBoolean;
  }
  
  public void setOnItemMoveListener(OnItemMoveListener paramOnItemMoveListener) {
    this.onItemMoveListener = paramOnItemMoveListener;
  }
  
  public void setOnItemMovementListener(OnItemMovementListener paramOnItemMovementListener) {
    this.onItemMovementListener = paramOnItemMovementListener;
  }
  
  public void setOnItemStateChangedListener(OnItemStateChangedListener paramOnItemStateChangedListener) {
    this.onItemStateChangedListener = paramOnItemStateChangedListener;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\touch\ItemTouchHelperCallback.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */