package com.yanzhenjie.recyclerview;

public class SwipeMenuBridge {
  private final Controller mController;
  
  private final int mDirection;
  
  private final int mPosition;
  
  public SwipeMenuBridge(Controller paramController, int paramInt1, int paramInt2) {
    this.mController = paramController;
    this.mDirection = paramInt1;
    this.mPosition = paramInt2;
  }
  
  public void closeMenu() {
    this.mController.smoothCloseMenu();
  }
  
  public int getDirection() {
    return this.mDirection;
  }
  
  public int getPosition() {
    return this.mPosition;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\SwipeMenuBridge.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */