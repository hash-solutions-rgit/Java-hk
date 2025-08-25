package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.ImageViewTargetFactory;
import com.bumptech.glide.request.target.ViewTarget;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class GlideContext extends ContextWrapper {
  static final TransitionOptions<?, ?> DEFAULT_TRANSITION_OPTIONS = new GenericTransitionOptions();
  
  private final ArrayPool arrayPool;
  
  private final List<RequestListener<Object>> defaultRequestListeners;
  
  private final RequestOptions defaultRequestOptions;
  
  private final Map<Class<?>, TransitionOptions<?, ?>> defaultTransitionOptions;
  
  private final Engine engine;
  
  private final ImageViewTargetFactory imageViewTargetFactory;
  
  private final boolean isLoggingRequestOriginsEnabled;
  
  private final int logLevel;
  
  private final Registry registry;
  
  public GlideContext(Context paramContext, ArrayPool paramArrayPool, Registry paramRegistry, ImageViewTargetFactory paramImageViewTargetFactory, RequestOptions paramRequestOptions, Map<Class<?>, TransitionOptions<?, ?>> paramMap, List<RequestListener<Object>> paramList, Engine paramEngine, boolean paramBoolean, int paramInt) {
    super(paramContext.getApplicationContext());
    this.arrayPool = paramArrayPool;
    this.registry = paramRegistry;
    this.imageViewTargetFactory = paramImageViewTargetFactory;
    this.defaultRequestOptions = paramRequestOptions;
    this.defaultRequestListeners = paramList;
    this.defaultTransitionOptions = paramMap;
    this.engine = paramEngine;
    this.isLoggingRequestOriginsEnabled = paramBoolean;
    this.logLevel = paramInt;
  }
  
  public <X> ViewTarget<ImageView, X> buildImageViewTarget(ImageView paramImageView, Class<X> paramClass) {
    return this.imageViewTargetFactory.buildTarget(paramImageView, paramClass);
  }
  
  public ArrayPool getArrayPool() {
    return this.arrayPool;
  }
  
  public List<RequestListener<Object>> getDefaultRequestListeners() {
    return this.defaultRequestListeners;
  }
  
  public RequestOptions getDefaultRequestOptions() {
    return this.defaultRequestOptions;
  }
  
  public <T> TransitionOptions<?, T> getDefaultTransitionOptions(Class<T> paramClass) {
    TransitionOptions<?, ?> transitionOptions;
    Map.Entry entry2;
    TransitionOptions transitionOptions2 = this.defaultTransitionOptions.get(paramClass);
    TransitionOptions transitionOptions1 = transitionOptions2;
    if (transitionOptions2 == null) {
      Iterator<Map.Entry> iterator = this.defaultTransitionOptions.entrySet().iterator();
      while (true) {
        transitionOptions1 = transitionOptions2;
        if (iterator.hasNext()) {
          entry2 = iterator.next();
          if (((Class)entry2.getKey()).isAssignableFrom(paramClass))
            transitionOptions2 = (TransitionOptions)entry2.getValue(); 
          continue;
        } 
        break;
      } 
    } 
    Map.Entry entry1 = entry2;
    if (entry2 == null)
      transitionOptions = DEFAULT_TRANSITION_OPTIONS; 
    return (TransitionOptions)transitionOptions;
  }
  
  public Engine getEngine() {
    return this.engine;
  }
  
  public int getLogLevel() {
    return this.logLevel;
  }
  
  public Registry getRegistry() {
    return this.registry;
  }
  
  public boolean isLoggingRequestOriginsEnabled() {
    return this.isLoggingRequestOriginsEnabled;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\GlideContext.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */