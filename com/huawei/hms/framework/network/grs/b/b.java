package com.huawei.hms.framework.network.grs.b;

import android.content.Context;
import android.net.Uri;
import java.util.concurrent.Callable;

public class b {
  protected d a;
  
  private String b;
  
  private a c;
  
  private int d;
  
  private Context e;
  
  private String f;
  
  public b(String paramString1, int paramInt, a parama, Context paramContext, String paramString2) {
    this.b = paramString1;
    this.c = parama;
    this.d = paramInt;
    this.e = paramContext;
    this.f = paramString2;
  }
  
  private String a(String paramString) {
    return Uri.parse(paramString).getPath();
  }
  
  private a g() {
    if (this.b.isEmpty())
      return a.c; 
    String str = a(this.b);
    return str.contains("1.0") ? a.b : (str.contains("2.0") ? a.a : a.c);
  }
  
  public String a() {
    return this.b;
  }
  
  public a b() {
    return this.c;
  }
  
  public int c() {
    return this.d;
  }
  
  public Context d() {
    return this.e;
  }
  
  public String e() {
    return this.f;
  }
  
  public Callable<d> f() {
    return (Callable<d>)(a.c.equals(g()) ? null : (a.b.equals(g()) ? new f(this.b, this.d, this.c, this.e, this.f) : new g(this.b, this.d, this.c, this.e, this.f)));
  }
  
  private enum a {
    a, b, c;
    
    private static final a[] d;
    
    static {
      a a1 = new a("GRSPOST", 0);
      a = a1;
      a a2 = new a("GRSGET", 1);
      b = a2;
      a a3 = new a("GRSDEFAULT", 2);
      c = a3;
      d = new a[] { a1, a2, a3 };
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\b\b.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */