package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.b;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

public final class eh {
  static final String[] a = new String[] { "UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT" };
  
  static final int[][] b;
  
  static final int[][] c;
  
  private static final int[][] d;
  
  private final byte[] e;
  
  static {
    int[] arrayOfInt4 = { 590318, 0, 327710, 327709, 656318 };
    int[] arrayOfInt5 = { 327709, 327708, 656318, 0, 327710 };
    b = new int[][] { { 0, 327708, 327710, 327709, 656318 }, arrayOfInt4, { 262158, 590300, 0, 590301, 932798 }, arrayOfInt5, { 327711, 656380, 656382, 656381, 0 } };
    int[][] arrayOfInt3 = new int[5][256];
    d = arrayOfInt3;
    arrayOfInt3[0][32] = 1;
    byte b;
    for (b = 65; b <= 90; b++)
      d[0][b] = b - 65 + 2; 
    d[1][32] = 1;
    for (b = 97; b <= 122; b++)
      d[1][b] = b - 97 + 2; 
    d[2][32] = 1;
    for (b = 48; b <= 57; b++)
      d[2][b] = b - 48 + 2; 
    arrayOfInt3 = d;
    arrayOfInt3[2][44] = 12;
    arrayOfInt3[2][46] = 13;
    for (b = 0; b < 28; b++) {
      (new int[28])[0] = 0;
      (new int[28])[1] = 32;
      (new int[28])[2] = 1;
      (new int[28])[3] = 2;
      (new int[28])[4] = 3;
      (new int[28])[5] = 4;
      (new int[28])[6] = 5;
      (new int[28])[7] = 6;
      (new int[28])[8] = 7;
      (new int[28])[9] = 8;
      (new int[28])[10] = 9;
      (new int[28])[11] = 10;
      (new int[28])[12] = 11;
      (new int[28])[13] = 12;
      (new int[28])[14] = 13;
      (new int[28])[15] = 27;
      (new int[28])[16] = 28;
      (new int[28])[17] = 29;
      (new int[28])[18] = 30;
      (new int[28])[19] = 31;
      (new int[28])[20] = 64;
      (new int[28])[21] = 92;
      (new int[28])[22] = 94;
      (new int[28])[23] = 95;
      (new int[28])[24] = 96;
      (new int[28])[25] = 124;
      (new int[28])[26] = 126;
      (new int[28])[27] = 127;
      d[3][(new int[28])[b]] = b;
    } 
    int[] arrayOfInt2 = new int[31];
    arrayOfInt2[0] = 0;
    arrayOfInt2[1] = 13;
    arrayOfInt2[2] = 0;
    arrayOfInt2[3] = 0;
    arrayOfInt2[4] = 0;
    arrayOfInt2[5] = 0;
    arrayOfInt2[6] = 33;
    arrayOfInt2[7] = 39;
    arrayOfInt2[8] = 35;
    arrayOfInt2[9] = 36;
    arrayOfInt2[10] = 37;
    arrayOfInt2[11] = 38;
    arrayOfInt2[12] = 39;
    arrayOfInt2[13] = 40;
    arrayOfInt2[14] = 41;
    arrayOfInt2[15] = 42;
    arrayOfInt2[16] = 43;
    arrayOfInt2[17] = 44;
    arrayOfInt2[18] = 45;
    arrayOfInt2[19] = 46;
    arrayOfInt2[20] = 47;
    arrayOfInt2[21] = 58;
    arrayOfInt2[22] = 59;
    arrayOfInt2[23] = 60;
    arrayOfInt2[24] = 61;
    arrayOfInt2[25] = 62;
    arrayOfInt2[26] = 63;
    arrayOfInt2[27] = 91;
    arrayOfInt2[28] = 93;
    arrayOfInt2[29] = 123;
    arrayOfInt2[30] = 125;
    for (b = 0; b < 31; b++) {
      if (arrayOfInt2[b] > 0)
        d[4][arrayOfInt2[b]] = b; 
    } 
    int[][] arrayOfInt1 = new int[6][6];
    c = arrayOfInt1;
    int i = arrayOfInt1.length;
    for (b = 0; b < i; b++)
      Arrays.fill(arrayOfInt1[b], -1); 
    try {
      arrayOfInt1 = c;
      if (b.a(arrayOfInt1, 0) && b.a(arrayOfInt1[0], 4))
        arrayOfInt1[0][4] = 0; 
      if (b.a(arrayOfInt1, 1) && b.a(arrayOfInt1[1], 4))
        arrayOfInt1[1][4] = 0; 
      if (b.a(arrayOfInt1, 1) && b.a(arrayOfInt1[1], 0))
        arrayOfInt1[1][0] = 28; 
      if (b.a(arrayOfInt1, 3) && b.a(arrayOfInt1[3], 4))
        arrayOfInt1[3][4] = 0; 
      if (b.a(arrayOfInt1, 2) && b.a(arrayOfInt1[2], 4))
        arrayOfInt1[2][4] = 0; 
      if (b.a(arrayOfInt1, 2) && b.a(arrayOfInt1[2], 0))
        arrayOfInt1[2][0] = 15; 
      return;
    } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
      throw arrayIndexOutOfBoundsException;
    } 
  }
  
  public eh(byte[] paramArrayOfbyte) {
    this.e = paramArrayOfbyte;
  }
  
  private static Collection<ej> a(Iterable<ej> paramIterable) {
    LinkedList<ej> linkedList = new LinkedList();
    for (ej ej : paramIterable) {
      boolean bool1;
      boolean bool2 = true;
      Iterator<ej> iterator = linkedList.iterator();
      while (true) {
        bool1 = bool2;
        if (iterator.hasNext()) {
          ej ej1 = iterator.next();
          if (ej1.a(ej)) {
            bool1 = false;
            break;
          } 
          if (ej.a(ej1))
            iterator.remove(); 
          continue;
        } 
        break;
      } 
      if (bool1)
        linkedList.add(ej); 
    } 
    return linkedList;
  }
  
  private Collection<ej> a(Iterable<ej> paramIterable, int paramInt) {
    LinkedList<ej> linkedList = new LinkedList();
    Iterator<ej> iterator = paramIterable.iterator();
    while (iterator.hasNext())
      a(iterator.next(), paramInt, linkedList); 
    return a(linkedList);
  }
  
  private static Collection<ej> a(Iterable<ej> paramIterable, int paramInt1, int paramInt2) {
    LinkedList<ej> linkedList = new LinkedList();
    Iterator<ej> iterator = paramIterable.iterator();
    while (iterator.hasNext())
      a(iterator.next(), paramInt1, paramInt2, linkedList); 
    return a(linkedList);
  }
  
  private static void a(ej paramej, int paramInt1, int paramInt2, Collection<ej> paramCollection) {
    ej ej1 = paramej.b(paramInt1);
    paramCollection.add(ej1.a(4, paramInt2));
    if (paramej.a() != 4)
      paramCollection.add(ej1.b(4, paramInt2)); 
    if (paramInt2 == 3 || paramInt2 == 4)
      paramCollection.add(ej1.a(2, 16 - paramInt2).a(2, 1)); 
    if (paramej.b() > 0)
      paramCollection.add(paramej.a(paramInt1).a(paramInt1 + 1)); 
  }
  
  private void a(ej paramej, int paramInt, Collection<ej> paramCollection) {
    if (b.a(this.e, paramInt)) {
      boolean bool;
      char c = (char)(this.e[paramInt] & 0xFF);
      int[][] arrayOfInt = d;
      if (b.a(arrayOfInt, paramej.a()) && b.a(arrayOfInt[paramej.a()], c) && arrayOfInt[paramej.a()][c] > 0) {
        bool = true;
      } else {
        bool = false;
      } 
      arrayOfInt = null;
      byte b = 0;
      while (b <= 4) {
        boolean bool1;
        ej ej2;
        int[][] arrayOfInt1 = d;
        if (b.a(arrayOfInt1, b) && b.a(arrayOfInt1[b], c)) {
          bool1 = arrayOfInt1[b][c];
        } else {
          bool1 = false;
        } 
        int[][] arrayOfInt2 = arrayOfInt;
        if (bool1) {
          ej ej3;
          arrayOfInt1 = arrayOfInt;
          if (arrayOfInt == null)
            ej3 = paramej.b(paramInt); 
          if (!bool || b == paramej.a() || b == 2)
            paramCollection.add(ej3.a(b, bool1)); 
          ej2 = ej3;
          if (!bool) {
            ej2 = ej3;
            if (c[paramej.a()][b] >= 0) {
              paramCollection.add(ej3.b(b, bool1));
              ej2 = ej3;
            } 
          } 
        } 
        b++;
        ej ej1 = ej2;
      } 
      arrayOfInt = d;
      if (b.a(arrayOfInt, paramej.a()) && b.a(arrayOfInt[paramej.a()], c) && (paramej.b() > 0 || arrayOfInt[paramej.a()][c] == 0))
        paramCollection.add(paramej.a(paramInt)); 
    } 
  }
  
  public ai a() {
    // Byte code:
    //   0: getstatic com/huawei/hms/scankit/p/ej.a : Lcom/huawei/hms/scankit/p/ej;
    //   3: invokestatic singletonList : (Ljava/lang/Object;)Ljava/util/List;
    //   6: astore #5
    //   8: iconst_0
    //   9: istore_2
    //   10: aload_0
    //   11: getfield e : [B
    //   14: astore #6
    //   16: iload_2
    //   17: aload #6
    //   19: arraylength
    //   20: if_icmpge -> 160
    //   23: iload_2
    //   24: iconst_1
    //   25: iadd
    //   26: istore_3
    //   27: iload_3
    //   28: aload #6
    //   30: arraylength
    //   31: if_icmpge -> 42
    //   34: aload #6
    //   36: iload_3
    //   37: baload
    //   38: istore_1
    //   39: goto -> 44
    //   42: iconst_0
    //   43: istore_1
    //   44: aload #6
    //   46: iload_2
    //   47: baload
    //   48: istore #4
    //   50: iload #4
    //   52: bipush #13
    //   54: if_icmpeq -> 116
    //   57: iload #4
    //   59: bipush #44
    //   61: if_icmpeq -> 105
    //   64: iload #4
    //   66: bipush #46
    //   68: if_icmpeq -> 94
    //   71: iload #4
    //   73: bipush #58
    //   75: if_icmpeq -> 83
    //   78: iconst_0
    //   79: istore_1
    //   80: goto -> 124
    //   83: iload_1
    //   84: bipush #32
    //   86: if_icmpne -> 78
    //   89: iconst_5
    //   90: istore_1
    //   91: goto -> 124
    //   94: iload_1
    //   95: bipush #32
    //   97: if_icmpne -> 78
    //   100: iconst_3
    //   101: istore_1
    //   102: goto -> 124
    //   105: iload_1
    //   106: bipush #32
    //   108: if_icmpne -> 78
    //   111: iconst_4
    //   112: istore_1
    //   113: goto -> 124
    //   116: iload_1
    //   117: bipush #10
    //   119: if_icmpne -> 78
    //   122: iconst_2
    //   123: istore_1
    //   124: iload_1
    //   125: ifle -> 142
    //   128: aload #5
    //   130: iload_2
    //   131: iload_1
    //   132: invokestatic a : (Ljava/lang/Iterable;II)Ljava/util/Collection;
    //   135: astore #5
    //   137: iload_3
    //   138: istore_1
    //   139: goto -> 153
    //   142: aload_0
    //   143: aload #5
    //   145: iload_2
    //   146: invokespecial a : (Ljava/lang/Iterable;I)Ljava/util/Collection;
    //   149: astore #5
    //   151: iload_2
    //   152: istore_1
    //   153: iload_1
    //   154: iconst_1
    //   155: iadd
    //   156: istore_2
    //   157: goto -> 10
    //   160: aload #5
    //   162: new com/huawei/hms/scankit/p/eh$a
    //   165: dup
    //   166: invokespecial <init> : ()V
    //   169: invokestatic min : (Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;
    //   172: checkcast com/huawei/hms/scankit/p/ej
    //   175: aload_0
    //   176: getfield e : [B
    //   179: invokevirtual a : ([B)Lcom/huawei/hms/scankit/p/ai;
    //   182: areturn
  }
  
  static class a<State> implements Comparator<ej> {
    public int a(ej param1ej1, ej param1ej2) {
      return param1ej1.c() - param1ej2.c();
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\eh.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */