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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ParcelReader {
  private static final int b = 0;
  
  private static final int c = 1;
  
  private static final int d = 65262;
  
  HashMap<Integer, Integer[]> a = (HashMap)new HashMap<Integer, Integer>();
  
  private Parcel e;
  
  public ParcelReader(Parcel paramParcel) {
    this.e = paramParcel;
    a();
  }
  
  private int a(int paramInt) {
    Integer[] arrayOfInteger = this.a.get(Integer.valueOf(paramInt));
    if (arrayOfInteger != null) {
      this.e.setDataPosition(arrayOfInteger[0].intValue());
      return arrayOfInteger[1].intValue();
    } 
    throw new ParseException(this, "Field is null:".concat(String.valueOf(arrayOfInteger)), this.e);
  }
  
  private void a() {
    int i = this.e.readInt();
    int j = i & 0xFFFF;
    if ((i & 0xFFFF0000) != -65536) {
      i = i >> 16 & 0xFFFF;
    } else {
      i = this.e.readInt();
    } 
    if (j == 65262) {
      int k = this.e.dataPosition();
      j = i + k;
      if (j >= k && j <= this.e.dataSize()) {
        while (this.e.dataPosition() < j) {
          k = this.e.readInt();
          if ((k & 0xFFFF0000) != -65536) {
            i = k >> 16 & 0xFFFF;
          } else {
            i = this.e.readInt();
          } 
          int m = this.e.dataPosition();
          this.a.put(Integer.valueOf(k & 0xFFFF), new Integer[] { Integer.valueOf(m), Integer.valueOf(i) });
          this.e.setDataPosition(m + i);
        } 
        if (this.e.dataPosition() == j)
          return; 
        throw new ParseException(this, "the dataPosition is not".concat(String.valueOf(j)), this.e);
      } 
      StringBuilder stringBuilder = new StringBuilder("invalid size, start=");
      stringBuilder.append(k);
      stringBuilder.append(" end=");
      stringBuilder.append(j);
      throw new ParseException(this, stringBuilder.toString(), this.e);
    } 
    throw new ParseException(this, "Parse header error, not 65262. Got 0x".concat(String.valueOf(Integer.toHexString(j))), this.e);
  }
  
  private void a(int paramInt1, int paramInt2) {
    String str;
    Integer[] arrayOfInteger = this.a.get(Integer.valueOf(paramInt1));
    if (arrayOfInteger != null) {
      paramInt1 = arrayOfInteger[1].intValue();
      if (paramInt1 == paramInt2)
        return; 
      str = Integer.toHexString(paramInt1);
      StringBuilder stringBuilder = new StringBuilder("the field size is not ");
      stringBuilder.append(paramInt2);
      stringBuilder.append(" got ");
      stringBuilder.append(paramInt1);
      stringBuilder.append(" (0x");
      stringBuilder.append(str);
      stringBuilder.append(")");
      throw new ParseException(this, stringBuilder.toString(), this.e);
    } 
    throw new ParseException(this, "Field is null:".concat(String.valueOf(str)), this.e);
  }
  
  private int b(int paramInt1, int paramInt2) {
    Integer[] arrayOfInteger = this.a.get(Integer.valueOf(paramInt1));
    if (arrayOfInteger != null) {
      this.e.setDataPosition(arrayOfInteger[0].intValue());
      a(paramInt1, paramInt2);
      return paramInt2;
    } 
    throw new ParseException(this, "Field is null:".concat(String.valueOf(arrayOfInteger)), this.e);
  }
  
  public BigDecimal createBigDecimal(int paramInt, BigDecimal paramBigDecimal) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramBigDecimal; 
    int j = a(paramInt);
    if (j == 0)
      return null; 
    int i = this.e.dataPosition();
    byte[] arrayOfByte = this.e.createByteArray();
    paramInt = this.e.readInt();
    this.e.setDataPosition(i + j);
    return new BigDecimal(new BigInteger(arrayOfByte), paramInt);
  }
  
  public BigDecimal[] createBigDecimalArray(int paramInt, BigDecimal[] paramArrayOfBigDecimal) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOfBigDecimal; 
    int j = a(paramInt);
    if (j == 0)
      return null; 
    int i = this.e.dataPosition();
    int k = this.e.readInt();
    paramArrayOfBigDecimal = new BigDecimal[k];
    for (paramInt = 0; paramInt < k; paramInt++) {
      byte[] arrayOfByte = this.e.createByteArray();
      int m = this.e.readInt();
      paramArrayOfBigDecimal[paramInt] = new BigDecimal(new BigInteger(arrayOfByte), m);
    } 
    this.e.setDataPosition(i + j);
    return paramArrayOfBigDecimal;
  }
  
  public BigInteger createBigInteger(int paramInt, BigInteger paramBigInteger) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramBigInteger; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    byte[] arrayOfByte = this.e.createByteArray();
    this.e.setDataPosition(i + paramInt);
    return new BigInteger(arrayOfByte);
  }
  
  public BigInteger[] createBigIntegerArray(int paramInt, BigInteger[] paramArrayOfBigInteger) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOfBigInteger; 
    int k = a(paramInt);
    if (k == 0)
      return null; 
    int i = this.e.dataPosition();
    int j = this.e.readInt();
    paramArrayOfBigInteger = new BigInteger[j];
    for (paramInt = 0; paramInt < j; paramInt++)
      paramArrayOfBigInteger[paramInt] = new BigInteger(this.e.createByteArray()); 
    this.e.setDataPosition(i + k);
    return paramArrayOfBigInteger;
  }
  
  public boolean[] createBooleanArray(int paramInt, boolean[] paramArrayOfboolean) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOfboolean; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    paramArrayOfboolean = this.e.createBooleanArray();
    this.e.setDataPosition(i + paramInt);
    return paramArrayOfboolean;
  }
  
  public ArrayList<Boolean> createBooleanList(int paramInt, ArrayList<Boolean> paramArrayList) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayList; 
    int i = a(paramInt);
    if (i == 0)
      return null; 
    int j = this.e.dataPosition();
    paramArrayList = new ArrayList<Boolean>();
    int k = this.e.readInt();
    for (paramInt = 0; paramInt < k; paramInt++) {
      boolean bool;
      if (this.e.readInt() != 0) {
        bool = true;
      } else {
        bool = false;
      } 
      paramArrayList.add(Boolean.valueOf(bool));
    } 
    this.e.setDataPosition(j + i);
    return paramArrayList;
  }
  
  public byte[] createByteArray(int paramInt, byte[] paramArrayOfbyte) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOfbyte; 
    int i = a(paramInt);
    if (i == 0)
      return null; 
    paramInt = this.e.dataPosition();
    paramArrayOfbyte = this.e.createByteArray();
    this.e.setDataPosition(paramInt + i);
    return paramArrayOfbyte;
  }
  
  public byte[][] createByteArrayArray(int paramInt, byte[][] paramArrayOfbyte) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOfbyte; 
    int k = a(paramInt);
    if (k == 0)
      return null; 
    int j = this.e.dataPosition();
    int i = this.e.readInt();
    paramArrayOfbyte = new byte[i][];
    for (paramInt = 0; paramInt < i; paramInt++)
      paramArrayOfbyte[paramInt] = this.e.createByteArray(); 
    this.e.setDataPosition(j + k);
    return paramArrayOfbyte;
  }
  
  public SparseArray<byte[]> createByteArraySparseArray(int paramInt, SparseArray<byte[]> paramSparseArray) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramSparseArray; 
    int k = a(paramInt);
    if (k == 0)
      return null; 
    int i = this.e.dataPosition();
    int j = this.e.readInt();
    paramSparseArray = new SparseArray(j);
    for (paramInt = 0; paramInt < j; paramInt++)
      paramSparseArray.append(this.e.readInt(), this.e.createByteArray()); 
    this.e.setDataPosition(i + k);
    return paramSparseArray;
  }
  
  public char[] createCharArray(int paramInt, char[] paramArrayOfchar) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOfchar; 
    int i = a(paramInt);
    if (i == 0)
      return null; 
    paramInt = this.e.dataPosition();
    paramArrayOfchar = this.e.createCharArray();
    this.e.setDataPosition(paramInt + i);
    return paramArrayOfchar;
  }
  
  public double[] createDoubleArray(int paramInt, double[] paramArrayOfdouble) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOfdouble; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    paramArrayOfdouble = this.e.createDoubleArray();
    this.e.setDataPosition(i + paramInt);
    return paramArrayOfdouble;
  }
  
  public ArrayList<Double> createDoubleList(int paramInt, ArrayList<Double> paramArrayList) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayList; 
    int j = a(paramInt);
    if (j == 0)
      return null; 
    int i = this.e.dataPosition();
    paramArrayList = new ArrayList<Double>();
    int k = this.e.readInt();
    for (paramInt = 0; paramInt < k; paramInt++)
      paramArrayList.add(Double.valueOf(this.e.readDouble())); 
    this.e.setDataPosition(i + j);
    return paramArrayList;
  }
  
  public SparseArray<Double> createDoubleSparseArray(int paramInt, SparseArray<Double> paramSparseArray) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramSparseArray; 
    int k = a(paramInt);
    if (k == 0)
      return null; 
    int i = this.e.dataPosition();
    paramSparseArray = new SparseArray();
    int j = this.e.readInt();
    for (paramInt = 0; paramInt < j; paramInt++)
      paramSparseArray.append(this.e.readInt(), Double.valueOf(this.e.readDouble())); 
    this.e.setDataPosition(i + k);
    return paramSparseArray;
  }
  
  public float[] createFloatArray(int paramInt, float[] paramArrayOffloat) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOffloat; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    paramArrayOffloat = this.e.createFloatArray();
    this.e.setDataPosition(i + paramInt);
    return paramArrayOffloat;
  }
  
  public ArrayList<Float> createFloatList(int paramInt, ArrayList<Float> paramArrayList) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayList; 
    int k = a(paramInt);
    if (k == 0)
      return null; 
    int i = this.e.dataPosition();
    paramArrayList = new ArrayList<Float>();
    int j = this.e.readInt();
    for (paramInt = 0; paramInt < j; paramInt++)
      paramArrayList.add(Float.valueOf(this.e.readFloat())); 
    this.e.setDataPosition(i + k);
    return paramArrayList;
  }
  
  public SparseArray<Float> createFloatSparseArray(int paramInt, SparseArray<Float> paramSparseArray) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramSparseArray; 
    int k = a(paramInt);
    if (k == 0)
      return null; 
    int j = this.e.dataPosition();
    paramSparseArray = new SparseArray();
    int i = this.e.readInt();
    for (paramInt = 0; paramInt < i; paramInt++)
      paramSparseArray.append(this.e.readInt(), Float.valueOf(this.e.readFloat())); 
    this.e.setDataPosition(j + k);
    return paramSparseArray;
  }
  
  public IBinder[] createIBinderArray(int paramInt, IBinder[] paramArrayOfIBinder) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOfIBinder; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    paramArrayOfIBinder = this.e.createBinderArray();
    this.e.setDataPosition(i + paramInt);
    return paramArrayOfIBinder;
  }
  
  public ArrayList<IBinder> createIBinderList(int paramInt, ArrayList<IBinder> paramArrayList) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayList; 
    int i = a(paramInt);
    if (i == 0)
      return null; 
    paramInt = this.e.dataPosition();
    paramArrayList = this.e.createBinderArrayList();
    this.e.setDataPosition(paramInt + i);
    return paramArrayList;
  }
  
  public SparseArray<IBinder> createIBinderSparseArray(int paramInt, SparseArray<IBinder> paramSparseArray) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramSparseArray; 
    int j = a(paramInt);
    if (j == 0)
      return null; 
    int k = this.e.dataPosition();
    int i = this.e.readInt();
    paramSparseArray = new SparseArray(i);
    for (paramInt = 0; paramInt < i; paramInt++)
      paramSparseArray.append(this.e.readInt(), this.e.readStrongBinder()); 
    this.e.setDataPosition(k + j);
    return paramSparseArray;
  }
  
  public int[] createIntArray(int paramInt, int[] paramArrayOfint) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOfint; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    paramArrayOfint = this.e.createIntArray();
    this.e.setDataPosition(i + paramInt);
    return paramArrayOfint;
  }
  
  public ArrayList<Integer> createIntegerList(int paramInt, ArrayList<Integer> paramArrayList) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayList; 
    int k = a(paramInt);
    if (k == 0)
      return null; 
    int j = this.e.dataPosition();
    paramArrayList = new ArrayList<Integer>();
    int i = this.e.readInt();
    for (paramInt = 0; paramInt < i; paramInt++)
      paramArrayList.add(Integer.valueOf(this.e.readInt())); 
    this.e.setDataPosition(j + k);
    return paramArrayList;
  }
  
  public long[] createLongArray(int paramInt, long[] paramArrayOflong) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOflong; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    paramArrayOflong = this.e.createLongArray();
    this.e.setDataPosition(i + paramInt);
    return paramArrayOflong;
  }
  
  public ArrayList<Long> createLongList(int paramInt, ArrayList<Long> paramArrayList) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayList; 
    int i = a(paramInt);
    if (i == 0)
      return null; 
    int k = this.e.dataPosition();
    paramArrayList = new ArrayList<Long>();
    int j = this.e.readInt();
    for (paramInt = 0; paramInt < j; paramInt++)
      paramArrayList.add(Long.valueOf(this.e.readLong())); 
    this.e.setDataPosition(k + i);
    return paramArrayList;
  }
  
  public Parcel createParcel(int paramInt, Parcel paramParcel) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramParcel; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    paramParcel = Parcel.obtain();
    paramParcel.appendFrom(this.e, i, paramInt);
    this.e.setDataPosition(i + paramInt);
    return paramParcel;
  }
  
  public Parcel[] createParcelArray(int paramInt, Parcel[] paramArrayOfParcel) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOfParcel; 
    int i = a(paramInt);
    if (i == 0)
      return null; 
    int j = this.e.dataPosition();
    int k = this.e.readInt();
    Parcel[] arrayOfParcel = new Parcel[k];
    for (paramInt = 0; paramInt < k; paramInt++) {
      int m = this.e.readInt();
      if (m != 0) {
        int n = this.e.dataPosition();
        Parcel parcel = Parcel.obtain();
        parcel.appendFrom(this.e, n, m);
        arrayOfParcel[paramInt] = parcel;
        this.e.setDataPosition(n + m);
      } else {
        arrayOfParcel[paramInt] = null;
      } 
    } 
    this.e.setDataPosition(j + i);
    return arrayOfParcel;
  }
  
  public ArrayList<Parcel> createParcelList(int paramInt, ArrayList<Parcel> paramArrayList) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayList; 
    int i = a(paramInt);
    if (i == 0)
      return null; 
    int j = this.e.dataPosition();
    int k = this.e.readInt();
    paramArrayList = new ArrayList<Parcel>();
    for (paramInt = 0; paramInt < k; paramInt++) {
      int m = this.e.readInt();
      if (m != 0) {
        int n = this.e.dataPosition();
        Parcel parcel = Parcel.obtain();
        parcel.appendFrom(this.e, n, m);
        paramArrayList.add(parcel);
        this.e.setDataPosition(n + m);
      } else {
        paramArrayList.add(null);
      } 
    } 
    this.e.setDataPosition(j + i);
    return paramArrayList;
  }
  
  public SparseArray<Parcel> createParcelSparseArray(int paramInt, SparseArray<Parcel> paramSparseArray) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramSparseArray; 
    int j = a(paramInt);
    if (j == 0)
      return null; 
    int k = this.e.dataPosition();
    int i = this.e.readInt();
    paramSparseArray = new SparseArray();
    for (paramInt = 0; paramInt < i; paramInt++) {
      int m = this.e.readInt();
      int n = this.e.readInt();
      if (n != 0) {
        int i1 = this.e.dataPosition();
        Parcel parcel = Parcel.obtain();
        parcel.appendFrom(this.e, i1, n);
        paramSparseArray.append(m, parcel);
        this.e.setDataPosition(i1 + n);
      } else {
        paramSparseArray.append(m, null);
      } 
    } 
    this.e.setDataPosition(k + j);
    return paramSparseArray;
  }
  
  public SparseBooleanArray createSparseBooleanArray(int paramInt, SparseBooleanArray paramSparseBooleanArray) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramSparseBooleanArray; 
    int i = a(paramInt);
    if (i == 0)
      return null; 
    paramInt = this.e.dataPosition();
    paramSparseBooleanArray = this.e.readSparseBooleanArray();
    this.e.setDataPosition(paramInt + i);
    return paramSparseBooleanArray;
  }
  
  public SparseIntArray createSparseIntArray(int paramInt, SparseIntArray paramSparseIntArray) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramSparseIntArray; 
    int i = a(paramInt);
    if (i == 0)
      return null; 
    int k = this.e.dataPosition();
    paramSparseIntArray = new SparseIntArray();
    int j = this.e.readInt();
    for (paramInt = 0; paramInt < j; paramInt++)
      paramSparseIntArray.append(this.e.readInt(), this.e.readInt()); 
    this.e.setDataPosition(k + i);
    return paramSparseIntArray;
  }
  
  public SparseLongArray createSparseLongArray(int paramInt, SparseLongArray paramSparseLongArray) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramSparseLongArray; 
    int k = a(paramInt);
    if (k == 0)
      return null; 
    int j = this.e.dataPosition();
    paramSparseLongArray = new SparseLongArray();
    int i = this.e.readInt();
    for (paramInt = 0; paramInt < i; paramInt++)
      paramSparseLongArray.append(this.e.readInt(), this.e.readLong()); 
    this.e.setDataPosition(j + k);
    return paramSparseLongArray;
  }
  
  public String createString(int paramInt, String paramString) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramString; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    paramString = this.e.readString();
    this.e.setDataPosition(i + paramInt);
    return paramString;
  }
  
  public String[] createStringArray(int paramInt, String[] paramArrayOfString) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOfString; 
    int i = a(paramInt);
    if (i == 0)
      return null; 
    paramInt = this.e.dataPosition();
    paramArrayOfString = this.e.createStringArray();
    this.e.setDataPosition(paramInt + i);
    return paramArrayOfString;
  }
  
  public ArrayList<String> createStringList(int paramInt, ArrayList<String> paramArrayList) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayList; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    paramArrayList = this.e.createStringArrayList();
    this.e.setDataPosition(i + paramInt);
    return paramArrayList;
  }
  
  public SparseArray<String> createStringSparseArray(int paramInt, SparseArray<String> paramSparseArray) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramSparseArray; 
    int i = a(paramInt);
    if (i == 0)
      return null; 
    int j = this.e.dataPosition();
    paramSparseArray = new SparseArray();
    int k = this.e.readInt();
    for (paramInt = 0; paramInt < k; paramInt++)
      paramSparseArray.append(this.e.readInt(), this.e.readString()); 
    this.e.setDataPosition(j + i);
    return paramSparseArray;
  }
  
  public <T> T[] createTypedArray(int paramInt, Parcelable.Creator<T> paramCreator, T[] paramArrayOfT) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayOfT; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    Object[] arrayOfObject = this.e.createTypedArray(paramCreator);
    this.e.setDataPosition(i + paramInt);
    return (T[])arrayOfObject;
  }
  
  public <T> ArrayList<T> createTypedList(int paramInt, Parcelable.Creator<T> paramCreator, ArrayList<T> paramArrayList) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramArrayList; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    ArrayList<T> arrayList = this.e.createTypedArrayList(paramCreator);
    this.e.setDataPosition(i + paramInt);
    return arrayList;
  }
  
  public <T> SparseArray<T> createTypedSparseArray(int paramInt, Parcelable.Creator<T> paramCreator, SparseArray<T> paramSparseArray) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramSparseArray; 
    int i = a(paramInt);
    if (i == 0)
      return null; 
    int k = this.e.dataPosition();
    int j = this.e.readInt();
    SparseArray<T> sparseArray = new SparseArray();
    for (paramInt = 0; paramInt < j; paramInt++) {
      int m = this.e.readInt();
      if (this.e.readInt() != 0) {
        Object object = paramCreator.createFromParcel(this.e);
      } else {
        paramSparseArray = null;
      } 
      sparseArray.append(m, paramSparseArray);
    } 
    this.e.setDataPosition(k + i);
    return sparseArray;
  }
  
  public boolean readBoolean(int paramInt, boolean paramBoolean) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramBoolean; 
    b(paramInt, 4);
    return (this.e.readInt() != 0);
  }
  
  public Boolean readBooleanObject(int paramInt, Boolean paramBoolean) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramBoolean; 
    if (a(paramInt) == 0)
      return null; 
    a(paramInt, 4);
    paramInt = this.e.readInt();
    return (paramInt != 0) ? ((paramInt != 1) ? null : Boolean.TRUE) : Boolean.FALSE;
  }
  
  public Bundle readBundle(int paramInt, Bundle paramBundle) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramBundle; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    paramBundle = this.e.readBundle();
    this.e.setDataPosition(i + paramInt);
    return paramBundle;
  }
  
  public byte readByte(int paramInt, byte paramByte) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramByte; 
    b(paramInt, 4);
    return (byte)this.e.readInt();
  }
  
  public char readChar(int paramInt, char paramChar) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramChar; 
    b(paramInt, 4);
    return (char)this.e.readInt();
  }
  
  public double readDouble(int paramInt, double paramDouble) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramDouble; 
    b(paramInt, 8);
    return this.e.readDouble();
  }
  
  public Double readDoubleObject(int paramInt, Double paramDouble) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramDouble; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    a(paramInt, 8);
    return Double.valueOf(this.e.readDouble());
  }
  
  public float readFloat(int paramInt, float paramFloat) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramFloat; 
    b(paramInt, 4);
    return this.e.readFloat();
  }
  
  public Float readFloatObject(int paramInt, Float paramFloat) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramFloat; 
    if (a(paramInt) == 0)
      return null; 
    a(paramInt, 4);
    return Float.valueOf(this.e.readFloat());
  }
  
  public IBinder readIBinder(int paramInt, IBinder paramIBinder) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramIBinder; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    int i = this.e.dataPosition();
    paramIBinder = this.e.readStrongBinder();
    this.e.setDataPosition(i + paramInt);
    return paramIBinder;
  }
  
  public int readInt(int paramInt1, int paramInt2) {
    if (!this.a.containsKey(Integer.valueOf(paramInt1)))
      return paramInt2; 
    b(paramInt1, 4);
    return this.e.readInt();
  }
  
  public Integer readIntegerObject(int paramInt, Integer paramInteger) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramInteger; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    a(paramInt, 4);
    return Integer.valueOf(this.e.readInt());
  }
  
  public void readList(int paramInt, List paramList, ClassLoader paramClassLoader) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return; 
    paramInt = a(paramInt);
    int i = this.e.dataPosition();
    if (paramInt != 0) {
      this.e.readList(paramList, paramClassLoader);
      this.e.setDataPosition(i + paramInt);
    } 
  }
  
  public long readLong(int paramInt, long paramLong) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramLong; 
    b(paramInt, 8);
    return this.e.readLong();
  }
  
  public Long readLongObject(int paramInt, Long paramLong) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramLong; 
    paramInt = a(paramInt);
    if (paramInt == 0)
      return null; 
    a(paramInt, 8);
    return Long.valueOf(this.e.readLong());
  }
  
  public <T extends Parcelable> T readParcelable(int paramInt, Parcelable.Creator<T> paramCreator, T paramT) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramT; 
    int i = a(paramInt);
    if (i == 0)
      return null; 
    paramInt = this.e.dataPosition();
    Parcelable parcelable = (Parcelable)paramCreator.createFromParcel(this.e);
    this.e.setDataPosition(paramInt + i);
    return (T)parcelable;
  }
  
  public short readShort(int paramInt, short paramShort) {
    if (!this.a.containsKey(Integer.valueOf(paramInt)))
      return paramShort; 
    b(paramInt, 4);
    return (short)this.e.readInt();
  }
  
  public class ParseException extends RuntimeException {
    final ParcelReader a;
    
    public ParseException(ParcelReader this$0, String param1String, Parcel param1Parcel) {
      super(param1String);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\common\parcel\ParcelReader.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */