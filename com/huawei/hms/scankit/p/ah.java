package com.huawei.hms.scankit.p;

public final class ah {
  private final ag a;
  
  private aj b;
  
  public ah(ag paramag) {
    if (paramag != null) {
      this.a = paramag;
      return;
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this("Binarizer must be non-null.");
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public int a() {
    return this.a.c();
  }
  
  public ah a(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    q q = this.a.a().a(paramInt1, paramInt2, paramInt3, paramInt4);
    return new ah(this.a.a(q));
  }
  
  public ai a(int paramInt, ai paramai) throws e {
    return this.a.a(paramInt, paramai);
  }
  
  public void a(aj paramaj) {
    this.b = paramaj;
  }
  
  public int b() {
    return this.a.d();
  }
  
  public aj c() throws e {
    if (this.b == null)
      this.b = this.a.b(); 
    return this.b;
  }
  
  public ag d() throws e {
    return this.a;
  }
  
  public byte[] e() {
    return this.a.a().a();
  }
  
  public String toString() {
    try {
      return c().toString();
    } catch (e e) {
      return "";
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ah.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */