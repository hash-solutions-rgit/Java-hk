package com.yanzhenjie.recyclerview.touch;

import androidx.recyclerview.widget.RecyclerView;

public interface OnItemMovementListener {
  public static final int DOWN = 2;
  
  public static final int INVALID = 0;
  
  public static final int LEFT = 4;
  
  public static final int RIGHT = 8;
  
  public static final int UP = 1;
  
  int onDragFlags(RecyclerView paramRecyclerView, RecyclerView.ViewHolder paramViewHolder);
  
  int onSwipeFlags(RecyclerView paramRecyclerView, RecyclerView.ViewHolder paramViewHolder);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\touch\OnItemMovementListener.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */