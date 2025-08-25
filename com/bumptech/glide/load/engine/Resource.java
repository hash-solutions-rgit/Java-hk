package com.bumptech.glide.load.engine;

public interface Resource<Z> {
  Z get();
  
  Class<Z> getResourceClass();
  
  int getSize();
  
  void recycle();
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\engine\Resource.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */