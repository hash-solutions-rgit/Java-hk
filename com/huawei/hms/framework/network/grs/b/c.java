package com.huawei.hms.framework.network.grs.b;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.a.a;
import com.huawei.hms.framework.network.grs.b.a.a;
import com.huawei.hms.framework.network.grs.b.b.c;
import com.huawei.hms.framework.network.grs.local.b;
import com.huawei.hms.framework.network.grs.local.model.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

public class c implements a {
  private static final String a = "c";
  
  private GrsBaseInfo b;
  
  private Context c;
  
  private a d;
  
  private d e;
  
  private ArrayList<Future<d>> f = new ArrayList<Future<d>>();
  
  private ArrayList<d> g = new ArrayList<d>();
  
  private JSONArray h = new JSONArray();
  
  private ArrayList<String> i = new ArrayList<String>();
  
  private ArrayList<String> j = new ArrayList<String>();
  
  private c k;
  
  private long l = 1L;
  
  public c(GrsBaseInfo paramGrsBaseInfo, Context paramContext, a parama) {
    this.b = paramGrsBaseInfo;
    this.c = paramContext;
    this.d = parama;
    b();
  }
  
  private d a(ExecutorService paramExecutorService, ArrayList<String> paramArrayList, String paramString) {
    // Byte code:
    //   0: aconst_null
    //   1: astore #8
    //   3: iconst_0
    //   4: istore #5
    //   6: aload #8
    //   8: astore #9
    //   10: iload #5
    //   12: aload_2
    //   13: invokevirtual size : ()I
    //   16: if_icmpge -> 293
    //   19: aload_2
    //   20: iload #5
    //   22: invokevirtual get : (I)Ljava/lang/Object;
    //   25: checkcast java/lang/String
    //   28: astore #10
    //   30: aload #10
    //   32: invokestatic isEmpty : (Ljava/lang/CharSequence;)Z
    //   35: istore #7
    //   37: iconst_1
    //   38: istore #4
    //   40: iconst_1
    //   41: istore #6
    //   43: aload #8
    //   45: astore #9
    //   47: iload #7
    //   49: ifne -> 260
    //   52: aload_1
    //   53: new com/huawei/hms/framework/network/grs/b/b
    //   56: dup
    //   57: aload #10
    //   59: iload #5
    //   61: aload_0
    //   62: aload_0
    //   63: getfield c : Landroid/content/Context;
    //   66: aload_3
    //   67: invokespecial <init> : (Ljava/lang/String;ILcom/huawei/hms/framework/network/grs/b/a;Landroid/content/Context;Ljava/lang/String;)V
    //   70: invokevirtual f : ()Ljava/util/concurrent/Callable;
    //   73: invokeinterface submit : (Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;
    //   78: astore #9
    //   80: aload_0
    //   81: getfield f : Ljava/util/ArrayList;
    //   84: aload #9
    //   86: invokevirtual add : (Ljava/lang/Object;)Z
    //   89: pop
    //   90: aload #9
    //   92: aload_0
    //   93: getfield l : J
    //   96: getstatic java/util/concurrent/TimeUnit.SECONDS : Ljava/util/concurrent/TimeUnit;
    //   99: invokeinterface get : (JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    //   104: checkcast com/huawei/hms/framework/network/grs/b/d
    //   107: astore #9
    //   109: aload #9
    //   111: astore #8
    //   113: aload #9
    //   115: ifnull -> 235
    //   118: aload #9
    //   120: astore #8
    //   122: aload #9
    //   124: invokevirtual h : ()Z
    //   127: ifeq -> 235
    //   130: getstatic com/huawei/hms/framework/network/grs/b/c.a : Ljava/lang/String;
    //   133: ldc 'grs request return body is not null and is OK.'
    //   135: invokestatic i : (Ljava/lang/String;Ljava/lang/Object;)V
    //   138: iload #6
    //   140: istore #4
    //   142: goto -> 242
    //   145: astore #8
    //   147: aload #9
    //   149: astore #8
    //   151: goto -> 173
    //   154: astore #8
    //   156: goto -> 198
    //   159: astore #10
    //   161: goto -> 221
    //   164: astore #8
    //   166: aload #9
    //   168: astore #8
    //   170: goto -> 249
    //   173: getstatic com/huawei/hms/framework/network/grs/b/c.a : Ljava/lang/String;
    //   176: ldc 'the wait timed out'
    //   178: invokestatic w : (Ljava/lang/String;Ljava/lang/Object;)V
    //   181: aload #8
    //   183: astore #9
    //   185: goto -> 260
    //   188: astore #10
    //   190: aload #8
    //   192: astore #9
    //   194: aload #10
    //   196: astore #8
    //   198: getstatic com/huawei/hms/framework/network/grs/b/c.a : Ljava/lang/String;
    //   201: ldc 'the current thread was interrupted while waiting'
    //   203: aload #8
    //   205: invokestatic w : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    //   208: iload #6
    //   210: istore #4
    //   212: goto -> 242
    //   215: astore #10
    //   217: aload #8
    //   219: astore #9
    //   221: getstatic com/huawei/hms/framework/network/grs/b/c.a : Ljava/lang/String;
    //   224: ldc 'the computation threw an ExecutionException'
    //   226: aload #10
    //   228: invokestatic w : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    //   231: aload #9
    //   233: astore #8
    //   235: iconst_0
    //   236: istore #4
    //   238: aload #8
    //   240: astore #9
    //   242: aload #9
    //   244: astore #8
    //   246: goto -> 267
    //   249: getstatic com/huawei/hms/framework/network/grs/b/c.a : Ljava/lang/String;
    //   252: ldc '{requestServer} the computation was cancelled'
    //   254: invokestatic i : (Ljava/lang/String;Ljava/lang/Object;)V
    //   257: goto -> 267
    //   260: iconst_0
    //   261: istore #4
    //   263: aload #9
    //   265: astore #8
    //   267: iload #4
    //   269: ifeq -> 287
    //   272: getstatic com/huawei/hms/framework/network/grs/b/c.a : Ljava/lang/String;
    //   275: ldc 'needBreak is true so need break current circulation'
    //   277: invokestatic v : (Ljava/lang/String;Ljava/lang/Object;)V
    //   280: aload #8
    //   282: astore #9
    //   284: goto -> 293
    //   287: iinc #5, 1
    //   290: goto -> 6
    //   293: aload_0
    //   294: aload #9
    //   296: invokespecial b : (Lcom/huawei/hms/framework/network/grs/b/d;)Lcom/huawei/hms/framework/network/grs/b/d;
    //   299: areturn
    //   300: astore #9
    //   302: goto -> 249
    //   305: astore #9
    //   307: goto -> 173
    // Exception table:
    //   from	to	target	type
    //   90	109	300	java/util/concurrent/CancellationException
    //   90	109	215	java/util/concurrent/ExecutionException
    //   90	109	188	java/lang/InterruptedException
    //   90	109	305	java/util/concurrent/TimeoutException
    //   122	138	164	java/util/concurrent/CancellationException
    //   122	138	159	java/util/concurrent/ExecutionException
    //   122	138	154	java/lang/InterruptedException
    //   122	138	145	java/util/concurrent/TimeoutException
  }
  
  private d b(d paramd) {
    int i = this.f.size();
    byte b = 0;
    while (b < i && (paramd == null || !paramd.h())) {
      d d1;
      try {
        d1 = ((Future<d>)this.f.get(b)).get(40000L, TimeUnit.MILLISECONDS);
      } catch (CancellationException cancellationException) {
        Logger.i(a, "{checkResponse} when check result, find CancellationException, check others");
        d1 = paramd;
      } catch (ExecutionException executionException) {
        String str1 = a;
        String str2 = "{checkResponse} when check result, find ExecutionException, check others";
        Logger.w(str1, str2, executionException);
        d1 = paramd;
      } catch (InterruptedException interruptedException) {
        String str1 = a;
        String str2 = "{checkResponse} when check result, find InterruptedException, check others";
        Logger.w(str1, str2, interruptedException);
        d1 = paramd;
      } catch (TimeoutException timeoutException) {
        Logger.w(a, "{checkResponse} when check result, find TimeoutException, cancel current request task");
        d1 = paramd;
        if (!((Future)this.f.get(b)).isCancelled()) {
          ((Future)this.f.get(b)).cancel(true);
          d1 = paramd;
        } 
      } 
      b++;
      paramd = d1;
    } 
    return paramd;
  }
  
  private d b(ExecutorService paramExecutorService, String paramString) {
    int i;
    long l1 = SystemClock.elapsedRealtime();
    d d1 = a(paramExecutorService, this.j, paramString);
    if (d1 == null) {
      i = 0;
    } else {
      i = d1.l();
    } 
    String str = a;
    Logger.v(str, "use 2.0 interface return http's code is：{%s}", new Object[] { Integer.valueOf(i) });
    if (i == 404 || i == 401) {
      if (TextUtils.isEmpty(c()) && TextUtils.isEmpty(this.b.getAppName())) {
        Logger.i(str, "request grs server use 1.0 API must set appName,please check.");
        return null;
      } 
      this.f.clear();
      Logger.i(str, "this env has not deploy new interface,so use old interface.");
      d1 = a(paramExecutorService, this.i, paramString);
    } 
    long l2 = SystemClock.elapsedRealtime();
    e.a(this.g, l2 - l1, this.h, this.c);
    return d1;
  }
  
  private void b() {
    c c1 = a.a(this.c);
    if (c1 == null) {
      Logger.w(a, "g*s***_se****er_conf*** maybe has a big error");
      return;
    } 
    a(c1);
    List list = c1.c();
    if (list == null || list.size() <= 0) {
      Logger.v(a, "maybe grs_base_url config with [],please check.");
      return;
    } 
    if (list.size() <= 10) {
      String str1 = c1.a();
      String str2 = c1.b();
      if (list.size() > 0)
        for (String str4 : list) {
          if (!str4.startsWith("https://")) {
            Logger.w(a, "grs server just support https scheme url,please check.");
            continue;
          } 
          StringBuilder stringBuilder2 = new StringBuilder();
          stringBuilder2.append(str4);
          Locale locale = Locale.ROOT;
          if (TextUtils.isEmpty(c())) {
            str3 = this.b.getAppName();
          } else {
            str3 = c();
          } 
          stringBuilder2.append(String.format(locale, str1, new Object[] { str3 }));
          String str3 = this.b.getGrsReqParamJoint(false, false, "1.0", this.c);
          if (!TextUtils.isEmpty(str3)) {
            stringBuilder2.append("?");
            stringBuilder2.append(str3);
          } 
          str3 = stringBuilder2.toString();
          this.i.add(str3);
          StringBuilder stringBuilder1 = new StringBuilder();
          stringBuilder1.append(str4);
          stringBuilder1.append(str2);
          str4 = this.b.getGrsReqParamJoint(false, false, c(), this.c);
          if (!TextUtils.isEmpty(str4)) {
            stringBuilder1.append("?");
            stringBuilder1.append(str4);
          } 
          this.j.add(stringBuilder1.toString());
        }  
      Logger.v(a, "request to GRS server url is{%s} and {%s}", new Object[] { this.i, this.j });
      return;
    } 
    throw new IllegalArgumentException("grs_base_url's count is larger than MAX value 10");
  }
  
  private String c() {
    String str;
    a a1 = b.a(this.c.getPackageName()).a();
    if (a1 != null) {
      str = a1.a();
      Logger.v(a, "get appName from local assets is{%s}", new Object[] { str });
    } else {
      str = "";
    } 
    return str;
  }
  
  public c a() {
    return this.k;
  }
  
  public d a(ExecutorService paramExecutorService, String paramString) {
    ArrayList<String> arrayList = this.i;
    c c2 = null;
    c c1 = c2;
    if (arrayList != null)
      if (this.j == null) {
        c1 = c2;
      } else {
        try {
          byte b;
          c1 = a();
          if (c1 != null) {
            b = c1.d();
          } else {
            b = 10;
          } 
          Callable<d> callable = new Callable<d>() {
              final ExecutorService a;
              
              final String b;
              
              final c c;
              
              public d a() {
                return c.a(this.c, this.a, this.b);
              }
            };
          super(this, paramExecutorService, paramString);
          d d1 = paramExecutorService.<d>submit(callable).get(b, TimeUnit.SECONDS);
        } catch (CancellationException cancellationException) {
          Logger.i(a, "{submitExcutorTaskWithTimeout} the computation was cancelled");
          c1 = c2;
        } catch (ExecutionException executionException) {
          String str2 = a;
          String str1 = "{submitExcutorTaskWithTimeout} the computation threw an ExecutionException";
          Logger.w(str2, str1, executionException);
          c c3 = c2;
        } catch (InterruptedException interruptedException) {
          String str2 = a;
          String str1 = "{submitExcutorTaskWithTimeout} the current thread was interrupted while waiting";
          Logger.w(str2, str1, interruptedException);
          c c3 = c2;
        } catch (TimeoutException timeoutException) {
          Logger.w(a, "{submitExcutorTaskWithTimeout} the wait timed out");
          c1 = c2;
        } catch (Exception exception) {
          String str2 = a;
          String str1 = "{submitExcutorTaskWithTimeout} catch Exception";
          Logger.w(str2, str1, exception);
          c1 = c2;
        } 
      }  
    return (d)c1;
  }
  
  public void a(c paramc) {
    this.k = paramc;
  }
  
  public void a(d paramd) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield g : Ljava/util/ArrayList;
    //   6: aload_1
    //   7: invokevirtual add : (Ljava/lang/Object;)Z
    //   10: pop
    //   11: aload_0
    //   12: getfield e : Lcom/huawei/hms/framework/network/grs/b/d;
    //   15: astore #4
    //   17: aload #4
    //   19: ifnull -> 42
    //   22: aload #4
    //   24: invokevirtual h : ()Z
    //   27: ifeq -> 42
    //   30: getstatic com/huawei/hms/framework/network/grs/b/c.a : Ljava/lang/String;
    //   33: ldc_w 'grsResponseResult is ok'
    //   36: invokestatic v : (Ljava/lang/String;Ljava/lang/Object;)V
    //   39: aload_0
    //   40: monitorexit
    //   41: return
    //   42: aload_1
    //   43: invokevirtual i : ()Z
    //   46: istore_3
    //   47: iconst_0
    //   48: istore_2
    //   49: iload_3
    //   50: ifeq -> 104
    //   53: getstatic com/huawei/hms/framework/network/grs/b/c.a : Ljava/lang/String;
    //   56: ldc_w 'GRS server open 503 limiting strategy.'
    //   59: invokestatic i : (Ljava/lang/String;Ljava/lang/Object;)V
    //   62: aload_0
    //   63: getfield b : Lcom/huawei/hms/framework/network/grs/GrsBaseInfo;
    //   66: iconst_0
    //   67: iconst_1
    //   68: aload_0
    //   69: getfield c : Landroid/content/Context;
    //   72: invokevirtual getGrsParasKey : (ZZLandroid/content/Context;)Ljava/lang/String;
    //   75: astore #5
    //   77: new com/huawei/hms/framework/network/grs/c/d$a
    //   80: astore #4
    //   82: aload #4
    //   84: aload_1
    //   85: invokevirtual e : ()J
    //   88: invokestatic elapsedRealtime : ()J
    //   91: invokespecial <init> : (JJ)V
    //   94: aload #5
    //   96: aload #4
    //   98: invokestatic a : (Ljava/lang/String;Lcom/huawei/hms/framework/network/grs/c/d$a;)V
    //   101: aload_0
    //   102: monitorexit
    //   103: return
    //   104: aload_1
    //   105: invokevirtual h : ()Z
    //   108: ifne -> 123
    //   111: getstatic com/huawei/hms/framework/network/grs/b/c.a : Ljava/lang/String;
    //   114: ldc_w 'grsResponseResult has exception so need return'
    //   117: invokestatic v : (Ljava/lang/String;Ljava/lang/Object;)V
    //   120: aload_0
    //   121: monitorexit
    //   122: return
    //   123: aload_0
    //   124: aload_1
    //   125: putfield e : Lcom/huawei/hms/framework/network/grs/b/d;
    //   128: aload_0
    //   129: getfield d : Lcom/huawei/hms/framework/network/grs/a/a;
    //   132: aload_0
    //   133: getfield b : Lcom/huawei/hms/framework/network/grs/GrsBaseInfo;
    //   136: aload_1
    //   137: aload_0
    //   138: getfield c : Landroid/content/Context;
    //   141: invokevirtual a : (Lcom/huawei/hms/framework/network/grs/GrsBaseInfo;Lcom/huawei/hms/framework/network/grs/b/d;Landroid/content/Context;)V
    //   144: iload_2
    //   145: aload_0
    //   146: getfield f : Ljava/util/ArrayList;
    //   149: invokevirtual size : ()I
    //   152: if_icmpge -> 249
    //   155: aload_0
    //   156: getfield i : Ljava/util/ArrayList;
    //   159: iload_2
    //   160: invokevirtual get : (I)Ljava/lang/Object;
    //   163: checkcast java/lang/String
    //   166: aload_1
    //   167: invokevirtual k : ()Ljava/lang/String;
    //   170: invokevirtual equals : (Ljava/lang/Object;)Z
    //   173: ifne -> 243
    //   176: aload_0
    //   177: getfield j : Ljava/util/ArrayList;
    //   180: iload_2
    //   181: invokevirtual get : (I)Ljava/lang/Object;
    //   184: checkcast java/lang/String
    //   187: aload_1
    //   188: invokevirtual k : ()Ljava/lang/String;
    //   191: invokevirtual equals : (Ljava/lang/Object;)Z
    //   194: ifne -> 243
    //   197: aload_0
    //   198: getfield f : Ljava/util/ArrayList;
    //   201: iload_2
    //   202: invokevirtual get : (I)Ljava/lang/Object;
    //   205: checkcast java/util/concurrent/Future
    //   208: invokeinterface isCancelled : ()Z
    //   213: ifne -> 243
    //   216: getstatic com/huawei/hms/framework/network/grs/b/c.a : Ljava/lang/String;
    //   219: ldc_w 'future cancel'
    //   222: invokestatic i : (Ljava/lang/String;Ljava/lang/Object;)V
    //   225: aload_0
    //   226: getfield f : Ljava/util/ArrayList;
    //   229: iload_2
    //   230: invokevirtual get : (I)Ljava/lang/Object;
    //   233: checkcast java/util/concurrent/Future
    //   236: iconst_1
    //   237: invokeinterface cancel : (Z)Z
    //   242: pop
    //   243: iinc #2, 1
    //   246: goto -> 144
    //   249: aload_0
    //   250: monitorexit
    //   251: return
    //   252: astore_1
    //   253: aload_0
    //   254: monitorexit
    //   255: aload_1
    //   256: athrow
    // Exception table:
    //   from	to	target	type
    //   2	17	252	finally
    //   22	39	252	finally
    //   42	47	252	finally
    //   53	101	252	finally
    //   104	120	252	finally
    //   123	144	252	finally
    //   144	243	252	finally
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\b\c.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */