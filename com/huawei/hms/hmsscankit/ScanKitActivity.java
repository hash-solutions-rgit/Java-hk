package com.huawei.hms.hmsscankit;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.huawei.hms.ml.scan.HmsScan;

public class ScanKitActivity extends Activity {
  private static final String TAG = "ScanKitActivity";
  
  private ImageView backBtn;
  
  private RemoteView remoteView;
  
  protected int getStatusBarHeight() {
    if (getResources() != null) {
      int i = getResources().getIdentifier("status_bar_height", "dimen", "android");
      if (i > 0)
        return getResources().getDimensionPixelSize(i); 
    } 
    return 0;
  }
  
  protected void onActivityResult(int paramInt1, int paramInt2, Intent paramIntent) {
    super.onActivityResult(paramInt1, paramInt2, paramIntent);
    this.remoteView.onActivityResult(paramInt1, paramInt2, paramIntent);
  }
  
  protected void onCreate(Bundle paramBundle) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: invokespecial onCreate : (Landroid/os/Bundle;)V
    //   5: aload_0
    //   6: iconst_1
    //   7: invokevirtual requestWindowFeature : (I)Z
    //   10: pop
    //   11: aload_0
    //   12: getstatic com/huawei/hms/scankit/R$layout.scankit_layout : I
    //   15: invokevirtual setContentView : (I)V
    //   18: aload_0
    //   19: invokevirtual getIntent : ()Landroid/content/Intent;
    //   22: ifnull -> 47
    //   25: aload_0
    //   26: invokevirtual getIntent : ()Landroid/content/Intent;
    //   29: ldc 'ScanFormatValue'
    //   31: iconst_0
    //   32: invokevirtual getIntExtra : (Ljava/lang/String;I)I
    //   35: istore_2
    //   36: goto -> 49
    //   39: astore_3
    //   40: ldc 'ScanKitActivity'
    //   42: ldc 'getIntExtra can not get'
    //   44: invokestatic b : (Ljava/lang/String;Ljava/lang/String;)V
    //   47: iconst_0
    //   48: istore_2
    //   49: new com/huawei/hms/hmsscankit/RemoteView
    //   52: dup
    //   53: aload_0
    //   54: iconst_0
    //   55: iload_2
    //   56: aconst_null
    //   57: invokespecial <init> : (Landroid/app/Activity;ZILandroid/graphics/Rect;)V
    //   60: astore_3
    //   61: aload_0
    //   62: aload_3
    //   63: putfield remoteView : Lcom/huawei/hms/hmsscankit/RemoteView;
    //   66: aload_3
    //   67: new com/huawei/hms/hmsscankit/ScanKitActivity$1
    //   70: dup
    //   71: aload_0
    //   72: invokespecial <init> : (Lcom/huawei/hms/hmsscankit/ScanKitActivity;)V
    //   75: invokevirtual setOnResultCallback : (Lcom/huawei/hms/hmsscankit/OnResultCallback;)V
    //   78: aload_0
    //   79: getfield remoteView : Lcom/huawei/hms/hmsscankit/RemoteView;
    //   82: aload_1
    //   83: invokevirtual onCreate : (Landroid/os/Bundle;)V
    //   86: aload_0
    //   87: getstatic com/huawei/hms/scankit/R$id.ll_top : I
    //   90: invokevirtual findViewById : (I)Landroid/view/View;
    //   93: checkcast android/view/ViewGroup
    //   96: aload_0
    //   97: getfield remoteView : Lcom/huawei/hms/hmsscankit/RemoteView;
    //   100: invokevirtual addView : (Landroid/view/View;)V
    //   103: aload_0
    //   104: aload_0
    //   105: getstatic com/huawei/hms/scankit/R$id.a_back_img_out : I
    //   108: invokevirtual findViewById : (I)Landroid/view/View;
    //   111: checkcast android/widget/ImageView
    //   114: putfield backBtn : Landroid/widget/ImageView;
    //   117: getstatic android/os/Build$VERSION.SDK_INT : I
    //   120: bipush #19
    //   122: if_icmplt -> 200
    //   125: aload_0
    //   126: invokevirtual getWindow : ()Landroid/view/Window;
    //   129: astore_1
    //   130: aload_1
    //   131: ifnull -> 200
    //   134: aload_1
    //   135: ldc 201326592
    //   137: invokevirtual addFlags : (I)V
    //   140: aload_0
    //   141: getfield backBtn : Landroid/widget/ImageView;
    //   144: invokevirtual getLayoutParams : ()Landroid/view/ViewGroup$LayoutParams;
    //   147: instanceof android/widget/FrameLayout$LayoutParams
    //   150: ifeq -> 200
    //   153: new android/widget/FrameLayout$LayoutParams
    //   156: dup
    //   157: aload_0
    //   158: getfield backBtn : Landroid/widget/ImageView;
    //   161: invokevirtual getLayoutParams : ()Landroid/view/ViewGroup$LayoutParams;
    //   164: getfield width : I
    //   167: aload_0
    //   168: getfield backBtn : Landroid/widget/ImageView;
    //   171: invokevirtual getLayoutParams : ()Landroid/view/ViewGroup$LayoutParams;
    //   174: getfield height : I
    //   177: invokespecial <init> : (II)V
    //   180: astore_1
    //   181: aload_1
    //   182: iconst_0
    //   183: aload_0
    //   184: invokevirtual getStatusBarHeight : ()I
    //   187: iconst_0
    //   188: iconst_0
    //   189: invokevirtual setMargins : (IIII)V
    //   192: aload_0
    //   193: getfield backBtn : Landroid/widget/ImageView;
    //   196: aload_1
    //   197: invokevirtual setLayoutParams : (Landroid/view/ViewGroup$LayoutParams;)V
    //   200: aload_0
    //   201: getfield backBtn : Landroid/widget/ImageView;
    //   204: new com/huawei/hms/hmsscankit/ScanKitActivity$2
    //   207: dup
    //   208: aload_0
    //   209: invokespecial <init> : (Lcom/huawei/hms/hmsscankit/ScanKitActivity;)V
    //   212: invokevirtual setOnClickListener : (Landroid/view/View$OnClickListener;)V
    //   215: ldc 'ScanKitActivity'
    //   217: ldc 'ScankitActivity on create'
    //   219: invokestatic i : (Ljava/lang/String;Ljava/lang/String;)I
    //   222: pop
    //   223: return
    // Exception table:
    //   from	to	target	type
    //   18	36	39	java/lang/NullPointerException
  }
  
  protected void onDestroy() {
    super.onDestroy();
    this.remoteView.onDestroy();
  }
  
  protected void onPause() {
    super.onPause();
    this.remoteView.onPause();
  }
  
  public void onRequestPermissionsResult(int paramInt, String[] paramArrayOfString, int[] paramArrayOfint) {
    this.remoteView.onRequestPermissionsResult(paramInt, paramArrayOfString, paramArrayOfint, this);
    super.onRequestPermissionsResult(paramInt, paramArrayOfString, paramArrayOfint);
  }
  
  protected void onResume() {
    super.onResume();
    this.remoteView.onResume();
  }
  
  protected void onStart() {
    super.onStart();
    this.remoteView.onStart();
  }
  
  protected void onStop() {
    super.onStop();
    this.remoteView.onStop();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\ScanKitActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */