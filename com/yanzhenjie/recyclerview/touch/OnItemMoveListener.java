package com.yanzhenjie.recyclerview.touch;

import androidx.recyclerview.widget.RecyclerView;

public interface OnItemMoveListener {
  void onItemDismiss(RecyclerView.ViewHolder paramViewHolder);
  
  boolean onItemMove(RecyclerView.ViewHolder paramViewHolder1, RecyclerView.ViewHolder paramViewHolder2);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\touch\OnItemMoveListener.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */