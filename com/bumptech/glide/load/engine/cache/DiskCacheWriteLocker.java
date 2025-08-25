package com.bumptech.glide.load.engine.cache;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

final class DiskCacheWriteLocker {
  private final Map<String, WriteLock> locks = new HashMap<String, WriteLock>();
  
  private final WriteLockPool writeLockPool = new WriteLockPool();
  
  void acquire(String paramString) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield locks : Ljava/util/Map;
    //   6: aload_1
    //   7: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   12: checkcast com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock
    //   15: astore_3
    //   16: aload_3
    //   17: astore_2
    //   18: aload_3
    //   19: ifnonnull -> 42
    //   22: aload_0
    //   23: getfield writeLockPool : Lcom/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLockPool;
    //   26: invokevirtual obtain : ()Lcom/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock;
    //   29: astore_2
    //   30: aload_0
    //   31: getfield locks : Ljava/util/Map;
    //   34: aload_1
    //   35: aload_2
    //   36: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   41: pop
    //   42: aload_2
    //   43: aload_2
    //   44: getfield interestedThreads : I
    //   47: iconst_1
    //   48: iadd
    //   49: putfield interestedThreads : I
    //   52: aload_0
    //   53: monitorexit
    //   54: aload_2
    //   55: getfield lock : Ljava/util/concurrent/locks/Lock;
    //   58: invokeinterface lock : ()V
    //   63: return
    //   64: astore_1
    //   65: aload_0
    //   66: monitorexit
    //   67: aload_1
    //   68: athrow
    // Exception table:
    //   from	to	target	type
    //   2	16	64	finally
    //   22	42	64	finally
    //   42	54	64	finally
    //   65	67	64	finally
  }
  
  void release(String paramString) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield locks : Ljava/util/Map;
    //   6: aload_1
    //   7: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   12: invokestatic checkNotNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   15: checkcast com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock
    //   18: astore_2
    //   19: aload_2
    //   20: getfield interestedThreads : I
    //   23: iconst_1
    //   24: if_icmplt -> 163
    //   27: aload_2
    //   28: aload_2
    //   29: getfield interestedThreads : I
    //   32: iconst_1
    //   33: isub
    //   34: putfield interestedThreads : I
    //   37: aload_2
    //   38: getfield interestedThreads : I
    //   41: ifne -> 151
    //   44: aload_0
    //   45: getfield locks : Ljava/util/Map;
    //   48: aload_1
    //   49: invokeinterface remove : (Ljava/lang/Object;)Ljava/lang/Object;
    //   54: checkcast com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock
    //   57: astore #5
    //   59: aload #5
    //   61: aload_2
    //   62: invokevirtual equals : (Ljava/lang/Object;)Z
    //   65: ifeq -> 80
    //   68: aload_0
    //   69: getfield writeLockPool : Lcom/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLockPool;
    //   72: aload #5
    //   74: invokevirtual offer : (Lcom/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock;)V
    //   77: goto -> 151
    //   80: new java/lang/IllegalStateException
    //   83: astore_3
    //   84: new java/lang/StringBuilder
    //   87: astore #4
    //   89: aload #4
    //   91: invokespecial <init> : ()V
    //   94: aload #4
    //   96: ldc 'Removed the wrong lock, expected to remove: '
    //   98: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   101: pop
    //   102: aload #4
    //   104: aload_2
    //   105: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   108: pop
    //   109: aload #4
    //   111: ldc ', but actually removed: '
    //   113: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   116: pop
    //   117: aload #4
    //   119: aload #5
    //   121: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   124: pop
    //   125: aload #4
    //   127: ldc ', safeKey: '
    //   129: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   132: pop
    //   133: aload #4
    //   135: aload_1
    //   136: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   139: pop
    //   140: aload_3
    //   141: aload #4
    //   143: invokevirtual toString : ()Ljava/lang/String;
    //   146: invokespecial <init> : (Ljava/lang/String;)V
    //   149: aload_3
    //   150: athrow
    //   151: aload_0
    //   152: monitorexit
    //   153: aload_2
    //   154: getfield lock : Ljava/util/concurrent/locks/Lock;
    //   157: invokeinterface unlock : ()V
    //   162: return
    //   163: new java/lang/IllegalStateException
    //   166: astore #4
    //   168: new java/lang/StringBuilder
    //   171: astore_3
    //   172: aload_3
    //   173: invokespecial <init> : ()V
    //   176: aload_3
    //   177: ldc 'Cannot release a lock that is not held, safeKey: '
    //   179: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   182: pop
    //   183: aload_3
    //   184: aload_1
    //   185: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   188: pop
    //   189: aload_3
    //   190: ldc ', interestedThreads: '
    //   192: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   195: pop
    //   196: aload_3
    //   197: aload_2
    //   198: getfield interestedThreads : I
    //   201: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   204: pop
    //   205: aload #4
    //   207: aload_3
    //   208: invokevirtual toString : ()Ljava/lang/String;
    //   211: invokespecial <init> : (Ljava/lang/String;)V
    //   214: aload #4
    //   216: athrow
    //   217: astore_1
    //   218: aload_0
    //   219: monitorexit
    //   220: aload_1
    //   221: athrow
    // Exception table:
    //   from	to	target	type
    //   2	77	217	finally
    //   80	151	217	finally
    //   151	153	217	finally
    //   163	217	217	finally
    //   218	220	217	finally
  }
  
  private static class WriteLock {
    int interestedThreads;
    
    final Lock lock = new ReentrantLock();
  }
  
  private static class WriteLockPool {
    private static final int MAX_POOL_SIZE = 10;
    
    private final Queue<DiskCacheWriteLocker.WriteLock> pool = new ArrayDeque<DiskCacheWriteLocker.WriteLock>();
    
    DiskCacheWriteLocker.WriteLock obtain() {
      Queue<DiskCacheWriteLocker.WriteLock> queue;
      DiskCacheWriteLocker.WriteLock writeLock;
      synchronized (this.pool) {
        DiskCacheWriteLocker.WriteLock writeLock1 = this.pool.poll();
        writeLock = writeLock1;
        if (writeLock1 == null)
          writeLock = new DiskCacheWriteLocker.WriteLock(); 
        return writeLock;
      } 
    }
    
    void offer(DiskCacheWriteLocker.WriteLock param1WriteLock) {
      synchronized (this.pool) {
        if (this.pool.size() < 10)
          this.pool.offer(param1WriteLock); 
        return;
      } 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\engine\cache\DiskCacheWriteLocker.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */