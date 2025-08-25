package com.huawei.hms.scankit.p;

public final class ct {
  private final boolean a;
  
  ct(boolean paramBoolean) {
    this.a = paramBoolean;
  }
  
  public void a(aa[] paramArrayOfaa) {
    if (this.a && paramArrayOfaa != null && paramArrayOfaa.length >= 3) {
      aa aa1 = paramArrayOfaa[0];
      paramArrayOfaa[0] = paramArrayOfaa[2];
      paramArrayOfaa[2] = aa1;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ct.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */