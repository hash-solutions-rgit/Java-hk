package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.b;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;

final class ej {
  static final ej a = new ej(ek.a, 0, 0, 0);
  
  private final int b;
  
  private final ek c;
  
  private final int d;
  
  private final int e;
  
  private ej(ek paramek, int paramInt1, int paramInt2, int paramInt3) {
    this.c = paramek;
    this.b = paramInt1;
    this.d = paramInt2;
    this.e = paramInt3;
  }
  
  int a() {
    return this.b;
  }
  
  ai a(byte[] paramArrayOfbyte) {
    LinkedList<ek> linkedList = new LinkedList();
    for (ek ek1 = (b(paramArrayOfbyte.length)).c; ek1 != null; ek1 = ek1.a())
      linkedList.addFirst(ek1); 
    ai ai = new ai();
    Iterator<ek> iterator = linkedList.iterator();
    while (iterator.hasNext())
      ((ek)iterator.next()).a(ai, paramArrayOfbyte); 
    return ai;
  }
  
  ej a(int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: getfield c : Lcom/huawei/hms/scankit/p/ek;
    //   4: astore #7
    //   6: aload_0
    //   7: getfield b : I
    //   10: istore #5
    //   12: aload_0
    //   13: getfield e : I
    //   16: istore_2
    //   17: iload #5
    //   19: iconst_4
    //   20: if_icmpeq -> 39
    //   23: aload #7
    //   25: astore #6
    //   27: iload #5
    //   29: istore #4
    //   31: iload_2
    //   32: istore_3
    //   33: iload #5
    //   35: iconst_2
    //   36: if_icmpne -> 75
    //   39: getstatic com/huawei/hms/scankit/p/eh.b : [[I
    //   42: iload #5
    //   44: aaload
    //   45: iconst_0
    //   46: iaload
    //   47: istore_3
    //   48: iload_3
    //   49: bipush #16
    //   51: ishr
    //   52: istore #4
    //   54: aload #7
    //   56: ldc 65535
    //   58: iload_3
    //   59: iand
    //   60: iload #4
    //   62: invokevirtual a : (II)Lcom/huawei/hms/scankit/p/ek;
    //   65: astore #6
    //   67: iload_2
    //   68: iload #4
    //   70: iadd
    //   71: istore_3
    //   72: iconst_0
    //   73: istore #4
    //   75: aload_0
    //   76: getfield d : I
    //   79: istore_2
    //   80: iload_2
    //   81: ifeq -> 111
    //   84: iload_2
    //   85: bipush #31
    //   87: if_icmpne -> 93
    //   90: goto -> 111
    //   93: iload_2
    //   94: bipush #62
    //   96: if_icmpne -> 105
    //   99: bipush #9
    //   101: istore_2
    //   102: goto -> 114
    //   105: bipush #8
    //   107: istore_2
    //   108: goto -> 114
    //   111: bipush #18
    //   113: istore_2
    //   114: new com/huawei/hms/scankit/p/ej
    //   117: dup
    //   118: aload #6
    //   120: iload #4
    //   122: aload_0
    //   123: getfield d : I
    //   126: iconst_1
    //   127: iadd
    //   128: iload_3
    //   129: iload_2
    //   130: iadd
    //   131: invokespecial <init> : (Lcom/huawei/hms/scankit/p/ek;III)V
    //   134: astore #7
    //   136: aload #7
    //   138: astore #6
    //   140: aload #7
    //   142: getfield d : I
    //   145: sipush #2078
    //   148: if_icmpne -> 161
    //   151: aload #7
    //   153: iload_1
    //   154: iconst_1
    //   155: iadd
    //   156: invokevirtual b : (I)Lcom/huawei/hms/scankit/p/ej;
    //   159: astore #6
    //   161: aload #6
    //   163: areturn
  }
  
  ej a(int paramInt1, int paramInt2) {
    int j = this.e;
    ek ek2 = this.c;
    int i = j;
    ek ek1 = ek2;
    if (paramInt1 != this.b) {
      i = eh.b[this.b][paramInt1];
      int k = i >> 16;
      ek1 = ek2.a(0xFFFF & i, k);
      i = j + k;
    } 
    if (paramInt1 == 2) {
      j = 4;
    } else {
      j = 5;
    } 
    return new ej(ek1.a(paramInt2, j), paramInt1, 0, i + j);
  }
  
  boolean a(ej paramej) {
    // Byte code:
    //   0: aload_0
    //   1: getfield e : I
    //   4: getstatic com/huawei/hms/scankit/p/eh.b : [[I
    //   7: aload_0
    //   8: getfield b : I
    //   11: aaload
    //   12: aload_1
    //   13: getfield b : I
    //   16: iaload
    //   17: bipush #16
    //   19: ishr
    //   20: iadd
    //   21: istore_3
    //   22: aload_1
    //   23: getfield d : I
    //   26: istore #5
    //   28: iload_3
    //   29: istore_2
    //   30: iload #5
    //   32: ifle -> 60
    //   35: aload_0
    //   36: getfield d : I
    //   39: istore #4
    //   41: iload #4
    //   43: ifeq -> 55
    //   46: iload_3
    //   47: istore_2
    //   48: iload #4
    //   50: iload #5
    //   52: if_icmple -> 60
    //   55: iload_3
    //   56: bipush #10
    //   58: iadd
    //   59: istore_2
    //   60: iload_2
    //   61: aload_1
    //   62: getfield e : I
    //   65: if_icmpgt -> 74
    //   68: iconst_1
    //   69: istore #6
    //   71: goto -> 77
    //   74: iconst_0
    //   75: istore #6
    //   77: iload #6
    //   79: ireturn
  }
  
  int b() {
    return this.d;
  }
  
  ej b(int paramInt) {
    int i = this.d;
    return (i == 0) ? this : new ej(this.c.b(paramInt - i, i), this.b, 0, this.e);
  }
  
  ej b(int paramInt1, int paramInt2) {
    byte b;
    ek ek2 = this.c;
    int i = this.b;
    if (i == 2) {
      b = 4;
    } else {
      b = 5;
    } 
    ek ek1 = ek2;
    if (i >= 0) {
      ek1 = ek2;
      if (i < eh.c.length) {
        ek1 = ek2;
        if (paramInt1 > 0) {
          ek1 = ek2;
          if (paramInt1 < (eh.c[this.b]).length)
            ek1 = ek2.a(eh.c[this.b][paramInt1], b); 
        } 
      } 
    } 
    return new ej(ek1.a(paramInt2, 5), this.b, 0, this.e + b + 5);
  }
  
  int c() {
    return this.e;
  }
  
  public String toString() {
    try {
      if (b.a(eh.a, this.b))
        return String.format(Locale.ENGLISH, "%s bits=%d bytes=%d", new Object[] { eh.a[this.b], Integer.valueOf(this.e), Integer.valueOf(this.d) }); 
      ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
      this();
      throw arrayIndexOutOfBoundsException;
    } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
      throw arrayIndexOutOfBoundsException;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ej.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */