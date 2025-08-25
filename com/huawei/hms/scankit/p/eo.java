package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.a;

class eo implements es {
  private int a(et paramet, StringBuilder paramStringBuilder1, StringBuilder paramStringBuilder2, int paramInt) {
    int i = paramStringBuilder1.length();
    paramStringBuilder1.delete(i - paramInt, i);
    paramet.a--;
    paramInt = a(paramet.b(), paramStringBuilder2);
    paramet.k();
    return paramInt;
  }
  
  private static String a(CharSequence paramCharSequence, int paramInt) {
    paramInt = paramCharSequence.charAt(paramInt) * 1600 + paramCharSequence.charAt(paramInt + 1) * 40 + paramCharSequence.charAt(paramInt + 2) + 1;
    return new String(new char[] { (char)(paramInt / 256), (char)(paramInt % 256) });
  }
  
  static void a(et paramet, StringBuilder paramStringBuilder) {
    paramet.a(a(paramStringBuilder, 0));
    paramStringBuilder.delete(0, 3);
  }
  
  public int a() {
    return 1;
  }
  
  int a(char paramChar, StringBuilder paramStringBuilder) {
    if (paramChar == ' ') {
      paramStringBuilder.append('\003');
      return 1;
    } 
    if (paramChar >= '0' && paramChar <= '9') {
      paramStringBuilder.append((char)(paramChar - 48 + 4));
      return 1;
    } 
    if (paramChar >= 'A' && paramChar <= 'Z') {
      paramStringBuilder.append((char)(paramChar - 65 + 14));
      return 1;
    } 
    if (paramChar < ' ') {
      paramStringBuilder.append(false);
      paramStringBuilder.append(paramChar);
      return 2;
    } 
    if (paramChar >= '!' && paramChar <= '/') {
      paramStringBuilder.append('\001');
      paramStringBuilder.append((char)(paramChar - 33));
      return 2;
    } 
    if (paramChar >= ':' && paramChar <= '@') {
      paramStringBuilder.append('\001');
      paramStringBuilder.append((char)(paramChar - 58 + 15));
      return 2;
    } 
    if (paramChar >= '[' && paramChar <= '_') {
      paramStringBuilder.append('\001');
      paramStringBuilder.append((char)(paramChar - 91 + 22));
      return 2;
    } 
    if (paramChar >= '`' && paramChar <= '') {
      paramStringBuilder.append('\002');
      paramStringBuilder.append((char)(paramChar - 96));
      return 2;
    } 
    paramStringBuilder.append("\001\036");
    return a((char)(paramChar - 128), paramStringBuilder) + 2;
  }
  
  public void a(et paramet) {
    StringBuilder stringBuilder = new StringBuilder();
    while (true) {
      while (true)
        break; 
      if (stringBuilder.length() % 3 == 0 && ev.a(paramet.a(), paramet.a, a()) != a()) {
        paramet.b(0);
        break;
      } 
    } 
    b(paramet, stringBuilder);
  }
  
  void b(et paramet, StringBuilder paramStringBuilder) {
    int j = paramStringBuilder.length() / 3;
    int i = paramStringBuilder.length() % 3;
    j = paramet.d() + j * 2;
    paramet.c(j);
    j = paramet.i().f() - j;
    if (i == 2) {
      paramStringBuilder.append(false);
      while (paramStringBuilder.length() >= 3)
        a(paramet, paramStringBuilder); 
      if (paramet.g())
        paramet.a('þ'); 
    } else if (j == 1 && i == 1) {
      while (paramStringBuilder.length() >= 3)
        a(paramet, paramStringBuilder); 
      if (paramet.g())
        paramet.a('þ'); 
      paramet.a--;
    } else if (i == 0) {
      while (paramStringBuilder.length() >= 3)
        a(paramet, paramStringBuilder); 
      if (j > 0 || paramet.g())
        paramet.a('þ'); 
    } else {
      try {
        IllegalStateException illegalStateException = new IllegalStateException();
        this("Unexpected case. Please report!");
        throw illegalStateException;
      } catch (Exception exception) {
        a.d("exception", "Exception");
      } 
    } 
    paramet.b(0);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\eo.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */