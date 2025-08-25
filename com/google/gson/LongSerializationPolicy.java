package com.google.gson;

public enum LongSerializationPolicy {
  DEFAULT, STRING;
  
  private static final LongSerializationPolicy[] $VALUES;
  
  static {
    null 1 = new null("DEFAULT", 0);
    DEFAULT = 1;
    null  = new null("STRING", 1);
    STRING = ;
    $VALUES = new LongSerializationPolicy[] { 1,  };
  }
  
  public abstract JsonElement serialize(Long paramLong);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\gson\LongSerializationPolicy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */