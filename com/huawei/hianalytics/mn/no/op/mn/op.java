package com.huawei.hianalytics.mn.no.op.mn;

import java.util.Map;

public class op {
  private String a = "";
  
  private int b = 10;
  
  private int c = 7;
  
  private boolean d = true;
  
  private boolean e = true;
  
  private boolean f = false;
  
  private String g;
  
  private long h = 0L;
  
  private boolean mn;
  
  private boolean no;
  
  private String op;
  
  private String pq;
  
  private String qr = "";
  
  private String rs = "";
  
  private no st = new no();
  
  private String tu = "";
  
  private Map<String, String> uv;
  
  public op() {}
  
  public op(op paramop) {
    this.st = paramop.st;
    no(paramop.mn);
    mn(paramop.op);
    no(paramop.pq);
    op(paramop.qr);
    pq(paramop.rs);
    qr(paramop.tu);
    rs(paramop.a);
    mn(paramop.no);
    no(paramop.b);
    mn(paramop.c);
    op(paramop.d);
    pq(paramop.e);
    qr(paramop.f);
    mn(paramop.uv);
    st(paramop.g);
    mn(paramop.h);
  }
  
  public String a() {
    return this.rs;
  }
  
  public String b() {
    return this.tu;
  }
  
  public String c() {
    return this.a;
  }
  
  public boolean d() {
    return this.d;
  }
  
  public boolean e() {
    return this.e;
  }
  
  public boolean f() {
    return this.f;
  }
  
  public String g() {
    return this.g;
  }
  
  public long h() {
    return this.h;
  }
  
  public Map<String, String> mn() {
    return this.uv;
  }
  
  public void mn(int paramInt) {
    this.c = paramInt;
  }
  
  public void mn(long paramLong) {
    this.h = paramLong;
  }
  
  public void mn(String paramString) {
    this.op = paramString;
  }
  
  public void mn(Map<String, String> paramMap) {
    this.uv = paramMap;
  }
  
  public void mn(boolean paramBoolean) {
    this.no = paramBoolean;
  }
  
  public no no() {
    return this.st;
  }
  
  public void no(int paramInt) {
    this.b = paramInt;
  }
  
  public void no(String paramString) {
    this.pq = paramString;
  }
  
  public void no(boolean paramBoolean) {
    this.mn = paramBoolean;
  }
  
  public int op() {
    return this.c;
  }
  
  public void op(String paramString) {
    this.qr = paramString;
  }
  
  public void op(boolean paramBoolean) {
    this.d = paramBoolean;
  }
  
  public int pq() {
    return this.b;
  }
  
  public void pq(String paramString) {
    this.rs = paramString;
  }
  
  public void pq(boolean paramBoolean) {
    this.e = paramBoolean;
  }
  
  public void qr(String paramString) {
    this.tu = paramString;
  }
  
  public void qr(boolean paramBoolean) {
    this.f = paramBoolean;
  }
  
  public boolean qr() {
    return this.no;
  }
  
  public void rs(String paramString) {
    this.a = paramString;
  }
  
  public boolean rs() {
    return this.mn;
  }
  
  public String st() {
    return this.op;
  }
  
  public void st(String paramString) {
    this.g = paramString;
  }
  
  public String tu() {
    return this.pq;
  }
  
  public String uv() {
    return this.qr;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\op\mn\op.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */