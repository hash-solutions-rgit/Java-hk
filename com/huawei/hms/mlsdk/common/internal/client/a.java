package com.huawei.hms.mlsdk.common.internal.client;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class a {
  public String a;
  
  public String b;
  
  public String c;
  
  public String d;
  
  public String e;
  
  public List<String> f = new ArrayList<String>();
  
  public List<String> g = new ArrayList<String>();
  
  public a() {
    this(null);
  }
  
  public a(Context paramContext) {
    Context context = paramContext;
    if (paramContext == null)
      context = AGConnectInstance.getInstance().getContext(); 
    if (context != null) {
      AGConnectServicesConfig aGConnectServicesConfig = AGConnectServicesConfig.fromContext(context);
      this.a = aGConnectServicesConfig.getString(a.a);
      String str = context.getPackageName();
      this.c = str;
      if (str == null)
        this.c = aGConnectServicesConfig.getString(a.c); 
      str = aGConnectServicesConfig.getString(a.b);
      this.b = str;
      if (str == null)
        this.b = this.c; 
      this.d = aGConnectServicesConfig.getString(a.d);
      this.e = a(context);
      str = aGConnectServicesConfig.getString(a.e);
      byte b = 0;
      if (str != null) {
        String[] arrayOfString = str.split(",");
        int i = arrayOfString.length;
        for (byte b1 = 0; b1 < i; b1++) {
          String str1 = arrayOfString[b1].trim().toLowerCase(Locale.ENGLISH);
          str = str1;
          if (!str1.startsWith("http://")) {
            str = str1;
            if (!str1.startsWith("https://"))
              str = "https://".concat(String.valueOf(str1)); 
          } 
          str1 = str;
          if (!str.endsWith("/")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("/");
            str1 = stringBuilder.toString();
          } 
          this.f.add(str1);
        } 
      } 
      str = aGConnectServicesConfig.getString(a.f);
      if (str != null) {
        String[] arrayOfString = str.split(",");
        int i = arrayOfString.length;
        for (byte b1 = b; b1 < i; b1++) {
          String str1 = arrayOfString[b1].trim().toLowerCase(Locale.ENGLISH);
          str = str1;
          if (!str1.startsWith("http://")) {
            str = str1;
            if (!str1.startsWith("https://"))
              str = "https://".concat(String.valueOf(str1)); 
          } 
          this.g.add(str);
        } 
      } 
      return;
    } 
    throw new IllegalStateException("Context not found.");
  }
  
  private static String a(Context paramContext) {
    for (PackageInfo packageInfo : paramContext.getPackageManager().getInstalledPackages(64)) {
      if (packageInfo.packageName.equals(paramContext.getPackageName())) {
        Signature signature = packageInfo.signatures[0];
        if (signature != null)
          return a(signature, "SHA256"); 
      } 
    } 
    return "";
  }
  
  private static String a(Signature paramSignature, String paramString) {
    try {
      byte[] arrayOfByte2 = paramSignature.toByteArray();
      StringBuffer stringBuffer = new StringBuffer();
      this();
      MessageDigest messageDigest = MessageDigest.getInstance(paramString);
      messageDigest.reset();
      messageDigest.update(arrayOfByte2);
      byte[] arrayOfByte1 = messageDigest.digest();
      for (byte b = 0; b < arrayOfByte1.length; b++) {
        if (Integer.toHexString(arrayOfByte1[b] & 0xFF).length() == 1) {
          stringBuffer.append("0");
          stringBuffer.append(Integer.toHexString(arrayOfByte1[b] & 0xFF));
        } else {
          stringBuffer.append(Integer.toHexString(arrayOfByte1[b] & 0xFF));
        } 
        if (b != arrayOfByte1.length - 1)
          stringBuffer.append(":"); 
      } 
    } finally {
      paramSignature = null;
    } 
    return (String)paramSignature;
  }
  
  static final class a {
    public static String a = "region";
    
    public static String b = "client/app_id";
    
    public static String c = "client/package_name";
    
    public static String d = "client/api_key";
    
    public static String e = "service/ml/mlservice_url";
    
    public static String f = "service/analytics/collector_url";
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\internal\client\a.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */