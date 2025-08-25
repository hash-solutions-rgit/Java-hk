package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.deserializer.CollectionResolveFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ListResolveFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.MapResolveFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.LongCodec;
import com.alibaba.fastjson.serializer.StringCodec;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.Closeable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class DefaultJSONParser extends AbstractJSONParser implements Closeable {
  public static final int NONE = 0;
  
  public static final int NeedToResolve = 1;
  
  public static final int TypeNameRedirect = 2;
  
  private static final Set<Class<?>> primitiveClasses;
  
  protected ParserConfig config;
  
  protected ParseContext context;
  
  private ParseContext[] contextArray = new ParseContext[8];
  
  private int contextArrayIndex = 0;
  
  private DateFormat dateFormat;
  
  private String dateFormatPattern = JSON.DEFFAULT_DATE_FORMAT;
  
  private List<ExtraProcessor> extraProcessors = null;
  
  private List<ExtraTypeProvider> extraTypeProviders = null;
  
  protected final Object input;
  
  protected final JSONLexer lexer;
  
  private int resolveStatus = 0;
  
  private List<ResolveTask> resolveTaskList;
  
  protected final SymbolTable symbolTable;
  
  static {
    HashSet<Class<?>> hashSet = new HashSet();
    primitiveClasses = hashSet;
    hashSet.add(boolean.class);
    hashSet.add(byte.class);
    hashSet.add(short.class);
    hashSet.add(int.class);
    hashSet.add(long.class);
    hashSet.add(float.class);
    hashSet.add(double.class);
    hashSet.add(Boolean.class);
    hashSet.add(Byte.class);
    hashSet.add(Short.class);
    hashSet.add(Integer.class);
    hashSet.add(Long.class);
    hashSet.add(Float.class);
    hashSet.add(Double.class);
    hashSet.add(BigInteger.class);
    hashSet.add(BigDecimal.class);
    hashSet.add(String.class);
  }
  
  public DefaultJSONParser(JSONLexer paramJSONLexer) {
    this(paramJSONLexer, ParserConfig.getGlobalInstance());
  }
  
  public DefaultJSONParser(JSONLexer paramJSONLexer, ParserConfig paramParserConfig) {
    this((Object)null, paramJSONLexer, paramParserConfig);
  }
  
  public DefaultJSONParser(Object paramObject, JSONLexer paramJSONLexer, ParserConfig paramParserConfig) {
    this.lexer = paramJSONLexer;
    this.input = paramObject;
    this.config = paramParserConfig;
    this.symbolTable = paramParserConfig.getSymbolTable();
    paramJSONLexer.nextToken(12);
  }
  
  public DefaultJSONParser(String paramString) {
    this(paramString, ParserConfig.getGlobalInstance(), JSON.DEFAULT_PARSER_FEATURE);
  }
  
  public DefaultJSONParser(String paramString, ParserConfig paramParserConfig) {
    this(paramString, new JSONScanner(paramString, JSON.DEFAULT_PARSER_FEATURE), paramParserConfig);
  }
  
  public DefaultJSONParser(String paramString, ParserConfig paramParserConfig, int paramInt) {
    this(paramString, new JSONScanner(paramString, paramInt), paramParserConfig);
  }
  
  public DefaultJSONParser(char[] paramArrayOfchar, int paramInt1, ParserConfig paramParserConfig, int paramInt2) {
    this(paramArrayOfchar, new JSONScanner(paramArrayOfchar, paramInt1, paramInt2), paramParserConfig);
  }
  
  private void addContext(ParseContext paramParseContext) {
    int i = this.contextArrayIndex;
    this.contextArrayIndex = i + 1;
    ParseContext[] arrayOfParseContext = this.contextArray;
    if (i >= arrayOfParseContext.length) {
      ParseContext[] arrayOfParseContext1 = new ParseContext[arrayOfParseContext.length * 3 / 2];
      System.arraycopy(arrayOfParseContext, 0, arrayOfParseContext1, 0, arrayOfParseContext.length);
      this.contextArray = arrayOfParseContext1;
    } 
    this.contextArray[i] = paramParseContext;
  }
  
  public final void accept(int paramInt) {
    JSONLexer jSONLexer = getLexer();
    if (jSONLexer.token() == paramInt) {
      jSONLexer.nextToken();
      return;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("syntax error, expect ");
    stringBuilder.append(JSONToken.name(paramInt));
    stringBuilder.append(", actual ");
    stringBuilder.append(JSONToken.name(jSONLexer.token()));
    throw new JSONException(stringBuilder.toString());
  }
  
  public final void accept(int paramInt1, int paramInt2) {
    JSONLexer jSONLexer = getLexer();
    if (jSONLexer.token() == paramInt1) {
      jSONLexer.nextToken(paramInt2);
      return;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("syntax error, expect ");
    stringBuilder.append(JSONToken.name(paramInt1));
    stringBuilder.append(", actual ");
    stringBuilder.append(JSONToken.name(jSONLexer.token()));
    throw new JSONException(stringBuilder.toString());
  }
  
  public void addResolveTask(ResolveTask paramResolveTask) {
    if (this.resolveTaskList == null)
      this.resolveTaskList = new ArrayList<ResolveTask>(2); 
    this.resolveTaskList.add(paramResolveTask);
  }
  
  public void checkListResolve(Collection paramCollection) {
    if (this.resolveStatus == 1)
      if (paramCollection instanceof List) {
        int i = paramCollection.size();
        paramCollection = paramCollection;
        ResolveTask resolveTask = getLastResolveTask();
        resolveTask.setFieldDeserializer((FieldDeserializer)new ListResolveFieldDeserializer(this, (List)paramCollection, i - 1));
        resolveTask.setOwnerContext(this.context);
        setResolveStatus(0);
      } else {
        ResolveTask resolveTask = getLastResolveTask();
        resolveTask.setFieldDeserializer((FieldDeserializer)new CollectionResolveFieldDeserializer(this, paramCollection));
        resolveTask.setOwnerContext(this.context);
        setResolveStatus(0);
      }  
  }
  
  public void checkMapResolve(Map paramMap, String paramString) {
    if (this.resolveStatus == 1) {
      MapResolveFieldDeserializer mapResolveFieldDeserializer = new MapResolveFieldDeserializer(paramMap, paramString);
      ResolveTask resolveTask = getLastResolveTask();
      resolveTask.setFieldDeserializer((FieldDeserializer)mapResolveFieldDeserializer);
      resolveTask.setOwnerContext(this.context);
      setResolveStatus(0);
    } 
  }
  
  public void close() {
    JSONLexer jSONLexer = getLexer();
    try {
      if (!isEnabled(Feature.AutoCloseSource) || jSONLexer.token() == 20)
        return; 
      JSONException jSONException = new JSONException();
      StringBuilder stringBuilder = new StringBuilder();
      this();
      stringBuilder.append("not close json text, token : ");
      stringBuilder.append(JSONToken.name(jSONLexer.token()));
      this(stringBuilder.toString());
      throw jSONException;
    } finally {
      jSONLexer.close();
    } 
  }
  
  public void config(Feature paramFeature, boolean paramBoolean) {
    getLexer().config(paramFeature, paramBoolean);
  }
  
  public ParserConfig getConfig() {
    return this.config;
  }
  
  public ParseContext getContext() {
    return this.context;
  }
  
  public String getDateFomartPattern() {
    return this.dateFormatPattern;
  }
  
  public DateFormat getDateFormat() {
    if (this.dateFormat == null)
      this.dateFormat = new SimpleDateFormat(this.dateFormatPattern); 
    return this.dateFormat;
  }
  
  public List<ExtraProcessor> getExtraProcessors() {
    if (this.extraProcessors == null)
      this.extraProcessors = new ArrayList<ExtraProcessor>(2); 
    return this.extraProcessors;
  }
  
  public List<ExtraProcessor> getExtraProcessorsDirect() {
    return this.extraProcessors;
  }
  
  public List<ExtraTypeProvider> getExtraTypeProviders() {
    if (this.extraTypeProviders == null)
      this.extraTypeProviders = new ArrayList<ExtraTypeProvider>(2); 
    return this.extraTypeProviders;
  }
  
  public List<ExtraTypeProvider> getExtraTypeProvidersDirect() {
    return this.extraTypeProviders;
  }
  
  public String getInput() {
    Object object = this.input;
    return (object instanceof char[]) ? new String((char[])this.input) : object.toString();
  }
  
  public ResolveTask getLastResolveTask() {
    List<ResolveTask> list = this.resolveTaskList;
    return list.get(list.size() - 1);
  }
  
  public JSONLexer getLexer() {
    return this.lexer;
  }
  
  public Object getObject(String paramString) {
    for (byte b = 0; b < this.contextArrayIndex; b++) {
      if (paramString.equals(this.contextArray[b].getPath()))
        return this.contextArray[b].getObject(); 
    } 
    return null;
  }
  
  public int getResolveStatus() {
    return this.resolveStatus;
  }
  
  public SymbolTable getSymbolTable() {
    return this.symbolTable;
  }
  
  public void handleResovleTask(Object<ResolveTask> paramObject) {
    paramObject = (Object<ResolveTask>)this.resolveTaskList;
    if (paramObject == null)
      return; 
    int i = paramObject.size();
    for (byte b = 0; b < i; b++) {
      ResolveTask resolveTask = this.resolveTaskList.get(b);
      FieldDeserializer fieldDeserializer = resolveTask.getFieldDeserializer();
      if (fieldDeserializer != null) {
        Object object;
        paramObject = null;
        if (resolveTask.getOwnerContext() != null)
          paramObject = (Object<ResolveTask>)resolveTask.getOwnerContext().getObject(); 
        String str = resolveTask.getReferenceValue();
        if (str.startsWith("$")) {
          object = getObject(str);
        } else {
          object = object.getContext().getObject();
        } 
        fieldDeserializer.setValue(paramObject, object);
      } 
    } 
  }
  
  public boolean isEnabled(Feature paramFeature) {
    return getLexer().isEnabled(paramFeature);
  }
  
  public Object parse() {
    return parse(null);
  }
  
  public Object parse(Object paramObject) {
    JSONLexer jSONLexer = getLexer();
    int i = jSONLexer.token();
    if (i != 2) {
      if (i != 3) {
        JSONArray jSONArray;
        if (i != 4) {
          if (i != 12) {
            if (i != 14) {
              TreeSet treeSet;
              HashSet hashSet;
              switch (i) {
                default:
                  switch (i) {
                    default:
                      paramObject = new StringBuilder();
                      paramObject.append("syntax error, pos ");
                      paramObject.append(jSONLexer.getBufferPosition());
                      throw new JSONException(paramObject.toString());
                    case 23:
                      jSONLexer.nextToken();
                      return null;
                    case 22:
                      jSONLexer.nextToken();
                      treeSet = new TreeSet();
                      parseArray(treeSet, paramObject);
                      return treeSet;
                    case 21:
                      treeSet.nextToken();
                      hashSet = new HashSet();
                      parseArray(hashSet, paramObject);
                      return hashSet;
                    case 20:
                      break;
                  } 
                  if (hashSet.isBlankInput())
                    return null; 
                  paramObject = new StringBuilder();
                  paramObject.append("unterminated json string, pos ");
                  paramObject.append(hashSet.getBufferPosition());
                  throw new JSONException(paramObject.toString());
                case 9:
                  hashSet.nextToken(18);
                  if (hashSet.token() == 18) {
                    hashSet.nextToken(10);
                    accept(10);
                    long l = hashSet.integerValue().longValue();
                    accept(2);
                    accept(11);
                    return new Date(l);
                  } 
                  throw new JSONException("syntax error");
                case 8:
                  hashSet.nextToken();
                  return null;
                case 7:
                  hashSet.nextToken();
                  return Boolean.FALSE;
                case 6:
                  break;
              } 
              hashSet.nextToken();
              return Boolean.TRUE;
            } 
            jSONArray = new JSONArray();
            parseArray((Collection)jSONArray, paramObject);
            return jSONArray;
          } 
          return parseObject((Map)new JSONObject(), paramObject);
        } 
        String str = jSONArray.stringVal();
        jSONArray.nextToken(16);
        if (jSONArray.isEnabled(Feature.AllowISO8601DateFormat)) {
          paramObject = new JSONScanner(str);
          try {
            if (paramObject.scanISO8601DateIfMatch())
              return paramObject.getCalendar().getTime(); 
          } finally {
            paramObject.close();
          } 
        } 
        return str;
      } 
      paramObject = jSONLexer.decimalValue(isEnabled(Feature.UseBigDecimal));
      jSONLexer.nextToken();
      return paramObject;
    } 
    paramObject = jSONLexer.integerValue();
    jSONLexer.nextToken();
    return paramObject;
  }
  
  public <T> List<T> parseArray(Class<T> paramClass) {
    ArrayList<T> arrayList = new ArrayList();
    parseArray(paramClass, arrayList);
    return arrayList;
  }
  
  public void parseArray(Class<?> paramClass, Collection paramCollection) {
    parseArray(paramClass, paramCollection);
  }
  
  public void parseArray(Type paramType, Collection paramCollection) {
    parseArray(paramType, paramCollection, null);
  }
  
  public void parseArray(Type paramType, Collection<Object> paramCollection, Object paramObject) {
    if (this.lexer.token() == 21 || this.lexer.token() == 22)
      this.lexer.nextToken(); 
    if (this.lexer.token() == 14) {
      ObjectDeserializer objectDeserializer;
      if (int.class == paramType) {
        IntegerCodec integerCodec = IntegerCodec.instance;
        this.lexer.nextToken(2);
      } else if (String.class == paramType) {
        StringCodec stringCodec = StringCodec.instance;
        this.lexer.nextToken(4);
      } else {
        objectDeserializer = this.config.getDeserializer(paramType);
        this.lexer.nextToken(objectDeserializer.getFastMatchToken());
      } 
      ParseContext parseContext = getContext();
      setContext(paramCollection, paramObject);
      byte b = 0;
      try {
        while (true) {
          if (isEnabled(Feature.AllowArbitraryCommas))
            while (this.lexer.token() == 16)
              this.lexer.nextToken();  
          int i = this.lexer.token();
          if (i == 15) {
            setContext(parseContext);
            return;
          } 
          Class<int> clazz = int.class;
          Object object = null;
          paramObject = null;
          if (clazz == paramType) {
            paramCollection.add(IntegerCodec.instance.deserialze(this, null, null));
          } else if (String.class == paramType) {
            if (this.lexer.token() == 4) {
              paramObject = this.lexer.stringVal();
              this.lexer.nextToken(16);
            } else {
              object = parse();
              if (object != null)
                paramObject = object.toString(); 
            } 
            paramCollection.add(paramObject);
          } else {
            if (this.lexer.token() == 8) {
              this.lexer.nextToken();
              paramObject = object;
            } else {
              paramObject = objectDeserializer.deserialze(this, paramType, Integer.valueOf(b));
            } 
            paramCollection.add(paramObject);
            checkListResolve(paramCollection);
          } 
          if (this.lexer.token() == 16)
            this.lexer.nextToken(objectDeserializer.getFastMatchToken()); 
          b++;
        } 
      } finally {
        setContext(parseContext);
      } 
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("exepct '[', but ");
    stringBuilder.append(JSONToken.name(this.lexer.token()));
    throw new JSONException(stringBuilder.toString());
  }
  
  public final void parseArray(Collection paramCollection) {
    parseArray(paramCollection, (Object)null);
  }
  
  public final void parseArray(Collection paramCollection, Object paramObject) {
    JSONLexer jSONLexer = getLexer();
    if (jSONLexer.token() == 21 || jSONLexer.token() == 22)
      jSONLexer.nextToken(); 
    if (jSONLexer.token() == 14) {
      jSONLexer.nextToken(4);
      ParseContext parseContext = getContext();
      setContext(paramCollection, paramObject);
      byte b = 0;
      try {
        while (true) {
          JSONException<Object> jSONException;
          if (isEnabled(Feature.AllowArbitraryCommas))
            while (jSONLexer.token() == 16)
              jSONLexer.nextToken();  
          int i = jSONLexer.token();
          paramObject = null;
          if (i != 2) {
            if (i != 3) {
              if (i != 4) {
                if (i != 6) {
                  if (i != 7) {
                    if (i != 8) {
                      if (i != 12) {
                        if (i != 20) {
                          if (i != 23) {
                            if (i != 14) {
                              if (i != 15) {
                                paramObject = parse();
                              } else {
                                jSONLexer.nextToken(16);
                                return;
                              } 
                            } else {
                              paramObject = new JSONArray();
                              super();
                              parseArray((Collection)paramObject, Integer.valueOf(b));
                            } 
                          } else {
                            jSONLexer.nextToken(4);
                          } 
                        } else {
                          jSONException = new JSONException();
                          this("unclosed jsonArray");
                          throw jSONException;
                        } 
                      } else {
                        paramObject = new JSONObject();
                        super();
                        paramObject = parseObject((Map)paramObject, Integer.valueOf(b));
                      } 
                    } else {
                      jSONLexer.nextToken(4);
                    } 
                  } else {
                    paramObject = Boolean.FALSE;
                    jSONLexer.nextToken(16);
                  } 
                } else {
                  paramObject = Boolean.TRUE;
                  jSONLexer.nextToken(16);
                } 
              } else {
                String str = jSONLexer.stringVal();
                jSONLexer.nextToken(16);
                paramObject = str;
                if (jSONLexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                  JSONScanner jSONScanner = new JSONScanner();
                  this(str);
                  paramObject = str;
                  if (jSONScanner.scanISO8601DateIfMatch())
                    paramObject = jSONScanner.getCalendar().getTime(); 
                  jSONScanner.close();
                } 
              } 
            } else {
              if (jSONLexer.isEnabled(Feature.UseBigDecimal)) {
                paramObject = jSONLexer.decimalValue(true);
              } else {
                paramObject = jSONLexer.decimalValue(false);
              } 
              jSONLexer.nextToken(16);
            } 
          } else {
            paramObject = jSONLexer.integerValue();
            jSONLexer.nextToken(16);
          } 
          jSONException.add(paramObject);
          checkListResolve((Collection)jSONException);
          if (jSONLexer.token() == 16)
            jSONLexer.nextToken(4); 
          b++;
        } 
      } finally {
        setContext(parseContext);
      } 
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("syntax error, expect [, actual ");
    stringBuilder.append(JSONToken.name(jSONLexer.token()));
    stringBuilder.append(", pos ");
    stringBuilder.append(jSONLexer.pos());
    throw new JSONException(stringBuilder.toString());
  }
  
  public Object[] parseArray(Type[] paramArrayOfType) {
    if (this.lexer.token() == 8) {
      this.lexer.nextToken(16);
      return null;
    } 
    if (this.lexer.token() == 14) {
      Object[] arrayOfObject = new Object[paramArrayOfType.length];
      if (paramArrayOfType.length == 0) {
        this.lexer.nextToken(15);
        if (this.lexer.token() == 15) {
          this.lexer.nextToken(16);
          return new Object[0];
        } 
        throw new JSONException("syntax error");
      } 
      this.lexer.nextToken(2);
      byte b = 0;
      while (b < paramArrayOfType.length) {
        Object object;
        if (this.lexer.token() == 8) {
          this.lexer.nextToken(16);
          object = null;
        } else {
          Type type = paramArrayOfType[b];
          if (type == int.class || type == Integer.class) {
            if (this.lexer.token() == 2) {
              object = Integer.valueOf(this.lexer.intValue());
              this.lexer.nextToken(16);
            } else {
              object = TypeUtils.cast(parse(), type, this.config);
            } 
          } else if (type == String.class) {
            if (this.lexer.token() == 4) {
              object = this.lexer.stringVal();
              this.lexer.nextToken(16);
            } else {
              object = TypeUtils.cast(parse(), type, this.config);
            } 
          } else {
            boolean bool;
            if (b == paramArrayOfType.length - 1 && type instanceof Class) {
              object = type;
              bool = object.isArray();
              object = object.getComponentType();
            } else {
              object = null;
              bool = false;
            } 
            if (bool && this.lexer.token() != 14) {
              ArrayList<Object> arrayList = new ArrayList();
              object = this.config.getDeserializer((Type)object);
              int i = object.getFastMatchToken();
              if (this.lexer.token() != 15)
                while (true) {
                  arrayList.add(object.deserialze(this, type, null));
                  if (this.lexer.token() == 16) {
                    this.lexer.nextToken(i);
                    continue;
                  } 
                  if (this.lexer.token() == 15)
                    break; 
                  stringBuilder1 = new StringBuilder();
                  stringBuilder1.append("syntax error :");
                  stringBuilder1.append(JSONToken.name(this.lexer.token()));
                  throw new JSONException(stringBuilder1.toString());
                }  
              Object object1 = TypeUtils.cast(arrayList, type, this.config);
            } else {
              object = this.config.getDeserializer(type).deserialze(this, type, null);
            } 
          } 
        } 
        arrayOfObject[b] = object;
        if (this.lexer.token() == 15)
          break; 
        if (this.lexer.token() == 16) {
          if (b == stringBuilder1.length - 1) {
            this.lexer.nextToken(15);
          } else {
            this.lexer.nextToken(2);
          } 
          b++;
          continue;
        } 
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append("syntax error :");
        stringBuilder1.append(JSONToken.name(this.lexer.token()));
        throw new JSONException(stringBuilder1.toString());
      } 
      if (this.lexer.token() == 15) {
        this.lexer.nextToken(16);
        return arrayOfObject;
      } 
      throw new JSONException("syntax error");
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("syntax error : ");
    stringBuilder.append(this.lexer.tokenName());
    throw new JSONException(stringBuilder.toString());
  }
  
  public Object parseArrayWithType(Type paramType) {
    ArrayList arrayList;
    if (this.lexer.token() == 8) {
      this.lexer.nextToken();
      return null;
    } 
    Type[] arrayOfType = ((ParameterizedType)paramType).getActualTypeArguments();
    if (arrayOfType.length == 1) {
      Type type = arrayOfType[0];
      if (type instanceof Class) {
        arrayList = new ArrayList();
        parseArray((Class)type, arrayList);
        return arrayList;
      } 
      if (type instanceof WildcardType) {
        WildcardType wildcardType = (WildcardType)type;
        type = wildcardType.getUpperBounds()[0];
        if (Object.class.equals(type)) {
          if ((wildcardType.getLowerBounds()).length == 0)
            return parse(); 
          stringBuilder1 = new StringBuilder();
          stringBuilder1.append("not support type : ");
          stringBuilder1.append(arrayList);
          throw new JSONException(stringBuilder1.toString());
        } 
        arrayList = new ArrayList();
        parseArray((Class)stringBuilder1, arrayList);
        return arrayList;
      } 
      if (stringBuilder1 instanceof TypeVariable) {
        Type type1 = (TypeVariable)stringBuilder1;
        Type[] arrayOfType1 = type1.getBounds();
        if (arrayOfType1.length == 1) {
          type1 = arrayOfType1[0];
          if (type1 instanceof Class) {
            arrayList = new ArrayList();
            parseArray((Class)type1, arrayList);
            return arrayList;
          } 
        } else {
          StringBuilder stringBuilder2 = new StringBuilder();
          stringBuilder2.append("not support : ");
          stringBuilder2.append(type1);
          throw new JSONException(stringBuilder2.toString());
        } 
      } 
      if (stringBuilder1 instanceof ParameterizedType) {
        ParameterizedType parameterizedType = (ParameterizedType)stringBuilder1;
        arrayList = new ArrayList();
        parseArray(parameterizedType, arrayList);
        return arrayList;
      } 
      StringBuilder stringBuilder1 = new StringBuilder();
      stringBuilder1.append("TODO : ");
      stringBuilder1.append(arrayList);
      throw new JSONException(stringBuilder1.toString());
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("not support type ");
    stringBuilder.append(arrayList);
    throw new JSONException(stringBuilder.toString());
  }
  
  public Object parseKey() {
    if (this.lexer.token() == 18) {
      String str = this.lexer.stringVal();
      this.lexer.nextToken(16);
      return str;
    } 
    return parse(null);
  }
  
  public JSONObject parseObject() {
    JSONObject jSONObject = new JSONObject();
    parseObject((Map)jSONObject);
    return jSONObject;
  }
  
  public <T> T parseObject(Class<T> paramClass) {
    return parseObject(paramClass);
  }
  
  public <T> T parseObject(Type paramType) {
    byte[] arrayOfByte;
    if (this.lexer.token() == 8) {
      this.lexer.nextToken();
      return null;
    } 
    Type type = paramType;
    if (this.lexer.token() == 4) {
      byte[] arrayOfByte1;
      paramType = TypeUtils.unwrap(paramType);
      if (paramType == byte[].class) {
        arrayOfByte1 = this.lexer.bytesValue();
        this.lexer.nextToken();
        return (T)arrayOfByte1;
      } 
      arrayOfByte = arrayOfByte1;
      if (arrayOfByte1 == char[].class) {
        String str = this.lexer.stringVal();
        this.lexer.nextToken();
        return (T)str.toCharArray();
      } 
    } 
    ObjectDeserializer objectDeserializer = this.config.getDeserializer((Type)arrayOfByte);
    try {
      return (T)objectDeserializer.deserialze(this, (Type)arrayOfByte, null);
    } catch (JSONException jSONException) {
      throw jSONException;
    } finally {
      objectDeserializer = null;
    } 
  }
  
  public Object parseObject(Map paramMap) {
    return parseObject(paramMap, null);
  }
  
  public final Object parseObject(Map<String, Object> paramMap, Object paramObject) {
    JSONLexer jSONLexer = this.lexer;
    if (jSONLexer.token() == 8) {
      jSONLexer.next();
      return null;
    } 
    if (jSONLexer.token() == 12 || jSONLexer.token() == 16) {
      ParseContext parseContext = getContext();
      boolean bool = false;
      try {
        while (true) {
          JSONException jSONException;
          String str1;
          jSONLexer.skipWhitespace();
          char c = jSONLexer.getCurrent();
          char c1 = c;
          if (isEnabled(Feature.AllowArbitraryCommas))
            while (true) {
              c1 = c;
              if (c == ',') {
                jSONLexer.next();
                jSONLexer.skipWhitespace();
                c = jSONLexer.getCurrent();
                continue;
              } 
              break;
            }  
          if (c1 == '"') {
            str1 = jSONLexer.scanSymbol(this.symbolTable, '"');
            jSONLexer.skipWhitespace();
            if (jSONLexer.getCurrent() != ':') {
              jSONException = new JSONException();
              paramObject = new StringBuilder();
              super();
              paramObject.append("expect ':' at ");
              paramObject.append(jSONLexer.pos());
              paramObject.append(", name ");
              paramObject.append(str1);
              this(paramObject.toString());
              throw jSONException;
            } 
          } else {
            if (c1 == '}') {
              jSONLexer.next();
              jSONLexer.resetStringPosition();
              jSONLexer.nextToken();
              return jSONException;
            } 
            if (c1 == '\'') {
              if (isEnabled(Feature.AllowSingleQuotes)) {
                str1 = jSONLexer.scanSymbol(this.symbolTable, '\'');
                jSONLexer.skipWhitespace();
                if (jSONLexer.getCurrent() != ':') {
                  jSONException = new JSONException();
                  paramObject = new StringBuilder();
                  super();
                  paramObject.append("expect ':' at ");
                  paramObject.append(jSONLexer.pos());
                  this(paramObject.toString());
                  throw jSONException;
                } 
              } else {
                jSONException = new JSONException();
                this("syntax error");
                throw jSONException;
              } 
            } else if (c1 != '\032') {
              if (c1 != ',') {
                if ((c1 >= '0' && c1 <= '9') || c1 == '-') {
                  Number number;
                  jSONLexer.resetStringPosition();
                  jSONLexer.scanNumber();
                  if (jSONLexer.token() == 2) {
                    number = jSONLexer.integerValue();
                  } else {
                    number = jSONLexer.decimalValue(true);
                  } 
                  if (jSONLexer.getCurrent() != ':') {
                    jSONException = new JSONException();
                    paramObject = new StringBuilder();
                    super();
                    paramObject.append("expect ':' at ");
                    paramObject.append(jSONLexer.pos());
                    paramObject.append(", name ");
                    paramObject.append(number);
                    this(paramObject.toString());
                    throw jSONException;
                  } 
                } else if (c1 == '{' || c1 == '[') {
                  jSONLexer.nextToken();
                  Object object = parse();
                  c = '\001';
                } else {
                  if (isEnabled(Feature.AllowUnQuotedFieldNames)) {
                    str1 = jSONLexer.scanSymbolUnQuoted(this.symbolTable);
                    jSONLexer.skipWhitespace();
                    char c2 = jSONLexer.getCurrent();
                    if (c2 != ':') {
                      jSONException = new JSONException();
                      paramObject = new StringBuilder();
                      super();
                      paramObject.append("expect ':' at ");
                      paramObject.append(jSONLexer.pos());
                      paramObject.append(", actual ");
                      paramObject.append(c2);
                      this(paramObject.toString());
                      throw jSONException;
                    } 
                  } else {
                    jSONException = new JSONException();
                    this("syntax error");
                    throw jSONException;
                  } 
                  c = Character.MIN_VALUE;
                  String str = str1;
                } 
              } else {
                jSONException = new JSONException();
                this("syntax error");
                throw jSONException;
              } 
            } else {
              jSONException = new JSONException();
              this("syntax error");
              throw jSONException;
            } 
          } 
          c = Character.MIN_VALUE;
          String str2 = str1;
          paramMap.put(JSON.DEFAULT_TYPE_KEY, SYNTHETIC_LOCAL_VARIABLE_8);
        } 
      } finally {
        setContext(parseContext);
      } 
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("syntax error, expect {, actual ");
    stringBuilder.append(jSONLexer.tokenName());
    throw new JSONException(stringBuilder.toString());
  }
  
  public void parseObject(Object paramObject) {
    Class<?> clazz = paramObject.getClass();
    Map<String, FieldDeserializer> map = this.config.getFieldDeserializers(clazz);
    if (this.lexer.token() == 12 || this.lexer.token() == 16)
      while (true) {
        String str = this.lexer.scanSymbol(this.symbolTable);
        if (str == null) {
          if (this.lexer.token() == 13) {
            this.lexer.nextToken(16);
            return;
          } 
          if (this.lexer.token() == 16 && isEnabled(Feature.AllowArbitraryCommas))
            continue; 
        } 
        FieldDeserializer fieldDeserializer1 = map.get(str);
        FieldDeserializer fieldDeserializer2 = fieldDeserializer1;
        if (fieldDeserializer1 == null) {
          fieldDeserializer2 = fieldDeserializer1;
          if (str != null) {
            Iterator<Map.Entry> iterator = map.entrySet().iterator();
            while (true) {
              fieldDeserializer2 = fieldDeserializer1;
              if (iterator.hasNext()) {
                Map.Entry entry = iterator.next();
                if (str.equalsIgnoreCase((String)entry.getKey())) {
                  fieldDeserializer2 = (FieldDeserializer)entry.getValue();
                  break;
                } 
                continue;
              } 
              break;
            } 
          } 
        } 
        if (fieldDeserializer2 == null) {
          if (isEnabled(Feature.IgnoreNotMatch)) {
            this.lexer.nextTokenWithColon();
            parse();
            if (this.lexer.token() == 13) {
              this.lexer.nextToken();
              return;
            } 
            continue;
          } 
          paramObject = new StringBuilder();
          paramObject.append("setter not found, class ");
          paramObject.append(clazz.getName());
          paramObject.append(", property ");
          paramObject.append(str);
          throw new JSONException(paramObject.toString());
        } 
        Class<int> clazz1 = fieldDeserializer2.getFieldClass();
        Object object = fieldDeserializer2.getFieldType();
        if (clazz1 == int.class) {
          this.lexer.nextTokenWithColon(2);
          Object object1 = IntegerCodec.instance.deserialze(this, (Type)object, null);
        } else if (clazz1 == String.class) {
          this.lexer.nextTokenWithColon(4);
          object = StringCodec.deserialze(this);
        } else if (clazz1 == long.class) {
          this.lexer.nextTokenWithColon(2);
          object = LongCodec.instance.deserialze(this, (Type)object, null);
        } else {
          ObjectDeserializer objectDeserializer = this.config.getDeserializer(clazz1, (Type)object);
          this.lexer.nextTokenWithColon(objectDeserializer.getFastMatchToken());
          object = objectDeserializer.deserialze(this, (Type)object, null);
        } 
        fieldDeserializer2.setValue(paramObject, object);
        if (this.lexer.token() != 16 && this.lexer.token() == 13) {
          this.lexer.nextToken(16);
          return;
        } 
      }  
    paramObject = new StringBuilder();
    paramObject.append("syntax error, expect {, actual ");
    paramObject.append(this.lexer.tokenName());
    throw new JSONException(paramObject.toString());
  }
  
  public void popContext() {
    if (isEnabled(Feature.DisableCircularReferenceDetect))
      return; 
    this.context = this.context.getParentContext();
    ParseContext[] arrayOfParseContext = this.contextArray;
    int i = this.contextArrayIndex;
    arrayOfParseContext[i - 1] = null;
    this.contextArrayIndex = i - 1;
  }
  
  public void setConfig(ParserConfig paramParserConfig) {
    this.config = paramParserConfig;
  }
  
  public ParseContext setContext(ParseContext paramParseContext, Object paramObject1, Object paramObject2) {
    if (isEnabled(Feature.DisableCircularReferenceDetect))
      return null; 
    paramParseContext = new ParseContext(paramParseContext, paramObject1, paramObject2);
    this.context = paramParseContext;
    addContext(paramParseContext);
    return this.context;
  }
  
  public ParseContext setContext(Object paramObject1, Object paramObject2) {
    return isEnabled(Feature.DisableCircularReferenceDetect) ? null : setContext(this.context, paramObject1, paramObject2);
  }
  
  public void setContext(ParseContext paramParseContext) {
    if (isEnabled(Feature.DisableCircularReferenceDetect))
      return; 
    this.context = paramParseContext;
  }
  
  public void setDateFomrat(DateFormat paramDateFormat) {
    this.dateFormat = paramDateFormat;
  }
  
  public void setDateFormat(String paramString) {
    this.dateFormatPattern = paramString;
    this.dateFormat = null;
  }
  
  public void setResolveStatus(int paramInt) {
    this.resolveStatus = paramInt;
  }
  
  public static class ResolveTask {
    private final ParseContext context;
    
    private FieldDeserializer fieldDeserializer;
    
    private ParseContext ownerContext;
    
    private final String referenceValue;
    
    public ResolveTask(ParseContext param1ParseContext, String param1String) {
      this.context = param1ParseContext;
      this.referenceValue = param1String;
    }
    
    public ParseContext getContext() {
      return this.context;
    }
    
    public FieldDeserializer getFieldDeserializer() {
      return this.fieldDeserializer;
    }
    
    public ParseContext getOwnerContext() {
      return this.ownerContext;
    }
    
    public String getReferenceValue() {
      return this.referenceValue;
    }
    
    public void setFieldDeserializer(FieldDeserializer param1FieldDeserializer) {
      this.fieldDeserializer = param1FieldDeserializer;
    }
    
    public void setOwnerContext(ParseContext param1ParseContext) {
      this.ownerContext = param1ParseContext;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\DefaultJSONParser.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */