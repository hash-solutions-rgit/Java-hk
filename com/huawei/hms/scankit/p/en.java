package com.huawei.hms.scankit.p;

final class en implements es {
  private static char a(char paramChar, int paramInt) {
    int i = paramChar + paramInt * 149 % 255 + 1;
    return (i <= 255) ? (char)i : (char)(i - 256);
  }
  
  public int a() {
    return 5;
  }
  
  public void a(et paramet) {
    StringBuilder stringBuilder = new StringBuilder();
    boolean bool = false;
    stringBuilder.append(false);
    while (paramet.g()) {
      stringBuilder.append(paramet.b());
      paramet.a++;
      if (ev.a(paramet.a(), paramet.a, a()) != a()) {
        paramet.b(0);
        break;
      } 
    } 
    int j = stringBuilder.length() - 1;
    int i = paramet.d() + j + 1;
    paramet.c(i);
    if (paramet.i().f() - i > 0) {
      i = 1;
    } else {
      i = 0;
    } 
    if (paramet.g() || i != 0)
      if (j <= 249) {
        stringBuilder.setCharAt(0, (char)j);
      } else if (j <= 1555) {
        stringBuilder.setCharAt(0, (char)(j / 250 + 249));
        stringBuilder.insert(1, (char)(j % 250));
      } else {
        try {
          exception = new IllegalStateException();
          stringBuilder = new StringBuilder();
          this();
          stringBuilder.append("Message length not in valid ranges: ");
          stringBuilder.append(j);
          this(stringBuilder.toString());
          throw exception;
        } catch (Exception exception) {
          throw exception;
        } 
      }  
    j = stringBuilder.length();
    for (i = bool; i < j; i++)
      exception.a(a(stringBuilder.charAt(i), exception.d() + 1)); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\en.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */