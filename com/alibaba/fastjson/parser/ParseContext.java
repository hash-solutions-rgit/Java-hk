package com.alibaba.fastjson.parser;

import java.lang.reflect.Type;

public class ParseContext {
  private final Object fieldName;
  
  private Object object;
  
  private final ParseContext parent;
  
  private Type type;
  
  public ParseContext(ParseContext paramParseContext, Object paramObject1, Object paramObject2) {
    this.parent = paramParseContext;
    this.object = paramObject1;
    this.fieldName = paramObject2;
  }
  
  public Object getObject() {
    return this.object;
  }
  
  public ParseContext getParentContext() {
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
  
  public Type getType() {
    return this.type;
  }
  
  public void setObject(Object paramObject) {
    this.object = paramObject;
  }
  
  public void setType(Type paramType) {
    this.type = paramType;
  }
  
  public String toString() {
    return getPath();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\ParseContext.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */