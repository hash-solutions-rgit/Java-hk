package com.bumptech.glide.load.engine;

import android.os.Process;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

final class ActiveResources {
  final Map<Key, ResourceWeakReference> activeEngineResources = new HashMap<Key, ResourceWeakReference>();
  
  private volatile DequeuedResourceCallback cb;
  
  private final boolean isActiveResourceRetentionAllowed;
  
  private volatile boolean isShutdown;
  
  private EngineResource.ResourceListener listener;
  
  private final Executor monitorClearedResourcesExecutor;
  
  private final ReferenceQueue<EngineResource<?>> resourceReferenceQueue = new ReferenceQueue<EngineResource<?>>();
  
  ActiveResources(boolean paramBoolean) {
    this(paramBoolean, Executors.newSingleThreadExecutor(new ThreadFactory() {
            public Thread newThread(final Runnable r) {
              return new Thread(new Runnable() {
                    final ActiveResources.null this$1;
                    
                    final Runnable val$r;
                    
                    public void run() {
                      Process.setThreadPriority(10);
                      r.run();
                    }
                  },  "glide-active-resources");
            }
          }));
  }
  
  ActiveResources(boolean paramBoolean, Executor paramExecutor) {
    this.isActiveResourceRetentionAllowed = paramBoolean;
    this.monitorClearedResourcesExecutor = paramExecutor;
    paramExecutor.execute(new Runnable() {
          final ActiveResources this$0;
          
          public void run() {
            ActiveResources.this.cleanReferenceQueue();
          }
        });
  }
  
  void activate(Key paramKey, EngineResource<?> paramEngineResource) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: new com/bumptech/glide/load/engine/ActiveResources$ResourceWeakReference
    //   5: astore_3
    //   6: aload_3
    //   7: aload_1
    //   8: aload_2
    //   9: aload_0
    //   10: getfield resourceReferenceQueue : Ljava/lang/ref/ReferenceQueue;
    //   13: aload_0
    //   14: getfield isActiveResourceRetentionAllowed : Z
    //   17: invokespecial <init> : (Lcom/bumptech/glide/load/Key;Lcom/bumptech/glide/load/engine/EngineResource;Ljava/lang/ref/ReferenceQueue;Z)V
    //   20: aload_0
    //   21: getfield activeEngineResources : Ljava/util/Map;
    //   24: aload_1
    //   25: aload_3
    //   26: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   31: checkcast com/bumptech/glide/load/engine/ActiveResources$ResourceWeakReference
    //   34: astore_1
    //   35: aload_1
    //   36: ifnull -> 43
    //   39: aload_1
    //   40: invokevirtual reset : ()V
    //   43: aload_0
    //   44: monitorexit
    //   45: return
    //   46: astore_1
    //   47: aload_0
    //   48: monitorexit
    //   49: aload_1
    //   50: athrow
    // Exception table:
    //   from	to	target	type
    //   2	35	46	finally
    //   39	43	46	finally
  }
  
  void cleanReferenceQueue() {
    while (!this.isShutdown) {
      try {
        cleanupActiveReference((ResourceWeakReference)this.resourceReferenceQueue.remove());
        DequeuedResourceCallback dequeuedResourceCallback = this.cb;
        if (dequeuedResourceCallback != null)
          dequeuedResourceCallback.onResourceDequeued(); 
      } catch (InterruptedException interruptedException) {
        Thread.currentThread().interrupt();
      } 
    } 
  }
  
  void cleanupActiveReference(ResourceWeakReference paramResourceWeakReference) {
    // Byte code:
    //   0: aload_0
    //   1: getfield listener : Lcom/bumptech/glide/load/engine/EngineResource$ResourceListener;
    //   4: astore_2
    //   5: aload_2
    //   6: monitorenter
    //   7: aload_0
    //   8: monitorenter
    //   9: aload_0
    //   10: getfield activeEngineResources : Ljava/util/Map;
    //   13: aload_1
    //   14: getfield key : Lcom/bumptech/glide/load/Key;
    //   17: invokeinterface remove : (Ljava/lang/Object;)Ljava/lang/Object;
    //   22: pop
    //   23: aload_1
    //   24: getfield isCacheable : Z
    //   27: ifeq -> 85
    //   30: aload_1
    //   31: getfield resource : Lcom/bumptech/glide/load/engine/Resource;
    //   34: ifnonnull -> 40
    //   37: goto -> 85
    //   40: new com/bumptech/glide/load/engine/EngineResource
    //   43: astore_3
    //   44: aload_3
    //   45: aload_1
    //   46: getfield resource : Lcom/bumptech/glide/load/engine/Resource;
    //   49: iconst_1
    //   50: iconst_0
    //   51: invokespecial <init> : (Lcom/bumptech/glide/load/engine/Resource;ZZ)V
    //   54: aload_3
    //   55: aload_1
    //   56: getfield key : Lcom/bumptech/glide/load/Key;
    //   59: aload_0
    //   60: getfield listener : Lcom/bumptech/glide/load/engine/EngineResource$ResourceListener;
    //   63: invokevirtual setResourceListener : (Lcom/bumptech/glide/load/Key;Lcom/bumptech/glide/load/engine/EngineResource$ResourceListener;)V
    //   66: aload_0
    //   67: getfield listener : Lcom/bumptech/glide/load/engine/EngineResource$ResourceListener;
    //   70: aload_1
    //   71: getfield key : Lcom/bumptech/glide/load/Key;
    //   74: aload_3
    //   75: invokeinterface onResourceReleased : (Lcom/bumptech/glide/load/Key;Lcom/bumptech/glide/load/engine/EngineResource;)V
    //   80: aload_0
    //   81: monitorexit
    //   82: aload_2
    //   83: monitorexit
    //   84: return
    //   85: aload_0
    //   86: monitorexit
    //   87: aload_2
    //   88: monitorexit
    //   89: return
    //   90: astore_1
    //   91: aload_0
    //   92: monitorexit
    //   93: aload_1
    //   94: athrow
    //   95: astore_1
    //   96: aload_2
    //   97: monitorexit
    //   98: aload_1
    //   99: athrow
    // Exception table:
    //   from	to	target	type
    //   7	9	95	finally
    //   9	37	90	finally
    //   40	82	90	finally
    //   82	84	95	finally
    //   85	87	90	finally
    //   87	89	95	finally
    //   91	93	90	finally
    //   93	95	95	finally
    //   96	98	95	finally
  }
  
  void deactivate(Key paramKey) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield activeEngineResources : Ljava/util/Map;
    //   6: aload_1
    //   7: invokeinterface remove : (Ljava/lang/Object;)Ljava/lang/Object;
    //   12: checkcast com/bumptech/glide/load/engine/ActiveResources$ResourceWeakReference
    //   15: astore_1
    //   16: aload_1
    //   17: ifnull -> 24
    //   20: aload_1
    //   21: invokevirtual reset : ()V
    //   24: aload_0
    //   25: monitorexit
    //   26: return
    //   27: astore_1
    //   28: aload_0
    //   29: monitorexit
    //   30: aload_1
    //   31: athrow
    // Exception table:
    //   from	to	target	type
    //   2	16	27	finally
    //   20	24	27	finally
  }
  
  EngineResource<?> get(Key paramKey) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield activeEngineResources : Ljava/util/Map;
    //   6: aload_1
    //   7: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   12: checkcast com/bumptech/glide/load/engine/ActiveResources$ResourceWeakReference
    //   15: astore_2
    //   16: aload_2
    //   17: ifnonnull -> 24
    //   20: aload_0
    //   21: monitorexit
    //   22: aconst_null
    //   23: areturn
    //   24: aload_2
    //   25: invokevirtual get : ()Ljava/lang/Object;
    //   28: checkcast com/bumptech/glide/load/engine/EngineResource
    //   31: astore_1
    //   32: aload_1
    //   33: ifnonnull -> 41
    //   36: aload_0
    //   37: aload_2
    //   38: invokevirtual cleanupActiveReference : (Lcom/bumptech/glide/load/engine/ActiveResources$ResourceWeakReference;)V
    //   41: aload_0
    //   42: monitorexit
    //   43: aload_1
    //   44: areturn
    //   45: astore_1
    //   46: aload_0
    //   47: monitorexit
    //   48: aload_1
    //   49: athrow
    // Exception table:
    //   from	to	target	type
    //   2	16	45	finally
    //   24	32	45	finally
    //   36	41	45	finally
  }
  
  void setDequeuedResourceCallback(DequeuedResourceCallback paramDequeuedResourceCallback) {
    this.cb = paramDequeuedResourceCallback;
  }
  
  void setListener(EngineResource.ResourceListener paramResourceListener) {
    // Byte code:
    //   0: aload_1
    //   1: monitorenter
    //   2: aload_0
    //   3: monitorenter
    //   4: aload_0
    //   5: aload_1
    //   6: putfield listener : Lcom/bumptech/glide/load/engine/EngineResource$ResourceListener;
    //   9: aload_0
    //   10: monitorexit
    //   11: aload_1
    //   12: monitorexit
    //   13: return
    //   14: astore_2
    //   15: aload_0
    //   16: monitorexit
    //   17: aload_2
    //   18: athrow
    //   19: astore_2
    //   20: aload_1
    //   21: monitorexit
    //   22: aload_2
    //   23: athrow
    // Exception table:
    //   from	to	target	type
    //   2	4	19	finally
    //   4	11	14	finally
    //   11	13	19	finally
    //   15	17	14	finally
    //   17	19	19	finally
    //   20	22	19	finally
  }
  
  void shutdown() {
    this.isShutdown = true;
    Executor executor = this.monitorClearedResourcesExecutor;
    if (executor instanceof ExecutorService)
      Executors.shutdownAndAwaitTermination((ExecutorService)executor); 
  }
  
  static interface DequeuedResourceCallback {
    void onResourceDequeued();
  }
  
  static final class ResourceWeakReference extends WeakReference<EngineResource<?>> {
    final boolean isCacheable;
    
    final Key key;
    
    Resource<?> resource;
    
    ResourceWeakReference(Key param1Key, EngineResource<?> param1EngineResource, ReferenceQueue<? super EngineResource<?>> param1ReferenceQueue, boolean param1Boolean) {
      super(param1EngineResource, param1ReferenceQueue);
      this.key = (Key)Preconditions.checkNotNull(param1Key);
      if (param1EngineResource.isCacheable() && param1Boolean) {
        Resource resource = (Resource)Preconditions.checkNotNull(param1EngineResource.getResource());
      } else {
        param1Key = null;
      } 
      this.resource = (Resource<?>)param1Key;
      this.isCacheable = param1EngineResource.isCacheable();
    }
    
    void reset() {
      this.resource = null;
      clear();
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\engine\ActiveResources.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */