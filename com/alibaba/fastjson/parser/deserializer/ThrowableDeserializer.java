package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.ParserConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;

public class ThrowableDeserializer extends JavaBeanDeserializer {
  public ThrowableDeserializer(ParserConfig paramParserConfig, Class<?> paramClass) {
    super(paramParserConfig, paramClass);
  }
  
  private Throwable createException(String paramString, Throwable paramThrowable, Class<?> paramClass) throws Exception {
    Constructor[] arrayOfConstructor = (Constructor[])paramClass.getConstructors();
    int i = arrayOfConstructor.length;
    Constructor<Throwable> constructor3 = null;
    Constructor<Throwable> constructor2 = null;
    Constructor<Throwable> constructor1 = constructor2;
    byte b = 0;
    while (b < i) {
      Constructor<Throwable> constructor5;
      Constructor<Throwable> constructor6;
      Constructor<Throwable> constructor7;
      Constructor<Throwable> constructor4 = arrayOfConstructor[b];
      if ((constructor4.getParameterTypes()).length == 0) {
        constructor6 = constructor3;
        constructor5 = constructor2;
        constructor7 = constructor4;
      } else if ((constructor4.getParameterTypes()).length == 1 && constructor4.getParameterTypes()[0] == String.class) {
        constructor6 = constructor3;
        constructor5 = constructor4;
        constructor7 = constructor1;
      } else {
        constructor6 = constructor3;
        constructor5 = constructor2;
        constructor7 = constructor1;
        if ((constructor4.getParameterTypes()).length == 2) {
          constructor6 = constructor3;
          constructor5 = constructor2;
          constructor7 = constructor1;
          if (constructor4.getParameterTypes()[0] == String.class) {
            constructor6 = constructor3;
            constructor5 = constructor2;
            constructor7 = constructor1;
            if (constructor4.getParameterTypes()[1] == Throwable.class) {
              constructor7 = constructor1;
              constructor5 = constructor2;
              constructor6 = constructor4;
            } 
          } 
        } 
      } 
      b++;
      constructor3 = constructor6;
      constructor2 = constructor5;
      constructor1 = constructor7;
    } 
    return (constructor3 != null) ? constructor3.newInstance(new Object[] { paramString, paramThrowable }) : ((constructor2 != null) ? constructor2.newInstance(new Object[] { paramString }) : ((constructor1 != null) ? constructor1.newInstance(new Object[0]) : null));
  }
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    // Byte code:
    //   0: aload_1
    //   1: invokevirtual getLexer : ()Lcom/alibaba/fastjson/parser/JSONLexer;
    //   4: astore #10
    //   6: aload #10
    //   8: invokeinterface token : ()I
    //   13: bipush #8
    //   15: if_icmpne -> 27
    //   18: aload #10
    //   20: invokeinterface nextToken : ()V
    //   25: aconst_null
    //   26: areturn
    //   27: aload_1
    //   28: invokevirtual getResolveStatus : ()I
    //   31: iconst_2
    //   32: if_icmpne -> 43
    //   35: aload_1
    //   36: iconst_0
    //   37: invokevirtual setResolveStatus : (I)V
    //   40: goto -> 55
    //   43: aload #10
    //   45: invokeinterface token : ()I
    //   50: bipush #12
    //   52: if_icmpne -> 544
    //   55: aload_2
    //   56: ifnull -> 83
    //   59: aload_2
    //   60: instanceof java/lang/Class
    //   63: ifeq -> 83
    //   66: aload_2
    //   67: checkcast java/lang/Class
    //   70: astore_2
    //   71: ldc java/lang/Throwable
    //   73: aload_2
    //   74: invokevirtual isAssignableFrom : (Ljava/lang/Class;)Z
    //   77: ifeq -> 83
    //   80: goto -> 85
    //   83: aconst_null
    //   84: astore_2
    //   85: new java/util/HashMap
    //   88: dup
    //   89: invokespecial <init> : ()V
    //   92: astore #11
    //   94: aconst_null
    //   95: astore #4
    //   97: aconst_null
    //   98: astore #5
    //   100: aload #5
    //   102: astore_3
    //   103: aload #10
    //   105: aload_1
    //   106: invokevirtual getSymbolTable : ()Lcom/alibaba/fastjson/parser/SymbolTable;
    //   109: invokeinterface scanSymbol : (Lcom/alibaba/fastjson/parser/SymbolTable;)Ljava/lang/String;
    //   114: astore #6
    //   116: aload #6
    //   118: ifnonnull -> 173
    //   121: aload #10
    //   123: invokeinterface token : ()I
    //   128: bipush #13
    //   130: if_icmpne -> 145
    //   133: aload #10
    //   135: bipush #16
    //   137: invokeinterface nextToken : (I)V
    //   142: goto -> 474
    //   145: aload #10
    //   147: invokeinterface token : ()I
    //   152: bipush #16
    //   154: if_icmpne -> 173
    //   157: aload #10
    //   159: getstatic com/alibaba/fastjson/parser/Feature.AllowArbitraryCommas : Lcom/alibaba/fastjson/parser/Feature;
    //   162: invokeinterface isEnabled : (Lcom/alibaba/fastjson/parser/Feature;)Z
    //   167: ifeq -> 173
    //   170: goto -> 103
    //   173: aload #10
    //   175: iconst_4
    //   176: invokeinterface nextTokenWithColon : (I)V
    //   181: getstatic com/alibaba/fastjson/JSON.DEFAULT_TYPE_KEY : Ljava/lang/String;
    //   184: aload #6
    //   186: invokevirtual equals : (Ljava/lang/Object;)Z
    //   189: ifeq -> 248
    //   192: aload #10
    //   194: invokeinterface token : ()I
    //   199: iconst_4
    //   200: if_icmpne -> 238
    //   203: aload #10
    //   205: invokeinterface stringVal : ()Ljava/lang/String;
    //   210: invokestatic loadClass : (Ljava/lang/String;)Ljava/lang/Class;
    //   213: astore #9
    //   215: aload #10
    //   217: bipush #16
    //   219: invokeinterface nextToken : (I)V
    //   224: aload #4
    //   226: astore #6
    //   228: aload #5
    //   230: astore #7
    //   232: aload_3
    //   233: astore #8
    //   235: goto -> 425
    //   238: new com/alibaba/fastjson/JSONException
    //   241: dup
    //   242: ldc 'syntax error'
    //   244: invokespecial <init> : (Ljava/lang/String;)V
    //   247: athrow
    //   248: ldc 'message'
    //   250: aload #6
    //   252: invokevirtual equals : (Ljava/lang/Object;)Z
    //   255: ifeq -> 326
    //   258: aload #10
    //   260: invokeinterface token : ()I
    //   265: bipush #8
    //   267: if_icmpne -> 276
    //   270: aconst_null
    //   271: astore #7
    //   273: goto -> 296
    //   276: aload #10
    //   278: invokeinterface token : ()I
    //   283: iconst_4
    //   284: if_icmpne -> 316
    //   287: aload #10
    //   289: invokeinterface stringVal : ()Ljava/lang/String;
    //   294: astore #7
    //   296: aload #10
    //   298: invokeinterface nextToken : ()V
    //   303: aload #4
    //   305: astore #6
    //   307: aload_3
    //   308: astore #8
    //   310: aload_2
    //   311: astore #9
    //   313: goto -> 425
    //   316: new com/alibaba/fastjson/JSONException
    //   319: dup
    //   320: ldc 'syntax error'
    //   322: invokespecial <init> : (Ljava/lang/String;)V
    //   325: athrow
    //   326: ldc 'cause'
    //   328: aload #6
    //   330: invokevirtual equals : (Ljava/lang/Object;)Z
    //   333: ifeq -> 362
    //   336: aload_0
    //   337: aload_1
    //   338: aconst_null
    //   339: ldc 'cause'
    //   341: invokevirtual deserialze : (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;
    //   344: checkcast java/lang/Throwable
    //   347: astore #6
    //   349: aload #5
    //   351: astore #7
    //   353: aload_3
    //   354: astore #8
    //   356: aload_2
    //   357: astore #9
    //   359: goto -> 425
    //   362: ldc 'stackTrace'
    //   364: aload #6
    //   366: invokevirtual equals : (Ljava/lang/Object;)Z
    //   369: ifeq -> 397
    //   372: aload_1
    //   373: ldc [Ljava/lang/StackTraceElement;
    //   375: invokevirtual parseObject : (Ljava/lang/Class;)Ljava/lang/Object;
    //   378: checkcast [Ljava/lang/StackTraceElement;
    //   381: astore #8
    //   383: aload #4
    //   385: astore #6
    //   387: aload #5
    //   389: astore #7
    //   391: aload_2
    //   392: astore #9
    //   394: goto -> 425
    //   397: aload #11
    //   399: aload #6
    //   401: aload_1
    //   402: invokevirtual parse : ()Ljava/lang/Object;
    //   405: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   410: pop
    //   411: aload_2
    //   412: astore #9
    //   414: aload_3
    //   415: astore #8
    //   417: aload #5
    //   419: astore #7
    //   421: aload #4
    //   423: astore #6
    //   425: aload #6
    //   427: astore #4
    //   429: aload #7
    //   431: astore #5
    //   433: aload #8
    //   435: astore_3
    //   436: aload #9
    //   438: astore_2
    //   439: aload #10
    //   441: invokeinterface token : ()I
    //   446: bipush #13
    //   448: if_icmpne -> 103
    //   451: aload #10
    //   453: bipush #16
    //   455: invokeinterface nextToken : (I)V
    //   460: aload #9
    //   462: astore_2
    //   463: aload #8
    //   465: astore_3
    //   466: aload #7
    //   468: astore #5
    //   470: aload #6
    //   472: astore #4
    //   474: aload_2
    //   475: ifnonnull -> 493
    //   478: new java/lang/Exception
    //   481: dup
    //   482: aload #5
    //   484: aload #4
    //   486: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
    //   489: astore_1
    //   490: goto -> 521
    //   493: aload_0
    //   494: aload #5
    //   496: aload #4
    //   498: aload_2
    //   499: invokespecial createException : (Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/Class;)Ljava/lang/Throwable;
    //   502: astore_2
    //   503: aload_2
    //   504: astore_1
    //   505: aload_2
    //   506: ifnonnull -> 521
    //   509: new java/lang/Exception
    //   512: dup
    //   513: aload #5
    //   515: aload #4
    //   517: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
    //   520: astore_1
    //   521: aload_3
    //   522: ifnull -> 530
    //   525: aload_1
    //   526: aload_3
    //   527: invokevirtual setStackTrace : ([Ljava/lang/StackTraceElement;)V
    //   530: aload_1
    //   531: areturn
    //   532: astore_1
    //   533: new com/alibaba/fastjson/JSONException
    //   536: dup
    //   537: ldc 'create instance error'
    //   539: aload_1
    //   540: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
    //   543: athrow
    //   544: new com/alibaba/fastjson/JSONException
    //   547: dup
    //   548: ldc 'syntax error'
    //   550: invokespecial <init> : (Ljava/lang/String;)V
    //   553: athrow
    // Exception table:
    //   from	to	target	type
    //   493	503	532	java/lang/Exception
    //   509	521	532	java/lang/Exception
  }
  
  public int getFastMatchToken() {
    return 12;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\ThrowableDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */