package com.bumptech.glide;

public enum Priority {
  HIGH, IMMEDIATE, LOW, NORMAL;
  
  private static final Priority[] $VALUES;
  
  static {
    Priority priority4 = new Priority("IMMEDIATE", 0);
    IMMEDIATE = priority4;
    Priority priority2 = new Priority("HIGH", 1);
    HIGH = priority2;
    Priority priority3 = new Priority("NORMAL", 2);
    NORMAL = priority3;
    Priority priority1 = new Priority("LOW", 3);
    LOW = priority1;
    $VALUES = new Priority[] { priority4, priority2, priority3, priority1 };
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\Priority.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */