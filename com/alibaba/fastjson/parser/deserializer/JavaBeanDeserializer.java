package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.serializer.FilterUtils;
import com.alibaba.fastjson.util.DeserializeBeanInfo;
import com.alibaba.fastjson.util.FieldInfo;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class JavaBeanDeserializer implements ObjectDeserializer {
  private DeserializeBeanInfo beanInfo;
  
  private final Class<?> clazz;
  
  private final Map<String, FieldDeserializer> feildDeserializerMap = new IdentityHashMap<String, FieldDeserializer>();
  
  private final List<FieldDeserializer> fieldDeserializers = new ArrayList<FieldDeserializer>();
  
  private final List<FieldDeserializer> sortedFieldDeserializers = new ArrayList<FieldDeserializer>();
  
  public JavaBeanDeserializer(ParserConfig paramParserConfig, Class<?> paramClass) {
    this(paramParserConfig, paramClass, paramClass);
  }
  
  public JavaBeanDeserializer(ParserConfig paramParserConfig, Class<?> paramClass, Type paramType) {
    this.clazz = paramClass;
    DeserializeBeanInfo deserializeBeanInfo = DeserializeBeanInfo.computeSetters(paramClass, paramType);
    this.beanInfo = deserializeBeanInfo;
    Iterator<FieldInfo> iterator = deserializeBeanInfo.getFieldList().iterator();
    while (iterator.hasNext())
      addFieldDeserializer(paramParserConfig, paramClass, iterator.next()); 
    for (FieldInfo fieldInfo : this.beanInfo.getSortedFieldList()) {
      FieldDeserializer fieldDeserializer = this.feildDeserializerMap.get(fieldInfo.getName().intern());
      this.sortedFieldDeserializers.add(fieldDeserializer);
    } 
  }
  
  private void addFieldDeserializer(ParserConfig paramParserConfig, Class<?> paramClass, FieldInfo paramFieldInfo) {
    String str = paramFieldInfo.getName().intern();
    FieldDeserializer fieldDeserializer = createFieldDeserializer(paramParserConfig, paramClass, paramFieldInfo);
    this.feildDeserializerMap.put(str, fieldDeserializer);
    this.fieldDeserializers.add(fieldDeserializer);
  }
  
  public FieldDeserializer createFieldDeserializer(ParserConfig paramParserConfig, Class<?> paramClass, FieldInfo paramFieldInfo) {
    return paramParserConfig.createFieldDeserializer(paramParserConfig, paramClass, paramFieldInfo);
  }
  
  public Object createInstance(DefaultJSONParser paramDefaultJSONParser, Type paramType) {
    Class clazz;
    if (paramType instanceof Class && this.clazz.isInterface()) {
      clazz = (Class)paramType;
      ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
      JSONObject jSONObject = new JSONObject();
      return Proxy.newProxyInstance(classLoader, new Class[] { clazz }, (InvocationHandler)jSONObject);
    } 
    if (this.beanInfo.getDefaultConstructor() == null)
      return null; 
    try {
      StringBuilder stringBuilder;
      Constructor<Constructor> constructor = this.beanInfo.getDefaultConstructor();
      if ((constructor.getParameterTypes()).length == 0) {
        constructor = constructor.newInstance(new Object[0]);
      } else {
        constructor = constructor.newInstance(new Object[] { clazz.getContext().getObject() });
      } 
      if (clazz.isEnabled(Feature.InitStringFieldAsEmpty)) {
        Iterator<FieldInfo> iterator = this.beanInfo.getFieldList().iterator();
        while (iterator.hasNext()) {
          FieldInfo fieldInfo = iterator.next();
          if (fieldInfo.getFieldClass() == String.class)
            try {
              fieldInfo.set(constructor, "");
            } catch (Exception exception) {
              stringBuilder = new StringBuilder();
              stringBuilder.append("create instance error, class ");
              stringBuilder.append(this.clazz.getName());
              throw new JSONException(stringBuilder.toString(), exception);
            }  
        } 
      } 
      return stringBuilder;
    } catch (Exception exception) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("create instance error, class ");
      stringBuilder.append(this.clazz.getName());
      throw new JSONException(stringBuilder.toString(), exception);
    } 
  }
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    return deserialze(paramDefaultJSONParser, paramType, paramObject, null);
  }
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject1, Object paramObject2) {
    // Byte code:
    //   0: aload_2
    //   1: ldc com/alibaba/fastjson/JSON
    //   3: if_acmpeq -> 2181
    //   6: aload_2
    //   7: ldc com/alibaba/fastjson/JSONObject
    //   9: if_acmpne -> 15
    //   12: goto -> 2181
    //   15: aload_1
    //   16: invokevirtual getLexer : ()Lcom/alibaba/fastjson/parser/JSONLexer;
    //   19: astore #15
    //   21: aload #15
    //   23: invokeinterface token : ()I
    //   28: istore #5
    //   30: aconst_null
    //   31: astore #7
    //   33: iload #5
    //   35: bipush #8
    //   37: if_icmpne -> 51
    //   40: aload #15
    //   42: bipush #16
    //   44: invokeinterface nextToken : (I)V
    //   49: aconst_null
    //   50: areturn
    //   51: aload_1
    //   52: invokevirtual getContext : ()Lcom/alibaba/fastjson/parser/ParseContext;
    //   55: astore #8
    //   57: aload #8
    //   59: astore #12
    //   61: aload #4
    //   63: ifnull -> 82
    //   66: aload #8
    //   68: astore #12
    //   70: aload #8
    //   72: ifnull -> 82
    //   75: aload #8
    //   77: invokevirtual getParentContext : ()Lcom/alibaba/fastjson/parser/ParseContext;
    //   80: astore #12
    //   82: aload #15
    //   84: invokeinterface token : ()I
    //   89: bipush #13
    //   91: if_icmpne -> 129
    //   94: aload #15
    //   96: bipush #16
    //   98: invokeinterface nextToken : (I)V
    //   103: aload #4
    //   105: ifnonnull -> 118
    //   108: aload_0
    //   109: aload_1
    //   110: aload_2
    //   111: invokevirtual createInstance : (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;)Ljava/lang/Object;
    //   114: astore_2
    //   115: goto -> 121
    //   118: aload #4
    //   120: astore_2
    //   121: aload_1
    //   122: aload #12
    //   124: invokevirtual setContext : (Lcom/alibaba/fastjson/parser/ParseContext;)V
    //   127: aload_2
    //   128: areturn
    //   129: aload #15
    //   131: invokeinterface token : ()I
    //   136: bipush #14
    //   138: if_icmpne -> 168
    //   141: aload_0
    //   142: aload #15
    //   144: invokevirtual isSupportArrayToBean : (Lcom/alibaba/fastjson/parser/JSONLexer;)Z
    //   147: ifeq -> 168
    //   150: aload_0
    //   151: aload_1
    //   152: aload_2
    //   153: aload_3
    //   154: aload #4
    //   156: invokevirtual deserialzeArrayMapping : (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   159: astore_2
    //   160: aload_1
    //   161: aload #12
    //   163: invokevirtual setContext : (Lcom/alibaba/fastjson/parser/ParseContext;)V
    //   166: aload_2
    //   167: areturn
    //   168: aload #15
    //   170: invokeinterface token : ()I
    //   175: bipush #12
    //   177: if_icmpeq -> 274
    //   180: aload #15
    //   182: invokeinterface token : ()I
    //   187: bipush #16
    //   189: if_icmpeq -> 274
    //   192: new java/lang/StringBuffer
    //   195: astore_2
    //   196: aload_2
    //   197: invokespecial <init> : ()V
    //   200: aload_2
    //   201: ldc 'syntax error, expect {, actual '
    //   203: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
    //   206: pop
    //   207: aload_2
    //   208: aload #15
    //   210: invokeinterface tokenName : ()Ljava/lang/String;
    //   215: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
    //   218: pop
    //   219: aload_2
    //   220: ldc_w ', pos '
    //   223: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
    //   226: pop
    //   227: aload_2
    //   228: aload #15
    //   230: invokeinterface pos : ()I
    //   235: invokevirtual append : (I)Ljava/lang/StringBuffer;
    //   238: pop
    //   239: aload_3
    //   240: instanceof java/lang/String
    //   243: ifeq -> 260
    //   246: aload_2
    //   247: ldc_w ', fieldName '
    //   250: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
    //   253: pop
    //   254: aload_2
    //   255: aload_3
    //   256: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuffer;
    //   259: pop
    //   260: new com/alibaba/fastjson/JSONException
    //   263: astore_3
    //   264: aload_3
    //   265: aload_2
    //   266: invokevirtual toString : ()Ljava/lang/String;
    //   269: invokespecial <init> : (Ljava/lang/String;)V
    //   272: aload_3
    //   273: athrow
    //   274: aload_1
    //   275: invokevirtual getResolveStatus : ()I
    //   278: iconst_2
    //   279: if_icmpne -> 287
    //   282: aload_1
    //   283: iconst_0
    //   284: invokevirtual setResolveStatus : (I)V
    //   287: aconst_null
    //   288: astore #9
    //   290: aconst_null
    //   291: astore #8
    //   293: aload #4
    //   295: astore #7
    //   297: aload #7
    //   299: astore #4
    //   301: aload #8
    //   303: astore #10
    //   305: aload #15
    //   307: aload_1
    //   308: invokevirtual getSymbolTable : ()Lcom/alibaba/fastjson/parser/SymbolTable;
    //   311: invokeinterface scanSymbol : (Lcom/alibaba/fastjson/parser/SymbolTable;)Ljava/lang/String;
    //   316: astore #13
    //   318: aload #13
    //   320: ifnonnull -> 416
    //   323: aload #7
    //   325: astore #4
    //   327: aload #8
    //   329: astore #10
    //   331: aload #15
    //   333: invokeinterface token : ()I
    //   338: bipush #13
    //   340: if_icmpne -> 363
    //   343: aload #7
    //   345: astore #4
    //   347: aload #8
    //   349: astore #10
    //   351: aload #15
    //   353: bipush #16
    //   355: invokeinterface nextToken : (I)V
    //   360: goto -> 1557
    //   363: aload #7
    //   365: astore #4
    //   367: aload #8
    //   369: astore #10
    //   371: aload #15
    //   373: invokeinterface token : ()I
    //   378: bipush #16
    //   380: if_icmpne -> 416
    //   383: aload #7
    //   385: astore #4
    //   387: aload #8
    //   389: astore #10
    //   391: aload_1
    //   392: getstatic com/alibaba/fastjson/parser/Feature.AllowArbitraryCommas : Lcom/alibaba/fastjson/parser/Feature;
    //   395: invokevirtual isEnabled : (Lcom/alibaba/fastjson/parser/Feature;)Z
    //   398: ifeq -> 416
    //   401: aload #7
    //   403: astore #11
    //   405: aload #9
    //   407: astore #13
    //   409: aload #8
    //   411: astore #14
    //   413: goto -> 1240
    //   416: ldc_w '$ref'
    //   419: aload #13
    //   421: if_acmpne -> 1067
    //   424: aload #7
    //   426: astore #4
    //   428: aload #8
    //   430: astore #10
    //   432: aload #15
    //   434: iconst_4
    //   435: invokeinterface nextTokenWithColon : (I)V
    //   440: aload #7
    //   442: astore #4
    //   444: aload #8
    //   446: astore #10
    //   448: aload #15
    //   450: invokeinterface token : ()I
    //   455: iconst_4
    //   456: if_icmpne -> 966
    //   459: aload #7
    //   461: astore #4
    //   463: aload #8
    //   465: astore #10
    //   467: aload #15
    //   469: invokeinterface stringVal : ()Ljava/lang/String;
    //   474: astore #9
    //   476: aload #7
    //   478: astore #4
    //   480: aload #8
    //   482: astore #10
    //   484: ldc_w '@'
    //   487: aload #9
    //   489: invokevirtual equals : (Ljava/lang/Object;)Z
    //   492: ifeq -> 513
    //   495: aload #7
    //   497: astore #4
    //   499: aload #8
    //   501: astore #10
    //   503: aload #12
    //   505: invokevirtual getObject : ()Ljava/lang/Object;
    //   508: astore #7
    //   510: goto -> 836
    //   513: aload #7
    //   515: astore #4
    //   517: aload #8
    //   519: astore #10
    //   521: ldc_w '..'
    //   524: aload #9
    //   526: invokevirtual equals : (Ljava/lang/Object;)Z
    //   529: ifeq -> 638
    //   532: aload #7
    //   534: astore #4
    //   536: aload #8
    //   538: astore #10
    //   540: aload #12
    //   542: invokevirtual getParentContext : ()Lcom/alibaba/fastjson/parser/ParseContext;
    //   545: astore #11
    //   547: aload #7
    //   549: astore #4
    //   551: aload #8
    //   553: astore #10
    //   555: aload #11
    //   557: invokevirtual getObject : ()Ljava/lang/Object;
    //   560: ifnull -> 581
    //   563: aload #7
    //   565: astore #4
    //   567: aload #8
    //   569: astore #10
    //   571: aload #11
    //   573: invokevirtual getObject : ()Ljava/lang/Object;
    //   576: astore #7
    //   578: goto -> 836
    //   581: aload #7
    //   583: astore #4
    //   585: aload #8
    //   587: astore #10
    //   589: new com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask
    //   592: astore_2
    //   593: aload #7
    //   595: astore #4
    //   597: aload #8
    //   599: astore #10
    //   601: aload_2
    //   602: aload #11
    //   604: aload #9
    //   606: invokespecial <init> : (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/String;)V
    //   609: aload #7
    //   611: astore #4
    //   613: aload #8
    //   615: astore #10
    //   617: aload_1
    //   618: aload_2
    //   619: invokevirtual addResolveTask : (Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;)V
    //   622: aload #7
    //   624: astore #4
    //   626: aload #8
    //   628: astore #10
    //   630: aload_1
    //   631: iconst_1
    //   632: invokevirtual setResolveStatus : (I)V
    //   635: goto -> 836
    //   638: aload #7
    //   640: astore #4
    //   642: aload #8
    //   644: astore #10
    //   646: ldc_w '$'
    //   649: aload #9
    //   651: invokevirtual equals : (Ljava/lang/Object;)Z
    //   654: ifeq -> 782
    //   657: aload #12
    //   659: astore_2
    //   660: aload #7
    //   662: astore #4
    //   664: aload #8
    //   666: astore #10
    //   668: aload_2
    //   669: invokevirtual getParentContext : ()Lcom/alibaba/fastjson/parser/ParseContext;
    //   672: ifnull -> 691
    //   675: aload #7
    //   677: astore #4
    //   679: aload #8
    //   681: astore #10
    //   683: aload_2
    //   684: invokevirtual getParentContext : ()Lcom/alibaba/fastjson/parser/ParseContext;
    //   687: astore_2
    //   688: goto -> 660
    //   691: aload #7
    //   693: astore #4
    //   695: aload #8
    //   697: astore #10
    //   699: aload_2
    //   700: invokevirtual getObject : ()Ljava/lang/Object;
    //   703: ifnull -> 723
    //   706: aload #7
    //   708: astore #4
    //   710: aload #8
    //   712: astore #10
    //   714: aload_2
    //   715: invokevirtual getObject : ()Ljava/lang/Object;
    //   718: astore #7
    //   720: goto -> 836
    //   723: aload #7
    //   725: astore #4
    //   727: aload #8
    //   729: astore #10
    //   731: new com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask
    //   734: astore #11
    //   736: aload #7
    //   738: astore #4
    //   740: aload #8
    //   742: astore #10
    //   744: aload #11
    //   746: aload_2
    //   747: aload #9
    //   749: invokespecial <init> : (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/String;)V
    //   752: aload #7
    //   754: astore #4
    //   756: aload #8
    //   758: astore #10
    //   760: aload_1
    //   761: aload #11
    //   763: invokevirtual addResolveTask : (Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;)V
    //   766: aload #7
    //   768: astore #4
    //   770: aload #8
    //   772: astore #10
    //   774: aload_1
    //   775: iconst_1
    //   776: invokevirtual setResolveStatus : (I)V
    //   779: goto -> 836
    //   782: aload #7
    //   784: astore #4
    //   786: aload #8
    //   788: astore #10
    //   790: new com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask
    //   793: astore_2
    //   794: aload #7
    //   796: astore #4
    //   798: aload #8
    //   800: astore #10
    //   802: aload_2
    //   803: aload #12
    //   805: aload #9
    //   807: invokespecial <init> : (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/String;)V
    //   810: aload #7
    //   812: astore #4
    //   814: aload #8
    //   816: astore #10
    //   818: aload_1
    //   819: aload_2
    //   820: invokevirtual addResolveTask : (Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;)V
    //   823: aload #7
    //   825: astore #4
    //   827: aload #8
    //   829: astore #10
    //   831: aload_1
    //   832: iconst_1
    //   833: invokevirtual setResolveStatus : (I)V
    //   836: aload #7
    //   838: astore #4
    //   840: aload #8
    //   842: astore #10
    //   844: aload #15
    //   846: bipush #13
    //   848: invokeinterface nextToken : (I)V
    //   853: aload #7
    //   855: astore #4
    //   857: aload #8
    //   859: astore #10
    //   861: aload #15
    //   863: invokeinterface token : ()I
    //   868: bipush #13
    //   870: if_icmpne -> 929
    //   873: aload #7
    //   875: astore #4
    //   877: aload #8
    //   879: astore #10
    //   881: aload #15
    //   883: bipush #16
    //   885: invokeinterface nextToken : (I)V
    //   890: aload #7
    //   892: astore #4
    //   894: aload #8
    //   896: astore #10
    //   898: aload_1
    //   899: aload #12
    //   901: aload #7
    //   903: aload_3
    //   904: invokevirtual setContext : (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
    //   907: pop
    //   908: aload #8
    //   910: ifnull -> 920
    //   913: aload #8
    //   915: aload #7
    //   917: invokevirtual setObject : (Ljava/lang/Object;)V
    //   920: aload_1
    //   921: aload #12
    //   923: invokevirtual setContext : (Lcom/alibaba/fastjson/parser/ParseContext;)V
    //   926: aload #7
    //   928: areturn
    //   929: aload #7
    //   931: astore #4
    //   933: aload #8
    //   935: astore #10
    //   937: new com/alibaba/fastjson/JSONException
    //   940: astore_2
    //   941: aload #7
    //   943: astore #4
    //   945: aload #8
    //   947: astore #10
    //   949: aload_2
    //   950: ldc_w 'illegal ref'
    //   953: invokespecial <init> : (Ljava/lang/String;)V
    //   956: aload #7
    //   958: astore #4
    //   960: aload #8
    //   962: astore #10
    //   964: aload_2
    //   965: athrow
    //   966: aload #7
    //   968: astore #4
    //   970: aload #8
    //   972: astore #10
    //   974: new com/alibaba/fastjson/JSONException
    //   977: astore_2
    //   978: aload #7
    //   980: astore #4
    //   982: aload #8
    //   984: astore #10
    //   986: new java/lang/StringBuilder
    //   989: astore_3
    //   990: aload #7
    //   992: astore #4
    //   994: aload #8
    //   996: astore #10
    //   998: aload_3
    //   999: invokespecial <init> : ()V
    //   1002: aload #7
    //   1004: astore #4
    //   1006: aload #8
    //   1008: astore #10
    //   1010: aload_3
    //   1011: ldc_w 'illegal ref, '
    //   1014: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1017: pop
    //   1018: aload #7
    //   1020: astore #4
    //   1022: aload #8
    //   1024: astore #10
    //   1026: aload_3
    //   1027: aload #15
    //   1029: invokeinterface token : ()I
    //   1034: invokestatic name : (I)Ljava/lang/String;
    //   1037: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1040: pop
    //   1041: aload #7
    //   1043: astore #4
    //   1045: aload #8
    //   1047: astore #10
    //   1049: aload_2
    //   1050: aload_3
    //   1051: invokevirtual toString : ()Ljava/lang/String;
    //   1054: invokespecial <init> : (Ljava/lang/String;)V
    //   1057: aload #7
    //   1059: astore #4
    //   1061: aload #8
    //   1063: astore #10
    //   1065: aload_2
    //   1066: athrow
    //   1067: aload #7
    //   1069: astore #4
    //   1071: aload #8
    //   1073: astore #10
    //   1075: getstatic com/alibaba/fastjson/JSON.DEFAULT_TYPE_KEY : Ljava/lang/String;
    //   1078: aload #13
    //   1080: if_acmpne -> 1351
    //   1083: aload #7
    //   1085: astore #4
    //   1087: aload #8
    //   1089: astore #10
    //   1091: aload #15
    //   1093: iconst_4
    //   1094: invokeinterface nextTokenWithColon : (I)V
    //   1099: aload #7
    //   1101: astore #4
    //   1103: aload #8
    //   1105: astore #10
    //   1107: aload #15
    //   1109: invokeinterface token : ()I
    //   1114: iconst_4
    //   1115: if_icmpne -> 1314
    //   1118: aload #7
    //   1120: astore #4
    //   1122: aload #8
    //   1124: astore #10
    //   1126: aload #15
    //   1128: invokeinterface stringVal : ()Ljava/lang/String;
    //   1133: astore #11
    //   1135: aload #7
    //   1137: astore #4
    //   1139: aload #8
    //   1141: astore #10
    //   1143: aload #15
    //   1145: bipush #16
    //   1147: invokeinterface nextToken : (I)V
    //   1152: aload #7
    //   1154: astore #4
    //   1156: aload #8
    //   1158: astore #10
    //   1160: aload_2
    //   1161: instanceof java/lang/Class
    //   1164: ifeq -> 1255
    //   1167: aload #7
    //   1169: astore #4
    //   1171: aload #8
    //   1173: astore #10
    //   1175: aload #11
    //   1177: aload_2
    //   1178: checkcast java/lang/Class
    //   1181: invokevirtual getName : ()Ljava/lang/String;
    //   1184: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1187: ifeq -> 1255
    //   1190: aload #7
    //   1192: astore #11
    //   1194: aload #9
    //   1196: astore #13
    //   1198: aload #8
    //   1200: astore #14
    //   1202: aload #7
    //   1204: astore #4
    //   1206: aload #8
    //   1208: astore #10
    //   1210: aload #15
    //   1212: invokeinterface token : ()I
    //   1217: bipush #13
    //   1219: if_icmpne -> 1240
    //   1222: aload #7
    //   1224: astore #4
    //   1226: aload #8
    //   1228: astore #10
    //   1230: aload #15
    //   1232: invokeinterface nextToken : ()V
    //   1237: goto -> 1557
    //   1240: aload #11
    //   1242: astore #7
    //   1244: aload #13
    //   1246: astore #9
    //   1248: aload #14
    //   1250: astore #8
    //   1252: goto -> 297
    //   1255: aload #7
    //   1257: astore #4
    //   1259: aload #8
    //   1261: astore #10
    //   1263: aload #11
    //   1265: invokestatic loadClass : (Ljava/lang/String;)Ljava/lang/Class;
    //   1268: astore_2
    //   1269: aload #7
    //   1271: astore #4
    //   1273: aload #8
    //   1275: astore #10
    //   1277: aload_1
    //   1278: invokevirtual getConfig : ()Lcom/alibaba/fastjson/parser/ParserConfig;
    //   1281: aload_2
    //   1282: invokevirtual getDeserializer : (Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
    //   1285: aload_1
    //   1286: aload_2
    //   1287: aload_3
    //   1288: invokeinterface deserialze : (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;
    //   1293: astore_2
    //   1294: aload #8
    //   1296: ifnull -> 1306
    //   1299: aload #8
    //   1301: aload #7
    //   1303: invokevirtual setObject : (Ljava/lang/Object;)V
    //   1306: aload_1
    //   1307: aload #12
    //   1309: invokevirtual setContext : (Lcom/alibaba/fastjson/parser/ParseContext;)V
    //   1312: aload_2
    //   1313: areturn
    //   1314: aload #7
    //   1316: astore #4
    //   1318: aload #8
    //   1320: astore #10
    //   1322: new com/alibaba/fastjson/JSONException
    //   1325: astore_2
    //   1326: aload #7
    //   1328: astore #4
    //   1330: aload #8
    //   1332: astore #10
    //   1334: aload_2
    //   1335: ldc_w 'syntax error'
    //   1338: invokespecial <init> : (Ljava/lang/String;)V
    //   1341: aload #7
    //   1343: astore #4
    //   1345: aload #8
    //   1347: astore #10
    //   1349: aload_2
    //   1350: athrow
    //   1351: aload #7
    //   1353: astore #10
    //   1355: aload #9
    //   1357: astore #11
    //   1359: aload #8
    //   1361: astore #4
    //   1363: aload #7
    //   1365: ifnonnull -> 1472
    //   1368: aload #7
    //   1370: astore #10
    //   1372: aload #9
    //   1374: astore #11
    //   1376: aload #8
    //   1378: astore #4
    //   1380: aload #9
    //   1382: ifnonnull -> 1472
    //   1385: aload #7
    //   1387: astore #4
    //   1389: aload #8
    //   1391: astore #10
    //   1393: aload_0
    //   1394: aload_1
    //   1395: aload_2
    //   1396: invokevirtual createInstance : (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;)Ljava/lang/Object;
    //   1399: astore #7
    //   1401: aload #7
    //   1403: ifnonnull -> 1441
    //   1406: aload #7
    //   1408: astore #4
    //   1410: aload #8
    //   1412: astore #10
    //   1414: new java/util/HashMap
    //   1417: astore #9
    //   1419: aload #7
    //   1421: astore #4
    //   1423: aload #8
    //   1425: astore #10
    //   1427: aload #9
    //   1429: aload_0
    //   1430: getfield fieldDeserializers : Ljava/util/List;
    //   1433: invokeinterface size : ()I
    //   1438: invokespecial <init> : (I)V
    //   1441: aload #7
    //   1443: astore #4
    //   1445: aload #8
    //   1447: astore #10
    //   1449: aload_1
    //   1450: aload #12
    //   1452: aload #7
    //   1454: aload_3
    //   1455: invokevirtual setContext : (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
    //   1458: astore #8
    //   1460: aload #8
    //   1462: astore #4
    //   1464: aload #9
    //   1466: astore #11
    //   1468: aload #7
    //   1470: astore #10
    //   1472: aload_0
    //   1473: aload_1
    //   1474: aload #13
    //   1476: aload #10
    //   1478: aload_2
    //   1479: aload #11
    //   1481: invokevirtual parseField : (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;Ljava/util/Map;)Z
    //   1484: ifne -> 1509
    //   1487: aload #15
    //   1489: invokeinterface token : ()I
    //   1494: bipush #13
    //   1496: if_icmpne -> 2081
    //   1499: aload #15
    //   1501: invokeinterface nextToken : ()V
    //   1506: goto -> 1545
    //   1509: aload #15
    //   1511: invokeinterface token : ()I
    //   1516: bipush #16
    //   1518: if_icmpne -> 1524
    //   1521: goto -> 2081
    //   1524: aload #15
    //   1526: invokeinterface token : ()I
    //   1531: bipush #13
    //   1533: if_icmpne -> 2058
    //   1536: aload #15
    //   1538: bipush #16
    //   1540: invokeinterface nextToken : (I)V
    //   1545: aload #10
    //   1547: astore #7
    //   1549: aload #11
    //   1551: astore #9
    //   1553: aload #4
    //   1555: astore #8
    //   1557: aload #7
    //   1559: astore #4
    //   1561: aload #7
    //   1563: ifnonnull -> 2037
    //   1566: aload #9
    //   1568: ifnonnull -> 1632
    //   1571: aload #7
    //   1573: astore #4
    //   1575: aload #8
    //   1577: astore #10
    //   1579: aload_0
    //   1580: aload_1
    //   1581: aload_2
    //   1582: invokevirtual createInstance : (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;)Ljava/lang/Object;
    //   1585: astore #7
    //   1587: aload #8
    //   1589: astore_2
    //   1590: aload #8
    //   1592: ifnonnull -> 1613
    //   1595: aload #7
    //   1597: astore #4
    //   1599: aload #8
    //   1601: astore #10
    //   1603: aload_1
    //   1604: aload #12
    //   1606: aload #7
    //   1608: aload_3
    //   1609: invokevirtual setContext : (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
    //   1612: astore_2
    //   1613: aload_2
    //   1614: ifnull -> 1623
    //   1617: aload_2
    //   1618: aload #7
    //   1620: invokevirtual setObject : (Ljava/lang/Object;)V
    //   1623: aload_1
    //   1624: aload #12
    //   1626: invokevirtual setContext : (Lcom/alibaba/fastjson/parser/ParseContext;)V
    //   1629: aload #7
    //   1631: areturn
    //   1632: aload #7
    //   1634: astore #4
    //   1636: aload #8
    //   1638: astore #10
    //   1640: aload_0
    //   1641: getfield beanInfo : Lcom/alibaba/fastjson/util/DeserializeBeanInfo;
    //   1644: invokevirtual getFieldList : ()Ljava/util/List;
    //   1647: astore_3
    //   1648: aload #7
    //   1650: astore #4
    //   1652: aload #8
    //   1654: astore #10
    //   1656: aload_3
    //   1657: invokeinterface size : ()I
    //   1662: istore #6
    //   1664: aload #7
    //   1666: astore #4
    //   1668: aload #8
    //   1670: astore #10
    //   1672: iload #6
    //   1674: anewarray java/lang/Object
    //   1677: astore_2
    //   1678: iconst_0
    //   1679: istore #5
    //   1681: iload #5
    //   1683: iload #6
    //   1685: if_icmpge -> 1727
    //   1688: aload #7
    //   1690: astore #4
    //   1692: aload #8
    //   1694: astore #10
    //   1696: aload_2
    //   1697: iload #5
    //   1699: aload #9
    //   1701: aload_3
    //   1702: iload #5
    //   1704: invokeinterface get : (I)Ljava/lang/Object;
    //   1709: checkcast com/alibaba/fastjson/util/FieldInfo
    //   1712: invokevirtual getName : ()Ljava/lang/String;
    //   1715: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1720: aastore
    //   1721: iinc #5, 1
    //   1724: goto -> 1681
    //   1727: aload #7
    //   1729: astore #4
    //   1731: aload #8
    //   1733: astore #10
    //   1735: aload_0
    //   1736: getfield beanInfo : Lcom/alibaba/fastjson/util/DeserializeBeanInfo;
    //   1739: invokevirtual getCreatorConstructor : ()Ljava/lang/reflect/Constructor;
    //   1742: astore_3
    //   1743: aload_3
    //   1744: ifnull -> 1881
    //   1747: aload #7
    //   1749: astore #4
    //   1751: aload #8
    //   1753: astore #10
    //   1755: aload_0
    //   1756: getfield beanInfo : Lcom/alibaba/fastjson/util/DeserializeBeanInfo;
    //   1759: invokevirtual getCreatorConstructor : ()Ljava/lang/reflect/Constructor;
    //   1762: aload_2
    //   1763: invokevirtual newInstance : ([Ljava/lang/Object;)Ljava/lang/Object;
    //   1766: astore_2
    //   1767: aload_2
    //   1768: astore #4
    //   1770: goto -> 2037
    //   1773: astore_2
    //   1774: aload #7
    //   1776: astore #4
    //   1778: aload #8
    //   1780: astore #10
    //   1782: new com/alibaba/fastjson/JSONException
    //   1785: astore_3
    //   1786: aload #7
    //   1788: astore #4
    //   1790: aload #8
    //   1792: astore #10
    //   1794: new java/lang/StringBuilder
    //   1797: astore #9
    //   1799: aload #7
    //   1801: astore #4
    //   1803: aload #8
    //   1805: astore #10
    //   1807: aload #9
    //   1809: invokespecial <init> : ()V
    //   1812: aload #7
    //   1814: astore #4
    //   1816: aload #8
    //   1818: astore #10
    //   1820: aload #9
    //   1822: ldc_w 'create instance error, '
    //   1825: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1828: pop
    //   1829: aload #7
    //   1831: astore #4
    //   1833: aload #8
    //   1835: astore #10
    //   1837: aload #9
    //   1839: aload_0
    //   1840: getfield beanInfo : Lcom/alibaba/fastjson/util/DeserializeBeanInfo;
    //   1843: invokevirtual getCreatorConstructor : ()Ljava/lang/reflect/Constructor;
    //   1846: invokevirtual toGenericString : ()Ljava/lang/String;
    //   1849: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1852: pop
    //   1853: aload #7
    //   1855: astore #4
    //   1857: aload #8
    //   1859: astore #10
    //   1861: aload_3
    //   1862: aload #9
    //   1864: invokevirtual toString : ()Ljava/lang/String;
    //   1867: aload_2
    //   1868: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
    //   1871: aload #7
    //   1873: astore #4
    //   1875: aload #8
    //   1877: astore #10
    //   1879: aload_3
    //   1880: athrow
    //   1881: aload #7
    //   1883: astore #4
    //   1885: aload #8
    //   1887: astore #10
    //   1889: aload_0
    //   1890: getfield beanInfo : Lcom/alibaba/fastjson/util/DeserializeBeanInfo;
    //   1893: invokevirtual getFactoryMethod : ()Ljava/lang/reflect/Method;
    //   1896: astore_3
    //   1897: aload #7
    //   1899: astore #4
    //   1901: aload_3
    //   1902: ifnull -> 2037
    //   1905: aload #7
    //   1907: astore #4
    //   1909: aload #8
    //   1911: astore #10
    //   1913: aload_0
    //   1914: getfield beanInfo : Lcom/alibaba/fastjson/util/DeserializeBeanInfo;
    //   1917: invokevirtual getFactoryMethod : ()Ljava/lang/reflect/Method;
    //   1920: aconst_null
    //   1921: aload_2
    //   1922: invokevirtual invoke : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    //   1925: astore_2
    //   1926: aload_2
    //   1927: astore #4
    //   1929: goto -> 2037
    //   1932: astore #9
    //   1934: aload #7
    //   1936: astore #4
    //   1938: aload #8
    //   1940: astore #10
    //   1942: new com/alibaba/fastjson/JSONException
    //   1945: astore_2
    //   1946: aload #7
    //   1948: astore #4
    //   1950: aload #8
    //   1952: astore #10
    //   1954: new java/lang/StringBuilder
    //   1957: astore_3
    //   1958: aload #7
    //   1960: astore #4
    //   1962: aload #8
    //   1964: astore #10
    //   1966: aload_3
    //   1967: invokespecial <init> : ()V
    //   1970: aload #7
    //   1972: astore #4
    //   1974: aload #8
    //   1976: astore #10
    //   1978: aload_3
    //   1979: ldc_w 'create factory method error, '
    //   1982: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1985: pop
    //   1986: aload #7
    //   1988: astore #4
    //   1990: aload #8
    //   1992: astore #10
    //   1994: aload_3
    //   1995: aload_0
    //   1996: getfield beanInfo : Lcom/alibaba/fastjson/util/DeserializeBeanInfo;
    //   1999: invokevirtual getFactoryMethod : ()Ljava/lang/reflect/Method;
    //   2002: invokevirtual toString : ()Ljava/lang/String;
    //   2005: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   2008: pop
    //   2009: aload #7
    //   2011: astore #4
    //   2013: aload #8
    //   2015: astore #10
    //   2017: aload_2
    //   2018: aload_3
    //   2019: invokevirtual toString : ()Ljava/lang/String;
    //   2022: aload #9
    //   2024: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
    //   2027: aload #7
    //   2029: astore #4
    //   2031: aload #8
    //   2033: astore #10
    //   2035: aload_2
    //   2036: athrow
    //   2037: aload #8
    //   2039: ifnull -> 2049
    //   2042: aload #8
    //   2044: aload #4
    //   2046: invokevirtual setObject : (Ljava/lang/Object;)V
    //   2049: aload_1
    //   2050: aload #12
    //   2052: invokevirtual setContext : (Lcom/alibaba/fastjson/parser/ParseContext;)V
    //   2055: aload #4
    //   2057: areturn
    //   2058: aload #15
    //   2060: invokeinterface token : ()I
    //   2065: bipush #18
    //   2067: if_icmpeq -> 2096
    //   2070: aload #15
    //   2072: invokeinterface token : ()I
    //   2077: iconst_1
    //   2078: if_icmpeq -> 2096
    //   2081: aload #11
    //   2083: astore #13
    //   2085: aload #10
    //   2087: astore #11
    //   2089: aload #4
    //   2091: astore #14
    //   2093: goto -> 1240
    //   2096: new com/alibaba/fastjson/JSONException
    //   2099: astore_2
    //   2100: new java/lang/StringBuilder
    //   2103: astore_3
    //   2104: aload_3
    //   2105: invokespecial <init> : ()V
    //   2108: aload_3
    //   2109: ldc_w 'syntax error, unexpect token '
    //   2112: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   2115: pop
    //   2116: aload_3
    //   2117: aload #15
    //   2119: invokeinterface token : ()I
    //   2124: invokestatic name : (I)Ljava/lang/String;
    //   2127: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   2130: pop
    //   2131: aload_2
    //   2132: aload_3
    //   2133: invokevirtual toString : ()Ljava/lang/String;
    //   2136: invokespecial <init> : (Ljava/lang/String;)V
    //   2139: aload_2
    //   2140: athrow
    //   2141: astore_2
    //   2142: aload #4
    //   2144: astore_3
    //   2145: aload #10
    //   2147: astore #4
    //   2149: goto -> 2163
    //   2152: astore_2
    //   2153: aload #10
    //   2155: astore_3
    //   2156: goto -> 2163
    //   2159: astore_2
    //   2160: aload #7
    //   2162: astore_3
    //   2163: aload_3
    //   2164: ifnull -> 2173
    //   2167: aload_3
    //   2168: aload #4
    //   2170: invokevirtual setObject : (Ljava/lang/Object;)V
    //   2173: aload_1
    //   2174: aload #12
    //   2176: invokevirtual setContext : (Lcom/alibaba/fastjson/parser/ParseContext;)V
    //   2179: aload_2
    //   2180: athrow
    //   2181: aload_1
    //   2182: invokevirtual parse : ()Ljava/lang/Object;
    //   2185: areturn
    // Exception table:
    //   from	to	target	type
    //   82	103	2159	finally
    //   108	115	2159	finally
    //   129	160	2159	finally
    //   168	260	2159	finally
    //   260	274	2159	finally
    //   274	287	2159	finally
    //   305	318	2152	finally
    //   331	343	2152	finally
    //   351	360	2152	finally
    //   371	383	2152	finally
    //   391	401	2152	finally
    //   432	440	2152	finally
    //   448	459	2152	finally
    //   467	476	2152	finally
    //   484	495	2152	finally
    //   503	510	2152	finally
    //   521	532	2152	finally
    //   540	547	2152	finally
    //   555	563	2152	finally
    //   571	578	2152	finally
    //   589	593	2152	finally
    //   601	609	2152	finally
    //   617	622	2152	finally
    //   630	635	2152	finally
    //   646	657	2152	finally
    //   668	675	2152	finally
    //   683	688	2152	finally
    //   699	706	2152	finally
    //   714	720	2152	finally
    //   731	736	2152	finally
    //   744	752	2152	finally
    //   760	766	2152	finally
    //   774	779	2152	finally
    //   790	794	2152	finally
    //   802	810	2152	finally
    //   818	823	2152	finally
    //   831	836	2152	finally
    //   844	853	2152	finally
    //   861	873	2152	finally
    //   881	890	2152	finally
    //   898	908	2152	finally
    //   937	941	2152	finally
    //   949	956	2152	finally
    //   964	966	2152	finally
    //   974	978	2152	finally
    //   986	990	2152	finally
    //   998	1002	2152	finally
    //   1010	1018	2152	finally
    //   1026	1041	2152	finally
    //   1049	1057	2152	finally
    //   1065	1067	2152	finally
    //   1075	1083	2152	finally
    //   1091	1099	2152	finally
    //   1107	1118	2152	finally
    //   1126	1135	2152	finally
    //   1143	1152	2152	finally
    //   1160	1167	2152	finally
    //   1175	1190	2152	finally
    //   1210	1222	2152	finally
    //   1230	1237	2152	finally
    //   1263	1269	2152	finally
    //   1277	1294	2152	finally
    //   1322	1326	2152	finally
    //   1334	1341	2152	finally
    //   1349	1351	2152	finally
    //   1393	1401	2152	finally
    //   1414	1419	2152	finally
    //   1427	1441	2152	finally
    //   1449	1460	2152	finally
    //   1472	1506	2141	finally
    //   1509	1521	2141	finally
    //   1524	1545	2141	finally
    //   1579	1587	2152	finally
    //   1603	1613	2152	finally
    //   1640	1648	2152	finally
    //   1656	1664	2152	finally
    //   1672	1678	2152	finally
    //   1696	1721	2152	finally
    //   1735	1743	2152	finally
    //   1755	1767	1773	java/lang/Exception
    //   1755	1767	2152	finally
    //   1782	1786	2152	finally
    //   1794	1799	2152	finally
    //   1807	1812	2152	finally
    //   1820	1829	2152	finally
    //   1837	1853	2152	finally
    //   1861	1871	2152	finally
    //   1879	1881	2152	finally
    //   1889	1897	2152	finally
    //   1913	1926	1932	java/lang/Exception
    //   1913	1926	2152	finally
    //   1942	1946	2152	finally
    //   1954	1958	2152	finally
    //   1966	1970	2152	finally
    //   1978	1986	2152	finally
    //   1994	2009	2152	finally
    //   2017	2027	2152	finally
    //   2035	2037	2152	finally
    //   2058	2081	2141	finally
    //   2096	2141	2141	finally
  }
  
  public <T> T deserialzeArrayMapping(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject1, Object<?> paramObject2) {
    paramObject1 = paramDefaultJSONParser.getLexer();
    if (paramObject1.token() == 14) {
      Object object = createInstance(paramDefaultJSONParser, paramType);
      int i = this.sortedFieldDeserializers.size();
      for (byte b = 0; b < i; b++) {
        byte b1;
        if (b == i - 1) {
          b1 = 93;
        } else {
          b1 = 44;
        } 
        FieldDeserializer fieldDeserializer = this.sortedFieldDeserializers.get(b);
        paramObject2 = (Object<?>)fieldDeserializer.getFieldClass();
        if (paramObject2 == int.class) {
          fieldDeserializer.setValue(object, paramObject1.scanInt(b1));
        } else if (paramObject2 == String.class) {
          fieldDeserializer.setValue(object, paramObject1.scanString(b1));
        } else if (paramObject2 == long.class) {
          fieldDeserializer.setValue(object, paramObject1.scanLong(b1));
        } else if (paramObject2.isEnum()) {
          fieldDeserializer.setValue(object, paramObject1.scanEnum((Class)paramObject2, paramDefaultJSONParser.getSymbolTable(), b1));
        } else {
          paramObject1.nextToken(14);
          fieldDeserializer.setValue(object, paramDefaultJSONParser.parseObject(fieldDeserializer.getFieldType()));
          if (b1 == 93) {
            if (paramObject1.token() == 15) {
              paramObject1.nextToken(16);
            } else {
              throw new JSONException("syntax error");
            } 
          } else if (b1 == 44 && paramObject1.token() != 16) {
            throw new JSONException("syntax error");
          } 
        } 
      } 
      paramObject1.nextToken(16);
      return (T)object;
    } 
    throw new JSONException("error");
  }
  
  public int getFastMatchToken() {
    return 12;
  }
  
  public Map<String, FieldDeserializer> getFieldDeserializerMap() {
    return this.feildDeserializerMap;
  }
  
  public final boolean isSupportArrayToBean(JSONLexer paramJSONLexer) {
    return (Feature.isEnabled(this.beanInfo.getParserFeatures(), Feature.SupportArrayToBean) || paramJSONLexer.isEnabled(Feature.SupportArrayToBean));
  }
  
  void parseExtra(DefaultJSONParser paramDefaultJSONParser, Object paramObject, String paramString) {
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.isEnabled(Feature.IgnoreNotMatch)) {
      jSONLexer.nextTokenWithColon();
      Object object = FilterUtils.getExtratype(paramDefaultJSONParser, paramObject, paramString);
      if (object == null) {
        object = paramDefaultJSONParser.parse();
      } else {
        object = paramDefaultJSONParser.parseObject((Type)object);
      } 
      FilterUtils.processExtra(paramDefaultJSONParser, paramObject, paramString, object);
      return;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("setter not found, class ");
    stringBuilder.append(this.clazz.getName());
    stringBuilder.append(", property ");
    stringBuilder.append(paramString);
    throw new JSONException(stringBuilder.toString());
  }
  
  public boolean parseField(DefaultJSONParser paramDefaultJSONParser, String paramString, Object paramObject, Type paramType, Map<String, Object> paramMap) {
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    FieldDeserializer fieldDeserializer2 = this.feildDeserializerMap.get(paramString);
    FieldDeserializer fieldDeserializer1 = fieldDeserializer2;
    if (fieldDeserializer2 == null) {
      Iterator<Map.Entry> iterator = this.feildDeserializerMap.entrySet().iterator();
      while (true) {
        fieldDeserializer1 = fieldDeserializer2;
        if (iterator.hasNext()) {
          Map.Entry entry = iterator.next();
          if (((String)entry.getKey()).equalsIgnoreCase(paramString)) {
            fieldDeserializer1 = (FieldDeserializer)entry.getValue();
            break;
          } 
          continue;
        } 
        break;
      } 
    } 
    if (fieldDeserializer1 == null) {
      parseExtra(paramDefaultJSONParser, paramObject, paramString);
      return false;
    } 
    jSONLexer.nextTokenWithColon(fieldDeserializer1.getFastMatchToken());
    fieldDeserializer1.parseField(paramDefaultJSONParser, paramObject, paramType, paramMap);
    return true;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\JavaBeanDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */