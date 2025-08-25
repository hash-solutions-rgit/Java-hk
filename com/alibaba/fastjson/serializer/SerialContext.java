package com.alibaba.fastjson.serializer;

public class SerialContext {
  private int features;
  
  private final Object fieldName;
  
  private final Object object;
  
  private final SerialContext parent;
  
  public SerialContext(SerialContext paramSerialContext, Object paramObject1, Object paramObject2, int paramInt) {
    this.parent = paramSerialContext;
    this.object = paramObject1;
    this.fieldName = paramObject2;
    this.features = paramInt;
  }
  
  public Object getFieldName() {
    return this.fieldName;
  }
  
  public Object getObject() {
    return this.object;
  }
  
  public SerialContext getParent() {
    return this.parent;
  }
  
  public String getPath() {
    if (this.parent == null)
      return "$"; 
    if (this.fieldName instanceof Integer) {
      StringBuilder stringBuilder1 = new StringBuilder();
      stringBuilder1.append(this.parent.getPath());
      stringBuilder1.append("[");
      stringBuilder1.append(this.fieldName);
      stringBuilder1.append("]");
      return stringBuilder1.toString();
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(this.parent.getPath());
    stringBuilder.append(".");
    stringBuilder.append(this.fieldName);
    return stringBuilder.toString();
  }
  
  public boolean isEnabled(SerializerFeature paramSerializerFeature) {
    return SerializerFeature.isEnabled(this.features, paramSerializerFeature);
  }
  
  public String toString() {
    return getPath();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\SerialContext.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */