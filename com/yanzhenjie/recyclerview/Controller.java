package com.yanzhenjie.recyclerview;

interface Controller {
  boolean isCompleteOpen();
  
  boolean isLeftCompleteOpen();
  
  boolean isLeftMenuOpen();
  
  boolean isLeftMenuOpenNotEqual();
  
  boolean isMenuOpen();
  
  boolean isMenuOpenNotEqual();
  
  boolean isRightCompleteOpen();
  
  boolean isRightMenuOpen();
  
  boolean isRightMenuOpenNotEqual();
  
  void smoothCloseLeftMenu();
  
  void smoothCloseMenu();
  
  void smoothCloseMenu(int paramInt);
  
  void smoothCloseRightMenu();
  
  void smoothOpenLeftMenu();
  
  void smoothOpenLeftMenu(int paramInt);
  
  void smoothOpenMenu();
  
  void smoothOpenRightMenu();
  
  void smoothOpenRightMenu(int paramInt);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\Controller.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */