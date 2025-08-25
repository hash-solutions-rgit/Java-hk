package com.huawei.hms.hmsscankit.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.ml.scan.HmsScan;

public interface IRemoteHmsDecoderDelegate extends IInterface {
  HmsScan[] decodeInBitmap(DetailRect paramDetailRect, IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) throws RemoteException;
  
  HmsScan[] detectWithByteBuffer(DetailRect paramDetailRect, IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) throws RemoteException;
  
  public static abstract class Stub extends Binder implements IRemoteHmsDecoderDelegate {
    private static final String DESCRIPTOR = "com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate";
    
    static final int TRANSACTION_decodeInBitmap = 1;
    
    static final int TRANSACTION_detectWithByteBuffer = 2;
    
    public Stub() {
      attachInterface(this, "com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate");
    }
    
    public static IRemoteHmsDecoderDelegate asInterface(IBinder param1IBinder) {
      if (param1IBinder == null)
        return null; 
      IInterface iInterface = param1IBinder.queryLocalInterface("com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate");
      return (iInterface != null && iInterface instanceof IRemoteHmsDecoderDelegate) ? (IRemoteHmsDecoderDelegate)iInterface : new Proxy(param1IBinder);
    }
    
    public IBinder asBinder() {
      return (IBinder)this;
    }
    
    public boolean onTransact(int param1Int1, Parcel param1Parcel1, Parcel param1Parcel2, int param1Int2) throws RemoteException {
      DetailRect detailRect1 = null;
      DetailRect detailRect2 = null;
      if (param1Int1 != 1) {
        if (param1Int1 != 2) {
          if (param1Int1 != 1598968902)
            return super.onTransact(param1Int1, param1Parcel1, param1Parcel2, param1Int2); 
          param1Parcel2.writeString("com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate");
          return true;
        } 
        param1Parcel1.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate");
        detailRect1 = detailRect2;
        if (param1Parcel1.readInt() != 0)
          detailRect1 = (DetailRect)DetailRect.CREATOR.createFromParcel(param1Parcel1); 
        arrayOfHmsScan = detectWithByteBuffer(detailRect1, IObjectWrapper.Stub.asInterface(param1Parcel1.readStrongBinder()), IObjectWrapper.Stub.asInterface(param1Parcel1.readStrongBinder()));
        param1Parcel2.writeNoException();
        param1Parcel2.writeTypedArray((Parcelable[])arrayOfHmsScan, 1);
        return true;
      } 
      arrayOfHmsScan.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate");
      if (arrayOfHmsScan.readInt() != 0)
        detailRect1 = (DetailRect)DetailRect.CREATOR.createFromParcel((Parcel)arrayOfHmsScan); 
      HmsScan[] arrayOfHmsScan = decodeInBitmap(detailRect1, IObjectWrapper.Stub.asInterface(arrayOfHmsScan.readStrongBinder()), IObjectWrapper.Stub.asInterface(arrayOfHmsScan.readStrongBinder()));
      param1Parcel2.writeNoException();
      param1Parcel2.writeTypedArray((Parcelable[])arrayOfHmsScan, 1);
      return true;
    }
    
    private static class Proxy implements IRemoteHmsDecoderDelegate {
      private IBinder mRemote;
      
      Proxy(IBinder param2IBinder) {
        this.mRemote = param2IBinder;
      }
      
      public IBinder asBinder() {
        return this.mRemote;
      }
      
      public HmsScan[] decodeInBitmap(DetailRect param2DetailRect, IObjectWrapper param2IObjectWrapper1, IObjectWrapper param2IObjectWrapper2) throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          IBinder iBinder;
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate");
          if (param2DetailRect != null) {
            parcel1.writeInt(1);
            param2DetailRect.writeToParcel(parcel1, 0);
          } else {
            parcel1.writeInt(0);
          } 
          DetailRect detailRect = null;
          if (param2IObjectWrapper1 != null) {
            iBinder = param2IObjectWrapper1.asBinder();
          } else {
            param2DetailRect = null;
          } 
          parcel1.writeStrongBinder((IBinder)param2DetailRect);
          param2DetailRect = detailRect;
          if (param2IObjectWrapper2 != null)
            iBinder = param2IObjectWrapper2.asBinder(); 
          parcel1.writeStrongBinder(iBinder);
          this.mRemote.transact(1, parcel1, parcel2, 0);
          parcel2.readException();
          return (HmsScan[])parcel2.createTypedArray(HmsScan.CREATOR);
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
      
      public HmsScan[] detectWithByteBuffer(DetailRect param2DetailRect, IObjectWrapper param2IObjectWrapper1, IObjectWrapper param2IObjectWrapper2) throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          IBinder iBinder;
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate");
          if (param2DetailRect != null) {
            parcel1.writeInt(1);
            param2DetailRect.writeToParcel(parcel1, 0);
          } else {
            parcel1.writeInt(0);
          } 
          DetailRect detailRect = null;
          if (param2IObjectWrapper1 != null) {
            iBinder = param2IObjectWrapper1.asBinder();
          } else {
            param2DetailRect = null;
          } 
          parcel1.writeStrongBinder((IBinder)param2DetailRect);
          param2DetailRect = detailRect;
          if (param2IObjectWrapper2 != null)
            iBinder = param2IObjectWrapper2.asBinder(); 
          parcel1.writeStrongBinder(iBinder);
          this.mRemote.transact(2, parcel1, parcel2, 0);
          parcel2.readException();
          return (HmsScan[])parcel2.createTypedArray(HmsScan.CREATOR);
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
      
      public String getInterfaceDescriptor() {
        return "com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate";
      }
    }
  }
  
  private static class Proxy implements IRemoteHmsDecoderDelegate {
    private IBinder mRemote;
    
    Proxy(IBinder param1IBinder) {
      this.mRemote = param1IBinder;
    }
    
    public IBinder asBinder() {
      return this.mRemote;
    }
    
    public HmsScan[] decodeInBitmap(DetailRect param1DetailRect, IObjectWrapper param1IObjectWrapper1, IObjectWrapper param1IObjectWrapper2) throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        IBinder iBinder;
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate");
        if (param1DetailRect != null) {
          parcel1.writeInt(1);
          param1DetailRect.writeToParcel(parcel1, 0);
        } else {
          parcel1.writeInt(0);
        } 
        DetailRect detailRect = null;
        if (param1IObjectWrapper1 != null) {
          iBinder = param1IObjectWrapper1.asBinder();
        } else {
          param1DetailRect = null;
        } 
        parcel1.writeStrongBinder((IBinder)param1DetailRect);
        param1DetailRect = detailRect;
        if (param1IObjectWrapper2 != null)
          iBinder = param1IObjectWrapper2.asBinder(); 
        parcel1.writeStrongBinder(iBinder);
        this.mRemote.transact(1, parcel1, parcel2, 0);
        parcel2.readException();
        return (HmsScan[])parcel2.createTypedArray(HmsScan.CREATOR);
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
    
    public HmsScan[] detectWithByteBuffer(DetailRect param1DetailRect, IObjectWrapper param1IObjectWrapper1, IObjectWrapper param1IObjectWrapper2) throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        IBinder iBinder;
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate");
        if (param1DetailRect != null) {
          parcel1.writeInt(1);
          param1DetailRect.writeToParcel(parcel1, 0);
        } else {
          parcel1.writeInt(0);
        } 
        DetailRect detailRect = null;
        if (param1IObjectWrapper1 != null) {
          iBinder = param1IObjectWrapper1.asBinder();
        } else {
          param1DetailRect = null;
        } 
        parcel1.writeStrongBinder((IBinder)param1DetailRect);
        param1DetailRect = detailRect;
        if (param1IObjectWrapper2 != null)
          iBinder = param1IObjectWrapper2.asBinder(); 
        parcel1.writeStrongBinder(iBinder);
        this.mRemote.transact(2, parcel1, parcel2, 0);
        parcel2.readException();
        return (HmsScan[])parcel2.createTypedArray(HmsScan.CREATOR);
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
    
    public String getInterfaceDescriptor() {
      return "com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate";
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\api\IRemoteHmsDecoderDelegate.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */