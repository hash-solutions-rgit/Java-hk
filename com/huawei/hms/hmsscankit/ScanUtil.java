package com.huawei.hms.hmsscankit;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.huawei.hms.ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.scankit.p.eb;
import com.huawei.hms.scankit.util.a;
import com.huawei.hms.scankit.util.b;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ScanUtil {
  static final String CONTEXT_METHOD = "initializeModule";
  
  static final String CONTEXT_PATH = "com.huawei.hms.feature.DynamicModuleInitializer";
  
  static final String CREATOR_PATH = "com.huawei.hms.scankit.Creator";
  
  public static final int ERROR_HMS_NOT_AVAILABLE = 3;
  
  public static final int ERROR_NO_CAMERA_PERMISSION = 1;
  
  public static final int ERROR_NO_READ_PERMISSION = 2;
  
  private static final int MAX_BITMAP_SIZE = 52428800;
  
  static final String MODULE_SCANKIT = "huawei_module_scankit";
  
  static final String MODULE_SCANKIT_LOCAL = "huawei_module_scankit_local";
  
  public static final String RESULT = "SCAN_RESULT";
  
  public static final int SUCCESS = 0;
  
  public static Bitmap buildBitmap(String paramString, int paramInt1, int paramInt2, int paramInt3, HmsBuildBitmapOption paramHmsBuildBitmapOption) throws WriterException {
    return (new eb()).a(paramString, paramInt1, paramInt2, paramInt3, paramHmsBuildBitmapOption);
  }
  
  public static Bitmap compressBitmap(Context paramContext, String paramString) {
    BitmapFactory.Options options = new BitmapFactory.Options();
    options.inJustDecodeBounds = true;
    BitmapFactory.decodeFile(paramString, options);
    dealBitmapFactoryOption(paramContext, options);
    return BitmapFactory.decodeFile(paramString, options);
  }
  
  public static Bitmap compressBitmapForAndroid29(Context paramContext, String paramString) {
    // Byte code:
    //   0: aconst_null
    //   1: astore #6
    //   3: aconst_null
    //   4: astore #7
    //   6: aconst_null
    //   7: astore #4
    //   9: aconst_null
    //   10: astore #5
    //   12: aload_0
    //   13: invokevirtual getContentResolver : ()Landroid/content/ContentResolver;
    //   16: getstatic android/provider/MediaStore$Images$Media.EXTERNAL_CONTENT_URI : Landroid/net/Uri;
    //   19: iconst_1
    //   20: anewarray java/lang/String
    //   23: dup
    //   24: iconst_0
    //   25: ldc '_id'
    //   27: aastore
    //   28: ldc '_data=?'
    //   30: iconst_1
    //   31: anewarray java/lang/String
    //   34: dup
    //   35: iconst_0
    //   36: aload_1
    //   37: aastore
    //   38: aconst_null
    //   39: invokevirtual query : (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
    //   42: astore_3
    //   43: aload_3
    //   44: ifnull -> 97
    //   47: aload_3
    //   48: astore #4
    //   50: aload_3
    //   51: invokeinterface moveToFirst : ()Z
    //   56: ifeq -> 97
    //   59: aload_3
    //   60: astore #4
    //   62: aload_3
    //   63: aload_3
    //   64: ldc '_id'
    //   66: invokeinterface getColumnIndex : (Ljava/lang/String;)I
    //   71: invokeinterface getInt : (I)I
    //   76: istore_2
    //   77: aload_3
    //   78: astore #4
    //   80: getstatic android/provider/MediaStore$Images$Media.EXTERNAL_CONTENT_URI : Landroid/net/Uri;
    //   83: iload_2
    //   84: invokestatic valueOf : (I)Ljava/lang/String;
    //   87: invokestatic withAppendedPath : (Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;
    //   90: astore_1
    //   91: aload_1
    //   92: astore #5
    //   94: goto -> 171
    //   97: aload_3
    //   98: astore #4
    //   100: new java/io/File
    //   103: astore #8
    //   105: aload_3
    //   106: astore #4
    //   108: aload #8
    //   110: aload_1
    //   111: invokespecial <init> : (Ljava/lang/String;)V
    //   114: aload_3
    //   115: astore #4
    //   117: aload #8
    //   119: invokevirtual exists : ()Z
    //   122: ifeq -> 171
    //   125: aload_3
    //   126: astore #4
    //   128: new android/content/ContentValues
    //   131: astore #5
    //   133: aload_3
    //   134: astore #4
    //   136: aload #5
    //   138: invokespecial <init> : ()V
    //   141: aload_3
    //   142: astore #4
    //   144: aload #5
    //   146: ldc '_data'
    //   148: aload_1
    //   149: invokevirtual put : (Ljava/lang/String;Ljava/lang/String;)V
    //   152: aload_3
    //   153: astore #4
    //   155: aload_0
    //   156: invokevirtual getContentResolver : ()Landroid/content/ContentResolver;
    //   159: getstatic android/provider/MediaStore$Images$Media.EXTERNAL_CONTENT_URI : Landroid/net/Uri;
    //   162: aload #5
    //   164: invokevirtual insert : (Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;
    //   167: astore_1
    //   168: goto -> 91
    //   171: aload #5
    //   173: astore_1
    //   174: aload_3
    //   175: ifnull -> 257
    //   178: aload #5
    //   180: astore_1
    //   181: aload_3
    //   182: invokeinterface close : ()V
    //   187: goto -> 257
    //   190: astore_3
    //   191: ldc 'exception'
    //   193: ldc 'Exception'
    //   195: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   198: goto -> 257
    //   201: astore_0
    //   202: goto -> 290
    //   205: astore_1
    //   206: aconst_null
    //   207: astore_3
    //   208: aload_3
    //   209: astore #4
    //   211: ldc 'exception'
    //   213: ldc 'Exception'
    //   215: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   218: aload #7
    //   220: astore_1
    //   221: aload_3
    //   222: ifnull -> 257
    //   225: aload #6
    //   227: astore_1
    //   228: goto -> 181
    //   231: astore_1
    //   232: aconst_null
    //   233: astore_3
    //   234: aload_3
    //   235: astore #4
    //   237: ldc 'exception'
    //   239: ldc 'NullPointerException'
    //   241: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   244: aload #7
    //   246: astore_1
    //   247: aload_3
    //   248: ifnull -> 257
    //   251: aload #6
    //   253: astore_1
    //   254: goto -> 181
    //   257: new android/graphics/BitmapFactory$Options
    //   260: dup
    //   261: invokespecial <init> : ()V
    //   264: astore_3
    //   265: aload_3
    //   266: iconst_1
    //   267: putfield inJustDecodeBounds : Z
    //   270: aload_0
    //   271: aload_1
    //   272: aload_3
    //   273: invokestatic getBitmapFromUri : (Landroid/content/Context;Landroid/net/Uri;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
    //   276: pop
    //   277: aload_0
    //   278: aload_3
    //   279: invokestatic dealBitmapFactoryOption : (Landroid/content/Context;Landroid/graphics/BitmapFactory$Options;)V
    //   282: aload_0
    //   283: aload_1
    //   284: aload_3
    //   285: invokestatic getBitmapFromUri : (Landroid/content/Context;Landroid/net/Uri;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
    //   288: areturn
    //   289: astore_0
    //   290: aload #4
    //   292: ifnull -> 313
    //   295: aload #4
    //   297: invokeinterface close : ()V
    //   302: goto -> 313
    //   305: astore_1
    //   306: ldc 'exception'
    //   308: ldc 'Exception'
    //   310: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   313: aload_0
    //   314: athrow
    //   315: astore_1
    //   316: goto -> 234
    //   319: astore_1
    //   320: goto -> 208
    // Exception table:
    //   from	to	target	type
    //   12	43	231	java/lang/NullPointerException
    //   12	43	205	java/lang/Exception
    //   12	43	201	finally
    //   50	59	315	java/lang/NullPointerException
    //   50	59	319	java/lang/Exception
    //   50	59	289	finally
    //   62	77	315	java/lang/NullPointerException
    //   62	77	319	java/lang/Exception
    //   62	77	289	finally
    //   80	91	315	java/lang/NullPointerException
    //   80	91	319	java/lang/Exception
    //   80	91	289	finally
    //   100	105	315	java/lang/NullPointerException
    //   100	105	319	java/lang/Exception
    //   100	105	289	finally
    //   108	114	315	java/lang/NullPointerException
    //   108	114	319	java/lang/Exception
    //   108	114	289	finally
    //   117	125	315	java/lang/NullPointerException
    //   117	125	319	java/lang/Exception
    //   117	125	289	finally
    //   128	133	315	java/lang/NullPointerException
    //   128	133	319	java/lang/Exception
    //   128	133	289	finally
    //   136	141	315	java/lang/NullPointerException
    //   136	141	319	java/lang/Exception
    //   136	141	289	finally
    //   144	152	315	java/lang/NullPointerException
    //   144	152	319	java/lang/Exception
    //   144	152	289	finally
    //   155	168	315	java/lang/NullPointerException
    //   155	168	319	java/lang/Exception
    //   155	168	289	finally
    //   181	187	190	java/lang/Exception
    //   211	218	289	finally
    //   237	244	289	finally
    //   295	302	305	java/lang/Exception
  }
  
  private static void dealBitmapFactoryOption(Context paramContext, BitmapFactory.Options paramOptions) {
    // Byte code:
    //   0: aload_1
    //   1: getfield outWidth : I
    //   4: istore #6
    //   6: aload_1
    //   7: getfield outHeight : I
    //   10: istore #5
    //   12: iload #6
    //   14: istore #4
    //   16: iload #6
    //   18: iload #5
    //   20: if_icmple -> 27
    //   23: iload #5
    //   25: istore #4
    //   27: getstatic android/os/Build$VERSION.SDK_INT : I
    //   30: bipush #23
    //   32: if_icmplt -> 118
    //   35: aload_0
    //   36: ldc 'activity'
    //   38: invokevirtual getSystemService : (Ljava/lang/String;)Ljava/lang/Object;
    //   41: checkcast android/app/ActivityManager
    //   44: astore_0
    //   45: new android/app/ActivityManager$MemoryInfo
    //   48: astore #9
    //   50: aload #9
    //   52: invokespecial <init> : ()V
    //   55: aload_0
    //   56: aload #9
    //   58: invokevirtual getMemoryInfo : (Landroid/app/ActivityManager$MemoryInfo;)V
    //   61: ldc2_w 1024.0
    //   64: ldc2_w 3.0
    //   67: invokestatic pow : (DD)D
    //   70: dstore_2
    //   71: aload #9
    //   73: getfield totalMem : J
    //   76: lstore #7
    //   78: lload #7
    //   80: l2d
    //   81: dload_2
    //   82: ddiv
    //   83: ldc2_w 5.5
    //   86: dcmpg
    //   87: ifge -> 93
    //   90: goto -> 118
    //   93: iconst_0
    //   94: istore #5
    //   96: goto -> 121
    //   99: astore_0
    //   100: ldc 'exception'
    //   102: ldc 'Exception'
    //   104: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   107: goto -> 118
    //   110: astore_0
    //   111: ldc 'exception'
    //   113: ldc 'NullPointerException'
    //   115: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   118: iconst_1
    //   119: istore #5
    //   121: iload #5
    //   123: ifeq -> 134
    //   126: sipush #1200
    //   129: istore #5
    //   131: goto -> 139
    //   134: sipush #3000
    //   137: istore #5
    //   139: iload #4
    //   141: iload #5
    //   143: if_icmple -> 161
    //   146: iload #4
    //   148: i2f
    //   149: iload #5
    //   151: i2f
    //   152: fdiv
    //   153: invokestatic round : (F)I
    //   156: istore #4
    //   158: goto -> 164
    //   161: iconst_1
    //   162: istore #4
    //   164: aload_1
    //   165: iload #4
    //   167: putfield inSampleSize : I
    //   170: aload_1
    //   171: iconst_0
    //   172: putfield inJustDecodeBounds : Z
    //   175: aload_1
    //   176: getstatic android/graphics/Bitmap$Config.ARGB_8888 : Landroid/graphics/Bitmap$Config;
    //   179: putfield inPreferredConfig : Landroid/graphics/Bitmap$Config;
    //   182: aload_1
    //   183: iconst_1
    //   184: putfield inPurgeable : Z
    //   187: aload_1
    //   188: iconst_1
    //   189: putfield inInputShareable : Z
    //   192: return
    // Exception table:
    //   from	to	target	type
    //   35	78	110	java/lang/NullPointerException
    //   35	78	99	java/lang/Exception
  }
  
  public static HmsScan[] decodeWithBitmap(Context paramContext, Bitmap paramBitmap, HmsScanAnalyzerOptions paramHmsScanAnalyzerOptions) {
    StringBuilder stringBuilder;
    if (paramBitmap == null || paramBitmap.getWidth() * paramBitmap.getHeight() > 52428800) {
      if (paramBitmap != null) {
        stringBuilder = new StringBuilder();
        stringBuilder.append("input image is too large:");
        stringBuilder.append(paramBitmap.getWidth());
        a.c("ScanUtil", stringBuilder.toString());
      } 
      return new HmsScan[0];
    } 
    return e.a((Context)stringBuilder, paramBitmap, paramHmsScanAnalyzerOptions);
  }
  
  public static HmsScan[] detectForHmsDector(Context paramContext, MLFrame paramMLFrame, HmsScanAnalyzerOptions paramHmsScanAnalyzerOptions) {
    return b.a(paramContext, paramMLFrame, paramHmsScanAnalyzerOptions);
  }
  
  private static Bitmap getBitmapFromUri(Context paramContext, Uri paramUri, BitmapFactory.Options paramOptions) {
    if (paramUri == null)
      return null; 
    try {
      ParcelFileDescriptor parcelFileDescriptor = paramContext.getContentResolver().openFileDescriptor(paramUri, "r");
      Bitmap bitmap = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor(), null, paramOptions);
      parcelFileDescriptor.close();
      return bitmap;
    } catch (FileNotFoundException fileNotFoundException) {
      a.d("exception", "FileNotFoundException");
    } catch (IOException iOException) {
      a.d("exception", "IOException");
    } catch (Exception exception) {
      a.d("exception", "Exception");
    } 
    return null;
  }
  
  public static boolean isScanAvailable(Context paramContext) {
    return true;
  }
  
  public static boolean selfPermissionGranted(Context paramContext, int paramInt, String paramString) {
    int i = Build.VERSION.SDK_INT;
    boolean bool2 = true;
    boolean bool1 = bool2;
    if (i >= 23) {
      if (paramInt >= 23) {
        if (paramContext.checkSelfPermission(paramString) == 0)
          return bool2; 
      } else if (b.a(paramContext, paramString) == 0) {
        return bool2;
      } 
      bool1 = false;
    } 
    return bool1;
  }
  
  public static int startScan(Activity paramActivity, int paramInt, HmsScanAnalyzerOptions paramHmsScanAnalyzerOptions) {
    byte b;
    try {
      b = (paramActivity.getPackageManager().getPackageInfo(paramActivity.getPackageName(), 0)).applicationInfo.targetSdkVersion;
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {
      a.d("exception", "NameNotFoundException");
      b = 28;
    } 
    if (!selfPermissionGranted((Context)paramActivity, b, "android.permission.CAMERA"))
      return 1; 
    if (selfPermissionGranted((Context)paramActivity, b, "android.permission.READ_EXTERNAL_STORAGE")) {
      Intent intent = new Intent((Context)paramActivity, ScanKitActivity.class);
      if (paramHmsScanAnalyzerOptions != null)
        intent.putExtra("ScanFormatValue", paramHmsScanAnalyzerOptions.mode); 
      paramActivity.startActivityForResult(intent, paramInt);
      return 0;
    } 
    return 2;
  }
  
  public static int startScanFromFragment(Fragment paramFragment, int paramInt, HmsScanAnalyzerOptions paramHmsScanAnalyzerOptions) {
    byte b;
    try {
      b = (paramFragment.getActivity().getPackageManager().getPackageInfo(paramFragment.getActivity().getPackageName(), 0)).applicationInfo.targetSdkVersion;
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {
      a.d("exception", "NameNotFoundException");
      b = 28;
    } 
    if (!selfPermissionGranted((Context)paramFragment.getActivity(), b, "android.permission.CAMERA"))
      return 1; 
    if (selfPermissionGranted((Context)paramFragment.getActivity(), b, "android.permission.READ_EXTERNAL_STORAGE")) {
      Intent intent = new Intent((Context)paramFragment.getActivity(), ScanKitActivity.class);
      if (paramHmsScanAnalyzerOptions != null)
        intent.putExtra("ScanFormatValue", paramHmsScanAnalyzerOptions.mode); 
      paramFragment.startActivityForResult(intent, paramInt);
      return 0;
    } 
    return 2;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\ScanUtil.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */