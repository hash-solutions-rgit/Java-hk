package com.huawei.hms.scankit;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.p.dd;
import com.huawei.hms.scankit.util.a;
import com.huawei.hms.scankit.util.b;
import java.nio.ByteBuffer;

public class l extends IRemoteHmsDecoderDelegate.Stub {
  private static volatile l a = new l();
  
  private volatile dd b = null;
  
  static l a() {
    return a;
  }
  
  private HmsScan[] a(IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) {
    boolean bool1;
    boolean bool2;
    boolean bool3;
    if (paramIObjectWrapper1 == null) {
      a.d("ScankitRemoteS", "bitmap is null");
      return new HmsScan[0];
    } 
    Object object = ObjectWrapper.unwrap(paramIObjectWrapper1);
    if (paramIObjectWrapper2 != null && ObjectWrapper.unwrap(paramIObjectWrapper2) instanceof Bundle) {
      boolean bool;
      int i = ((Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2)).getInt("FormatValue");
      boolean bool4 = ((Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2)).getBoolean("PhotoMode", false);
      if (((Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2)).getInt("TransType", 0) >= 2) {
        bool = true;
      } else {
        bool = false;
      } 
      bool1 = i;
      bool3 = bool4;
      bool2 = bool;
      if (bool) {
        bool1 = b.b(i);
        bool3 = bool4;
        bool2 = bool;
      } 
    } else {
      bool2 = false;
      bool1 = false;
      bool3 = bool1;
    } 
    if (object instanceof Bitmap) {
      object = object;
      HmsScan[] arrayOfHmsScan = q.a().b((Bitmap)object, bool1, bool3, this.b);
      object = arrayOfHmsScan;
      if (!bool2)
        object = b.a(arrayOfHmsScan); 
      return (HmsScan[])object;
    } 
    return new HmsScan[0];
  }
  
  private HmsScan[] a(DetailRect paramDetailRect, IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) {
    boolean bool1;
    boolean bool2;
    boolean bool3;
    if (paramIObjectWrapper1 == null) {
      a.d("ScankitRemoteS", "bytebuffer is null");
      return new HmsScan[0];
    } 
    Object object = ObjectWrapper.unwrap(paramIObjectWrapper1);
    if (paramIObjectWrapper2 != null && ObjectWrapper.unwrap(paramIObjectWrapper2) instanceof Bundle) {
      bool3 = ((Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2)).getInt("FormatValue");
      boolean bool = ((Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2)).getBoolean("PhotoMode", false);
      if (((Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2)).getInt("TransType", 0) >= 2) {
        bool1 = true;
      } else {
        bool1 = false;
      } 
      int i = bool3;
      if (bool1)
        i = b.b(bool3); 
      bool3 = i;
      bool2 = bool;
    } else {
      bool1 = false;
      bool3 = false;
      bool2 = bool3;
    } 
    if (object instanceof ByteBuffer) {
      int i;
      int j;
      object = object;
      q q = q.a();
      if (paramDetailRect == null) {
        i = 1000;
      } else {
        i = paramDetailRect.width;
      } 
      if (paramDetailRect == null) {
        j = 1000;
      } else {
        j = paramDetailRect.height;
      } 
      object = q.a((ByteBuffer)object, i, j, bool3, bool2, this.b);
      Object object1 = object;
      if (!bool1)
        object1 = b.a((HmsScan[])object); 
      return (HmsScan[])object1;
    } 
    return new HmsScan[0];
  }
  
  public HmsScan[] decodeInBitmap(DetailRect paramDetailRect, IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) throws RemoteException {
    Bundle bundle;
    if (paramIObjectWrapper2 != null && ObjectWrapper.unwrap(paramIObjectWrapper2) instanceof Bundle) {
      bundle = (Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2);
    } else {
      bundle = new Bundle();
    } 
    if (this.b == null)
      try {
        dd dd1 = new dd();
        this(bundle, "MultiProcessor");
        this.b = dd1;
      } catch (RuntimeException runtimeException) {
        a.d("IRemoteDecoderDelegateImpl", "Ha error");
      } catch (Exception exception) {
        a.d("IRemoteDecoderDelegateImpl", "Ha error");
      }  
    return a(paramIObjectWrapper1, paramIObjectWrapper2);
  }
  
  public HmsScan[] detectWithByteBuffer(DetailRect paramDetailRect, IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) throws RemoteException {
    Bundle bundle;
    if (paramIObjectWrapper2 != null && ObjectWrapper.unwrap(paramIObjectWrapper2) instanceof Bundle) {
      bundle = (Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2);
    } else {
      bundle = new Bundle();
    } 
    if (this.b == null)
      try {
        dd dd1 = new dd();
        this(bundle, "MultiProcessor");
        this.b = dd1;
      } catch (RuntimeException runtimeException) {
        a.d("IRemoteDecoderDelegateImpl", "Ha error");
      } catch (Exception exception) {
        a.d("IRemoteDecoderDelegateImpl", "Ha error");
      }  
    return a(paramDetailRect, paramIObjectWrapper1, paramIObjectWrapper2);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\l.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */