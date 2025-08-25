package com.google.gson.stream;

public enum JsonToken {
  BEGIN_ARRAY, BEGIN_OBJECT, BOOLEAN, END_ARRAY, END_DOCUMENT, END_OBJECT, NAME, NULL, NUMBER, STRING;
  
  private static final JsonToken[] $VALUES;
  
  static {
    JsonToken jsonToken7 = new JsonToken("BEGIN_ARRAY", 0);
    BEGIN_ARRAY = jsonToken7;
    JsonToken jsonToken9 = new JsonToken("END_ARRAY", 1);
    END_ARRAY = jsonToken9;
    JsonToken jsonToken1 = new JsonToken("BEGIN_OBJECT", 2);
    BEGIN_OBJECT = jsonToken1;
    JsonToken jsonToken8 = new JsonToken("END_OBJECT", 3);
    END_OBJECT = jsonToken8;
    JsonToken jsonToken10 = new JsonToken("NAME", 4);
    NAME = jsonToken10;
    JsonToken jsonToken3 = new JsonToken("STRING", 5);
    STRING = jsonToken3;
    JsonToken jsonToken5 = new JsonToken("NUMBER", 6);
    NUMBER = jsonToken5;
    JsonToken jsonToken2 = new JsonToken("BOOLEAN", 7);
    BOOLEAN = jsonToken2;
    JsonToken jsonToken4 = new JsonToken("NULL", 8);
    NULL = jsonToken4;
    JsonToken jsonToken6 = new JsonToken("END_DOCUMENT", 9);
    END_DOCUMENT = jsonToken6;
    $VALUES = new JsonToken[] { jsonToken7, jsonToken9, jsonToken1, jsonToken8, jsonToken10, jsonToken3, jsonToken5, jsonToken2, jsonToken4, jsonToken6 };
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\gson\stream\JsonToken.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */