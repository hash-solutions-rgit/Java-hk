package com.huawei.hianalytics.mn.no.b;

public class mn {
  private byte[] mn = null;
  
  private int no = 1024;
  
  private int op = 0;
  
  public mn() {
    this.mn = new byte[1024];
  }
  
  public mn(int paramInt) {
    this.no = paramInt;
    this.mn = new byte[paramInt];
  }
  
  public int mn() {
    return this.op;
  }
  
  public void mn(byte[] paramArrayOfbyte, int paramInt) {
    if (paramInt <= 0)
      return; 
    byte[] arrayOfByte = this.mn;
    int i = arrayOfByte.length;
    int j = this.op;
    if (i - j >= paramInt) {
      System.arraycopy(paramArrayOfbyte, 0, arrayOfByte, j, paramInt);
    } else {
      byte[] arrayOfByte1 = new byte[arrayOfByte.length + paramInt << 1];
      System.arraycopy(arrayOfByte, 0, arrayOfByte1, 0, j);
      System.arraycopy(paramArrayOfbyte, 0, arrayOfByte1, this.op, paramInt);
      this.mn = arrayOfByte1;
    } 
    this.op += paramInt;
  }
  
  public byte[] no() {
    int i = this.op;
    if (i <= 0)
      return new byte[0]; 
    byte[] arrayOfByte = new byte[i];
    System.arraycopy(this.mn, 0, arrayOfByte, 0, i);
    return arrayOfByte;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\b\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */