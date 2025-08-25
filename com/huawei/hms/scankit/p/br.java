package com.huawei.hms.scankit.p;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Map;

final class br {
  private static final char[] a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();
  
  private static final char[] b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();
  
  private static final BigInteger[] c;
  
  static {
    BigInteger[] arrayOfBigInteger = new BigInteger[16];
    c = arrayOfBigInteger;
    arrayOfBigInteger[0] = BigInteger.ONE;
    BigInteger bigInteger = BigInteger.valueOf(900L);
    arrayOfBigInteger[1] = bigInteger;
    byte b = 2;
    while (true) {
      arrayOfBigInteger = c;
      if (b < arrayOfBigInteger.length) {
        arrayOfBigInteger[b] = arrayOfBigInteger[b - 1].multiply(bigInteger);
        b++;
        continue;
      } 
      break;
    } 
  }
  
  private static int a(int paramInt1, int paramInt2, int[] paramArrayOfint1, int paramInt3, boolean paramBoolean, int[] paramArrayOfint2, int[] paramArrayOfint3) throws e {
    if (paramInt1 != 913) {
      if (paramInt1 != 928) {
        switch (paramInt1) {
          default:
            switch (paramInt1) {
              default:
                throw e.a();
              case 922:
              case 923:
              case 924:
                break;
            } 
          case 900:
            paramArrayOfint1[paramInt2] = 900;
            break;
          case 901:
          case 902:
            paramInt3--;
            paramBoolean = true;
            break;
        } 
      } else {
      
      } 
    } else {
      paramArrayOfint1[paramInt2] = 913;
      paramArrayOfint3[paramInt2] = paramArrayOfint2[paramInt3];
      paramInt3++;
    } 
    if (paramBoolean == true)
      paramInt3 = paramArrayOfint2[0] + 1; 
    return paramInt3;
  }
  
  private static int a(int paramInt1, int[] paramArrayOfint, Charset paramCharset, int paramInt2, StringBuilder paramStringBuilder) throws e {
    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
    int i = 6;
    byte b = 0;
    if (paramInt1 != 901) {
      if (paramInt1 != 924) {
        paramInt1 = paramInt2;
      } else {
        paramInt1 = paramInt2;
        paramInt2 = 0;
        while (true) {
          byte b1 = 0;
          long l = 0L;
          int j = paramInt2;
          i = paramInt1;
          while (true) {
            paramInt1 = i;
            if (i < paramArrayOfint[0]) {
              paramInt1 = i;
              if (j == 0) {
                byte b2;
                long l1;
                paramInt1 = i + 1;
                paramInt2 = paramArrayOfint[i];
                if (paramInt2 < 900) {
                  b2 = b1 + 1;
                  l1 = l * 900L + paramInt2;
                  paramInt2 = j;
                } else {
                  if (paramInt2 != 928)
                    switch (paramInt2) {
                      default:
                        switch (paramInt2) {
                          default:
                            throw e.a();
                          case 922:
                          case 923:
                          case 924:
                            break;
                        } 
                        break;
                      case 900:
                      case 901:
                      case 902:
                        break;
                    }  
                  paramInt1--;
                  paramInt2 = 1;
                  l1 = l;
                  b2 = b1;
                } 
                i = paramInt1;
                j = paramInt2;
                b1 = b2;
                l = l1;
                if (b2 % 5 == 0) {
                  i = paramInt1;
                  j = paramInt2;
                  b1 = b2;
                  l = l1;
                  if (b2 > 0)
                    for (i = 0; i < 6; i++)
                      byteArrayOutputStream.write((byte)(int)(l1 >> (5 - i) * 8));  
                } 
                continue;
              } 
            } 
            break;
          } 
          break;
        } 
      } 
    } else {
      int[] arrayOfInt = new int[6];
      paramInt1 = paramInt2 + 1;
      int j = paramArrayOfint[paramInt2];
      byte b1 = 0;
      paramInt2 = i;
      while (true) {
        i = 0;
        long l = 0L;
        while (paramInt1 < paramArrayOfint[0] && !b1) {
          int k = i + 1;
          arrayOfInt[i] = j;
          l = l * 900L + j;
          j = paramInt1 + 1;
          i = paramArrayOfint[paramInt1];
          if (i != 928)
            switch (i) {
              default:
                switch (i) {
                  case 922:
                  case 923:
                  case 924:
                    break;
                } 
                continue;
              case 900:
              case 901:
              case 902:
                break;
            }  
          paramInt1 = j - 1;
          j = i;
          i = k;
          paramInt2 = 6;
          b1 = 1;
        } 
        break;
      } 
      b1 = b;
      paramInt2 = i;
      if (paramInt1 == paramArrayOfint[0]) {
        b1 = b;
        paramInt2 = i;
        if (j < 900) {
          arrayOfInt[i] = j;
          paramInt2 = i + 1;
          b1 = b;
        } 
      } 
      while (b1 < paramInt2) {
        byteArrayOutputStream.write((byte)arrayOfInt[b1]);
        b1++;
      } 
    } 
    paramStringBuilder.append(new String(byteArrayOutputStream.toByteArray(), paramCharset));
    return paramInt1;
  }
  
  static int a(int[] paramArrayOfint, int paramInt, cd paramcd) throws e {
    if (paramInt + 2 <= paramArrayOfint[0]) {
      int[] arrayOfInt = new int[2];
      int i = 0;
      while (i < 2) {
        arrayOfInt[i] = paramArrayOfint[paramInt];
        i++;
        paramInt++;
      } 
      try {
        paramcd.a(Integer.parseInt(a(arrayOfInt, 2)));
        StringBuilder stringBuilder = new StringBuilder();
        paramInt = a(paramArrayOfint, paramInt, stringBuilder);
        paramcd.a(stringBuilder.toString());
        if (paramArrayOfint[paramInt] == 923) {
          i = paramInt + 1;
        } else {
          i = -1;
        } 
        while (paramInt < paramArrayOfint[0]) {
          int j = paramArrayOfint[paramInt];
          if (j != 922) {
            if (j == 923) {
              switch (paramArrayOfint[++paramInt]) {
                default:
                  throw e.a();
                case 6:
                  stringBuilder = new StringBuilder();
                  paramInt = b(paramArrayOfint, paramInt + 1, stringBuilder);
                  try {
                    paramcd.c(Integer.parseInt(stringBuilder.toString()));
                  } catch (Exception null) {
                    throw e.a();
                  } 
                  continue;
                case 5:
                  stringBuilder = new StringBuilder();
                  paramInt = b((int[])exception, paramInt + 1, stringBuilder);
                  try {
                    paramcd.a(Long.parseLong(stringBuilder.toString()));
                  } catch (Exception null) {
                    throw e.a();
                  } 
                  continue;
                case 4:
                  stringBuilder = new StringBuilder();
                  paramInt = a((int[])exception, paramInt + 1, stringBuilder);
                  paramcd.c(stringBuilder.toString());
                  continue;
                case 3:
                  stringBuilder = new StringBuilder();
                  paramInt = a((int[])exception, paramInt + 1, stringBuilder);
                  paramcd.b(stringBuilder.toString());
                  continue;
                case 2:
                  stringBuilder = new StringBuilder();
                  paramInt = b((int[])exception, paramInt + 1, stringBuilder);
                  try {
                    paramcd.b(Long.parseLong(stringBuilder.toString()));
                  } catch (Exception null) {
                    throw e.a();
                  } 
                  continue;
                case 1:
                  stringBuilder = new StringBuilder();
                  paramInt = b((int[])exception, paramInt + 1, stringBuilder);
                  try {
                    paramcd.b(Integer.parseInt(stringBuilder.toString()));
                  } catch (Exception exception) {
                    throw e.a();
                  } 
                  continue;
                case 0:
                  break;
              } 
              stringBuilder = new StringBuilder();
              paramInt = a((int[])exception, paramInt + 1, stringBuilder);
              paramcd.d(stringBuilder.toString());
              continue;
            } 
            throw e.a();
          } 
          paramInt++;
          paramcd.a(true);
        } 
        if (i != -1) {
          int k = paramInt - i;
          int j = k;
          if (paramcd.a())
            j = k - 1; 
          paramcd.a(Arrays.copyOfRange((int[])exception, i, j + i));
        } 
        return paramInt;
      } catch (Exception exception) {
        throw e.a();
      } 
    } 
    throw e.a();
  }
  
  private static int a(int[] paramArrayOfint, int paramInt, StringBuilder paramStringBuilder) throws e {
    int[] arrayOfInt2 = new int[(paramArrayOfint[0] - paramInt) * 2];
    int[] arrayOfInt1 = new int[(paramArrayOfint[0] - paramInt) * 2];
    byte b = 0;
    while (paramInt < paramArrayOfint[0]) {
      int i = paramInt + 1;
      paramInt = paramArrayOfint[paramInt];
      if (paramInt < 900) {
        arrayOfInt2[b] = paramInt / 30;
        arrayOfInt2[b + 1] = paramInt % 30;
        b += 2;
        paramInt = i;
        continue;
      } 
      paramInt = a(paramInt, b, arrayOfInt2, i, false, paramArrayOfint, arrayOfInt1);
    } 
    a(arrayOfInt2, arrayOfInt1, b, paramStringBuilder);
    return paramInt;
  }
  
  static i a(int[] paramArrayOfint, String paramString, Map<h, ?> paramMap) throws e {
    // Byte code:
    //   0: aload_0
    //   1: arraylength
    //   2: istore_3
    //   3: iconst_2
    //   4: istore #4
    //   6: new java/lang/StringBuilder
    //   9: dup
    //   10: iload_3
    //   11: iconst_2
    //   12: imul
    //   13: invokespecial <init> : (I)V
    //   16: astore #8
    //   18: getstatic java/nio/charset/StandardCharsets.ISO_8859_1 : Ljava/nio/charset/Charset;
    //   21: astore #6
    //   23: aload_0
    //   24: iconst_1
    //   25: iaload
    //   26: istore_3
    //   27: new com/huawei/hms/scankit/p/cd
    //   30: dup
    //   31: invokespecial <init> : ()V
    //   34: astore #7
    //   36: iconst_0
    //   37: istore #5
    //   39: iload #4
    //   41: aload_0
    //   42: iconst_0
    //   43: iaload
    //   44: if_icmpge -> 274
    //   47: iload_3
    //   48: sipush #913
    //   51: if_icmpeq -> 232
    //   54: iload_3
    //   55: tableswitch default -> 80, 900 -> 220, 901 -> 205, 902 -> 193
    //   80: iload_3
    //   81: tableswitch default -> 124, 922 -> 189, 923 -> 189, 924 -> 205, 925 -> 181, 926 -> 173, 927 -> 150, 928 -> 138
    //   124: aload_0
    //   125: iload #4
    //   127: iconst_1
    //   128: isub
    //   129: aload #8
    //   131: invokestatic a : ([IILjava/lang/StringBuilder;)I
    //   134: istore_3
    //   135: goto -> 248
    //   138: aload_0
    //   139: iload #4
    //   141: aload #7
    //   143: invokestatic a : ([IILcom/huawei/hms/scankit/p/cd;)I
    //   146: istore_3
    //   147: goto -> 248
    //   150: aload_0
    //   151: iload #4
    //   153: iaload
    //   154: invokestatic a : (I)Lcom/huawei/hms/scankit/p/g;
    //   157: invokevirtual name : ()Ljava/lang/String;
    //   160: invokestatic forName : (Ljava/lang/String;)Ljava/nio/charset/Charset;
    //   163: astore #6
    //   165: iload #4
    //   167: iconst_1
    //   168: iadd
    //   169: istore_3
    //   170: goto -> 248
    //   173: iload #4
    //   175: iconst_2
    //   176: iadd
    //   177: istore_3
    //   178: goto -> 248
    //   181: iload #4
    //   183: iconst_1
    //   184: iadd
    //   185: istore_3
    //   186: goto -> 248
    //   189: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   192: athrow
    //   193: aload_0
    //   194: iload #4
    //   196: aload #8
    //   198: invokestatic b : ([IILjava/lang/StringBuilder;)I
    //   201: istore_3
    //   202: goto -> 248
    //   205: iload_3
    //   206: aload_0
    //   207: aload #6
    //   209: iload #4
    //   211: aload #8
    //   213: invokestatic a : (I[ILjava/nio/charset/Charset;ILjava/lang/StringBuilder;)I
    //   216: istore_3
    //   217: goto -> 248
    //   220: aload_0
    //   221: iload #4
    //   223: aload #8
    //   225: invokestatic a : ([IILjava/lang/StringBuilder;)I
    //   228: istore_3
    //   229: goto -> 248
    //   232: aload #8
    //   234: aload_0
    //   235: iload #4
    //   237: iaload
    //   238: i2c
    //   239: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   242: pop
    //   243: iload #4
    //   245: iconst_1
    //   246: iadd
    //   247: istore_3
    //   248: iload_3
    //   249: aload_0
    //   250: arraylength
    //   251: if_icmpge -> 270
    //   254: aload_0
    //   255: iload_3
    //   256: iaload
    //   257: istore #5
    //   259: iload_3
    //   260: iconst_1
    //   261: iadd
    //   262: istore #4
    //   264: iload #5
    //   266: istore_3
    //   267: goto -> 36
    //   270: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   273: athrow
    //   274: aload #8
    //   276: invokevirtual length : ()I
    //   279: ifeq -> 392
    //   282: aload #6
    //   284: getstatic java/nio/charset/StandardCharsets.ISO_8859_1 : Ljava/nio/charset/Charset;
    //   287: if_acmpne -> 368
    //   290: aload #8
    //   292: invokevirtual length : ()I
    //   295: istore #4
    //   297: iload #4
    //   299: newarray byte
    //   301: astore_0
    //   302: iload #5
    //   304: istore_3
    //   305: iload_3
    //   306: iload #4
    //   308: if_icmpge -> 327
    //   311: aload_0
    //   312: iload_3
    //   313: aload #8
    //   315: iload_3
    //   316: invokevirtual charAt : (I)C
    //   319: i2b
    //   320: bastore
    //   321: iinc #3, 1
    //   324: goto -> 305
    //   327: aload_0
    //   328: aload_2
    //   329: invokestatic a : ([BLjava/util/Map;)Ljava/lang/String;
    //   332: astore_2
    //   333: new java/lang/String
    //   336: dup
    //   337: aload_0
    //   338: aload_2
    //   339: invokespecial <init> : ([BLjava/lang/String;)V
    //   342: astore_0
    //   343: new com/huawei/hms/scankit/p/i
    //   346: dup
    //   347: aconst_null
    //   348: aload_0
    //   349: aconst_null
    //   350: aload_1
    //   351: invokespecial <init> : ([BLjava/lang/String;Ljava/util/List;Ljava/lang/String;)V
    //   354: astore_0
    //   355: aload_0
    //   356: aload #7
    //   358: invokevirtual a : (Ljava/lang/Object;)V
    //   361: aload_0
    //   362: areturn
    //   363: astore_0
    //   364: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   367: athrow
    //   368: new com/huawei/hms/scankit/p/i
    //   371: dup
    //   372: aconst_null
    //   373: aload #8
    //   375: invokevirtual toString : ()Ljava/lang/String;
    //   378: aconst_null
    //   379: aload_1
    //   380: invokespecial <init> : ([BLjava/lang/String;Ljava/util/List;Ljava/lang/String;)V
    //   383: astore_0
    //   384: aload_0
    //   385: aload #7
    //   387: invokevirtual a : (Ljava/lang/Object;)V
    //   390: aload_0
    //   391: areturn
    //   392: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   395: athrow
    // Exception table:
    //   from	to	target	type
    //   333	343	363	java/io/UnsupportedEncodingException
  }
  
  private static String a(int[] paramArrayOfint, int paramInt) throws e {
    BigInteger bigInteger = BigInteger.ZERO;
    for (byte b = 0; b < paramInt; b++)
      bigInteger = bigInteger.add(c[paramInt - b - 1].multiply(BigInteger.valueOf(paramArrayOfint[b]))); 
    String str = bigInteger.toString();
    if (str.charAt(0) == '1')
      return str.substring(1); 
    throw e.a();
  }
  
  private static void a(int[] paramArrayOfint1, int[] paramArrayOfint2, int paramInt, StringBuilder paramStringBuilder) throws e {
    Object object2 = a.a;
    Object object1 = a.a;
    byte b = 0;
    while (b < paramInt) {
      Object object3;
      Object object4;
      int i = paramArrayOfint1[b];
      int j = null.a[object2.ordinal()];
      char c = ' ';
      switch (j) {
        default:
          object3 = object2;
          c = Character.MIN_VALUE;
          object4 = object1;
        case 6:
          if (i < 29) {
            c = a[i];
          } else {
            if (i != 29 && i != 900) {
              if (i == 913) {
                paramStringBuilder.append((char)paramArrayOfint2[b]);
                object3 = object1;
              } else {
                throw e.a();
              } 
            } else {
              object3 = a.a;
            } 
            c = Character.MIN_VALUE;
            object4 = object1;
          } 
          object3 = object1;
          object4 = object1;
          break;
        case 5:
        
        case 4:
          if (i < 29) {
            c = a[i];
            object3 = object2;
            object4 = object1;
            break;
          } 
          if (i != 29 && i != 900) {
            if (i == 913) {
              paramStringBuilder.append((char)paramArrayOfint2[b]);
              object3 = object2;
            } else {
              throw e.a();
            } 
          } else {
            object3 = a.a;
          } 
          c = Character.MIN_VALUE;
          object4 = object1;
        case 3:
          if (i < 25) {
            c = b[i];
            object3 = object2;
            object4 = object1;
            break;
          } 
          if (i != 900) {
            if (i != 913) {
              object3 = object2;
              object4 = object1;
              switch (i) {
                default:
                  throw e.a();
                case 29:
                  object3 = a.f;
                  c = Character.MIN_VALUE;
                  object4 = object2;
                  break;
                case 27:
                  object3 = a.b;
                  c = Character.MIN_VALUE;
                  object4 = object1;
                case 25:
                  object3 = a.d;
                  c = Character.MIN_VALUE;
                  object4 = object1;
                case 28:
                  object3 = a.a;
                  c = Character.MIN_VALUE;
                  object4 = object1;
                case 26:
                  break;
              } 
              break;
            } 
            paramStringBuilder.append((char)paramArrayOfint2[b]);
            object3 = object2;
          } else {
          
          } 
          c = Character.MIN_VALUE;
          object4 = object1;
        case 2:
          if (i < 26) {
            i += 97;
          } else {
            if (i != 900) {
              if (i != 913) {
                object3 = object2;
                object4 = object1;
                switch (i) {
                  default:
                    throw e.a();
                  case 29:
                    object3 = a.f;
                    c = Character.MIN_VALUE;
                    object4 = object2;
                    break;
                  case 28:
                    object3 = a.c;
                    c = Character.MIN_VALUE;
                    object4 = object1;
                  case 27:
                    object3 = a.e;
                    c = Character.MIN_VALUE;
                    object4 = object2;
                    break;
                  case 26:
                    break;
                } 
                break;
              } 
              paramStringBuilder.append((char)paramArrayOfint2[b]);
              object3 = object2;
            } else {
              object3 = a.a;
            } 
            c = Character.MIN_VALUE;
            object4 = object1;
          } 
          c = (char)i;
          object3 = object2;
          object4 = object1;
          break;
        case 1:
          if (i < 26) {
            i += 65;
          } else {
            if (i != 900) {
              if (i != 913) {
                object3 = object2;
                object4 = object1;
                switch (i) {
                  default:
                    throw e.a();
                  case 29:
                    object3 = a.f;
                    c = Character.MIN_VALUE;
                    object4 = object2;
                    break;
                  case 28:
                    object3 = a.c;
                    c = Character.MIN_VALUE;
                    object4 = object1;
                  case 27:
                    object3 = a.b;
                    c = Character.MIN_VALUE;
                    object4 = object1;
                  case 26:
                    break;
                } 
                break;
              } 
              paramStringBuilder.append((char)paramArrayOfint2[b]);
              object3 = object2;
            } else {
              object3 = a.a;
            } 
            c = Character.MIN_VALUE;
            object4 = object1;
          } 
          c = (char)i;
          object3 = object2;
          object4 = object1;
          break;
      } 
      if (c != '\000')
        paramStringBuilder.append(c); 
      continue;
      b++;
      object2 = SYNTHETIC_LOCAL_VARIABLE_8;
      object1 = SYNTHETIC_LOCAL_VARIABLE_11;
    } 
  }
  
  private static int b(int[] paramArrayOfint, int paramInt, StringBuilder paramStringBuilder) throws e {
    // Byte code:
    //   0: bipush #15
    //   2: newarray int
    //   4: astore #7
    //   6: iconst_0
    //   7: istore_3
    //   8: iconst_0
    //   9: istore #5
    //   11: iload_1
    //   12: istore #4
    //   14: iload #5
    //   16: istore_1
    //   17: iload #4
    //   19: aload_0
    //   20: iconst_0
    //   21: iaload
    //   22: if_icmpge -> 209
    //   25: iload_3
    //   26: ifne -> 209
    //   29: iload #4
    //   31: iconst_1
    //   32: iadd
    //   33: istore #5
    //   35: aload_0
    //   36: iload #4
    //   38: iaload
    //   39: istore #6
    //   41: iload #5
    //   43: aload_0
    //   44: iconst_0
    //   45: iaload
    //   46: if_icmpne -> 51
    //   49: iconst_1
    //   50: istore_3
    //   51: iload #6
    //   53: sipush #900
    //   56: if_icmpge -> 78
    //   59: aload #7
    //   61: iload_1
    //   62: iload #6
    //   64: iastore
    //   65: iload_1
    //   66: iconst_1
    //   67: iadd
    //   68: istore #4
    //   70: iload_3
    //   71: istore_1
    //   72: iload #5
    //   74: istore_3
    //   75: goto -> 150
    //   78: iload #6
    //   80: sipush #900
    //   83: if_icmpeq -> 136
    //   86: iload #6
    //   88: sipush #901
    //   91: if_icmpeq -> 136
    //   94: iload #6
    //   96: sipush #928
    //   99: if_icmpeq -> 136
    //   102: iload #6
    //   104: tableswitch default -> 132, 922 -> 136, 923 -> 136, 924 -> 136
    //   132: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   135: athrow
    //   136: iload #5
    //   138: iconst_1
    //   139: isub
    //   140: istore_3
    //   141: iconst_1
    //   142: istore #5
    //   144: iload_1
    //   145: istore #4
    //   147: iload #5
    //   149: istore_1
    //   150: iload #4
    //   152: bipush #15
    //   154: irem
    //   155: ifeq -> 174
    //   158: iload #6
    //   160: sipush #902
    //   163: if_icmpeq -> 174
    //   166: iload #4
    //   168: istore #5
    //   170: iload_1
    //   171: ifeq -> 198
    //   174: iload #4
    //   176: istore #5
    //   178: iload #4
    //   180: ifle -> 198
    //   183: aload_2
    //   184: aload #7
    //   186: iload #4
    //   188: invokestatic a : ([II)Ljava/lang/String;
    //   191: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   194: pop
    //   195: iconst_0
    //   196: istore #5
    //   198: iload_3
    //   199: istore #4
    //   201: iload_1
    //   202: istore_3
    //   203: iload #5
    //   205: istore_1
    //   206: goto -> 17
    //   209: iload #4
    //   211: ireturn
  }
  
  private enum a {
    a, b, c, d, e, f;
    
    private static final a[] g;
    
    static {
      a a6 = new a("ALPHA", 0);
      a = a6;
      a a2 = new a("LOWER", 1);
      b = a2;
      a a5 = new a("MIXED", 2);
      c = a5;
      a a1 = new a("PUNCT", 3);
      d = a1;
      a a3 = new a("ALPHA_SHIFT", 4);
      e = a3;
      a a4 = new a("PUNCT_SHIFT", 5);
      f = a4;
      g = new a[] { a6, a2, a5, a1, a3, a4 };
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\br.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */