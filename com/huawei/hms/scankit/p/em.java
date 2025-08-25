package com.huawei.hms.scankit.p;

final class em implements es {
  private static char a(char paramChar1, char paramChar2) {
    if (ev.a(paramChar1) && ev.a(paramChar2))
      return (char)((paramChar1 - 48) * 10 + paramChar2 - 48 + 130); 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      StringBuilder stringBuilder = new StringBuilder();
      this();
      stringBuilder.append("not digits: ");
      stringBuilder.append(paramChar1);
      stringBuilder.append(paramChar2);
      this(stringBuilder.toString());
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public int a() {
    return 0;
  }
  
  public void a(et paramet) {
    if (ev.a(paramet.a(), paramet.a) >= 2) {
      paramet.a(a(paramet.a().charAt(paramet.a), paramet.a().charAt(paramet.a + 1)));
      paramet.a += 2;
    } else {
      char c = paramet.b();
      int i = ev.a(paramet.a(), paramet.a, a());
      if (i != a()) {
        if (i != 1) {
          if (i != 2) {
            if (i != 3) {
              if (i != 4) {
                if (i == 5) {
                  paramet.a('ç');
                  paramet.b(5);
                  return;
                } 
                try {
                  IllegalStateException illegalStateException = new IllegalStateException();
                  StringBuilder stringBuilder = new StringBuilder();
                  this();
                  stringBuilder.append("Illegal mode: ");
                  stringBuilder.append(i);
                  this(stringBuilder.toString());
                  throw illegalStateException;
                } catch (Exception exception) {
                  throw exception;
                } 
              } 
              exception.a('ð');
              exception.b(4);
            } else {
              exception.a('î');
              exception.b(3);
            } 
          } else {
            exception.a('ï');
            exception.b(2);
          } 
        } else {
          exception.a('æ');
          exception.b(1);
          return;
        } 
      } else if (ev.b(c)) {
        exception.a('ë');
        exception.a((char)(c - 128 + 1));
        ((et)exception).a++;
      } else {
        exception.a((char)(c + 1));
        ((et)exception).a++;
      } 
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\em.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */