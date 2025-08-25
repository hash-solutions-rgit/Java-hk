package com.huawei.hms.scankit.p;

final class ez extends eo {
  public int a() {
    return 3;
  }
  
  int a(char paramChar, StringBuilder paramStringBuilder) {
    if (paramChar != '\r') {
      if (paramChar != ' ') {
        if (paramChar != '*') {
          if (paramChar != '>') {
            if (paramChar >= '0' && paramChar <= '9') {
              paramStringBuilder.append((char)(paramChar - 48 + 4));
            } else if (paramChar >= 'A' && paramChar <= 'Z') {
              paramStringBuilder.append((char)(paramChar - 65 + 14));
            } else {
              ev.c(paramChar);
            } 
          } else {
            paramStringBuilder.append('\002');
          } 
        } else {
          paramStringBuilder.append('\001');
        } 
      } else {
        paramStringBuilder.append('\003');
      } 
    } else {
      paramStringBuilder.append(false);
    } 
    return 1;
  }
  
  public void a(et paramet) {
    StringBuilder stringBuilder = new StringBuilder();
    while (paramet.g()) {
      char c = paramet.b();
      paramet.a++;
      a(c, stringBuilder);
      if (stringBuilder.length() % 3 == 0) {
        a(paramet, stringBuilder);
        if (ev.a(paramet.a(), paramet.a, a()) != a()) {
          paramet.b(0);
          break;
        } 
      } 
    } 
    b(paramet, stringBuilder);
  }
  
  void b(et paramet, StringBuilder paramStringBuilder) {
    paramet.j();
    int i = paramet.i().f() - paramet.d();
    int j = paramStringBuilder.length();
    paramet.a -= j;
    if (paramet.h() > 1 || i > 1 || paramet.h() != i)
      paramet.a('þ'); 
    if (paramet.e() < 0)
      paramet.b(0); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ez.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */