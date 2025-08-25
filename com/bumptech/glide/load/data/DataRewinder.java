package com.bumptech.glide.load.data;

import java.io.IOException;

public interface DataRewinder<T> {
  void cleanup();
  
  T rewindAndGet() throws IOException;
  
  public static interface Factory<T> {
    DataRewinder<T> build(T param1T);
    
    Class<T> getDataClass();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\data\DataRewinder.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */