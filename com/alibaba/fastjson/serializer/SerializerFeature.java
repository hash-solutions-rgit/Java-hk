package com.alibaba.fastjson.serializer;

public enum SerializerFeature {
  BeanToArray, BrowserCompatible, DisableCheckSpecialChar, DisableCircularReferenceDetect, NotWriteDefaultValue, NotWriteRootClassName, PrettyFormat, QuoteFieldNames, SkipTransientField, SortField, UseISO8601DateFormat, UseSingleQuotes, WriteClassName, WriteDateUseDateFormat, WriteEnumUsingToString, WriteMapNullValue, WriteNonStringKeyAsString, WriteNullBooleanAsFalse, WriteNullListAsEmpty, WriteNullNumberAsZero, WriteNullStringAsEmpty, WriteSlashAsSpecial, WriteTabAsSpecial;
  
  private static final SerializerFeature[] $VALUES;
  
  private final int mask = 1 << ordinal();
  
  static {
    SerializerFeature serializerFeature10 = new SerializerFeature("QuoteFieldNames", 0);
    QuoteFieldNames = serializerFeature10;
    SerializerFeature serializerFeature12 = new SerializerFeature("UseSingleQuotes", 1);
    UseSingleQuotes = serializerFeature12;
    SerializerFeature serializerFeature19 = new SerializerFeature("WriteMapNullValue", 2);
    WriteMapNullValue = serializerFeature19;
    SerializerFeature serializerFeature1 = new SerializerFeature("WriteEnumUsingToString", 3);
    WriteEnumUsingToString = serializerFeature1;
    SerializerFeature serializerFeature2 = new SerializerFeature("UseISO8601DateFormat", 4);
    UseISO8601DateFormat = serializerFeature2;
    SerializerFeature serializerFeature13 = new SerializerFeature("WriteNullListAsEmpty", 5);
    WriteNullListAsEmpty = serializerFeature13;
    SerializerFeature serializerFeature16 = new SerializerFeature("WriteNullStringAsEmpty", 6);
    WriteNullStringAsEmpty = serializerFeature16;
    SerializerFeature serializerFeature22 = new SerializerFeature("WriteNullNumberAsZero", 7);
    WriteNullNumberAsZero = serializerFeature22;
    SerializerFeature serializerFeature14 = new SerializerFeature("WriteNullBooleanAsFalse", 8);
    WriteNullBooleanAsFalse = serializerFeature14;
    SerializerFeature serializerFeature23 = new SerializerFeature("SkipTransientField", 9);
    SkipTransientField = serializerFeature23;
    SerializerFeature serializerFeature18 = new SerializerFeature("SortField", 10);
    SortField = serializerFeature18;
    SerializerFeature serializerFeature17 = new SerializerFeature("WriteTabAsSpecial", 11);
    WriteTabAsSpecial = serializerFeature17;
    SerializerFeature serializerFeature4 = new SerializerFeature("PrettyFormat", 12);
    PrettyFormat = serializerFeature4;
    SerializerFeature serializerFeature6 = new SerializerFeature("WriteClassName", 13);
    WriteClassName = serializerFeature6;
    SerializerFeature serializerFeature15 = new SerializerFeature("DisableCircularReferenceDetect", 14);
    DisableCircularReferenceDetect = serializerFeature15;
    SerializerFeature serializerFeature21 = new SerializerFeature("WriteSlashAsSpecial", 15);
    WriteSlashAsSpecial = serializerFeature21;
    SerializerFeature serializerFeature5 = new SerializerFeature("BrowserCompatible", 16);
    BrowserCompatible = serializerFeature5;
    SerializerFeature serializerFeature8 = new SerializerFeature("WriteDateUseDateFormat", 17);
    WriteDateUseDateFormat = serializerFeature8;
    SerializerFeature serializerFeature3 = new SerializerFeature("NotWriteRootClassName", 18);
    NotWriteRootClassName = serializerFeature3;
    SerializerFeature serializerFeature11 = new SerializerFeature("DisableCheckSpecialChar", 19);
    DisableCheckSpecialChar = serializerFeature11;
    SerializerFeature serializerFeature9 = new SerializerFeature("BeanToArray", 20);
    BeanToArray = serializerFeature9;
    SerializerFeature serializerFeature20 = new SerializerFeature("WriteNonStringKeyAsString", 21);
    WriteNonStringKeyAsString = serializerFeature20;
    SerializerFeature serializerFeature7 = new SerializerFeature("NotWriteDefaultValue", 22);
    NotWriteDefaultValue = serializerFeature7;
    $VALUES = new SerializerFeature[] { 
        serializerFeature10, serializerFeature12, serializerFeature19, serializerFeature1, serializerFeature2, serializerFeature13, serializerFeature16, serializerFeature22, serializerFeature14, serializerFeature23, 
        serializerFeature18, serializerFeature17, serializerFeature4, serializerFeature6, serializerFeature15, serializerFeature21, serializerFeature5, serializerFeature8, serializerFeature3, serializerFeature11, 
        serializerFeature9, serializerFeature20, serializerFeature7 };
  }
  
  public static int config(int paramInt, SerializerFeature paramSerializerFeature, boolean paramBoolean) {
    if (paramBoolean) {
      paramInt |= paramSerializerFeature.getMask();
    } else {
      paramInt &= paramSerializerFeature.getMask() ^ 0xFFFFFFFF;
    } 
    return paramInt;
  }
  
  public static boolean isEnabled(int paramInt, SerializerFeature paramSerializerFeature) {
    boolean bool;
    if ((paramInt & paramSerializerFeature.getMask()) != 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public static int of(SerializerFeature[] paramArrayOfSerializerFeature) {
    byte b = 0;
    if (paramArrayOfSerializerFeature == null)
      return 0; 
    int j = paramArrayOfSerializerFeature.length;
    int i = 0;
    while (b < j) {
      i |= paramArrayOfSerializerFeature[b].getMask();
      b++;
    } 
    return i;
  }
  
  public final int getMask() {
    return this.mask;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\SerializerFeature.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */