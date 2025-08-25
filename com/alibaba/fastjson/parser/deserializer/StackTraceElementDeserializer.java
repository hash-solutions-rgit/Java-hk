package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONToken;
import java.lang.reflect.Type;

public class StackTraceElementDeserializer implements ObjectDeserializer {
  public static final StackTraceElementDeserializer instance = new StackTraceElementDeserializer();
  
  public <T> T deserialze(DefaultJSONParser paramDefaultJSONParser, Type paramType, Object paramObject) {
    JSONLexer jSONLexer = paramDefaultJSONParser.getLexer();
    if (jSONLexer.token() == 8) {
      jSONLexer.nextToken();
      return null;
    } 
    if (jSONLexer.token() == 12 || jSONLexer.token() == 16) {
      boolean bool = false;
      String str = null;
      Object object2 = null;
      Object object1 = object2;
      while (true) {
        boolean bool1;
        Object object;
        String str1 = jSONLexer.scanSymbol(paramDefaultJSONParser.getSymbolTable());
        if (str1 == null) {
          if (jSONLexer.token() == 13) {
            jSONLexer.nextToken(16);
            str1 = str;
            paramObject = object2;
            object = object1;
            bool1 = bool;
            continue;
          } 
          if (jSONLexer.token() == 16 && jSONLexer.isEnabled(Feature.AllowArbitraryCommas))
            continue; 
        } 
        jSONLexer.nextTokenWithColon(4);
        if ("className".equals(str1)) {
          if (jSONLexer.token() == 8) {
            str1 = null;
            paramObject = object2;
            object = object1;
            bool1 = bool;
          } else if (jSONLexer.token() == 4) {
            str1 = jSONLexer.stringVal();
            paramObject = object2;
            object = object1;
            bool1 = bool;
          } else {
            throw new JSONException("syntax error");
          } 
        } else if ("methodName".equals(str1)) {
          if (jSONLexer.token() == 8) {
            paramObject = null;
            str1 = str;
            object = object1;
            bool1 = bool;
          } else if (jSONLexer.token() == 4) {
            paramObject = jSONLexer.stringVal();
            str1 = str;
            object = object1;
            bool1 = bool;
          } else {
            throw new JSONException("syntax error");
          } 
        } else if ("fileName".equals(str1)) {
          if (jSONLexer.token() == 8) {
            object = null;
            str1 = str;
            paramObject = object2;
            bool1 = bool;
          } else if (jSONLexer.token() == 4) {
            object = jSONLexer.stringVal();
            str1 = str;
            paramObject = object2;
            bool1 = bool;
          } else {
            throw new JSONException("syntax error");
          } 
        } else if ("lineNumber".equals(str1)) {
          if (jSONLexer.token() == 8) {
            bool1 = false;
            str1 = str;
            paramObject = object2;
            object = object1;
          } else if (jSONLexer.token() == 2) {
            bool1 = jSONLexer.intValue();
            str1 = str;
            paramObject = object2;
            object = object1;
          } else {
            throw new JSONException("syntax error");
          } 
        } else if ("nativeMethod".equals(str1)) {
          if (jSONLexer.token() == 8) {
            jSONLexer.nextToken(16);
            str1 = str;
            paramObject = object2;
            object = object1;
            bool1 = bool;
          } else if (jSONLexer.token() == 6) {
            jSONLexer.nextToken(16);
            str1 = str;
            paramObject = object2;
            object = object1;
            bool1 = bool;
          } else if (jSONLexer.token() == 7) {
            jSONLexer.nextToken(16);
            str1 = str;
            paramObject = object2;
            object = object1;
            bool1 = bool;
          } else {
            throw new JSONException("syntax error");
          } 
        } else if (str1 == JSON.DEFAULT_TYPE_KEY) {
          if (jSONLexer.token() == 4) {
            str1 = jSONLexer.stringVal();
            if (str1.equals("java.lang.StackTraceElement")) {
              str1 = str;
              paramObject = object2;
              object = object1;
              bool1 = bool;
            } else {
              StringBuilder stringBuilder1 = new StringBuilder();
              stringBuilder1.append("syntax error : ");
              stringBuilder1.append(str1);
              throw new JSONException(stringBuilder1.toString());
            } 
          } else if (jSONLexer.token() == 8) {
            bool1 = bool;
            object = object1;
            paramObject = object2;
            str1 = str;
          } else {
            throw new JSONException("syntax error");
          } 
        } else {
          StringBuilder stringBuilder1 = new StringBuilder();
          stringBuilder1.append("syntax error : ");
          stringBuilder1.append(str1);
          throw new JSONException(stringBuilder1.toString());
        } 
        str = str1;
        object2 = paramObject;
        object1 = object;
        bool = bool1;
        if (jSONLexer.token() == 13) {
          jSONLexer.nextToken(16);
          return (T)new StackTraceElement(str1, (String)paramObject, (String)object, bool1);
        } 
      } 
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("syntax error: ");
    stringBuilder.append(JSONToken.name(jSONLexer.token()));
    throw new JSONException(stringBuilder.toString());
  }
  
  public int getFastMatchToken() {
    return 12;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\parser\deserializer\StackTraceElementDeserializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */