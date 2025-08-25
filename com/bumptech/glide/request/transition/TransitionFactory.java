package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;

public interface TransitionFactory<R> {
  Transition<R> build(DataSource paramDataSource, boolean paramBoolean);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\request\transition\TransitionFactory.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */