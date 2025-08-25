package com.huawei.hms.scankit.p;

final class ei extends ek {
  private final short b;
  
  private final short c;
  
  ei(ek paramek, int paramInt1, int paramInt2) {
    super(paramek);
    this.b = (short)paramInt1;
    this.c = (short)paramInt2;
  }
  
  void a(ai paramai, byte[] paramArrayOfbyte) {
    paramai.b(this.b, this.c);
  }
  
  public String toString() {
    short s1 = this.b;
    short s2 = this.c;
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append('<');
    stringBuilder.append(Integer.toBinaryString(s1 & (1 << s2) - 1 | 1 << s2 | 1 << this.c).substring(1));
    stringBuilder.append('>');
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ei.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */