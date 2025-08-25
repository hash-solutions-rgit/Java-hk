package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.b;
import java.io.UnsupportedEncodingException;
import java.util.Collection;
import java.util.Map;

final class ck {
  private static final char[] a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();
  
  private static char a(int paramInt) throws e {
    char[] arrayOfChar = a;
    if (paramInt < arrayOfChar.length)
      return arrayOfChar[paramInt]; 
    throw e.a();
  }
  
  private static int a(ak paramak) throws e {
    int i = paramak.a(8);
    if ((i & 0x80) == 0)
      return i & 0x7F; 
    if ((i & 0xC0) == 128)
      return paramak.a(8) | (i & 0x3F) << 8; 
    if ((i & 0xE0) == 192)
      return paramak.a(16) | (i & 0x1F) << 16; 
    throw e.a();
  }
  
  static i a(byte[] paramArrayOfbyte, cv paramcv, cn paramcn, Map<h, ?> paramMap) throws e {
    // Byte code:
    //   0: new com/huawei/hms/scankit/p/ak
    //   3: dup
    //   4: aload_0
    //   5: invokespecial <init> : ([B)V
    //   8: astore #16
    //   10: new java/lang/StringBuilder
    //   13: dup
    //   14: bipush #50
    //   16: invokespecial <init> : (I)V
    //   19: astore #17
    //   21: new java/util/ArrayList
    //   24: dup
    //   25: iconst_1
    //   26: invokespecial <init> : (I)V
    //   29: astore #15
    //   31: iconst_0
    //   32: istore #10
    //   34: iconst_m1
    //   35: istore #5
    //   37: iconst_m1
    //   38: istore #4
    //   40: aconst_null
    //   41: astore #12
    //   43: aload #16
    //   45: invokevirtual c : ()I
    //   48: iconst_4
    //   49: if_icmpge -> 60
    //   52: getstatic com/huawei/hms/scankit/p/cs.a : Lcom/huawei/hms/scankit/p/cs;
    //   55: astore #14
    //   57: goto -> 74
    //   60: aload #16
    //   62: iconst_4
    //   63: invokevirtual a : (I)I
    //   66: invokestatic a : (I)Lcom/huawei/hms/scankit/p/cs;
    //   69: astore #14
    //   71: goto -> 57
    //   74: iload #10
    //   76: istore #11
    //   78: iload #5
    //   80: istore #7
    //   82: iload #4
    //   84: istore #6
    //   86: aload #12
    //   88: astore #13
    //   90: getstatic com/huawei/hms/scankit/p/ck$1.a : [I
    //   93: aload #14
    //   95: invokevirtual ordinal : ()I
    //   98: iaload
    //   99: tableswitch default -> 136, 5 -> 310, 6 -> 295, 7 -> 295, 8 -> 252, 9 -> 218, 10 -> 147
    //   136: aload #14
    //   138: aload_1
    //   139: invokevirtual a : (Lcom/huawei/hms/scankit/p/cv;)I
    //   142: istore #6
    //   144: goto -> 329
    //   147: aload #16
    //   149: iconst_4
    //   150: invokevirtual a : (I)I
    //   153: istore #9
    //   155: aload #16
    //   157: aload #14
    //   159: aload_1
    //   160: invokevirtual a : (Lcom/huawei/hms/scankit/p/cv;)I
    //   163: invokevirtual a : (I)I
    //   166: istore #8
    //   168: iload #10
    //   170: istore #11
    //   172: iload #5
    //   174: istore #7
    //   176: iload #4
    //   178: istore #6
    //   180: aload #12
    //   182: astore #13
    //   184: iload #9
    //   186: iconst_1
    //   187: if_icmpne -> 310
    //   190: aload #16
    //   192: aload #17
    //   194: iload #8
    //   196: invokestatic a : (Lcom/huawei/hms/scankit/p/ak;Ljava/lang/StringBuilder;I)V
    //   199: iload #10
    //   201: istore #11
    //   203: iload #5
    //   205: istore #7
    //   207: iload #4
    //   209: istore #6
    //   211: aload #12
    //   213: astore #13
    //   215: goto -> 310
    //   218: aload #16
    //   220: invokestatic a : (Lcom/huawei/hms/scankit/p/ak;)I
    //   223: invokestatic a : (I)Lcom/huawei/hms/scankit/p/g;
    //   226: astore #13
    //   228: aload #13
    //   230: ifnull -> 248
    //   233: iload #10
    //   235: istore #11
    //   237: iload #5
    //   239: istore #7
    //   241: iload #4
    //   243: istore #6
    //   245: goto -> 310
    //   248: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   251: athrow
    //   252: aload #16
    //   254: invokevirtual c : ()I
    //   257: bipush #16
    //   259: if_icmplt -> 291
    //   262: aload #16
    //   264: bipush #8
    //   266: invokevirtual a : (I)I
    //   269: istore #7
    //   271: aload #16
    //   273: bipush #8
    //   275: invokevirtual a : (I)I
    //   278: istore #6
    //   280: iload #10
    //   282: istore #11
    //   284: aload #12
    //   286: astore #13
    //   288: goto -> 310
    //   291: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   294: athrow
    //   295: iconst_1
    //   296: istore #11
    //   298: aload #12
    //   300: astore #13
    //   302: iload #4
    //   304: istore #6
    //   306: iload #5
    //   308: istore #7
    //   310: iload #11
    //   312: istore #10
    //   314: iload #7
    //   316: istore #5
    //   318: iload #6
    //   320: istore #4
    //   322: aload #13
    //   324: astore #12
    //   326: goto -> 445
    //   329: aload #16
    //   331: iload #6
    //   333: invokevirtual a : (I)I
    //   336: istore #7
    //   338: getstatic com/huawei/hms/scankit/p/ck$1.a : [I
    //   341: aload #14
    //   343: invokevirtual ordinal : ()I
    //   346: iaload
    //   347: istore #6
    //   349: iload #6
    //   351: iconst_1
    //   352: if_icmpeq -> 436
    //   355: iload #6
    //   357: iconst_2
    //   358: if_icmpeq -> 422
    //   361: iload #6
    //   363: iconst_3
    //   364: if_icmpeq -> 405
    //   367: iload #6
    //   369: iconst_4
    //   370: if_icmpne -> 401
    //   373: aload #16
    //   375: aload #17
    //   377: iload #7
    //   379: invokestatic b : (Lcom/huawei/hms/scankit/p/ak;Ljava/lang/StringBuilder;I)V
    //   382: iload #10
    //   384: istore #11
    //   386: iload #5
    //   388: istore #7
    //   390: iload #4
    //   392: istore #6
    //   394: aload #12
    //   396: astore #13
    //   398: goto -> 310
    //   401: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   404: athrow
    //   405: aload #16
    //   407: aload #17
    //   409: iload #7
    //   411: aload #12
    //   413: aload #15
    //   415: aload_3
    //   416: invokestatic a : (Lcom/huawei/hms/scankit/p/ak;Ljava/lang/StringBuilder;ILcom/huawei/hms/scankit/p/g;Ljava/util/Collection;Ljava/util/Map;)V
    //   419: goto -> 445
    //   422: aload #16
    //   424: aload #17
    //   426: iload #7
    //   428: iload #10
    //   430: invokestatic a : (Lcom/huawei/hms/scankit/p/ak;Ljava/lang/StringBuilder;IZ)V
    //   433: goto -> 445
    //   436: aload #16
    //   438: aload #17
    //   440: iload #7
    //   442: invokestatic c : (Lcom/huawei/hms/scankit/p/ak;Ljava/lang/StringBuilder;I)V
    //   445: getstatic com/huawei/hms/scankit/p/cs.a : Lcom/huawei/hms/scankit/p/cs;
    //   448: astore #13
    //   450: aload #14
    //   452: aload #13
    //   454: if_acmpne -> 511
    //   457: aload #17
    //   459: invokevirtual toString : ()Ljava/lang/String;
    //   462: astore_3
    //   463: aload #15
    //   465: invokeinterface isEmpty : ()Z
    //   470: ifeq -> 478
    //   473: aconst_null
    //   474: astore_1
    //   475: goto -> 481
    //   478: aload #15
    //   480: astore_1
    //   481: aload_2
    //   482: ifnonnull -> 490
    //   485: aconst_null
    //   486: astore_2
    //   487: goto -> 495
    //   490: aload_2
    //   491: invokevirtual toString : ()Ljava/lang/String;
    //   494: astore_2
    //   495: new com/huawei/hms/scankit/p/i
    //   498: dup
    //   499: aload_0
    //   500: aload_3
    //   501: aload_1
    //   502: aload_2
    //   503: iload #5
    //   505: iload #4
    //   507: invokespecial <init> : ([BLjava/lang/String;Ljava/util/List;Ljava/lang/String;II)V
    //   510: areturn
    //   511: goto -> 43
    //   514: astore_0
    //   515: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   518: athrow
    // Exception table:
    //   from	to	target	type
    //   43	57	514	java/lang/IllegalArgumentException
    //   60	71	514	java/lang/IllegalArgumentException
    //   90	136	514	java/lang/IllegalArgumentException
    //   136	144	514	java/lang/IllegalArgumentException
    //   147	168	514	java/lang/IllegalArgumentException
    //   190	199	514	java/lang/IllegalArgumentException
    //   218	228	514	java/lang/IllegalArgumentException
    //   248	252	514	java/lang/IllegalArgumentException
    //   252	280	514	java/lang/IllegalArgumentException
    //   291	295	514	java/lang/IllegalArgumentException
    //   329	349	514	java/lang/IllegalArgumentException
    //   373	382	514	java/lang/IllegalArgumentException
    //   401	405	514	java/lang/IllegalArgumentException
    //   405	419	514	java/lang/IllegalArgumentException
    //   422	433	514	java/lang/IllegalArgumentException
    //   436	445	514	java/lang/IllegalArgumentException
    //   445	450	514	java/lang/IllegalArgumentException
  }
  
  private static void a(ak paramak, StringBuilder paramStringBuilder, int paramInt) throws e {
    if (paramInt * 13 <= paramak.c()) {
      byte[] arrayOfByte = new byte[paramInt * 2];
      byte b = 0;
      while (paramInt > 0) {
        int i = paramak.a(13);
        int j = i % 96 | i / 96 << 8;
        if (j < 959) {
          i = 41377;
        } else {
          i = 42657;
        } 
        j += i;
        try {
          if (b.a(arrayOfByte, b)) {
            i = b + 1;
            if (b.a(arrayOfByte, i)) {
              arrayOfByte[b] = (byte)(j >> 8 & 0xFF);
              arrayOfByte[i] = (byte)(j & 0xFF);
              b += 2;
              paramInt--;
              continue;
            } 
          } 
          ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
          this();
          throw arrayIndexOutOfBoundsException;
        } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
          throw arrayIndexOutOfBoundsException;
        } 
      } 
      try {
        String str = new String();
        this(arrayOfByte, "GB2312");
        paramStringBuilder.append(str);
        return;
      } catch (UnsupportedEncodingException unsupportedEncodingException) {
        throw e.a();
      } 
    } 
    throw e.a();
  }
  
  private static void a(ak paramak, StringBuilder paramStringBuilder, int paramInt, g paramg, Collection<byte[]> paramCollection, Map<h, ?> paramMap) throws e {
    if (paramInt * 8 <= paramak.c()) {
      String str;
      byte[] arrayOfByte = new byte[paramInt];
      for (byte b = 0; b < paramInt; b++)
        arrayOfByte[b] = (byte)paramak.a(8); 
      if (paramg == null) {
        str = ac.a(arrayOfByte, paramMap);
      } else {
        str = paramg.name();
      } 
      try {
        String str1 = new String();
        this(arrayOfByte, str);
        paramStringBuilder.append(str1);
        paramCollection.add(arrayOfByte);
        return;
      } catch (UnsupportedEncodingException unsupportedEncodingException) {
        throw e.a();
      } 
    } 
    throw e.a();
  }
  
  private static void a(ak paramak, StringBuilder paramStringBuilder, int paramInt, boolean paramBoolean) throws e {
    int i = paramStringBuilder.length();
    while (paramInt > 1) {
      if (paramak.c() >= 11) {
        int j = paramak.a(11);
        paramStringBuilder.append(a(j / 45));
        paramStringBuilder.append(a(j % 45));
        paramInt -= 2;
        continue;
      } 
      throw e.a();
    } 
    if (paramInt == 1)
      if (paramak.c() >= 6) {
        paramStringBuilder.append(a(paramak.a(6)));
      } else {
        throw e.a();
      }  
    if (paramBoolean)
      for (paramInt = i; paramInt < paramStringBuilder.length(); paramInt++) {
        if (paramStringBuilder.charAt(paramInt) == '%') {
          if (paramInt < paramStringBuilder.length() - 1) {
            i = paramInt + 1;
            if (paramStringBuilder.charAt(i) == '%') {
              paramStringBuilder.deleteCharAt(i);
              continue;
            } 
          } 
          paramStringBuilder.setCharAt(paramInt, '\035');
        } 
        continue;
      }  
  }
  
  private static void b(ak paramak, StringBuilder paramStringBuilder, int paramInt) throws e {
    if (paramInt * 13 <= paramak.c()) {
      byte[] arrayOfByte = new byte[paramInt * 2];
      byte b = 0;
      while (paramInt > 0) {
        int i = paramak.a(13);
        int j = i % 192 | i / 192 << 8;
        if (j < 7936) {
          i = 33088;
        } else {
          i = 49472;
        } 
        i = j + i;
        try {
          if (b.a(arrayOfByte, b)) {
            j = b + 1;
            if (b.a(arrayOfByte, j)) {
              arrayOfByte[b] = (byte)(i >> 8);
              arrayOfByte[j] = (byte)i;
              b += 2;
              paramInt--;
              continue;
            } 
          } 
          ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
          this();
          throw arrayIndexOutOfBoundsException;
        } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
          throw arrayIndexOutOfBoundsException;
        } 
      } 
      try {
        String str = new String();
        this(arrayOfByte, "SJIS");
        paramStringBuilder.append(str);
        return;
      } catch (UnsupportedEncodingException unsupportedEncodingException) {
        throw e.a();
      } 
    } 
    throw e.a();
  }
  
  private static void c(ak paramak, StringBuilder paramStringBuilder, int paramInt) throws e {
    while (paramInt >= 3) {
      if (paramak.c() >= 10) {
        int i = paramak.a(10);
        if (i < 1000) {
          paramStringBuilder.append(a(i / 100));
          paramStringBuilder.append(a(i / 10 % 10));
          paramStringBuilder.append(a(i % 10));
          paramInt -= 3;
          continue;
        } 
        throw e.a();
      } 
      throw e.a();
    } 
    if (paramInt == 2) {
      if (paramak.c() >= 7) {
        paramInt = paramak.a(7);
        if (paramInt < 100) {
          paramStringBuilder.append(a(paramInt / 10));
          paramStringBuilder.append(a(paramInt % 10));
        } else {
          throw e.a();
        } 
      } else {
        throw e.a();
      } 
    } else if (paramInt == 1) {
      if (paramak.c() >= 4) {
        paramInt = paramak.a(4);
        if (paramInt < 10) {
          paramStringBuilder.append(a(paramInt));
        } else {
          throw e.a();
        } 
      } else {
        throw e.a();
      } 
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ck.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */