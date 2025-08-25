package com.yanzhenjie.recyclerview.touch;

import androidx.recyclerview.widget.RecyclerView;

public interface OnItemStateChangedListener {
  public static final int ACTION_STATE_DRAG = 2;
  
  public static final int ACTION_STATE_IDLE = 0;
  
  public static final int ACTION_STATE_SWIPE = 1;
  
  void onSelectedChanged(RecyclerView.ViewHolder paramViewHolder, int paramInt);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\touch\OnItemStateChangedListener.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */