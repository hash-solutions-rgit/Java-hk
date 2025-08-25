package okhttp3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpDate;

public final class Cookie {
  private static final Pattern DAY_OF_MONTH_PATTERN;
  
  private static final Pattern MONTH_PATTERN;
  
  private static final Pattern TIME_PATTERN;
  
  private static final Pattern YEAR_PATTERN = Pattern.compile("(\\d{2,4})[^\\d]*");
  
  private final String domain;
  
  private final long expiresAt;
  
  private final boolean hostOnly;
  
  private final boolean httpOnly;
  
  private final String name;
  
  private final String path;
  
  private final boolean persistent;
  
  private final boolean secure;
  
  private final String value;
  
  static {
    MONTH_PATTERN = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    DAY_OF_MONTH_PATTERN = Pattern.compile("(\\d{1,2})[^\\d]*");
    TIME_PATTERN = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
  }
  
  private Cookie(String paramString1, String paramString2, long paramLong, String paramString3, String paramString4, boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4) {
    this.name = paramString1;
    this.value = paramString2;
    this.expiresAt = paramLong;
    this.domain = paramString3;
    this.path = paramString4;
    this.secure = paramBoolean1;
    this.httpOnly = paramBoolean2;
    this.hostOnly = paramBoolean3;
    this.persistent = paramBoolean4;
  }
  
  Cookie(Builder paramBuilder) {
    Objects.requireNonNull(paramBuilder.name, "builder.name == null");
    Objects.requireNonNull(paramBuilder.value, "builder.value == null");
    Objects.requireNonNull(paramBuilder.domain, "builder.domain == null");
    this.name = paramBuilder.name;
    this.value = paramBuilder.value;
    this.expiresAt = paramBuilder.expiresAt;
    this.domain = paramBuilder.domain;
    this.path = paramBuilder.path;
    this.secure = paramBuilder.secure;
    this.httpOnly = paramBuilder.httpOnly;
    this.persistent = paramBuilder.persistent;
    this.hostOnly = paramBuilder.hostOnly;
  }
  
  private static int dateCharacterOffset(String paramString, int paramInt1, int paramInt2, boolean paramBoolean) {
    while (paramInt1 < paramInt2) {
      char c = paramString.charAt(paramInt1);
      if ((c < ' ' && c != '\t') || c >= '' || (c >= '0' && c <= '9') || (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == ':') {
        c = '\001';
      } else {
        c = Character.MIN_VALUE;
      } 
      if (c == (paramBoolean ^ true))
        return paramInt1; 
      paramInt1++;
    } 
    return paramInt2;
  }
  
  private static boolean domainMatch(String paramString1, String paramString2) {
    return paramString1.equals(paramString2) ? true : ((paramString1.endsWith(paramString2) && paramString1.charAt(paramString1.length() - paramString2.length() - 1) == '.' && !Util.verifyAsIpAddress(paramString1)));
  }
  
  @Nullable
  static Cookie parse(long paramLong, HttpUrl paramHttpUrl, String paramString) {
    // Byte code:
    //   0: aload_3
    //   1: invokevirtual length : ()I
    //   4: istore #5
    //   6: aload_3
    //   7: iconst_0
    //   8: iload #5
    //   10: bipush #59
    //   12: invokestatic delimiterOffset : (Ljava/lang/String;IIC)I
    //   15: istore #6
    //   17: aload_3
    //   18: iconst_0
    //   19: iload #6
    //   21: bipush #61
    //   23: invokestatic delimiterOffset : (Ljava/lang/String;IIC)I
    //   26: istore #4
    //   28: iload #4
    //   30: iload #6
    //   32: if_icmpne -> 37
    //   35: aconst_null
    //   36: areturn
    //   37: aload_3
    //   38: iconst_0
    //   39: iload #4
    //   41: invokestatic trimSubstring : (Ljava/lang/String;II)Ljava/lang/String;
    //   44: astore #27
    //   46: aload #27
    //   48: invokevirtual isEmpty : ()Z
    //   51: ifne -> 726
    //   54: aload #27
    //   56: invokestatic indexOfControlOrNonAscii : (Ljava/lang/String;)I
    //   59: iconst_m1
    //   60: if_icmpeq -> 66
    //   63: goto -> 726
    //   66: aload_3
    //   67: iload #4
    //   69: iconst_1
    //   70: iadd
    //   71: iload #6
    //   73: invokestatic trimSubstring : (Ljava/lang/String;II)Ljava/lang/String;
    //   76: astore #28
    //   78: aload #28
    //   80: invokestatic indexOfControlOrNonAscii : (Ljava/lang/String;)I
    //   83: iconst_m1
    //   84: if_icmpeq -> 89
    //   87: aconst_null
    //   88: areturn
    //   89: iload #6
    //   91: iconst_1
    //   92: iadd
    //   93: istore #4
    //   95: iconst_0
    //   96: istore #19
    //   98: iconst_0
    //   99: istore #18
    //   101: iload #18
    //   103: istore #16
    //   105: aconst_null
    //   106: astore #24
    //   108: iconst_1
    //   109: istore #17
    //   111: ldc2_w -1
    //   114: lstore #10
    //   116: ldc2_w 253402300799999
    //   119: lstore #8
    //   121: aconst_null
    //   122: astore #23
    //   124: iload #4
    //   126: iload #5
    //   128: if_icmpge -> 498
    //   131: aload_3
    //   132: iload #4
    //   134: iload #5
    //   136: bipush #59
    //   138: invokestatic delimiterOffset : (Ljava/lang/String;IIC)I
    //   141: istore #6
    //   143: aload_3
    //   144: iload #4
    //   146: iload #6
    //   148: bipush #61
    //   150: invokestatic delimiterOffset : (Ljava/lang/String;IIC)I
    //   153: istore #7
    //   155: aload_3
    //   156: iload #4
    //   158: iload #7
    //   160: invokestatic trimSubstring : (Ljava/lang/String;II)Ljava/lang/String;
    //   163: astore #29
    //   165: iload #7
    //   167: iload #6
    //   169: if_icmpge -> 187
    //   172: aload_3
    //   173: iload #7
    //   175: iconst_1
    //   176: iadd
    //   177: iload #6
    //   179: invokestatic trimSubstring : (Ljava/lang/String;II)Ljava/lang/String;
    //   182: astore #25
    //   184: goto -> 191
    //   187: ldc ''
    //   189: astore #25
    //   191: aload #29
    //   193: ldc 'expires'
    //   195: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
    //   198: ifeq -> 221
    //   201: aload #25
    //   203: iconst_0
    //   204: aload #25
    //   206: invokevirtual length : ()I
    //   209: invokestatic parseExpires : (Ljava/lang/String;II)J
    //   212: lstore #12
    //   214: lload #12
    //   216: lstore #8
    //   218: goto -> 242
    //   221: aload #29
    //   223: ldc 'max-age'
    //   225: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
    //   228: ifeq -> 272
    //   231: aload #25
    //   233: invokestatic parseMaxAge : (Ljava/lang/String;)J
    //   236: lstore #12
    //   238: lload #12
    //   240: lstore #10
    //   242: iconst_1
    //   243: istore #22
    //   245: aload #23
    //   247: astore #25
    //   249: aload #24
    //   251: astore #26
    //   253: iload #19
    //   255: istore #20
    //   257: iload #17
    //   259: istore #21
    //   261: lload #10
    //   263: lstore #12
    //   265: lload #8
    //   267: lstore #14
    //   269: goto -> 461
    //   272: aload #29
    //   274: ldc 'domain'
    //   276: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
    //   279: ifeq -> 315
    //   282: aload #25
    //   284: invokestatic parseDomain : (Ljava/lang/String;)Ljava/lang/String;
    //   287: astore #26
    //   289: iconst_0
    //   290: istore #21
    //   292: aload #23
    //   294: astore #25
    //   296: iload #19
    //   298: istore #20
    //   300: iload #16
    //   302: istore #22
    //   304: lload #10
    //   306: lstore #12
    //   308: lload #8
    //   310: lstore #14
    //   312: goto -> 461
    //   315: aload #29
    //   317: ldc 'path'
    //   319: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
    //   322: ifeq -> 352
    //   325: aload #24
    //   327: astore #26
    //   329: iload #19
    //   331: istore #20
    //   333: iload #17
    //   335: istore #21
    //   337: iload #16
    //   339: istore #22
    //   341: lload #10
    //   343: lstore #12
    //   345: lload #8
    //   347: lstore #14
    //   349: goto -> 461
    //   352: aload #29
    //   354: ldc 'secure'
    //   356: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
    //   359: ifeq -> 392
    //   362: iconst_1
    //   363: istore #20
    //   365: aload #23
    //   367: astore #25
    //   369: aload #24
    //   371: astore #26
    //   373: iload #17
    //   375: istore #21
    //   377: iload #16
    //   379: istore #22
    //   381: lload #10
    //   383: lstore #12
    //   385: lload #8
    //   387: lstore #14
    //   389: goto -> 461
    //   392: aload #23
    //   394: astore #25
    //   396: aload #24
    //   398: astore #26
    //   400: iload #19
    //   402: istore #20
    //   404: iload #17
    //   406: istore #21
    //   408: iload #16
    //   410: istore #22
    //   412: lload #10
    //   414: lstore #12
    //   416: lload #8
    //   418: lstore #14
    //   420: aload #29
    //   422: ldc 'httponly'
    //   424: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
    //   427: ifeq -> 461
    //   430: iconst_1
    //   431: istore #18
    //   433: lload #8
    //   435: lstore #14
    //   437: lload #10
    //   439: lstore #12
    //   441: iload #16
    //   443: istore #22
    //   445: iload #17
    //   447: istore #21
    //   449: iload #19
    //   451: istore #20
    //   453: aload #24
    //   455: astore #26
    //   457: aload #23
    //   459: astore #25
    //   461: iload #6
    //   463: iconst_1
    //   464: iadd
    //   465: istore #4
    //   467: aload #25
    //   469: astore #23
    //   471: aload #26
    //   473: astore #24
    //   475: iload #20
    //   477: istore #19
    //   479: iload #21
    //   481: istore #17
    //   483: iload #22
    //   485: istore #16
    //   487: lload #12
    //   489: lstore #10
    //   491: lload #14
    //   493: lstore #8
    //   495: goto -> 124
    //   498: ldc2_w -9223372036854775808
    //   501: lstore #12
    //   503: lload #10
    //   505: ldc2_w -9223372036854775808
    //   508: lcmp
    //   509: ifne -> 518
    //   512: lload #12
    //   514: lstore_0
    //   515: goto -> 587
    //   518: lload #10
    //   520: ldc2_w -1
    //   523: lcmp
    //   524: ifeq -> 584
    //   527: lload #10
    //   529: ldc2_w 9223372036854775
    //   532: lcmp
    //   533: ifgt -> 547
    //   536: lload #10
    //   538: ldc2_w 1000
    //   541: lmul
    //   542: lstore #8
    //   544: goto -> 552
    //   547: ldc2_w 9223372036854775807
    //   550: lstore #8
    //   552: lload_0
    //   553: lload #8
    //   555: ladd
    //   556: lstore #8
    //   558: lload #8
    //   560: lload_0
    //   561: lcmp
    //   562: iflt -> 577
    //   565: lload #8
    //   567: lstore_0
    //   568: lload #8
    //   570: ldc2_w 253402300799999
    //   573: lcmp
    //   574: ifle -> 515
    //   577: ldc2_w 253402300799999
    //   580: lstore_0
    //   581: goto -> 587
    //   584: lload #8
    //   586: lstore_0
    //   587: aload_2
    //   588: invokevirtual host : ()Ljava/lang/String;
    //   591: astore #25
    //   593: aload #24
    //   595: ifnonnull -> 604
    //   598: aload #25
    //   600: astore_3
    //   601: goto -> 619
    //   604: aload #25
    //   606: aload #24
    //   608: invokestatic domainMatch : (Ljava/lang/String;Ljava/lang/String;)Z
    //   611: ifne -> 616
    //   614: aconst_null
    //   615: areturn
    //   616: aload #24
    //   618: astore_3
    //   619: aload #25
    //   621: invokevirtual length : ()I
    //   624: aload_3
    //   625: invokevirtual length : ()I
    //   628: if_icmpeq -> 643
    //   631: invokestatic get : ()Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;
    //   634: aload_3
    //   635: invokevirtual getEffectiveTldPlusOne : (Ljava/lang/String;)Ljava/lang/String;
    //   638: ifnonnull -> 643
    //   641: aconst_null
    //   642: areturn
    //   643: ldc '/'
    //   645: astore #24
    //   647: aload #23
    //   649: ifnull -> 671
    //   652: aload #23
    //   654: ldc '/'
    //   656: invokevirtual startsWith : (Ljava/lang/String;)Z
    //   659: ifne -> 665
    //   662: goto -> 671
    //   665: aload #23
    //   667: astore_2
    //   668: goto -> 703
    //   671: aload_2
    //   672: invokevirtual encodedPath : ()Ljava/lang/String;
    //   675: astore #23
    //   677: aload #23
    //   679: bipush #47
    //   681: invokevirtual lastIndexOf : (I)I
    //   684: istore #4
    //   686: aload #24
    //   688: astore_2
    //   689: iload #4
    //   691: ifeq -> 703
    //   694: aload #23
    //   696: iconst_0
    //   697: iload #4
    //   699: invokevirtual substring : (II)Ljava/lang/String;
    //   702: astore_2
    //   703: new okhttp3/Cookie
    //   706: dup
    //   707: aload #27
    //   709: aload #28
    //   711: lload_0
    //   712: aload_3
    //   713: aload_2
    //   714: iload #19
    //   716: iload #18
    //   718: iload #17
    //   720: iload #16
    //   722: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZZZZ)V
    //   725: areturn
    //   726: aconst_null
    //   727: areturn
    //   728: astore #25
    //   730: aload #23
    //   732: astore #25
    //   734: aload #24
    //   736: astore #26
    //   738: iload #19
    //   740: istore #20
    //   742: iload #17
    //   744: istore #21
    //   746: iload #16
    //   748: istore #22
    //   750: lload #10
    //   752: lstore #12
    //   754: lload #8
    //   756: lstore #14
    //   758: goto -> 461
    // Exception table:
    //   from	to	target	type
    //   201	214	728	java/lang/IllegalArgumentException
    //   231	238	728	java/lang/NumberFormatException
    //   282	289	728	java/lang/IllegalArgumentException
  }
  
  @Nullable
  public static Cookie parse(HttpUrl paramHttpUrl, String paramString) {
    return parse(System.currentTimeMillis(), paramHttpUrl, paramString);
  }
  
  public static List<Cookie> parseAll(HttpUrl paramHttpUrl, Headers paramHeaders) {
    List<?> list;
    ArrayList<Cookie> arrayList;
    List<String> list1 = paramHeaders.values("Set-Cookie");
    int i = list1.size();
    Headers headers = null;
    byte b = 0;
    while (b < i) {
      ArrayList<Cookie> arrayList1;
      Cookie cookie = parse(paramHttpUrl, list1.get(b));
      if (cookie == null) {
        paramHeaders = headers;
      } else {
        paramHeaders = headers;
        if (headers == null)
          arrayList1 = new ArrayList(); 
        arrayList1.add(cookie);
      } 
      b++;
      arrayList = arrayList1;
    } 
    if (arrayList != null) {
      list = Collections.unmodifiableList(arrayList);
    } else {
      list = Collections.emptyList();
    } 
    return (List)list;
  }
  
  private static String parseDomain(String paramString) {
    if (!paramString.endsWith(".")) {
      String str = paramString;
      if (paramString.startsWith("."))
        str = paramString.substring(1); 
      paramString = Util.canonicalizeHost(str);
      if (paramString != null)
        return paramString; 
      throw new IllegalArgumentException();
    } 
    throw new IllegalArgumentException();
  }
  
  private static long parseExpires(String paramString, int paramInt1, int paramInt2) {
    Object object1;
    Object object2;
    Object object3;
    Object object4;
    int i1 = dateCharacterOffset(paramString, paramInt1, paramInt2, false);
    Matcher matcher = TIME_PATTERN.matcher(paramString);
    int i2 = -1;
    int n = -1;
    paramInt1 = n;
    int i = paramInt1;
    int j = i;
    int k = j;
    int m = j;
    j = paramInt1;
    paramInt1 = i2;
    while (i1 < paramInt2) {
      int i3 = dateCharacterOffset(paramString, i1 + 1, paramInt2, true);
      matcher.region(i1, i3);
      if (n == -1 && matcher.usePattern(TIME_PATTERN).matches()) {
        i1 = Integer.parseInt(matcher.group(1));
        int i4 = Integer.parseInt(matcher.group(2));
        int i5 = Integer.parseInt(matcher.group(3));
        i2 = paramInt1;
        Object object9 = object2;
        Object object10 = object1;
        continue;
      } 
      if (object2 == -1 && matcher.usePattern(DAY_OF_MONTH_PATTERN).matches()) {
        int i4 = Integer.parseInt(matcher.group(1));
        i2 = paramInt1;
        i1 = n;
        Object object9 = object1;
        Object object10 = object4;
        Object object11 = object3;
        continue;
      } 
      if (object1 == -1) {
        Pattern pattern = MONTH_PATTERN;
        if (matcher.usePattern(pattern).matches()) {
          String str = matcher.group(1).toLowerCase(Locale.US);
          int i4 = pattern.pattern().indexOf(str) / 4;
          i2 = paramInt1;
          i1 = n;
          Object object9 = object2;
          Object object10 = object4;
          Object object11 = object3;
          continue;
        } 
      } 
      i2 = paramInt1;
      i1 = n;
      Object object5 = object2;
      Object object6 = object1;
      Object object7 = object4;
      Object object8 = object3;
      if (paramInt1 == -1) {
        i2 = paramInt1;
        i1 = n;
        object5 = object2;
        object6 = object1;
        object7 = object4;
        object8 = object3;
        if (matcher.usePattern(YEAR_PATTERN).matches()) {
          i2 = Integer.parseInt(matcher.group(1));
          object8 = object3;
          object7 = object4;
          object6 = object1;
          object5 = object2;
          i1 = n;
        } 
      } 
      continue;
      i3 = dateCharacterOffset(paramString, SYNTHETIC_LOCAL_VARIABLE_14 + 1, paramInt2, false);
      paramInt1 = i2;
      n = i1;
      object2 = SYNTHETIC_LOCAL_VARIABLE_10;
      object1 = SYNTHETIC_LOCAL_VARIABLE_11;
      object4 = SYNTHETIC_LOCAL_VARIABLE_12;
      object3 = SYNTHETIC_LOCAL_VARIABLE_13;
      i1 = i3;
    } 
    paramInt2 = paramInt1;
    if (paramInt1 >= 70) {
      paramInt2 = paramInt1;
      if (paramInt1 <= 99)
        paramInt2 = paramInt1 + 1900; 
    } 
    paramInt1 = paramInt2;
    if (paramInt2 >= 0) {
      paramInt1 = paramInt2;
      if (paramInt2 <= 69)
        paramInt1 = paramInt2 + 2000; 
    } 
    if (paramInt1 >= 1601) {
      if (object1 != -1) {
        if (object2 >= true && object2 <= 31) {
          if (n >= 0 && n <= 23) {
            if (object4 >= null && object4 <= 59) {
              if (object3 >= null && object3 <= 59) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(Util.UTC);
                gregorianCalendar.setLenient(false);
                gregorianCalendar.set(1, paramInt1);
                gregorianCalendar.set(2, object1 - 1);
                gregorianCalendar.set(5, object2);
                gregorianCalendar.set(11, n);
                gregorianCalendar.set(12, object4);
                gregorianCalendar.set(13, object3);
                gregorianCalendar.set(14, 0);
                return gregorianCalendar.getTimeInMillis();
              } 
              throw new IllegalArgumentException();
            } 
            throw new IllegalArgumentException();
          } 
          throw new IllegalArgumentException();
        } 
        throw new IllegalArgumentException();
      } 
      throw new IllegalArgumentException();
    } 
    throw new IllegalArgumentException();
  }
  
  private static long parseMaxAge(String paramString) {
    long l = Long.MIN_VALUE;
    try {
      long l1 = Long.parseLong(paramString);
      if (l1 > 0L)
        l = l1; 
      return l;
    } catch (NumberFormatException numberFormatException) {
      if (paramString.matches("-?\\d+")) {
        if (!paramString.startsWith("-"))
          l = Long.MAX_VALUE; 
        return l;
      } 
      throw numberFormatException;
    } 
  }
  
  private static boolean pathMatch(HttpUrl paramHttpUrl, String paramString) {
    String str = paramHttpUrl.encodedPath();
    if (str.equals(paramString))
      return true; 
    if (str.startsWith(paramString)) {
      if (paramString.endsWith("/"))
        return true; 
      if (str.charAt(paramString.length()) == '/')
        return true; 
    } 
    return false;
  }
  
  public String domain() {
    return this.domain;
  }
  
  public boolean equals(@Nullable Object paramObject) {
    boolean bool = paramObject instanceof Cookie;
    boolean bool1 = false;
    if (!bool)
      return false; 
    paramObject = paramObject;
    bool = bool1;
    if (((Cookie)paramObject).name.equals(this.name)) {
      bool = bool1;
      if (((Cookie)paramObject).value.equals(this.value)) {
        bool = bool1;
        if (((Cookie)paramObject).domain.equals(this.domain)) {
          bool = bool1;
          if (((Cookie)paramObject).path.equals(this.path)) {
            bool = bool1;
            if (((Cookie)paramObject).expiresAt == this.expiresAt) {
              bool = bool1;
              if (((Cookie)paramObject).secure == this.secure) {
                bool = bool1;
                if (((Cookie)paramObject).httpOnly == this.httpOnly) {
                  bool = bool1;
                  if (((Cookie)paramObject).persistent == this.persistent) {
                    bool = bool1;
                    if (((Cookie)paramObject).hostOnly == this.hostOnly)
                      bool = true; 
                  } 
                } 
              } 
            } 
          } 
        } 
      } 
    } 
    return bool;
  }
  
  public long expiresAt() {
    return this.expiresAt;
  }
  
  public int hashCode() {
    int i = this.name.hashCode();
    int j = this.value.hashCode();
    int k = this.domain.hashCode();
    int m = this.path.hashCode();
    long l = this.expiresAt;
    return ((((((((527 + i) * 31 + j) * 31 + k) * 31 + m) * 31 + (int)(l ^ l >>> 32L)) * 31 + (this.secure ^ true)) * 31 + (this.httpOnly ^ true)) * 31 + (this.persistent ^ true)) * 31 + (this.hostOnly ^ true);
  }
  
  public boolean hostOnly() {
    return this.hostOnly;
  }
  
  public boolean httpOnly() {
    return this.httpOnly;
  }
  
  public boolean matches(HttpUrl paramHttpUrl) {
    boolean bool;
    if (this.hostOnly) {
      bool = paramHttpUrl.host().equals(this.domain);
    } else {
      bool = domainMatch(paramHttpUrl.host(), this.domain);
    } 
    return !bool ? false : (!pathMatch(paramHttpUrl, this.path) ? false : (!(this.secure && !paramHttpUrl.isHttps())));
  }
  
  public String name() {
    return this.name;
  }
  
  public String path() {
    return this.path;
  }
  
  public boolean persistent() {
    return this.persistent;
  }
  
  public boolean secure() {
    return this.secure;
  }
  
  public String toString() {
    return toString(false);
  }
  
  String toString(boolean paramBoolean) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(this.name);
    stringBuilder.append('=');
    stringBuilder.append(this.value);
    if (this.persistent)
      if (this.expiresAt == Long.MIN_VALUE) {
        stringBuilder.append("; max-age=0");
      } else {
        stringBuilder.append("; expires=");
        stringBuilder.append(HttpDate.format(new Date(this.expiresAt)));
      }  
    if (!this.hostOnly) {
      stringBuilder.append("; domain=");
      if (paramBoolean)
        stringBuilder.append("."); 
      stringBuilder.append(this.domain);
    } 
    stringBuilder.append("; path=");
    stringBuilder.append(this.path);
    if (this.secure)
      stringBuilder.append("; secure"); 
    if (this.httpOnly)
      stringBuilder.append("; httponly"); 
    return stringBuilder.toString();
  }
  
  public String value() {
    return this.value;
  }
  
  public static final class Builder {
    @Nullable
    String domain;
    
    long expiresAt = 253402300799999L;
    
    boolean hostOnly;
    
    boolean httpOnly;
    
    @Nullable
    String name;
    
    String path = "/";
    
    boolean persistent;
    
    boolean secure;
    
    @Nullable
    String value;
    
    private Builder domain(String param1String, boolean param1Boolean) {
      Objects.requireNonNull(param1String, "domain == null");
      String str = Util.canonicalizeHost(param1String);
      if (str != null) {
        this.domain = str;
        this.hostOnly = param1Boolean;
        return this;
      } 
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("unexpected domain: ");
      stringBuilder.append(param1String);
      throw new IllegalArgumentException(stringBuilder.toString());
    }
    
    public Cookie build() {
      return new Cookie(this);
    }
    
    public Builder domain(String param1String) {
      return domain(param1String, false);
    }
    
    public Builder expiresAt(long param1Long) {
      long l = param1Long;
      if (param1Long <= 0L)
        l = Long.MIN_VALUE; 
      param1Long = l;
      if (l > 253402300799999L)
        param1Long = 253402300799999L; 
      this.expiresAt = param1Long;
      this.persistent = true;
      return this;
    }
    
    public Builder hostOnlyDomain(String param1String) {
      return domain(param1String, true);
    }
    
    public Builder httpOnly() {
      this.httpOnly = true;
      return this;
    }
    
    public Builder name(String param1String) {
      Objects.requireNonNull(param1String, "name == null");
      if (param1String.trim().equals(param1String)) {
        this.name = param1String;
        return this;
      } 
      throw new IllegalArgumentException("name is not trimmed");
    }
    
    public Builder path(String param1String) {
      if (param1String.startsWith("/")) {
        this.path = param1String;
        return this;
      } 
      throw new IllegalArgumentException("path must start with '/'");
    }
    
    public Builder secure() {
      this.secure = true;
      return this;
    }
    
    public Builder value(String param1String) {
      Objects.requireNonNull(param1String, "value == null");
      if (param1String.trim().equals(param1String)) {
        this.value = param1String;
        return this;
      } 
      throw new IllegalArgumentException("value is not trimmed");
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\Cookie.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */