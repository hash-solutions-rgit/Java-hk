package com.bumptech.glide.load.model;

import androidx.core.util.Pools;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MultiModelLoaderFactory {
  private static final Factory DEFAULT_FACTORY = new Factory();
  
  private static final ModelLoader<Object, Object> EMPTY_MODEL_LOADER = new EmptyModelLoader();
  
  private final Set<Entry<?, ?>> alreadyUsedEntries = new HashSet<Entry<?, ?>>();
  
  private final List<Entry<?, ?>> entries = new ArrayList<Entry<?, ?>>();
  
  private final Factory factory;
  
  private final Pools.Pool<List<Throwable>> throwableListPool;
  
  public MultiModelLoaderFactory(Pools.Pool<List<Throwable>> paramPool) {
    this(paramPool, DEFAULT_FACTORY);
  }
  
  MultiModelLoaderFactory(Pools.Pool<List<Throwable>> paramPool, Factory paramFactory) {
    this.throwableListPool = paramPool;
    this.factory = paramFactory;
  }
  
  private <Model, Data> void add(Class<Model> paramClass, Class<Data> paramClass1, ModelLoaderFactory<? extends Model, ? extends Data> paramModelLoaderFactory, boolean paramBoolean) {
    boolean bool;
    Entry<Model, Data> entry = new Entry<Model, Data>(paramClass, paramClass1, paramModelLoaderFactory);
    List<Entry<?, ?>> list = this.entries;
    if (paramBoolean) {
      bool = list.size();
    } else {
      bool = false;
    } 
    list.add(bool, entry);
  }
  
  private <Model, Data> ModelLoader<Model, Data> build(Entry<?, ?> paramEntry) {
    return (ModelLoader<Model, Data>)Preconditions.checkNotNull(paramEntry.factory.build(this));
  }
  
  private static <Model, Data> ModelLoader<Model, Data> emptyModelLoader() {
    return (ModelLoader)EMPTY_MODEL_LOADER;
  }
  
  private <Model, Data> ModelLoaderFactory<Model, Data> getFactory(Entry<?, ?> paramEntry) {
    return (ModelLoaderFactory)paramEntry.factory;
  }
  
  <Model, Data> void append(Class<Model> paramClass, Class<Data> paramClass1, ModelLoaderFactory<? extends Model, ? extends Data> paramModelLoaderFactory) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: aload_1
    //   4: aload_2
    //   5: aload_3
    //   6: iconst_1
    //   7: invokespecial add : (Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/ModelLoaderFactory;Z)V
    //   10: aload_0
    //   11: monitorexit
    //   12: return
    //   13: astore_1
    //   14: aload_0
    //   15: monitorexit
    //   16: aload_1
    //   17: athrow
    // Exception table:
    //   from	to	target	type
    //   2	10	13	finally
  }
  
  public <Model, Data> ModelLoader<Model, Data> build(Class<Model> paramClass, Class<Data> paramClass1) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: new java/util/ArrayList
    //   5: astore #6
    //   7: aload #6
    //   9: invokespecial <init> : ()V
    //   12: aload_0
    //   13: getfield entries : Ljava/util/List;
    //   16: invokeinterface iterator : ()Ljava/util/Iterator;
    //   21: astore #4
    //   23: iconst_0
    //   24: istore_3
    //   25: aload #4
    //   27: invokeinterface hasNext : ()Z
    //   32: ifeq -> 117
    //   35: aload #4
    //   37: invokeinterface next : ()Ljava/lang/Object;
    //   42: checkcast com/bumptech/glide/load/model/MultiModelLoaderFactory$Entry
    //   45: astore #5
    //   47: aload_0
    //   48: getfield alreadyUsedEntries : Ljava/util/Set;
    //   51: aload #5
    //   53: invokeinterface contains : (Ljava/lang/Object;)Z
    //   58: ifeq -> 66
    //   61: iconst_1
    //   62: istore_3
    //   63: goto -> 25
    //   66: aload #5
    //   68: aload_1
    //   69: aload_2
    //   70: invokevirtual handles : (Ljava/lang/Class;Ljava/lang/Class;)Z
    //   73: ifeq -> 25
    //   76: aload_0
    //   77: getfield alreadyUsedEntries : Ljava/util/Set;
    //   80: aload #5
    //   82: invokeinterface add : (Ljava/lang/Object;)Z
    //   87: pop
    //   88: aload #6
    //   90: aload_0
    //   91: aload #5
    //   93: invokespecial build : (Lcom/bumptech/glide/load/model/MultiModelLoaderFactory$Entry;)Lcom/bumptech/glide/load/model/ModelLoader;
    //   96: invokeinterface add : (Ljava/lang/Object;)Z
    //   101: pop
    //   102: aload_0
    //   103: getfield alreadyUsedEntries : Ljava/util/Set;
    //   106: aload #5
    //   108: invokeinterface remove : (Ljava/lang/Object;)Z
    //   113: pop
    //   114: goto -> 25
    //   117: aload #6
    //   119: invokeinterface size : ()I
    //   124: iconst_1
    //   125: if_icmple -> 146
    //   128: aload_0
    //   129: getfield factory : Lcom/bumptech/glide/load/model/MultiModelLoaderFactory$Factory;
    //   132: aload #6
    //   134: aload_0
    //   135: getfield throwableListPool : Landroidx/core/util/Pools$Pool;
    //   138: invokevirtual build : (Ljava/util/List;Landroidx/core/util/Pools$Pool;)Lcom/bumptech/glide/load/model/MultiModelLoader;
    //   141: astore_1
    //   142: aload_0
    //   143: monitorexit
    //   144: aload_1
    //   145: areturn
    //   146: aload #6
    //   148: invokeinterface size : ()I
    //   153: iconst_1
    //   154: if_icmpne -> 173
    //   157: aload #6
    //   159: iconst_0
    //   160: invokeinterface get : (I)Ljava/lang/Object;
    //   165: checkcast com/bumptech/glide/load/model/ModelLoader
    //   168: astore_1
    //   169: aload_0
    //   170: monitorexit
    //   171: aload_1
    //   172: areturn
    //   173: iload_3
    //   174: ifeq -> 185
    //   177: invokestatic emptyModelLoader : ()Lcom/bumptech/glide/load/model/ModelLoader;
    //   180: astore_1
    //   181: aload_0
    //   182: monitorexit
    //   183: aload_1
    //   184: areturn
    //   185: new com/bumptech/glide/Registry$NoModelLoaderAvailableException
    //   188: astore #4
    //   190: aload #4
    //   192: aload_1
    //   193: aload_2
    //   194: invokespecial <init> : (Ljava/lang/Class;Ljava/lang/Class;)V
    //   197: aload #4
    //   199: athrow
    //   200: astore_1
    //   201: aload_0
    //   202: getfield alreadyUsedEntries : Ljava/util/Set;
    //   205: invokeinterface clear : ()V
    //   210: aload_1
    //   211: athrow
    //   212: astore_1
    //   213: aload_0
    //   214: monitorexit
    //   215: aload_1
    //   216: athrow
    // Exception table:
    //   from	to	target	type
    //   2	23	200	finally
    //   25	61	200	finally
    //   66	114	200	finally
    //   117	142	200	finally
    //   146	169	200	finally
    //   177	181	200	finally
    //   185	200	200	finally
    //   201	212	212	finally
  }
  
  <Model> List<ModelLoader<Model, ?>> build(Class<Model> paramClass) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: new java/util/ArrayList
    //   5: astore_2
    //   6: aload_2
    //   7: invokespecial <init> : ()V
    //   10: aload_0
    //   11: getfield entries : Ljava/util/List;
    //   14: invokeinterface iterator : ()Ljava/util/Iterator;
    //   19: astore_3
    //   20: aload_3
    //   21: invokeinterface hasNext : ()Z
    //   26: ifeq -> 106
    //   29: aload_3
    //   30: invokeinterface next : ()Ljava/lang/Object;
    //   35: checkcast com/bumptech/glide/load/model/MultiModelLoaderFactory$Entry
    //   38: astore #4
    //   40: aload_0
    //   41: getfield alreadyUsedEntries : Ljava/util/Set;
    //   44: aload #4
    //   46: invokeinterface contains : (Ljava/lang/Object;)Z
    //   51: ifeq -> 57
    //   54: goto -> 20
    //   57: aload #4
    //   59: aload_1
    //   60: invokevirtual handles : (Ljava/lang/Class;)Z
    //   63: ifeq -> 20
    //   66: aload_0
    //   67: getfield alreadyUsedEntries : Ljava/util/Set;
    //   70: aload #4
    //   72: invokeinterface add : (Ljava/lang/Object;)Z
    //   77: pop
    //   78: aload_2
    //   79: aload_0
    //   80: aload #4
    //   82: invokespecial build : (Lcom/bumptech/glide/load/model/MultiModelLoaderFactory$Entry;)Lcom/bumptech/glide/load/model/ModelLoader;
    //   85: invokeinterface add : (Ljava/lang/Object;)Z
    //   90: pop
    //   91: aload_0
    //   92: getfield alreadyUsedEntries : Ljava/util/Set;
    //   95: aload #4
    //   97: invokeinterface remove : (Ljava/lang/Object;)Z
    //   102: pop
    //   103: goto -> 20
    //   106: aload_0
    //   107: monitorexit
    //   108: aload_2
    //   109: areturn
    //   110: astore_1
    //   111: aload_0
    //   112: getfield alreadyUsedEntries : Ljava/util/Set;
    //   115: invokeinterface clear : ()V
    //   120: aload_1
    //   121: athrow
    //   122: astore_1
    //   123: aload_0
    //   124: monitorexit
    //   125: aload_1
    //   126: athrow
    // Exception table:
    //   from	to	target	type
    //   2	20	110	finally
    //   20	54	110	finally
    //   57	103	110	finally
    //   111	122	122	finally
  }
  
  List<Class<?>> getDataClasses(Class<?> paramClass) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: new java/util/ArrayList
    //   5: astore #4
    //   7: aload #4
    //   9: invokespecial <init> : ()V
    //   12: aload_0
    //   13: getfield entries : Ljava/util/List;
    //   16: invokeinterface iterator : ()Ljava/util/Iterator;
    //   21: astore_2
    //   22: aload_2
    //   23: invokeinterface hasNext : ()Z
    //   28: ifeq -> 78
    //   31: aload_2
    //   32: invokeinterface next : ()Ljava/lang/Object;
    //   37: checkcast com/bumptech/glide/load/model/MultiModelLoaderFactory$Entry
    //   40: astore_3
    //   41: aload #4
    //   43: aload_3
    //   44: getfield dataClass : Ljava/lang/Class;
    //   47: invokeinterface contains : (Ljava/lang/Object;)Z
    //   52: ifne -> 22
    //   55: aload_3
    //   56: aload_1
    //   57: invokevirtual handles : (Ljava/lang/Class;)Z
    //   60: ifeq -> 22
    //   63: aload #4
    //   65: aload_3
    //   66: getfield dataClass : Ljava/lang/Class;
    //   69: invokeinterface add : (Ljava/lang/Object;)Z
    //   74: pop
    //   75: goto -> 22
    //   78: aload_0
    //   79: monitorexit
    //   80: aload #4
    //   82: areturn
    //   83: astore_1
    //   84: aload_0
    //   85: monitorexit
    //   86: aload_1
    //   87: athrow
    // Exception table:
    //   from	to	target	type
    //   2	22	83	finally
    //   22	75	83	finally
  }
  
  <Model, Data> void prepend(Class<Model> paramClass, Class<Data> paramClass1, ModelLoaderFactory<? extends Model, ? extends Data> paramModelLoaderFactory) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: aload_1
    //   4: aload_2
    //   5: aload_3
    //   6: iconst_0
    //   7: invokespecial add : (Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/ModelLoaderFactory;Z)V
    //   10: aload_0
    //   11: monitorexit
    //   12: return
    //   13: astore_1
    //   14: aload_0
    //   15: monitorexit
    //   16: aload_1
    //   17: athrow
    // Exception table:
    //   from	to	target	type
    //   2	10	13	finally
  }
  
  <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> remove(Class<Model> paramClass, Class<Data> paramClass1) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: new java/util/ArrayList
    //   5: astore #5
    //   7: aload #5
    //   9: invokespecial <init> : ()V
    //   12: aload_0
    //   13: getfield entries : Ljava/util/List;
    //   16: invokeinterface iterator : ()Ljava/util/Iterator;
    //   21: astore #4
    //   23: aload #4
    //   25: invokeinterface hasNext : ()Z
    //   30: ifeq -> 76
    //   33: aload #4
    //   35: invokeinterface next : ()Ljava/lang/Object;
    //   40: checkcast com/bumptech/glide/load/model/MultiModelLoaderFactory$Entry
    //   43: astore_3
    //   44: aload_3
    //   45: aload_1
    //   46: aload_2
    //   47: invokevirtual handles : (Ljava/lang/Class;Ljava/lang/Class;)Z
    //   50: ifeq -> 23
    //   53: aload #4
    //   55: invokeinterface remove : ()V
    //   60: aload #5
    //   62: aload_0
    //   63: aload_3
    //   64: invokespecial getFactory : (Lcom/bumptech/glide/load/model/MultiModelLoaderFactory$Entry;)Lcom/bumptech/glide/load/model/ModelLoaderFactory;
    //   67: invokeinterface add : (Ljava/lang/Object;)Z
    //   72: pop
    //   73: goto -> 23
    //   76: aload_0
    //   77: monitorexit
    //   78: aload #5
    //   80: areturn
    //   81: astore_1
    //   82: aload_0
    //   83: monitorexit
    //   84: aload_1
    //   85: athrow
    // Exception table:
    //   from	to	target	type
    //   2	23	81	finally
    //   23	73	81	finally
  }
  
  <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> replace(Class<Model> paramClass, Class<Data> paramClass1, ModelLoaderFactory<? extends Model, ? extends Data> paramModelLoaderFactory) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: aload_1
    //   4: aload_2
    //   5: invokevirtual remove : (Ljava/lang/Class;Ljava/lang/Class;)Ljava/util/List;
    //   8: astore #4
    //   10: aload_0
    //   11: aload_1
    //   12: aload_2
    //   13: aload_3
    //   14: invokevirtual append : (Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/ModelLoaderFactory;)V
    //   17: aload_0
    //   18: monitorexit
    //   19: aload #4
    //   21: areturn
    //   22: astore_1
    //   23: aload_0
    //   24: monitorexit
    //   25: aload_1
    //   26: athrow
    // Exception table:
    //   from	to	target	type
    //   2	17	22	finally
  }
  
  private static class EmptyModelLoader implements ModelLoader<Object, Object> {
    public ModelLoader.LoadData<Object> buildLoadData(Object param1Object, int param1Int1, int param1Int2, Options param1Options) {
      return null;
    }
    
    public boolean handles(Object param1Object) {
      return false;
    }
  }
  
  private static class Entry<Model, Data> {
    final Class<Data> dataClass;
    
    final ModelLoaderFactory<? extends Model, ? extends Data> factory;
    
    private final Class<Model> modelClass;
    
    public Entry(Class<Model> param1Class, Class<Data> param1Class1, ModelLoaderFactory<? extends Model, ? extends Data> param1ModelLoaderFactory) {
      this.modelClass = param1Class;
      this.dataClass = param1Class1;
      this.factory = param1ModelLoaderFactory;
    }
    
    public boolean handles(Class<?> param1Class) {
      return this.modelClass.isAssignableFrom(param1Class);
    }
    
    public boolean handles(Class<?> param1Class1, Class<?> param1Class2) {
      boolean bool;
      if (handles(param1Class1) && this.dataClass.isAssignableFrom(param1Class2)) {
        bool = true;
      } else {
        bool = false;
      } 
      return bool;
    }
  }
  
  static class Factory {
    public <Model, Data> MultiModelLoader<Model, Data> build(List<ModelLoader<Model, Data>> param1List, Pools.Pool<List<Throwable>> param1Pool) {
      return new MultiModelLoader<Model, Data>(param1List, param1Pool);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\model\MultiModelLoaderFactory.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */