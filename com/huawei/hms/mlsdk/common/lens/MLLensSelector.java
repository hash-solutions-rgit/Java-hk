package com.huawei.hms.mlsdk.common.lens;

import android.content.Context;
import android.hardware.Camera;
import android.view.WindowManager;
import com.huawei.hms.common.size.Size;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MLLensSelector implements LensSelector {
  private Context context;
  
  private LensRequest request;
  
  private void initLensFlashMode(Camera.Parameters paramParameters) {
    String str = this.request.getFlashMode();
    List list2 = paramParameters.getSupportedFlashModes();
    List list1 = list2;
    if (list2 == null)
      list1 = new ArrayList(); 
    if (str != null && list1.contains(str))
      paramParameters.setFlashMode(str); 
  }
  
  private void initLensFocusMode(Camera.Parameters paramParameters) {
    String str = this.request.getFocusMode();
    List list2 = paramParameters.getSupportedFocusModes();
    List list1 = list2;
    if (list2 == null)
      list1 = new ArrayList(); 
    if (str != null && list1.contains(str))
      paramParameters.setFocusMode(str); 
  }
  
  private void initLensFpsRange(Camera.Parameters paramParameters) {
    int j = this.request.getFps();
    Iterator<int[]> iterator = paramParameters.getSupportedPreviewFpsRange().iterator();
    int[] arrayOfInt = null;
    int i = Integer.MAX_VALUE;
    while (iterator.hasNext() && i > 0) {
      int[] arrayOfInt1 = iterator.next();
      int k = j * 1000;
      k = Math.abs(k - arrayOfInt1[0]) + Math.abs(k - arrayOfInt1[1]);
      if (k < i) {
        arrayOfInt = arrayOfInt1;
        i = k;
      } 
    } 
    if (arrayOfInt != null)
      paramParameters.setPreviewFpsRange(arrayOfInt[0], arrayOfInt[1]); 
  }
  
  private int initLensOrientation(int paramInt, Camera paramCamera, Camera.Parameters paramParameters) {
    Context context = this.context;
    if (context != null) {
      int i = ((WindowManager)context.getSystemService("window")).getDefaultDisplay().getRotation() * 90;
      Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
      Camera.getCameraInfo(paramInt, cameraInfo);
      if (1 == cameraInfo.facing) {
        i = (cameraInfo.orientation + i) % 360;
        paramInt = (360 - i) % 360;
      } else {
        i = (cameraInfo.orientation - i + 360) % 360;
        paramInt = i;
      } 
      paramCamera.setDisplayOrientation(paramInt);
      paramParameters.setRotation(i);
      return i / 90;
    } 
    throw new IllegalArgumentException("context can not be null");
  }
  
  private void initLensSize(Camera.Parameters paramParameters) {
    Camera.Size size3;
    Size size = this.request.getDisplaySize();
    List list2 = paramParameters.getSupportedPreviewSizes();
    List list1 = paramParameters.getSupportedPictureSizes();
    Iterator<Camera.Size> iterator = list2.iterator();
    Camera.Size size2 = null;
    int i = Integer.MAX_VALUE;
    Camera.Size size1 = null;
    label30: while (iterator.hasNext()) {
      Camera.Size size5 = iterator.next();
      float f = size5.width * 1.0F / size5.height;
      Iterator<Camera.Size> iterator1 = list1.iterator();
      Camera.Size size4 = size1;
      int j = i;
      size3 = size2;
      while (true) {
        size2 = size3;
        i = j;
        size1 = size4;
        if (iterator1.hasNext()) {
          size1 = iterator1.next();
          if (Math.abs(f - size1.width * 1.0F / size1.height) < 0.01F) {
            i = Math.abs(size5.width - size.getWidth()) + Math.abs(size5.height - size.getHeight());
            if (i < j) {
              j = i;
              size3 = size5;
              size4 = size1;
            } 
          } 
          continue;
        } 
        continue label30;
      } 
    } 
    if (size2 != null) {
      paramParameters.setPreviewSize(size2.width, size2.height);
      size3 = size1;
    } else {
      Iterator<Camera.Size> iterator1 = list2.iterator();
      int j = Integer.MAX_VALUE;
      while (iterator1.hasNext()) {
        Camera.Size size4 = iterator1.next();
        i = Math.abs(size4.width - size.getWidth()) + Math.abs(size4.height - size.getHeight());
        if (i < j) {
          size2 = size4;
          j = i;
          size1 = null;
        } 
      } 
      size3 = size1;
      if (size2 != null) {
        paramParameters.setPreviewSize(size2.width, size2.height);
        size3 = size1;
      } 
    } 
    if (size3 != null)
      paramParameters.setPictureSize(size3.width, size3.height); 
  }
  
  public LensResponse selectLens(Context paramContext, LensRequest paramLensRequest) {
    if (paramContext != null) {
      this.context = paramContext;
      this.request = paramLensRequest;
      int i = Camera.getNumberOfCameras();
      byte b = 0;
      while (true) {
        if (b < i) {
          Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
          Camera.getCameraInfo(b, cameraInfo);
          if (cameraInfo.facing == paramLensRequest.getLensType()) {
            Camera camera = Camera.open(b);
            break;
          } 
          b++;
          continue;
        } 
        b = -1;
        paramContext = null;
        break;
      } 
      if (b == -1)
        return null; 
      Camera.Parameters parameters = paramContext.getParameters();
      initLensSize(parameters);
      initLensFpsRange(parameters);
      i = initLensOrientation(b, (Camera)paramContext, parameters);
      initLensFocusMode(parameters);
      initLensFlashMode(parameters);
      parameters.setZoom(0);
      parameters.setPreviewFormat(17);
      paramContext.setParameters(parameters);
      LensResponse lensResponse = new LensResponse();
      lensResponse.setLensId(b);
      lensResponse.setLens((Camera)paramContext);
      lensResponse.setQuadrant(i);
      return lensResponse;
    } 
    throw new IllegalArgumentException("context can not be null");
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\lens\MLLensSelector.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */