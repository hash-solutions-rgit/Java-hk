package com.huawei.hms.scankit;

public class s {
  public int a;
  
  public int b;
  
  public int c;
  
  public boolean d;
  
  public boolean e;
  
  public int f;
  
  public s(int paramInt1, int paramInt2, int paramInt3) {
    this.a = paramInt1;
    this.b = paramInt2;
    this.c = paramInt3;
    this.d = false;
    this.e = false;
  }
  
  public s(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean1, boolean paramBoolean2) {
    this.a = paramInt1;
    this.b = paramInt2;
    this.c = paramInt3;
    this.d = paramBoolean1;
    this.e = paramBoolean2;
  }
  
  public s(int paramInt, boolean paramBoolean) {
    this.a = 0;
    this.b = 0;
    this.c = paramInt;
    this.d = false;
    this.e = paramBoolean;
  }
  
  public s a(int paramInt) {
    this.f = paramInt;
    return this;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\s.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */