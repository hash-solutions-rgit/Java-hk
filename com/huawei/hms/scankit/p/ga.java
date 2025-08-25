package com.huawei.hms.scankit.p;

public final class ga {
  private cs a;
  
  private cn b;
  
  private cv c;
  
  private int d = -1;
  
  private fv e;
  
  public static boolean b(int paramInt) {
    boolean bool;
    if (paramInt >= 0 && paramInt < 8) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public fv a() {
    return this.e;
  }
  
  public void a(int paramInt) {
    this.d = paramInt;
  }
  
  public void a(cn paramcn) {
    this.b = paramcn;
  }
  
  public void a(cs paramcs) {
    this.a = paramcs;
  }
  
  public void a(cv paramcv) {
    this.c = paramcv;
  }
  
  public void a(fv paramfv) {
    this.e = paramfv;
  }
  
  public String toString() {
    StringBuilder stringBuilder = new StringBuilder(200);
    stringBuilder.append("<<\n");
    stringBuilder.append(" mode: ");
    stringBuilder.append(this.a);
    stringBuilder.append("\n ecLevel: ");
    stringBuilder.append(this.b);
    stringBuilder.append("\n version: ");
    stringBuilder.append(this.c);
    stringBuilder.append("\n maskPattern: ");
    stringBuilder.append(this.d);
    stringBuilder.append(">>\n");
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ga.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */