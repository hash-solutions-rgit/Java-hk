package com.bumptech.glide.request;

public class ThumbnailRequestCoordinator implements RequestCoordinator, Request {
  private Request full;
  
  private boolean isRunning;
  
  private final RequestCoordinator parent;
  
  private Request thumb;
  
  ThumbnailRequestCoordinator() {
    this(null);
  }
  
  public ThumbnailRequestCoordinator(RequestCoordinator paramRequestCoordinator) {
    this.parent = paramRequestCoordinator;
  }
  
  private boolean parentCanNotifyCleared() {
    RequestCoordinator requestCoordinator = this.parent;
    return (requestCoordinator == null || requestCoordinator.canNotifyCleared(this));
  }
  
  private boolean parentCanNotifyStatusChanged() {
    RequestCoordinator requestCoordinator = this.parent;
    return (requestCoordinator == null || requestCoordinator.canNotifyStatusChanged(this));
  }
  
  private boolean parentCanSetImage() {
    RequestCoordinator requestCoordinator = this.parent;
    return (requestCoordinator == null || requestCoordinator.canSetImage(this));
  }
  
  private boolean parentIsAnyResourceSet() {
    boolean bool;
    RequestCoordinator requestCoordinator = this.parent;
    if (requestCoordinator != null && requestCoordinator.isAnyResourceSet()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public void begin() {
    this.isRunning = true;
    if (!this.full.isComplete() && !this.thumb.isRunning())
      this.thumb.begin(); 
    if (this.isRunning && !this.full.isRunning())
      this.full.begin(); 
  }
  
  public boolean canNotifyCleared(Request paramRequest) {
    boolean bool;
    if (parentCanNotifyCleared() && paramRequest.equals(this.full)) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean canNotifyStatusChanged(Request paramRequest) {
    boolean bool;
    if (parentCanNotifyStatusChanged() && paramRequest.equals(this.full) && !isAnyResourceSet()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean canSetImage(Request paramRequest) {
    boolean bool;
    if (parentCanSetImage() && (paramRequest.equals(this.full) || !this.full.isResourceSet())) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public void clear() {
    this.isRunning = false;
    this.thumb.clear();
    this.full.clear();
  }
  
  public boolean isAnyResourceSet() {
    return (parentIsAnyResourceSet() || isResourceSet());
  }
  
  public boolean isCleared() {
    return this.full.isCleared();
  }
  
  public boolean isComplete() {
    return (this.full.isComplete() || this.thumb.isComplete());
  }
  
  public boolean isEquivalentTo(Request paramRequest) {
    // Byte code:
    //   0: aload_1
    //   1: instanceof com/bumptech/glide/request/ThumbnailRequestCoordinator
    //   4: istore #4
    //   6: iconst_0
    //   7: istore_3
    //   8: iload_3
    //   9: istore_2
    //   10: iload #4
    //   12: ifeq -> 99
    //   15: aload_1
    //   16: checkcast com/bumptech/glide/request/ThumbnailRequestCoordinator
    //   19: astore_1
    //   20: aload_0
    //   21: getfield full : Lcom/bumptech/glide/request/Request;
    //   24: astore #5
    //   26: aload #5
    //   28: ifnonnull -> 43
    //   31: iload_3
    //   32: istore_2
    //   33: aload_1
    //   34: getfield full : Lcom/bumptech/glide/request/Request;
    //   37: ifnonnull -> 99
    //   40: goto -> 59
    //   43: iload_3
    //   44: istore_2
    //   45: aload #5
    //   47: aload_1
    //   48: getfield full : Lcom/bumptech/glide/request/Request;
    //   51: invokeinterface isEquivalentTo : (Lcom/bumptech/glide/request/Request;)Z
    //   56: ifeq -> 99
    //   59: aload_0
    //   60: getfield thumb : Lcom/bumptech/glide/request/Request;
    //   63: astore #5
    //   65: aload_1
    //   66: getfield thumb : Lcom/bumptech/glide/request/Request;
    //   69: astore_1
    //   70: aload #5
    //   72: ifnonnull -> 84
    //   75: iload_3
    //   76: istore_2
    //   77: aload_1
    //   78: ifnonnull -> 99
    //   81: goto -> 97
    //   84: iload_3
    //   85: istore_2
    //   86: aload #5
    //   88: aload_1
    //   89: invokeinterface isEquivalentTo : (Lcom/bumptech/glide/request/Request;)Z
    //   94: ifeq -> 99
    //   97: iconst_1
    //   98: istore_2
    //   99: iload_2
    //   100: ireturn
  }
  
  public boolean isFailed() {
    return this.full.isFailed();
  }
  
  public boolean isResourceSet() {
    return (this.full.isResourceSet() || this.thumb.isResourceSet());
  }
  
  public boolean isRunning() {
    return this.full.isRunning();
  }
  
  public void onRequestFailed(Request paramRequest) {
    if (!paramRequest.equals(this.full))
      return; 
    RequestCoordinator requestCoordinator = this.parent;
    if (requestCoordinator != null)
      requestCoordinator.onRequestFailed(this); 
  }
  
  public void onRequestSuccess(Request paramRequest) {
    if (paramRequest.equals(this.thumb))
      return; 
    RequestCoordinator requestCoordinator = this.parent;
    if (requestCoordinator != null)
      requestCoordinator.onRequestSuccess(this); 
    if (!this.thumb.isComplete())
      this.thumb.clear(); 
  }
  
  public void recycle() {
    this.full.recycle();
    this.thumb.recycle();
  }
  
  public void setRequests(Request paramRequest1, Request paramRequest2) {
    this.full = paramRequest1;
    this.thumb = paramRequest2;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\request\ThumbnailRequestCoordinator.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */