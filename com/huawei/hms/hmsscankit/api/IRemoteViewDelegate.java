package com.huawei.hms.hmsscankit.api;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.ml.scan.HmsScan;

public interface IRemoteViewDelegate extends IInterface {
  HmsScan[] decodeWithBitmap(IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) throws RemoteException;
  
  boolean getLightStatus() throws RemoteException;
  
  IObjectWrapper getView() throws RemoteException;
  
  void onCreate(Bundle paramBundle) throws RemoteException;
  
  void onDestroy() throws RemoteException;
  
  void onPause() throws RemoteException;
  
  void onResume() throws RemoteException;
  
  void onStart() throws RemoteException;
  
  void onStop() throws RemoteException;
  
  void pauseContinuouslyScan() throws RemoteException;
  
  void resumeContinuouslyScan() throws RemoteException;
  
  void setOnClickListener(IObjectWrapper paramIObjectWrapper) throws RemoteException;
  
  void setOnLightVisbleCallBack(IOnLightCallback paramIOnLightCallback) throws RemoteException;
  
  void setOnResultCallback(IOnResultCallback paramIOnResultCallback) throws RemoteException;
  
  void turnOffLight() throws RemoteException;
  
  void turnOnLight() throws RemoteException;
  
  public static abstract class Stub extends Binder implements IRemoteViewDelegate {
    private static final String DESCRIPTOR = "com.huawei.hms.hmsscankit.api.IRemoteViewDelegate";
    
    static final int TRANSACTION_decodeWithBitmap = 12;
    
    static final int TRANSACTION_getLightStatus = 14;
    
    static final int TRANSACTION_getView = 1;
    
    static final int TRANSACTION_onCreate = 2;
    
    static final int TRANSACTION_onDestroy = 3;
    
    static final int TRANSACTION_onPause = 4;
    
    static final int TRANSACTION_onResume = 5;
    
    static final int TRANSACTION_onStart = 6;
    
    static final int TRANSACTION_onStop = 7;
    
    static final int TRANSACTION_pauseContinuouslyScan = 16;
    
    static final int TRANSACTION_resumeContinuouslyScan = 15;
    
    static final int TRANSACTION_setOnClickListener = 9;
    
    static final int TRANSACTION_setOnLightVisbleCallBack = 13;
    
    static final int TRANSACTION_setOnResultCallback = 8;
    
    static final int TRANSACTION_turnOffLight = 11;
    
    static final int TRANSACTION_turnOnLight = 10;
    
    public Stub() {
      attachInterface(this, "com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
    }
    
    public static IRemoteViewDelegate asInterface(IBinder param1IBinder) {
      if (param1IBinder == null)
        return null; 
      IInterface iInterface = param1IBinder.queryLocalInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
      return (iInterface != null && iInterface instanceof IRemoteViewDelegate) ? (IRemoteViewDelegate)iInterface : new Proxy(param1IBinder);
    }
    
    public IBinder asBinder() {
      return (IBinder)this;
    }
    
    public boolean onTransact(int param1Int1, Parcel param1Parcel1, Parcel param1Parcel2, int param1Int2) throws RemoteException {
      if (param1Int1 != 1598968902) {
        boolean bool;
        HmsScan[] arrayOfHmsScan;
        IBinder iBinder;
        Bundle bundle2 = null;
        Bundle bundle3 = null;
        switch (param1Int1) {
          default:
            return super.onTransact(param1Int1, param1Parcel1, param1Parcel2, param1Int2);
          case 16:
            param1Parcel1.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            pauseContinuouslyScan();
            param1Parcel2.writeNoException();
            return true;
          case 15:
            param1Parcel1.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            resumeContinuouslyScan();
            param1Parcel2.writeNoException();
            return true;
          case 14:
            param1Parcel1.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            bool = getLightStatus();
            param1Parcel2.writeNoException();
            param1Parcel2.writeInt(bool);
            return true;
          case 13:
            param1Parcel1.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            setOnLightVisbleCallBack(IOnLightCallback.Stub.asInterface(param1Parcel1.readStrongBinder()));
            param1Parcel2.writeNoException();
            return true;
          case 12:
            param1Parcel1.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            arrayOfHmsScan = decodeWithBitmap(IObjectWrapper.Stub.asInterface(param1Parcel1.readStrongBinder()), IObjectWrapper.Stub.asInterface(param1Parcel1.readStrongBinder()));
            param1Parcel2.writeNoException();
            param1Parcel2.writeTypedArray((Parcelable[])arrayOfHmsScan, 1);
            return true;
          case 11:
            arrayOfHmsScan.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            turnOffLight();
            param1Parcel2.writeNoException();
            return true;
          case 10:
            arrayOfHmsScan.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            turnOnLight();
            param1Parcel2.writeNoException();
            return true;
          case 9:
            arrayOfHmsScan.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            setOnClickListener(IObjectWrapper.Stub.asInterface(arrayOfHmsScan.readStrongBinder()));
            param1Parcel2.writeNoException();
            return true;
          case 8:
            arrayOfHmsScan.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            setOnResultCallback(IOnResultCallback.Stub.asInterface(arrayOfHmsScan.readStrongBinder()));
            param1Parcel2.writeNoException();
            return true;
          case 7:
            arrayOfHmsScan.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            onStop();
            param1Parcel2.writeNoException();
            return true;
          case 6:
            arrayOfHmsScan.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            onStart();
            param1Parcel2.writeNoException();
            return true;
          case 5:
            arrayOfHmsScan.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            onResume();
            param1Parcel2.writeNoException();
            return true;
          case 4:
            arrayOfHmsScan.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            onPause();
            param1Parcel2.writeNoException();
            return true;
          case 3:
            arrayOfHmsScan.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            onDestroy();
            param1Parcel2.writeNoException();
            return true;
          case 2:
            arrayOfHmsScan.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
            bundle2 = bundle3;
            if (arrayOfHmsScan.readInt() != 0)
              bundle2 = (Bundle)Bundle.CREATOR.createFromParcel((Parcel)arrayOfHmsScan); 
            onCreate(bundle2);
            param1Parcel2.writeNoException();
            return true;
          case 1:
            break;
        } 
        arrayOfHmsScan.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        IObjectWrapper iObjectWrapper = getView();
        param1Parcel2.writeNoException();
        Bundle bundle1 = bundle2;
        if (iObjectWrapper != null)
          iBinder = iObjectWrapper.asBinder(); 
        param1Parcel2.writeStrongBinder(iBinder);
        return true;
      } 
      param1Parcel2.writeString("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
      return true;
    }
    
    private static class Proxy implements IRemoteViewDelegate {
      private IBinder mRemote;
      
      Proxy(IBinder param2IBinder) {
        this.mRemote = param2IBinder;
      }
      
      public IBinder asBinder() {
        return this.mRemote;
      }
      
      public HmsScan[] decodeWithBitmap(IObjectWrapper param2IObjectWrapper1, IObjectWrapper param2IObjectWrapper2) throws RemoteException {
        Parcel parcel2 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
          IBinder iBinder;
          parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          IObjectWrapper iObjectWrapper = null;
          if (param2IObjectWrapper1 != null) {
            iBinder = param2IObjectWrapper1.asBinder();
          } else {
            param2IObjectWrapper1 = null;
          } 
          parcel2.writeStrongBinder((IBinder)param2IObjectWrapper1);
          param2IObjectWrapper1 = iObjectWrapper;
          if (param2IObjectWrapper2 != null)
            iBinder = param2IObjectWrapper2.asBinder(); 
          parcel2.writeStrongBinder(iBinder);
          this.mRemote.transact(12, parcel2, parcel1, 0);
          parcel1.readException();
          return (HmsScan[])parcel1.createTypedArray(HmsScan.CREATOR);
        } finally {
          parcel1.recycle();
          parcel2.recycle();
        } 
      }
      
      public String getInterfaceDescriptor() {
        return "com.huawei.hms.hmsscankit.api.IRemoteViewDelegate";
      }
      
      public boolean getLightStatus() throws RemoteException {
        Parcel parcel2 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
          parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          IBinder iBinder = this.mRemote;
          boolean bool = false;
          iBinder.transact(14, parcel2, parcel1, 0);
          parcel1.readException();
          int i = parcel1.readInt();
          if (i != 0)
            bool = true; 
          return bool;
        } finally {
          parcel1.recycle();
          parcel2.recycle();
        } 
      }
      
      public IObjectWrapper getView() throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          this.mRemote.transact(1, parcel1, parcel2, 0);
          parcel2.readException();
          return IObjectWrapper.Stub.asInterface(parcel2.readStrongBinder());
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
      
      public void onCreate(Bundle param2Bundle) throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          if (param2Bundle != null) {
            parcel1.writeInt(1);
            param2Bundle.writeToParcel(parcel1, 0);
          } else {
            parcel1.writeInt(0);
          } 
          this.mRemote.transact(2, parcel1, parcel2, 0);
          parcel2.readException();
          return;
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
      
      public void onDestroy() throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          this.mRemote.transact(3, parcel1, parcel2, 0);
          parcel2.readException();
          return;
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
      
      public void onPause() throws RemoteException {
        Parcel parcel2 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
          parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          this.mRemote.transact(4, parcel2, parcel1, 0);
          parcel1.readException();
          return;
        } finally {
          parcel1.recycle();
          parcel2.recycle();
        } 
      }
      
      public void onResume() throws RemoteException {
        Parcel parcel2 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
          parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          this.mRemote.transact(5, parcel2, parcel1, 0);
          parcel1.readException();
          return;
        } finally {
          parcel1.recycle();
          parcel2.recycle();
        } 
      }
      
      public void onStart() throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          this.mRemote.transact(6, parcel1, parcel2, 0);
          parcel2.readException();
          return;
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
      
      public void onStop() throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          this.mRemote.transact(7, parcel1, parcel2, 0);
          parcel2.readException();
          return;
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
      
      public void pauseContinuouslyScan() throws RemoteException {
        Parcel parcel2 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
          parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          this.mRemote.transact(16, parcel2, parcel1, 0);
          parcel1.readException();
          return;
        } finally {
          parcel1.recycle();
          parcel2.recycle();
        } 
      }
      
      public void resumeContinuouslyScan() throws RemoteException {
        Parcel parcel2 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
          parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          this.mRemote.transact(15, parcel2, parcel1, 0);
          parcel1.readException();
          return;
        } finally {
          parcel1.recycle();
          parcel2.recycle();
        } 
      }
      
      public void setOnClickListener(IObjectWrapper param2IObjectWrapper) throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          if (param2IObjectWrapper != null) {
            IBinder iBinder = param2IObjectWrapper.asBinder();
          } else {
            param2IObjectWrapper = null;
          } 
          parcel1.writeStrongBinder((IBinder)param2IObjectWrapper);
          this.mRemote.transact(9, parcel1, parcel2, 0);
          parcel2.readException();
          return;
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
      
      public void setOnLightVisbleCallBack(IOnLightCallback param2IOnLightCallback) throws RemoteException {
        Parcel parcel2 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
          parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          if (param2IOnLightCallback != null) {
            IBinder iBinder = param2IOnLightCallback.asBinder();
          } else {
            param2IOnLightCallback = null;
          } 
          parcel2.writeStrongBinder((IBinder)param2IOnLightCallback);
          this.mRemote.transact(13, parcel2, parcel1, 0);
          parcel1.readException();
          return;
        } finally {
          parcel1.recycle();
          parcel2.recycle();
        } 
      }
      
      public void setOnResultCallback(IOnResultCallback param2IOnResultCallback) throws RemoteException {
        Parcel parcel2 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
          parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          if (param2IOnResultCallback != null) {
            IBinder iBinder = param2IOnResultCallback.asBinder();
          } else {
            param2IOnResultCallback = null;
          } 
          parcel2.writeStrongBinder((IBinder)param2IOnResultCallback);
          this.mRemote.transact(8, parcel2, parcel1, 0);
          parcel1.readException();
          return;
        } finally {
          parcel1.recycle();
          parcel2.recycle();
        } 
      }
      
      public void turnOffLight() throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          this.mRemote.transact(11, parcel1, parcel2, 0);
          parcel2.readException();
          return;
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
      
      public void turnOnLight() throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
          this.mRemote.transact(10, parcel1, parcel2, 0);
          parcel2.readException();
          return;
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
    }
  }
  
  private static class Proxy implements IRemoteViewDelegate {
    private IBinder mRemote;
    
    Proxy(IBinder param1IBinder) {
      this.mRemote = param1IBinder;
    }
    
    public IBinder asBinder() {
      return this.mRemote;
    }
    
    public HmsScan[] decodeWithBitmap(IObjectWrapper param1IObjectWrapper1, IObjectWrapper param1IObjectWrapper2) throws RemoteException {
      Parcel parcel2 = Parcel.obtain();
      Parcel parcel1 = Parcel.obtain();
      try {
        IBinder iBinder;
        parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        IObjectWrapper iObjectWrapper = null;
        if (param1IObjectWrapper1 != null) {
          iBinder = param1IObjectWrapper1.asBinder();
        } else {
          param1IObjectWrapper1 = null;
        } 
        parcel2.writeStrongBinder((IBinder)param1IObjectWrapper1);
        param1IObjectWrapper1 = iObjectWrapper;
        if (param1IObjectWrapper2 != null)
          iBinder = param1IObjectWrapper2.asBinder(); 
        parcel2.writeStrongBinder(iBinder);
        this.mRemote.transact(12, parcel2, parcel1, 0);
        parcel1.readException();
        return (HmsScan[])parcel1.createTypedArray(HmsScan.CREATOR);
      } finally {
        parcel1.recycle();
        parcel2.recycle();
      } 
    }
    
    public String getInterfaceDescriptor() {
      return "com.huawei.hms.hmsscankit.api.IRemoteViewDelegate";
    }
    
    public boolean getLightStatus() throws RemoteException {
      Parcel parcel2 = Parcel.obtain();
      Parcel parcel1 = Parcel.obtain();
      try {
        parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        IBinder iBinder = this.mRemote;
        boolean bool = false;
        iBinder.transact(14, parcel2, parcel1, 0);
        parcel1.readException();
        int i = parcel1.readInt();
        if (i != 0)
          bool = true; 
        return bool;
      } finally {
        parcel1.recycle();
        parcel2.recycle();
      } 
    }
    
    public IObjectWrapper getView() throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        this.mRemote.transact(1, parcel1, parcel2, 0);
        parcel2.readException();
        return IObjectWrapper.Stub.asInterface(parcel2.readStrongBinder());
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
    
    public void onCreate(Bundle param1Bundle) throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        if (param1Bundle != null) {
          parcel1.writeInt(1);
          param1Bundle.writeToParcel(parcel1, 0);
        } else {
          parcel1.writeInt(0);
        } 
        this.mRemote.transact(2, parcel1, parcel2, 0);
        parcel2.readException();
        return;
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
    
    public void onDestroy() throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        this.mRemote.transact(3, parcel1, parcel2, 0);
        parcel2.readException();
        return;
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
    
    public void onPause() throws RemoteException {
      Parcel parcel2 = Parcel.obtain();
      Parcel parcel1 = Parcel.obtain();
      try {
        parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        this.mRemote.transact(4, parcel2, parcel1, 0);
        parcel1.readException();
        return;
      } finally {
        parcel1.recycle();
        parcel2.recycle();
      } 
    }
    
    public void onResume() throws RemoteException {
      Parcel parcel2 = Parcel.obtain();
      Parcel parcel1 = Parcel.obtain();
      try {
        parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        this.mRemote.transact(5, parcel2, parcel1, 0);
        parcel1.readException();
        return;
      } finally {
        parcel1.recycle();
        parcel2.recycle();
      } 
    }
    
    public void onStart() throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        this.mRemote.transact(6, parcel1, parcel2, 0);
        parcel2.readException();
        return;
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
    
    public void onStop() throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        this.mRemote.transact(7, parcel1, parcel2, 0);
        parcel2.readException();
        return;
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
    
    public void pauseContinuouslyScan() throws RemoteException {
      Parcel parcel2 = Parcel.obtain();
      Parcel parcel1 = Parcel.obtain();
      try {
        parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        this.mRemote.transact(16, parcel2, parcel1, 0);
        parcel1.readException();
        return;
      } finally {
        parcel1.recycle();
        parcel2.recycle();
      } 
    }
    
    public void resumeContinuouslyScan() throws RemoteException {
      Parcel parcel2 = Parcel.obtain();
      Parcel parcel1 = Parcel.obtain();
      try {
        parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        this.mRemote.transact(15, parcel2, parcel1, 0);
        parcel1.readException();
        return;
      } finally {
        parcel1.recycle();
        parcel2.recycle();
      } 
    }
    
    public void setOnClickListener(IObjectWrapper param1IObjectWrapper) throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        if (param1IObjectWrapper != null) {
          IBinder iBinder = param1IObjectWrapper.asBinder();
        } else {
          param1IObjectWrapper = null;
        } 
        parcel1.writeStrongBinder((IBinder)param1IObjectWrapper);
        this.mRemote.transact(9, parcel1, parcel2, 0);
        parcel2.readException();
        return;
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
    
    public void setOnLightVisbleCallBack(IOnLightCallback param1IOnLightCallback) throws RemoteException {
      Parcel parcel2 = Parcel.obtain();
      Parcel parcel1 = Parcel.obtain();
      try {
        parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        if (param1IOnLightCallback != null) {
          IBinder iBinder = param1IOnLightCallback.asBinder();
        } else {
          param1IOnLightCallback = null;
        } 
        parcel2.writeStrongBinder((IBinder)param1IOnLightCallback);
        this.mRemote.transact(13, parcel2, parcel1, 0);
        parcel1.readException();
        return;
      } finally {
        parcel1.recycle();
        parcel2.recycle();
      } 
    }
    
    public void setOnResultCallback(IOnResultCallback param1IOnResultCallback) throws RemoteException {
      Parcel parcel2 = Parcel.obtain();
      Parcel parcel1 = Parcel.obtain();
      try {
        parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        if (param1IOnResultCallback != null) {
          IBinder iBinder = param1IOnResultCallback.asBinder();
        } else {
          param1IOnResultCallback = null;
        } 
        parcel2.writeStrongBinder((IBinder)param1IOnResultCallback);
        this.mRemote.transact(8, parcel2, parcel1, 0);
        parcel1.readException();
        return;
      } finally {
        parcel1.recycle();
        parcel2.recycle();
      } 
    }
    
    public void turnOffLight() throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        this.mRemote.transact(11, parcel1, parcel2, 0);
        parcel2.readException();
        return;
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
    
    public void turnOnLight() throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteViewDelegate");
        this.mRemote.transact(10, parcel1, parcel2, 0);
        parcel2.readException();
        return;
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\api\IRemoteViewDelegate.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */