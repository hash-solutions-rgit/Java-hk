package com.bumptech.glide.request;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.Resource;

public interface ResourceCallback {
  void onLoadFailed(GlideException paramGlideException);
  
  void onResourceReady(Resource<?> paramResource, DataSource paramDataSource);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\request\ResourceCallback.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */