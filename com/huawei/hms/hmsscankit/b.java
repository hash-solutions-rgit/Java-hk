package com.huawei.hms.hmsscankit;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.scankit.p.df;
import com.huawei.hms.scankit.util.a;

class b {
  private static volatile IRemoteHmsDecoderDelegate a;
  
  private static final String b = "b";
  
  static HmsScan[] a(Context paramContext, MLFrame paramMLFrame, HmsScanAnalyzerOptions paramHmsScanAnalyzerOptions) {
    HmsScan[] arrayOfHmsScan = new HmsScan[0];
    if (a == null) {
      IRemoteCreator iRemoteCreator = f.a(paramContext, true);
      if (iRemoteCreator == null)
        return arrayOfHmsScan; 
      try {
        a = iRemoteCreator.newRemoteHmsDecoderDelegate();
      } catch (RemoteException remoteException) {
        a.d("exception", "RemoteException");
      } 
    } 
    if (a != null)
      try {
        HmsScan[] arrayOfHmsScan1;
        DetailRect detailRect;
        if (paramMLFrame.acquireProperty() != null) {
          detailRect = new DetailRect();
          this(paramMLFrame.acquireProperty().getWidth(), paramMLFrame.acquireProperty().getHeight());
        } else {
          detailRect = new DetailRect();
        } 
        Bundle bundle = new Bundle();
        this();
        if (paramHmsScanAnalyzerOptions != null && paramHmsScanAnalyzerOptions.mode != 0)
          bundle.putInt("FormatValue", paramHmsScanAnalyzerOptions.mode); 
        bundle.putInt("TransType", 2);
        bundle.putAll(df.a(paramContext));
        if (paramMLFrame.readBitmap() != null) {
          arrayOfHmsScan1 = a.decodeInBitmap(detailRect, ObjectWrapper.wrap(paramMLFrame.readBitmap()), ObjectWrapper.wrap(bundle));
        } else {
          IObjectWrapper iObjectWrapper = ObjectWrapper.wrap(paramMLFrame.acquireGrayByteBuffer());
          arrayOfHmsScan1 = a.detectWithByteBuffer(detailRect, iObjectWrapper, ObjectWrapper.wrap(bundle));
        } 
        if (arrayOfHmsScan1 != null)
          return arrayOfHmsScan1; 
      } catch (RemoteException remoteException) {
        a.d("exception", "RemoteException");
      }  
    return arrayOfHmsScan;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\b.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */