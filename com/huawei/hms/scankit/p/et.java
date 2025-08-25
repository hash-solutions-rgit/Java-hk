package com.huawei.hms.scankit.p;

import java.nio.charset.StandardCharsets;

final class et {
  int a;
  
  private final String b;
  
  private ex c;
  
  private ea d;
  
  private ea e;
  
  private final StringBuilder f;
  
  private int g;
  
  private ew h;
  
  private int i;
  
  et(String paramString) {
    byte[] arrayOfByte = paramString.getBytes(StandardCharsets.ISO_8859_1);
    StringBuilder stringBuilder = new StringBuilder(arrayOfByte.length);
    int i = arrayOfByte.length;
    byte b = 0;
    while (b < i) {
      char c = (char)(arrayOfByte[b] & 0xFF);
      if (c != '?' || paramString.charAt(b) == '?') {
        stringBuilder.append(c);
        b++;
        continue;
      } 
      try {
        exception = new IllegalArgumentException();
        this("Message contains characters outside ISO-8859-1 encoding.");
        throw exception;
      } catch (Exception exception) {
        throw exception;
      } 
    } 
    this.b = stringBuilder.toString();
    this.c = ex.a;
    this.f = new StringBuilder(exception.length());
    this.g = -1;
  }
  
  private int l() {
    return this.b.length() - this.i;
  }
  
  public String a() {
    return this.b;
  }
  
  public void a(char paramChar) {
    this.f.append(paramChar);
  }
  
  public void a(int paramInt) {
    this.i = paramInt;
  }
  
  public void a(ea paramea1, ea paramea2) {
    this.d = paramea1;
    this.e = paramea2;
  }
  
  public void a(ex paramex) {
    this.c = paramex;
  }
  
  public void a(String paramString) {
    this.f.append(paramString);
  }
  
  public char b() {
    return this.b.charAt(this.a);
  }
  
  public void b(int paramInt) {
    this.g = paramInt;
  }
  
  public StringBuilder c() {
    return this.f;
  }
  
  public void c(int paramInt) {
    ew ew1 = this.h;
    if (ew1 == null || paramInt > ew1.f())
      this.h = ew.a(paramInt, this.c, this.d, this.e, true); 
  }
  
  public int d() {
    return this.f.length();
  }
  
  public int e() {
    return this.g;
  }
  
  public void f() {
    this.g = -1;
  }
  
  public boolean g() {
    boolean bool;
    if (this.a < l()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public int h() {
    return l() - this.a;
  }
  
  public ew i() {
    return this.h;
  }
  
  public void j() {
    c(d());
  }
  
  public void k() {
    this.h = null;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\et.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */