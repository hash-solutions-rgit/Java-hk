package com.huawei.hms.scankit.p;

public final class ea {
  private final int a;
  
  private final int b;
  
  public int a() {
    return this.a;
  }
  
  public int b() {
    return this.b;
  }
  
  public boolean equals(Object paramObject) {
    boolean bool = paramObject instanceof ea;
    boolean bool2 = false;
    boolean bool1 = bool2;
    if (bool) {
      paramObject = paramObject;
      bool1 = bool2;
      if (this.a == ((ea)paramObject).a) {
        bool1 = bool2;
        if (this.b == ((ea)paramObject).b)
          bool1 = true; 
      } 
    } 
    return bool1;
  }
  
  public int hashCode() {
    return this.a * 32713 + this.b;
  }
  
  public String toString() {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(this.a);
    stringBuilder.append("x");
    stringBuilder.append(this.b);
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ea.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */