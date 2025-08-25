package com.bumptech.glide.request;

public final class ErrorRequestCoordinator implements RequestCoordinator, Request {
  private Request error;
  
  private final RequestCoordinator parent;
  
  private Request primary;
  
  public ErrorRequestCoordinator(RequestCoordinator paramRequestCoordinator) {
    this.parent = paramRequestCoordinator;
  }
  
  private boolean isValidRequest(Request paramRequest) {
    return (paramRequest.equals(this.primary) || (this.primary.isFailed() && paramRequest.equals(this.error)));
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
    if (!this.primary.isRunning())
      this.primary.begin(); 
  }
  
  public boolean canNotifyCleared(Request paramRequest) {
    boolean bool;
    if (parentCanNotifyCleared() && isValidRequest(paramRequest)) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean canNotifyStatusChanged(Request paramRequest) {
    boolean bool;
    if (parentCanNotifyStatusChanged() && isValidRequest(paramRequest)) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean canSetImage(Request paramRequest) {
    boolean bool;
    if (parentCanSetImage() && isValidRequest(paramRequest)) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public void clear() {
    this.primary.clear();
    if (this.error.isRunning())
      this.error.clear(); 
  }
  
  public boolean isAnyResourceSet() {
    return (parentIsAnyResourceSet() || isResourceSet());
  }
  
  public boolean isCleared() {
    Request request;
    if (this.primary.isFailed()) {
      request = this.error;
    } else {
      request = this.primary;
    } 
    return request.isCleared();
  }
  
  public boolean isComplete() {
    Request request;
    if (this.primary.isFailed()) {
      request = this.error;
    } else {
      request = this.primary;
    } 
    return request.isComplete();
  }
  
  public boolean isEquivalentTo(Request paramRequest) {
    boolean bool = paramRequest instanceof ErrorRequestCoordinator;
    boolean bool2 = false;
    boolean bool1 = bool2;
    if (bool) {
      paramRequest = paramRequest;
      bool1 = bool2;
      if (this.primary.isEquivalentTo(((ErrorRequestCoordinator)paramRequest).primary)) {
        bool1 = bool2;
        if (this.error.isEquivalentTo(((ErrorRequestCoordinator)paramRequest).error))
          bool1 = true; 
      } 
    } 
    return bool1;
  }
  
  public boolean isFailed() {
    boolean bool;
    if (this.primary.isFailed() && this.error.isFailed()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isResourceSet() {
    Request request;
    if (this.primary.isFailed()) {
      request = this.error;
    } else {
      request = this.primary;
    } 
    return request.isResourceSet();
  }
  
  public boolean isRunning() {
    Request request;
    if (this.primary.isFailed()) {
      request = this.error;
    } else {
      request = this.primary;
    } 
    return request.isRunning();
  }
  
  public void onRequestFailed(Request paramRequest) {
    if (!paramRequest.equals(this.error)) {
      if (!this.error.isRunning())
        this.error.begin(); 
      return;
    } 
    RequestCoordinator requestCoordinator = this.parent;
    if (requestCoordinator != null)
      requestCoordinator.onRequestFailed(this); 
  }
  
  public void onRequestSuccess(Request paramRequest) {
    RequestCoordinator requestCoordinator = this.parent;
    if (requestCoordinator != null)
      requestCoordinator.onRequestSuccess(this); 
  }
  
  public void recycle() {
    this.primary.recycle();
    this.error.recycle();
  }
  
  public void setRequests(Request paramRequest1, Request paramRequest2) {
    this.primary = paramRequest1;
    this.error = paramRequest2;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\request\ErrorRequestCoordinator.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */