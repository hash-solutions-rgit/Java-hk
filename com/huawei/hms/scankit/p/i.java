package com.huawei.hms.scankit.p;

import java.util.List;

public final class i {
  private final byte[] a;
  
  private int b;
  
  private final String c;
  
  private final List<byte[]> d;
  
  private final String e;
  
  private Integer f;
  
  private Integer g;
  
  private Object h;
  
  private final int i;
  
  private final int j;
  
  public i(byte[] paramArrayOfbyte, String paramString1, List<byte[]> paramList, String paramString2) {
    this(paramArrayOfbyte, paramString1, paramList, paramString2, -1, -1);
  }
  
  public i(byte[] paramArrayOfbyte, String paramString1, List<byte[]> paramList, String paramString2, int paramInt1, int paramInt2) {
    int j;
    this.a = paramArrayOfbyte;
    if (paramArrayOfbyte == null) {
      j = 0;
    } else {
      j = paramArrayOfbyte.length * 8;
    } 
    this.b = j;
    this.c = paramString1;
    this.d = paramList;
    this.e = paramString2;
    this.i = paramInt2;
    this.j = paramInt1;
  }
  
  public void a(int paramInt) {
    this.b = paramInt;
  }
  
  public void a(Integer paramInteger) {
    this.f = paramInteger;
  }
  
  public void a(Object paramObject) {
    this.h = paramObject;
  }
  
  public byte[] a() {
    return this.a;
  }
  
  public int b() {
    return this.b;
  }
  
  public void b(Integer paramInteger) {
    this.g = paramInteger;
  }
  
  public String c() {
    return this.c;
  }
  
  public Object d() {
    return this.h;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\i.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */