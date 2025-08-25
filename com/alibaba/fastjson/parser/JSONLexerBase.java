package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.IOUtils;
import java.io.Closeable;
import java.lang.ref.SoftReference;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public abstract class JSONLexerBase implements JSONLexer, Closeable {
  private static final Map<String, Integer> DEFAULT_KEYWORDS;
  
  protected static final int INT_MULTMIN_RADIX_TEN = -214748364;
  
  protected static final int INT_N_MULTMAX_RADIX_TEN = -214748364;
  
  protected static final long MULTMIN_RADIX_TEN = -922337203685477580L;
  
  protected static final long N_MULTMAX_RADIX_TEN = -922337203685477580L;
  
  private static final ThreadLocal<SoftReference<char[]>> SBUF_REF_LOCAL = new ThreadLocal<SoftReference<char[]>>();
  
  protected static final int[] digits;
  
  protected static final char[] typeFieldName;
  
  protected static boolean[] whitespaceFlags;
  
  protected int bp;
  
  protected Calendar calendar = null;
  
  protected char ch;
  
  protected int eofPos;
  
  protected int features = JSON.DEFAULT_PARSER_FEATURE;
  
  protected boolean hasSpecial;
  
  protected Map<String, Integer> keywods = DEFAULT_KEYWORDS;
  
  public int matchStat = 0;
  
  protected int np;
  
  protected int pos;
  
  protected char[] sbuf;
  
  protected int sp;
  
  protected int token;
  
  static {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("\"");
    stringBuilder.append(JSON.DEFAULT_TYPE_KEY);
    stringBuilder.append("\":\"");
    typeFieldName = stringBuilder.toString().toCharArray();
    boolean[] arrayOfBoolean = new boolean[256];
    whitespaceFlags = arrayOfBoolean;
    arrayOfBoolean[32] = true;
    arrayOfBoolean[10] = true;
    arrayOfBoolean[13] = true;
    arrayOfBoolean[9] = true;
    arrayOfBoolean[12] = true;
    arrayOfBoolean[8] = true;
    digits = new int[103];
    byte b;
    for (b = 48; b <= 57; b++)
      digits[b] = b - 48; 
    for (b = 97; b <= 102; b++)
      digits[b] = b - 97 + 10; 
    for (b = 65; b <= 70; b++)
      digits[b] = b - 65 + 10; 
  }
  
  public JSONLexerBase() {
    ThreadLocal<SoftReference<char[]>> threadLocal = SBUF_REF_LOCAL;
    SoftReference<char[]> softReference = threadLocal.get();
    if (softReference != null) {
      this.sbuf = softReference.get();
      threadLocal.set(null);
    } 
    if (this.sbuf == null)
      this.sbuf = new char[64]; 
  }
  
  public static final boolean isWhitespace(char paramChar) {
    return (paramChar == ' ' || paramChar == '\n' || paramChar == '\r' || paramChar == '\t' || paramChar == '\f' || paramChar == '\b');
  }
  
  private final void scanStringSingleQuote() {
    this.np = this.bp;
    this.hasSpecial = false;
    while (true) {
      char c = next();
      if (c == '\'') {
        this.token = 4;
        next();
        return;
      } 
      if (c != '\032') {
        if (c == '\\') {
          if (!this.hasSpecial) {
            this.hasSpecial = true;
            int j = this.sp;
            char[] arrayOfChar1 = this.sbuf;
            if (j > arrayOfChar1.length) {
              char[] arrayOfChar2 = new char[j * 2];
              System.arraycopy(arrayOfChar1, 0, arrayOfChar2, 0, arrayOfChar1.length);
              this.sbuf = arrayOfChar2;
            } 
            copyTo(this.np + 1, this.sp, this.sbuf);
          } 
          c = next();
          if (c != '"') {
            if (c != '\'') {
              if (c != 'F')
                if (c != '\\') {
                  if (c != 'b') {
                    if (c != 'f') {
                      if (c != 'n') {
                        if (c != 'r') {
                          if (c != 'x') {
                            switch (c) {
                              default:
                                switch (c) {
                                  default:
                                    this.ch = c;
                                    throw new JSONException("unclosed single-quote string");
                                  case 'v':
                                    putChar('\013');
                                    continue;
                                  case 'u':
                                    putChar((char)Integer.parseInt(new String(new char[] { next(), next(), next(), next() }, ), 16));
                                    continue;
                                  case 't':
                                    break;
                                } 
                                putChar('\t');
                                continue;
                              case '7':
                                putChar('\007');
                                continue;
                              case '6':
                                putChar('\006');
                                continue;
                              case '5':
                                putChar('\005');
                                continue;
                              case '4':
                                putChar('\004');
                                continue;
                              case '3':
                                putChar('\003');
                                continue;
                              case '2':
                                putChar('\002');
                                continue;
                              case '1':
                                putChar('\001');
                                continue;
                              case '0':
                                putChar(false);
                                continue;
                              case '/':
                                break;
                            } 
                            putChar('/');
                            continue;
                          } 
                          char c2 = next();
                          char c1 = next();
                          int[] arrayOfInt = digits;
                          putChar((char)(arrayOfInt[c2] * 16 + arrayOfInt[c1]));
                          continue;
                        } 
                        putChar('\r');
                        continue;
                      } 
                      putChar('\n');
                      continue;
                    } 
                  } else {
                    putChar('\b');
                    continue;
                  } 
                } else {
                  putChar('\\');
                  continue;
                }  
              putChar('\f');
              continue;
            } 
            putChar('\'');
            continue;
          } 
          putChar('"');
          continue;
        } 
        if (!this.hasSpecial) {
          this.sp++;
          continue;
        } 
        int i = this.sp;
        char[] arrayOfChar = this.sbuf;
        if (i == arrayOfChar.length) {
          putChar(c);
          continue;
        } 
        this.sp = i + 1;
        arrayOfChar[i] = c;
        continue;
      } 
      throw new JSONException("unclosed single-quote string");
    } 
  }
  
  public abstract String addSymbol(int paramInt1, int paramInt2, int paramInt3, SymbolTable paramSymbolTable);
  
  protected abstract void arrayCopy(int paramInt1, char[] paramArrayOfchar, int paramInt2, int paramInt3);
  
  public abstract byte[] bytesValue();
  
  public abstract char charAt(int paramInt);
  
  public void close() {
    if (this.sbuf.length <= 8192)
      SBUF_REF_LOCAL.set((SoftReference)new SoftReference<char>(this.sbuf)); 
    this.sbuf = null;
  }
  
  public void config(Feature paramFeature, boolean paramBoolean) {
    this.features = Feature.config(this.features, paramFeature, paramBoolean);
  }
  
  protected abstract void copyTo(int paramInt1, int paramInt2, char[] paramArrayOfchar);
  
  public final Number decimalValue(boolean paramBoolean) {
    char c = charAt(this.np + this.sp - 1);
    return (Number)((c == 'F') ? Float.valueOf(Float.parseFloat(numberString())) : ((c == 'D') ? Double.valueOf(Double.parseDouble(numberString())) : (paramBoolean ? decimalValue() : Double.valueOf(doubleValue()))));
  }
  
  public final BigDecimal decimalValue() {
    return new BigDecimal(numberString());
  }
  
  public double doubleValue() {
    return Double.parseDouble(numberString());
  }
  
  public float floatValue() {
    return Float.parseFloat(numberString());
  }
  
  public final int getBufferPosition() {
    return this.bp;
  }
  
  public Calendar getCalendar() {
    return this.calendar;
  }
  
  public final char getCurrent() {
    return this.ch;
  }
  
  public Integer getKeyword(String paramString) {
    return this.keywods.get(paramString);
  }
  
  public abstract int indexOf(char paramChar, int paramInt);
  
  public final int intValue() {
    // Byte code:
    //   0: aload_0
    //   1: getfield np : I
    //   4: istore_1
    //   5: iconst_0
    //   6: istore #7
    //   8: iload_1
    //   9: iconst_m1
    //   10: if_icmpne -> 18
    //   13: aload_0
    //   14: iconst_0
    //   15: putfield np : I
    //   18: aload_0
    //   19: getfield np : I
    //   22: istore_3
    //   23: aload_0
    //   24: getfield sp : I
    //   27: iload_3
    //   28: iadd
    //   29: istore #8
    //   31: aload_0
    //   32: iload_3
    //   33: invokevirtual charAt : (I)C
    //   36: bipush #45
    //   38: if_icmpne -> 53
    //   41: ldc_w -2147483648
    //   44: istore_1
    //   45: iinc #3, 1
    //   48: iconst_1
    //   49: istore_2
    //   50: goto -> 59
    //   53: ldc_w -2147483647
    //   56: istore_1
    //   57: iconst_0
    //   58: istore_2
    //   59: iload_3
    //   60: istore #4
    //   62: iload_1
    //   63: istore #6
    //   65: iload_2
    //   66: istore #5
    //   68: iload_3
    //   69: iload #8
    //   71: if_icmpge -> 113
    //   74: getstatic com/alibaba/fastjson/parser/JSONLexerBase.digits : [I
    //   77: astore #9
    //   79: iload_3
    //   80: iconst_1
    //   81: iadd
    //   82: istore #5
    //   84: aload #9
    //   86: aload_0
    //   87: iload_3
    //   88: invokevirtual charAt : (I)C
    //   91: iaload
    //   92: ineg
    //   93: istore #4
    //   95: iload #5
    //   97: istore_3
    //   98: iload_1
    //   99: istore #6
    //   101: iload #4
    //   103: istore_1
    //   104: iload_2
    //   105: istore #5
    //   107: iload_1
    //   108: istore #7
    //   110: iload_3
    //   111: istore #4
    //   113: iload #4
    //   115: istore_1
    //   116: iload #4
    //   118: iload #8
    //   120: if_icmpge -> 219
    //   123: iload #4
    //   125: iconst_1
    //   126: iadd
    //   127: istore_3
    //   128: aload_0
    //   129: iload #4
    //   131: invokevirtual charAt : (I)C
    //   134: istore_1
    //   135: iload_1
    //   136: bipush #76
    //   138: if_icmpeq -> 217
    //   141: iload_1
    //   142: bipush #83
    //   144: if_icmpeq -> 217
    //   147: iload_1
    //   148: bipush #66
    //   150: if_icmpne -> 156
    //   153: goto -> 217
    //   156: getstatic com/alibaba/fastjson/parser/JSONLexerBase.digits : [I
    //   159: iload_1
    //   160: iaload
    //   161: istore_1
    //   162: iload #7
    //   164: ldc -214748364
    //   166: if_icmplt -> 205
    //   169: iload #7
    //   171: bipush #10
    //   173: imul
    //   174: istore_2
    //   175: iload_2
    //   176: iload #6
    //   178: iload_1
    //   179: iadd
    //   180: if_icmplt -> 193
    //   183: iload_2
    //   184: iload_1
    //   185: isub
    //   186: istore_1
    //   187: iload #5
    //   189: istore_2
    //   190: goto -> 104
    //   193: new java/lang/NumberFormatException
    //   196: dup
    //   197: aload_0
    //   198: invokevirtual numberString : ()Ljava/lang/String;
    //   201: invokespecial <init> : (Ljava/lang/String;)V
    //   204: athrow
    //   205: new java/lang/NumberFormatException
    //   208: dup
    //   209: aload_0
    //   210: invokevirtual numberString : ()Ljava/lang/String;
    //   213: invokespecial <init> : (Ljava/lang/String;)V
    //   216: athrow
    //   217: iload_3
    //   218: istore_1
    //   219: iload #5
    //   221: ifeq -> 249
    //   224: iload_1
    //   225: aload_0
    //   226: getfield np : I
    //   229: iconst_1
    //   230: iadd
    //   231: if_icmple -> 237
    //   234: iload #7
    //   236: ireturn
    //   237: new java/lang/NumberFormatException
    //   240: dup
    //   241: aload_0
    //   242: invokevirtual numberString : ()Ljava/lang/String;
    //   245: invokespecial <init> : (Ljava/lang/String;)V
    //   248: athrow
    //   249: iload #7
    //   251: ineg
    //   252: ireturn
  }
  
  public final Number integerValue() throws NumberFormatException {
    long l2;
    int i = this.np;
    boolean bool = false;
    if (i == -1)
      this.np = 0; 
    int j = this.np;
    i = this.sp + j;
    byte b = 32;
    char c = charAt(i - 1);
    if (c != 'B') {
      if (c != 'L') {
        if (c == 'S') {
          i--;
          b = 83;
        } 
      } else {
        i--;
        b = 76;
      } 
    } else {
      i--;
      b = 66;
    } 
    if (charAt(this.np) == '-') {
      l2 = Long.MIN_VALUE;
      j++;
      bool = true;
    } else {
      l2 = -9223372036854775807L;
    } 
    if (j < i) {
      l1 = -digits[charAt(j)];
      j++;
    } else {
      l1 = 0L;
    } 
    while (j < i) {
      int k = digits[charAt(j)];
      if (l1 < -922337203685477580L)
        return new BigInteger(numberString()); 
      long l = l1 * 10L;
      l1 = k;
      if (l < l2 + l1)
        return new BigInteger(numberString()); 
      l1 = l - l1;
      j++;
    } 
    if (bool) {
      if (j > this.np + 1)
        return (Number)((l1 >= -2147483648L && b != 76) ? ((b == 83) ? Short.valueOf((short)(int)l1) : ((b == 66) ? Byte.valueOf((byte)(int)l1) : Integer.valueOf((int)l1))) : Long.valueOf(l1)); 
      throw new NumberFormatException(numberString());
    } 
    long l1 = -l1;
    return (Number)((l1 <= 2147483647L && b != 76) ? ((b == 83) ? Short.valueOf((short)(int)l1) : ((b == 66) ? Byte.valueOf((byte)(int)l1) : Integer.valueOf((int)l1))) : Long.valueOf(l1));
  }
  
  public final boolean isBlankInput() {
    for (byte b = 0;; b++) {
      char c = charAt(b);
      if (c == '\032')
        return true; 
      if (!isWhitespace(c))
        return false; 
    } 
  }
  
  public abstract boolean isEOF();
  
  public final boolean isEnabled(Feature paramFeature) {
    return Feature.isEnabled(this.features, paramFeature);
  }
  
  public final boolean isRef() {
    int i = this.sp;
    boolean bool2 = false;
    if (i != 4)
      return false; 
    boolean bool1 = bool2;
    if (charAt(this.np + 1) == '$') {
      bool1 = bool2;
      if (charAt(this.np + 2) == 'r') {
        bool1 = bool2;
        if (charAt(this.np + 3) == 'e') {
          bool1 = bool2;
          if (charAt(this.np + 4) == 'f')
            bool1 = true; 
        } 
      } 
    } 
    return bool1;
  }
  
  protected void lexError(String paramString, Object... paramVarArgs) {
    this.token = 1;
  }
  
  public final long longValue() throws NumberFormatException {
    boolean bool;
    int j;
    long l1;
    long l2;
    int i = this.np;
    int k = this.sp + i;
    if (charAt(i) == '-') {
      l2 = Long.MIN_VALUE;
      i++;
      bool = true;
    } else {
      l2 = -9223372036854775807L;
      bool = false;
    } 
    if (i < k) {
      l1 = -digits[charAt(i)];
      i++;
    } else {
      l1 = 0L;
    } 
    while (true) {
      j = i;
      if (i < k) {
        j = i + 1;
        i = charAt(i);
        if (i == 76 || i == 83 || i == 66)
          break; 
        i = digits[i];
        if (l1 >= -922337203685477580L) {
          l1 *= 10L;
          long l = i;
          if (l1 >= l2 + l) {
            l1 -= l;
            i = j;
            continue;
          } 
          throw new NumberFormatException(numberString());
        } 
        throw new NumberFormatException(numberString());
      } 
      break;
    } 
    if (bool) {
      if (j > this.np + 1)
        return l1; 
      throw new NumberFormatException(numberString());
    } 
    return -l1;
  }
  
  public abstract char next();
  
  public final void nextIdent() {
    while (isWhitespace(this.ch))
      next(); 
    char c = this.ch;
    if (c == '_' || Character.isLetter(c)) {
      scanIdent();
      return;
    } 
    nextToken();
  }
  
  public final void nextToken() {
    this.sp = 0;
    while (true) {
      this.pos = this.bp;
      char c = this.ch;
      if (c == '"') {
        scanString();
        return;
      } 
      if (c == ',') {
        next();
        this.token = 16;
        return;
      } 
      if (c >= '0' && c <= '9') {
        scanNumber();
        return;
      } 
      if (c == '-') {
        scanNumber();
        return;
      } 
      if (c != '\f' && c != '\r' && c != ' ')
        if (c != ':') {
          if (c != '[') {
            if (c != ']') {
              if (c != 'f') {
                if (c != 'n') {
                  if (c != '{') {
                    if (c != '}') {
                      if (c != 'S') {
                        if (c != 'T') {
                          if (c != 't') {
                            if (c != 'u') {
                              switch (c) {
                                default:
                                  switch (c) {
                                    default:
                                      if (isEOF()) {
                                        if (this.token != 20) {
                                          this.token = 20;
                                          int i = this.eofPos;
                                          this.bp = i;
                                          this.pos = i;
                                        } else {
                                          throw new JSONException("EOF error");
                                        } 
                                      } else {
                                        lexError("illegal.char", new Object[] { String.valueOf(this.ch) });
                                        next();
                                      } 
                                      return;
                                    case ')':
                                      next();
                                      this.token = 11;
                                      return;
                                    case '(':
                                      next();
                                      this.token = 10;
                                      return;
                                    case '\'':
                                      break;
                                  } 
                                  if (isEnabled(Feature.AllowSingleQuotes)) {
                                    scanStringSingleQuote();
                                    return;
                                  } 
                                  throw new JSONException("Feature.AllowSingleQuotes is false");
                                case '\b':
                                case '\t':
                                case '\n':
                                  break;
                              } 
                            } else {
                              scanUndefined();
                              return;
                            } 
                          } else {
                            scanTrue();
                            return;
                          } 
                        } else {
                          scanTreeSet();
                          return;
                        } 
                      } else {
                        scanSet();
                        return;
                      } 
                    } else {
                      next();
                      this.token = 13;
                      return;
                    } 
                  } else {
                    next();
                    this.token = 12;
                    return;
                  } 
                } else {
                  scanNullOrNew();
                  return;
                } 
              } else {
                scanFalse();
                return;
              } 
            } else {
              next();
              this.token = 15;
              return;
            } 
          } else {
            next();
            this.token = 14;
            return;
          } 
        } else {
          next();
          this.token = 17;
          return;
        }  
      next();
    } 
  }
  
  public final void nextToken(int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: iconst_0
    //   2: putfield sp : I
    //   5: iload_1
    //   6: iconst_2
    //   7: if_icmpeq -> 344
    //   10: iload_1
    //   11: iconst_4
    //   12: if_icmpeq -> 259
    //   15: iload_1
    //   16: bipush #12
    //   18: if_icmpeq -> 218
    //   21: iload_1
    //   22: bipush #18
    //   24: if_icmpeq -> 213
    //   27: iload_1
    //   28: bipush #20
    //   30: if_icmpeq -> 197
    //   33: iload_1
    //   34: tableswitch default -> 60, 14 -> 156, 15 -> 135, 16 -> 63
    //   60: goto -> 429
    //   63: aload_0
    //   64: getfield ch : C
    //   67: istore_2
    //   68: iload_2
    //   69: bipush #44
    //   71: if_icmpne -> 86
    //   74: aload_0
    //   75: bipush #16
    //   77: putfield token : I
    //   80: aload_0
    //   81: invokevirtual next : ()C
    //   84: pop
    //   85: return
    //   86: iload_2
    //   87: bipush #125
    //   89: if_icmpne -> 104
    //   92: aload_0
    //   93: bipush #13
    //   95: putfield token : I
    //   98: aload_0
    //   99: invokevirtual next : ()C
    //   102: pop
    //   103: return
    //   104: iload_2
    //   105: bipush #93
    //   107: if_icmpne -> 122
    //   110: aload_0
    //   111: bipush #15
    //   113: putfield token : I
    //   116: aload_0
    //   117: invokevirtual next : ()C
    //   120: pop
    //   121: return
    //   122: iload_2
    //   123: bipush #26
    //   125: if_icmpne -> 429
    //   128: aload_0
    //   129: bipush #20
    //   131: putfield token : I
    //   134: return
    //   135: aload_0
    //   136: getfield ch : C
    //   139: bipush #93
    //   141: if_icmpne -> 197
    //   144: aload_0
    //   145: bipush #15
    //   147: putfield token : I
    //   150: aload_0
    //   151: invokevirtual next : ()C
    //   154: pop
    //   155: return
    //   156: aload_0
    //   157: getfield ch : C
    //   160: istore_2
    //   161: iload_2
    //   162: bipush #91
    //   164: if_icmpne -> 179
    //   167: aload_0
    //   168: bipush #14
    //   170: putfield token : I
    //   173: aload_0
    //   174: invokevirtual next : ()C
    //   177: pop
    //   178: return
    //   179: iload_2
    //   180: bipush #123
    //   182: if_icmpne -> 429
    //   185: aload_0
    //   186: bipush #12
    //   188: putfield token : I
    //   191: aload_0
    //   192: invokevirtual next : ()C
    //   195: pop
    //   196: return
    //   197: aload_0
    //   198: getfield ch : C
    //   201: bipush #26
    //   203: if_icmpne -> 429
    //   206: aload_0
    //   207: bipush #20
    //   209: putfield token : I
    //   212: return
    //   213: aload_0
    //   214: invokevirtual nextIdent : ()V
    //   217: return
    //   218: aload_0
    //   219: getfield ch : C
    //   222: istore_2
    //   223: iload_2
    //   224: bipush #123
    //   226: if_icmpne -> 241
    //   229: aload_0
    //   230: bipush #12
    //   232: putfield token : I
    //   235: aload_0
    //   236: invokevirtual next : ()C
    //   239: pop
    //   240: return
    //   241: iload_2
    //   242: bipush #91
    //   244: if_icmpne -> 429
    //   247: aload_0
    //   248: bipush #14
    //   250: putfield token : I
    //   253: aload_0
    //   254: invokevirtual next : ()C
    //   257: pop
    //   258: return
    //   259: aload_0
    //   260: getfield ch : C
    //   263: istore_2
    //   264: iload_2
    //   265: bipush #34
    //   267: if_icmpne -> 283
    //   270: aload_0
    //   271: aload_0
    //   272: getfield bp : I
    //   275: putfield pos : I
    //   278: aload_0
    //   279: invokevirtual scanString : ()V
    //   282: return
    //   283: iload_2
    //   284: bipush #48
    //   286: if_icmplt -> 308
    //   289: iload_2
    //   290: bipush #57
    //   292: if_icmpgt -> 308
    //   295: aload_0
    //   296: aload_0
    //   297: getfield bp : I
    //   300: putfield pos : I
    //   303: aload_0
    //   304: invokevirtual scanNumber : ()V
    //   307: return
    //   308: iload_2
    //   309: bipush #91
    //   311: if_icmpne -> 326
    //   314: aload_0
    //   315: bipush #14
    //   317: putfield token : I
    //   320: aload_0
    //   321: invokevirtual next : ()C
    //   324: pop
    //   325: return
    //   326: iload_2
    //   327: bipush #123
    //   329: if_icmpne -> 429
    //   332: aload_0
    //   333: bipush #12
    //   335: putfield token : I
    //   338: aload_0
    //   339: invokevirtual next : ()C
    //   342: pop
    //   343: return
    //   344: aload_0
    //   345: getfield ch : C
    //   348: istore_2
    //   349: iload_2
    //   350: bipush #48
    //   352: if_icmplt -> 374
    //   355: iload_2
    //   356: bipush #57
    //   358: if_icmpgt -> 374
    //   361: aload_0
    //   362: aload_0
    //   363: getfield bp : I
    //   366: putfield pos : I
    //   369: aload_0
    //   370: invokevirtual scanNumber : ()V
    //   373: return
    //   374: iload_2
    //   375: bipush #34
    //   377: if_icmpne -> 393
    //   380: aload_0
    //   381: aload_0
    //   382: getfield bp : I
    //   385: putfield pos : I
    //   388: aload_0
    //   389: invokevirtual scanString : ()V
    //   392: return
    //   393: iload_2
    //   394: bipush #91
    //   396: if_icmpne -> 411
    //   399: aload_0
    //   400: bipush #14
    //   402: putfield token : I
    //   405: aload_0
    //   406: invokevirtual next : ()C
    //   409: pop
    //   410: return
    //   411: iload_2
    //   412: bipush #123
    //   414: if_icmpne -> 429
    //   417: aload_0
    //   418: bipush #12
    //   420: putfield token : I
    //   423: aload_0
    //   424: invokevirtual next : ()C
    //   427: pop
    //   428: return
    //   429: aload_0
    //   430: getfield ch : C
    //   433: istore_2
    //   434: iload_2
    //   435: bipush #32
    //   437: if_icmpeq -> 478
    //   440: iload_2
    //   441: bipush #10
    //   443: if_icmpeq -> 478
    //   446: iload_2
    //   447: bipush #13
    //   449: if_icmpeq -> 478
    //   452: iload_2
    //   453: bipush #9
    //   455: if_icmpeq -> 478
    //   458: iload_2
    //   459: bipush #12
    //   461: if_icmpeq -> 478
    //   464: iload_2
    //   465: bipush #8
    //   467: if_icmpne -> 473
    //   470: goto -> 478
    //   473: aload_0
    //   474: invokevirtual nextToken : ()V
    //   477: return
    //   478: aload_0
    //   479: invokevirtual next : ()C
    //   482: pop
    //   483: goto -> 5
  }
  
  public final void nextTokenWithChar(char paramChar) {
    this.sp = 0;
    while (true) {
      char c = this.ch;
      if (c == paramChar) {
        next();
        nextToken();
        return;
      } 
      if (c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == '\f' || c == '\b') {
        next();
        continue;
      } 
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("not match ");
      stringBuilder.append(paramChar);
      stringBuilder.append(" - ");
      stringBuilder.append(this.ch);
      throw new JSONException(stringBuilder.toString());
    } 
  }
  
  public final void nextTokenWithColon() {
    nextTokenWithChar(':');
  }
  
  public final void nextTokenWithColon(int paramInt) {
    nextTokenWithChar(':');
  }
  
  public abstract String numberString();
  
  public final int pos() {
    return this.pos;
  }
  
  protected final void putChar(char paramChar) {
    int i = this.sp;
    char[] arrayOfChar2 = this.sbuf;
    if (i == arrayOfChar2.length) {
      char[] arrayOfChar = new char[arrayOfChar2.length * 2];
      System.arraycopy(arrayOfChar2, 0, arrayOfChar, 0, arrayOfChar2.length);
      this.sbuf = arrayOfChar;
    } 
    char[] arrayOfChar1 = this.sbuf;
    i = this.sp;
    this.sp = i + 1;
    arrayOfChar1[i] = paramChar;
  }
  
  public final void resetStringPosition() {
    this.sp = 0;
  }
  
  public Enum<?> scanEnum(Class<?> paramClass, SymbolTable paramSymbolTable, char paramChar) {
    String str = scanSymbolWithSeperator(paramSymbolTable, paramChar);
    return (Enum<?>)((str == null) ? null : Enum.valueOf(paramClass, str));
  }
  
  public final void scanFalse() {
    if (this.ch == 'f') {
      next();
      if (this.ch == 'a') {
        next();
        if (this.ch == 'l') {
          next();
          if (this.ch == 's') {
            next();
            if (this.ch == 'e') {
              next();
              char c = this.ch;
              if (c == ' ' || c == ',' || c == '}' || c == ']' || c == '\n' || c == '\r' || c == '\t' || c == '\032' || c == '\f' || c == '\b' || c == ':') {
                this.token = 7;
                return;
              } 
              throw new JSONException("scan false error");
            } 
            throw new JSONException("error parse false");
          } 
          throw new JSONException("error parse false");
        } 
        throw new JSONException("error parse false");
      } 
      throw new JSONException("error parse false");
    } 
    throw new JSONException("error parse false");
  }
  
  public final void scanIdent() {
    this.np = this.bp - 1;
    this.hasSpecial = false;
    while (true) {
      this.sp++;
      next();
      if (Character.isLetterOrDigit(this.ch))
        continue; 
      Integer integer = getKeyword(stringVal());
      if (integer != null) {
        this.token = integer.intValue();
      } else {
        this.token = 18;
      } 
      return;
    } 
  }
  
  public int scanInt(char paramChar) {
    this.matchStat = 0;
    char c = charAt(this.bp + 0);
    if (c >= '0' && c <= '9') {
      int k;
      int i = digits[c];
      int j = 1;
      while (true) {
        int m = this.bp;
        k = j + 1;
        j = charAt(m + j);
        if (j >= 48 && j <= 57) {
          i = i * 10 + digits[j];
          j = k;
          continue;
        } 
        break;
      } 
      if (j == 46) {
        this.matchStat = -1;
        return 0;
      } 
      if (i < 0) {
        this.matchStat = -1;
        return 0;
      } 
      if (j == paramChar) {
        this.bp += k - 1;
        next();
        this.matchStat = 3;
        this.token = 16;
        return i;
      } 
      this.matchStat = -1;
      return i;
    } 
    this.matchStat = -1;
    return 0;
  }
  
  public long scanLong(char paramChar) {
    this.matchStat = 0;
    char c = charAt(this.bp + 0);
    if (c >= '0' && c <= '9') {
      int i;
      int j;
      long l = digits[c];
      c = '\001';
      while (true) {
        int k = this.bp;
        j = c + 1;
        c = charAt(k + c);
        if (c >= '0' && c <= '9') {
          l = l * 10L + digits[c];
          i = j;
          continue;
        } 
        break;
      } 
      if (i == 46) {
        this.matchStat = -1;
        return 0L;
      } 
      if (l < 0L) {
        this.matchStat = -1;
        return 0L;
      } 
      if (i == paramChar) {
        this.bp += j - 1;
        next();
        this.matchStat = 3;
        this.token = 16;
        return l;
      } 
      this.matchStat = -1;
      return l;
    } 
    this.matchStat = -1;
    return 0L;
  }
  
  public final void scanNullOrNew() {
    if (this.ch == 'n') {
      next();
      char c = this.ch;
      if (c == 'u') {
        next();
        if (this.ch == 'l') {
          next();
          if (this.ch == 'l') {
            next();
            c = this.ch;
            if (c == ' ' || c == ',' || c == '}' || c == ']' || c == '\n' || c == '\r' || c == '\t' || c == '\032' || c == '\f' || c == '\b') {
              this.token = 8;
              return;
            } 
            throw new JSONException("scan true error");
          } 
          throw new JSONException("error parse true");
        } 
        throw new JSONException("error parse true");
      } 
      if (c == 'e') {
        next();
        if (this.ch == 'w') {
          next();
          c = this.ch;
          if (c == ' ' || c == ',' || c == '}' || c == ']' || c == '\n' || c == '\r' || c == '\t' || c == '\032' || c == '\f' || c == '\b') {
            this.token = 9;
            return;
          } 
          throw new JSONException("scan true error");
        } 
        throw new JSONException("error parse w");
      } 
      throw new JSONException("error parse e");
    } 
    throw new JSONException("error parse null or new");
  }
  
  public final void scanNumber() {
    // Byte code:
    //   0: aload_0
    //   1: aload_0
    //   2: getfield bp : I
    //   5: putfield np : I
    //   8: aload_0
    //   9: getfield ch : C
    //   12: istore_1
    //   13: iconst_1
    //   14: istore_2
    //   15: iload_1
    //   16: bipush #45
    //   18: if_icmpne -> 36
    //   21: aload_0
    //   22: aload_0
    //   23: getfield sp : I
    //   26: iconst_1
    //   27: iadd
    //   28: putfield sp : I
    //   31: aload_0
    //   32: invokevirtual next : ()C
    //   35: pop
    //   36: aload_0
    //   37: getfield ch : C
    //   40: istore_3
    //   41: iload_3
    //   42: bipush #48
    //   44: if_icmplt -> 71
    //   47: iload_3
    //   48: bipush #57
    //   50: if_icmpgt -> 71
    //   53: aload_0
    //   54: aload_0
    //   55: getfield sp : I
    //   58: iconst_1
    //   59: iadd
    //   60: putfield sp : I
    //   63: aload_0
    //   64: invokevirtual next : ()C
    //   67: pop
    //   68: goto -> 36
    //   71: iconst_0
    //   72: istore_1
    //   73: iload_3
    //   74: bipush #46
    //   76: if_icmpne -> 131
    //   79: aload_0
    //   80: aload_0
    //   81: getfield sp : I
    //   84: iconst_1
    //   85: iadd
    //   86: putfield sp : I
    //   89: aload_0
    //   90: invokevirtual next : ()C
    //   93: pop
    //   94: aload_0
    //   95: getfield ch : C
    //   98: istore_1
    //   99: iload_1
    //   100: bipush #48
    //   102: if_icmplt -> 129
    //   105: iload_1
    //   106: bipush #57
    //   108: if_icmpgt -> 129
    //   111: aload_0
    //   112: aload_0
    //   113: getfield sp : I
    //   116: iconst_1
    //   117: iadd
    //   118: putfield sp : I
    //   121: aload_0
    //   122: invokevirtual next : ()C
    //   125: pop
    //   126: goto -> 94
    //   129: iconst_1
    //   130: istore_1
    //   131: aload_0
    //   132: getfield ch : C
    //   135: istore_3
    //   136: iload_3
    //   137: bipush #76
    //   139: if_icmpne -> 160
    //   142: aload_0
    //   143: aload_0
    //   144: getfield sp : I
    //   147: iconst_1
    //   148: iadd
    //   149: putfield sp : I
    //   152: aload_0
    //   153: invokevirtual next : ()C
    //   156: pop
    //   157: goto -> 275
    //   160: iload_3
    //   161: bipush #83
    //   163: if_icmpne -> 184
    //   166: aload_0
    //   167: aload_0
    //   168: getfield sp : I
    //   171: iconst_1
    //   172: iadd
    //   173: putfield sp : I
    //   176: aload_0
    //   177: invokevirtual next : ()C
    //   180: pop
    //   181: goto -> 275
    //   184: iload_3
    //   185: bipush #66
    //   187: if_icmpne -> 208
    //   190: aload_0
    //   191: aload_0
    //   192: getfield sp : I
    //   195: iconst_1
    //   196: iadd
    //   197: putfield sp : I
    //   200: aload_0
    //   201: invokevirtual next : ()C
    //   204: pop
    //   205: goto -> 275
    //   208: iload_3
    //   209: bipush #70
    //   211: if_icmpne -> 234
    //   214: aload_0
    //   215: aload_0
    //   216: getfield sp : I
    //   219: iconst_1
    //   220: iadd
    //   221: putfield sp : I
    //   224: aload_0
    //   225: invokevirtual next : ()C
    //   228: pop
    //   229: iload_2
    //   230: istore_1
    //   231: goto -> 391
    //   234: iload_3
    //   235: bipush #68
    //   237: if_icmpne -> 260
    //   240: aload_0
    //   241: aload_0
    //   242: getfield sp : I
    //   245: iconst_1
    //   246: iadd
    //   247: putfield sp : I
    //   250: aload_0
    //   251: invokevirtual next : ()C
    //   254: pop
    //   255: iload_2
    //   256: istore_1
    //   257: goto -> 391
    //   260: iload_3
    //   261: bipush #101
    //   263: if_icmpeq -> 278
    //   266: iload_3
    //   267: bipush #69
    //   269: if_icmpne -> 275
    //   272: goto -> 278
    //   275: goto -> 391
    //   278: aload_0
    //   279: aload_0
    //   280: getfield sp : I
    //   283: iconst_1
    //   284: iadd
    //   285: putfield sp : I
    //   288: aload_0
    //   289: invokevirtual next : ()C
    //   292: pop
    //   293: aload_0
    //   294: getfield ch : C
    //   297: istore_1
    //   298: iload_1
    //   299: bipush #43
    //   301: if_icmpeq -> 310
    //   304: iload_1
    //   305: bipush #45
    //   307: if_icmpne -> 325
    //   310: aload_0
    //   311: aload_0
    //   312: getfield sp : I
    //   315: iconst_1
    //   316: iadd
    //   317: putfield sp : I
    //   320: aload_0
    //   321: invokevirtual next : ()C
    //   324: pop
    //   325: aload_0
    //   326: getfield ch : C
    //   329: istore_3
    //   330: iload_3
    //   331: bipush #48
    //   333: if_icmplt -> 360
    //   336: iload_3
    //   337: bipush #57
    //   339: if_icmpgt -> 360
    //   342: aload_0
    //   343: aload_0
    //   344: getfield sp : I
    //   347: iconst_1
    //   348: iadd
    //   349: putfield sp : I
    //   352: aload_0
    //   353: invokevirtual next : ()C
    //   356: pop
    //   357: goto -> 325
    //   360: iload_3
    //   361: bipush #68
    //   363: if_icmpeq -> 374
    //   366: iload_2
    //   367: istore_1
    //   368: iload_3
    //   369: bipush #70
    //   371: if_icmpne -> 391
    //   374: aload_0
    //   375: aload_0
    //   376: getfield sp : I
    //   379: iconst_1
    //   380: iadd
    //   381: putfield sp : I
    //   384: aload_0
    //   385: invokevirtual next : ()C
    //   388: pop
    //   389: iload_2
    //   390: istore_1
    //   391: iload_1
    //   392: ifeq -> 403
    //   395: aload_0
    //   396: iconst_3
    //   397: putfield token : I
    //   400: goto -> 408
    //   403: aload_0
    //   404: iconst_2
    //   405: putfield token : I
    //   408: return
  }
  
  public final void scanSet() {
    if (this.ch == 'S') {
      next();
      if (this.ch == 'e') {
        next();
        if (this.ch == 't') {
          next();
          char c = this.ch;
          if (c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == '\f' || c == '\b' || c == '[' || c == '(') {
            this.token = 21;
            return;
          } 
          throw new JSONException("scan set error");
        } 
        throw new JSONException("error parse true");
      } 
      throw new JSONException("error parse true");
    } 
    throw new JSONException("error parse true");
  }
  
  public String scanString(char paramChar) {
    boolean bool = false;
    this.matchStat = 0;
    char c = charAt(this.bp + 0);
    if (c == 'n') {
      if (charAt(this.bp + 1) == 'u' && charAt(this.bp + 1 + 1) == 'l' && charAt(this.bp + 1 + 2) == 'l') {
        if (charAt(this.bp + 4) == paramChar) {
          this.bp += 4;
          next();
          this.matchStat = 3;
          return null;
        } 
        this.matchStat = -1;
        return null;
      } 
      this.matchStat = -1;
      return null;
    } 
    if (c != '"') {
      this.matchStat = -1;
      return stringDefaultValue();
    } 
    int i = this.bp + 1;
    int j = indexOf('"', i);
    if (j != -1) {
      String str = subString(this.bp + 1, j - i);
      int k = this.bp + 1;
      while (true) {
        i = bool;
        if (k < j) {
          if (charAt(k) == '\\') {
            i = 1;
            break;
          } 
          k++;
          continue;
        } 
        break;
      } 
      if (i != 0) {
        this.matchStat = -1;
        return stringDefaultValue();
      } 
      i = this.bp;
      k = j - i + 1 + 1 + 1;
      if (charAt(i + k) == paramChar) {
        this.bp += k + 1 - 1;
        next();
        this.matchStat = 3;
        return str;
      } 
      this.matchStat = -1;
      return str;
    } 
    throw new JSONException("unclosed str");
  }
  
  public final void scanString() {
    this.np = this.bp;
    this.hasSpecial = false;
    while (true) {
      char c = next();
      if (c == '"') {
        this.token = 4;
        this.ch = next();
        return;
      } 
      if (c != '\032') {
        if (c == '\\') {
          if (!this.hasSpecial) {
            this.hasSpecial = true;
            int j = this.sp;
            char[] arrayOfChar1 = this.sbuf;
            if (j >= arrayOfChar1.length) {
              int k = arrayOfChar1.length * 2;
              if (j <= k)
                j = k; 
              char[] arrayOfChar2 = new char[j];
              System.arraycopy(arrayOfChar1, 0, arrayOfChar2, 0, arrayOfChar1.length);
              this.sbuf = arrayOfChar2;
            } 
            copyTo(this.np + 1, this.sp, this.sbuf);
          } 
          c = next();
          if (c != '"') {
            if (c != '\'') {
              if (c != 'F')
                if (c != '\\') {
                  if (c != 'b') {
                    if (c != 'f') {
                      if (c != 'n') {
                        if (c != 'r') {
                          if (c != 'x') {
                            StringBuilder stringBuilder1;
                            switch (c) {
                              default:
                                switch (c) {
                                  default:
                                    this.ch = c;
                                    stringBuilder1 = new StringBuilder();
                                    stringBuilder1.append("unclosed string : ");
                                    stringBuilder1.append(c);
                                    throw new JSONException(stringBuilder1.toString());
                                  case 'v':
                                    putChar('\013');
                                    continue;
                                  case 'u':
                                    putChar((char)Integer.parseInt(new String(new char[] { next(), next(), next(), next() }, ), 16));
                                    continue;
                                  case 't':
                                    break;
                                } 
                                putChar('\t');
                                continue;
                              case '7':
                                putChar('\007');
                                continue;
                              case '6':
                                putChar('\006');
                                continue;
                              case '5':
                                putChar('\005');
                                continue;
                              case '4':
                                putChar('\004');
                                continue;
                              case '3':
                                putChar('\003');
                                continue;
                              case '2':
                                putChar('\002');
                                continue;
                              case '1':
                                putChar('\001');
                                continue;
                              case '0':
                                putChar(false);
                                continue;
                              case '/':
                                break;
                            } 
                            putChar('/');
                            continue;
                          } 
                          char c2 = next();
                          char c1 = next();
                          int[] arrayOfInt = digits;
                          putChar((char)(arrayOfInt[c2] * 16 + arrayOfInt[c1]));
                          continue;
                        } 
                        putChar('\r');
                        continue;
                      } 
                      putChar('\n');
                      continue;
                    } 
                  } else {
                    putChar('\b');
                    continue;
                  } 
                } else {
                  putChar('\\');
                  continue;
                }  
              putChar('\f');
              continue;
            } 
            putChar('\'');
            continue;
          } 
          putChar('"');
          continue;
        } 
        if (!this.hasSpecial) {
          this.sp++;
          continue;
        } 
        int i = this.sp;
        char[] arrayOfChar = this.sbuf;
        if (i == arrayOfChar.length) {
          putChar(c);
          continue;
        } 
        this.sp = i + 1;
        arrayOfChar[i] = c;
        continue;
      } 
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("unclosed string : ");
      stringBuilder.append(c);
      throw new JSONException(stringBuilder.toString());
    } 
  }
  
  public final String scanSymbol(SymbolTable paramSymbolTable) {
    skipWhitespace();
    char c = this.ch;
    if (c == '"')
      return scanSymbol(paramSymbolTable, '"'); 
    if (c == '\'') {
      if (isEnabled(Feature.AllowSingleQuotes))
        return scanSymbol(paramSymbolTable, '\''); 
      throw new JSONException("syntax error");
    } 
    if (c == '}') {
      next();
      this.token = 13;
      return null;
    } 
    if (c == ',') {
      next();
      this.token = 16;
      return null;
    } 
    if (c == '\032') {
      this.token = 20;
      return null;
    } 
    if (isEnabled(Feature.AllowUnQuotedFieldNames))
      return scanSymbolUnQuoted(paramSymbolTable); 
    throw new JSONException("syntax error");
  }
  
  public final String scanSymbol(SymbolTable paramSymbolTable, char paramChar) {
    this.np = this.bp;
    this.sp = 0;
    int j = 0;
    int i = 0;
    while (true) {
      char c = next();
      if (c == paramChar) {
        String str;
        this.token = 4;
        if (!j) {
          int k = this.np;
          if (k == -1) {
            k = 0;
          } else {
            k++;
          } 
          str = addSymbol(k, this.sp, i, paramSymbolTable);
        } else {
          str = str.addSymbol(this.sbuf, 0, this.sp, i);
        } 
        this.sp = 0;
        next();
        return str;
      } 
      if (c != '\032') {
        if (c == '\\') {
          int m = j;
          if (!j) {
            m = this.sp;
            char[] arrayOfChar1 = this.sbuf;
            if (m >= arrayOfChar1.length) {
              j = arrayOfChar1.length * 2;
              if (m > j)
                j = m; 
              char[] arrayOfChar2 = new char[j];
              System.arraycopy(arrayOfChar1, 0, arrayOfChar2, 0, arrayOfChar1.length);
              this.sbuf = arrayOfChar2;
            } 
            arrayCopy(this.np + 1, this.sbuf, 0, this.sp);
            m = 1;
          } 
          c = next();
          if (c != '"') {
            if (c != '\'') {
              if (c != 'F')
                if (c != '\\') {
                  if (c != 'b') {
                    if (c != 'f') {
                      if (c != 'n') {
                        if (c != 'r') {
                          if (c != 'x') {
                            switch (c) {
                              default:
                                switch (c) {
                                  default:
                                    this.ch = c;
                                    throw new JSONException("unclosed.str.lit");
                                  case 'v':
                                    i = i * 31 + 11;
                                    putChar('\013');
                                    j = m;
                                    continue;
                                  case 'u':
                                    j = Integer.parseInt(new String(new char[] { next(), next(), next(), next() }, ), 16);
                                    i = i * 31 + j;
                                    putChar((char)j);
                                    j = m;
                                    continue;
                                  case 't':
                                    break;
                                } 
                                i = i * 31 + 9;
                                putChar('\t');
                                j = m;
                                continue;
                              case '7':
                                i = i * 31 + c;
                                putChar('\007');
                                j = m;
                                continue;
                              case '6':
                                i = i * 31 + c;
                                putChar('\006');
                                j = m;
                                continue;
                              case '5':
                                i = i * 31 + c;
                                putChar('\005');
                                j = m;
                                continue;
                              case '4':
                                i = i * 31 + c;
                                putChar('\004');
                                j = m;
                                continue;
                              case '3':
                                i = i * 31 + c;
                                putChar('\003');
                                j = m;
                                continue;
                              case '2':
                                i = i * 31 + c;
                                putChar('\002');
                                j = m;
                                continue;
                              case '1':
                                i = i * 31 + c;
                                putChar('\001');
                                j = m;
                                continue;
                              case '0':
                                i = i * 31 + c;
                                putChar(false);
                                j = m;
                                continue;
                              case '/':
                                break;
                            } 
                            i = i * 31 + 47;
                            putChar('/');
                            j = m;
                            continue;
                          } 
                          c = next();
                          this.ch = c;
                          char c1 = next();
                          this.ch = c1;
                          int[] arrayOfInt = digits;
                          c = (char)(arrayOfInt[c] * 16 + arrayOfInt[c1]);
                          i = i * 31 + c;
                          putChar(c);
                          j = m;
                          continue;
                        } 
                        i = i * 31 + 13;
                        putChar('\r');
                        j = m;
                        continue;
                      } 
                      i = i * 31 + 10;
                      putChar('\n');
                      j = m;
                      continue;
                    } 
                  } else {
                    i = i * 31 + 8;
                    putChar('\b');
                    j = m;
                    continue;
                  } 
                } else {
                  i = i * 31 + 92;
                  putChar('\\');
                  j = m;
                  continue;
                }  
              i = i * 31 + 12;
              putChar('\f');
              j = m;
              continue;
            } 
            i = i * 31 + 39;
            putChar('\'');
            j = m;
            continue;
          } 
          i = i * 31 + 34;
          putChar('"');
          j = m;
          continue;
        } 
        i = i * 31 + c;
        if (j == 0) {
          this.sp++;
          continue;
        } 
        int k = this.sp;
        char[] arrayOfChar = this.sbuf;
        if (k == arrayOfChar.length) {
          putChar(c);
          continue;
        } 
        this.sp = k + 1;
        arrayOfChar[k] = c;
        continue;
      } 
      throw new JSONException("unclosed.str");
    } 
  }
  
  public final String scanSymbolUnQuoted(SymbolTable paramSymbolTable) {
    int i;
    boolean[] arrayOfBoolean = IOUtils.firstIdentifierFlags;
    char c = this.ch;
    if (c >= arrayOfBoolean.length || arrayOfBoolean[c]) {
      i = 1;
    } else {
      i = 0;
    } 
    if (i) {
      arrayOfBoolean = IOUtils.identifierFlags;
      this.np = this.bp;
      this.sp = 1;
      i = c;
      while (true) {
        c = next();
        if (c < arrayOfBoolean.length && !arrayOfBoolean[c]) {
          this.ch = charAt(this.bp);
          this.token = 18;
          return (this.sp == 4 && i == 3392903 && charAt(this.np) == 'n' && charAt(this.np + 1) == 'u' && charAt(this.np + 2) == 'l' && charAt(this.np + 3) == 'l') ? null : addSymbol(this.np, this.sp, i, paramSymbolTable);
        } 
        i = i * 31 + c;
        this.sp++;
      } 
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("illegal identifier : ");
    stringBuilder.append(this.ch);
    throw new JSONException(stringBuilder.toString());
  }
  
  public String scanSymbolWithSeperator(SymbolTable paramSymbolTable, char paramChar) {
    int i = 0;
    this.matchStat = 0;
    char c = charAt(this.bp + 0);
    if (c == 'n') {
      if (charAt(this.bp + 1) == 'u' && charAt(this.bp + 1 + 1) == 'l' && charAt(this.bp + 1 + 2) == 'l') {
        if (charAt(this.bp + 4) == paramChar) {
          this.bp += 4;
          next();
          this.matchStat = 3;
          return null;
        } 
        this.matchStat = -1;
        return null;
      } 
      this.matchStat = -1;
      return null;
    } 
    if (c != '"') {
      this.matchStat = -1;
      return null;
    } 
    c = '\001';
    while (true) {
      int m = this.bp;
      int k = c + 1;
      c = charAt(m + c);
      if (c == '"') {
        m = this.bp;
        j = m + 0 + 1;
        String str = addSymbol(j, m + k - j - 1, i, paramSymbolTable);
        if (charAt(this.bp + k) == paramChar) {
          this.bp += k + 1 - 1;
          next();
          this.matchStat = 3;
          return str;
        } 
        this.matchStat = -1;
        return str;
      } 
      i = i * 31 + j;
      if (j == 92) {
        this.matchStat = -1;
        return null;
      } 
      int j = k;
    } 
  }
  
  public final void scanTreeSet() {
    if (this.ch == 'T') {
      next();
      if (this.ch == 'r') {
        next();
        if (this.ch == 'e') {
          next();
          if (this.ch == 'e') {
            next();
            if (this.ch == 'S') {
              next();
              if (this.ch == 'e') {
                next();
                if (this.ch == 't') {
                  next();
                  char c = this.ch;
                  if (c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == '\f' || c == '\b' || c == '[' || c == '(') {
                    this.token = 22;
                    return;
                  } 
                  throw new JSONException("scan set error");
                } 
                throw new JSONException("error parse true");
              } 
              throw new JSONException("error parse true");
            } 
            throw new JSONException("error parse true");
          } 
          throw new JSONException("error parse true");
        } 
        throw new JSONException("error parse true");
      } 
      throw new JSONException("error parse true");
    } 
    throw new JSONException("error parse true");
  }
  
  public final void scanTrue() {
    if (this.ch == 't') {
      next();
      if (this.ch == 'r') {
        next();
        if (this.ch == 'u') {
          next();
          if (this.ch == 'e') {
            next();
            char c = this.ch;
            if (c == ' ' || c == ',' || c == '}' || c == ']' || c == '\n' || c == '\r' || c == '\t' || c == '\032' || c == '\f' || c == '\b' || c == ':') {
              this.token = 6;
              return;
            } 
            throw new JSONException("scan true error");
          } 
          throw new JSONException("error parse true");
        } 
        throw new JSONException("error parse true");
      } 
      throw new JSONException("error parse true");
    } 
    throw new JSONException("error parse true");
  }
  
  public final void scanUndefined() {
    if (this.ch == 'u') {
      next();
      if (this.ch == 'n') {
        next();
        if (this.ch == 'd') {
          next();
          if (this.ch == 'e') {
            next();
            if (this.ch == 'f') {
              next();
              if (this.ch == 'i') {
                next();
                if (this.ch == 'n') {
                  next();
                  if (this.ch == 'e') {
                    next();
                    if (this.ch == 'd') {
                      next();
                      char c = this.ch;
                      if (c == ' ' || c == ',' || c == '}' || c == ']' || c == '\n' || c == '\r' || c == '\t' || c == '\032' || c == '\f' || c == '\b') {
                        this.token = 23;
                        return;
                      } 
                      throw new JSONException("scan false error");
                    } 
                    throw new JSONException("error parse false");
                  } 
                  throw new JSONException("error parse false");
                } 
                throw new JSONException("error parse false");
              } 
              throw new JSONException("error parse false");
            } 
            throw new JSONException("error parse false");
          } 
          throw new JSONException("error parse false");
        } 
        throw new JSONException("error parse false");
      } 
      throw new JSONException("error parse false");
    } 
    throw new JSONException("error parse false");
  }
  
  public final void skipWhitespace() {
    while (true) {
      char c = this.ch;
      boolean[] arrayOfBoolean = whitespaceFlags;
      if (c < arrayOfBoolean.length && arrayOfBoolean[c]) {
        next();
        continue;
      } 
      break;
    } 
  }
  
  public final String stringDefaultValue() {
    return isEnabled(Feature.InitStringFieldAsEmpty) ? "" : null;
  }
  
  public abstract String stringVal();
  
  public abstract String subString(int paramInt1, int paramInt2);
  
  public final int token() {
    return this.token;
  }
  
  public final String tokenName() {
    return JSONToken.name(this.token);
  }
  
  static {
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    hashMap.put("null", Integer.valueOf(8));
    hashMap.put("new", Integer.valueOf(9));
    hashMap.put("true", Integer.valueOf(6));
    hashMap.put("false", Integer.valueOf(7));
    hashMap.put("undefined", Integer.valueOf(23));
    DEFAULT_KEYWORDS = (Map)hashMap;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\JSONLexerBase.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */