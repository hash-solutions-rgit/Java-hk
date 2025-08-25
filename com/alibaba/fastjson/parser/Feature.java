package com.alibaba.fastjson.parser;

public enum Feature {
  AllowArbitraryCommas, AllowComment, AllowISO8601DateFormat, AllowSingleQuotes, AllowUnQuotedFieldNames, AutoCloseSource, DisableASM, DisableCircularReferenceDetect, IgnoreNotMatch, InitStringFieldAsEmpty, InternFieldNames, SortFeidFastMatch, SupportArrayToBean, UseBigDecimal;
  
  private static final Feature[] $VALUES;
  
  private final int mask = 1 << ordinal();
  
  static {
    Feature feature11 = new Feature("AutoCloseSource", 0);
    AutoCloseSource = feature11;
    Feature feature6 = new Feature("AllowComment", 1);
    AllowComment = feature6;
    Feature feature1 = new Feature("AllowUnQuotedFieldNames", 2);
    AllowUnQuotedFieldNames = feature1;
    Feature feature13 = new Feature("AllowSingleQuotes", 3);
    AllowSingleQuotes = feature13;
    Feature feature7 = new Feature("InternFieldNames", 4);
    InternFieldNames = feature7;
    Feature feature2 = new Feature("AllowISO8601DateFormat", 5);
    AllowISO8601DateFormat = feature2;
    Feature feature12 = new Feature("AllowArbitraryCommas", 6);
    AllowArbitraryCommas = feature12;
    Feature feature8 = new Feature("UseBigDecimal", 7);
    UseBigDecimal = feature8;
    Feature feature9 = new Feature("IgnoreNotMatch", 8);
    IgnoreNotMatch = feature9;
    Feature feature4 = new Feature("SortFeidFastMatch", 9);
    SortFeidFastMatch = feature4;
    Feature feature3 = new Feature("DisableASM", 10);
    DisableASM = feature3;
    Feature feature14 = new Feature("DisableCircularReferenceDetect", 11);
    DisableCircularReferenceDetect = feature14;
    Feature feature10 = new Feature("InitStringFieldAsEmpty", 12);
    InitStringFieldAsEmpty = feature10;
    Feature feature5 = new Feature("SupportArrayToBean", 13);
    SupportArrayToBean = feature5;
    $VALUES = new Feature[] { 
        feature11, feature6, feature1, feature13, feature7, feature2, feature12, feature8, feature9, feature4, 
        feature3, feature14, feature10, feature5 };
  }
  
  public static int config(int paramInt, Feature paramFeature, boolean paramBoolean) {
    if (paramBoolean) {
      paramInt |= paramFeature.getMask();
    } else {
      paramInt &= paramFeature.getMask() ^ 0xFFFFFFFF;
    } 
    return paramInt;
  }
  
  public static boolean isEnabled(int paramInt, Feature paramFeature) {
    boolean bool;
    if ((paramInt & paramFeature.getMask()) != 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public static int of(Feature[] paramArrayOfFeature) {
    byte b = 0;
    if (paramArrayOfFeature == null)
      return 0; 
    int j = paramArrayOfFeature.length;
    int i = 0;
    while (b < j) {
      i |= paramArrayOfFeature[b].getMask();
      b++;
    } 
    return i;
  }
  
  public final int getMask() {
    return this.mask;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\Feature.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */