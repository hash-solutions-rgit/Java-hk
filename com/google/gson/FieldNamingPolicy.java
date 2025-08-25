package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

public enum FieldNamingPolicy implements FieldNamingStrategy {
  IDENTITY, LOWER_CASE_WITH_DASHES, LOWER_CASE_WITH_DOTS, LOWER_CASE_WITH_UNDERSCORES, UPPER_CAMEL_CASE, UPPER_CAMEL_CASE_WITH_SPACES;
  
  private static final FieldNamingPolicy[] $VALUES;
  
  static {
    null 3 = new null("IDENTITY", 0);
    IDENTITY = 3;
    null 4 = new null("UPPER_CAMEL_CASE", 1);
    UPPER_CAMEL_CASE = 4;
    null  = new null("UPPER_CAMEL_CASE_WITH_SPACES", 2);
    UPPER_CAMEL_CASE_WITH_SPACES = ;
    null 1 = new null("LOWER_CASE_WITH_UNDERSCORES", 3);
    LOWER_CASE_WITH_UNDERSCORES = 1;
    null 2 = new null("LOWER_CASE_WITH_DASHES", 4);
    LOWER_CASE_WITH_DASHES = 2;
    null 5 = new null("LOWER_CASE_WITH_DOTS", 5);
    LOWER_CASE_WITH_DOTS = 5;
    $VALUES = new FieldNamingPolicy[] { 3, 4, , 1, 2, 5 };
  }
  
  static String separateCamelCase(String paramString1, String paramString2) {
    StringBuilder stringBuilder = new StringBuilder();
    int i = paramString1.length();
    for (byte b = 0; b < i; b++) {
      char c = paramString1.charAt(b);
      if (Character.isUpperCase(c) && stringBuilder.length() != 0)
        stringBuilder.append(paramString2); 
      stringBuilder.append(c);
    } 
    return stringBuilder.toString();
  }
  
  static String upperCaseFirstLetter(String paramString) {
    int i = paramString.length();
    byte b;
    for (b = 0; !Character.isLetter(paramString.charAt(b)) && b < i - 1; b++);
    char c = paramString.charAt(b);
    if (Character.isUpperCase(c))
      return paramString; 
    c = Character.toUpperCase(c);
    if (b == 0) {
      StringBuilder stringBuilder1 = new StringBuilder();
      stringBuilder1.append(c);
      stringBuilder1.append(paramString.substring(1));
      return stringBuilder1.toString();
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(paramString.substring(0, b));
    stringBuilder.append(c);
    stringBuilder.append(paramString.substring(b + 1));
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\gson\FieldNamingPolicy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */