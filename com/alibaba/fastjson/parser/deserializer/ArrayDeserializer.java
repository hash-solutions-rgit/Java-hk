package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Collection;

public class ArrayDeserializer implements ObjectDeserializer {
  public static final ArrayDeserializer instance = new ArrayDeserializer();
  
  private <T> T toObjectArray(DefaultJSONParser paramDefaultJSONParser, Class<?> paramClass, JSONArray paramJSONArray) {
    // Byte code:
    //   0: aload_3
    //   1: ifnonnull -> 6
    //   4: aconst_null
    //   5: areturn
    //   6: aload_3
    //   7: invokevirtual size : ()I
    //   10: istore #7
    //   12: aload_2
    //   13: iload #7
    //   15: invokestatic newInstance : (Ljava/lang/Class;I)Ljava/lang/Object;
    //   18: astore #12
    //   20: iconst_0
    //   21: istore #4
    //   23: iload #4
    //   25: iload #7
    //   27: if_icmpge -> 223
    //   30: aload_3
    //   31: iload #4
    //   33: invokevirtual get : (I)Ljava/lang/Object;
    //   36: astore #11
    //   38: aload #11
    //   40: aload_3
    //   41: if_acmpne -> 56
    //   44: aload #12
    //   46: iload #4
    //   48: aload #12
    //   50: invokestatic set : (Ljava/lang/Object;ILjava/lang/Object;)V
    //   53: goto -> 217
    //   56: aload_2
    //   57: invokevirtual isArray : ()Z
    //   60: ifeq -> 104
    //   63: aload_2
    //   64: aload #11
    //   66: invokevirtual isInstance : (Ljava/lang/Object;)Z
    //   69: ifeq -> 79
    //   72: aload #11
    //   74: astore #9
    //   76: goto -> 92
    //   79: aload_0
    //   80: aload_1
    //   81: aload_2
    //   82: aload #11
    //   84: checkcast com/alibaba/fastjson/JSONArray
    //   87: invokespecial toObjectArray : (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/Class;Lcom/alibaba/fastjson/JSONArray;)Ljava/lang/Object;
    //   90: astore #9
    //   92: aload #12
    //   94: iload #4
    //   96: aload #9
    //   98: invokestatic set : (Ljava/lang/Object;ILjava/lang/Object;)V
    //   101: goto -> 217
    //   104: aload #11
    //   106: instanceof com/alibaba/fastjson/JSONArray
    //   109: ifeq -> 184
    //   112: aload #11
    //   114: checkcast com/alibaba/fastjson/JSONArray
    //   117: astore #9
    //   119: aload #9
    //   121: invokevirtual size : ()I
    //   124: istore #8
    //   126: iconst_0
    //   127: istore #5
    //   129: iconst_0
    //   130: istore #6
    //   132: iload #5
    //   134: iload #8
    //   136: if_icmpge -> 169
    //   139: aload #9
    //   141: iload #5
    //   143: invokevirtual get : (I)Ljava/lang/Object;
    //   146: aload_3
    //   147: if_acmpne -> 163
    //   150: aload #9
    //   152: iload #4
    //   154: aload #12
    //   156: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   159: pop
    //   160: iconst_1
    //   161: istore #6
    //   163: iinc #5, 1
    //   166: goto -> 132
    //   169: iload #6
    //   171: ifeq -> 184
    //   174: aload #9
    //   176: invokevirtual toArray : ()[Ljava/lang/Object;
    //   179: astore #9
    //   181: goto -> 187
    //   184: aconst_null
    //   185: astore #9
    //   187: aload #9
    //   189: astore #10
    //   191: aload #9
    //   193: ifnonnull -> 208
    //   196: aload #11
    //   198: aload_2
    //   199: aload_1
    //   200: invokevirtual getConfig : ()Lcom/alibaba/fastjson/parser/ParserConfig;
    //   203: invokestatic cast : (Ljava/lang/Object;Ljava/lang/Class;Lcom/alibaba/fastjson/parser/ParserConfig;)Ljava/lang/Object;
    //   206: astore #10
    //   208: aload #12
    //   210: iload #4
    //   212: aload #10
    //   214: invokestatic set : (Ljava/lang/Object;ILjava/lang/Object;)V
    //   217: iinc #4, 1
    //   220: goto -> 23
    //   223: aload_3
    //   224: aload #12
    //   226: invokevirtual setRelatedArray : (Ljava/lang/Object;)V
    //   229: aload_3
    //   230: aload_2
    //   231: invokevirtual setComponentType : (Ljava/lang/reflect/Type;)V
    //   234: aload #12
    //   236: areturn
  }
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type<Object> paramType, Object paramObject) {
    byte[] arrayOfByte;
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    int i = jSONLexer.token();
    Type<Object> type1 = null;
    Type<Object> type2 = null;
    if (i == 8) {
      jSONLexer.nextToken(16);
      return null;
    } 
    if (jSONLexer.token() == 4) {
      arrayOfByte = jSONLexer.bytesValue();
      jSONLexer.nextToken(16);
      return (T)arrayOfByte;
    } 
    if (paramType instanceof GenericArrayType) {
      paramType = ((GenericArrayType)paramType).getGenericComponentType();
      if (paramType instanceof TypeVariable) {
        TypeVariable typeVariable = (TypeVariable)paramType;
        paramType = arrayOfByte.getContext().getType();
        if (paramType instanceof ParameterizedType) {
          ParameterizedType parameterizedType = (ParameterizedType)paramType;
          paramType = parameterizedType.getRawType();
          if (paramType instanceof Class) {
            TypeVariable[] arrayOfTypeVariable = ((Class)paramType).getTypeParameters();
            i = 0;
            paramType = type2;
            while (true) {
              type1 = paramType;
              if (i < arrayOfTypeVariable.length) {
                if (arrayOfTypeVariable[i].getName().equals(typeVariable.getName()))
                  paramType = parameterizedType.getActualTypeArguments()[i]; 
                i++;
                continue;
              } 
              break;
            } 
          } 
          if (type1 instanceof Class) {
            paramType = type1;
          } else {
            paramType = Object.class;
          } 
        } else {
          paramType = Object.class;
        } 
      } else {
        paramType = paramType;
      } 
    } else {
      paramType = ((Class)paramType).getComponentType();
    } 
    JSONArray jSONArray = new JSONArray();
    arrayOfByte.parseArray(paramType, (Collection)jSONArray, paramObject);
    return toObjectArray((DefaultJSONParser)arrayOfByte, (Class<?>)paramType, jSONArray);
  }
  
  public int getFastMatchToken() {
    return 14;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\ArrayDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */