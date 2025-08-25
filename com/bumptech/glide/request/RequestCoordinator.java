package com.bumptech.glide.request;

public interface RequestCoordinator {
  boolean canNotifyCleared(Request paramRequest);
  
  boolean canNotifyStatusChanged(Request paramRequest);
  
  boolean canSetImage(Request paramRequest);
  
  boolean isAnyResourceSet();
  
  void onRequestFailed(Request paramRequest);
  
  void onRequestSuccess(Request paramRequest);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\request\RequestCoordinator.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */