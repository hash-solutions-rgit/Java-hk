package com.huawei.hms.scankit.p;

final class ef extends ek {
  private final short b;
  
  private final short c;
  
  ef(ek paramek, int paramInt1, int paramInt2) {
    super(paramek);
    this.b = (short)paramInt1;
    this.c = (short)paramInt2;
  }
  
  public void a(ai paramai, byte[] paramArrayOfbyte) {
    byte b = 0;
    while (true) {
      short s = this.c;
      if (b < s) {
        if (b == 0 || (b == 31 && s <= 62)) {
          paramai.b(31, 5);
          s = this.c;
          if (s > 62) {
            paramai.b(s - 31, 16);
          } else if (b == 0) {
            paramai.b(Math.min(s, 31), 5);
          } else {
            paramai.b(s - 31, 5);
          } 
        } 
        paramai.b(paramArrayOfbyte[this.b + b], 8);
        b++;
        continue;
      } 
      break;
    } 
  }
  
  public String toString() {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("<");
    stringBuilder.append(this.b);
    stringBuilder.append("::");
    stringBuilder.append(this.b + this.c - 1);
    stringBuilder.append('>');
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ef.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */