package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public class ArrayListTypeFieldDeserializer extends FieldDeserializer {
  private ObjectDeserializer deserializer;
  
  private int itemFastMatchToken;
  
  private final Type itemType;
  
  public ArrayListTypeFieldDeserializer(ParserConfig paramParserConfig, Class<?> paramClass, FieldInfo paramFieldInfo) {
    super(paramClass, paramFieldInfo);
    if (getFieldType() instanceof ParameterizedType) {
      this.itemType = ((ParameterizedType)getFieldType()).getActualTypeArguments()[0];
    } else {
      this.itemType = Object.class;
    } 
  }
  
  public int getFastMatchToken() {
    return 14;
  }
  
  public final void parseArray(DefaultJSONParser paramDefaultJSONParser, Type paramType, Collection paramCollection) {
    // Byte code:
    //   0: aload_0
    //   1: getfield itemType : Ljava/lang/reflect/Type;
    //   4: astore #11
    //   6: aload_0
    //   7: getfield deserializer : Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
    //   10: astore #10
    //   12: aload #11
    //   14: instanceof java/lang/reflect/TypeVariable
    //   17: istore #7
    //   19: iconst_0
    //   20: istore #5
    //   22: aload #11
    //   24: astore #9
    //   26: aload #10
    //   28: astore #8
    //   30: iload #7
    //   32: ifeq -> 213
    //   35: aload #11
    //   37: astore #9
    //   39: aload #10
    //   41: astore #8
    //   43: aload_2
    //   44: instanceof java/lang/reflect/ParameterizedType
    //   47: ifeq -> 213
    //   50: aload #11
    //   52: checkcast java/lang/reflect/TypeVariable
    //   55: astore #9
    //   57: aload_2
    //   58: checkcast java/lang/reflect/ParameterizedType
    //   61: astore #12
    //   63: aconst_null
    //   64: astore #8
    //   66: aload #12
    //   68: invokeinterface getRawType : ()Ljava/lang/reflect/Type;
    //   73: instanceof java/lang/Class
    //   76: ifeq -> 91
    //   79: aload #12
    //   81: invokeinterface getRawType : ()Ljava/lang/reflect/Type;
    //   86: checkcast java/lang/Class
    //   89: astore #8
    //   91: aload #8
    //   93: ifnull -> 149
    //   96: aload #8
    //   98: invokevirtual getTypeParameters : ()[Ljava/lang/reflect/TypeVariable;
    //   101: arraylength
    //   102: istore #6
    //   104: iconst_0
    //   105: istore #4
    //   107: iload #4
    //   109: iload #6
    //   111: if_icmpge -> 149
    //   114: aload #8
    //   116: invokevirtual getTypeParameters : ()[Ljava/lang/reflect/TypeVariable;
    //   119: iload #4
    //   121: aaload
    //   122: invokeinterface getName : ()Ljava/lang/String;
    //   127: aload #9
    //   129: invokeinterface getName : ()Ljava/lang/String;
    //   134: invokevirtual equals : (Ljava/lang/Object;)Z
    //   137: ifeq -> 143
    //   140: goto -> 152
    //   143: iinc #4, 1
    //   146: goto -> 107
    //   149: iconst_m1
    //   150: istore #4
    //   152: aload #11
    //   154: astore #9
    //   156: aload #10
    //   158: astore #8
    //   160: iload #4
    //   162: iconst_m1
    //   163: if_icmpeq -> 213
    //   166: aload #12
    //   168: invokeinterface getActualTypeArguments : ()[Ljava/lang/reflect/Type;
    //   173: iload #4
    //   175: aaload
    //   176: astore #11
    //   178: aload #11
    //   180: astore #9
    //   182: aload #10
    //   184: astore #8
    //   186: aload #11
    //   188: aload_0
    //   189: getfield itemType : Ljava/lang/reflect/Type;
    //   192: invokevirtual equals : (Ljava/lang/Object;)Z
    //   195: ifne -> 213
    //   198: aload_1
    //   199: invokevirtual getConfig : ()Lcom/alibaba/fastjson/parser/ParserConfig;
    //   202: aload #11
    //   204: invokevirtual getDeserializer : (Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
    //   207: astore #8
    //   209: aload #11
    //   211: astore #9
    //   213: aload_1
    //   214: invokevirtual getLexer : ()Lcom/alibaba/fastjson/parser/JSONLexer;
    //   217: astore #10
    //   219: aload #10
    //   221: invokeinterface token : ()I
    //   226: bipush #14
    //   228: if_icmpeq -> 313
    //   231: new java/lang/StringBuilder
    //   234: dup
    //   235: invokespecial <init> : ()V
    //   238: astore_1
    //   239: aload_1
    //   240: ldc 'exepct '[', but '
    //   242: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   245: pop
    //   246: aload_1
    //   247: aload #10
    //   249: invokeinterface token : ()I
    //   254: invokestatic name : (I)Ljava/lang/String;
    //   257: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   260: pop
    //   261: aload_1
    //   262: invokevirtual toString : ()Ljava/lang/String;
    //   265: astore_3
    //   266: aload_3
    //   267: astore_1
    //   268: aload_2
    //   269: ifnull -> 304
    //   272: new java/lang/StringBuilder
    //   275: dup
    //   276: invokespecial <init> : ()V
    //   279: astore_1
    //   280: aload_1
    //   281: aload_3
    //   282: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   285: pop
    //   286: aload_1
    //   287: ldc ', type : '
    //   289: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   292: pop
    //   293: aload_1
    //   294: aload_2
    //   295: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   298: pop
    //   299: aload_1
    //   300: invokevirtual toString : ()Ljava/lang/String;
    //   303: astore_1
    //   304: new com/alibaba/fastjson/JSONException
    //   307: dup
    //   308: aload_1
    //   309: invokespecial <init> : (Ljava/lang/String;)V
    //   312: athrow
    //   313: aload #8
    //   315: astore_2
    //   316: aload #8
    //   318: ifnonnull -> 346
    //   321: aload_1
    //   322: invokevirtual getConfig : ()Lcom/alibaba/fastjson/parser/ParserConfig;
    //   325: aload #9
    //   327: invokevirtual getDeserializer : (Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
    //   330: astore_2
    //   331: aload_0
    //   332: aload_2
    //   333: putfield deserializer : Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
    //   336: aload_0
    //   337: aload_2
    //   338: invokeinterface getFastMatchToken : ()I
    //   343: putfield itemFastMatchToken : I
    //   346: aload #10
    //   348: aload_0
    //   349: getfield itemFastMatchToken : I
    //   352: invokeinterface nextToken : (I)V
    //   357: iload #5
    //   359: istore #4
    //   361: aload #10
    //   363: getstatic com/alibaba/fastjson/parser/Feature.AllowArbitraryCommas : Lcom/alibaba/fastjson/parser/Feature;
    //   366: invokeinterface isEnabled : (Lcom/alibaba/fastjson/parser/Feature;)Z
    //   371: ifeq -> 396
    //   374: aload #10
    //   376: invokeinterface token : ()I
    //   381: bipush #16
    //   383: if_icmpne -> 396
    //   386: aload #10
    //   388: invokeinterface nextToken : ()V
    //   393: goto -> 374
    //   396: aload #10
    //   398: invokeinterface token : ()I
    //   403: bipush #15
    //   405: if_icmpne -> 418
    //   408: aload #10
    //   410: bipush #16
    //   412: invokeinterface nextToken : (I)V
    //   417: return
    //   418: aload_3
    //   419: aload_2
    //   420: aload_1
    //   421: aload #9
    //   423: iload #4
    //   425: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   428: invokeinterface deserialze : (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;
    //   433: invokeinterface add : (Ljava/lang/Object;)Z
    //   438: pop
    //   439: aload_1
    //   440: aload_3
    //   441: invokevirtual checkListResolve : (Ljava/util/Collection;)V
    //   444: aload #10
    //   446: invokeinterface token : ()I
    //   451: bipush #16
    //   453: if_icmpne -> 467
    //   456: aload #10
    //   458: aload_0
    //   459: getfield itemFastMatchToken : I
    //   462: invokeinterface nextToken : (I)V
    //   467: iinc #4, 1
    //   470: goto -> 361
  }
  
  public void parseField(DefaultJSONParser paramDefaultJSONParser, Object paramObject, Type paramType, Map<String, Object> paramMap) {
    if (paramDefaultJSONParser.getLexer().token() == 8) {
      setValue(paramObject, (String)null);
      return;
    } 
    ArrayList arrayList = new ArrayList();
    ParseContext parseContext = paramDefaultJSONParser.getContext();
    paramDefaultJSONParser.setContext(parseContext, paramObject, this.fieldInfo.getName());
    parseArray(paramDefaultJSONParser, paramType, arrayList);
    paramDefaultJSONParser.setContext(parseContext);
    if (paramObject == null) {
      paramMap.put(this.fieldInfo.getName(), arrayList);
    } else {
      setValue(paramObject, arrayList);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\ArrayListTypeFieldDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */