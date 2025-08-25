package com.huawei.hms.scankit.p;

public final class fa extends fh {
  private static final char[] a;
  
  private static final char[] b = new char[] { 'T', 'N', '*', 'E' };
  
  private static final char[] c = new char[] { '/', ':', '+', '.' };
  
  private static final char d;
  
  static {
    d = arrayOfChar[0];
  }
  
  public boolean[] a(String paramString) {
    // Byte code:
    //   0: aload_1
    //   1: invokevirtual length : ()I
    //   4: iconst_2
    //   5: if_icmpge -> 51
    //   8: new java/lang/StringBuilder
    //   11: dup
    //   12: invokespecial <init> : ()V
    //   15: astore #13
    //   17: getstatic com/huawei/hms/scankit/p/fa.d : C
    //   20: istore_2
    //   21: aload #13
    //   23: iload_2
    //   24: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   27: pop
    //   28: aload #13
    //   30: aload_1
    //   31: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   34: pop
    //   35: aload #13
    //   37: iload_2
    //   38: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   41: pop
    //   42: aload #13
    //   44: invokevirtual toString : ()Ljava/lang/String;
    //   47: astore_1
    //   48: goto -> 212
    //   51: aload_1
    //   52: iconst_0
    //   53: invokevirtual charAt : (I)C
    //   56: invokestatic toUpperCase : (C)C
    //   59: istore_3
    //   60: aload_1
    //   61: aload_1
    //   62: invokevirtual length : ()I
    //   65: iconst_1
    //   66: isub
    //   67: invokevirtual charAt : (I)C
    //   70: invokestatic toUpperCase : (C)C
    //   73: istore_2
    //   74: getstatic com/huawei/hms/scankit/p/fa.a : [C
    //   77: astore #13
    //   79: aload #13
    //   81: iload_3
    //   82: invokestatic a : ([CC)Z
    //   85: istore #9
    //   87: aload #13
    //   89: iload_2
    //   90: invokestatic a : ([CC)Z
    //   93: istore #11
    //   95: getstatic com/huawei/hms/scankit/p/fa.b : [C
    //   98: astore #13
    //   100: aload #13
    //   102: iload_3
    //   103: invokestatic a : ([CC)Z
    //   106: istore #10
    //   108: aload #13
    //   110: iload_2
    //   111: invokestatic a : ([CC)Z
    //   114: istore #12
    //   116: iload #9
    //   118: ifeq -> 139
    //   121: iload #11
    //   123: ifeq -> 129
    //   126: goto -> 212
    //   129: new java/lang/IllegalArgumentException
    //   132: dup
    //   133: ldc 'Invalid start/end guards: error contents'
    //   135: invokespecial <init> : (Ljava/lang/String;)V
    //   138: athrow
    //   139: iload #10
    //   141: ifeq -> 162
    //   144: iload #12
    //   146: ifeq -> 152
    //   149: goto -> 212
    //   152: new java/lang/IllegalArgumentException
    //   155: dup
    //   156: ldc 'Invalid start/end guards: error contents'
    //   158: invokespecial <init> : (Ljava/lang/String;)V
    //   161: athrow
    //   162: iload #11
    //   164: ifne -> 618
    //   167: iload #12
    //   169: ifne -> 618
    //   172: new java/lang/StringBuilder
    //   175: dup
    //   176: invokespecial <init> : ()V
    //   179: astore #13
    //   181: getstatic com/huawei/hms/scankit/p/fa.d : C
    //   184: istore_2
    //   185: aload #13
    //   187: iload_2
    //   188: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   191: pop
    //   192: aload #13
    //   194: aload_1
    //   195: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   198: pop
    //   199: aload #13
    //   201: iload_2
    //   202: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   205: pop
    //   206: aload #13
    //   208: invokevirtual toString : ()Ljava/lang/String;
    //   211: astore_1
    //   212: bipush #20
    //   214: istore #4
    //   216: iconst_1
    //   217: istore #5
    //   219: iload #5
    //   221: aload_1
    //   222: invokevirtual length : ()I
    //   225: iconst_1
    //   226: isub
    //   227: if_icmpge -> 347
    //   230: aload_1
    //   231: iload #5
    //   233: invokevirtual charAt : (I)C
    //   236: invokestatic isDigit : (C)Z
    //   239: ifne -> 338
    //   242: aload_1
    //   243: iload #5
    //   245: invokevirtual charAt : (I)C
    //   248: bipush #45
    //   250: if_icmpeq -> 338
    //   253: aload_1
    //   254: iload #5
    //   256: invokevirtual charAt : (I)C
    //   259: bipush #36
    //   261: if_icmpne -> 267
    //   264: goto -> 338
    //   267: getstatic com/huawei/hms/scankit/p/fa.c : [C
    //   270: aload_1
    //   271: iload #5
    //   273: invokevirtual charAt : (I)C
    //   276: invokestatic a : ([CC)Z
    //   279: ifeq -> 288
    //   282: iinc #4, 10
    //   285: goto -> 341
    //   288: new java/lang/StringBuilder
    //   291: dup
    //   292: invokespecial <init> : ()V
    //   295: astore #13
    //   297: aload #13
    //   299: ldc 'Cannot encode : ''
    //   301: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   304: pop
    //   305: aload #13
    //   307: aload_1
    //   308: iload #5
    //   310: invokevirtual charAt : (I)C
    //   313: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   316: pop
    //   317: aload #13
    //   319: bipush #39
    //   321: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   324: pop
    //   325: new java/lang/IllegalArgumentException
    //   328: dup
    //   329: aload #13
    //   331: invokevirtual toString : ()Ljava/lang/String;
    //   334: invokespecial <init> : (Ljava/lang/String;)V
    //   337: athrow
    //   338: iinc #4, 9
    //   341: iinc #5, 1
    //   344: goto -> 219
    //   347: iload #4
    //   349: aload_1
    //   350: invokevirtual length : ()I
    //   353: iconst_1
    //   354: isub
    //   355: iadd
    //   356: newarray boolean
    //   358: astore #13
    //   360: iconst_0
    //   361: istore #6
    //   363: iconst_0
    //   364: istore #5
    //   366: iload #6
    //   368: aload_1
    //   369: invokevirtual length : ()I
    //   372: if_icmpge -> 615
    //   375: aload_1
    //   376: iload #6
    //   378: invokevirtual charAt : (I)C
    //   381: invokestatic toUpperCase : (C)C
    //   384: istore #7
    //   386: iload #6
    //   388: ifeq -> 406
    //   391: iload #7
    //   393: istore #4
    //   395: iload #6
    //   397: aload_1
    //   398: invokevirtual length : ()I
    //   401: iconst_1
    //   402: isub
    //   403: if_icmpne -> 466
    //   406: iload #7
    //   408: bipush #42
    //   410: if_icmpeq -> 462
    //   413: iload #7
    //   415: bipush #69
    //   417: if_icmpeq -> 455
    //   420: iload #7
    //   422: bipush #78
    //   424: if_icmpeq -> 448
    //   427: iload #7
    //   429: bipush #84
    //   431: if_icmpeq -> 441
    //   434: iload #7
    //   436: istore #4
    //   438: goto -> 466
    //   441: bipush #65
    //   443: istore #4
    //   445: goto -> 466
    //   448: bipush #66
    //   450: istore #4
    //   452: goto -> 466
    //   455: bipush #68
    //   457: istore #4
    //   459: goto -> 466
    //   462: bipush #67
    //   464: istore #4
    //   466: iconst_0
    //   467: istore #7
    //   469: iload #7
    //   471: getstatic com/huawei/hms/scankit/p/ax.a : [C
    //   474: arraylength
    //   475: if_icmpge -> 506
    //   478: iload #4
    //   480: getstatic com/huawei/hms/scankit/p/ax.a : [C
    //   483: iload #7
    //   485: caload
    //   486: if_icmpne -> 500
    //   489: getstatic com/huawei/hms/scankit/p/ax.b : [I
    //   492: iload #7
    //   494: iaload
    //   495: istore #7
    //   497: goto -> 509
    //   500: iinc #7, 1
    //   503: goto -> 469
    //   506: iconst_0
    //   507: istore #7
    //   509: iconst_0
    //   510: istore #8
    //   512: iconst_0
    //   513: istore #4
    //   515: iconst_1
    //   516: istore #9
    //   518: iload #8
    //   520: bipush #7
    //   522: if_icmpge -> 578
    //   525: aload #13
    //   527: iload #5
    //   529: iload #9
    //   531: bastore
    //   532: iinc #5, 1
    //   535: iload #7
    //   537: bipush #6
    //   539: iload #8
    //   541: isub
    //   542: ishr
    //   543: iconst_1
    //   544: iand
    //   545: ifeq -> 563
    //   548: iload #4
    //   550: iconst_1
    //   551: if_icmpne -> 557
    //   554: goto -> 563
    //   557: iinc #4, 1
    //   560: goto -> 518
    //   563: iload #9
    //   565: iconst_1
    //   566: ixor
    //   567: istore #9
    //   569: iinc #8, 1
    //   572: iconst_0
    //   573: istore #4
    //   575: goto -> 518
    //   578: iload #5
    //   580: istore #4
    //   582: iload #6
    //   584: aload_1
    //   585: invokevirtual length : ()I
    //   588: iconst_1
    //   589: isub
    //   590: if_icmpge -> 605
    //   593: aload #13
    //   595: iload #5
    //   597: iconst_0
    //   598: bastore
    //   599: iload #5
    //   601: iconst_1
    //   602: iadd
    //   603: istore #4
    //   605: iinc #6, 1
    //   608: iload #4
    //   610: istore #5
    //   612: goto -> 366
    //   615: aload #13
    //   617: areturn
    //   618: new java/lang/IllegalArgumentException
    //   621: dup
    //   622: ldc 'Invalid start/end guards: error contents'
    //   624: invokespecial <init> : (Ljava/lang/String;)V
    //   627: athrow
  }
  
  static {
    char[] arrayOfChar = new char[4];
    arrayOfChar[0] = 'A';
    arrayOfChar[1] = 'B';
    arrayOfChar[2] = 'C';
    arrayOfChar[3] = 'D';
    a = arrayOfChar;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fa.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */