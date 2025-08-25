package com.huawei.hms.common.parcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

public class ParcelWrite {
  private static final int a = 65262;
  
  private Parcel b;
  
  public ParcelWrite(Parcel paramParcel) {
    this.b = paramParcel;
  }
  
  private int a(int paramInt) {
    this.b.writeInt(paramInt | 0xFFFF0000);
    this.b.writeInt(0);
    return this.b.dataPosition();
  }
  
  private void a(int paramInt1, int paramInt2) {
    if (paramInt2 >= 65535) {
      this.b.writeInt(paramInt1 | 0xFFFF0000);
      this.b.writeInt(paramInt2);
      return;
    } 
    this.b.writeInt(paramInt1 | paramInt2 << 16);
  }
  
  private <T extends Parcelable> void a(T paramT, int paramInt) {
    int i = this.b.dataPosition();
    this.b.writeInt(1);
    int j = this.b.dataPosition();
    paramT.writeToParcel(this.b, paramInt);
    paramInt = this.b.dataPosition();
    this.b.setDataPosition(i);
    this.b.writeInt(paramInt - j);
    this.b.setDataPosition(paramInt);
  }
  
  private void b(int paramInt) {
    int i = this.b.dataPosition();
    this.b.setDataPosition(paramInt - 4);
    this.b.writeInt(i - paramInt);
    this.b.setDataPosition(i);
  }
  
  public int beginObjectHeader() {
    return a(65262);
  }
  
  public void finishObjectHeader(int paramInt) {
    b(paramInt);
  }
  
  public void writeBigDecimal(int paramInt, BigDecimal paramBigDecimal, boolean paramBoolean) {
    if (paramBigDecimal == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeByteArray(paramBigDecimal.unscaledValue().toByteArray());
      this.b.writeInt(paramBigDecimal.scale());
      b(paramInt);
    } 
  }
  
  public void writeBigDecimalArray(int paramInt, BigDecimal[] paramArrayOfBigDecimal, boolean paramBoolean) {
    boolean bool = false;
    if (paramArrayOfBigDecimal == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int j = a(paramInt);
      int i = paramArrayOfBigDecimal.length;
      this.b.writeInt(i);
      for (paramInt = bool; paramInt < i; paramInt++) {
        this.b.writeByteArray(paramArrayOfBigDecimal[paramInt].unscaledValue().toByteArray());
        this.b.writeInt(paramArrayOfBigDecimal[paramInt].scale());
      } 
      b(j);
    } 
  }
  
  public void writeBigInteger(int paramInt, BigInteger paramBigInteger, boolean paramBoolean) {
    if (paramBigInteger == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeByteArray(paramBigInteger.toByteArray());
      b(paramInt);
    } 
  }
  
  public void writeBigIntegerArray(int paramInt, BigInteger[] paramArrayOfBigInteger, boolean paramBoolean) {
    boolean bool = false;
    if (paramArrayOfBigInteger == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int i = a(paramInt);
      int j = paramArrayOfBigInteger.length;
      this.b.writeInt(j);
      for (paramInt = bool; paramInt < j; paramInt++)
        this.b.writeByteArray(paramArrayOfBigInteger[paramInt].toByteArray()); 
      b(i);
    } 
  }
  
  public void writeBoolean(int paramInt, boolean paramBoolean) {
    a(paramInt, 4);
    this.b.writeInt(paramBoolean);
  }
  
  public void writeBooleanArray(int paramInt, boolean[] paramArrayOfboolean, boolean paramBoolean) {
    if (paramArrayOfboolean == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeBooleanArray(paramArrayOfboolean);
      b(paramInt);
    } 
  }
  
  public void writeBooleanList(int paramInt, List<Boolean> paramList, boolean paramBoolean) {
    boolean bool = false;
    if (paramList == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int i = a(paramInt);
      int j = paramList.size();
      this.b.writeInt(j);
      for (paramInt = bool; paramInt < j; paramInt++)
        this.b.writeInt(((Boolean)paramList.get(paramInt)).booleanValue()); 
      b(i);
    } 
  }
  
  public void writeBooleanObject(int paramInt, Boolean paramBoolean) {
    writeBooleanObject(paramInt, paramBoolean, false);
  }
  
  public void writeBooleanObject(int paramInt, Boolean paramBoolean, boolean paramBoolean1) {
    if (paramBoolean == null) {
      if (paramBoolean1) {
        a(paramInt, 0);
        return;
      } 
    } else {
      a(paramInt, 4);
      this.b.writeInt(paramBoolean.booleanValue());
    } 
  }
  
  public void writeBundle(int paramInt, Bundle paramBundle, boolean paramBoolean) {
    if (paramBundle == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeBundle(paramBundle);
      b(paramInt);
    } 
  }
  
  public void writeByte(int paramInt, byte paramByte) {
    a(paramInt, 4);
    this.b.writeInt(paramByte);
  }
  
  public void writeByteArray(int paramInt, byte[] paramArrayOfbyte, boolean paramBoolean) {
    if (paramArrayOfbyte == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeByteArray(paramArrayOfbyte);
      b(paramInt);
    } 
  }
  
  public void writeByteArrayArray(int paramInt, byte[][] paramArrayOfbyte, boolean paramBoolean) {
    boolean bool = false;
    if (paramArrayOfbyte == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int j = a(paramInt);
      int i = paramArrayOfbyte.length;
      this.b.writeInt(i);
      for (paramInt = bool; paramInt < i; paramInt++)
        this.b.writeByteArray(paramArrayOfbyte[paramInt]); 
      b(j);
    } 
  }
  
  public void writeByteArraySparseArray(int paramInt, SparseArray<byte[]> paramSparseArray, boolean paramBoolean) {
    boolean bool = false;
    if (paramSparseArray == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int j = a(paramInt);
      int i = paramSparseArray.size();
      this.b.writeInt(i);
      for (paramInt = bool; paramInt < i; paramInt++) {
        this.b.writeInt(paramSparseArray.keyAt(paramInt));
        this.b.writeByteArray((byte[])paramSparseArray.valueAt(paramInt));
      } 
      b(j);
    } 
  }
  
  public void writeChar(int paramInt, char paramChar) {
    a(paramInt, 4);
    this.b.writeInt(paramChar);
  }
  
  public void writeCharArray(int paramInt, char[] paramArrayOfchar, boolean paramBoolean) {
    if (paramArrayOfchar == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeCharArray(paramArrayOfchar);
      b(paramInt);
    } 
  }
  
  public void writeDouble(int paramInt, double paramDouble) {
    a(paramInt, 8);
    this.b.writeDouble(paramDouble);
  }
  
  public void writeDoubleArray(int paramInt, double[] paramArrayOfdouble, boolean paramBoolean) {
    if (paramArrayOfdouble == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeDoubleArray(paramArrayOfdouble);
      b(paramInt);
    } 
  }
  
  public void writeDoubleList(int paramInt, List<Double> paramList, boolean paramBoolean) {
    boolean bool = false;
    if (paramList == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int j = a(paramInt);
      int i = paramList.size();
      this.b.writeInt(i);
      for (paramInt = bool; paramInt < i; paramInt++)
        this.b.writeDouble(((Double)paramList.get(paramInt)).doubleValue()); 
      b(j);
    } 
  }
  
  public void writeDoubleObject(int paramInt, Double paramDouble, boolean paramBoolean) {
    if (paramDouble == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      a(paramInt, 8);
      this.b.writeDouble(paramDouble.doubleValue());
    } 
  }
  
  public void writeDoubleSparseArray(int paramInt, SparseArray<Double> paramSparseArray, boolean paramBoolean) {
    boolean bool = false;
    if (paramSparseArray == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int i = a(paramInt);
      int j = paramSparseArray.size();
      this.b.writeInt(j);
      for (paramInt = bool; paramInt < j; paramInt++) {
        this.b.writeInt(paramSparseArray.keyAt(paramInt));
        this.b.writeDouble(((Double)paramSparseArray.valueAt(paramInt)).doubleValue());
      } 
      b(i);
    } 
  }
  
  public void writeFloat(int paramInt, float paramFloat) {
    a(paramInt, 4);
    this.b.writeFloat(paramFloat);
  }
  
  public void writeFloatArray(int paramInt, float[] paramArrayOffloat, boolean paramBoolean) {
    if (paramArrayOffloat == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeFloatArray(paramArrayOffloat);
      b(paramInt);
    } 
  }
  
  public void writeFloatList(int paramInt, List<Float> paramList, boolean paramBoolean) {
    boolean bool = false;
    if (paramList == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int i = a(paramInt);
      int j = paramList.size();
      this.b.writeInt(j);
      for (paramInt = bool; paramInt < j; paramInt++)
        this.b.writeFloat(((Float)paramList.get(paramInt)).floatValue()); 
      b(i);
    } 
  }
  
  public void writeFloatObject(int paramInt, Float paramFloat, boolean paramBoolean) {
    if (paramFloat == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      a(paramInt, 4);
      this.b.writeFloat(paramFloat.floatValue());
    } 
  }
  
  public void writeFloatSparseArray(int paramInt, SparseArray<Float> paramSparseArray, boolean paramBoolean) {
    boolean bool = false;
    if (paramSparseArray == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int i = a(paramInt);
      int j = paramSparseArray.size();
      this.b.writeInt(j);
      for (paramInt = bool; paramInt < j; paramInt++) {
        this.b.writeInt(paramSparseArray.keyAt(paramInt));
        this.b.writeFloat(((Float)paramSparseArray.valueAt(paramInt)).floatValue());
      } 
      b(i);
    } 
  }
  
  public void writeIBinder(int paramInt, IBinder paramIBinder, boolean paramBoolean) {
    if (paramIBinder == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeStrongBinder(paramIBinder);
      b(paramInt);
    } 
  }
  
  public void writeIBinderArray(int paramInt, IBinder[] paramArrayOfIBinder, boolean paramBoolean) {
    if (paramArrayOfIBinder == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeBinderArray(paramArrayOfIBinder);
      b(paramInt);
    } 
  }
  
  public void writeIBinderList(int paramInt, List<IBinder> paramList, boolean paramBoolean) {
    if (paramList == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeBinderList(paramList);
      b(paramInt);
    } 
  }
  
  public void writeIBinderSparseArray(int paramInt, SparseArray<IBinder> paramSparseArray, boolean paramBoolean) {
    boolean bool = false;
    if (paramSparseArray == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int j = a(paramInt);
      int i = paramSparseArray.size();
      this.b.writeInt(i);
      for (paramInt = bool; paramInt < i; paramInt++) {
        this.b.writeInt(paramSparseArray.keyAt(paramInt));
        this.b.writeStrongBinder((IBinder)paramSparseArray.valueAt(paramInt));
      } 
      b(j);
    } 
  }
  
  public void writeInt(int paramInt1, int paramInt2) {
    a(paramInt1, 4);
    this.b.writeInt(paramInt2);
  }
  
  public void writeIntArray(int paramInt, int[] paramArrayOfint, boolean paramBoolean) {
    if (paramArrayOfint == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeIntArray(paramArrayOfint);
      b(paramInt);
    } 
  }
  
  public void writeIntegerList(int paramInt, List<Integer> paramList, boolean paramBoolean) {
    boolean bool = false;
    if (paramList == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int j = a(paramInt);
      int i = paramList.size();
      this.b.writeInt(i);
      for (paramInt = bool; paramInt < i; paramInt++)
        this.b.writeInt(((Integer)paramList.get(paramInt)).intValue()); 
      b(j);
    } 
  }
  
  public void writeIntegerObject(int paramInt, Integer paramInteger, boolean paramBoolean) {
    if (paramInteger == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      a(paramInt, 4);
      this.b.writeInt(paramInteger.intValue());
    } 
  }
  
  public void writeList(int paramInt, List paramList, boolean paramBoolean) {
    if (paramList == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeList(paramList);
      b(paramInt);
    } 
  }
  
  public void writeLong(int paramInt, long paramLong) {
    a(paramInt, 8);
    this.b.writeLong(paramLong);
  }
  
  public void writeLongArray(int paramInt, long[] paramArrayOflong, boolean paramBoolean) {
    if (paramArrayOflong == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeLongArray(paramArrayOflong);
      b(paramInt);
    } 
  }
  
  public void writeLongList(int paramInt, List<Long> paramList, boolean paramBoolean) {
    boolean bool = false;
    if (paramList == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int i = a(paramInt);
      int j = paramList.size();
      this.b.writeInt(j);
      for (paramInt = bool; paramInt < j; paramInt++)
        this.b.writeLong(((Long)paramList.get(paramInt)).longValue()); 
      b(i);
    } 
  }
  
  public void writeLongObject(int paramInt, Long paramLong, boolean paramBoolean) {
    if (paramLong == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      a(paramInt, 8);
      this.b.writeLong(paramLong.longValue());
    } 
  }
  
  public void writeParcel(int paramInt, Parcel paramParcel, boolean paramBoolean) {
    if (paramParcel == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.appendFrom(paramParcel, 0, paramParcel.dataSize());
      b(paramInt);
    } 
  }
  
  public void writeParcelArray(int paramInt, Parcel[] paramArrayOfParcel, boolean paramBoolean) {
    if (paramArrayOfParcel == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int i = a(paramInt);
      int j = paramArrayOfParcel.length;
      this.b.writeInt(j);
      for (paramInt = 0; paramInt < j; paramInt++) {
        Parcel parcel = paramArrayOfParcel[paramInt];
        if (parcel != null) {
          this.b.writeInt(parcel.dataSize());
          this.b.appendFrom(parcel, 0, parcel.dataSize());
        } else {
          this.b.writeInt(0);
        } 
      } 
      b(i);
    } 
  }
  
  public void writeParcelList(int paramInt, List<Parcel> paramList, boolean paramBoolean) {
    if (paramList == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int i = a(paramInt);
      int j = paramList.size();
      this.b.writeInt(j);
      for (paramInt = 0; paramInt < j; paramInt++) {
        Parcel parcel = paramList.get(paramInt);
        if (parcel != null) {
          this.b.writeInt(parcel.dataSize());
          this.b.appendFrom(parcel, 0, parcel.dataSize());
        } else {
          this.b.writeInt(0);
        } 
      } 
      b(i);
    } 
  }
  
  public void writeParcelSparseArray(int paramInt, SparseArray<Parcel> paramSparseArray, boolean paramBoolean) {
    if (paramSparseArray == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int i = a(paramInt);
      int j = paramSparseArray.size();
      this.b.writeInt(j);
      for (paramInt = 0; paramInt < j; paramInt++) {
        this.b.writeInt(paramSparseArray.keyAt(paramInt));
        Parcel parcel = (Parcel)paramSparseArray.valueAt(paramInt);
        if (parcel != null) {
          this.b.writeInt(parcel.dataSize());
          this.b.appendFrom(parcel, 0, parcel.dataSize());
        } else {
          this.b.writeInt(0);
        } 
      } 
      b(i);
    } 
  }
  
  public void writeParcelable(int paramInt1, Parcelable paramParcelable, int paramInt2, boolean paramBoolean) {
    if (paramParcelable == null) {
      if (paramBoolean) {
        a(paramInt1, 0);
        return;
      } 
    } else {
      paramInt1 = a(paramInt1);
      paramParcelable.writeToParcel(this.b, paramInt2);
      b(paramInt1);
    } 
  }
  
  public void writeShort(int paramInt, short paramShort) {
    a(paramInt, 4);
    this.b.writeInt(paramShort);
  }
  
  public void writeSparseBooleanArray(int paramInt, SparseBooleanArray paramSparseBooleanArray, boolean paramBoolean) {
    if (paramSparseBooleanArray == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeSparseBooleanArray(paramSparseBooleanArray);
      b(paramInt);
    } 
  }
  
  public void writeSparseIntArray(int paramInt, SparseIntArray paramSparseIntArray, boolean paramBoolean) {
    boolean bool = false;
    if (paramSparseIntArray == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int j = a(paramInt);
      int i = paramSparseIntArray.size();
      this.b.writeInt(i);
      for (paramInt = bool; paramInt < i; paramInt++) {
        this.b.writeInt(paramSparseIntArray.keyAt(paramInt));
        this.b.writeInt(paramSparseIntArray.valueAt(paramInt));
      } 
      b(j);
    } 
  }
  
  public void writeSparseLongArray(int paramInt, SparseLongArray paramSparseLongArray, boolean paramBoolean) {
    boolean bool = false;
    if (paramSparseLongArray == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int i = a(paramInt);
      int j = paramSparseLongArray.size();
      this.b.writeInt(j);
      for (paramInt = bool; paramInt < j; paramInt++) {
        this.b.writeInt(paramSparseLongArray.keyAt(paramInt));
        this.b.writeLong(paramSparseLongArray.valueAt(paramInt));
      } 
      b(i);
    } 
  }
  
  public void writeString(int paramInt, String paramString, boolean paramBoolean) {
    if (paramString == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeString(paramString);
      b(paramInt);
    } 
  }
  
  public void writeStringArray(int paramInt, String[] paramArrayOfString, boolean paramBoolean) {
    if (paramArrayOfString == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeStringArray(paramArrayOfString);
      b(paramInt);
    } 
  }
  
  public void writeStringList(int paramInt, List<String> paramList, boolean paramBoolean) {
    if (paramList == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      paramInt = a(paramInt);
      this.b.writeStringList(paramList);
      b(paramInt);
    } 
  }
  
  public void writeStringSparseArray(int paramInt, SparseArray<String> paramSparseArray, boolean paramBoolean) {
    boolean bool = false;
    if (paramSparseArray == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int j = a(paramInt);
      int i = paramSparseArray.size();
      this.b.writeInt(i);
      for (paramInt = bool; paramInt < i; paramInt++) {
        this.b.writeInt(paramSparseArray.keyAt(paramInt));
        this.b.writeString((String)paramSparseArray.valueAt(paramInt));
      } 
      b(j);
    } 
  }
  
  public <T extends Parcelable> void writeTypedArray(int paramInt1, T[] paramArrayOfT, int paramInt2, boolean paramBoolean) {
    if (paramArrayOfT == null) {
      if (paramBoolean) {
        a(paramInt1, 0);
        return;
      } 
    } else {
      int j = a(paramInt1);
      int i = paramArrayOfT.length;
      this.b.writeInt(i);
      for (paramInt1 = 0; paramInt1 < i; paramInt1++) {
        T t = paramArrayOfT[paramInt1];
        if (t == null) {
          this.b.writeInt(0);
        } else {
          a(t, paramInt2);
        } 
      } 
      b(j);
    } 
  }
  
  public <T extends Parcelable> void writeTypedList(int paramInt, List<T> paramList, boolean paramBoolean) {
    if (paramList == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int j = a(paramInt);
      int i = paramList.size();
      this.b.writeInt(i);
      for (paramInt = 0; paramInt < i; paramInt++) {
        Parcelable parcelable = (Parcelable)paramList.get(paramInt);
        if (parcelable == null) {
          this.b.writeInt(0);
        } else {
          a(parcelable, 0);
        } 
      } 
      b(j);
    } 
  }
  
  public <T extends Parcelable> void writeTypedSparseArray(int paramInt, SparseArray<T> paramSparseArray, boolean paramBoolean) {
    if (paramSparseArray == null) {
      if (paramBoolean) {
        a(paramInt, 0);
        return;
      } 
    } else {
      int i = a(paramInt);
      int j = paramSparseArray.size();
      this.b.writeInt(j);
      for (paramInt = 0; paramInt < j; paramInt++) {
        this.b.writeInt(paramSparseArray.keyAt(paramInt));
        Parcelable parcelable = (Parcelable)paramSparseArray.valueAt(paramInt);
        if (parcelable == null) {
          this.b.writeInt(0);
        } else {
          a(parcelable, 0);
        } 
      } 
      b(i);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\common\parcel\ParcelWrite.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */