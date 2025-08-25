package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

public class MapSerializer implements ObjectSerializer {
  public static MapSerializer instance = new MapSerializer();
  
  public void write(JSONSerializer paramJSONSerializer, Object paramObject1, Object paramObject2, Type paramType) throws IOException {
    // Byte code:
    //   0: aload_1
    //   1: invokevirtual getWriter : ()Lcom/alibaba/fastjson/serializer/SerializeWriter;
    //   4: astore #10
    //   6: aload_2
    //   7: ifnonnull -> 16
    //   10: aload #10
    //   12: invokevirtual writeNull : ()V
    //   15: return
    //   16: aload_2
    //   17: checkcast java/util/Map
    //   20: astore #4
    //   22: aload #4
    //   24: astore #6
    //   26: aload #10
    //   28: getstatic com/alibaba/fastjson/serializer/SerializerFeature.SortField : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   31: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   34: ifeq -> 73
    //   37: aload #4
    //   39: astore #6
    //   41: aload #4
    //   43: instanceof java/util/SortedMap
    //   46: ifne -> 73
    //   49: aload #4
    //   51: astore #6
    //   53: aload #4
    //   55: instanceof java/util/LinkedHashMap
    //   58: ifne -> 73
    //   61: new java/util/TreeMap
    //   64: astore #6
    //   66: aload #6
    //   68: aload #4
    //   70: invokespecial <init> : (Ljava/util/Map;)V
    //   73: aload_1
    //   74: aload_2
    //   75: invokevirtual containsReference : (Ljava/lang/Object;)Z
    //   78: ifeq -> 87
    //   81: aload_1
    //   82: aload_2
    //   83: invokevirtual writeReference : (Ljava/lang/Object;)V
    //   86: return
    //   87: aload_1
    //   88: invokevirtual getContext : ()Lcom/alibaba/fastjson/serializer/SerialContext;
    //   91: astore #11
    //   93: aload_1
    //   94: aload #11
    //   96: aload_2
    //   97: aload_3
    //   98: iconst_0
    //   99: invokevirtual setContext : (Lcom/alibaba/fastjson/serializer/SerialContext;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   102: aload #10
    //   104: bipush #123
    //   106: invokevirtual write : (C)V
    //   109: aload_1
    //   110: invokevirtual incrementIndent : ()V
    //   113: aload #10
    //   115: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteClassName : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   118: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   121: ifeq -> 150
    //   124: aload #10
    //   126: getstatic com/alibaba/fastjson/JSON.DEFAULT_TYPE_KEY : Ljava/lang/String;
    //   129: invokevirtual writeFieldName : (Ljava/lang/String;)V
    //   132: aload #10
    //   134: aload_2
    //   135: invokevirtual getClass : ()Ljava/lang/Class;
    //   138: invokevirtual getName : ()Ljava/lang/String;
    //   141: invokevirtual writeString : (Ljava/lang/String;)V
    //   144: iconst_0
    //   145: istore #5
    //   147: goto -> 153
    //   150: iconst_1
    //   151: istore #5
    //   153: aload #6
    //   155: invokeinterface entrySet : ()Ljava/util/Set;
    //   160: invokeinterface iterator : ()Ljava/util/Iterator;
    //   165: astore #12
    //   167: aconst_null
    //   168: astore #8
    //   170: aconst_null
    //   171: astore #7
    //   173: aload #12
    //   175: invokeinterface hasNext : ()Z
    //   180: ifeq -> 784
    //   183: aload #12
    //   185: invokeinterface next : ()Ljava/lang/Object;
    //   190: checkcast java/util/Map$Entry
    //   193: astore_3
    //   194: aload_3
    //   195: invokeinterface getValue : ()Ljava/lang/Object;
    //   200: astore #9
    //   202: aload_3
    //   203: invokeinterface getKey : ()Ljava/lang/Object;
    //   208: astore #4
    //   210: aload_1
    //   211: invokevirtual getPropertyPreFiltersDirect : ()Ljava/util/List;
    //   214: astore_3
    //   215: aload_3
    //   216: ifnull -> 295
    //   219: aload_3
    //   220: invokeinterface size : ()I
    //   225: ifle -> 295
    //   228: aload #4
    //   230: ifnull -> 279
    //   233: aload #4
    //   235: instanceof java/lang/String
    //   238: ifeq -> 244
    //   241: goto -> 279
    //   244: aload #4
    //   246: invokevirtual getClass : ()Ljava/lang/Class;
    //   249: invokevirtual isPrimitive : ()Z
    //   252: ifne -> 263
    //   255: aload #4
    //   257: instanceof java/lang/Number
    //   260: ifeq -> 295
    //   263: aload_1
    //   264: aload_2
    //   265: aload #4
    //   267: invokestatic toJSONString : (Ljava/lang/Object;)Ljava/lang/String;
    //   270: invokestatic applyName : (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/String;)Z
    //   273: ifne -> 295
    //   276: goto -> 173
    //   279: aload_1
    //   280: aload_2
    //   281: aload #4
    //   283: checkcast java/lang/String
    //   286: invokestatic applyName : (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/String;)Z
    //   289: ifne -> 295
    //   292: goto -> 173
    //   295: aload_1
    //   296: invokevirtual getPropertyFiltersDirect : ()Ljava/util/List;
    //   299: astore_3
    //   300: aload_3
    //   301: ifnull -> 384
    //   304: aload_3
    //   305: invokeinterface size : ()I
    //   310: ifle -> 384
    //   313: aload #4
    //   315: ifnull -> 366
    //   318: aload #4
    //   320: instanceof java/lang/String
    //   323: ifeq -> 329
    //   326: goto -> 366
    //   329: aload #4
    //   331: invokevirtual getClass : ()Ljava/lang/Class;
    //   334: invokevirtual isPrimitive : ()Z
    //   337: ifne -> 348
    //   340: aload #4
    //   342: instanceof java/lang/Number
    //   345: ifeq -> 384
    //   348: aload_1
    //   349: aload_2
    //   350: aload #4
    //   352: invokestatic toJSONString : (Ljava/lang/Object;)Ljava/lang/String;
    //   355: aload #9
    //   357: invokestatic apply : (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Z
    //   360: ifne -> 384
    //   363: goto -> 173
    //   366: aload_1
    //   367: aload_2
    //   368: aload #4
    //   370: checkcast java/lang/String
    //   373: aload #9
    //   375: invokestatic apply : (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Z
    //   378: ifne -> 384
    //   381: goto -> 173
    //   384: aload_1
    //   385: invokevirtual getNameFiltersDirect : ()Ljava/util/List;
    //   388: astore #13
    //   390: aload #4
    //   392: astore_3
    //   393: aload #13
    //   395: ifnull -> 478
    //   398: aload #4
    //   400: astore_3
    //   401: aload #13
    //   403: invokeinterface size : ()I
    //   408: ifle -> 478
    //   411: aload #4
    //   413: ifnull -> 465
    //   416: aload #4
    //   418: instanceof java/lang/String
    //   421: ifeq -> 427
    //   424: goto -> 465
    //   427: aload #4
    //   429: invokevirtual getClass : ()Ljava/lang/Class;
    //   432: invokevirtual isPrimitive : ()Z
    //   435: ifne -> 449
    //   438: aload #4
    //   440: astore_3
    //   441: aload #4
    //   443: instanceof java/lang/Number
    //   446: ifeq -> 478
    //   449: aload_1
    //   450: aload_2
    //   451: aload #4
    //   453: invokestatic toJSONString : (Ljava/lang/Object;)Ljava/lang/String;
    //   456: aload #9
    //   458: invokestatic processKey : (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;
    //   461: astore_3
    //   462: goto -> 478
    //   465: aload_1
    //   466: aload_2
    //   467: aload #4
    //   469: checkcast java/lang/String
    //   472: aload #9
    //   474: invokestatic processKey : (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;
    //   477: astore_3
    //   478: aload_1
    //   479: invokevirtual getValueFiltersDirect : ()Ljava/util/List;
    //   482: astore #13
    //   484: aload #9
    //   486: astore #4
    //   488: aload #13
    //   490: ifnull -> 571
    //   493: aload #9
    //   495: astore #4
    //   497: aload #13
    //   499: invokeinterface size : ()I
    //   504: ifle -> 571
    //   507: aload_3
    //   508: ifnull -> 558
    //   511: aload_3
    //   512: instanceof java/lang/String
    //   515: ifeq -> 521
    //   518: goto -> 558
    //   521: aload_3
    //   522: invokevirtual getClass : ()Ljava/lang/Class;
    //   525: invokevirtual isPrimitive : ()Z
    //   528: ifne -> 542
    //   531: aload #9
    //   533: astore #4
    //   535: aload_3
    //   536: instanceof java/lang/Number
    //   539: ifeq -> 571
    //   542: aload_1
    //   543: aload_2
    //   544: aload_3
    //   545: invokestatic toJSONString : (Ljava/lang/Object;)Ljava/lang/String;
    //   548: aload #9
    //   550: invokestatic processValue : (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;
    //   553: astore #4
    //   555: goto -> 571
    //   558: aload_1
    //   559: aload_2
    //   560: aload_3
    //   561: checkcast java/lang/String
    //   564: aload #9
    //   566: invokestatic processValue : (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;
    //   569: astore #4
    //   571: aload #4
    //   573: ifnonnull -> 589
    //   576: aload_1
    //   577: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteMapNullValue : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   580: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   583: ifne -> 589
    //   586: goto -> 173
    //   589: aload_3
    //   590: instanceof java/lang/String
    //   593: ifeq -> 640
    //   596: aload_3
    //   597: checkcast java/lang/String
    //   600: astore #9
    //   602: iload #5
    //   604: ifne -> 614
    //   607: aload #10
    //   609: bipush #44
    //   611: invokevirtual write : (C)V
    //   614: aload #10
    //   616: getstatic com/alibaba/fastjson/serializer/SerializerFeature.PrettyFormat : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   619: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   622: ifeq -> 629
    //   625: aload_1
    //   626: invokevirtual println : ()V
    //   629: aload #10
    //   631: aload #9
    //   633: iconst_1
    //   634: invokevirtual writeFieldName : (Ljava/lang/String;Z)V
    //   637: goto -> 700
    //   640: iload #5
    //   642: ifne -> 652
    //   645: aload #10
    //   647: bipush #44
    //   649: invokevirtual write : (C)V
    //   652: aload #10
    //   654: getstatic com/alibaba/fastjson/serializer/SerializerFeature.BrowserCompatible : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   657: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   660: ifne -> 685
    //   663: aload #10
    //   665: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteNonStringKeyAsString : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   668: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   671: ifeq -> 677
    //   674: goto -> 685
    //   677: aload_1
    //   678: aload_3
    //   679: invokevirtual write : (Ljava/lang/Object;)V
    //   682: goto -> 693
    //   685: aload_1
    //   686: aload_3
    //   687: invokestatic toJSONString : (Ljava/lang/Object;)Ljava/lang/String;
    //   690: invokevirtual write : (Ljava/lang/String;)V
    //   693: aload #10
    //   695: bipush #58
    //   697: invokevirtual write : (C)V
    //   700: aload #4
    //   702: ifnonnull -> 722
    //   705: aload #10
    //   707: invokevirtual writeNull : ()V
    //   710: aload #7
    //   712: astore_3
    //   713: iconst_0
    //   714: istore #5
    //   716: aload_3
    //   717: astore #7
    //   719: goto -> 173
    //   722: aload #4
    //   724: invokevirtual getClass : ()Ljava/lang/Class;
    //   727: astore #9
    //   729: aload #9
    //   731: aload #8
    //   733: if_acmpne -> 754
    //   736: aload #7
    //   738: aload_1
    //   739: aload #4
    //   741: aload_3
    //   742: aconst_null
    //   743: invokeinterface write : (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;)V
    //   748: aload #7
    //   750: astore_3
    //   751: goto -> 713
    //   754: aload_1
    //   755: aload #9
    //   757: invokevirtual getObjectWriter : (Ljava/lang/Class;)Lcom/alibaba/fastjson/serializer/ObjectSerializer;
    //   760: astore #7
    //   762: aload #7
    //   764: aload_1
    //   765: aload #4
    //   767: aload_3
    //   768: aconst_null
    //   769: invokeinterface write : (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;)V
    //   774: aload #7
    //   776: astore_3
    //   777: aload #9
    //   779: astore #8
    //   781: goto -> 713
    //   784: aload_1
    //   785: aload #11
    //   787: invokevirtual setContext : (Lcom/alibaba/fastjson/serializer/SerialContext;)V
    //   790: aload_1
    //   791: invokevirtual decrementIdent : ()V
    //   794: aload #10
    //   796: getstatic com/alibaba/fastjson/serializer/SerializerFeature.PrettyFormat : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   799: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   802: ifeq -> 819
    //   805: aload #6
    //   807: invokeinterface size : ()I
    //   812: ifle -> 819
    //   815: aload_1
    //   816: invokevirtual println : ()V
    //   819: aload #10
    //   821: bipush #125
    //   823: invokevirtual write : (C)V
    //   826: return
    //   827: astore_2
    //   828: aload_1
    //   829: aload #11
    //   831: invokevirtual setContext : (Lcom/alibaba/fastjson/serializer/SerialContext;)V
    //   834: aload_2
    //   835: athrow
    //   836: astore #6
    //   838: aload #4
    //   840: astore #6
    //   842: goto -> 73
    // Exception table:
    //   from	to	target	type
    //   61	73	836	java/lang/Exception
    //   102	144	827	finally
    //   153	167	827	finally
    //   173	215	827	finally
    //   219	228	827	finally
    //   233	241	827	finally
    //   244	263	827	finally
    //   263	276	827	finally
    //   279	292	827	finally
    //   295	300	827	finally
    //   304	313	827	finally
    //   318	326	827	finally
    //   329	348	827	finally
    //   348	363	827	finally
    //   366	381	827	finally
    //   384	390	827	finally
    //   401	411	827	finally
    //   416	424	827	finally
    //   427	438	827	finally
    //   441	449	827	finally
    //   449	462	827	finally
    //   465	478	827	finally
    //   478	484	827	finally
    //   497	507	827	finally
    //   511	518	827	finally
    //   521	531	827	finally
    //   535	542	827	finally
    //   542	555	827	finally
    //   558	571	827	finally
    //   576	586	827	finally
    //   589	602	827	finally
    //   607	614	827	finally
    //   614	629	827	finally
    //   629	637	827	finally
    //   645	652	827	finally
    //   652	674	827	finally
    //   677	682	827	finally
    //   685	693	827	finally
    //   693	700	827	finally
    //   705	710	827	finally
    //   722	729	827	finally
    //   736	748	827	finally
    //   754	774	827	finally
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\MapSerializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */