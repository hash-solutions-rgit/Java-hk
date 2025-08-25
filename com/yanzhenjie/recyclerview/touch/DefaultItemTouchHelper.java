package com.yanzhenjie.recyclerview.touch;

import androidx.recyclerview.widget.ItemTouchHelper;

public class DefaultItemTouchHelper extends ItemTouchHelper {
  private ItemTouchHelperCallback mItemTouchHelperCallback;
  
  public DefaultItemTouchHelper() {
    this(new ItemTouchHelperCallback());
  }
  
  private DefaultItemTouchHelper(ItemTouchHelperCallback paramItemTouchHelperCallback) {
    super(paramItemTouchHelperCallback);
    this.mItemTouchHelperCallback = paramItemTouchHelperCallback;
  }
  
  public OnItemMoveListener getOnItemMoveListener() {
    return this.mItemTouchHelperCallback.getOnItemMoveListener();
  }
  
  public OnItemMovementListener getOnItemMovementListener() {
    return this.mItemTouchHelperCallback.getOnItemMovementListener();
  }
  
  public OnItemStateChangedListener getOnItemStateChangedListener() {
    return this.mItemTouchHelperCallback.getOnItemStateChangedListener();
  }
  
  public boolean isItemViewSwipeEnabled() {
    return this.mItemTouchHelperCallback.isItemViewSwipeEnabled();
  }
  
  public boolean isLongPressDragEnabled() {
    return this.mItemTouchHelperCallback.isLongPressDragEnabled();
  }
  
  public void setItemViewSwipeEnabled(boolean paramBoolean) {
    this.mItemTouchHelperCallback.setItemViewSwipeEnabled(paramBoolean);
  }
  
  public void setLongPressDragEnabled(boolean paramBoolean) {
    this.mItemTouchHelperCallback.setLongPressDragEnabled(paramBoolean);
  }
  
  public void setOnItemMoveListener(OnItemMoveListener paramOnItemMoveListener) {
    this.mItemTouchHelperCallback.setOnItemMoveListener(paramOnItemMoveListener);
  }
  
  public void setOnItemMovementListener(OnItemMovementListener paramOnItemMovementListener) {
    this.mItemTouchHelperCallback.setOnItemMovementListener(paramOnItemMovementListener);
  }
  
  public void setOnItemStateChangedListener(OnItemStateChangedListener paramOnItemStateChangedListener) {
    this.mItemTouchHelperCallback.setOnItemStateChangedListener(paramOnItemStateChangedListener);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\touch\DefaultItemTouchHelper.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */