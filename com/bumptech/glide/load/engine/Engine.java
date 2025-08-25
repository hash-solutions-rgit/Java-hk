package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.core.util.Pools;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

public class Engine implements EngineJobListener, MemoryCache.ResourceRemovedListener, EngineResource.ResourceListener {
  private static final int JOB_POOL_SIZE = 150;
  
  private static final String TAG = "Engine";
  
  private static final boolean VERBOSE_IS_LOGGABLE = Log.isLoggable("Engine", 2);
  
  private final ActiveResources activeResources;
  
  private final MemoryCache cache;
  
  private final DecodeJobFactory decodeJobFactory;
  
  private final LazyDiskCacheProvider diskCacheProvider;
  
  private final EngineJobFactory engineJobFactory;
  
  private final Jobs jobs;
  
  private final EngineKeyFactory keyFactory;
  
  private final ResourceRecycler resourceRecycler;
  
  Engine(MemoryCache paramMemoryCache, DiskCache.Factory paramFactory, GlideExecutor paramGlideExecutor1, GlideExecutor paramGlideExecutor2, GlideExecutor paramGlideExecutor3, GlideExecutor paramGlideExecutor4, Jobs paramJobs, EngineKeyFactory paramEngineKeyFactory, ActiveResources paramActiveResources, EngineJobFactory paramEngineJobFactory, DecodeJobFactory paramDecodeJobFactory, ResourceRecycler paramResourceRecycler, boolean paramBoolean) {
    Jobs jobs;
    EngineJobFactory engineJobFactory;
    DecodeJobFactory decodeJobFactory;
    ResourceRecycler resourceRecycler;
    this.cache = paramMemoryCache;
    LazyDiskCacheProvider lazyDiskCacheProvider = new LazyDiskCacheProvider(paramFactory);
    this.diskCacheProvider = lazyDiskCacheProvider;
    if (paramActiveResources == null)
      paramActiveResources = new ActiveResources(paramBoolean); 
    this.activeResources = paramActiveResources;
    paramActiveResources.setListener(this);
    if (paramEngineKeyFactory == null)
      paramEngineKeyFactory = new EngineKeyFactory(); 
    this.keyFactory = paramEngineKeyFactory;
    if (paramJobs == null) {
      jobs = new Jobs();
    } else {
      jobs = paramJobs;
    } 
    this.jobs = jobs;
    if (paramEngineJobFactory == null) {
      engineJobFactory = new EngineJobFactory(paramGlideExecutor1, paramGlideExecutor2, paramGlideExecutor3, paramGlideExecutor4, this);
    } else {
      engineJobFactory = paramEngineJobFactory;
    } 
    this.engineJobFactory = engineJobFactory;
    if (paramDecodeJobFactory == null) {
      decodeJobFactory = new DecodeJobFactory(lazyDiskCacheProvider);
    } else {
      decodeJobFactory = paramDecodeJobFactory;
    } 
    this.decodeJobFactory = decodeJobFactory;
    if (paramResourceRecycler == null) {
      resourceRecycler = new ResourceRecycler();
    } else {
      resourceRecycler = paramResourceRecycler;
    } 
    this.resourceRecycler = resourceRecycler;
    paramMemoryCache.setResourceRemovedListener(this);
  }
  
  public Engine(MemoryCache paramMemoryCache, DiskCache.Factory paramFactory, GlideExecutor paramGlideExecutor1, GlideExecutor paramGlideExecutor2, GlideExecutor paramGlideExecutor3, GlideExecutor paramGlideExecutor4, boolean paramBoolean) {
    this(paramMemoryCache, paramFactory, paramGlideExecutor1, paramGlideExecutor2, paramGlideExecutor3, paramGlideExecutor4, null, null, null, null, null, null, paramBoolean);
  }
  
  private EngineResource<?> getEngineResourceFromCache(Key paramKey) {
    Resource<?> resource = this.cache.remove(paramKey);
    if (resource == null) {
      resource = null;
    } else if (resource instanceof EngineResource) {
      resource = resource;
    } else {
      resource = new EngineResource(resource, true, true);
    } 
    return (EngineResource<?>)resource;
  }
  
  private EngineResource<?> loadFromActiveResources(Key paramKey, boolean paramBoolean) {
    if (!paramBoolean)
      return null; 
    EngineResource<?> engineResource = this.activeResources.get(paramKey);
    if (engineResource != null)
      engineResource.acquire(); 
    return engineResource;
  }
  
  private EngineResource<?> loadFromCache(Key paramKey, boolean paramBoolean) {
    if (!paramBoolean)
      return null; 
    EngineResource<?> engineResource = getEngineResourceFromCache(paramKey);
    if (engineResource != null) {
      engineResource.acquire();
      this.activeResources.activate(paramKey, engineResource);
    } 
    return engineResource;
  }
  
  private static void logWithTimeAndKey(String paramString, long paramLong, Key paramKey) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(paramString);
    stringBuilder.append(" in ");
    stringBuilder.append(LogTime.getElapsedMillis(paramLong));
    stringBuilder.append("ms, key: ");
    stringBuilder.append(paramKey);
    Log.v("Engine", stringBuilder.toString());
  }
  
  public void clearDiskCache() {
    this.diskCacheProvider.getDiskCache().clear();
  }
  
  public <R> LoadStatus load(GlideContext paramGlideContext, Object paramObject, Key paramKey, int paramInt1, int paramInt2, Class<?> paramClass, Class<R> paramClass1, Priority paramPriority, DiskCacheStrategy paramDiskCacheStrategy, Map<Class<?>, Transformation<?>> paramMap, boolean paramBoolean1, boolean paramBoolean2, Options paramOptions, boolean paramBoolean3, boolean paramBoolean4, boolean paramBoolean5, boolean paramBoolean6, ResourceCallback paramResourceCallback, Executor paramExecutor) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: getstatic com/bumptech/glide/load/engine/Engine.VERBOSE_IS_LOGGABLE : Z
    //   5: istore #22
    //   7: iload #22
    //   9: ifeq -> 20
    //   12: invokestatic getLogTime : ()J
    //   15: lstore #20
    //   17: goto -> 23
    //   20: lconst_0
    //   21: lstore #20
    //   23: aload_0
    //   24: getfield keyFactory : Lcom/bumptech/glide/load/engine/EngineKeyFactory;
    //   27: aload_2
    //   28: aload_3
    //   29: iload #4
    //   31: iload #5
    //   33: aload #10
    //   35: aload #6
    //   37: aload #7
    //   39: aload #13
    //   41: invokevirtual buildKey : (Ljava/lang/Object;Lcom/bumptech/glide/load/Key;IILjava/util/Map;Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/Options;)Lcom/bumptech/glide/load/engine/EngineKey;
    //   44: astore #23
    //   46: aload_0
    //   47: aload #23
    //   49: iload #14
    //   51: invokespecial loadFromActiveResources : (Lcom/bumptech/glide/load/Key;Z)Lcom/bumptech/glide/load/engine/EngineResource;
    //   54: astore #24
    //   56: aload #24
    //   58: ifnull -> 91
    //   61: aload #18
    //   63: aload #24
    //   65: getstatic com/bumptech/glide/load/DataSource.MEMORY_CACHE : Lcom/bumptech/glide/load/DataSource;
    //   68: invokeinterface onResourceReady : (Lcom/bumptech/glide/load/engine/Resource;Lcom/bumptech/glide/load/DataSource;)V
    //   73: iload #22
    //   75: ifeq -> 87
    //   78: ldc 'Loaded resource from active resources'
    //   80: lload #20
    //   82: aload #23
    //   84: invokestatic logWithTimeAndKey : (Ljava/lang/String;JLcom/bumptech/glide/load/Key;)V
    //   87: aload_0
    //   88: monitorexit
    //   89: aconst_null
    //   90: areturn
    //   91: aload_0
    //   92: aload #23
    //   94: iload #14
    //   96: invokespecial loadFromCache : (Lcom/bumptech/glide/load/Key;Z)Lcom/bumptech/glide/load/engine/EngineResource;
    //   99: astore #24
    //   101: aload #24
    //   103: ifnull -> 136
    //   106: aload #18
    //   108: aload #24
    //   110: getstatic com/bumptech/glide/load/DataSource.MEMORY_CACHE : Lcom/bumptech/glide/load/DataSource;
    //   113: invokeinterface onResourceReady : (Lcom/bumptech/glide/load/engine/Resource;Lcom/bumptech/glide/load/DataSource;)V
    //   118: iload #22
    //   120: ifeq -> 132
    //   123: ldc 'Loaded resource from cache'
    //   125: lload #20
    //   127: aload #23
    //   129: invokestatic logWithTimeAndKey : (Ljava/lang/String;JLcom/bumptech/glide/load/Key;)V
    //   132: aload_0
    //   133: monitorexit
    //   134: aconst_null
    //   135: areturn
    //   136: aload_0
    //   137: getfield jobs : Lcom/bumptech/glide/load/engine/Jobs;
    //   140: aload #23
    //   142: iload #17
    //   144: invokevirtual get : (Lcom/bumptech/glide/load/Key;Z)Lcom/bumptech/glide/load/engine/EngineJob;
    //   147: astore #24
    //   149: aload #24
    //   151: ifnull -> 194
    //   154: aload #24
    //   156: aload #18
    //   158: aload #19
    //   160: invokevirtual addCallback : (Lcom/bumptech/glide/request/ResourceCallback;Ljava/util/concurrent/Executor;)V
    //   163: iload #22
    //   165: ifeq -> 177
    //   168: ldc 'Added to existing load'
    //   170: lload #20
    //   172: aload #23
    //   174: invokestatic logWithTimeAndKey : (Ljava/lang/String;JLcom/bumptech/glide/load/Key;)V
    //   177: new com/bumptech/glide/load/engine/Engine$LoadStatus
    //   180: dup
    //   181: aload_0
    //   182: aload #18
    //   184: aload #24
    //   186: invokespecial <init> : (Lcom/bumptech/glide/load/engine/Engine;Lcom/bumptech/glide/request/ResourceCallback;Lcom/bumptech/glide/load/engine/EngineJob;)V
    //   189: astore_1
    //   190: aload_0
    //   191: monitorexit
    //   192: aload_1
    //   193: areturn
    //   194: aload_0
    //   195: getfield engineJobFactory : Lcom/bumptech/glide/load/engine/Engine$EngineJobFactory;
    //   198: aload #23
    //   200: iload #14
    //   202: iload #15
    //   204: iload #16
    //   206: iload #17
    //   208: invokevirtual build : (Lcom/bumptech/glide/load/Key;ZZZZ)Lcom/bumptech/glide/load/engine/EngineJob;
    //   211: astore #24
    //   213: aload_0
    //   214: getfield decodeJobFactory : Lcom/bumptech/glide/load/engine/Engine$DecodeJobFactory;
    //   217: aload_1
    //   218: aload_2
    //   219: aload #23
    //   221: aload_3
    //   222: iload #4
    //   224: iload #5
    //   226: aload #6
    //   228: aload #7
    //   230: aload #8
    //   232: aload #9
    //   234: aload #10
    //   236: iload #11
    //   238: iload #12
    //   240: iload #17
    //   242: aload #13
    //   244: aload #24
    //   246: invokevirtual build : (Lcom/bumptech/glide/GlideContext;Ljava/lang/Object;Lcom/bumptech/glide/load/engine/EngineKey;Lcom/bumptech/glide/load/Key;IILjava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/Priority;Lcom/bumptech/glide/load/engine/DiskCacheStrategy;Ljava/util/Map;ZZZLcom/bumptech/glide/load/Options;Lcom/bumptech/glide/load/engine/DecodeJob$Callback;)Lcom/bumptech/glide/load/engine/DecodeJob;
    //   249: astore_1
    //   250: aload_0
    //   251: getfield jobs : Lcom/bumptech/glide/load/engine/Jobs;
    //   254: aload #23
    //   256: aload #24
    //   258: invokevirtual put : (Lcom/bumptech/glide/load/Key;Lcom/bumptech/glide/load/engine/EngineJob;)V
    //   261: aload #24
    //   263: aload #18
    //   265: aload #19
    //   267: invokevirtual addCallback : (Lcom/bumptech/glide/request/ResourceCallback;Ljava/util/concurrent/Executor;)V
    //   270: aload #24
    //   272: aload_1
    //   273: invokevirtual start : (Lcom/bumptech/glide/load/engine/DecodeJob;)V
    //   276: iload #22
    //   278: ifeq -> 290
    //   281: ldc 'Started new load'
    //   283: lload #20
    //   285: aload #23
    //   287: invokestatic logWithTimeAndKey : (Ljava/lang/String;JLcom/bumptech/glide/load/Key;)V
    //   290: new com/bumptech/glide/load/engine/Engine$LoadStatus
    //   293: dup
    //   294: aload_0
    //   295: aload #18
    //   297: aload #24
    //   299: invokespecial <init> : (Lcom/bumptech/glide/load/engine/Engine;Lcom/bumptech/glide/request/ResourceCallback;Lcom/bumptech/glide/load/engine/EngineJob;)V
    //   302: astore_1
    //   303: aload_0
    //   304: monitorexit
    //   305: aload_1
    //   306: areturn
    //   307: astore_1
    //   308: aload_0
    //   309: monitorexit
    //   310: aload_1
    //   311: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	307	finally
    //   12	17	307	finally
    //   23	56	307	finally
    //   61	73	307	finally
    //   78	87	307	finally
    //   91	101	307	finally
    //   106	118	307	finally
    //   123	132	307	finally
    //   136	149	307	finally
    //   154	163	307	finally
    //   168	177	307	finally
    //   177	190	307	finally
    //   194	276	307	finally
    //   281	290	307	finally
    //   290	303	307	finally
  }
  
  public void onEngineJobCancelled(EngineJob<?> paramEngineJob, Key paramKey) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield jobs : Lcom/bumptech/glide/load/engine/Jobs;
    //   6: aload_2
    //   7: aload_1
    //   8: invokevirtual removeIfCurrent : (Lcom/bumptech/glide/load/Key;Lcom/bumptech/glide/load/engine/EngineJob;)V
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: astore_1
    //   15: aload_0
    //   16: monitorexit
    //   17: aload_1
    //   18: athrow
    // Exception table:
    //   from	to	target	type
    //   2	11	14	finally
  }
  
  public void onEngineJobComplete(EngineJob<?> paramEngineJob, Key paramKey, EngineResource<?> paramEngineResource) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_3
    //   3: ifnull -> 28
    //   6: aload_3
    //   7: aload_2
    //   8: aload_0
    //   9: invokevirtual setResourceListener : (Lcom/bumptech/glide/load/Key;Lcom/bumptech/glide/load/engine/EngineResource$ResourceListener;)V
    //   12: aload_3
    //   13: invokevirtual isCacheable : ()Z
    //   16: ifeq -> 28
    //   19: aload_0
    //   20: getfield activeResources : Lcom/bumptech/glide/load/engine/ActiveResources;
    //   23: aload_2
    //   24: aload_3
    //   25: invokevirtual activate : (Lcom/bumptech/glide/load/Key;Lcom/bumptech/glide/load/engine/EngineResource;)V
    //   28: aload_0
    //   29: getfield jobs : Lcom/bumptech/glide/load/engine/Jobs;
    //   32: aload_2
    //   33: aload_1
    //   34: invokevirtual removeIfCurrent : (Lcom/bumptech/glide/load/Key;Lcom/bumptech/glide/load/engine/EngineJob;)V
    //   37: aload_0
    //   38: monitorexit
    //   39: return
    //   40: astore_1
    //   41: aload_0
    //   42: monitorexit
    //   43: aload_1
    //   44: athrow
    // Exception table:
    //   from	to	target	type
    //   6	28	40	finally
    //   28	37	40	finally
  }
  
  public void onResourceReleased(Key paramKey, EngineResource<?> paramEngineResource) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield activeResources : Lcom/bumptech/glide/load/engine/ActiveResources;
    //   6: aload_1
    //   7: invokevirtual deactivate : (Lcom/bumptech/glide/load/Key;)V
    //   10: aload_2
    //   11: invokevirtual isCacheable : ()Z
    //   14: ifeq -> 32
    //   17: aload_0
    //   18: getfield cache : Lcom/bumptech/glide/load/engine/cache/MemoryCache;
    //   21: aload_1
    //   22: aload_2
    //   23: invokeinterface put : (Lcom/bumptech/glide/load/Key;Lcom/bumptech/glide/load/engine/Resource;)Lcom/bumptech/glide/load/engine/Resource;
    //   28: pop
    //   29: goto -> 40
    //   32: aload_0
    //   33: getfield resourceRecycler : Lcom/bumptech/glide/load/engine/ResourceRecycler;
    //   36: aload_2
    //   37: invokevirtual recycle : (Lcom/bumptech/glide/load/engine/Resource;)V
    //   40: aload_0
    //   41: monitorexit
    //   42: return
    //   43: astore_1
    //   44: aload_0
    //   45: monitorexit
    //   46: aload_1
    //   47: athrow
    // Exception table:
    //   from	to	target	type
    //   2	29	43	finally
    //   32	40	43	finally
  }
  
  public void onResourceRemoved(Resource<?> paramResource) {
    this.resourceRecycler.recycle(paramResource);
  }
  
  public void release(Resource<?> paramResource) {
    if (paramResource instanceof EngineResource) {
      ((EngineResource)paramResource).release();
      return;
    } 
    throw new IllegalArgumentException("Cannot release anything but an EngineResource");
  }
  
  public void shutdown() {
    this.engineJobFactory.shutdown();
    this.diskCacheProvider.clearDiskCacheIfCreated();
    this.activeResources.shutdown();
  }
  
  static class DecodeJobFactory {
    private int creationOrder;
    
    final DecodeJob.DiskCacheProvider diskCacheProvider;
    
    final Pools.Pool<DecodeJob<?>> pool = FactoryPools.threadSafe(150, new FactoryPools.Factory<DecodeJob<?>>() {
          final Engine.DecodeJobFactory this$0;
          
          public DecodeJob<?> create() {
            return new DecodeJob(Engine.DecodeJobFactory.this.diskCacheProvider, Engine.DecodeJobFactory.this.pool);
          }
        });
    
    DecodeJobFactory(DecodeJob.DiskCacheProvider param1DiskCacheProvider) {
      this.diskCacheProvider = param1DiskCacheProvider;
    }
    
    <R> DecodeJob<R> build(GlideContext param1GlideContext, Object param1Object, EngineKey param1EngineKey, Key param1Key, int param1Int1, int param1Int2, Class<?> param1Class, Class<R> param1Class1, Priority param1Priority, DiskCacheStrategy param1DiskCacheStrategy, Map<Class<?>, Transformation<?>> param1Map, boolean param1Boolean1, boolean param1Boolean2, boolean param1Boolean3, Options param1Options, DecodeJob.Callback<R> param1Callback) {
      DecodeJob<R> decodeJob = (DecodeJob)Preconditions.checkNotNull(this.pool.acquire());
      int i = this.creationOrder;
      this.creationOrder = i + 1;
      return decodeJob.init(param1GlideContext, param1Object, param1EngineKey, param1Key, param1Int1, param1Int2, param1Class, param1Class1, param1Priority, param1DiskCacheStrategy, param1Map, param1Boolean1, param1Boolean2, param1Boolean3, param1Options, param1Callback, i);
    }
  }
  
  class null implements FactoryPools.Factory<DecodeJob<?>> {
    final Engine.DecodeJobFactory this$0;
    
    public DecodeJob<?> create() {
      return new DecodeJob(this.this$0.diskCacheProvider, this.this$0.pool);
    }
  }
  
  static class EngineJobFactory {
    final GlideExecutor animationExecutor;
    
    final GlideExecutor diskCacheExecutor;
    
    final EngineJobListener listener;
    
    final Pools.Pool<EngineJob<?>> pool = FactoryPools.threadSafe(150, new FactoryPools.Factory<EngineJob<?>>() {
          final Engine.EngineJobFactory this$0;
          
          public EngineJob<?> create() {
            return new EngineJob(Engine.EngineJobFactory.this.diskCacheExecutor, Engine.EngineJobFactory.this.sourceExecutor, Engine.EngineJobFactory.this.sourceUnlimitedExecutor, Engine.EngineJobFactory.this.animationExecutor, Engine.EngineJobFactory.this.listener, Engine.EngineJobFactory.this.pool);
          }
        });
    
    final GlideExecutor sourceExecutor;
    
    final GlideExecutor sourceUnlimitedExecutor;
    
    EngineJobFactory(GlideExecutor param1GlideExecutor1, GlideExecutor param1GlideExecutor2, GlideExecutor param1GlideExecutor3, GlideExecutor param1GlideExecutor4, EngineJobListener param1EngineJobListener) {
      this.diskCacheExecutor = param1GlideExecutor1;
      this.sourceExecutor = param1GlideExecutor2;
      this.sourceUnlimitedExecutor = param1GlideExecutor3;
      this.animationExecutor = param1GlideExecutor4;
      this.listener = param1EngineJobListener;
    }
    
    <R> EngineJob<R> build(Key param1Key, boolean param1Boolean1, boolean param1Boolean2, boolean param1Boolean3, boolean param1Boolean4) {
      return ((EngineJob<R>)Preconditions.checkNotNull(this.pool.acquire())).init(param1Key, param1Boolean1, param1Boolean2, param1Boolean3, param1Boolean4);
    }
    
    void shutdown() {
      Executors.shutdownAndAwaitTermination((ExecutorService)this.diskCacheExecutor);
      Executors.shutdownAndAwaitTermination((ExecutorService)this.sourceExecutor);
      Executors.shutdownAndAwaitTermination((ExecutorService)this.sourceUnlimitedExecutor);
      Executors.shutdownAndAwaitTermination((ExecutorService)this.animationExecutor);
    }
  }
  
  class null implements FactoryPools.Factory<EngineJob<?>> {
    final Engine.EngineJobFactory this$0;
    
    public EngineJob<?> create() {
      return new EngineJob(this.this$0.diskCacheExecutor, this.this$0.sourceExecutor, this.this$0.sourceUnlimitedExecutor, this.this$0.animationExecutor, this.this$0.listener, this.this$0.pool);
    }
  }
  
  private static class LazyDiskCacheProvider implements DecodeJob.DiskCacheProvider {
    private volatile DiskCache diskCache;
    
    private final DiskCache.Factory factory;
    
    LazyDiskCacheProvider(DiskCache.Factory param1Factory) {
      this.factory = param1Factory;
    }
    
    void clearDiskCacheIfCreated() {
      // Byte code:
      //   0: aload_0
      //   1: monitorenter
      //   2: aload_0
      //   3: getfield diskCache : Lcom/bumptech/glide/load/engine/cache/DiskCache;
      //   6: astore_1
      //   7: aload_1
      //   8: ifnonnull -> 14
      //   11: aload_0
      //   12: monitorexit
      //   13: return
      //   14: aload_0
      //   15: getfield diskCache : Lcom/bumptech/glide/load/engine/cache/DiskCache;
      //   18: invokeinterface clear : ()V
      //   23: aload_0
      //   24: monitorexit
      //   25: return
      //   26: astore_1
      //   27: aload_0
      //   28: monitorexit
      //   29: aload_1
      //   30: athrow
      // Exception table:
      //   from	to	target	type
      //   2	7	26	finally
      //   14	23	26	finally
    }
    
    public DiskCache getDiskCache() {
      // Byte code:
      //   0: aload_0
      //   1: getfield diskCache : Lcom/bumptech/glide/load/engine/cache/DiskCache;
      //   4: ifnonnull -> 59
      //   7: aload_0
      //   8: monitorenter
      //   9: aload_0
      //   10: getfield diskCache : Lcom/bumptech/glide/load/engine/cache/DiskCache;
      //   13: ifnonnull -> 29
      //   16: aload_0
      //   17: aload_0
      //   18: getfield factory : Lcom/bumptech/glide/load/engine/cache/DiskCache$Factory;
      //   21: invokeinterface build : ()Lcom/bumptech/glide/load/engine/cache/DiskCache;
      //   26: putfield diskCache : Lcom/bumptech/glide/load/engine/cache/DiskCache;
      //   29: aload_0
      //   30: getfield diskCache : Lcom/bumptech/glide/load/engine/cache/DiskCache;
      //   33: ifnonnull -> 49
      //   36: new com/bumptech/glide/load/engine/cache/DiskCacheAdapter
      //   39: astore_1
      //   40: aload_1
      //   41: invokespecial <init> : ()V
      //   44: aload_0
      //   45: aload_1
      //   46: putfield diskCache : Lcom/bumptech/glide/load/engine/cache/DiskCache;
      //   49: aload_0
      //   50: monitorexit
      //   51: goto -> 59
      //   54: astore_1
      //   55: aload_0
      //   56: monitorexit
      //   57: aload_1
      //   58: athrow
      //   59: aload_0
      //   60: getfield diskCache : Lcom/bumptech/glide/load/engine/cache/DiskCache;
      //   63: areturn
      // Exception table:
      //   from	to	target	type
      //   9	29	54	finally
      //   29	49	54	finally
      //   49	51	54	finally
      //   55	57	54	finally
    }
  }
  
  public class LoadStatus {
    private final ResourceCallback cb;
    
    private final EngineJob<?> engineJob;
    
    final Engine this$0;
    
    LoadStatus(ResourceCallback param1ResourceCallback, EngineJob<?> param1EngineJob) {
      this.cb = param1ResourceCallback;
      this.engineJob = param1EngineJob;
    }
    
    public void cancel() {
      synchronized (Engine.this) {
        this.engineJob.removeCallback(this.cb);
        return;
      } 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\engine\Engine.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */