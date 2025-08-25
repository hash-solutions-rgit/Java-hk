package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;

public class StandardGifDecoder implements GifDecoder {
  private static final int BYTES_PER_INTEGER = 4;
  
  private static final int COLOR_TRANSPARENT_BLACK = 0;
  
  private static final int INITIAL_FRAME_POINTER = -1;
  
  private static final int MASK_INT_LOWEST_BYTE = 255;
  
  private static final int MAX_STACK_SIZE = 4096;
  
  private static final int NULL_CODE = -1;
  
  private static final String TAG = "StandardGifDecoder";
  
  private int[] act;
  
  private Bitmap.Config bitmapConfig = Bitmap.Config.ARGB_8888;
  
  private final GifDecoder.BitmapProvider bitmapProvider;
  
  private byte[] block;
  
  private int downsampledHeight;
  
  private int downsampledWidth;
  
  private int framePointer;
  
  private GifHeader header;
  
  private Boolean isFirstFrameTransparent;
  
  private byte[] mainPixels;
  
  private int[] mainScratch;
  
  private GifHeaderParser parser;
  
  private final int[] pct = new int[256];
  
  private byte[] pixelStack;
  
  private short[] prefix;
  
  private Bitmap previousImage;
  
  private ByteBuffer rawData;
  
  private int sampleSize;
  
  private boolean savePrevious;
  
  private int status;
  
  private byte[] suffix;
  
  public StandardGifDecoder(GifDecoder.BitmapProvider paramBitmapProvider) {
    this.bitmapProvider = paramBitmapProvider;
    this.header = new GifHeader();
  }
  
  public StandardGifDecoder(GifDecoder.BitmapProvider paramBitmapProvider, GifHeader paramGifHeader, ByteBuffer paramByteBuffer) {
    this(paramBitmapProvider, paramGifHeader, paramByteBuffer, 1);
  }
  
  public StandardGifDecoder(GifDecoder.BitmapProvider paramBitmapProvider, GifHeader paramGifHeader, ByteBuffer paramByteBuffer, int paramInt) {
    this(paramBitmapProvider);
    setData(paramGifHeader, paramByteBuffer, paramInt);
  }
  
  private int averageColorsNear(int paramInt1, int paramInt2, int paramInt3) {
    int i;
    int m;
    int k;
    int i2;
    int i1;
    int i4;
    int i7 = paramInt1;
    int i6 = 0;
    int i5 = 0;
    int i3 = i5;
    int n = i3;
    int j = n;
    while (i7 < this.sampleSize + paramInt1) {
      byte[] arrayOfByte = this.mainPixels;
      if (i7 < arrayOfByte.length && i7 < paramInt2) {
        int i10;
        int i11 = arrayOfByte[i7];
        int i16 = this.act[i11 & 0xFF];
        int i15 = i6;
        int i14 = i5;
        int i13 = i3;
        int i12 = n;
        i11 = j;
        if (i16 != 0) {
          i15 = i6 + (i16 >> 24 & 0xFF);
          i14 = i5 + (i16 >> 16 & 0xFF);
          i13 = i3 + (i16 >> 8 & 0xFF);
          i12 = n + (i16 & 0xFF);
          i10 = j + 1;
        } 
        i7++;
        i6 = i15;
        i5 = i14;
        i2 = i13;
        m = i12;
        i = i10;
      } 
    } 
    int i9 = paramInt1 + paramInt3;
    paramInt1 = i9;
    int i8 = i6;
    while (paramInt1 < this.sampleSize + i9) {
      byte[] arrayOfByte = this.mainPixels;
      if (paramInt1 < arrayOfByte.length && paramInt1 < paramInt2) {
        int i10;
        int i12;
        int i14;
        paramInt3 = arrayOfByte[paramInt1];
        int i17 = this.act[paramInt3 & 0xFF];
        int i16 = i8;
        int i15 = i5;
        int i13 = i2;
        int i11 = m;
        paramInt3 = i;
        if (i17 != 0) {
          i16 = i8 + (i17 >> 24 & 0xFF);
          i14 = i5 + (i17 >> 16 & 0xFF);
          i12 = i2 + (i17 >> 8 & 0xFF);
          i10 = m + (i17 & 0xFF);
          paramInt3 = i + 1;
        } 
        paramInt1++;
        i8 = i16;
        i4 = i14;
        i1 = i12;
        k = i10;
        i = paramInt3;
      } 
    } 
    return (i == 0) ? 0 : (i8 / i << 24 | i4 / i << 16 | i1 / i << 8 | k / i);
  }
  
  private void copyCopyIntoScratchRobust(GifFrame paramGifFrame) {
    boolean bool;
    int[] arrayOfInt2 = this.mainScratch;
    int n = paramGifFrame.ih / this.sampleSize;
    int j = paramGifFrame.iy / this.sampleSize;
    int m = paramGifFrame.iw / this.sampleSize;
    int i = paramGifFrame.ix;
    int i1 = this.sampleSize;
    int i2 = i / i1;
    i = this.framePointer;
    Boolean bool2 = Boolean.valueOf(true);
    if (i == 0) {
      bool = true;
    } else {
      bool = false;
    } 
    int i4 = this.downsampledWidth;
    int i3 = this.downsampledHeight;
    byte[] arrayOfByte = this.mainPixels;
    int[] arrayOfInt1 = this.act;
    Boolean bool1 = this.isFirstFrameTransparent;
    byte b1 = 8;
    i = 1;
    byte b2 = 0;
    int k = 0;
    while (true) {
      int i5;
      int i6;
      Boolean bool3;
      if (b2 < n) {
        if (paramGifFrame.interlace) {
          if (k >= n)
            if (++i != 2) {
              if (i != 3) {
                if (i == 4) {
                  k = 1;
                  b1 = 2;
                } 
              } else {
                b1 = 4;
                k = 2;
              } 
            } else {
              k = 4;
            }  
          i5 = k + b1;
          i6 = i;
        } else {
          i5 = k;
          k = b2;
          i6 = i;
        } 
        k += j;
        if (i1 == 1) {
          i = 1;
        } else {
          i = 0;
        } 
        if (k < i3) {
          int i7 = k * i4;
          int i8 = i7 + i2;
          k = i8 + m;
          int i9 = i7 + i4;
          i7 = k;
          if (i9 < k)
            i7 = i9; 
          i9 = b2 * i1 * paramGifFrame.iw;
          if (i != 0) {
            k = i8;
            while (true) {
              i = j;
              bool3 = bool1;
              if (k < i7) {
                i = arrayOfInt1[arrayOfByte[i9] & 0xFF];
                if (i != 0) {
                  arrayOfInt2[k] = i;
                  bool3 = bool1;
                } else {
                  bool3 = bool1;
                  if (bool) {
                    bool3 = bool1;
                    if (bool1 == null)
                      bool3 = bool2; 
                  } 
                } 
                i9 += i1;
                k++;
                bool1 = bool3;
                continue;
              } 
              break;
            } 
          } else {
            int i10 = j;
            k = i8;
            j = i9;
            i = m;
            m = k;
            while (true) {
              int i11 = j;
              k = i10;
              bool3 = bool1;
              j = i;
              if (m < i7) {
                j = averageColorsNear(i11, (i7 - i8) * i1 + i9, paramGifFrame.iw);
                if (j != 0) {
                  arrayOfInt2[m] = j;
                  bool3 = bool1;
                } else {
                  bool3 = bool1;
                  if (bool) {
                    bool3 = bool1;
                    if (bool1 == null)
                      bool3 = bool2; 
                  } 
                } 
                j = i11 + i1;
                m++;
                bool1 = bool3;
                continue;
              } 
              break;
            } 
            bool1 = bool3;
            b2++;
            i = k;
            m = j;
            k = i5;
            j = i;
            i = i6;
          } 
        } else {
          bool3 = bool1;
          i = j;
        } 
        j = m;
        k = i;
      } else {
        break;
      } 
      bool1 = bool3;
      b2++;
      i = k;
      m = j;
      k = i5;
      j = i;
      i = i6;
    } 
    if (this.isFirstFrameTransparent == null) {
      boolean bool3;
      if (bool1 == null) {
        bool3 = false;
      } else {
        bool3 = bool1.booleanValue();
      } 
      this.isFirstFrameTransparent = Boolean.valueOf(bool3);
    } 
  }
  
  private void copyIntoScratchFast(GifFrame paramGifFrame) {
    boolean bool1;
    boolean bool2;
    int[] arrayOfInt2 = this.mainScratch;
    int i = paramGifFrame.ih;
    int m = paramGifFrame.iy;
    int k = paramGifFrame.iw;
    int n = paramGifFrame.ix;
    if (this.framePointer == 0) {
      bool1 = true;
    } else {
      bool1 = false;
    } 
    int i1 = this.downsampledWidth;
    byte[] arrayOfByte = this.mainPixels;
    int[] arrayOfInt1 = this.act;
    byte b = 0;
    int j = -1;
    while (b < i) {
      int i2 = (b + m) * i1;
      int i3 = i2 + n;
      int i4 = i3 + k;
      int i5 = i2 + i1;
      i2 = i4;
      if (i5 < i4)
        i2 = i5; 
      i4 = paramGifFrame.iw * b;
      while (i3 < i2) {
        byte b1 = arrayOfByte[i4];
        int i6 = b1 & 0xFF;
        i5 = j;
        if (i6 != j) {
          i5 = arrayOfInt1[i6];
          if (i5 != 0) {
            arrayOfInt2[i3] = i5;
            i5 = j;
          } else {
            i5 = b1;
          } 
        } 
        i4++;
        i3++;
        j = i5;
      } 
      b++;
    } 
    if (this.isFirstFrameTransparent == null && bool1 && j != -1) {
      bool2 = true;
    } else {
      bool2 = false;
    } 
    this.isFirstFrameTransparent = Boolean.valueOf(bool2);
  }
  
  private void decodeBitmapData(GifFrame paramGifFrame) {
    int i9;
    if (paramGifFrame != null)
      this.rawData.position(paramGifFrame.bufferFrameStart); 
    if (paramGifFrame == null) {
      i9 = this.header.width * this.header.height;
    } else {
      int i14 = paramGifFrame.iw;
      i9 = paramGifFrame.ih * i14;
    } 
    byte[] arrayOfByte1 = this.mainPixels;
    if (arrayOfByte1 == null || arrayOfByte1.length < i9)
      this.mainPixels = this.bitmapProvider.obtainByteArray(i9); 
    byte[] arrayOfByte2 = this.mainPixels;
    if (this.prefix == null)
      this.prefix = new short[4096]; 
    short[] arrayOfShort = this.prefix;
    if (this.suffix == null)
      this.suffix = new byte[4096]; 
    byte[] arrayOfByte3 = this.suffix;
    if (this.pixelStack == null)
      this.pixelStack = new byte[4097]; 
    arrayOfByte1 = this.pixelStack;
    int i = readByte();
    int i13 = 1 << i;
    int i2 = i13 + 2;
    int i12 = i + 1;
    int i10 = (1 << i12) - 1;
    int i11 = 0;
    for (i = 0; i < i13; i++) {
      arrayOfShort[i] = 0;
      arrayOfByte3[i] = (byte)i;
    } 
    byte[] arrayOfByte4 = this.block;
    i = i12;
    int m = i2;
    int i5 = i10;
    int i4 = 0;
    int i7 = 0;
    int i1 = i7;
    int i8 = i1;
    int n = i8;
    int j = n;
    int i6 = j;
    int k = -1;
    int i3 = n;
    n = i2;
    i2 = i12;
    label75: while (i11 < i9) {
      i12 = i4;
      if (!i4) {
        i12 = readBlock();
        if (i12 <= 0) {
          this.status = 3;
          break;
        } 
        i7 = 0;
      } 
      i8 += (arrayOfByte4[i7] & 0xFF) << i1;
      int i15 = i7 + 1;
      int i16 = i12 - 1;
      i7 = i1 + 8;
      i4 = i;
      i = k;
      i1 = j;
      k = i4;
      i4 = i11;
      j = n;
      n = i1;
      i1 = i7;
      while (i1 >= k) {
        int i17;
        i7 = i8 & i5;
        i8 >>= k;
        i1 -= k;
        if (i7 == i13) {
          i5 = i10;
          k = i2;
          i7 = j;
          i = -1;
          m = j;
          j = i7;
          continue;
        } 
        if (i7 == i13 + 1) {
          i12 = n;
          n = j;
          j = i;
          i = k;
          i11 = i4;
          i4 = i16;
          i7 = i15;
          k = j;
          j = i12;
          continue label75;
        } 
        if (i == -1) {
          arrayOfByte2[i3] = arrayOfByte3[i7];
          i3++;
          i4++;
          i = i7;
          n = i;
          continue;
        } 
        if (i7 >= m) {
          arrayOfByte1[i6] = (byte)n;
          n = i6 + 1;
          i6 = i;
        } else {
          i11 = i7;
          n = i6;
          i6 = i11;
        } 
        while (i6 >= i13) {
          arrayOfByte1[n] = arrayOfByte3[i6];
          n++;
          i6 = arrayOfShort[i6];
        } 
        int i18 = arrayOfByte3[i6] & 0xFF;
        byte b = (byte)i18;
        arrayOfByte2[i3] = b;
        i6 = n;
        while (true) {
          i3++;
          i4++;
          if (i6 > 0) {
            arrayOfByte2[i3] = arrayOfByte1[--i6];
            continue;
          } 
          i17 = m;
          i12 = k;
          i11 = i5;
          if (m < 4096) {
            arrayOfShort[m] = (short)i;
            arrayOfByte3[m] = b;
            i = m + 1;
            i17 = i;
            i12 = k;
            i11 = i5;
            if ((i & i5) == 0) {
              i17 = i;
              i12 = k;
              i11 = i5;
              if (i < 4096) {
                i12 = k + 1;
                i11 = i5 + i;
                i17 = i;
              } 
            } 
          } 
          break;
        } 
        i = i7;
        n = i18;
        m = i17;
        k = i12;
        i5 = i11;
      } 
      i12 = i;
      int i14 = n;
      i = k;
      n = j;
      i11 = i4;
      i4 = i16;
      i7 = i15;
      k = i12;
      j = i14;
    } 
    Arrays.fill(arrayOfByte2, i3, i9, (byte)0);
  }
  
  private GifHeaderParser getHeaderParser() {
    if (this.parser == null)
      this.parser = new GifHeaderParser(); 
    return this.parser;
  }
  
  private Bitmap getNextBitmap() {
    Boolean bool = this.isFirstFrameTransparent;
    if (bool == null || bool.booleanValue()) {
      Bitmap.Config config1 = Bitmap.Config.ARGB_8888;
      Bitmap bitmap1 = this.bitmapProvider.obtain(this.downsampledWidth, this.downsampledHeight, config1);
      bitmap1.setHasAlpha(true);
      return bitmap1;
    } 
    Bitmap.Config config = this.bitmapConfig;
    Bitmap bitmap = this.bitmapProvider.obtain(this.downsampledWidth, this.downsampledHeight, config);
    bitmap.setHasAlpha(true);
    return bitmap;
  }
  
  private int readBlock() {
    int i = readByte();
    if (i <= 0)
      return i; 
    ByteBuffer byteBuffer = this.rawData;
    byteBuffer.get(this.block, 0, Math.min(i, byteBuffer.remaining()));
    return i;
  }
  
  private int readByte() {
    return this.rawData.get() & 0xFF;
  }
  
  private Bitmap setPixels(GifFrame paramGifFrame1, GifFrame paramGifFrame2) {
    int[] arrayOfInt = this.mainScratch;
    int i = 0;
    if (paramGifFrame2 == null) {
      Bitmap bitmap1 = this.previousImage;
      if (bitmap1 != null)
        this.bitmapProvider.release(bitmap1); 
      this.previousImage = null;
      Arrays.fill(arrayOfInt, 0);
    } 
    if (paramGifFrame2 != null && paramGifFrame2.dispose == 3 && this.previousImage == null)
      Arrays.fill(arrayOfInt, 0); 
    if (paramGifFrame2 != null && paramGifFrame2.dispose > 0)
      if (paramGifFrame2.dispose == 2) {
        int j;
        if (!paramGifFrame1.transparency) {
          j = this.header.bgColor;
          if (paramGifFrame1.lct != null && this.header.bgIndex == paramGifFrame1.transIndex)
            j = i; 
        } else {
          j = i;
          if (this.framePointer == 0) {
            this.isFirstFrameTransparent = Boolean.valueOf(true);
            j = i;
          } 
        } 
        int n = paramGifFrame2.ih / this.sampleSize;
        i = paramGifFrame2.iy / this.sampleSize;
        int i2 = paramGifFrame2.iw / this.sampleSize;
        int k = paramGifFrame2.ix / this.sampleSize;
        int i1 = this.downsampledWidth;
        int m = i * i1 + k;
        for (i = m; i < n * i1 + m; i += this.downsampledWidth) {
          for (k = i; k < i + i2; k++)
            arrayOfInt[k] = j; 
        } 
      } else if (paramGifFrame2.dispose == 3) {
        Bitmap bitmap1 = this.previousImage;
        if (bitmap1 != null) {
          i = this.downsampledWidth;
          bitmap1.getPixels(arrayOfInt, 0, i, 0, 0, i, this.downsampledHeight);
        } 
      }  
    decodeBitmapData(paramGifFrame1);
    if (paramGifFrame1.interlace || this.sampleSize != 1) {
      copyCopyIntoScratchRobust(paramGifFrame1);
    } else {
      copyIntoScratchFast(paramGifFrame1);
    } 
    if (this.savePrevious && (paramGifFrame1.dispose == 0 || paramGifFrame1.dispose == 1)) {
      if (this.previousImage == null)
        this.previousImage = getNextBitmap(); 
      Bitmap bitmap1 = this.previousImage;
      i = this.downsampledWidth;
      bitmap1.setPixels(arrayOfInt, 0, i, 0, 0, i, this.downsampledHeight);
    } 
    Bitmap bitmap = getNextBitmap();
    i = this.downsampledWidth;
    bitmap.setPixels(arrayOfInt, 0, i, 0, 0, i, this.downsampledHeight);
    return bitmap;
  }
  
  public void advance() {
    this.framePointer = (this.framePointer + 1) % this.header.frameCount;
  }
  
  public void clear() {
    this.header = null;
    byte[] arrayOfByte2 = this.mainPixels;
    if (arrayOfByte2 != null)
      this.bitmapProvider.release(arrayOfByte2); 
    int[] arrayOfInt = this.mainScratch;
    if (arrayOfInt != null)
      this.bitmapProvider.release(arrayOfInt); 
    Bitmap bitmap = this.previousImage;
    if (bitmap != null)
      this.bitmapProvider.release(bitmap); 
    this.previousImage = null;
    this.rawData = null;
    this.isFirstFrameTransparent = null;
    byte[] arrayOfByte1 = this.block;
    if (arrayOfByte1 != null)
      this.bitmapProvider.release(arrayOfByte1); 
  }
  
  public int getByteSize() {
    return this.rawData.limit() + this.mainPixels.length + this.mainScratch.length * 4;
  }
  
  public int getCurrentFrameIndex() {
    return this.framePointer;
  }
  
  public ByteBuffer getData() {
    return this.rawData;
  }
  
  public int getDelay(int paramInt) {
    if (paramInt >= 0 && paramInt < this.header.frameCount) {
      paramInt = ((GifFrame)this.header.frames.get(paramInt)).delay;
    } else {
      paramInt = -1;
    } 
    return paramInt;
  }
  
  public int getFrameCount() {
    return this.header.frameCount;
  }
  
  public int getHeight() {
    return this.header.height;
  }
  
  @Deprecated
  public int getLoopCount() {
    return (this.header.loopCount == -1) ? 1 : this.header.loopCount;
  }
  
  public int getNetscapeLoopCount() {
    return this.header.loopCount;
  }
  
  public int getNextDelay() {
    if (this.header.frameCount > 0) {
      int i = this.framePointer;
      if (i >= 0)
        return getDelay(i); 
    } 
    return 0;
  }
  
  public Bitmap getNextFrame() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield header : Lcom/bumptech/glide/gifdecoder/GifHeader;
    //   6: getfield frameCount : I
    //   9: ifle -> 19
    //   12: aload_0
    //   13: getfield framePointer : I
    //   16: ifge -> 90
    //   19: getstatic com/bumptech/glide/gifdecoder/StandardGifDecoder.TAG : Ljava/lang/String;
    //   22: astore_2
    //   23: aload_2
    //   24: iconst_3
    //   25: invokestatic isLoggable : (Ljava/lang/String;I)Z
    //   28: ifeq -> 85
    //   31: new java/lang/StringBuilder
    //   34: astore_3
    //   35: aload_3
    //   36: invokespecial <init> : ()V
    //   39: aload_3
    //   40: ldc_w 'Unable to decode frame, frameCount='
    //   43: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   46: pop
    //   47: aload_3
    //   48: aload_0
    //   49: getfield header : Lcom/bumptech/glide/gifdecoder/GifHeader;
    //   52: getfield frameCount : I
    //   55: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   58: pop
    //   59: aload_3
    //   60: ldc_w ', framePointer='
    //   63: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   66: pop
    //   67: aload_3
    //   68: aload_0
    //   69: getfield framePointer : I
    //   72: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   75: pop
    //   76: aload_2
    //   77: aload_3
    //   78: invokevirtual toString : ()Ljava/lang/String;
    //   81: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)I
    //   84: pop
    //   85: aload_0
    //   86: iconst_1
    //   87: putfield status : I
    //   90: aload_0
    //   91: getfield status : I
    //   94: istore_1
    //   95: iload_1
    //   96: iconst_1
    //   97: if_icmpeq -> 334
    //   100: iload_1
    //   101: iconst_2
    //   102: if_icmpne -> 108
    //   105: goto -> 334
    //   108: aload_0
    //   109: iconst_0
    //   110: putfield status : I
    //   113: aload_0
    //   114: getfield block : [B
    //   117: ifnonnull -> 136
    //   120: aload_0
    //   121: aload_0
    //   122: getfield bitmapProvider : Lcom/bumptech/glide/gifdecoder/GifDecoder$BitmapProvider;
    //   125: sipush #255
    //   128: invokeinterface obtainByteArray : (I)[B
    //   133: putfield block : [B
    //   136: aload_0
    //   137: getfield header : Lcom/bumptech/glide/gifdecoder/GifHeader;
    //   140: getfield frames : Ljava/util/List;
    //   143: aload_0
    //   144: getfield framePointer : I
    //   147: invokeinterface get : (I)Ljava/lang/Object;
    //   152: checkcast com/bumptech/glide/gifdecoder/GifFrame
    //   155: astore #4
    //   157: aload_0
    //   158: getfield framePointer : I
    //   161: iconst_1
    //   162: isub
    //   163: istore_1
    //   164: iload_1
    //   165: iflt -> 188
    //   168: aload_0
    //   169: getfield header : Lcom/bumptech/glide/gifdecoder/GifHeader;
    //   172: getfield frames : Ljava/util/List;
    //   175: iload_1
    //   176: invokeinterface get : (I)Ljava/lang/Object;
    //   181: checkcast com/bumptech/glide/gifdecoder/GifFrame
    //   184: astore_2
    //   185: goto -> 190
    //   188: aconst_null
    //   189: astore_2
    //   190: aload #4
    //   192: getfield lct : [I
    //   195: ifnull -> 207
    //   198: aload #4
    //   200: getfield lct : [I
    //   203: astore_3
    //   204: goto -> 215
    //   207: aload_0
    //   208: getfield header : Lcom/bumptech/glide/gifdecoder/GifHeader;
    //   211: getfield gct : [I
    //   214: astore_3
    //   215: aload_0
    //   216: aload_3
    //   217: putfield act : [I
    //   220: aload_3
    //   221: ifnonnull -> 279
    //   224: getstatic com/bumptech/glide/gifdecoder/StandardGifDecoder.TAG : Ljava/lang/String;
    //   227: astore_2
    //   228: aload_2
    //   229: iconst_3
    //   230: invokestatic isLoggable : (Ljava/lang/String;I)Z
    //   233: ifeq -> 270
    //   236: new java/lang/StringBuilder
    //   239: astore_3
    //   240: aload_3
    //   241: invokespecial <init> : ()V
    //   244: aload_3
    //   245: ldc_w 'No valid color table found for frame #'
    //   248: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   251: pop
    //   252: aload_3
    //   253: aload_0
    //   254: getfield framePointer : I
    //   257: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   260: pop
    //   261: aload_2
    //   262: aload_3
    //   263: invokevirtual toString : ()Ljava/lang/String;
    //   266: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)I
    //   269: pop
    //   270: aload_0
    //   271: iconst_1
    //   272: putfield status : I
    //   275: aload_0
    //   276: monitorexit
    //   277: aconst_null
    //   278: areturn
    //   279: aload #4
    //   281: getfield transparency : Z
    //   284: ifeq -> 322
    //   287: aload_0
    //   288: getfield act : [I
    //   291: astore_3
    //   292: aload_3
    //   293: iconst_0
    //   294: aload_0
    //   295: getfield pct : [I
    //   298: iconst_0
    //   299: aload_3
    //   300: arraylength
    //   301: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   304: aload_0
    //   305: getfield pct : [I
    //   308: astore_3
    //   309: aload_0
    //   310: aload_3
    //   311: putfield act : [I
    //   314: aload_3
    //   315: aload #4
    //   317: getfield transIndex : I
    //   320: iconst_0
    //   321: iastore
    //   322: aload_0
    //   323: aload #4
    //   325: aload_2
    //   326: invokespecial setPixels : (Lcom/bumptech/glide/gifdecoder/GifFrame;Lcom/bumptech/glide/gifdecoder/GifFrame;)Landroid/graphics/Bitmap;
    //   329: astore_2
    //   330: aload_0
    //   331: monitorexit
    //   332: aload_2
    //   333: areturn
    //   334: getstatic com/bumptech/glide/gifdecoder/StandardGifDecoder.TAG : Ljava/lang/String;
    //   337: astore_2
    //   338: aload_2
    //   339: iconst_3
    //   340: invokestatic isLoggable : (Ljava/lang/String;I)Z
    //   343: ifeq -> 380
    //   346: new java/lang/StringBuilder
    //   349: astore_3
    //   350: aload_3
    //   351: invokespecial <init> : ()V
    //   354: aload_3
    //   355: ldc_w 'Unable to decode frame, status='
    //   358: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   361: pop
    //   362: aload_3
    //   363: aload_0
    //   364: getfield status : I
    //   367: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   370: pop
    //   371: aload_2
    //   372: aload_3
    //   373: invokevirtual toString : ()Ljava/lang/String;
    //   376: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)I
    //   379: pop
    //   380: aload_0
    //   381: monitorexit
    //   382: aconst_null
    //   383: areturn
    //   384: astore_2
    //   385: aload_0
    //   386: monitorexit
    //   387: aload_2
    //   388: athrow
    // Exception table:
    //   from	to	target	type
    //   2	19	384	finally
    //   19	85	384	finally
    //   85	90	384	finally
    //   90	95	384	finally
    //   108	136	384	finally
    //   136	164	384	finally
    //   168	185	384	finally
    //   190	204	384	finally
    //   207	215	384	finally
    //   215	220	384	finally
    //   224	270	384	finally
    //   270	275	384	finally
    //   279	322	384	finally
    //   322	330	384	finally
    //   334	380	384	finally
  }
  
  public int getStatus() {
    return this.status;
  }
  
  public int getTotalIterationCount() {
    return (this.header.loopCount == -1) ? 1 : ((this.header.loopCount == 0) ? 0 : (this.header.loopCount + 1));
  }
  
  public int getWidth() {
    return this.header.width;
  }
  
  public int read(InputStream paramInputStream, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 95
    //   4: iload_2
    //   5: ifle -> 17
    //   8: wide iinc #2 4096
    //   14: goto -> 21
    //   17: sipush #16384
    //   20: istore_2
    //   21: new java/io/ByteArrayOutputStream
    //   24: astore_3
    //   25: aload_3
    //   26: iload_2
    //   27: invokespecial <init> : (I)V
    //   30: sipush #16384
    //   33: newarray byte
    //   35: astore #4
    //   37: aload_1
    //   38: aload #4
    //   40: iconst_0
    //   41: sipush #16384
    //   44: invokevirtual read : ([BII)I
    //   47: istore_2
    //   48: iload_2
    //   49: iconst_m1
    //   50: if_icmpeq -> 64
    //   53: aload_3
    //   54: aload #4
    //   56: iconst_0
    //   57: iload_2
    //   58: invokevirtual write : ([BII)V
    //   61: goto -> 37
    //   64: aload_3
    //   65: invokevirtual flush : ()V
    //   68: aload_0
    //   69: aload_3
    //   70: invokevirtual toByteArray : ()[B
    //   73: invokevirtual read : ([B)I
    //   76: pop
    //   77: goto -> 100
    //   80: astore_3
    //   81: getstatic com/bumptech/glide/gifdecoder/StandardGifDecoder.TAG : Ljava/lang/String;
    //   84: ldc_w 'Error reading data from stream'
    //   87: aload_3
    //   88: invokestatic w : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    //   91: pop
    //   92: goto -> 100
    //   95: aload_0
    //   96: iconst_2
    //   97: putfield status : I
    //   100: aload_1
    //   101: ifnull -> 123
    //   104: aload_1
    //   105: invokevirtual close : ()V
    //   108: goto -> 123
    //   111: astore_1
    //   112: getstatic com/bumptech/glide/gifdecoder/StandardGifDecoder.TAG : Ljava/lang/String;
    //   115: ldc_w 'Error closing stream'
    //   118: aload_1
    //   119: invokestatic w : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    //   122: pop
    //   123: aload_0
    //   124: getfield status : I
    //   127: ireturn
    // Exception table:
    //   from	to	target	type
    //   21	37	80	java/io/IOException
    //   37	48	80	java/io/IOException
    //   53	61	80	java/io/IOException
    //   64	77	80	java/io/IOException
    //   104	108	111	java/io/IOException
  }
  
  public int read(byte[] paramArrayOfbyte) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokespecial getHeaderParser : ()Lcom/bumptech/glide/gifdecoder/GifHeaderParser;
    //   6: aload_1
    //   7: invokevirtual setData : ([B)Lcom/bumptech/glide/gifdecoder/GifHeaderParser;
    //   10: invokevirtual parseHeader : ()Lcom/bumptech/glide/gifdecoder/GifHeader;
    //   13: astore_3
    //   14: aload_0
    //   15: aload_3
    //   16: putfield header : Lcom/bumptech/glide/gifdecoder/GifHeader;
    //   19: aload_1
    //   20: ifnull -> 29
    //   23: aload_0
    //   24: aload_3
    //   25: aload_1
    //   26: invokevirtual setData : (Lcom/bumptech/glide/gifdecoder/GifHeader;[B)V
    //   29: aload_0
    //   30: getfield status : I
    //   33: istore_2
    //   34: aload_0
    //   35: monitorexit
    //   36: iload_2
    //   37: ireturn
    //   38: astore_1
    //   39: aload_0
    //   40: monitorexit
    //   41: aload_1
    //   42: athrow
    // Exception table:
    //   from	to	target	type
    //   2	19	38	finally
    //   23	29	38	finally
    //   29	34	38	finally
  }
  
  public void resetFrameIndex() {
    this.framePointer = -1;
  }
  
  public void setData(GifHeader paramGifHeader, ByteBuffer paramByteBuffer) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: aload_1
    //   4: aload_2
    //   5: iconst_1
    //   6: invokevirtual setData : (Lcom/bumptech/glide/gifdecoder/GifHeader;Ljava/nio/ByteBuffer;I)V
    //   9: aload_0
    //   10: monitorexit
    //   11: return
    //   12: astore_1
    //   13: aload_0
    //   14: monitorexit
    //   15: aload_1
    //   16: athrow
    // Exception table:
    //   from	to	target	type
    //   2	9	12	finally
  }
  
  public void setData(GifHeader paramGifHeader, ByteBuffer paramByteBuffer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: iload_3
    //   3: ifle -> 174
    //   6: iload_3
    //   7: invokestatic highestOneBit : (I)I
    //   10: istore_3
    //   11: aload_0
    //   12: iconst_0
    //   13: putfield status : I
    //   16: aload_0
    //   17: aload_1
    //   18: putfield header : Lcom/bumptech/glide/gifdecoder/GifHeader;
    //   21: aload_0
    //   22: iconst_m1
    //   23: putfield framePointer : I
    //   26: aload_2
    //   27: invokevirtual asReadOnlyBuffer : ()Ljava/nio/ByteBuffer;
    //   30: astore_2
    //   31: aload_0
    //   32: aload_2
    //   33: putfield rawData : Ljava/nio/ByteBuffer;
    //   36: aload_2
    //   37: iconst_0
    //   38: invokevirtual position : (I)Ljava/nio/Buffer;
    //   41: pop
    //   42: aload_0
    //   43: getfield rawData : Ljava/nio/ByteBuffer;
    //   46: getstatic java/nio/ByteOrder.LITTLE_ENDIAN : Ljava/nio/ByteOrder;
    //   49: invokevirtual order : (Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;
    //   52: pop
    //   53: aload_0
    //   54: iconst_0
    //   55: putfield savePrevious : Z
    //   58: aload_1
    //   59: getfield frames : Ljava/util/List;
    //   62: invokeinterface iterator : ()Ljava/util/Iterator;
    //   67: astore_2
    //   68: aload_2
    //   69: invokeinterface hasNext : ()Z
    //   74: ifeq -> 98
    //   77: aload_2
    //   78: invokeinterface next : ()Ljava/lang/Object;
    //   83: checkcast com/bumptech/glide/gifdecoder/GifFrame
    //   86: getfield dispose : I
    //   89: iconst_3
    //   90: if_icmpne -> 68
    //   93: aload_0
    //   94: iconst_1
    //   95: putfield savePrevious : Z
    //   98: aload_0
    //   99: iload_3
    //   100: putfield sampleSize : I
    //   103: aload_0
    //   104: aload_1
    //   105: getfield width : I
    //   108: iload_3
    //   109: idiv
    //   110: putfield downsampledWidth : I
    //   113: aload_0
    //   114: aload_1
    //   115: getfield height : I
    //   118: iload_3
    //   119: idiv
    //   120: putfield downsampledHeight : I
    //   123: aload_0
    //   124: aload_0
    //   125: getfield bitmapProvider : Lcom/bumptech/glide/gifdecoder/GifDecoder$BitmapProvider;
    //   128: aload_1
    //   129: getfield width : I
    //   132: aload_1
    //   133: getfield height : I
    //   136: imul
    //   137: invokeinterface obtainByteArray : (I)[B
    //   142: putfield mainPixels : [B
    //   145: aload_0
    //   146: aload_0
    //   147: getfield bitmapProvider : Lcom/bumptech/glide/gifdecoder/GifDecoder$BitmapProvider;
    //   150: aload_0
    //   151: getfield downsampledWidth : I
    //   154: aload_0
    //   155: getfield downsampledHeight : I
    //   158: imul
    //   159: invokeinterface obtainIntArray : (I)[I
    //   164: putfield mainScratch : [I
    //   167: aload_0
    //   168: monitorexit
    //   169: return
    //   170: astore_1
    //   171: goto -> 210
    //   174: new java/lang/IllegalArgumentException
    //   177: astore_1
    //   178: new java/lang/StringBuilder
    //   181: astore_2
    //   182: aload_2
    //   183: invokespecial <init> : ()V
    //   186: aload_2
    //   187: ldc_w 'Sample size must be >=0, not: '
    //   190: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   193: pop
    //   194: aload_2
    //   195: iload_3
    //   196: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   199: pop
    //   200: aload_1
    //   201: aload_2
    //   202: invokevirtual toString : ()Ljava/lang/String;
    //   205: invokespecial <init> : (Ljava/lang/String;)V
    //   208: aload_1
    //   209: athrow
    //   210: aload_0
    //   211: monitorexit
    //   212: aload_1
    //   213: athrow
    // Exception table:
    //   from	to	target	type
    //   6	68	170	finally
    //   68	98	170	finally
    //   98	167	170	finally
    //   174	210	170	finally
  }
  
  public void setData(GifHeader paramGifHeader, byte[] paramArrayOfbyte) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: aload_1
    //   4: aload_2
    //   5: invokestatic wrap : ([B)Ljava/nio/ByteBuffer;
    //   8: invokevirtual setData : (Lcom/bumptech/glide/gifdecoder/GifHeader;Ljava/nio/ByteBuffer;)V
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: astore_1
    //   15: aload_0
    //   16: monitorexit
    //   17: aload_1
    //   18: athrow
    // Exception table:
    //   from	to	target	type
    //   2	11	14	finally
  }
  
  public void setDefaultBitmapConfig(Bitmap.Config paramConfig) {
    if (paramConfig == Bitmap.Config.ARGB_8888 || paramConfig == Bitmap.Config.RGB_565) {
      this.bitmapConfig = paramConfig;
      return;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Unsupported format: ");
    stringBuilder.append(paramConfig);
    stringBuilder.append(", must be one of ");
    stringBuilder.append(Bitmap.Config.ARGB_8888);
    stringBuilder.append(" or ");
    stringBuilder.append(Bitmap.Config.RGB_565);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\gifdecoder\StandardGifDecoder.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */