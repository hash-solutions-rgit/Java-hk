package com.bumptech.glide.request;

public interface Request {
  void begin();
  
  void clear();
  
  boolean isCleared();
  
  boolean isComplete();
  
  boolean isEquivalentTo(Request paramRequest);
  
  boolean isFailed();
  
  boolean isResourceSet();
  
  boolean isRunning();
  
  void recycle();
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\request\Request.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */