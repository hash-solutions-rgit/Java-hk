package okhttp3.internal.http;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ByteString;

public final class HttpHeaders {
  private static final ByteString QUOTED_STRING_DELIMITERS = ByteString.encodeUtf8("\"\\");
  
  private static final ByteString TOKEN_DELIMITERS = ByteString.encodeUtf8("\t ,=");
  
  public static long contentLength(Headers paramHeaders) {
    return stringToLong(paramHeaders.get("Content-Length"));
  }
  
  public static long contentLength(Response paramResponse) {
    return contentLength(paramResponse.headers());
  }
  
  public static boolean hasBody(Response paramResponse) {
    if (paramResponse.request().method().equals("HEAD"))
      return false; 
    int i = paramResponse.code();
    return ((i < 100 || i >= 200) && i != 204 && i != 304) ? true : ((contentLength(paramResponse) != -1L || "chunked".equalsIgnoreCase(paramResponse.header("Transfer-Encoding"))));
  }
  
  public static boolean hasVaryAll(Headers paramHeaders) {
    return varyFields(paramHeaders).contains("*");
  }
  
  public static boolean hasVaryAll(Response paramResponse) {
    return hasVaryAll(paramResponse.headers());
  }
  
  private static void parseChallengeHeader(List<Challenge> paramList, Buffer paramBuffer) {
    label51: while (true) {
      String str = null;
      while (true) {
        String str2 = str;
        if (str == null) {
          skipWhitespaceAndCommas(paramBuffer);
          str = readToken(paramBuffer);
          str2 = str;
          if (str == null)
            return; 
        } 
        boolean bool1 = skipWhitespaceAndCommas(paramBuffer);
        String str1 = readToken(paramBuffer);
        if (str1 == null) {
          if (!paramBuffer.exhausted())
            return; 
          paramList.add(new Challenge(str2, Collections.emptyMap()));
          return;
        } 
        int i = skipAll(paramBuffer, (byte)61);
        boolean bool2 = skipWhitespaceAndCommas(paramBuffer);
        if (!bool1 && (bool2 || paramBuffer.exhausted())) {
          StringBuilder stringBuilder = new StringBuilder();
          stringBuilder.append(str1);
          stringBuilder.append(repeat('=', i));
          paramList.add(new Challenge(str2, Collections.singletonMap(null, stringBuilder.toString())));
          continue label51;
        } 
        LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
        i += skipAll(paramBuffer, (byte)61);
        while (true) {
          str = str1;
          str1 = null;
        } 
        break;
      } 
      break;
    } 
  }
  
  public static List<Challenge> parseChallenges(Headers paramHeaders, String paramString) {
    ArrayList<Challenge> arrayList = new ArrayList();
    for (byte b = 0; b < paramHeaders.size(); b++) {
      if (paramString.equalsIgnoreCase(paramHeaders.name(b)))
        parseChallengeHeader(arrayList, (new Buffer()).writeUtf8(paramHeaders.value(b))); 
    } 
    return arrayList;
  }
  
  public static int parseSeconds(String paramString, int paramInt) {
    try {
      long l = Long.parseLong(paramString);
      return (l > 2147483647L) ? Integer.MAX_VALUE : ((l < 0L) ? 0 : (int)l);
    } catch (NumberFormatException numberFormatException) {
      return paramInt;
    } 
  }
  
  private static String readQuotedString(Buffer paramBuffer) {
    if (paramBuffer.readByte() == 34) {
      Buffer buffer = new Buffer();
      while (true) {
        long l = paramBuffer.indexOfElement(QUOTED_STRING_DELIMITERS);
        if (l == -1L)
          return null; 
        if (paramBuffer.getByte(l) == 34) {
          buffer.write(paramBuffer, l);
          paramBuffer.readByte();
          return buffer.readUtf8();
        } 
        if (paramBuffer.size() == l + 1L)
          return null; 
        buffer.write(paramBuffer, l);
        paramBuffer.readByte();
        buffer.write(paramBuffer, 1L);
      } 
    } 
    throw new IllegalArgumentException();
  }
  
  private static String readToken(Buffer paramBuffer) {
    try {
      long l2 = paramBuffer.indexOfElement(TOKEN_DELIMITERS);
      long l1 = l2;
      if (l2 == -1L)
        l1 = paramBuffer.size(); 
      if (l1 != 0L) {
        String str = paramBuffer.readUtf8(l1);
      } else {
        paramBuffer = null;
      } 
      return (String)paramBuffer;
    } catch (EOFException eOFException) {
      throw new AssertionError();
    } 
  }
  
  public static void receiveHeaders(CookieJar paramCookieJar, HttpUrl paramHttpUrl, Headers paramHeaders) {
    if (paramCookieJar == CookieJar.NO_COOKIES)
      return; 
    List list = Cookie.parseAll(paramHttpUrl, paramHeaders);
    if (list.isEmpty())
      return; 
    paramCookieJar.saveFromResponse(paramHttpUrl, list);
  }
  
  private static String repeat(char paramChar, int paramInt) {
    char[] arrayOfChar = new char[paramInt];
    Arrays.fill(arrayOfChar, paramChar);
    return new String(arrayOfChar);
  }
  
  private static int skipAll(Buffer paramBuffer, byte paramByte) {
    byte b = 0;
    while (!paramBuffer.exhausted() && paramBuffer.getByte(0L) == paramByte) {
      b++;
      paramBuffer.readByte();
    } 
    return b;
  }
  
  public static int skipUntil(String paramString1, int paramInt, String paramString2) {
    while (paramInt < paramString1.length() && paramString2.indexOf(paramString1.charAt(paramInt)) == -1)
      paramInt++; 
    return paramInt;
  }
  
  public static int skipWhitespace(String paramString, int paramInt) {
    while (paramInt < paramString.length()) {
      char c = paramString.charAt(paramInt);
      if (c != ' ' && c != '\t')
        break; 
      paramInt++;
    } 
    return paramInt;
  }
  
  private static boolean skipWhitespaceAndCommas(Buffer paramBuffer) {
    boolean bool = false;
    while (!paramBuffer.exhausted()) {
      byte b = paramBuffer.getByte(0L);
      if (b == 44) {
        paramBuffer.readByte();
        bool = true;
        continue;
      } 
      if (b == 32 || b == 9)
        paramBuffer.readByte(); 
    } 
    return bool;
  }
  
  private static long stringToLong(String paramString) {
    long l = -1L;
    if (paramString == null)
      return -1L; 
    try {
      long l1 = Long.parseLong(paramString);
      l = l1;
    } catch (NumberFormatException numberFormatException) {}
    return l;
  }
  
  public static Set<String> varyFields(Headers paramHeaders) {
    Set<?> set = Collections.emptySet();
    int i = paramHeaders.size();
    for (byte b = 0; b < i; b++) {
      if ("Vary".equalsIgnoreCase(paramHeaders.name(b))) {
        String str = paramHeaders.value(b);
        Set<?> set1 = set;
        if (set.isEmpty())
          set1 = new TreeSet(String.CASE_INSENSITIVE_ORDER); 
        String[] arrayOfString = str.split(",");
        int j = arrayOfString.length;
        byte b1 = 0;
        while (true) {
          set = set1;
          if (b1 < j) {
            set1.add(arrayOfString[b1].trim());
            b1++;
            continue;
          } 
          break;
        } 
      } 
    } 
    return (Set)set;
  }
  
  private static Set<String> varyFields(Response paramResponse) {
    return varyFields(paramResponse.headers());
  }
  
  public static Headers varyHeaders(Headers paramHeaders1, Headers paramHeaders2) {
    Set<String> set = varyFields(paramHeaders2);
    if (set.isEmpty())
      return Util.EMPTY_HEADERS; 
    Headers.Builder builder = new Headers.Builder();
    byte b = 0;
    int i = paramHeaders1.size();
    while (b < i) {
      String str = paramHeaders1.name(b);
      if (set.contains(str))
        builder.add(str, paramHeaders1.value(b)); 
      b++;
    } 
    return builder.build();
  }
  
  public static Headers varyHeaders(Response paramResponse) {
    return varyHeaders(paramResponse.networkResponse().request().headers(), paramResponse.headers());
  }
  
  public static boolean varyMatches(Response paramResponse, Headers paramHeaders, Request paramRequest) {
    for (String str : varyFields(paramResponse)) {
      if (!Objects.equals(paramHeaders.values(str), paramRequest.headers(str)))
        return false; 
    } 
    return true;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\internal\http\HttpHeaders.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */