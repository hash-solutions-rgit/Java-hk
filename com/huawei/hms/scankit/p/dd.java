package com.huawei.hms.scankit.p;

import android.os.Bundle;
import android.util.SparseArray;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.ml.scan.HmsScan;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public final class dd extends db {
  private volatile String h;
  
  private volatile String i;
  
  private boolean j = false;
  
  private volatile long k;
  
  private b l = new b();
  
  public dd(Bundle paramBundle, String paramString) {
    super(paramBundle, DynamicModuleInitializer.getContext());
    this.d.put("apiName", paramString);
    if ("PhotoMode".equals(paramString))
      this.j = true; 
  }
  
  public a a(boolean paramBoolean, int paramInt) {
    long l = System.currentTimeMillis();
    try {
      boolean bool = this.j;
      if (bool) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat() {
            final dd a;
          };
        super(this, "yyyyMMddHHmmss.SSS");
        return new a(l, this.h, this.i, paramBoolean, paramInt, 0);
      } 
      if (l - this.k > 1500L) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat() {
            final dd a;
          };
        super(this, "yyyyMMddHHmmss.SSS");
        String str2 = simpleDateFormat.format(Long.valueOf(l));
        String str1 = UUID.randomUUID().toString();
        if (l - this.k > 1500L) {
          this.h = str2;
          this.i = str1;
          this.k = l;
        } 
      } 
      return new a(l, this.h, this.i, paramBoolean, paramInt, 0);
    } catch (Exception exception) {
      return new a(l, this.h, this.i, paramBoolean, paramInt, 0);
    } finally {
      Exception exception = null;
    } 
  }
  
  public void a(String paramString) {
    this.d.put("algapi", paramString);
  }
  
  public void a(HmsScan[] paramArrayOfHmsScan, a parama) {
    try {
      String str1 = b;
      String str2 = c;
      if (a()) {
        boolean bool2 = false;
        byte b1 = 0;
        String str4 = str1;
        String str3 = str2;
        boolean bool1 = bool2;
        if (paramArrayOfHmsScan != null) {
          str4 = str1;
          str3 = str2;
          bool1 = bool2;
          if (paramArrayOfHmsScan.length > 0) {
            int i = paramArrayOfHmsScan.length;
            str3 = str2;
            while (b1 < i) {
              HmsScan hmsScan = paramArrayOfHmsScan[b1];
              str1 = a(hmsScan.scanType);
              str3 = b(hmsScan.scanTypeForm);
              b1++;
            } 
            bool1 = true;
            str4 = str1;
          } 
        } 
        b.a(this.l, a.b(a.a(a.a(a.a(parama, System.currentTimeMillis()), bool1), str4), str3));
        this.k = a.a(parama);
      } 
    } catch (NullPointerException nullPointerException) {
      com.huawei.hms.scankit.util.a.d("HaLog60001", "nullPoint");
    } catch (Exception exception) {
      com.huawei.hms.scankit.util.a.d("HaLog60001", "logEnd Exception");
    } 
  }
  
  public static class a {
    private int a;
    
    private String b;
    
    private String c;
    
    private long d;
    
    private long e;
    
    private String f;
    
    private String g;
    
    private boolean h;
    
    private int i;
    
    private boolean j;
    
    private a(long param1Long, String param1String1, String param1String2, boolean param1Boolean, int param1Int1, int param1Int2) {
      this.d = param1Long;
      this.b = param1String1;
      this.c = param1String2;
      this.h = param1Boolean;
      this.i = param1Int1;
      this.a = param1Int2;
    }
    
    private a a(long param1Long) {
      this.e = param1Long;
      return this;
    }
    
    private a a(String param1String) {
      this.f = param1String;
      return this;
    }
    
    private a a(boolean param1Boolean) {
      this.j = param1Boolean;
      return this;
    }
    
    private a b(String param1String) {
      this.g = param1String;
      return this;
    }
    
    public a a(int param1Int) {
      this.a = param1Int;
      return this;
    }
  }
  
  private class b {
    final dd a;
    
    private String b = b.class.getSimpleName();
    
    private Timer c = new Timer();
    
    private volatile boolean d = true;
    
    private List<dd.a> e = new ArrayList<dd.a>(10);
    
    private List<dd.a> f = new ArrayList<dd.a>(10);
    
    private b(dd this$0) {}
    
    private void a() {
      // Byte code:
      //   0: aload_0
      //   1: getfield e : Ljava/util/List;
      //   4: invokeinterface size : ()I
      //   9: ifle -> 58
      //   12: aload_0
      //   13: monitorenter
      //   14: aload_0
      //   15: getfield e : Ljava/util/List;
      //   18: astore_1
      //   19: aload_0
      //   20: getfield f : Ljava/util/List;
      //   23: astore_2
      //   24: aload_0
      //   25: aload_2
      //   26: putfield e : Ljava/util/List;
      //   29: aload_0
      //   30: aload_1
      //   31: putfield f : Ljava/util/List;
      //   34: aload_2
      //   35: invokeinterface clear : ()V
      //   40: aload_0
      //   41: monitorexit
      //   42: aload_0
      //   43: aload_0
      //   44: getfield f : Ljava/util/List;
      //   47: invokespecial a : (Ljava/util/List;)V
      //   50: goto -> 58
      //   53: astore_1
      //   54: aload_0
      //   55: monitorexit
      //   56: aload_1
      //   57: athrow
      //   58: return
      // Exception table:
      //   from	to	target	type
      //   14	42	53	finally
      //   54	56	53	finally
    }
    
    private void a(dd.a param1a) {
      // Byte code:
      //   0: aload_0
      //   1: getfield e : Ljava/util/List;
      //   4: invokeinterface size : ()I
      //   9: bipush #100
      //   11: if_icmple -> 15
      //   14: return
      //   15: aload_0
      //   16: monitorenter
      //   17: aload_0
      //   18: getfield e : Ljava/util/List;
      //   21: aload_1
      //   22: invokeinterface add : (Ljava/lang/Object;)Z
      //   27: pop
      //   28: aload_0
      //   29: getfield d : Z
      //   32: ifeq -> 62
      //   35: aload_0
      //   36: iconst_0
      //   37: putfield d : Z
      //   40: aload_0
      //   41: getfield c : Ljava/util/Timer;
      //   44: astore_2
      //   45: new com/huawei/hms/scankit/p/dd$b$1
      //   48: astore_1
      //   49: aload_1
      //   50: aload_0
      //   51: invokespecial <init> : (Lcom/huawei/hms/scankit/p/dd$b;)V
      //   54: aload_2
      //   55: aload_1
      //   56: ldc2_w 1000
      //   59: invokevirtual schedule : (Ljava/util/TimerTask;J)V
      //   62: aload_0
      //   63: monitorexit
      //   64: return
      //   65: astore_1
      //   66: aload_0
      //   67: monitorexit
      //   68: aload_1
      //   69: athrow
      // Exception table:
      //   from	to	target	type
      //   17	62	65	finally
      //   62	64	65	finally
      //   66	68	65	finally
    }
    
    private void a(List<dd.a> param1List) {
      HashSet<String> hashSet = new HashSet();
      Iterator<dd.a> iterator = param1List.iterator();
      while (iterator.hasNext())
        hashSet.add(dd.a.b(iterator.next())); 
      for (String str4 : hashSet) {
        Boolean bool = null;
        b b1 = new b();
        a a = new a();
        long l4 = Long.MAX_VALUE;
        long l2 = Long.MIN_VALUE;
        Iterator<dd.a> iterator1 = param1List.iterator();
        String str2 = "";
        String str1 = "";
        String str3 = "";
        long l7 = 0L;
        long l1 = 0L;
        long l3 = 0L;
        long l5 = 0L;
        while (iterator1.hasNext()) {
          dd.a a1 = iterator1.next();
          if (dd.a.b(a1).equals(str4)) {
            str2 = dd.a.c(a1);
            str1 = dd.a.d(a1);
            str3 = dd.a.e(a1);
            boolean bool1 = dd.a.f(a1);
            long l9 = l1 + dd.a.a(a1) - dd.a.g(a1);
            b.a(b1, dd.a.h(a1));
            a.a(a, dd.a.i(a1));
            l7++;
            long l8 = l5;
            if (dd.a.j(a1))
              l8 = l5 + 1L; 
            l5 = l3;
            if (dd.a.h(a1) != 0)
              l5 = l3 + 1L; 
            l1 = l4;
            if (dd.a.a(a1) - dd.a.g(a1) < l4)
              l1 = dd.a.a(a1) - dd.a.g(a1); 
            l3 = l2;
            if (dd.a.a(a1) - dd.a.g(a1) > l2)
              l3 = dd.a.a(a1) - dd.a.g(a1); 
            bool = Boolean.valueOf(bool1);
            l4 = l1;
            l2 = l3;
            l1 = l9;
            l3 = l5;
            l5 = l8;
          } 
        } 
        LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
        linkedHashMap.putAll(this.a.d);
        linkedHashMap.put("result", b.a(b1));
        linkedHashMap.put("imgSizeHistogram", a.a(a));
        linkedHashMap.put("callTime", str2);
        linkedHashMap.put("transId", str4);
        long l6 = l1;
        if (l7 != 0L)
          l6 = l1 / l7; 
        linkedHashMap.put("costTime", String.valueOf(l6));
        linkedHashMap.put("allCnt", String.valueOf(l7));
        linkedHashMap.put("failCnt", String.valueOf(l3));
        linkedHashMap.put("codeCnt", String.valueOf(l5));
        linkedHashMap.put("scanType", str1);
        linkedHashMap.put("sceneType", str3);
        linkedHashMap.put("min", String.valueOf(l4));
        linkedHashMap.put("max", String.valueOf(l2));
        linkedHashMap.put("algPhotoMode", String.valueOf(bool));
        dg.a().a("60001", (LinkedHashMap)linkedHashMap);
      } 
    }
    
    private class a {
      final dd.b a;
      
      private StringBuilder b = new StringBuilder(100);
      
      private AtomicInteger[] c = new AtomicInteger[] { new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger() };
      
      private String[] d = new String[] { "lt10K:", "lt100K:", "lt1M:", "lt3M:", "lt10M:", "lt40M:", "gt40M:" };
      
      private long[] e = new long[] { 10240L, 102400L, 1048576L, 3145728L, 10485760L, 41943040L, Long.MAX_VALUE };
      
      private a(dd.b this$0) {}
      
      private String a() {
        StringBuilder stringBuilder = this.b;
        int i = stringBuilder.length();
        byte b1 = 0;
        stringBuilder.delete(0, i);
        this.b.append("{");
        while (b1 < this.c.length) {
          this.b.append(this.d[b1]);
          this.b.append(this.c[b1]);
          this.b.append(",");
          b1++;
        } 
        stringBuilder = this.b;
        stringBuilder.replace(stringBuilder.length() - 1, this.b.length(), "}");
        return this.b.toString();
      }
      
      private void a(int param2Int) {
        byte b1 = 0;
        while (true) {
          AtomicInteger[] arrayOfAtomicInteger = this.c;
          if (b1 < arrayOfAtomicInteger.length) {
            if (param2Int <= this.e[b1]) {
              arrayOfAtomicInteger[b1].addAndGet(1);
              break;
            } 
            b1++;
            continue;
          } 
          break;
        } 
      }
    }
    
    private class b {
      final dd.b a;
      
      private StringBuilder b = new StringBuilder(60);
      
      private SparseArray<AtomicInteger> c = new SparseArray<AtomicInteger>(this) {
          final dd.b.b a;
        };
      
      private b(dd.b this$0) {}
      
      private String a() {
        StringBuilder stringBuilder = this.b;
        int i = stringBuilder.length();
        byte b1 = 0;
        stringBuilder.delete(0, i);
        this.b.append("{");
        while (b1 < this.c.size()) {
          this.b.append(this.c.keyAt(b1));
          this.b.append(":");
          this.b.append(this.c.valueAt(b1));
          this.b.append(",");
          b1++;
        } 
        stringBuilder = this.b;
        stringBuilder.replace(stringBuilder.length() - 1, this.b.length(), "}");
        return this.b.toString();
      }
      
      private void a(int param2Int) {
        if (this.c.get(param2Int) == null) {
          this.c.put(param2Int, new AtomicInteger(this) {
                final dd.b.b a;
              });
        } else {
          ((AtomicInteger)this.c.get(param2Int)).addAndGet(1);
        } 
      }
    }
    
    class null extends SparseArray<AtomicInteger> {
      final dd.b.b a;
      
      null(dd.b this$0) {
        put(0, new AtomicInteger());
      }
    }
    
    class null extends AtomicInteger {
      final dd.b.b a;
      
      null(dd.b this$0) {
        addAndGet(1);
      }
    }
  }
  
  class null extends TimerTask {
    final dd.b a;
    
    null(dd this$0) {}
    
    public void run() {
      try {
        dd.b.a(this.a, true);
        dd.b.a(this.a);
      } catch (Exception exception) {
        com.huawei.hms.scankit.util.a.d(dd.b.b(this.a), "onLog Exception");
      } 
    }
  }
  
  private class a {
    final dd.b a;
    
    private StringBuilder b = new StringBuilder(100);
    
    private AtomicInteger[] c = new AtomicInteger[] { new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger() };
    
    private String[] d = new String[] { "lt10K:", "lt100K:", "lt1M:", "lt3M:", "lt10M:", "lt40M:", "gt40M:" };
    
    private long[] e = new long[] { 10240L, 102400L, 1048576L, 3145728L, 10485760L, 41943040L, Long.MAX_VALUE };
    
    private a(dd this$0) {}
    
    private String a() {
      StringBuilder stringBuilder = this.b;
      int i = stringBuilder.length();
      byte b1 = 0;
      stringBuilder.delete(0, i);
      this.b.append("{");
      while (b1 < this.c.length) {
        this.b.append(this.d[b1]);
        this.b.append(this.c[b1]);
        this.b.append(",");
        b1++;
      } 
      stringBuilder = this.b;
      stringBuilder.replace(stringBuilder.length() - 1, this.b.length(), "}");
      return this.b.toString();
    }
    
    private void a(int param1Int) {
      byte b1 = 0;
      while (true) {
        AtomicInteger[] arrayOfAtomicInteger = this.c;
        if (b1 < arrayOfAtomicInteger.length) {
          if (param1Int <= this.e[b1]) {
            arrayOfAtomicInteger[b1].addAndGet(1);
            break;
          } 
          b1++;
          continue;
        } 
        break;
      } 
    }
  }
  
  private class b {
    final dd.b a;
    
    private StringBuilder b = new StringBuilder(60);
    
    private SparseArray<AtomicInteger> c = new SparseArray<AtomicInteger>(this) {
        final dd.b.b a;
      };
    
    private b(dd this$0) {}
    
    private String a() {
      StringBuilder stringBuilder = this.b;
      int i = stringBuilder.length();
      byte b1 = 0;
      stringBuilder.delete(0, i);
      this.b.append("{");
      while (b1 < this.c.size()) {
        this.b.append(this.c.keyAt(b1));
        this.b.append(":");
        this.b.append(this.c.valueAt(b1));
        this.b.append(",");
        b1++;
      } 
      stringBuilder = this.b;
      stringBuilder.replace(stringBuilder.length() - 1, this.b.length(), "}");
      return this.b.toString();
    }
    
    private void a(int param1Int) {
      if (this.c.get(param1Int) == null) {
        this.c.put(param1Int, new AtomicInteger(this) {
              final dd.b.b a;
            });
      } else {
        ((AtomicInteger)this.c.get(param1Int)).addAndGet(1);
      } 
    }
  }
  
  class null extends SparseArray<AtomicInteger> {
    final dd.b.b a;
    
    null(dd this$0) {
      put(0, new AtomicInteger());
    }
  }
  
  class null extends AtomicInteger {
    final dd.b.b a;
    
    null(dd this$0) {
      addAndGet(1);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dd.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */