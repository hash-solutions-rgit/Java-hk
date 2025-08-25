package com.huawei.hms.scankit;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate;
import com.huawei.hms.ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.p.dd;
import com.huawei.hms.scankit.p.de;
import com.huawei.hms.scankit.p.eb;
import com.huawei.hms.scankit.util.a;
import com.huawei.hms.scankit.util.b;

public class k extends IRemoteDecoderDelegate.Stub {
  private static volatile k a = new k();
  
  private volatile dd b = null;
  
  private volatile de c = null;
  
  static k a() {
    return a;
  }
  
  private HmsScan[] a(IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) {
    boolean bool2;
    if (paramIObjectWrapper1 == null) {
      a.d("IRemoteDecoder", "bitmap is null");
      return new HmsScan[0];
    } 
    Object object = ObjectWrapper.unwrap(paramIObjectWrapper1);
    boolean bool = true;
    boolean bool1 = true;
    if (paramIObjectWrapper2 != null && ObjectWrapper.unwrap(paramIObjectWrapper2) instanceof Bundle) {
      int i = ((Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2)).getInt("FormatValue");
      bool = ((Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2)).getBoolean("PhotoMode", false);
      if (((Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2)).getInt("TransType", 0) < 2)
        bool1 = false; 
      bool2 = i;
      if (bool1)
        bool2 = b.b(i); 
    } else {
      bool1 = false;
      bool2 = false;
    } 
    if (object instanceof Bitmap) {
      HmsScan[] arrayOfHmsScan = q.a().a((Bitmap)object, bool2, bool, this.b);
      object = arrayOfHmsScan;
      if (!bool1)
        object = b.a(arrayOfHmsScan); 
      return (HmsScan[])object;
    } 
    return new HmsScan[0];
  }
  
  public IObjectWrapper buildBitmap(IObjectWrapper paramIObjectWrapper) throws RemoteException {
    if (paramIObjectWrapper != null && ObjectWrapper.unwrap(paramIObjectWrapper) instanceof Bundle) {
      Bundle bundle = (Bundle)ObjectWrapper.unwrap(paramIObjectWrapper);
      String str = bundle.getString("BitmapContent");
      int j = bundle.getInt("BitmapFormat");
      int m = bundle.getInt("BitmapWidth");
      int i1 = bundle.getInt("BitmapHeight");
      int i2 = bundle.getInt("BitmapMargin", 1);
      int n = bundle.getInt("BitmapColor", -1);
      int i = bundle.getInt("BitmapBackColor", -1);
      try {
        eb eb = new eb();
        this();
        HmsBuildBitmapOption.Creator creator = new HmsBuildBitmapOption.Creator();
        this();
        Bitmap bitmap = eb.a(str, j, m, i1, creator.setBitmapMargin(i2).setBitmapColor(n).setBitmapBackgroundColor(i).create());
        if (bitmap != null)
          return ObjectWrapper.wrap(bitmap); 
        RemoteException remoteException = new RemoteException();
        this("Bitmap is Null");
        throw remoteException;
      } catch (WriterException writerException) {
        throw new RemoteException(writerException.getMessage());
      } 
    } 
    throw new RemoteException("Bundle is Null");
  }
  
  public void buildBitmapLog(IObjectWrapper paramIObjectWrapper) {
    if (paramIObjectWrapper != null && ObjectWrapper.unwrap(paramIObjectWrapper) instanceof Bundle) {
      Bundle bundle = (Bundle)ObjectWrapper.unwrap(paramIObjectWrapper);
      if (this.c == null)
        try {
          de de1 = new de();
          this();
          this.c = de1;
          if (this.c == null)
            return; 
        } catch (RuntimeException runtimeException) {
          a.d("IRemoteDecoderDelegateImpl", runtimeException.getMessage());
          if (this.c == null)
            return; 
        } catch (Exception exception) {
          a.d("IRemoteDecoderDelegateImpl", exception.getMessage());
          if (this.c == null)
            return; 
        } finally {} 
      this.c.a(bundle);
    } 
  }
  
  public HmsScan[] decodeWithBitmap(IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) throws RemoteException {
    Bundle bundle;
    if (paramIObjectWrapper2 != null && ObjectWrapper.unwrap(paramIObjectWrapper2) instanceof Bundle) {
      bundle = (Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2);
    } else {
      bundle = new Bundle();
    } 
    if (this.b == null)
      try {
        dd dd1 = new dd();
        this(bundle, "Bitmap");
        this.b = dd1;
      } catch (RuntimeException runtimeException) {
        a.d("IRemoteDecoderDelegateImpl", "Ha error");
      } catch (Exception exception) {
        a.d("IRemoteDecoderDelegateImpl", "Ha error");
      }  
    return a(paramIObjectWrapper1, paramIObjectWrapper2);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\k.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */