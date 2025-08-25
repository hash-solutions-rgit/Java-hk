package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.util.Base64;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

public final class JSONScanner extends JSONLexerBase {
  protected static final char[] typeFieldName;
  
  public final int ISO8601_LEN_0 = 10;
  
  public final int ISO8601_LEN_1 = 19;
  
  public final int ISO8601_LEN_2 = 23;
  
  private final String text;
  
  static {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("\"");
    stringBuilder.append(JSON.DEFAULT_TYPE_KEY);
    stringBuilder.append("\":\"");
    typeFieldName = stringBuilder.toString().toCharArray();
  }
  
  public JSONScanner(String paramString) {
    this(paramString, JSON.DEFAULT_PARSER_FEATURE);
  }
  
  public JSONScanner(String paramString, int paramInt) {
    this.features = paramInt;
    this.text = paramString;
    this.bp = -1;
    next();
    if (this.ch == '﻿')
      next(); 
  }
  
  public JSONScanner(char[] paramArrayOfchar, int paramInt) {
    this(paramArrayOfchar, paramInt, JSON.DEFAULT_PARSER_FEATURE);
  }
  
  public JSONScanner(char[] paramArrayOfchar, int paramInt1, int paramInt2) {
    this(new String(paramArrayOfchar, 0, paramInt1), paramInt2);
  }
  
  static boolean checkDate(char paramChar1, char paramChar2, char paramChar3, char paramChar4, char paramChar5, char paramChar6, int paramInt1, int paramInt2) {
    if (paramChar1 != '1' && paramChar1 != '2')
      return false; 
    if (paramChar2 < '0' || paramChar2 > '9' || paramChar3 < '0' || paramChar3 > '9' || paramChar4 < '0' || paramChar4 > '9')
      return false; 
    if (paramChar5 == '0') {
      if (paramChar6 < '1' || paramChar6 > '9')
        return false; 
    } else if (paramChar5 == '1') {
      if (paramChar6 != '0' && paramChar6 != '1' && paramChar6 != '2')
        return false; 
    } else {
      return false;
    } 
    if (paramInt1 == 48) {
      if (paramInt2 < 49 || paramInt2 > 57)
        return false; 
    } else {
      if (paramInt1 == 49 || paramInt1 == 50)
        return !(paramInt2 < 48 || paramInt2 > 57); 
      if (paramInt1 != 51 || (paramInt2 != 48 && paramInt2 != 49))
        return false; 
    } 
    return true;
  }
  
  private boolean checkTime(char paramChar1, char paramChar2, char paramChar3, char paramChar4, char paramChar5, char paramChar6) {
    if (paramChar1 == '0') {
      if (paramChar2 < '0' || paramChar2 > '9')
        return false; 
    } else if (paramChar1 == '1') {
      if (paramChar2 < '0' || paramChar2 > '9')
        return false; 
    } else if (paramChar1 != '2' || paramChar2 < '0' || paramChar2 > '4') {
      return false;
    } 
    if (paramChar3 >= '0' && paramChar3 <= '5') {
      if (paramChar4 < '0' || paramChar4 > '9')
        return false; 
    } else if (paramChar3 == '6') {
      if (paramChar4 != '0')
        return false; 
    } else {
      return false;
    } 
    if (paramChar5 >= '0' && paramChar5 <= '5') {
      if (paramChar6 < '0' || paramChar6 > '9')
        return false; 
    } else {
      return (paramChar5 == '6') ? (!(paramChar6 != '0')) : false;
    } 
    return true;
  }
  
  private void setCalendar(char paramChar1, char paramChar2, char paramChar3, char paramChar4, char paramChar5, char paramChar6, char paramChar7, char paramChar8) {
    Locale locale = Locale.getDefault();
    this.calendar = Calendar.getInstance(TimeZone.getDefault(), locale);
    int i = digits[paramChar1];
    int j = digits[paramChar2];
    int k = digits[paramChar3];
    int m = digits[paramChar4];
    int n = digits[paramChar5];
    int i1 = digits[paramChar6];
    int i2 = digits[paramChar7];
    int i3 = digits[paramChar8];
    this.calendar.set(1, i * 1000 + j * 100 + k * 10 + m);
    this.calendar.set(2, n * 10 + i1 - 1);
    this.calendar.set(5, i2 * 10 + i3);
  }
  
  public final String addSymbol(int paramInt1, int paramInt2, int paramInt3, SymbolTable paramSymbolTable) {
    return paramSymbolTable.addSymbol(this.text, paramInt1, paramInt2, paramInt3);
  }
  
  protected final void arrayCopy(int paramInt1, char[] paramArrayOfchar, int paramInt2, int paramInt3) {
    this.text.getChars(paramInt1, paramInt3 + paramInt1, paramArrayOfchar, paramInt2);
  }
  
  public byte[] bytesValue() {
    return Base64.decodeFast(this.text, this.np + 1, this.sp);
  }
  
  public final char charAt(int paramInt) {
    return (paramInt >= this.text.length()) ? '\032' : this.text.charAt(paramInt);
  }
  
  protected final void copyTo(int paramInt1, int paramInt2, char[] paramArrayOfchar) {
    this.text.getChars(paramInt1, paramInt2 + paramInt1, paramArrayOfchar, 0);
  }
  
  public final int indexOf(char paramChar, int paramInt) {
    return this.text.indexOf(paramChar, paramInt);
  }
  
  public boolean isEOF() {
    int j = this.bp;
    int i = this.text.length();
    boolean bool2 = true;
    boolean bool1 = bool2;
    if (j != i)
      if (this.ch == '\032' && this.bp + 1 == this.text.length()) {
        bool1 = bool2;
      } else {
        bool1 = false;
      }  
    return bool1;
  }
  
  public final char next() {
    int i = this.bp + 1;
    this.bp = i;
    char c = charAt(i);
    this.ch = c;
    return c;
  }
  
  public final String numberString() {
    char c = charAt(this.np + this.sp - 1);
    int j = this.sp;
    if (c != 'L' && c != 'S' && c != 'B' && c != 'F') {
      int k = j;
      if (c == 'D') {
        k = j - 1;
        return subString(this.np, k);
      } 
      return subString(this.np, k);
    } 
    int i = j - 1;
    return subString(this.np, i);
  }
  
  public boolean scanISO8601DateIfMatch() {
    return scanISO8601DateIfMatch(true);
  }
  
  public boolean scanISO8601DateIfMatch(boolean paramBoolean) {
    int j = this.text.length() - this.bp;
    if (!paramBoolean && j > 13) {
      char c16 = charAt(this.bp);
      char c12 = charAt(this.bp + 1);
      char c15 = charAt(this.bp + 2);
      char c10 = charAt(this.bp + 3);
      char c9 = charAt(this.bp + 4);
      char c13 = charAt(this.bp + 5);
      char c11 = charAt(this.bp + j - 1);
      char c14 = charAt(this.bp + j - 2);
      if (c16 == '/' && c12 == 'D' && c15 == 'a' && c10 == 't' && c9 == 'e' && c13 == '(' && c11 == '/' && c14 == ')') {
        byte b = -1;
        c9 = '\006';
        while (c9 < j) {
          byte b1;
          c12 = charAt(this.bp + c9);
          if (c12 == '+') {
            c11 = c9;
          } else if (c12 >= '0') {
            b1 = b;
            if (c12 > '9')
              break; 
          } else {
            break;
          } 
          c9++;
          b = b1;
        } 
        if (b == -1)
          return false; 
        int k = this.bp + 6;
        long l = Long.parseLong(subString(k, b - k));
        Locale locale = Locale.getDefault();
        this.calendar = Calendar.getInstance(TimeZone.getDefault(), locale);
        this.calendar.setTimeInMillis(l);
        this.token = 5;
        return true;
      } 
    } 
    if (j == 8 || j == 14 || j == 17) {
      int k;
      int m;
      int n = 0;
      if (paramBoolean)
        return false; 
      char c16 = charAt(this.bp);
      char c15 = charAt(this.bp + 1);
      char c13 = charAt(this.bp + 2);
      char c9 = charAt(this.bp + 3);
      char c10 = charAt(this.bp + 4);
      char c14 = charAt(this.bp + 5);
      char c12 = charAt(this.bp + 6);
      char c11 = charAt(this.bp + 7);
      if (!checkDate(c16, c15, c13, c9, c10, c14, c12, c11))
        return false; 
      setCalendar(c16, c15, c13, c9, c10, c14, c12, c11);
      if (j != 8) {
        boolean bool;
        c9 = charAt(this.bp + 8);
        c10 = charAt(this.bp + 9);
        c11 = charAt(this.bp + 10);
        c14 = charAt(this.bp + 11);
        c12 = charAt(this.bp + 12);
        c13 = charAt(this.bp + 13);
        if (!checkTime(c9, c10, c11, c14, c12, c13))
          return false; 
        if (j == 17) {
          char c19 = charAt(this.bp + 14);
          char c17 = charAt(this.bp + 15);
          char c18 = charAt(this.bp + 16);
          if (c19 < '0' || c19 > '9' || c17 < '0' || c17 > '9' || c18 < '0' || c18 > '9')
            return false; 
          bool = digits[c19] * 100 + digits[c17] * 10 + digits[c18];
        } else {
          bool = false;
        } 
        n = digits[c9];
        k = digits[c10];
        j = digits[c11] * 10 + digits[c14];
        m = digits[c12] * 10 + digits[c13];
        k = n * 10 + k;
        n = bool;
      } else {
        j = 0;
        int i1 = j;
        k = i1;
        m = i1;
      } 
      this.calendar.set(11, k);
      this.calendar.set(12, j);
      this.calendar.set(13, m);
      this.calendar.set(14, n);
      this.token = 5;
      return true;
    } 
    if (j < this.ISO8601_LEN_0)
      return false; 
    if (charAt(this.bp + 4) != '-')
      return false; 
    if (charAt(this.bp + 7) != '-')
      return false; 
    char c5 = charAt(this.bp);
    char c6 = charAt(this.bp + 1);
    char c2 = charAt(this.bp + 2);
    char c7 = charAt(this.bp + 3);
    char c3 = charAt(this.bp + 5);
    char c1 = charAt(this.bp + 6);
    char c4 = charAt(this.bp + 8);
    char c8 = charAt(this.bp + 9);
    if (!checkDate(c5, c6, c2, c7, c3, c1, c4, c8))
      return false; 
    setCalendar(c5, c6, c2, c7, c3, c1, c4, c8);
    int i = charAt(this.bp + 10);
    if (i == 84 || (i == 32 && !paramBoolean)) {
      if (j < this.ISO8601_LEN_1)
        return false; 
      if (charAt(this.bp + 13) != ':')
        return false; 
      if (charAt(this.bp + 16) != ':')
        return false; 
      c6 = charAt(this.bp + 11);
      c4 = charAt(this.bp + 12);
      c1 = charAt(this.bp + 14);
      c3 = charAt(this.bp + 15);
      c2 = charAt(this.bp + 17);
      c5 = charAt(this.bp + 18);
      if (!checkTime(c6, c4, c1, c3, c2, c5))
        return false; 
      int m = digits[c6];
      int n = digits[c4];
      int i1 = digits[c1];
      int k = digits[c3];
      i = digits[c2];
      int i2 = digits[c5];
      this.calendar.set(11, m * 10 + n);
      this.calendar.set(12, i1 * 10 + k);
      this.calendar.set(13, i * 10 + i2);
      if (charAt(this.bp + 19) == '.') {
        if (j < this.ISO8601_LEN_2)
          return false; 
        i = charAt(this.bp + 20);
        if (i < 48 || i > 57)
          return false; 
        k = digits[i];
        i = charAt(this.bp + 21);
        if (i >= 48 && i <= 57) {
          k = k * 10 + digits[i];
          i = 2;
        } else {
          i = 1;
        } 
        n = k;
        m = i;
        if (i == 2) {
          j = charAt(this.bp + 22);
          n = k;
          m = i;
          if (j >= 48) {
            n = k;
            m = i;
            if (j <= 57) {
              n = k * 10 + digits[j];
              m = 3;
            } 
          } 
        } 
        this.calendar.set(14, n);
        j = charAt(this.bp + 20 + m);
        if (j == 43 || j == 45) {
          n = charAt(this.bp + 20 + m + 1);
          if (n < 48 || n > 49)
            return false; 
          k = charAt(this.bp + 20 + m + 2);
          if (k < 48 || k > 57)
            return false; 
          i = charAt(this.bp + 20 + m + 3);
          if (i == 58) {
            if (charAt(this.bp + 20 + m + 4) != '0')
              return false; 
            if (charAt(this.bp + 20 + m + 5) != '0')
              return false; 
            i = 6;
          } else if (i == 48) {
            if (charAt(this.bp + 20 + m + 4) != '0')
              return false; 
            i = 5;
          } else {
            i = 3;
          } 
          n = (digits[n] * 10 + digits[k]) * 3600 * 1000;
          k = n;
          if (j == 45)
            k = -n; 
          if (this.calendar.getTimeZone().getRawOffset() != k) {
            String[] arrayOfString = TimeZone.getAvailableIDs(k);
            if (arrayOfString.length > 0) {
              TimeZone timeZone = TimeZone.getTimeZone(arrayOfString[0]);
              this.calendar.setTimeZone(timeZone);
            } 
          } 
        } else {
          i = 0;
        } 
        k = this.bp;
        i = m + 20 + i;
        k = charAt(k + i);
        if (k != 26 && k != 34)
          return false; 
        i = this.bp + i;
        this.bp = i;
        this.ch = charAt(i);
        this.token = 5;
        return true;
      } 
      this.calendar.set(14, 0);
      i = this.bp + 19;
      this.bp = i;
      this.ch = charAt(i);
      this.token = 5;
      return true;
    } 
    if (i == 34 || i == 26) {
      this.calendar.set(11, 0);
      this.calendar.set(12, 0);
      this.calendar.set(13, 0);
      this.calendar.set(14, 0);
      i = this.bp + 10;
      this.bp = i;
      this.ch = charAt(i);
      this.token = 5;
      return true;
    } 
    return false;
  }
  
  public final String stringVal() {
    return !this.hasSpecial ? subString(this.np + 1, this.sp) : new String(this.sbuf, 0, this.sp);
  }
  
  public final String subString(int paramInt1, int paramInt2) {
    char[] arrayOfChar = new char[paramInt2];
    for (int i = paramInt1; i < paramInt1 + paramInt2; i++)
      arrayOfChar[i - paramInt1] = this.text.charAt(i); 
    return new String(arrayOfChar);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\JSONScanner.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */