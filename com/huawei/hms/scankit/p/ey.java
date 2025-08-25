package com.huawei.hms.scankit.p;

final class ey extends eo {
  public int a() {
    return 2;
  }
  
  int a(char paramChar, StringBuilder paramStringBuilder) {
    if (paramChar == ' ') {
      paramStringBuilder.append('\003');
      return 1;
    } 
    if (paramChar >= '0' && paramChar <= '9') {
      paramStringBuilder.append((char)(paramChar - 48 + 4));
      return 1;
    } 
    if (paramChar >= 'a' && paramChar <= 'z') {
      paramStringBuilder.append((char)(paramChar - 97 + 14));
      return 1;
    } 
    if (paramChar < ' ') {
      paramStringBuilder.append(false);
      paramStringBuilder.append(paramChar);
      return 2;
    } 
    if (paramChar >= '!' && paramChar <= '/') {
      paramStringBuilder.append('\001');
      paramStringBuilder.append((char)(paramChar - 33));
      return 2;
    } 
    if (paramChar >= ':' && paramChar <= '@') {
      paramStringBuilder.append('\001');
      paramStringBuilder.append((char)(paramChar - 58 + 15));
      return 2;
    } 
    if (paramChar >= '[' && paramChar <= '_') {
      paramStringBuilder.append('\001');
      paramStringBuilder.append((char)(paramChar - 91 + 22));
      return 2;
    } 
    if (paramChar == '`') {
      paramStringBuilder.append('\002');
      paramStringBuilder.append((char)(paramChar - 96));
      return 2;
    } 
    if (paramChar >= 'A' && paramChar <= 'Z') {
      paramStringBuilder.append('\002');
      paramStringBuilder.append((char)(paramChar - 65 + 1));
      return 2;
    } 
    if (paramChar >= '{' && paramChar <= '') {
      paramStringBuilder.append('\002');
      paramStringBuilder.append((char)(paramChar - 123 + 27));
      return 2;
    } 
    paramStringBuilder.append("\001\036");
    return a((char)(paramChar - 128), paramStringBuilder) + 2;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ey.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */