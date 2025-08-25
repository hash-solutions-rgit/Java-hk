package com.huawei.hianalytics.mn.no.b;

import android.text.TextUtils;
import com.huawei.hianalytics.mn.no.qr.mn;
import java.util.Map;
import java.util.regex.Pattern;

public class op {
  public static String mn(String paramString1, String paramString2, String paramString3, String paramString4) {
    if (TextUtils.isEmpty(paramString2)) {
      mn.op("hmsSdk", "checkStrParameter() Parameter verification failure! Parameter:".concat(String.valueOf(paramString1)));
      return paramString4;
    } 
    return mn(paramString1, paramString2, paramString3) ? paramString2 : paramString4;
  }
  
  public static boolean mn(String paramString) {
    return !mn("eventId", paramString, 256);
  }
  
  public static boolean mn(String paramString1, String paramString2, int paramInt) {
    if (TextUtils.isEmpty(paramString2)) {
      paramString2 = String.valueOf(paramString1);
      paramString1 = "checkString() Parameter is empty : ";
      mn.op("hmsSdk", paramString1.concat(paramString2));
      return false;
    } 
    if (paramString2.length() > paramInt) {
      paramString2 = String.valueOf(paramString1);
      paramString1 = "checkString() Failure of parameter length check! Parameter:";
      mn.op("hmsSdk", paramString1.concat(paramString2));
      return false;
    } 
    return true;
  }
  
  public static boolean mn(String paramString1, String paramString2, String paramString3) {
    if (TextUtils.isEmpty(paramString2)) {
      paramString1 = String.valueOf(paramString1);
      paramString2 = "checkString() Parameter is null! Parameter:";
      mn.op("hmsSdk", paramString2.concat(paramString1));
      return false;
    } 
    if (Pattern.compile(paramString3).matcher(paramString2).matches())
      return true; 
    paramString1 = String.valueOf(paramString1);
    paramString2 = "checkString() Parameter verification failure! Parameter:";
    mn.op("hmsSdk", paramString2.concat(paramString1));
    return false;
  }
  
  public static boolean mn(Map<String, String> paramMap) {
    String str;
    if (paramMap == null || paramMap.size() == 0) {
      str = "onEvent() mapValue has not data.so,The data will be empty";
      mn.op("hmsSdk", str);
      return false;
    } 
    if (str.size() == 1 && (str.get("constants") != null || str.get("_constants") != null)) {
      str = "checkMap() the key can't be constants or _constants";
      mn.op("hmsSdk", str);
      return false;
    } 
    if (str.size() > 2048 || str.toString().length() > 204800) {
      StringBuilder stringBuilder = new StringBuilder("checkMap Map data is too big! size: ");
      stringBuilder.append(str.size());
      stringBuilder.append(" length: ");
      stringBuilder.append(str.toString().length());
      str = stringBuilder.toString();
      mn.op("hmsSdk", str);
      return false;
    } 
    return true;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\b\op.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */