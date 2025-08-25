package com.huawei.hms.scankit.p;

final class er implements es {
  private static String a(CharSequence paramCharSequence, int paramInt) {
    int i = paramCharSequence.length() - paramInt;
    if (i != 0) {
      byte b1;
      byte b2;
      char c4 = paramCharSequence.charAt(paramInt);
      char c = Character.MIN_VALUE;
      if (i >= 2) {
        b1 = paramCharSequence.charAt(paramInt + 1);
      } else {
        b1 = 0;
      } 
      if (i >= 3) {
        b2 = paramCharSequence.charAt(paramInt + 2);
      } else {
        b2 = 0;
      } 
      if (i >= 4)
        c = paramCharSequence.charAt(paramInt + 3); 
      paramInt = (c4 << 18) + (b1 << 12) + (b2 << 6) + c;
      char c2 = (char)(paramInt >> 16 & 0xFF);
      char c1 = (char)(paramInt >> 8 & 0xFF);
      char c3 = (char)(paramInt & 0xFF);
      paramCharSequence = new StringBuilder(3);
      paramCharSequence.append(c2);
      if (i >= 2)
        paramCharSequence.append(c1); 
      if (i >= 3)
        paramCharSequence.append(c3); 
      return paramCharSequence.toString();
    } 
    try {
      IllegalStateException illegalStateException = new IllegalStateException();
      this("StringBuilder must not be empty");
      throw illegalStateException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  private static void a(char paramChar, StringBuilder paramStringBuilder) {
    if (paramChar >= ' ' && paramChar <= '?') {
      paramStringBuilder.append(paramChar);
    } else if (paramChar >= '@' && paramChar <= '^') {
      paramStringBuilder.append((char)(paramChar - 64));
    } else {
      ev.c(paramChar);
    } 
  }
  
  private static void a(et paramet, CharSequence paramCharSequence) {
    try {
      int i = paramCharSequence.length();
      if (i == 0)
        return; 
      boolean bool = true;
      if (i == 1) {
        paramet.j();
        int k = paramet.i().f() - paramet.d();
        int m = paramet.h();
        int j = k;
        if (m > k) {
          paramet.c(paramet.d() + 1);
          j = paramet.i().f();
          k = paramet.d();
          j -= k;
        } 
        if (m <= j && j <= 2)
          return; 
      } 
      if (i <= 4) {
        boolean bool1;
        int j = i - 1;
        paramCharSequence = a(paramCharSequence, 0);
        if ((paramet.g() ^ true) != 0 && j <= 2) {
          bool1 = bool;
        } else {
          bool1 = false;
        } 
        bool = bool1;
        if (j <= 2) {
          paramet.c(paramet.d() + j);
          bool = bool1;
          if (paramet.i().f() - paramet.d() >= 3) {
            paramet.c(paramet.d() + paramCharSequence.length());
            bool = false;
          } 
        } 
        if (bool) {
          paramet.k();
          paramet.a -= j;
        } else {
          paramet.a((String)paramCharSequence);
        } 
        return;
      } 
      IllegalStateException illegalStateException = new IllegalStateException();
      this("Count must not exceed 4");
      throw illegalStateException;
    } finally {
      paramet.b(0);
    } 
  }
  
  public int a() {
    return 4;
  }
  
  public void a(et paramet) {
    StringBuilder stringBuilder = new StringBuilder();
    while (paramet.g()) {
      a(paramet.b(), stringBuilder);
      paramet.a++;
      if (stringBuilder.length() >= 4) {
        paramet.a(a(stringBuilder, 0));
        stringBuilder.delete(0, 4);
        if (ev.a(paramet.a(), paramet.a, a()) != a()) {
          paramet.b(0);
          break;
        } 
      } 
    } 
    stringBuilder.append('\037');
    a(paramet, stringBuilder);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\er.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */