package com.huawei.hms.scankit.p;

public class e extends Exception {
  protected static final boolean a;
  
  protected static final StackTraceElement[] b;
  
  private static final e c;
  
  static {
    boolean bool;
    if (System.getProperty("surefire.test.class.path") != null) {
      bool = true;
    } else {
      bool = false;
    } 
    a = bool;
    StackTraceElement[] arrayOfStackTraceElement = new StackTraceElement[0];
    b = arrayOfStackTraceElement;
    e e1 = new e();
    c = e1;
    e1.setStackTrace(arrayOfStackTraceElement);
  }
  
  private e() {}
  
  private e(String paramString) {
    super(paramString);
  }
  
  public static e a() {
    e e1;
    if (a) {
      e1 = new e();
    } else {
      e1 = c;
    } 
    return e1;
  }
  
  public static e a(String paramString) {
    return new e(paramString);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\e.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */