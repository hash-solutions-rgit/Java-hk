package com.bumptech.glide.load.model;

public interface ModelLoaderFactory<T, Y> {
  ModelLoader<T, Y> build(MultiModelLoaderFactory paramMultiModelLoaderFactory);
  
  void teardown();
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\model\ModelLoaderFactory.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */