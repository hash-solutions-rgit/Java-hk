package com.google.gson;

import com.google.gson.internal.;
import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigDecimal;
import java.math.BigInteger;

public final class JsonPrimitive extends JsonElement {
  private final Object value;
  
  public JsonPrimitive(Boolean paramBoolean) {
    this.value = .Gson.Preconditions.checkNotNull(paramBoolean);
  }
  
  public JsonPrimitive(Character paramCharacter) {
    this.value = ((Character).Gson.Preconditions.checkNotNull(paramCharacter)).toString();
  }
  
  public JsonPrimitive(Number paramNumber) {
    this.value = .Gson.Preconditions.checkNotNull(paramNumber);
  }
  
  public JsonPrimitive(String paramString) {
    this.value = .Gson.Preconditions.checkNotNull(paramString);
  }
  
  private static boolean isIntegral(JsonPrimitive paramJsonPrimitive) {
    Object object = paramJsonPrimitive.value;
    boolean bool1 = object instanceof Number;
    boolean bool = false;
    null = bool;
    if (bool1) {
      object = object;
      if (!(object instanceof BigInteger) && !(object instanceof Long) && !(object instanceof Integer) && !(object instanceof Short)) {
        null = bool;
        return (object instanceof Byte) ? true : null;
      } 
    } else {
      return null;
    } 
    return true;
  }
  
  public JsonPrimitive deepCopy() {
    return this;
  }
  
  public boolean equals(Object paramObject) {
    boolean bool3 = true;
    boolean bool2 = true;
    boolean bool1 = true;
    if (this == paramObject)
      return true; 
    if (paramObject == null || getClass() != paramObject.getClass())
      return false; 
    JsonPrimitive jsonPrimitive = (JsonPrimitive)paramObject;
    if (this.value == null) {
      if (jsonPrimitive.value != null)
        bool1 = false; 
      return bool1;
    } 
    if (isIntegral(this) && isIntegral(jsonPrimitive)) {
      if (getAsNumber().longValue() == jsonPrimitive.getAsNumber().longValue()) {
        bool1 = bool3;
      } else {
        bool1 = false;
      } 
      return bool1;
    } 
    paramObject = this.value;
    if (paramObject instanceof Number && jsonPrimitive.value instanceof Number) {
      double d1 = getAsNumber().doubleValue();
      double d2 = jsonPrimitive.getAsNumber().doubleValue();
      bool1 = bool2;
      if (d1 != d2)
        if (Double.isNaN(d1) && Double.isNaN(d2)) {
          bool1 = bool2;
        } else {
          bool1 = false;
        }  
      return bool1;
    } 
    return paramObject.equals(jsonPrimitive.value);
  }
  
  public BigDecimal getAsBigDecimal() {
    Object object = this.value;
    if (object instanceof BigDecimal) {
      object = object;
    } else {
      object = new BigDecimal(this.value.toString());
    } 
    return (BigDecimal)object;
  }
  
  public BigInteger getAsBigInteger() {
    Object object = this.value;
    if (object instanceof BigInteger) {
      object = object;
    } else {
      object = new BigInteger(this.value.toString());
    } 
    return (BigInteger)object;
  }
  
  public boolean getAsBoolean() {
    return isBoolean() ? ((Boolean)this.value).booleanValue() : Boolean.parseBoolean(getAsString());
  }
  
  public byte getAsByte() {
    byte b;
    if (isNumber()) {
      b = getAsNumber().byteValue();
    } else {
      b = Byte.parseByte(getAsString());
    } 
    return b;
  }
  
  public char getAsCharacter() {
    return getAsString().charAt(0);
  }
  
  public double getAsDouble() {
    double d;
    if (isNumber()) {
      d = getAsNumber().doubleValue();
    } else {
      d = Double.parseDouble(getAsString());
    } 
    return d;
  }
  
  public float getAsFloat() {
    float f;
    if (isNumber()) {
      f = getAsNumber().floatValue();
    } else {
      f = Float.parseFloat(getAsString());
    } 
    return f;
  }
  
  public int getAsInt() {
    int i;
    if (isNumber()) {
      i = getAsNumber().intValue();
    } else {
      i = Integer.parseInt(getAsString());
    } 
    return i;
  }
  
  public long getAsLong() {
    long l;
    if (isNumber()) {
      l = getAsNumber().longValue();
    } else {
      l = Long.parseLong(getAsString());
    } 
    return l;
  }
  
  public Number getAsNumber() {
    Object object = this.value;
    if (object instanceof String) {
      object = new LazilyParsedNumber((String)this.value);
    } else {
      object = object;
    } 
    return (Number)object;
  }
  
  public short getAsShort() {
    short s;
    if (isNumber()) {
      s = getAsNumber().shortValue();
    } else {
      s = Short.parseShort(getAsString());
    } 
    return s;
  }
  
  public String getAsString() {
    return isNumber() ? getAsNumber().toString() : (isBoolean() ? ((Boolean)this.value).toString() : (String)this.value);
  }
  
  public int hashCode() {
    if (this.value == null)
      return 31; 
    if (isIntegral(this)) {
      long l = getAsNumber().longValue();
      return (int)(l >>> 32L ^ l);
    } 
    Object object = this.value;
    if (object instanceof Number) {
      long l = Double.doubleToLongBits(getAsNumber().doubleValue());
      return (int)(l >>> 32L ^ l);
    } 
    return object.hashCode();
  }
  
  public boolean isBoolean() {
    return this.value instanceof Boolean;
  }
  
  public boolean isNumber() {
    return this.value instanceof Number;
  }
  
  public boolean isString() {
    return this.value instanceof String;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\gson\JsonPrimitive.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */