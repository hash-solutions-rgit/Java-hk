package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;

public class SymbolTable {
  public static final int DEFAULT_TABLE_SIZE = 512;
  
  public static final int MAX_BUCKET_LENTH = 8;
  
  public static final int MAX_SIZE = 4096;
  
  private final Entry[] buckets;
  
  private final int indexMask;
  
  private int size = 0;
  
  private final String[] symbols;
  
  private final char[][] symbols_char;
  
  public SymbolTable() {
    this(512);
    addSymbol("$ref", 0, 4, 1185263);
    addSymbol(JSON.DEFAULT_TYPE_KEY, 0, 5, JSON.DEFAULT_TYPE_KEY.hashCode());
  }
  
  public SymbolTable(int paramInt) {
    this.indexMask = paramInt - 1;
    this.buckets = new Entry[paramInt];
    this.symbols = new String[paramInt];
    this.symbols_char = new char[paramInt][];
  }
  
  public static final int hash(char[] paramArrayOfchar, int paramInt1, int paramInt2) {
    byte b = 0;
    int i = 0;
    while (b < paramInt2) {
      i = i * 31 + paramArrayOfchar[paramInt1];
      b++;
      paramInt1++;
    } 
    return i;
  }
  
  private static String subString(String paramString, int paramInt1, int paramInt2) {
    char[] arrayOfChar = new char[paramInt2];
    for (int i = paramInt1; i < paramInt1 + paramInt2; i++)
      arrayOfChar[i - paramInt1] = paramString.charAt(i); 
    return new String(arrayOfChar);
  }
  
  public String addSymbol(String paramString, int paramInt1, int paramInt2, int paramInt3) {
    boolean bool;
    int j = this.indexMask & paramInt3;
    String str = this.symbols[j];
    if (str != null) {
      if (str.length() == paramInt2) {
        boolean bool1;
        char[] arrayOfChar = this.symbols_char[j];
        bool = false;
        while (true) {
          if (bool < paramInt2) {
            if (paramString.charAt(paramInt1 + bool) != arrayOfChar[bool]) {
              boolean bool2 = false;
              break;
            } 
            bool++;
            continue;
          } 
          bool1 = true;
          break;
        } 
        bool = bool1;
        if (bool1)
          return str; 
      } else {
        bool = false;
      } 
    } else {
      bool = true;
    } 
    Entry entry2 = this.buckets[j];
    int i;
    for (i = 0; entry2 != null; i = k) {
      char[] arrayOfChar = entry2.characters;
      int k = i;
      if (paramInt2 == arrayOfChar.length) {
        k = i;
        if (paramInt3 == entry2.hashCode) {
          k = 0;
          while (true) {
            if (k < paramInt2) {
              if (paramString.charAt(paramInt1 + k) != arrayOfChar[k]) {
                k = 0;
                break;
              } 
              k++;
              continue;
            } 
            k = 1;
            break;
          } 
          if (k == 0) {
            k = i + 1;
          } else {
            return entry2.symbol;
          } 
        } 
      } 
      entry2 = entry2.next;
    } 
    if (i >= 8)
      return subString(paramString, paramInt1, paramInt2); 
    if (this.size >= 4096)
      return subString(paramString, paramInt1, paramInt2); 
    Entry entry1 = new Entry(paramString, paramInt1, paramInt2, paramInt3, this.buckets[j]);
    this.buckets[j] = entry1;
    if (bool) {
      this.symbols[j] = entry1.symbol;
      this.symbols_char[j] = entry1.characters;
    } 
    this.size++;
    return entry1.symbol;
  }
  
  public String addSymbol(char[] paramArrayOfchar, int paramInt1, int paramInt2) {
    return addSymbol(paramArrayOfchar, paramInt1, paramInt2, hash(paramArrayOfchar, paramInt1, paramInt2));
  }
  
  public String addSymbol(char[] paramArrayOfchar, int paramInt1, int paramInt2, int paramInt3) {
    boolean bool;
    int j = this.indexMask & paramInt3;
    String str = this.symbols[j];
    if (str != null) {
      if (str.length() == paramInt2) {
        boolean bool1;
        char[] arrayOfChar = this.symbols_char[j];
        bool = false;
        while (true) {
          if (bool < paramInt2) {
            if (paramArrayOfchar[paramInt1 + bool] != arrayOfChar[bool]) {
              boolean bool2 = false;
              break;
            } 
            bool++;
            continue;
          } 
          bool1 = true;
          break;
        } 
        bool = bool1;
        if (bool1)
          return str; 
      } else {
        bool = false;
      } 
    } else {
      bool = true;
    } 
    Entry entry2 = this.buckets[j];
    int i;
    for (i = 0; entry2 != null; i = k) {
      char[] arrayOfChar = entry2.characters;
      int k = i;
      if (paramInt2 == arrayOfChar.length) {
        k = i;
        if (paramInt3 == entry2.hashCode) {
          k = 0;
          while (true) {
            if (k < paramInt2) {
              if (paramArrayOfchar[paramInt1 + k] != arrayOfChar[k]) {
                k = 0;
                break;
              } 
              k++;
              continue;
            } 
            k = 1;
            break;
          } 
          if (k == 0) {
            k = i + 1;
          } else {
            return entry2.symbol;
          } 
        } 
      } 
      entry2 = entry2.next;
    } 
    if (i >= 8)
      return new String(paramArrayOfchar, paramInt1, paramInt2); 
    if (this.size >= 4096)
      return new String(paramArrayOfchar, paramInt1, paramInt2); 
    Entry entry1 = new Entry(paramArrayOfchar, paramInt1, paramInt2, paramInt3, this.buckets[j]);
    this.buckets[j] = entry1;
    if (bool) {
      this.symbols[j] = entry1.symbol;
      this.symbols_char[j] = entry1.characters;
    } 
    this.size++;
    return entry1.symbol;
  }
  
  public int size() {
    return this.size;
  }
  
  protected static final class Entry {
    public final byte[] bytes;
    
    public final char[] characters;
    
    public final int hashCode;
    
    public Entry next;
    
    public final String symbol;
    
    public Entry(String param1String, int param1Int1, int param1Int2, int param1Int3, Entry param1Entry) {
      param1String = SymbolTable.subString(param1String, param1Int1, param1Int2).intern();
      this.symbol = param1String;
      this.characters = param1String.toCharArray();
      this.next = param1Entry;
      this.hashCode = param1Int3;
      this.bytes = null;
    }
    
    public Entry(char[] param1ArrayOfchar, int param1Int1, int param1Int2, int param1Int3, Entry param1Entry) {
      char[] arrayOfChar = new char[param1Int2];
      this.characters = arrayOfChar;
      System.arraycopy(param1ArrayOfchar, param1Int1, arrayOfChar, 0, param1Int2);
      this.symbol = (new String(arrayOfChar)).intern();
      this.next = param1Entry;
      this.hashCode = param1Int3;
      this.bytes = null;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\SymbolTable.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */