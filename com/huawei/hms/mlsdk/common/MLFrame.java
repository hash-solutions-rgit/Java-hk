package com.huawei.hms.mlsdk.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Pair;
import com.huawei.hms.mlsdk.common.internal.client.ImageConvertUtils;
import java.io.IOException;
import java.nio.ByteBuffer;

public class MLFrame {
  public static final int SCREEN_FIRST_QUADRANT = 0;
  
  public static final int SCREEN_FOURTH_QUADRANT = 3;
  
  public static final int SCREEN_SECOND_QUADRANT = 1;
  
  public static final int SCREEN_THIRD_QUADRANT = 2;
  
  private Property a;
  
  private byte[] b;
  
  private ByteBuffer c;
  
  private Bitmap d;
  
  private volatile Boolean e = Boolean.FALSE;
  
  public MLFrame() {
    this.a = new Property();
    this.c = null;
    this.d = null;
  }
  
  private MLFrame(Bitmap paramBitmap) {
    this.d = paramBitmap;
  }
  
  private MLFrame(ByteBuffer paramByteBuffer, Property paramProperty) {
    this.c = paramByteBuffer;
    if (paramProperty == null)
      paramProperty = new Property(); 
    this.a = paramProperty;
  }
  
  private MLFrame(byte[] paramArrayOfbyte) {
    this.b = paramArrayOfbyte;
  }
  
  private MLFrame(byte[] paramArrayOfbyte, Property paramProperty) {
    this(ByteBuffer.wrap(paramArrayOfbyte), paramProperty);
  }
  
  private final Bitmap a() {
    Bitmap bitmap = this.d;
    if (bitmap != null)
      return bitmap; 
    if (this.a != null) {
      byte[] arrayOfByte = wrapJpeg(false);
      Bitmap bitmap1 = BitmapFactory.decodeByteArray(arrayOfByte, 0, arrayOfByte.length);
      if (this.a.getQuadrant() != 0)
        bitmap1 = rotate(bitmap1, this.a.getQuadrant()); 
      this.d = bitmap1;
    } 
    return this.d;
  }
  
  private Pair<Integer, Integer> b() {
    Property property = this.a;
    if (property != null && property.getItemIdentity() != -1) {
      int k = this.a.getQuadrant();
      int j = 1;
      int i = j;
      if (k != 1)
        if (this.a.getQuadrant() == 3) {
          i = j;
        } else {
          i = 0;
        }  
      property = this.a;
      if (i) {
        j = property.getHeight();
      } else {
        j = property.getWidth();
      } 
      if (i != 0) {
        i = this.a.getWidth();
      } else {
        i = this.a.getHeight();
      } 
      return Pair.create(Integer.valueOf(j), Integer.valueOf(i));
    } 
    return Pair.create(Integer.valueOf(a().getWidth()), Integer.valueOf(a().getHeight()));
  }
  
  public static MLFrame fromBitmap(Bitmap paramBitmap) {
    return new MLFrame(paramBitmap);
  }
  
  public static MLFrame fromByteArray(byte[] paramArrayOfbyte, Property paramProperty) {
    return new MLFrame(paramArrayOfbyte, paramProperty);
  }
  
  public static MLFrame fromByteBuffer(ByteBuffer paramByteBuffer, Property paramProperty) {
    return new MLFrame(paramByteBuffer, paramProperty);
  }
  
  public static MLFrame fromFilePath(Context paramContext, Uri paramUri) throws IOException {
    if (paramContext != null) {
      if (paramUri != null) {
        Bitmap bitmap = MediaStore.Images.Media.getBitmap(paramContext.getContentResolver(), paramUri);
        if (bitmap != null)
          return new MLFrame(bitmap); 
        throw new RuntimeException("Failed to load bitmap from uri");
      } 
      throw new IllegalArgumentException("Parameter uri is mandatory");
    } 
    throw new IllegalArgumentException("Parameter context is mandatory");
  }
  
  public static MLFrame fromMediaImage(Image paramImage, int paramInt) {
    MLFrame mLFrame;
    int i = paramImage.getFormat();
    if (i == 256 || i == 35) {
      Image image = null;
      if (i == 256) {
        Image.Plane[] arrayOfPlane = paramImage.getPlanes();
        paramImage = image;
        if (arrayOfPlane != null) {
          paramImage = image;
          if (arrayOfPlane.length == 1) {
            paramImage = image;
            if (arrayOfPlane[0] != null) {
              paramImage = image;
              if (arrayOfPlane[0].getBuffer() != null) {
                ByteBuffer byteBuffer = arrayOfPlane[0].getBuffer();
                i = byteBuffer.remaining();
                byte[] arrayOfByte = new byte[i];
                byteBuffer.get(arrayOfByte);
                if (paramInt != 0) {
                  mLFrame = new MLFrame(rotate(BitmapFactory.decodeByteArray(arrayOfByte, 0, i), paramInt));
                } else {
                  mLFrame = new MLFrame(arrayOfByte);
                } 
              } 
            } 
          } 
        } 
      } else {
        Property.Creator creator = new Property.Creator();
        creator.setFormatType(17).setWidth(mLFrame.getWidth()).setHeight(mLFrame.getHeight()).setQuadrant(paramInt);
        Property property = creator.create();
        mLFrame = new MLFrame(ImageConvertUtils.getDataFromImage((Image)mLFrame, 2), property);
      } 
      if (mLFrame != null)
        return mLFrame; 
      throw new IllegalStateException("Failed to create frame from media image.");
    } 
    StringBuilder stringBuilder = new StringBuilder("Unsupported format: ");
    stringBuilder.append(mLFrame.getFormat());
    stringBuilder.append(", Only JPEG and YUV_420_888 are supported");
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public static Bitmap rotate(Bitmap paramBitmap, int paramInt) {
    if (paramInt >= 0 && paramInt <= 3) {
      if (paramInt == 0)
        return paramBitmap; 
      Matrix matrix = new Matrix();
      matrix.postRotate((paramInt * 90));
      return Bitmap.createBitmap(paramBitmap, 0, 0, paramBitmap.getWidth(), paramBitmap.getHeight(), matrix, true);
    } 
    StringBuilder stringBuilder = new StringBuilder(29);
    stringBuilder.append("Invalid quadrant: ");
    stringBuilder.append(paramInt);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public ByteBuffer acquireGrayByteBuffer() {
    ByteBuffer byteBuffer = this.c;
    if (byteBuffer != null && this.a != null)
      ImageConvertUtils.nv21ToGray(byteBuffer.array(), Property.a(this.a), Property.b(this.a)); 
    return this.c;
  }
  
  public Property acquireProperty() {
    return this.a;
  }
  
  public final Pair<byte[], Float> create(int paramInt1, int paramInt2) {
    byte[] arrayOfByte;
    int i = ((Integer)(b()).first).intValue();
    int j = ((Integer)(b()).second).intValue();
    float f1 = Math.min(paramInt1 / i, paramInt2 / j);
    float f2 = 1.0F;
    if (f1 >= 1.0F) {
      arrayOfByte = wrapJpeg(true);
      f1 = f2;
    } else {
      Matrix matrix = new Matrix();
      matrix.postScale(f1, f1);
      arrayOfByte = ImageConvertUtils.bitmap2Jpeg(Bitmap.createBitmap(a(), 0, 0, i, j, matrix, true), 100);
    } 
    return Pair.create(arrayOfByte, Float.valueOf(f1));
  }
  
  public ByteBuffer getByteBuffer() {
    return this.c;
  }
  
  public final MLFrame getFrame(boolean paramBoolean1, boolean paramBoolean2) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield e : Ljava/lang/Boolean;
    //   6: invokevirtual booleanValue : ()Z
    //   9: istore #4
    //   11: iload #4
    //   13: ifeq -> 20
    //   16: aload_0
    //   17: monitorexit
    //   18: aload_0
    //   19: areturn
    //   20: iload_1
    //   21: ifne -> 158
    //   24: aload_0
    //   25: getfield c : Ljava/nio/ByteBuffer;
    //   28: ifnonnull -> 34
    //   31: goto -> 158
    //   34: aload_0
    //   35: getfield a : Lcom/huawei/hms/mlsdk/common/MLFrame$Property;
    //   38: invokevirtual getFormatType : ()I
    //   41: istore_3
    //   42: iload_2
    //   43: ifeq -> 147
    //   46: iload_3
    //   47: bipush #17
    //   49: if_icmpne -> 55
    //   52: goto -> 147
    //   55: iload_3
    //   56: ldc_w 842094169
    //   59: if_icmpne -> 79
    //   62: aload_0
    //   63: aload_0
    //   64: getfield c : Ljava/nio/ByteBuffer;
    //   67: invokestatic buffer2Byte : (Ljava/nio/ByteBuffer;)[B
    //   70: invokestatic byteToNv21 : ([B)[B
    //   73: invokestatic wrap : ([B)Ljava/nio/ByteBuffer;
    //   76: putfield c : Ljava/nio/ByteBuffer;
    //   79: new com/huawei/hms/mlsdk/common/MLFrame$Property$Creator
    //   82: astore #5
    //   84: aload #5
    //   86: invokespecial <init> : ()V
    //   89: aload #5
    //   91: bipush #17
    //   93: invokevirtual setFormatType : (I)Lcom/huawei/hms/mlsdk/common/MLFrame$Property$Creator;
    //   96: aload_0
    //   97: getfield a : Lcom/huawei/hms/mlsdk/common/MLFrame$Property;
    //   100: invokevirtual getWidth : ()I
    //   103: invokevirtual setWidth : (I)Lcom/huawei/hms/mlsdk/common/MLFrame$Property$Creator;
    //   106: aload_0
    //   107: getfield a : Lcom/huawei/hms/mlsdk/common/MLFrame$Property;
    //   110: invokevirtual getHeight : ()I
    //   113: invokevirtual setHeight : (I)Lcom/huawei/hms/mlsdk/common/MLFrame$Property$Creator;
    //   116: aload_0
    //   117: getfield a : Lcom/huawei/hms/mlsdk/common/MLFrame$Property;
    //   120: invokevirtual getQuadrant : ()I
    //   123: invokevirtual setQuadrant : (I)Lcom/huawei/hms/mlsdk/common/MLFrame$Property$Creator;
    //   126: pop
    //   127: aload_0
    //   128: aload #5
    //   130: invokevirtual create : ()Lcom/huawei/hms/mlsdk/common/MLFrame$Property;
    //   133: putfield a : Lcom/huawei/hms/mlsdk/common/MLFrame$Property;
    //   136: aload_0
    //   137: getstatic java/lang/Boolean.TRUE : Ljava/lang/Boolean;
    //   140: putfield e : Ljava/lang/Boolean;
    //   143: aload_0
    //   144: monitorexit
    //   145: aload_0
    //   146: areturn
    //   147: aload_0
    //   148: getstatic java/lang/Boolean.TRUE : Ljava/lang/Boolean;
    //   151: putfield e : Ljava/lang/Boolean;
    //   154: aload_0
    //   155: monitorexit
    //   156: aload_0
    //   157: areturn
    //   158: aload_0
    //   159: aload_0
    //   160: invokevirtual getPreviewBitmap : ()Landroid/graphics/Bitmap;
    //   163: putfield d : Landroid/graphics/Bitmap;
    //   166: new com/huawei/hms/mlsdk/common/MLFrame$Creator
    //   169: astore #5
    //   171: aload #5
    //   173: invokespecial <init> : ()V
    //   176: aload_0
    //   177: aload #5
    //   179: aload_0
    //   180: invokevirtual readBitmap : ()Landroid/graphics/Bitmap;
    //   183: invokevirtual setBitmap : (Landroid/graphics/Bitmap;)Lcom/huawei/hms/mlsdk/common/MLFrame$Creator;
    //   186: invokevirtual create : ()Lcom/huawei/hms/mlsdk/common/MLFrame;
    //   189: getfield a : Lcom/huawei/hms/mlsdk/common/MLFrame$Property;
    //   192: putfield a : Lcom/huawei/hms/mlsdk/common/MLFrame$Property;
    //   195: aload_0
    //   196: getstatic java/lang/Boolean.TRUE : Ljava/lang/Boolean;
    //   199: putfield e : Ljava/lang/Boolean;
    //   202: aload_0
    //   203: monitorexit
    //   204: aload_0
    //   205: areturn
    //   206: astore #5
    //   208: aload_0
    //   209: monitorexit
    //   210: aload #5
    //   212: athrow
    // Exception table:
    //   from	to	target	type
    //   2	11	206	finally
    //   24	31	206	finally
    //   34	42	206	finally
    //   62	79	206	finally
    //   79	143	206	finally
    //   147	154	206	finally
    //   158	202	206	finally
  }
  
  public Bitmap getPreviewBitmap() {
    if (this.b != null || this.c != null || this.d != null)
      return a(); 
    throw new IllegalStateException("At least one of bytes, byteBuffer or bitmap should be not null");
  }
  
  public final void initialize() {
    ByteBuffer byteBuffer = this.c;
    if (byteBuffer != null) {
      ByteBuffer byteBuffer1 = ByteBuffer.allocate(byteBuffer.capacity());
      byteBuffer.rewind();
      byteBuffer1.put(byteBuffer);
      byteBuffer.rewind();
      byteBuffer1.flip();
      this.c = byteBuffer1;
    } 
  }
  
  public Bitmap readBitmap() {
    return this.d;
  }
  
  public final byte[] wrapJpeg(boolean paramBoolean) {
    // Byte code:
    //   0: aload_0
    //   1: getfield b : [B
    //   4: astore #4
    //   6: aload #4
    //   8: ifnull -> 14
    //   11: aload #4
    //   13: areturn
    //   14: aconst_null
    //   15: astore #5
    //   17: aload #5
    //   19: astore #4
    //   21: aload_0
    //   22: getfield c : Ljava/nio/ByteBuffer;
    //   25: ifnull -> 167
    //   28: aload_0
    //   29: getfield a : Lcom/huawei/hms/mlsdk/common/MLFrame$Property;
    //   32: invokevirtual getFormatType : ()I
    //   35: istore_3
    //   36: iload_3
    //   37: ldc_w 842094169
    //   40: if_icmpeq -> 57
    //   43: iload_3
    //   44: bipush #17
    //   46: if_icmpne -> 52
    //   49: goto -> 57
    //   52: iconst_0
    //   53: istore_2
    //   54: goto -> 59
    //   57: iconst_1
    //   58: istore_2
    //   59: iload_2
    //   60: ifeq -> 156
    //   63: iload_1
    //   64: ifeq -> 81
    //   67: aload #5
    //   69: astore #4
    //   71: aload_0
    //   72: getfield a : Lcom/huawei/hms/mlsdk/common/MLFrame$Property;
    //   75: invokevirtual getQuadrant : ()I
    //   78: ifne -> 167
    //   81: aload_0
    //   82: getfield c : Ljava/nio/ByteBuffer;
    //   85: invokestatic buffer2Byte : (Ljava/nio/ByteBuffer;)[B
    //   88: astore #5
    //   90: aload #5
    //   92: astore #4
    //   94: ldc_w 842094169
    //   97: iload_3
    //   98: if_icmpne -> 108
    //   101: aload #5
    //   103: invokestatic byteToNv21 : ([B)[B
    //   106: astore #4
    //   108: aload #4
    //   110: aload_0
    //   111: getfield a : Lcom/huawei/hms/mlsdk/common/MLFrame$Property;
    //   114: invokevirtual getWidth : ()I
    //   117: aload_0
    //   118: getfield a : Lcom/huawei/hms/mlsdk/common/MLFrame$Property;
    //   121: invokevirtual getHeight : ()I
    //   124: invokestatic nv21ToJpeg : ([BII)[B
    //   127: astore #5
    //   129: aload #5
    //   131: astore #4
    //   133: aload_0
    //   134: getfield a : Lcom/huawei/hms/mlsdk/common/MLFrame$Property;
    //   137: invokevirtual getQuadrant : ()I
    //   140: ifne -> 167
    //   143: aload_0
    //   144: aload #5
    //   146: putfield b : [B
    //   149: aload #5
    //   151: astore #4
    //   153: goto -> 167
    //   156: new java/lang/IllegalStateException
    //   159: dup
    //   160: ldc_w 'Only support NV21 or YV12'
    //   163: invokespecial <init> : (Ljava/lang/String;)V
    //   166: athrow
    //   167: aload #4
    //   169: astore #5
    //   171: aload #4
    //   173: ifnonnull -> 193
    //   176: aload_0
    //   177: invokespecial a : ()Landroid/graphics/Bitmap;
    //   180: bipush #100
    //   182: invokestatic bitmap2Jpeg : (Landroid/graphics/Bitmap;I)[B
    //   185: astore #5
    //   187: aload_0
    //   188: aload #5
    //   190: putfield b : [B
    //   193: aload #5
    //   195: areturn
  }
  
  public static class Creator {
    private MLFrame a = new MLFrame();
    
    public MLFrame create() {
      if (MLFrame.a(this.a) != null || MLFrame.b(this.a) != null)
        return this.a; 
      throw new IllegalStateException("Failed to create image instance, both bitmap and byteBuffer data are not specified.");
    }
    
    public Creator setBitmap(Bitmap param1Bitmap) {
      int j = param1Bitmap.getWidth();
      int i = param1Bitmap.getHeight();
      MLFrame.a(this.a, param1Bitmap);
      MLFrame.Property property = this.a.acquireProperty();
      MLFrame.Property.a(property, j);
      MLFrame.Property.b(property, i);
      return this;
    }
    
    public Creator setFramePropertyExt(MLFrame.Property.Ext param1Ext) {
      MLFrame.Property.a(this.a.acquireProperty(), param1Ext);
      return this;
    }
    
    public Creator setItemIdentity(int param1Int) {
      MLFrame.Property.d(this.a.acquireProperty(), param1Int);
      return this;
    }
    
    public Creator setQuadrant(int param1Int) {
      MLFrame.Property.e(this.a.acquireProperty(), param1Int);
      return this;
    }
    
    public Creator setTimestamp(long param1Long) {
      MLFrame.Property.a(this.a.acquireProperty(), param1Long);
      return this;
    }
    
    public Creator writeByteBufferData(ByteBuffer param1ByteBuffer, int param1Int1, int param1Int2, int param1Int3) {
      if (param1ByteBuffer != null) {
        if (param1ByteBuffer.capacity() >= param1Int1 * param1Int2) {
          if (param1Int3 == 17 || param1Int3 == 16 || param1Int3 == 842094169) {
            MLFrame.a(this.a, param1ByteBuffer);
            MLFrame.Property property = this.a.acquireProperty();
            if (property != null) {
              MLFrame.Property.c(property, param1Int3);
              MLFrame.Property.a(property, param1Int1);
              MLFrame.Property.b(property, param1Int2);
            } 
            return this;
          } 
          StringBuilder stringBuilder = new StringBuilder("Parameter formatType:");
          stringBuilder.append(param1Int3);
          stringBuilder.append(" is not supported");
          throw new IllegalArgumentException(stringBuilder.toString());
        } 
        throw new IllegalArgumentException("Not enough capacity for image data size.");
      } 
      throw new IllegalArgumentException("Parameter： data is not specified");
    }
  }
  
  public static class Property {
    public static final int IMAGE_FORMAT_NV21 = 17;
    
    public static final int IMAGE_FORMAT_YV12 = 842094169;
    
    public static final int SCREEN_FIRST_QUADRANT = 0;
    
    public static final int SCREEN_FOURTH_QUADRANT = 3;
    
    public static final int SCREEN_SECOND_QUADRANT = 1;
    
    public static final int SCREEN_THIRD_QUADRANT = 2;
    
    private int a;
    
    private int b;
    
    private int c = 0;
    
    private int d = -1;
    
    private int e = -1;
    
    private long f;
    
    private Ext g;
    
    public Property() {}
    
    private Property(int param1Int1, int param1Int2, int param1Int3, int param1Int4, int param1Int5, long param1Long, Ext param1Ext) {
      this.a = param1Int1;
      this.b = param1Int2;
      this.c = param1Int3;
      this.d = param1Int4;
      this.e = param1Int5;
      this.f = param1Long;
      this.g = param1Ext;
    }
    
    public Property(Property param1Property) {
      this.a = param1Property.getWidth();
      this.b = param1Property.getHeight();
      this.d = param1Property.getFormatType();
      this.c = param1Property.getQuadrant();
      this.e = param1Property.getItemIdentity();
      this.f = param1Property.getTimestamp();
      this.g = param1Property.getExt();
    }
    
    public Ext getExt() {
      return this.g;
    }
    
    public int getFormatType() {
      return this.d;
    }
    
    public int getHeight() {
      return this.b;
    }
    
    public int getItemIdentity() {
      return this.e;
    }
    
    public int getQuadrant() {
      return this.c;
    }
    
    public long getTimestamp() {
      return this.f;
    }
    
    public int getWidth() {
      return this.a;
    }
    
    public void resetWidthAndHeight() {
      if (this.c % 2 != 0) {
        int i = this.a;
        this.a = this.b;
        this.b = i;
      } 
      this.c = 0;
    }
    
    public static class Creator {
      private int a;
      
      private int b;
      
      private int c;
      
      private int d;
      
      private int e;
      
      private long f;
      
      private MLFrame.Property.Ext g;
      
      public MLFrame.Property create() {
        return new MLFrame.Property(this.a, this.b, this.c, this.d, this.e, this.f, this.g, (byte)0);
      }
      
      public Creator setExt(MLFrame.Property.Ext param2Ext) {
        this.g = param2Ext;
        return this;
      }
      
      public Creator setFormatType(int param2Int) {
        this.d = param2Int;
        return this;
      }
      
      public Creator setHeight(int param2Int) {
        this.b = param2Int;
        return this;
      }
      
      public Creator setItemIdentity(int param2Int) {
        this.e = param2Int;
        return this;
      }
      
      public Creator setQuadrant(int param2Int) {
        this.c = param2Int;
        return this;
      }
      
      public Creator setTimestamp(int param2Int) {
        this.f = param2Int;
        return this;
      }
      
      public Creator setWidth(int param2Int) {
        this.a = param2Int;
        return this;
      }
    }
    
    public static class Ext {
      private int a = 0;
      
      private int b;
      
      private int c = 0;
      
      private Ext(int param2Int1, int param2Int2, int param2Int3) {
        this.a = param2Int1;
        this.c = param2Int2;
        this.b = param2Int3;
      }
      
      public int getLensId() {
        return this.a;
      }
      
      public int getMaxZoom() {
        return this.b;
      }
      
      public int getZoom() {
        return this.c;
      }
      
      public static class Creator {
        private int a = 0;
        
        private int b = 0;
        
        private int c;
        
        public MLFrame.Property.Ext build() {
          return new MLFrame.Property.Ext(this.a, this.b, this.c, (byte)0);
        }
        
        public Creator setLensId(int param3Int) {
          this.a = param3Int;
          return this;
        }
        
        public Creator setMaxZoom(int param3Int) {
          this.c = param3Int;
          return this;
        }
        
        public Creator setZoom(int param3Int) {
          this.b = param3Int;
          return this;
        }
      }
    }
    
    public static class Creator {
      private int a = 0;
      
      private int b = 0;
      
      private int c;
      
      public MLFrame.Property.Ext build() {
        return new MLFrame.Property.Ext(this.a, this.b, this.c, (byte)0);
      }
      
      public Creator setLensId(int param2Int) {
        this.a = param2Int;
        return this;
      }
      
      public Creator setMaxZoom(int param2Int) {
        this.c = param2Int;
        return this;
      }
      
      public Creator setZoom(int param2Int) {
        this.b = param2Int;
        return this;
      }
    }
  }
  
  public static class Creator {
    private int a;
    
    private int b;
    
    private int c;
    
    private int d;
    
    private int e;
    
    private long f;
    
    private MLFrame.Property.Ext g;
    
    public MLFrame.Property create() {
      return new MLFrame.Property(this.a, this.b, this.c, this.d, this.e, this.f, this.g, (byte)0);
    }
    
    public Creator setExt(MLFrame.Property.Ext param1Ext) {
      this.g = param1Ext;
      return this;
    }
    
    public Creator setFormatType(int param1Int) {
      this.d = param1Int;
      return this;
    }
    
    public Creator setHeight(int param1Int) {
      this.b = param1Int;
      return this;
    }
    
    public Creator setItemIdentity(int param1Int) {
      this.e = param1Int;
      return this;
    }
    
    public Creator setQuadrant(int param1Int) {
      this.c = param1Int;
      return this;
    }
    
    public Creator setTimestamp(int param1Int) {
      this.f = param1Int;
      return this;
    }
    
    public Creator setWidth(int param1Int) {
      this.a = param1Int;
      return this;
    }
  }
  
  public static class Ext {
    private int a = 0;
    
    private int b;
    
    private int c = 0;
    
    private Ext(int param1Int1, int param1Int2, int param1Int3) {
      this.a = param1Int1;
      this.c = param1Int2;
      this.b = param1Int3;
    }
    
    public int getLensId() {
      return this.a;
    }
    
    public int getMaxZoom() {
      return this.b;
    }
    
    public int getZoom() {
      return this.c;
    }
    
    public static class Creator {
      private int a = 0;
      
      private int b = 0;
      
      private int c;
      
      public MLFrame.Property.Ext build() {
        return new MLFrame.Property.Ext(this.a, this.b, this.c, (byte)0);
      }
      
      public Creator setLensId(int param3Int) {
        this.a = param3Int;
        return this;
      }
      
      public Creator setMaxZoom(int param3Int) {
        this.c = param3Int;
        return this;
      }
      
      public Creator setZoom(int param3Int) {
        this.b = param3Int;
        return this;
      }
    }
  }
  
  public static class Creator {
    private int a = 0;
    
    private int b = 0;
    
    private int c;
    
    public MLFrame.Property.Ext build() {
      return new MLFrame.Property.Ext(this.a, this.b, this.c, (byte)0);
    }
    
    public Creator setLensId(int param1Int) {
      this.a = param1Int;
      return this;
    }
    
    public Creator setMaxZoom(int param1Int) {
      this.c = param1Int;
      return this;
    }
    
    public Creator setZoom(int param1Int) {
      this.b = param1Int;
      return this;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\MLFrame.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */