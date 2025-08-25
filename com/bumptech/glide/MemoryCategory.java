package com.bumptech.glide;

public enum MemoryCategory {
  HIGH, LOW, NORMAL;
  
  private static final MemoryCategory[] $VALUES;
  
  private final float multiplier;
  
  static {
    MemoryCategory memoryCategory3 = new MemoryCategory("LOW", 0, 0.5F);
    LOW = memoryCategory3;
    MemoryCategory memoryCategory1 = new MemoryCategory("NORMAL", 1, 1.0F);
    NORMAL = memoryCategory1;
    MemoryCategory memoryCategory2 = new MemoryCategory("HIGH", 2, 1.5F);
    HIGH = memoryCategory2;
    $VALUES = new MemoryCategory[] { memoryCategory3, memoryCategory1, memoryCategory2 };
  }
  
  MemoryCategory(float paramFloat) {
    this.multiplier = paramFloat;
  }
  
  public float getMultiplier() {
    return this.multiplier;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\MemoryCategory.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */