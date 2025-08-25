package com.huawei.hms.hmsscankit;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate;
import com.huawei.hms.ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.scankit.p.de;
import com.huawei.hms.scankit.p.df;
import com.huawei.hms.scankit.util.a;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import java.util.UUID;

public class e {
  private static volatile de a;
  
  private static volatile IRemoteDecoderDelegate b;
  
  public static Bundle a(String paramString, int paramInt1, int paramInt2, int paramInt3, HmsBuildBitmapOption paramHmsBuildBitmapOption) {
    int i;
    Bundle bundle = new Bundle();
    if (paramString == null) {
      i = -1;
    } else {
      i = paramString.length();
    } 
    bundle.putInt("contentLength", i);
    bundle.putInt("scanType", paramInt1);
    bundle.putInt("reqWidth", paramInt2);
    bundle.putInt("reqHeight", paramInt3);
    if (paramHmsBuildBitmapOption == null) {
      paramString = "null";
    } else {
      paramString = paramHmsBuildBitmapOption.toString();
    } 
    bundle.putString("buildBitmapOption", paramString);
    bundle.putString("apiName", "BuildBitmap");
    bundle.putLong("callTime", System.currentTimeMillis());
    bundle.putString("transId", UUID.randomUUID().toString());
    return bundle;
  }
  
  public static void a(int paramInt, Bitmap paramBitmap, Bundle paramBundle) {
    if (paramBundle != null) {
      paramBundle.putInt("result", paramInt);
      byte b = -1;
      if (paramBitmap == null) {
        paramInt = -1;
      } else {
        paramInt = paramBitmap.getWidth();
      } 
      paramBundle.putInt("outputWidth", paramInt);
      if (paramBitmap == null) {
        paramInt = b;
      } else {
        paramInt = paramBitmap.getHeight();
      } 
      paramBundle.putInt("outputHeight", paramInt);
      long l = paramBundle.getLong("callTime");
      paramBundle.putLong("costTime", System.currentTimeMillis() - l);
      paramBundle.putString("callTime", (new SimpleDateFormat("yyyyMMddHHmmss.SSS") {
          
          }).format(Long.valueOf(l)));
      a(paramBundle);
    } 
  }
  
  private static void a(Bundle paramBundle) {
    if (DynamicModuleInitializer.getContext() == null)
      try {
        f.a(AGConnectInstance.getInstance().getContext());
      } catch (ClassNotFoundException classNotFoundException) {
        a.d("ClassNotFoundException", classNotFoundException.getMessage());
      } catch (NoSuchMethodException noSuchMethodException) {
        a.d("NoSuchMethodException", noSuchMethodException.getMessage());
      } catch (InvocationTargetException invocationTargetException) {
        a.d("InvocationTargetException", invocationTargetException.getMessage());
      } catch (IllegalAccessException illegalAccessException) {
        a.d("IllegalAccessException", illegalAccessException.getMessage());
      } catch (Exception exception) {
        a.d("Exception", exception.getMessage());
      } catch (NoClassDefFoundError noClassDefFoundError) {
        a.d("NoClassDefFoundError", noClassDefFoundError.getMessage());
        return;
      }  
    if (a == null)
      try {
        de de1 = new de();
        this();
        a = de1;
        if (a == null)
          return; 
      } catch (RuntimeException runtimeException) {
        a.d("IRemoteDecoderDelegateImpl", runtimeException.getMessage());
        if (a == null)
          return; 
      } catch (Exception exception) {
        a.d("IRemoteDecoderDelegateImpl", exception.getMessage());
        if (a == null)
          return; 
      } finally {} 
    a.a(paramBundle);
  }
  
  static HmsScan[] a(Context paramContext, Bitmap paramBitmap, HmsScanAnalyzerOptions paramHmsScanAnalyzerOptions) {
    HmsScan[] arrayOfHmsScan2 = new HmsScan[0];
    if (b == null) {
      IRemoteCreator iRemoteCreator = f.a(paramContext, false);
      if (iRemoteCreator == null)
        return arrayOfHmsScan2; 
      try {
        b = iRemoteCreator.newRemoteDecoderDelegate();
      } catch (RemoteException remoteException) {
        a.d("exception", "RemoteException");
      } 
    } 
    HmsScan[] arrayOfHmsScan1 = arrayOfHmsScan2;
    if (b != null)
      try {
        Bundle bundle = new Bundle();
        this();
        if (paramHmsScanAnalyzerOptions != null) {
          bundle.putInt("FormatValue", a.a(paramHmsScanAnalyzerOptions.mode));
          bundle.putBoolean("PhotoMode", paramHmsScanAnalyzerOptions.photoMode);
        } 
        bundle.putInt("TransType", 2);
        bundle.putAll(df.a(paramContext));
        HmsScan[] arrayOfHmsScan3 = b.decodeWithBitmap(ObjectWrapper.wrap(paramBitmap), ObjectWrapper.wrap(bundle));
        a.a(arrayOfHmsScan3);
        HmsScan[] arrayOfHmsScan4 = arrayOfHmsScan2;
        if (arrayOfHmsScan3 != null)
          arrayOfHmsScan4 = arrayOfHmsScan3; 
      } catch (RemoteException remoteException) {
        a.d("exception", "RemoteException");
        arrayOfHmsScan1 = arrayOfHmsScan2;
      }  
    return arrayOfHmsScan1;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\e.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */