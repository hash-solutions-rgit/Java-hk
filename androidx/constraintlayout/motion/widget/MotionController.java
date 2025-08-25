package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.motion.utils.VelocityMatrix;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class MotionController {
  private static final boolean DEBUG = false;
  
  public static final int DRAW_PATH_AS_CONFIGURED = 4;
  
  public static final int DRAW_PATH_BASIC = 1;
  
  public static final int DRAW_PATH_CARTESIAN = 3;
  
  public static final int DRAW_PATH_NONE = 0;
  
  public static final int DRAW_PATH_RECTANGLE = 5;
  
  public static final int DRAW_PATH_RELATIVE = 2;
  
  public static final int DRAW_PATH_SCREEN = 6;
  
  private static final boolean FAVOR_FIXED_SIZE_VIEWS = false;
  
  public static final int HORIZONTAL_PATH_X = 2;
  
  public static final int HORIZONTAL_PATH_Y = 3;
  
  public static final int PATH_PERCENT = 0;
  
  public static final int PATH_PERPENDICULAR = 1;
  
  private static final String TAG = "MotionController";
  
  public static final int VERTICAL_PATH_X = 4;
  
  public static final int VERTICAL_PATH_Y = 5;
  
  private int MAX_DIMENSION = 4;
  
  String[] attributeTable;
  
  private CurveFit mArcSpline;
  
  private int[] mAttributeInterpCount;
  
  private String[] mAttributeNames;
  
  private HashMap<String, SplineSet> mAttributesMap;
  
  String mConstraintTag;
  
  private int mCurveFitType = -1;
  
  private HashMap<String, KeyCycleOscillator> mCycleMap;
  
  private MotionPaths mEndMotionPath = new MotionPaths();
  
  private MotionConstrainedPoint mEndPoint = new MotionConstrainedPoint();
  
  int mId;
  
  private double[] mInterpolateData;
  
  private int[] mInterpolateVariables;
  
  private double[] mInterpolateVelocity;
  
  private ArrayList<Key> mKeyList = new ArrayList<Key>();
  
  private KeyTrigger[] mKeyTriggers;
  
  private ArrayList<MotionPaths> mMotionPaths = new ArrayList<MotionPaths>();
  
  float mMotionStagger = Float.NaN;
  
  private int mPathMotionArc = Key.UNSET;
  
  private CurveFit[] mSpline;
  
  float mStaggerOffset = 0.0F;
  
  float mStaggerScale = 1.0F;
  
  private MotionPaths mStartMotionPath = new MotionPaths();
  
  private MotionConstrainedPoint mStartPoint = new MotionConstrainedPoint();
  
  private HashMap<String, TimeCycleSplineSet> mTimeCycleAttributesMap;
  
  private float[] mValuesBuff = new float[4];
  
  private float[] mVelocity = new float[1];
  
  View mView;
  
  MotionController(View paramView) {
    setView(paramView);
  }
  
  private float getAdjustedPosition(float paramFloat, float[] paramArrayOffloat) {
    float f1;
    float f3 = 0.0F;
    float f4 = 1.0F;
    if (paramArrayOffloat != null) {
      paramArrayOffloat[0] = 1.0F;
      f1 = paramFloat;
    } else {
      float f = this.mStaggerScale;
      f1 = paramFloat;
      if (f != 1.0D) {
        float f6 = this.mStaggerOffset;
        float f5 = paramFloat;
        if (paramFloat < f6)
          f5 = 0.0F; 
        f1 = f5;
        if (f5 > f6) {
          f1 = f5;
          if (f5 < 1.0D)
            f1 = (f5 - f6) * f; 
        } 
      } 
    } 
    Easing easing = this.mStartMotionPath.mKeyFrameEasing;
    paramFloat = Float.NaN;
    Iterator<MotionPaths> iterator = this.mMotionPaths.iterator();
    float f2 = f3;
    while (iterator.hasNext()) {
      MotionPaths motionPaths = iterator.next();
      if (motionPaths.mKeyFrameEasing != null) {
        if (motionPaths.time < f1) {
          easing = motionPaths.mKeyFrameEasing;
          f2 = motionPaths.time;
          continue;
        } 
        if (Float.isNaN(paramFloat))
          paramFloat = motionPaths.time; 
      } 
    } 
    f3 = f1;
    if (easing != null) {
      if (Float.isNaN(paramFloat))
        paramFloat = f4; 
      paramFloat -= f2;
      double d = ((f1 - f2) / paramFloat);
      paramFloat = (float)easing.get(d) * paramFloat + f2;
      f3 = paramFloat;
      if (paramArrayOffloat != null) {
        paramArrayOffloat[0] = (float)easing.getDiff(d);
        f3 = paramFloat;
      } 
    } 
    return f3;
  }
  
  private float getPreCycleDistance() {
    float[] arrayOfFloat = new float[2];
    float f2 = 1.0F / 99;
    double d1 = 0.0D;
    double d2 = 0.0D;
    byte b = 0;
    float f1;
    for (f1 = 0.0F; b < 100; f1 = f3) {
      float f5 = b * f2;
      double d = f5;
      Easing easing = this.mStartMotionPath.mKeyFrameEasing;
      float f3 = Float.NaN;
      Iterator<MotionPaths> iterator = this.mMotionPaths.iterator();
      float f4 = 0.0F;
      while (iterator.hasNext()) {
        MotionPaths motionPaths = iterator.next();
        if (motionPaths.mKeyFrameEasing != null) {
          if (motionPaths.time < f5) {
            easing = motionPaths.mKeyFrameEasing;
            f4 = motionPaths.time;
            continue;
          } 
          if (Float.isNaN(f3))
            f3 = motionPaths.time; 
        } 
      } 
      if (easing != null) {
        float f = f3;
        if (Float.isNaN(f3))
          f = 1.0F; 
        f3 = f - f4;
        d = ((float)easing.get(((f5 - f4) / f3)) * f3 + f4);
      } 
      this.mSpline[0].getPos(d, this.mInterpolateData);
      this.mStartMotionPath.getCenter(this.mInterpolateVariables, this.mInterpolateData, arrayOfFloat, 0);
      f3 = f1;
      if (b > 0)
        f3 = (float)(f1 + Math.hypot(d2 - arrayOfFloat[1], d1 - arrayOfFloat[0])); 
      d1 = arrayOfFloat[0];
      d2 = arrayOfFloat[1];
      b++;
    } 
    return f1;
  }
  
  private void insertKey(MotionPaths paramMotionPaths) {
    int i = Collections.binarySearch((List)this.mMotionPaths, paramMotionPaths);
    if (i == 0) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(" KeyPath positon \"");
      stringBuilder.append(paramMotionPaths.position);
      stringBuilder.append("\" outside of range");
      Log.e("MotionController", stringBuilder.toString());
    } 
    this.mMotionPaths.add(-i - 1, paramMotionPaths);
  }
  
  private void readView(MotionPaths paramMotionPaths) {
    paramMotionPaths.setBounds((int)this.mView.getX(), (int)this.mView.getY(), this.mView.getWidth(), this.mView.getHeight());
  }
  
  void addKey(Key paramKey) {
    this.mKeyList.add(paramKey);
  }
  
  void addKeys(ArrayList<Key> paramArrayList) {
    this.mKeyList.addAll(paramArrayList);
  }
  
  void buildBounds(float[] paramArrayOffloat, int paramInt) {
    float f = 1.0F / (paramInt - 1);
    HashMap<String, SplineSet> hashMap1 = this.mAttributesMap;
    if (hashMap1 != null)
      SplineSet splineSet = hashMap1.get("translationX"); 
    hashMap1 = this.mAttributesMap;
    if (hashMap1 != null)
      SplineSet splineSet = hashMap1.get("translationY"); 
    HashMap<String, KeyCycleOscillator> hashMap = this.mCycleMap;
    if (hashMap != null)
      KeyCycleOscillator keyCycleOscillator = hashMap.get("translationX"); 
    hashMap = this.mCycleMap;
    if (hashMap != null)
      KeyCycleOscillator keyCycleOscillator = hashMap.get("translationY"); 
    for (byte b = 0; b < paramInt; b++) {
      float f3 = b * f;
      float f5 = this.mStaggerScale;
      float f4 = 0.0F;
      float f1 = f3;
      if (f5 != 1.0F) {
        float f7 = this.mStaggerOffset;
        float f6 = f3;
        if (f3 < f7)
          f6 = 0.0F; 
        f1 = f6;
        if (f6 > f7) {
          f1 = f6;
          if (f6 < 1.0D)
            f1 = (f6 - f7) * f5; 
        } 
      } 
      double d = f1;
      Easing easing = this.mStartMotionPath.mKeyFrameEasing;
      float f2 = Float.NaN;
      Iterator<MotionPaths> iterator = this.mMotionPaths.iterator();
      f3 = f4;
      while (iterator.hasNext()) {
        MotionPaths motionPaths = iterator.next();
        if (motionPaths.mKeyFrameEasing != null) {
          if (motionPaths.time < f1) {
            easing = motionPaths.mKeyFrameEasing;
            f3 = motionPaths.time;
            continue;
          } 
          if (Float.isNaN(f2))
            f2 = motionPaths.time; 
        } 
      } 
      if (easing != null) {
        f4 = f2;
        if (Float.isNaN(f2))
          f4 = 1.0F; 
        f2 = f4 - f3;
        d = ((float)easing.get(((f1 - f3) / f2)) * f2 + f3);
      } 
      this.mSpline[0].getPos(d, this.mInterpolateData);
      CurveFit curveFit = this.mArcSpline;
      if (curveFit != null) {
        double[] arrayOfDouble = this.mInterpolateData;
        if (arrayOfDouble.length > 0)
          curveFit.getPos(d, arrayOfDouble); 
      } 
      this.mStartMotionPath.getBounds(this.mInterpolateVariables, this.mInterpolateData, paramArrayOffloat, b * 2);
    } 
  }
  
  int buildKeyBounds(float[] paramArrayOffloat, int[] paramArrayOfint) {
    if (paramArrayOffloat != null) {
      double[] arrayOfDouble = this.mSpline[0].getTimePoints();
      if (paramArrayOfint != null) {
        Iterator<MotionPaths> iterator = this.mMotionPaths.iterator();
        for (byte b = 0; iterator.hasNext(); b++)
          paramArrayOfint[b] = ((MotionPaths)iterator.next()).mMode; 
      } 
      byte b1 = 0;
      byte b2 = 0;
      while (b1 < arrayOfDouble.length) {
        this.mSpline[0].getPos(arrayOfDouble[b1], this.mInterpolateData);
        this.mStartMotionPath.getBounds(this.mInterpolateVariables, this.mInterpolateData, paramArrayOffloat, b2);
        b2 += true;
        b1++;
      } 
      return b2 / 2;
    } 
    return 0;
  }
  
  int buildKeyFrames(float[] paramArrayOffloat, int[] paramArrayOfint) {
    if (paramArrayOffloat != null) {
      double[] arrayOfDouble = this.mSpline[0].getTimePoints();
      if (paramArrayOfint != null) {
        Iterator<MotionPaths> iterator = this.mMotionPaths.iterator();
        for (byte b = 0; iterator.hasNext(); b++)
          paramArrayOfint[b] = ((MotionPaths)iterator.next()).mMode; 
      } 
      byte b1 = 0;
      byte b2 = 0;
      while (b1 < arrayOfDouble.length) {
        this.mSpline[0].getPos(arrayOfDouble[b1], this.mInterpolateData);
        this.mStartMotionPath.getCenter(this.mInterpolateVariables, this.mInterpolateData, paramArrayOffloat, b2);
        b2 += true;
        b1++;
      } 
      return b2 / 2;
    } 
    return 0;
  }
  
  void buildPath(float[] paramArrayOffloat, int paramInt) {
    SplineSet splineSet1;
    SplineSet splineSet2;
    KeyCycleOscillator keyCycleOscillator1;
    float f = 1.0F / (paramInt - 1);
    HashMap<String, SplineSet> hashMap1 = this.mAttributesMap;
    KeyCycleOscillator keyCycleOscillator2 = null;
    if (hashMap1 == null) {
      hashMap1 = null;
    } else {
      splineSet1 = hashMap1.get("translationX");
    } 
    HashMap<String, SplineSet> hashMap2 = this.mAttributesMap;
    if (hashMap2 == null) {
      hashMap2 = null;
    } else {
      splineSet2 = hashMap2.get("translationY");
    } 
    HashMap<String, KeyCycleOscillator> hashMap3 = this.mCycleMap;
    if (hashMap3 == null) {
      hashMap3 = null;
    } else {
      keyCycleOscillator1 = hashMap3.get("translationX");
    } 
    HashMap<String, KeyCycleOscillator> hashMap4 = this.mCycleMap;
    if (hashMap4 != null)
      keyCycleOscillator2 = hashMap4.get("translationY"); 
    for (byte b = 0; b < paramInt; b++) {
      float f3 = b * f;
      float f4 = this.mStaggerScale;
      float f1 = f3;
      if (f4 != 1.0F) {
        float f6 = this.mStaggerOffset;
        float f5 = f3;
        if (f3 < f6)
          f5 = 0.0F; 
        f1 = f5;
        if (f5 > f6) {
          f1 = f5;
          if (f5 < 1.0D)
            f1 = (f5 - f6) * f4; 
        } 
      } 
      double d = f1;
      Easing easing = this.mStartMotionPath.mKeyFrameEasing;
      float f2 = Float.NaN;
      Iterator<MotionPaths> iterator = this.mMotionPaths.iterator();
      for (f3 = 0.0F; iterator.hasNext(); f3 = f4) {
        MotionPaths motionPaths1 = iterator.next();
        Easing easing1 = easing;
        float f5 = f2;
        f4 = f3;
        if (motionPaths1.mKeyFrameEasing != null)
          if (motionPaths1.time < f1) {
            easing1 = motionPaths1.mKeyFrameEasing;
            f4 = motionPaths1.time;
            f5 = f2;
          } else {
            easing1 = easing;
            f5 = f2;
            f4 = f3;
            if (Float.isNaN(f2)) {
              f5 = motionPaths1.time;
              f4 = f3;
              easing1 = easing;
            } 
          }  
        easing = easing1;
        f2 = f5;
      } 
      if (easing != null) {
        float f5 = f2;
        if (Float.isNaN(f2))
          f5 = 1.0F; 
        f2 = f5 - f3;
        d = ((float)easing.get(((f1 - f3) / f2)) * f2 + f3);
      } 
      this.mSpline[0].getPos(d, this.mInterpolateData);
      CurveFit curveFit = this.mArcSpline;
      if (curveFit != null) {
        double[] arrayOfDouble1 = this.mInterpolateData;
        if (arrayOfDouble1.length > 0)
          curveFit.getPos(d, arrayOfDouble1); 
      } 
      MotionPaths motionPaths = this.mStartMotionPath;
      int[] arrayOfInt = this.mInterpolateVariables;
      double[] arrayOfDouble = this.mInterpolateData;
      int i = b * 2;
      motionPaths.getCenter(arrayOfInt, arrayOfDouble, paramArrayOffloat, i);
      if (keyCycleOscillator1 != null) {
        paramArrayOffloat[i] = paramArrayOffloat[i] + keyCycleOscillator1.get(f1);
      } else if (splineSet1 != null) {
        paramArrayOffloat[i] = paramArrayOffloat[i] + splineSet1.get(f1);
      } 
      if (keyCycleOscillator2 != null) {
        paramArrayOffloat[++i] = paramArrayOffloat[i] + keyCycleOscillator2.get(f1);
      } else if (splineSet2 != null) {
        paramArrayOffloat[++i] = paramArrayOffloat[i] + splineSet2.get(f1);
      } 
    } 
  }
  
  void buildRect(float paramFloat, float[] paramArrayOffloat, int paramInt) {
    paramFloat = getAdjustedPosition(paramFloat, null);
    this.mSpline[0].getPos(paramFloat, this.mInterpolateData);
    this.mStartMotionPath.getRect(this.mInterpolateVariables, this.mInterpolateData, paramArrayOffloat, paramInt);
  }
  
  void buildRectangles(float[] paramArrayOffloat, int paramInt) {
    float f = 1.0F / (paramInt - 1);
    for (byte b = 0; b < paramInt; b++) {
      float f1 = getAdjustedPosition(b * f, null);
      this.mSpline[0].getPos(f1, this.mInterpolateData);
      this.mStartMotionPath.getRect(this.mInterpolateVariables, this.mInterpolateData, paramArrayOffloat, b * 8);
    } 
  }
  
  int getAttributeValues(String paramString, float[] paramArrayOffloat, int paramInt) {
    SplineSet splineSet = this.mAttributesMap.get(paramString);
    if (splineSet == null)
      return -1; 
    for (paramInt = 0; paramInt < paramArrayOffloat.length; paramInt++)
      paramArrayOffloat[paramInt] = splineSet.get((paramInt / (paramArrayOffloat.length - 1))); 
    return paramArrayOffloat.length;
  }
  
  void getDpDt(float paramFloat1, float paramFloat2, float paramFloat3, float[] paramArrayOffloat) {
    paramFloat1 = getAdjustedPosition(paramFloat1, this.mVelocity);
    CurveFit[] arrayOfCurveFit = this.mSpline;
    byte b = 0;
    if (arrayOfCurveFit != null) {
      CurveFit curveFit = arrayOfCurveFit[0];
      double d = paramFloat1;
      curveFit.getSlope(d, this.mInterpolateVelocity);
      this.mSpline[0].getPos(d, this.mInterpolateData);
      paramFloat1 = this.mVelocity[0];
      while (true) {
        double[] arrayOfDouble = this.mInterpolateVelocity;
        if (b < arrayOfDouble.length) {
          arrayOfDouble[b] = arrayOfDouble[b] * paramFloat1;
          b++;
          continue;
        } 
        curveFit = this.mArcSpline;
        if (curveFit != null) {
          arrayOfDouble = this.mInterpolateData;
          if (arrayOfDouble.length > 0) {
            curveFit.getPos(d, arrayOfDouble);
            this.mArcSpline.getSlope(d, this.mInterpolateVelocity);
            this.mStartMotionPath.setDpDt(paramFloat2, paramFloat3, paramArrayOffloat, this.mInterpolateVariables, this.mInterpolateVelocity, this.mInterpolateData);
          } 
          return;
        } 
        this.mStartMotionPath.setDpDt(paramFloat2, paramFloat3, paramArrayOffloat, this.mInterpolateVariables, arrayOfDouble, this.mInterpolateData);
        return;
      } 
    } 
    float f1 = this.mEndMotionPath.x - this.mStartMotionPath.x;
    float f2 = this.mEndMotionPath.y - this.mStartMotionPath.y;
    float f4 = this.mEndMotionPath.width;
    paramFloat1 = this.mStartMotionPath.width;
    float f3 = this.mEndMotionPath.height;
    float f5 = this.mStartMotionPath.height;
    paramArrayOffloat[0] = f1 * (1.0F - paramFloat2) + (f4 - paramFloat1 + f1) * paramFloat2;
    paramArrayOffloat[1] = f2 * (1.0F - paramFloat3) + (f3 - f5 + f2) * paramFloat3;
  }
  
  public int getDrawPath() {
    int i = this.mStartMotionPath.mDrawPath;
    Iterator<MotionPaths> iterator = this.mMotionPaths.iterator();
    while (iterator.hasNext())
      i = Math.max(i, ((MotionPaths)iterator.next()).mDrawPath); 
    return Math.max(i, this.mEndMotionPath.mDrawPath);
  }
  
  float getFinalX() {
    return this.mEndMotionPath.x;
  }
  
  float getFinalY() {
    return this.mEndMotionPath.y;
  }
  
  MotionPaths getKeyFrame(int paramInt) {
    return this.mMotionPaths.get(paramInt);
  }
  
  public int getKeyFrameInfo(int paramInt, int[] paramArrayOfint) {
    float[] arrayOfFloat = new float[2];
    Iterator<Key> iterator = this.mKeyList.iterator();
    byte b = 0;
    int i;
    for (i = 0; iterator.hasNext(); i = j) {
      Key key = iterator.next();
      if (key.mType != paramInt && paramInt == -1)
        continue; 
      paramArrayOfint[i] = 0;
      int j = i + 1;
      paramArrayOfint[j] = key.mType;
      paramArrayOfint[++j] = key.mFramePosition;
      float f = key.mFramePosition / 100.0F;
      this.mSpline[0].getPos(f, this.mInterpolateData);
      this.mStartMotionPath.getCenter(this.mInterpolateVariables, this.mInterpolateData, arrayOfFloat, 0);
      paramArrayOfint[++j] = Float.floatToIntBits(arrayOfFloat[0]);
      int k = j + 1;
      paramArrayOfint[k] = Float.floatToIntBits(arrayOfFloat[1]);
      j = k;
      if (key instanceof KeyPosition) {
        key = key;
        j = k + 1;
        paramArrayOfint[j] = ((KeyPosition)key).mPositionType;
        paramArrayOfint[++j] = Float.floatToIntBits(((KeyPosition)key).mPercentX);
        paramArrayOfint[++j] = Float.floatToIntBits(((KeyPosition)key).mPercentY);
      } 
      paramArrayOfint[i] = ++j - i;
      b++;
    } 
    return b;
  }
  
  float getKeyFrameParameter(int paramInt, float paramFloat1, float paramFloat2) {
    float f2 = this.mEndMotionPath.x - this.mStartMotionPath.x;
    float f1 = this.mEndMotionPath.y - this.mStartMotionPath.y;
    float f7 = this.mStartMotionPath.x;
    float f6 = this.mStartMotionPath.width / 2.0F;
    float f5 = this.mStartMotionPath.y;
    float f4 = this.mStartMotionPath.height / 2.0F;
    float f3 = (float)Math.hypot(f2, f1);
    if (f3 < 1.0E-7D)
      return Float.NaN; 
    paramFloat1 -= f7 + f6;
    paramFloat2 -= f5 + f4;
    if ((float)Math.hypot(paramFloat1, paramFloat2) == 0.0F)
      return 0.0F; 
    f4 = paramFloat1 * f2 + paramFloat2 * f1;
    return (paramInt != 0) ? ((paramInt != 1) ? ((paramInt != 2) ? ((paramInt != 3) ? ((paramInt != 4) ? ((paramInt != 5) ? 0.0F : (paramFloat2 / f1)) : (paramFloat1 / f1)) : (paramFloat2 / f2)) : (paramFloat1 / f2)) : (float)Math.sqrt((f3 * f3 - f4 * f4))) : (f4 / f3);
  }
  
  KeyPositionBase getPositionKeyframe(int paramInt1, int paramInt2, float paramFloat1, float paramFloat2) {
    RectF rectF1 = new RectF();
    rectF1.left = this.mStartMotionPath.x;
    rectF1.top = this.mStartMotionPath.y;
    rectF1.right = rectF1.left + this.mStartMotionPath.width;
    rectF1.bottom = rectF1.top + this.mStartMotionPath.height;
    RectF rectF2 = new RectF();
    rectF2.left = this.mEndMotionPath.x;
    rectF2.top = this.mEndMotionPath.y;
    rectF2.right = rectF2.left + this.mEndMotionPath.width;
    rectF2.bottom = rectF2.top + this.mEndMotionPath.height;
    for (Key key : this.mKeyList) {
      if (key instanceof KeyPositionBase) {
        key = key;
        if (key.intersects(paramInt1, paramInt2, rectF1, rectF2, paramFloat1, paramFloat2))
          return (KeyPositionBase)key; 
      } 
    } 
    return null;
  }
  
  void getPostLayoutDvDp(float paramFloat1, int paramInt1, int paramInt2, float paramFloat2, float paramFloat3, float[] paramArrayOffloat) {
    SplineSet splineSet1;
    double[] arrayOfDouble;
    SplineSet splineSet2;
    SplineSet splineSet3;
    SplineSet splineSet4;
    SplineSet splineSet5;
    KeyCycleOscillator keyCycleOscillator1;
    KeyCycleOscillator keyCycleOscillator2;
    KeyCycleOscillator keyCycleOscillator3;
    KeyCycleOscillator keyCycleOscillator4;
    float f2 = getAdjustedPosition(paramFloat1, this.mVelocity);
    HashMap<String, SplineSet> hashMap1 = this.mAttributesMap;
    KeyCycleOscillator keyCycleOscillator5 = null;
    if (hashMap1 == null) {
      hashMap1 = null;
    } else {
      splineSet1 = hashMap1.get("translationX");
    } 
    HashMap<String, SplineSet> hashMap2 = this.mAttributesMap;
    if (hashMap2 == null) {
      hashMap2 = null;
    } else {
      splineSet2 = hashMap2.get("translationY");
    } 
    HashMap<String, SplineSet> hashMap3 = this.mAttributesMap;
    if (hashMap3 == null) {
      hashMap3 = null;
    } else {
      splineSet3 = hashMap3.get("rotation");
    } 
    HashMap<String, SplineSet> hashMap4 = this.mAttributesMap;
    if (hashMap4 == null) {
      hashMap4 = null;
    } else {
      splineSet4 = hashMap4.get("scaleX");
    } 
    HashMap<String, SplineSet> hashMap5 = this.mAttributesMap;
    if (hashMap5 == null) {
      hashMap5 = null;
    } else {
      splineSet5 = hashMap5.get("scaleY");
    } 
    HashMap<String, KeyCycleOscillator> hashMap6 = this.mCycleMap;
    if (hashMap6 == null) {
      hashMap6 = null;
    } else {
      keyCycleOscillator1 = hashMap6.get("translationX");
    } 
    HashMap<String, KeyCycleOscillator> hashMap7 = this.mCycleMap;
    if (hashMap7 == null) {
      hashMap7 = null;
    } else {
      keyCycleOscillator2 = hashMap7.get("translationY");
    } 
    HashMap<String, KeyCycleOscillator> hashMap8 = this.mCycleMap;
    if (hashMap8 == null) {
      hashMap8 = null;
    } else {
      keyCycleOscillator3 = hashMap8.get("rotation");
    } 
    HashMap<String, KeyCycleOscillator> hashMap9 = this.mCycleMap;
    if (hashMap9 == null) {
      hashMap9 = null;
    } else {
      keyCycleOscillator4 = hashMap9.get("scaleX");
    } 
    HashMap<String, KeyCycleOscillator> hashMap10 = this.mCycleMap;
    if (hashMap10 != null)
      keyCycleOscillator5 = hashMap10.get("scaleY"); 
    VelocityMatrix velocityMatrix = new VelocityMatrix();
    velocityMatrix.clear();
    velocityMatrix.setRotationVelocity(splineSet3, f2);
    velocityMatrix.setTranslationVelocity(splineSet1, splineSet2, f2);
    velocityMatrix.setScaleVelocity(splineSet4, splineSet5, f2);
    velocityMatrix.setRotationVelocity(keyCycleOscillator3, f2);
    velocityMatrix.setTranslationVelocity(keyCycleOscillator1, keyCycleOscillator2, f2);
    velocityMatrix.setScaleVelocity(keyCycleOscillator4, keyCycleOscillator5, f2);
    CurveFit curveFit = this.mArcSpline;
    if (curveFit != null) {
      arrayOfDouble = this.mInterpolateData;
      if (arrayOfDouble.length > 0) {
        double d = f2;
        curveFit.getPos(d, arrayOfDouble);
        this.mArcSpline.getSlope(d, this.mInterpolateVelocity);
        this.mStartMotionPath.setDpDt(paramFloat2, paramFloat3, paramArrayOffloat, this.mInterpolateVariables, this.mInterpolateVelocity, this.mInterpolateData);
      } 
      velocityMatrix.applyTransform(paramFloat2, paramFloat3, paramInt1, paramInt2, paramArrayOffloat);
      return;
    } 
    CurveFit[] arrayOfCurveFit = this.mSpline;
    byte b = 0;
    if (arrayOfCurveFit != null) {
      paramFloat1 = getAdjustedPosition(f2, this.mVelocity);
      CurveFit curveFit1 = this.mSpline[0];
      double d = paramFloat1;
      curveFit1.getSlope(d, this.mInterpolateVelocity);
      this.mSpline[0].getPos(d, this.mInterpolateData);
      paramFloat1 = this.mVelocity[0];
      while (true) {
        arrayOfDouble = this.mInterpolateVelocity;
        if (b < arrayOfDouble.length) {
          arrayOfDouble[b] = arrayOfDouble[b] * paramFloat1;
          b++;
          continue;
        } 
        this.mStartMotionPath.setDpDt(paramFloat2, paramFloat3, paramArrayOffloat, this.mInterpolateVariables, arrayOfDouble, this.mInterpolateData);
        velocityMatrix.applyTransform(paramFloat2, paramFloat3, paramInt1, paramInt2, paramArrayOffloat);
        return;
      } 
    } 
    float f6 = this.mEndMotionPath.x - this.mStartMotionPath.x;
    float f4 = this.mEndMotionPath.y - this.mStartMotionPath.y;
    float f5 = this.mEndMotionPath.width;
    paramFloat1 = this.mStartMotionPath.width;
    float f3 = this.mEndMotionPath.height;
    float f1 = this.mStartMotionPath.height;
    paramArrayOffloat[0] = f6 * (1.0F - paramFloat2) + (f5 - paramFloat1 + f6) * paramFloat2;
    paramArrayOffloat[1] = f4 * (1.0F - paramFloat3) + (f3 - f1 + f4) * paramFloat3;
    velocityMatrix.clear();
    velocityMatrix.setRotationVelocity(splineSet3, f2);
    velocityMatrix.setTranslationVelocity((SplineSet)arrayOfDouble, splineSet2, f2);
    velocityMatrix.setScaleVelocity(splineSet4, splineSet5, f2);
    velocityMatrix.setRotationVelocity(keyCycleOscillator3, f2);
    velocityMatrix.setTranslationVelocity(keyCycleOscillator1, keyCycleOscillator2, f2);
    velocityMatrix.setScaleVelocity(keyCycleOscillator4, keyCycleOscillator5, f2);
    velocityMatrix.applyTransform(paramFloat2, paramFloat3, paramInt1, paramInt2, paramArrayOffloat);
  }
  
  float getStartX() {
    return this.mStartMotionPath.x;
  }
  
  float getStartY() {
    return this.mStartMotionPath.y;
  }
  
  public int getkeyFramePositions(int[] paramArrayOfint, float[] paramArrayOffloat) {
    Iterator<Key> iterator = this.mKeyList.iterator();
    byte b = 0;
    boolean bool = false;
    while (iterator.hasNext()) {
      Key key = iterator.next();
      paramArrayOfint[b] = key.mFramePosition + key.mType * 1000;
      float f = key.mFramePosition / 100.0F;
      this.mSpline[0].getPos(f, this.mInterpolateData);
      this.mStartMotionPath.getCenter(this.mInterpolateVariables, this.mInterpolateData, paramArrayOffloat, bool);
      bool += true;
      b++;
    } 
    return b;
  }
  
  boolean interpolate(View paramView, float paramFloat, long paramLong, KeyCache paramKeyCache) {
    // Byte code:
    //   0: aload_0
    //   1: fload_2
    //   2: aconst_null
    //   3: invokespecial getAdjustedPosition : (F[F)F
    //   6: fstore #12
    //   8: aload_0
    //   9: getfield mAttributesMap : Ljava/util/HashMap;
    //   12: astore #26
    //   14: aload #26
    //   16: ifnull -> 60
    //   19: aload #26
    //   21: invokevirtual values : ()Ljava/util/Collection;
    //   24: invokeinterface iterator : ()Ljava/util/Iterator;
    //   29: astore #26
    //   31: aload #26
    //   33: invokeinterface hasNext : ()Z
    //   38: ifeq -> 60
    //   41: aload #26
    //   43: invokeinterface next : ()Ljava/lang/Object;
    //   48: checkcast androidx/constraintlayout/motion/widget/SplineSet
    //   51: aload_1
    //   52: fload #12
    //   54: invokevirtual setProperty : (Landroid/view/View;F)V
    //   57: goto -> 31
    //   60: aload_0
    //   61: getfield mTimeCycleAttributesMap : Ljava/util/HashMap;
    //   64: astore #26
    //   66: aload #26
    //   68: ifnull -> 151
    //   71: aload #26
    //   73: invokevirtual values : ()Ljava/util/Collection;
    //   76: invokeinterface iterator : ()Ljava/util/Iterator;
    //   81: astore #27
    //   83: aconst_null
    //   84: astore #26
    //   86: iconst_0
    //   87: istore #24
    //   89: aload #27
    //   91: invokeinterface hasNext : ()Z
    //   96: ifeq -> 148
    //   99: aload #27
    //   101: invokeinterface next : ()Ljava/lang/Object;
    //   106: checkcast androidx/constraintlayout/motion/widget/TimeCycleSplineSet
    //   109: astore #28
    //   111: aload #28
    //   113: instanceof androidx/constraintlayout/motion/widget/TimeCycleSplineSet$PathRotate
    //   116: ifeq -> 129
    //   119: aload #28
    //   121: checkcast androidx/constraintlayout/motion/widget/TimeCycleSplineSet$PathRotate
    //   124: astore #26
    //   126: goto -> 89
    //   129: iload #24
    //   131: aload #28
    //   133: aload_1
    //   134: fload #12
    //   136: lload_3
    //   137: aload #5
    //   139: invokevirtual setProperty : (Landroid/view/View;FJLandroidx/constraintlayout/motion/widget/KeyCache;)Z
    //   142: ior
    //   143: istore #24
    //   145: goto -> 89
    //   148: goto -> 157
    //   151: aconst_null
    //   152: astore #26
    //   154: iconst_0
    //   155: istore #24
    //   157: aload_0
    //   158: getfield mSpline : [Landroidx/constraintlayout/motion/utils/CurveFit;
    //   161: astore #27
    //   163: aload #27
    //   165: ifnull -> 584
    //   168: aload #27
    //   170: iconst_0
    //   171: aaload
    //   172: astore #27
    //   174: fload #12
    //   176: f2d
    //   177: dstore #6
    //   179: aload #27
    //   181: dload #6
    //   183: aload_0
    //   184: getfield mInterpolateData : [D
    //   187: invokevirtual getPos : (D[D)V
    //   190: aload_0
    //   191: getfield mSpline : [Landroidx/constraintlayout/motion/utils/CurveFit;
    //   194: iconst_0
    //   195: aaload
    //   196: dload #6
    //   198: aload_0
    //   199: getfield mInterpolateVelocity : [D
    //   202: invokevirtual getSlope : (D[D)V
    //   205: aload_0
    //   206: getfield mArcSpline : Landroidx/constraintlayout/motion/utils/CurveFit;
    //   209: astore #28
    //   211: aload #28
    //   213: ifnull -> 250
    //   216: aload_0
    //   217: getfield mInterpolateData : [D
    //   220: astore #27
    //   222: aload #27
    //   224: arraylength
    //   225: ifle -> 250
    //   228: aload #28
    //   230: dload #6
    //   232: aload #27
    //   234: invokevirtual getPos : (D[D)V
    //   237: aload_0
    //   238: getfield mArcSpline : Landroidx/constraintlayout/motion/utils/CurveFit;
    //   241: dload #6
    //   243: aload_0
    //   244: getfield mInterpolateVelocity : [D
    //   247: invokevirtual getSlope : (D[D)V
    //   250: aload_0
    //   251: getfield mStartMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   254: aload_1
    //   255: aload_0
    //   256: getfield mInterpolateVariables : [I
    //   259: aload_0
    //   260: getfield mInterpolateData : [D
    //   263: aload_0
    //   264: getfield mInterpolateVelocity : [D
    //   267: aconst_null
    //   268: invokevirtual setView : (Landroid/view/View;[I[D[D[D)V
    //   271: aload_0
    //   272: getfield mAttributesMap : Ljava/util/HashMap;
    //   275: astore #27
    //   277: aload #27
    //   279: ifnull -> 356
    //   282: aload #27
    //   284: invokevirtual values : ()Ljava/util/Collection;
    //   287: invokeinterface iterator : ()Ljava/util/Iterator;
    //   292: astore #27
    //   294: aload #27
    //   296: invokeinterface hasNext : ()Z
    //   301: ifeq -> 356
    //   304: aload #27
    //   306: invokeinterface next : ()Ljava/lang/Object;
    //   311: checkcast androidx/constraintlayout/motion/widget/SplineSet
    //   314: astore #28
    //   316: aload #28
    //   318: instanceof androidx/constraintlayout/motion/widget/SplineSet$PathRotate
    //   321: ifeq -> 294
    //   324: aload #28
    //   326: checkcast androidx/constraintlayout/motion/widget/SplineSet$PathRotate
    //   329: astore #29
    //   331: aload_0
    //   332: getfield mInterpolateVelocity : [D
    //   335: astore #28
    //   337: aload #29
    //   339: aload_1
    //   340: fload #12
    //   342: aload #28
    //   344: iconst_0
    //   345: daload
    //   346: aload #28
    //   348: iconst_1
    //   349: daload
    //   350: invokevirtual setPathRotate : (Landroid/view/View;FDD)V
    //   353: goto -> 294
    //   356: aload #26
    //   358: ifnull -> 394
    //   361: aload_0
    //   362: getfield mInterpolateVelocity : [D
    //   365: astore #27
    //   367: aload #26
    //   369: aload_1
    //   370: aload #5
    //   372: fload #12
    //   374: lload_3
    //   375: aload #27
    //   377: iconst_0
    //   378: daload
    //   379: aload #27
    //   381: iconst_1
    //   382: daload
    //   383: invokevirtual setPathRotate : (Landroid/view/View;Landroidx/constraintlayout/motion/widget/KeyCache;FJDD)Z
    //   386: iload #24
    //   388: ior
    //   389: istore #24
    //   391: goto -> 394
    //   394: iconst_1
    //   395: istore #20
    //   397: aload_0
    //   398: getfield mSpline : [Landroidx/constraintlayout/motion/utils/CurveFit;
    //   401: astore #5
    //   403: iload #20
    //   405: aload #5
    //   407: arraylength
    //   408: if_icmpge -> 461
    //   411: aload #5
    //   413: iload #20
    //   415: aaload
    //   416: dload #6
    //   418: aload_0
    //   419: getfield mValuesBuff : [F
    //   422: invokevirtual getPos : (D[F)V
    //   425: aload_0
    //   426: getfield mStartMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   429: getfield attributes : Ljava/util/LinkedHashMap;
    //   432: aload_0
    //   433: getfield mAttributeNames : [Ljava/lang/String;
    //   436: iload #20
    //   438: iconst_1
    //   439: isub
    //   440: aaload
    //   441: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   444: checkcast androidx/constraintlayout/widget/ConstraintAttribute
    //   447: aload_1
    //   448: aload_0
    //   449: getfield mValuesBuff : [F
    //   452: invokevirtual setInterpolatedValue : (Landroid/view/View;[F)V
    //   455: iinc #20, 1
    //   458: goto -> 397
    //   461: aload_0
    //   462: getfield mStartPoint : Landroidx/constraintlayout/motion/widget/MotionConstrainedPoint;
    //   465: getfield mVisibilityMode : I
    //   468: ifne -> 535
    //   471: fload #12
    //   473: fconst_0
    //   474: fcmpg
    //   475: ifgt -> 492
    //   478: aload_1
    //   479: aload_0
    //   480: getfield mStartPoint : Landroidx/constraintlayout/motion/widget/MotionConstrainedPoint;
    //   483: getfield visibility : I
    //   486: invokevirtual setVisibility : (I)V
    //   489: goto -> 535
    //   492: fload #12
    //   494: fconst_1
    //   495: fcmpl
    //   496: iflt -> 513
    //   499: aload_1
    //   500: aload_0
    //   501: getfield mEndPoint : Landroidx/constraintlayout/motion/widget/MotionConstrainedPoint;
    //   504: getfield visibility : I
    //   507: invokevirtual setVisibility : (I)V
    //   510: goto -> 535
    //   513: aload_0
    //   514: getfield mEndPoint : Landroidx/constraintlayout/motion/widget/MotionConstrainedPoint;
    //   517: getfield visibility : I
    //   520: aload_0
    //   521: getfield mStartPoint : Landroidx/constraintlayout/motion/widget/MotionConstrainedPoint;
    //   524: getfield visibility : I
    //   527: if_icmpeq -> 535
    //   530: aload_1
    //   531: iconst_0
    //   532: invokevirtual setVisibility : (I)V
    //   535: iload #24
    //   537: istore #25
    //   539: aload_0
    //   540: getfield mKeyTriggers : [Landroidx/constraintlayout/motion/widget/KeyTrigger;
    //   543: ifnull -> 846
    //   546: iconst_0
    //   547: istore #20
    //   549: aload_0
    //   550: getfield mKeyTriggers : [Landroidx/constraintlayout/motion/widget/KeyTrigger;
    //   553: astore #5
    //   555: iload #24
    //   557: istore #25
    //   559: iload #20
    //   561: aload #5
    //   563: arraylength
    //   564: if_icmpge -> 846
    //   567: aload #5
    //   569: iload #20
    //   571: aaload
    //   572: fload #12
    //   574: aload_1
    //   575: invokevirtual conditionallyFire : (FLandroid/view/View;)V
    //   578: iinc #20, 1
    //   581: goto -> 549
    //   584: aload_0
    //   585: getfield mStartMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   588: getfield x : F
    //   591: fstore #17
    //   593: aload_0
    //   594: getfield mEndMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   597: getfield x : F
    //   600: fstore #18
    //   602: aload_0
    //   603: getfield mStartMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   606: getfield x : F
    //   609: fstore #19
    //   611: aload_0
    //   612: getfield mStartMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   615: getfield y : F
    //   618: fstore #14
    //   620: aload_0
    //   621: getfield mEndMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   624: getfield y : F
    //   627: fstore #16
    //   629: aload_0
    //   630: getfield mStartMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   633: getfield y : F
    //   636: fstore #15
    //   638: aload_0
    //   639: getfield mStartMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   642: getfield width : F
    //   645: fstore #10
    //   647: aload_0
    //   648: getfield mEndMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   651: getfield width : F
    //   654: fstore_2
    //   655: aload_0
    //   656: getfield mStartMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   659: getfield width : F
    //   662: fstore #11
    //   664: aload_0
    //   665: getfield mStartMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   668: getfield height : F
    //   671: fstore #8
    //   673: aload_0
    //   674: getfield mEndMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   677: getfield height : F
    //   680: fstore #9
    //   682: aload_0
    //   683: getfield mStartMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   686: getfield height : F
    //   689: fstore #13
    //   691: fload #17
    //   693: fload #18
    //   695: fload #19
    //   697: fsub
    //   698: fload #12
    //   700: fmul
    //   701: fadd
    //   702: ldc_w 0.5
    //   705: fadd
    //   706: fstore #17
    //   708: fload #17
    //   710: f2i
    //   711: istore #20
    //   713: fload #14
    //   715: fload #16
    //   717: fload #15
    //   719: fsub
    //   720: fload #12
    //   722: fmul
    //   723: fadd
    //   724: ldc_w 0.5
    //   727: fadd
    //   728: fstore #14
    //   730: fload #14
    //   732: f2i
    //   733: istore #22
    //   735: fload #17
    //   737: fload #10
    //   739: fload_2
    //   740: fload #11
    //   742: fsub
    //   743: fload #12
    //   745: fmul
    //   746: fadd
    //   747: fadd
    //   748: f2i
    //   749: istore #21
    //   751: fload #14
    //   753: fload #8
    //   755: fload #9
    //   757: fload #13
    //   759: fsub
    //   760: fload #12
    //   762: fmul
    //   763: fadd
    //   764: fadd
    //   765: f2i
    //   766: istore #23
    //   768: aload_0
    //   769: getfield mEndMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   772: getfield width : F
    //   775: aload_0
    //   776: getfield mStartMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   779: getfield width : F
    //   782: fcmpl
    //   783: ifne -> 804
    //   786: aload_0
    //   787: getfield mEndMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   790: getfield height : F
    //   793: aload_0
    //   794: getfield mStartMotionPath : Landroidx/constraintlayout/motion/widget/MotionPaths;
    //   797: getfield height : F
    //   800: fcmpl
    //   801: ifeq -> 830
    //   804: aload_1
    //   805: iload #21
    //   807: iload #20
    //   809: isub
    //   810: ldc_w 1073741824
    //   813: invokestatic makeMeasureSpec : (II)I
    //   816: iload #23
    //   818: iload #22
    //   820: isub
    //   821: ldc_w 1073741824
    //   824: invokestatic makeMeasureSpec : (II)I
    //   827: invokevirtual measure : (II)V
    //   830: aload_1
    //   831: iload #20
    //   833: iload #22
    //   835: iload #21
    //   837: iload #23
    //   839: invokevirtual layout : (IIII)V
    //   842: iload #24
    //   844: istore #25
    //   846: aload_0
    //   847: getfield mCycleMap : Ljava/util/HashMap;
    //   850: astore #5
    //   852: aload #5
    //   854: ifnull -> 942
    //   857: aload #5
    //   859: invokevirtual values : ()Ljava/util/Collection;
    //   862: invokeinterface iterator : ()Ljava/util/Iterator;
    //   867: astore #5
    //   869: aload #5
    //   871: invokeinterface hasNext : ()Z
    //   876: ifeq -> 942
    //   879: aload #5
    //   881: invokeinterface next : ()Ljava/lang/Object;
    //   886: checkcast androidx/constraintlayout/motion/widget/KeyCycleOscillator
    //   889: astore #26
    //   891: aload #26
    //   893: instanceof androidx/constraintlayout/motion/widget/KeyCycleOscillator$PathRotateSet
    //   896: ifeq -> 931
    //   899: aload #26
    //   901: checkcast androidx/constraintlayout/motion/widget/KeyCycleOscillator$PathRotateSet
    //   904: astore #27
    //   906: aload_0
    //   907: getfield mInterpolateVelocity : [D
    //   910: astore #26
    //   912: aload #27
    //   914: aload_1
    //   915: fload #12
    //   917: aload #26
    //   919: iconst_0
    //   920: daload
    //   921: aload #26
    //   923: iconst_1
    //   924: daload
    //   925: invokevirtual setPathRotate : (Landroid/view/View;FDD)V
    //   928: goto -> 869
    //   931: aload #26
    //   933: aload_1
    //   934: fload #12
    //   936: invokevirtual setProperty : (Landroid/view/View;F)V
    //   939: goto -> 869
    //   942: iload #25
    //   944: ireturn
  }
  
  String name() {
    return this.mView.getContext().getResources().getResourceEntryName(this.mView.getId());
  }
  
  void positionKeyframe(View paramView, KeyPositionBase paramKeyPositionBase, float paramFloat1, float paramFloat2, String[] paramArrayOfString, float[] paramArrayOffloat) {
    RectF rectF2 = new RectF();
    rectF2.left = this.mStartMotionPath.x;
    rectF2.top = this.mStartMotionPath.y;
    rectF2.right = rectF2.left + this.mStartMotionPath.width;
    rectF2.bottom = rectF2.top + this.mStartMotionPath.height;
    RectF rectF1 = new RectF();
    rectF1.left = this.mEndMotionPath.x;
    rectF1.top = this.mEndMotionPath.y;
    rectF1.right = rectF1.left + this.mEndMotionPath.width;
    rectF1.bottom = rectF1.top + this.mEndMotionPath.height;
    paramKeyPositionBase.positionAttributes(paramView, rectF2, rectF1, paramFloat1, paramFloat2, paramArrayOfString, paramArrayOffloat);
  }
  
  public void setDrawPath(int paramInt) {
    this.mStartMotionPath.mDrawPath = paramInt;
  }
  
  void setEndState(ConstraintWidget paramConstraintWidget, ConstraintSet paramConstraintSet) {
    this.mEndMotionPath.time = 1.0F;
    this.mEndMotionPath.position = 1.0F;
    readView(this.mEndMotionPath);
    this.mEndMotionPath.setBounds(paramConstraintWidget.getX(), paramConstraintWidget.getY(), paramConstraintWidget.getWidth(), paramConstraintWidget.getHeight());
    this.mEndMotionPath.applyParameters(paramConstraintSet.getParameters(this.mId));
    this.mEndPoint.setState(paramConstraintWidget, paramConstraintSet, this.mId);
  }
  
  public void setPathMotionArc(int paramInt) {
    this.mPathMotionArc = paramInt;
  }
  
  void setStartCurrentState(View paramView) {
    this.mStartMotionPath.time = 0.0F;
    this.mStartMotionPath.position = 0.0F;
    this.mStartMotionPath.setBounds(paramView.getX(), paramView.getY(), paramView.getWidth(), paramView.getHeight());
    this.mStartPoint.setState(paramView);
  }
  
  void setStartState(ConstraintWidget paramConstraintWidget, ConstraintSet paramConstraintSet) {
    this.mStartMotionPath.time = 0.0F;
    this.mStartMotionPath.position = 0.0F;
    readView(this.mStartMotionPath);
    this.mStartMotionPath.setBounds(paramConstraintWidget.getX(), paramConstraintWidget.getY(), paramConstraintWidget.getWidth(), paramConstraintWidget.getHeight());
    ConstraintSet.Constraint constraint = paramConstraintSet.getParameters(this.mId);
    this.mStartMotionPath.applyParameters(constraint);
    this.mMotionStagger = constraint.motion.mMotionStagger;
    this.mStartPoint.setState(paramConstraintWidget, paramConstraintSet, this.mId);
  }
  
  public void setView(View paramView) {
    this.mView = paramView;
    this.mId = paramView.getId();
    ViewGroup.LayoutParams layoutParams = paramView.getLayoutParams();
    if (layoutParams instanceof ConstraintLayout.LayoutParams)
      this.mConstraintTag = ((ConstraintLayout.LayoutParams)layoutParams).getConstraintTag(); 
  }
  
  public void setup(int paramInt1, int paramInt2, float paramFloat, long paramLong) {
    ArrayList arrayList1;
    new HashSet();
    HashSet<String> hashSet4 = new HashSet();
    HashSet<String> hashSet2 = new HashSet();
    HashSet<String> hashSet3 = new HashSet();
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    if (this.mPathMotionArc != Key.UNSET)
      this.mStartMotionPath.mPathMotionArc = this.mPathMotionArc; 
    this.mStartPoint.different(this.mEndPoint, hashSet2);
    ArrayList<Key> arrayList = this.mKeyList;
    if (arrayList != null) {
      Iterator<Key> iterator1 = arrayList.iterator();
      arrayList = null;
      while (true) {
        arrayList1 = arrayList;
        if (iterator1.hasNext()) {
          Key key = iterator1.next();
          if (key instanceof KeyPosition) {
            KeyPosition keyPosition = (KeyPosition)key;
            insertKey(new MotionPaths(paramInt1, paramInt2, keyPosition, this.mStartMotionPath, this.mEndMotionPath));
            if (keyPosition.mCurveFit != Key.UNSET)
              this.mCurveFitType = keyPosition.mCurveFit; 
            continue;
          } 
          if (key instanceof KeyCycle) {
            key.getAttributeNames(hashSet3);
            continue;
          } 
          if (key instanceof KeyTimeCycle) {
            key.getAttributeNames(hashSet4);
            continue;
          } 
          if (key instanceof KeyTrigger) {
            arrayList1 = arrayList;
            if (arrayList == null)
              arrayList1 = new ArrayList<Key>(); 
            arrayList1.add(key);
            arrayList = arrayList1;
            continue;
          } 
          key.setInterpolation((HashMap)hashMap);
          key.getAttributeNames(hashSet2);
          continue;
        } 
        break;
      } 
    } else {
      arrayList1 = null;
    } 
    if (arrayList1 != null)
      this.mKeyTriggers = (KeyTrigger[])arrayList1.toArray((Object[])new KeyTrigger[0]); 
    if (!hashSet2.isEmpty()) {
      this.mAttributesMap = new HashMap<String, SplineSet>();
      for (String str : hashSet2) {
        SplineSet splineSet;
        if (str.startsWith("CUSTOM,")) {
          SparseArray<ConstraintAttribute> sparseArray = new SparseArray();
          String str1 = str.split(",")[1];
          for (Key key : this.mKeyList) {
            if (key.mCustomConstraints == null)
              continue; 
            ConstraintAttribute constraintAttribute = key.mCustomConstraints.get(str1);
            if (constraintAttribute != null)
              sparseArray.append(key.mFramePosition, constraintAttribute); 
          } 
          splineSet = SplineSet.makeCustomSpline(str, sparseArray);
        } else {
          splineSet = SplineSet.makeSpline(str);
        } 
        if (splineSet == null)
          continue; 
        splineSet.setType(str);
        this.mAttributesMap.put(str, splineSet);
      } 
      arrayList = this.mKeyList;
      if (arrayList != null)
        for (Key key : arrayList) {
          if (key instanceof KeyAttributes)
            key.addValues(this.mAttributesMap); 
        }  
      this.mStartPoint.addValues(this.mAttributesMap, 0);
      this.mEndPoint.addValues(this.mAttributesMap, 100);
      for (String str : this.mAttributesMap.keySet()) {
        if (hashMap.containsKey(str)) {
          paramInt1 = ((Integer)hashMap.get(str)).intValue();
        } else {
          paramInt1 = 0;
        } 
        ((SplineSet)this.mAttributesMap.get(str)).setup(paramInt1);
      } 
    } 
    if (!hashSet4.isEmpty()) {
      if (this.mTimeCycleAttributesMap == null)
        this.mTimeCycleAttributesMap = new HashMap<String, TimeCycleSplineSet>(); 
      for (String str : hashSet4) {
        TimeCycleSplineSet timeCycleSplineSet;
        if (this.mTimeCycleAttributesMap.containsKey(str))
          continue; 
        if (str.startsWith("CUSTOM,")) {
          SparseArray<ConstraintAttribute> sparseArray = new SparseArray();
          String str1 = str.split(",")[1];
          for (Key key : this.mKeyList) {
            if (key.mCustomConstraints == null)
              continue; 
            ConstraintAttribute constraintAttribute = key.mCustomConstraints.get(str1);
            if (constraintAttribute != null)
              sparseArray.append(key.mFramePosition, constraintAttribute); 
          } 
          timeCycleSplineSet = TimeCycleSplineSet.makeCustomSpline(str, sparseArray);
        } else {
          timeCycleSplineSet = TimeCycleSplineSet.makeSpline(str, paramLong);
        } 
        if (timeCycleSplineSet == null)
          continue; 
        timeCycleSplineSet.setType(str);
        this.mTimeCycleAttributesMap.put(str, timeCycleSplineSet);
      } 
      arrayList = this.mKeyList;
      if (arrayList != null)
        for (Key key : arrayList) {
          if (key instanceof KeyTimeCycle)
            ((KeyTimeCycle)key).addTimeValues(this.mTimeCycleAttributesMap); 
        }  
      for (String str : this.mTimeCycleAttributesMap.keySet()) {
        if (hashMap.containsKey(str)) {
          paramInt1 = ((Integer)hashMap.get(str)).intValue();
        } else {
          paramInt1 = 0;
        } 
        ((TimeCycleSplineSet)this.mTimeCycleAttributesMap.get(str)).setup(paramInt1);
      } 
    } 
    int i = this.mMotionPaths.size() + 2;
    MotionPaths[] arrayOfMotionPaths = new MotionPaths[i];
    arrayOfMotionPaths[0] = this.mStartMotionPath;
    arrayOfMotionPaths[i - 1] = this.mEndMotionPath;
    if (this.mMotionPaths.size() > 0 && this.mCurveFitType == -1)
      this.mCurveFitType = 0; 
    Iterator<MotionPaths> iterator = this.mMotionPaths.iterator();
    for (paramInt1 = 1; iterator.hasNext(); paramInt1++)
      arrayOfMotionPaths[paramInt1] = iterator.next(); 
    HashSet<String> hashSet1 = new HashSet();
    for (String str : this.mEndMotionPath.attributes.keySet()) {
      if (this.mStartMotionPath.attributes.containsKey(str)) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CUSTOM,");
        stringBuilder.append(str);
        if (!hashSet2.contains(stringBuilder.toString()))
          hashSet1.add(str); 
      } 
    } 
    String[] arrayOfString = hashSet1.<String>toArray(new String[0]);
    this.mAttributeNames = arrayOfString;
    this.mAttributeInterpCount = new int[arrayOfString.length];
    paramInt1 = 0;
    while (true) {
      boolean bool;
      arrayOfString = this.mAttributeNames;
      if (paramInt1 < arrayOfString.length) {
        String str = arrayOfString[paramInt1];
        this.mAttributeInterpCount[paramInt1] = 0;
        for (paramInt2 = 0; paramInt2 < i; paramInt2++) {
          if ((arrayOfMotionPaths[paramInt2]).attributes.containsKey(str)) {
            int[] arrayOfInt1 = this.mAttributeInterpCount;
            arrayOfInt1[paramInt1] = arrayOfInt1[paramInt1] + ((ConstraintAttribute)(arrayOfMotionPaths[paramInt2]).attributes.get(str)).noOfInterpValues();
            break;
          } 
        } 
        paramInt1++;
        continue;
      } 
      if ((arrayOfMotionPaths[0]).mPathMotionArc != Key.UNSET) {
        bool = true;
      } else {
        bool = false;
      } 
      int j = 18 + this.mAttributeNames.length;
      boolean[] arrayOfBoolean = new boolean[j];
      for (paramInt1 = 1; paramInt1 < i; paramInt1++)
        arrayOfMotionPaths[paramInt1].different(arrayOfMotionPaths[paramInt1 - 1], arrayOfBoolean, this.mAttributeNames, bool); 
      paramInt2 = 0;
      paramInt1 = 1;
      while (paramInt1 < j) {
        int k = paramInt2;
        if (arrayOfBoolean[paramInt1])
          k = paramInt2 + 1; 
        paramInt1++;
        paramInt2 = k;
      } 
      int[] arrayOfInt = new int[paramInt2];
      this.mInterpolateVariables = arrayOfInt;
      this.mInterpolateData = new double[arrayOfInt.length];
      this.mInterpolateVelocity = new double[arrayOfInt.length];
      paramInt2 = 0;
      paramInt1 = 1;
      while (paramInt1 < j) {
        int k = paramInt2;
        if (arrayOfBoolean[paramInt1]) {
          this.mInterpolateVariables[paramInt2] = paramInt1;
          k = paramInt2 + 1;
        } 
        paramInt1++;
        paramInt2 = k;
      } 
      double[][] arrayOfDouble = new double[i][this.mInterpolateVariables.length];
      double[] arrayOfDouble1 = new double[i];
      for (paramInt1 = 0; paramInt1 < i; paramInt1++) {
        arrayOfMotionPaths[paramInt1].fillStandard(arrayOfDouble[paramInt1], this.mInterpolateVariables);
        arrayOfDouble1[paramInt1] = (arrayOfMotionPaths[paramInt1]).time;
      } 
      paramInt1 = 0;
      while (true) {
        arrayOfInt = this.mInterpolateVariables;
        if (paramInt1 < arrayOfInt.length) {
          if (arrayOfInt[paramInt1] < MotionPaths.names.length) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(MotionPaths.names[this.mInterpolateVariables[paramInt1]]);
            stringBuilder.append(" [");
            String str = stringBuilder.toString();
            for (paramInt2 = 0; paramInt2 < i; paramInt2++) {
              StringBuilder stringBuilder1 = new StringBuilder();
              stringBuilder1.append(str);
              stringBuilder1.append(arrayOfDouble[paramInt2][paramInt1]);
              str = stringBuilder1.toString();
            } 
          } 
          paramInt1++;
          continue;
        } 
        this.mSpline = new CurveFit[this.mAttributeNames.length + 1];
        paramInt1 = 0;
        while (true) {
          String[] arrayOfString1 = this.mAttributeNames;
          if (paramInt1 < arrayOfString1.length) {
            double[][] arrayOfDouble2 = (double[][])null;
            String str = arrayOfString1[paramInt1];
            j = 0;
            paramInt2 = 0;
            arrayOfString1 = null;
            while (j < i) {
              double[] arrayOfDouble6;
              double[][] arrayOfDouble5 = arrayOfDouble2;
              String[] arrayOfString2 = arrayOfString1;
              int k = paramInt2;
              if (arrayOfMotionPaths[j].hasCustomData(str)) {
                double[] arrayOfDouble7;
                arrayOfDouble5 = arrayOfDouble2;
                if (arrayOfDouble2 == null) {
                  arrayOfDouble7 = new double[i];
                  arrayOfDouble5 = new double[i][arrayOfMotionPaths[j].getCustomDataCount(str)];
                } 
                arrayOfDouble7[paramInt2] = (arrayOfMotionPaths[j]).time;
                arrayOfMotionPaths[j].getCustomData(str, arrayOfDouble5[paramInt2], 0);
                k = paramInt2 + 1;
                arrayOfDouble6 = arrayOfDouble7;
              } 
              j++;
              arrayOfDouble2 = arrayOfDouble5;
              arrayOfDouble3 = arrayOfDouble6;
              paramInt2 = k;
            } 
            double[] arrayOfDouble3 = Arrays.copyOf(arrayOfDouble3, paramInt2);
            double[][] arrayOfDouble4 = Arrays.<double[]>copyOf(arrayOfDouble2, paramInt2);
            CurveFit[] arrayOfCurveFit = this.mSpline;
            arrayOfCurveFit[++paramInt1] = CurveFit.get(this.mCurveFitType, arrayOfDouble3, arrayOfDouble4);
            continue;
          } 
          this.mSpline[0] = CurveFit.get(this.mCurveFitType, arrayOfDouble1, arrayOfDouble);
          if ((arrayOfMotionPaths[0]).mPathMotionArc != Key.UNSET) {
            int[] arrayOfInt1 = new int[i];
            double[] arrayOfDouble3 = new double[i];
            double[][] arrayOfDouble2 = new double[i][2];
            for (paramInt1 = 0; paramInt1 < i; paramInt1++) {
              arrayOfInt1[paramInt1] = (arrayOfMotionPaths[paramInt1]).mPathMotionArc;
              arrayOfDouble3[paramInt1] = (arrayOfMotionPaths[paramInt1]).time;
              arrayOfDouble2[paramInt1][0] = (arrayOfMotionPaths[paramInt1]).x;
              arrayOfDouble2[paramInt1][1] = (arrayOfMotionPaths[paramInt1]).y;
            } 
            this.mArcSpline = CurveFit.getArc(arrayOfInt1, arrayOfDouble3, arrayOfDouble2);
          } 
          paramFloat = Float.NaN;
          this.mCycleMap = new HashMap<String, KeyCycleOscillator>();
          if (this.mKeyList != null) {
            for (String str : hashSet3) {
              KeyCycleOscillator keyCycleOscillator = KeyCycleOscillator.makeSpline(str);
              if (keyCycleOscillator == null)
                continue; 
              float f = paramFloat;
              if (keyCycleOscillator.variesByPath()) {
                f = paramFloat;
                if (Float.isNaN(paramFloat))
                  f = getPreCycleDistance(); 
              } 
              keyCycleOscillator.setType(str);
              this.mCycleMap.put(str, keyCycleOscillator);
              paramFloat = f;
            } 
            for (Key key : this.mKeyList) {
              if (key instanceof KeyCycle)
                ((KeyCycle)key).addCycleValues(this.mCycleMap); 
            } 
            Iterator<KeyCycleOscillator> iterator1 = this.mCycleMap.values().iterator();
            while (iterator1.hasNext())
              ((KeyCycleOscillator)iterator1.next()).setup(paramFloat); 
          } 
          return;
        } 
        break;
      } 
      break;
    } 
  }
  
  public String toString() {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(" start: x: ");
    stringBuilder.append(this.mStartMotionPath.x);
    stringBuilder.append(" y: ");
    stringBuilder.append(this.mStartMotionPath.y);
    stringBuilder.append(" end: x: ");
    stringBuilder.append(this.mEndMotionPath.x);
    stringBuilder.append(" y: ");
    stringBuilder.append(this.mEndMotionPath.y);
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\constraintlayout\motion\widget\MotionController.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */