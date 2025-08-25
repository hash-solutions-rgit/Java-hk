package com.huawei.hms.framework.network.grs.b;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

public class d {
  private static final String a = "d";
  
  private Map<String, List<String>> b;
  
  private byte[] c;
  
  private int d = 0;
  
  private long e;
  
  private long f;
  
  private long g;
  
  private String h;
  
  private int i = 2;
  
  private int j = 9001;
  
  private String k = "";
  
  private String l = "";
  
  private String m = "";
  
  private long n = 0L;
  
  private Exception o;
  
  private String p;
  
  private int q;
  
  public d(int paramInt, Map<String, List<String>> paramMap, byte[] paramArrayOfbyte, long paramLong) {
    this.d = paramInt;
    this.b = paramMap;
    this.c = paramArrayOfbyte;
    this.e = paramLong;
    n();
  }
  
  public d(Exception paramException, long paramLong) {
    this.o = paramException;
    this.e = paramLong;
  }
  
  private void a(Map<String, String> paramMap) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 333
    //   4: aload_1
    //   5: invokeinterface size : ()I
    //   10: ifgt -> 16
    //   13: goto -> 333
    //   16: aload_1
    //   17: ldc 'Cache-Control'
    //   19: invokeinterface containsKey : (Ljava/lang/Object;)Z
    //   24: ifeq -> 113
    //   27: aload_1
    //   28: ldc 'Cache-Control'
    //   30: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   35: checkcast java/lang/String
    //   38: astore_1
    //   39: aload_1
    //   40: invokestatic isEmpty : (Ljava/lang/CharSequence;)Z
    //   43: ifne -> 270
    //   46: aload_1
    //   47: ldc 'max-age='
    //   49: invokevirtual contains : (Ljava/lang/CharSequence;)Z
    //   52: ifeq -> 270
    //   55: aload_1
    //   56: aload_1
    //   57: ldc 'max-age='
    //   59: invokevirtual indexOf : (Ljava/lang/String;)I
    //   62: bipush #8
    //   64: iadd
    //   65: invokevirtual substring : (I)Ljava/lang/String;
    //   68: invokestatic parseLong : (Ljava/lang/String;)J
    //   71: lstore_2
    //   72: getstatic com/huawei/hms/framework/network/grs/b/d.a : Ljava/lang/String;
    //   75: ldc 'Cache-Control value{%s}'
    //   77: iconst_1
    //   78: anewarray java/lang/Object
    //   81: dup
    //   82: iconst_0
    //   83: lload_2
    //   84: invokestatic valueOf : (J)Ljava/lang/Long;
    //   87: aastore
    //   88: invokestatic v : (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
    //   91: goto -> 272
    //   94: astore_1
    //   95: goto -> 101
    //   98: astore_1
    //   99: lconst_0
    //   100: lstore_2
    //   101: getstatic com/huawei/hms/framework/network/grs/b/d.a : Ljava/lang/String;
    //   104: ldc 'getExpireTime addHeadersToResult NumberFormatException'
    //   106: aload_1
    //   107: invokestatic w : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    //   110: goto -> 272
    //   113: aload_1
    //   114: ldc 'Expires'
    //   116: invokeinterface containsKey : (Ljava/lang/Object;)Z
    //   121: ifeq -> 262
    //   124: aload_1
    //   125: ldc 'Expires'
    //   127: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   132: checkcast java/lang/String
    //   135: astore #8
    //   137: getstatic com/huawei/hms/framework/network/grs/b/d.a : Ljava/lang/String;
    //   140: ldc 'expires is{%s}'
    //   142: iconst_1
    //   143: anewarray java/lang/Object
    //   146: dup
    //   147: iconst_0
    //   148: aload #8
    //   150: aastore
    //   151: invokestatic v : (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
    //   154: new java/text/SimpleDateFormat
    //   157: dup
    //   158: ldc 'EEE, d MMM yyyy HH:mm:ss 'GMT''
    //   160: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   163: invokespecial <init> : (Ljava/lang/String;Ljava/util/Locale;)V
    //   166: astore #7
    //   168: aconst_null
    //   169: astore #6
    //   171: aload_1
    //   172: ldc 'Date'
    //   174: invokeinterface containsKey : (Ljava/lang/Object;)Z
    //   179: ifeq -> 195
    //   182: aload_1
    //   183: ldc 'Date'
    //   185: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   190: checkcast java/lang/String
    //   193: astore #6
    //   195: aload #7
    //   197: aload #8
    //   199: invokevirtual parse : (Ljava/lang/String;)Ljava/util/Date;
    //   202: astore #8
    //   204: aload #6
    //   206: invokestatic isEmpty : (Ljava/lang/CharSequence;)Z
    //   209: ifeq -> 223
    //   212: new java/util/Date
    //   215: astore_1
    //   216: aload_1
    //   217: invokespecial <init> : ()V
    //   220: goto -> 231
    //   223: aload #7
    //   225: aload #6
    //   227: invokevirtual parse : (Ljava/lang/String;)Ljava/util/Date;
    //   230: astore_1
    //   231: aload #8
    //   233: invokevirtual getTime : ()J
    //   236: aload_1
    //   237: invokevirtual getTime : ()J
    //   240: lsub
    //   241: ldc2_w 1000
    //   244: ldiv
    //   245: lstore_2
    //   246: goto -> 272
    //   249: astore_1
    //   250: getstatic com/huawei/hms/framework/network/grs/b/d.a : Ljava/lang/String;
    //   253: ldc 'getExpireTime ParseException.'
    //   255: aload_1
    //   256: invokestatic w : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    //   259: goto -> 270
    //   262: getstatic com/huawei/hms/framework/network/grs/b/d.a : Ljava/lang/String;
    //   265: ldc 'response headers neither contains Cache-Control nor Expires.'
    //   267: invokestatic i : (Ljava/lang/String;Ljava/lang/Object;)V
    //   270: lconst_0
    //   271: lstore_2
    //   272: lload_2
    //   273: lconst_0
    //   274: lcmp
    //   275: ifle -> 289
    //   278: lload_2
    //   279: lstore #4
    //   281: lload_2
    //   282: ldc2_w 2592000
    //   285: lcmp
    //   286: ifle -> 294
    //   289: ldc2_w 86400
    //   292: lstore #4
    //   294: lload #4
    //   296: ldc2_w 1000
    //   299: lmul
    //   300: lstore_2
    //   301: getstatic com/huawei/hms/framework/network/grs/b/d.a : Ljava/lang/String;
    //   304: ldc 'convert expireTime{%s}'
    //   306: iconst_1
    //   307: anewarray java/lang/Object
    //   310: dup
    //   311: iconst_0
    //   312: lload_2
    //   313: invokestatic valueOf : (J)Ljava/lang/Long;
    //   316: aastore
    //   317: invokestatic v : (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
    //   320: aload_0
    //   321: lload_2
    //   322: invokestatic currentTimeMillis : ()J
    //   325: ladd
    //   326: invokestatic valueOf : (J)Ljava/lang/String;
    //   329: invokespecial d : (Ljava/lang/String;)V
    //   332: return
    //   333: getstatic com/huawei/hms/framework/network/grs/b/d.a : Ljava/lang/String;
    //   336: ldc 'getExpireTime {headers == null} or {headers.size() <= 0}'
    //   338: invokestatic w : (Ljava/lang/String;Ljava/lang/Object;)V
    //   341: return
    // Exception table:
    //   from	to	target	type
    //   55	72	98	java/lang/NumberFormatException
    //   72	91	94	java/lang/NumberFormatException
    //   195	220	249	java/text/ParseException
    //   223	231	249	java/text/ParseException
    //   231	246	249	java/text/ParseException
  }
  
  private void b(int paramInt) {
    this.i = paramInt;
  }
  
  private void b(String paramString) {
    this.l = paramString;
  }
  
  private void b(Map<String, String> paramMap) {
    if (paramMap == null || paramMap.size() <= 0) {
      Logger.w(a, "getExpireTime {headers == null} or {headers.size() <= 0}");
      return;
    } 
    long l2 = 0L;
    long l1 = l2;
    if (paramMap.containsKey("Retry-After")) {
      String str = paramMap.get("Retry-After");
      l1 = l2;
      if (!TextUtils.isEmpty(str))
        try {
          l1 = Long.parseLong(str);
        } catch (NumberFormatException numberFormatException) {
          Logger.w(a, "getRetryAfter addHeadersToResult NumberFormatException", numberFormatException);
          l1 = l2;
        }  
    } 
    l1 *= 1000L;
    Logger.v(a, "convert retry-afterTime{%s}", new Object[] { Long.valueOf(l1) });
    c(l1);
  }
  
  private void c(int paramInt) {
    this.j = paramInt;
  }
  
  private void c(long paramLong) {
    this.n = paramLong;
  }
  
  private void c(String paramString) {
    this.h = paramString;
  }
  
  private void d(String paramString) {
    this.m = paramString;
  }
  
  private void e(String paramString) {
    this.k = paramString;
  }
  
  private void n() {
    o();
    q();
  }
  
  private void o() {
    if (!h() && !i())
      return; 
    Map<String, String> map = p();
    try {
      if (h())
        a(map); 
      if (i())
        b(map); 
    } catch (JSONException jSONException) {
      Logger.w(a, "parseHeader catch JSONException", (Throwable)jSONException);
    } 
  }
  
  private Map<String, String> p() {
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>(16);
    Map<String, List<String>> map = this.b;
    if (map == null || map.size() <= 0) {
      Logger.v(a, "parseRespHeaders {respHeaders == null} or {respHeaders.size() <= 0}");
      return (Map)hashMap;
    } 
    for (Map.Entry<String, List<String>> entry : this.b.entrySet())
      hashMap.put(entry.getKey(), ((List)entry.getValue()).get(0)); 
    return (Map)hashMap;
  }
  
  private void q() {
    // Byte code:
    //   0: aload_0
    //   1: invokevirtual h : ()Z
    //   4: ifne -> 22
    //   7: getstatic com/huawei/hms/framework/network/grs/b/d.a : Ljava/lang/String;
    //   10: ldc_w 'GRSSDK parse server body all failed.'
    //   13: invokestatic i : (Ljava/lang/String;Ljava/lang/Object;)V
    //   16: aload_0
    //   17: iconst_2
    //   18: invokespecial b : (I)V
    //   21: return
    //   22: aload_0
    //   23: getfield c : [B
    //   26: invokestatic byte2Str : ([B)Ljava/lang/String;
    //   29: astore #4
    //   31: new org/json/JSONObject
    //   34: astore #5
    //   36: aload #5
    //   38: aload #4
    //   40: invokespecial <init> : (Ljava/lang/String;)V
    //   43: iconst_m1
    //   44: istore_1
    //   45: aload #5
    //   47: ldc_w 'isSuccess'
    //   50: invokevirtual has : (Ljava/lang/String;)Z
    //   53: ifeq -> 68
    //   56: aload #5
    //   58: ldc_w 'isSuccess'
    //   61: invokevirtual getInt : (Ljava/lang/String;)I
    //   64: istore_1
    //   65: goto -> 100
    //   68: aload #5
    //   70: ldc_w 'resultCode'
    //   73: invokevirtual has : (Ljava/lang/String;)Z
    //   76: ifeq -> 91
    //   79: aload #5
    //   81: ldc_w 'resultCode'
    //   84: invokevirtual getInt : (Ljava/lang/String;)I
    //   87: istore_1
    //   88: goto -> 100
    //   91: getstatic com/huawei/hms/framework/network/grs/b/d.a : Ljava/lang/String;
    //   94: ldc_w 'sth. wrong because server errorcode's key.'
    //   97: invokestatic e : (Ljava/lang/String;Ljava/lang/Object;)V
    //   100: aload_0
    //   101: iload_1
    //   102: invokespecial b : (I)V
    //   105: iload_1
    //   106: ifne -> 127
    //   109: aload #4
    //   111: ldc_w 'services'
    //   114: invokevirtual contains : (Ljava/lang/CharSequence;)Z
    //   117: istore_3
    //   118: iload_3
    //   119: ifeq -> 127
    //   122: iconst_1
    //   123: istore_2
    //   124: goto -> 129
    //   127: iconst_0
    //   128: istore_2
    //   129: ldc ''
    //   131: astore #4
    //   133: iload_1
    //   134: iconst_1
    //   135: if_icmpeq -> 212
    //   138: iload_2
    //   139: ifeq -> 145
    //   142: goto -> 212
    //   145: aload_0
    //   146: iconst_2
    //   147: invokespecial b : (I)V
    //   150: aload #5
    //   152: ldc_w 'errorCode'
    //   155: invokevirtual has : (Ljava/lang/String;)Z
    //   158: ifeq -> 173
    //   161: aload #5
    //   163: ldc_w 'errorCode'
    //   166: invokevirtual getInt : (Ljava/lang/String;)I
    //   169: istore_1
    //   170: goto -> 177
    //   173: sipush #9001
    //   176: istore_1
    //   177: aload_0
    //   178: iload_1
    //   179: invokespecial c : (I)V
    //   182: aload #5
    //   184: ldc_w 'errorDesc'
    //   187: invokevirtual has : (Ljava/lang/String;)Z
    //   190: ifeq -> 203
    //   193: aload #5
    //   195: ldc_w 'errorDesc'
    //   198: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
    //   201: astore #4
    //   203: aload_0
    //   204: aload #4
    //   206: invokespecial e : (Ljava/lang/String;)V
    //   209: goto -> 279
    //   212: aload_0
    //   213: aload #5
    //   215: ldc_w 'services'
    //   218: invokevirtual getJSONObject : (Ljava/lang/String;)Lorg/json/JSONObject;
    //   221: invokevirtual toString : ()Ljava/lang/String;
    //   224: invokespecial c : (Ljava/lang/String;)V
    //   227: iload_2
    //   228: ifeq -> 279
    //   231: aload #5
    //   233: ldc_w 'errorList'
    //   236: invokevirtual has : (Ljava/lang/String;)Z
    //   239: ifeq -> 252
    //   242: aload #5
    //   244: ldc_w 'errorList'
    //   247: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
    //   250: astore #4
    //   252: aload_0
    //   253: aload #4
    //   255: invokespecial b : (Ljava/lang/String;)V
    //   258: goto -> 279
    //   261: astore #4
    //   263: getstatic com/huawei/hms/framework/network/grs/b/d.a : Ljava/lang/String;
    //   266: ldc_w 'GrsResponse GrsResponse(String result) JSONException'
    //   269: aload #4
    //   271: invokestatic w : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    //   274: aload_0
    //   275: iconst_2
    //   276: invokespecial b : (I)V
    //   279: return
    // Exception table:
    //   from	to	target	type
    //   22	43	261	org/json/JSONException
    //   45	65	261	org/json/JSONException
    //   68	88	261	org/json/JSONException
    //   91	100	261	org/json/JSONException
    //   100	105	261	org/json/JSONException
    //   109	118	261	org/json/JSONException
    //   145	170	261	org/json/JSONException
    //   177	182	261	org/json/JSONException
    //   182	203	261	org/json/JSONException
    //   203	209	261	org/json/JSONException
    //   212	227	261	org/json/JSONException
    //   231	252	261	org/json/JSONException
    //   252	258	261	org/json/JSONException
  }
  
  public long a() {
    return this.f;
  }
  
  public void a(int paramInt) {
    this.q = paramInt;
  }
  
  public void a(long paramLong) {
    this.f = paramLong;
  }
  
  public void a(String paramString) {
    this.p = paramString;
  }
  
  public long b() {
    return this.g;
  }
  
  public void b(long paramLong) {
    this.g = paramLong;
  }
  
  public String c() {
    return this.h;
  }
  
  public String d() {
    return this.m;
  }
  
  public long e() {
    return this.n;
  }
  
  public int f() {
    return this.i;
  }
  
  public int g() {
    return this.j;
  }
  
  public boolean h() {
    boolean bool;
    if (this.d == 200) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean i() {
    boolean bool;
    if (this.d == 503) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public Exception j() {
    return this.o;
  }
  
  public String k() {
    return this.p;
  }
  
  public int l() {
    return this.d;
  }
  
  public long m() {
    return this.e;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\b\d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */