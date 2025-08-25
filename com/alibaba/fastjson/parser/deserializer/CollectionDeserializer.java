package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class CollectionDeserializer implements ObjectDeserializer {
  public static final CollectionDeserializer instance = new CollectionDeserializer();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type<Object> paramType, Object paramObject) {
    // Byte code:
    //   0: aload_1
    //   1: invokevirtual getLexer : ()Lcom/alibaba/fastjson/parser/JSONLexer;
    //   4: invokeinterface token : ()I
    //   9: bipush #8
    //   11: if_icmpne -> 27
    //   14: aload_1
    //   15: invokevirtual getLexer : ()Lcom/alibaba/fastjson/parser/JSONLexer;
    //   18: bipush #16
    //   20: invokeinterface nextToken : (I)V
    //   25: aconst_null
    //   26: areturn
    //   27: aload_0
    //   28: aload_2
    //   29: invokevirtual getRawClass : (Ljava/lang/reflect/Type;)Ljava/lang/Class;
    //   32: astore #5
    //   34: aload #5
    //   36: ldc java/util/AbstractCollection
    //   38: if_acmpne -> 53
    //   41: new java/util/ArrayList
    //   44: dup
    //   45: invokespecial <init> : ()V
    //   48: astore #4
    //   50: goto -> 201
    //   53: aload #5
    //   55: ldc java/util/HashSet
    //   57: invokevirtual isAssignableFrom : (Ljava/lang/Class;)Z
    //   60: ifeq -> 75
    //   63: new java/util/HashSet
    //   66: dup
    //   67: invokespecial <init> : ()V
    //   70: astore #4
    //   72: goto -> 201
    //   75: aload #5
    //   77: ldc java/util/LinkedHashSet
    //   79: invokevirtual isAssignableFrom : (Ljava/lang/Class;)Z
    //   82: ifeq -> 97
    //   85: new java/util/LinkedHashSet
    //   88: dup
    //   89: invokespecial <init> : ()V
    //   92: astore #4
    //   94: goto -> 201
    //   97: aload #5
    //   99: ldc java/util/TreeSet
    //   101: invokevirtual isAssignableFrom : (Ljava/lang/Class;)Z
    //   104: ifeq -> 119
    //   107: new java/util/TreeSet
    //   110: dup
    //   111: invokespecial <init> : ()V
    //   114: astore #4
    //   116: goto -> 201
    //   119: aload #5
    //   121: ldc java/util/ArrayList
    //   123: invokevirtual isAssignableFrom : (Ljava/lang/Class;)Z
    //   126: ifeq -> 141
    //   129: new java/util/ArrayList
    //   132: dup
    //   133: invokespecial <init> : ()V
    //   136: astore #4
    //   138: goto -> 201
    //   141: aload #5
    //   143: ldc java/util/EnumSet
    //   145: invokevirtual isAssignableFrom : (Ljava/lang/Class;)Z
    //   148: ifeq -> 191
    //   151: aload_2
    //   152: instanceof java/lang/reflect/ParameterizedType
    //   155: ifeq -> 174
    //   158: aload_2
    //   159: checkcast java/lang/reflect/ParameterizedType
    //   162: invokeinterface getActualTypeArguments : ()[Ljava/lang/reflect/Type;
    //   167: iconst_0
    //   168: aaload
    //   169: astore #4
    //   171: goto -> 178
    //   174: ldc java/lang/Object
    //   176: astore #4
    //   178: aload #4
    //   180: checkcast java/lang/Class
    //   183: invokestatic noneOf : (Ljava/lang/Class;)Ljava/util/EnumSet;
    //   186: astore #4
    //   188: goto -> 201
    //   191: aload #5
    //   193: invokevirtual newInstance : ()Ljava/lang/Object;
    //   196: checkcast java/util/Collection
    //   199: astore #4
    //   201: aload_2
    //   202: instanceof java/lang/reflect/ParameterizedType
    //   205: ifeq -> 223
    //   208: aload_2
    //   209: checkcast java/lang/reflect/ParameterizedType
    //   212: invokeinterface getActualTypeArguments : ()[Ljava/lang/reflect/Type;
    //   217: iconst_0
    //   218: aaload
    //   219: astore_2
    //   220: goto -> 226
    //   223: ldc java/lang/Object
    //   225: astore_2
    //   226: aload_1
    //   227: aload_2
    //   228: aload #4
    //   230: aload_3
    //   231: invokevirtual parseArray : (Ljava/lang/reflect/Type;Ljava/util/Collection;Ljava/lang/Object;)V
    //   234: aload #4
    //   236: areturn
    //   237: astore_1
    //   238: new java/lang/StringBuilder
    //   241: dup
    //   242: invokespecial <init> : ()V
    //   245: astore_1
    //   246: aload_1
    //   247: ldc 'create instane error, class '
    //   249: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   252: pop
    //   253: aload_1
    //   254: aload #5
    //   256: invokevirtual getName : ()Ljava/lang/String;
    //   259: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   262: pop
    //   263: new com/alibaba/fastjson/JSONException
    //   266: dup
    //   267: aload_1
    //   268: invokevirtual toString : ()Ljava/lang/String;
    //   271: invokespecial <init> : (Ljava/lang/String;)V
    //   274: athrow
    // Exception table:
    //   from	to	target	type
    //   191	201	237	java/lang/Exception
  }
  
  public int getFastMatchToken() {
    return 14;
  }
  
  public Class<?> getRawClass(Type paramType) {
    if (paramType instanceof Class)
      return (Class)paramType; 
    if (paramType instanceof ParameterizedType)
      return getRawClass(((ParameterizedType)paramType).getRawType()); 
    throw new JSONException("TODO");
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\CollectionDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */