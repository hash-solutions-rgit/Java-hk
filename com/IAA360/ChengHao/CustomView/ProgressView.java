package com.IAA360.ChengHao.CustomView;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.IAA360.ChengHao.R;

public class ProgressView extends View {
  private static final int STYLE_CIRCLE = 0;
  
  private static final int STYLE_LINE = 1;
  
  private int baseColor = -7829368;
  
  private final PointF endCapCenter = new PointF();
  
  private int max = 100;
  
  private Paint paint;
  
  private String percentText = "";
  
  private int percentTextColor = -16777216;
  
  private float percentTextSize = 48.0F;
  
  private float progress = 0.0F;
  
  private int progressColor = -16776961;
  
  private int radius;
  
  private final RectF rectOval = new RectF();
  
  private final Rect rectText = new Rect();
  
  private boolean showPercentAuto = true;
  
  private int startAngle = 270;
  
  private final PointF startCapCenter = new PointF();
  
  private float strokeWidth = 40.0F;
  
  private int style = 0;
  
  public ProgressView(Context paramContext) {
    super(paramContext);
    init();
  }
  
  public ProgressView(Context paramContext, AttributeSet paramAttributeSet) {
    super(paramContext, paramAttributeSet, 0);
    TypedArray typedArray = paramContext.obtainStyledAttributes(paramAttributeSet, R.styleable.ProgressView);
    this.baseColor = typedArray.getColor(0, this.baseColor);
    this.progressColor = typedArray.getColor(4, this.progressColor);
    this.max = typedArray.getInteger(1, this.max);
    this.strokeWidth = typedArray.getDimension(8, this.strokeWidth);
    this.percentTextSize = typedArray.getDimension(3, this.percentTextSize);
    this.percentTextColor = typedArray.getColor(2, this.percentTextColor);
    this.startAngle = typedArray.getInteger(7, this.startAngle);
    this.showPercentAuto = typedArray.getBoolean(6, this.showPercentAuto);
    this.style = typedArray.getInteger(5, this.style);
    typedArray.recycle();
    init();
  }
  
  private void calculateEndCapCenter() {
    this.endCapCenter.x = (float)((this.rectOval.left - this.strokeWidth / 2.0F + this.radius) - Math.sin((this.startAngle - 90 + getProgress()) * Math.PI / 180.0D) * (this.radius - this.strokeWidth / 2.0F));
    this.endCapCenter.y = (float)((this.rectOval.bottom + this.strokeWidth / 2.0F - this.radius) + Math.cos((this.startAngle - 90 + getProgress()) * Math.PI / 180.0D) * (this.radius - this.strokeWidth / 2.0F));
  }
  
  private void drawCircle(Canvas paramCanvas) {
    this.paint.setStyle(Paint.Style.STROKE);
    this.paint.setStrokeWidth(this.strokeWidth);
    this.paint.setColor(this.baseColor);
    paramCanvas.drawOval(this.rectOval.left, this.rectOval.top, this.rectOval.right, this.rectOval.bottom, this.paint);
    this.paint.setColor(this.progressColor);
    paramCanvas.drawArc(this.rectOval, this.startAngle, getProgress(), false, this.paint);
    float f = this.progress;
    if (0.0F != f && this.max != f) {
      this.paint.setStyle(Paint.Style.FILL);
      this.paint.setColor(this.progressColor);
      paramCanvas.drawCircle(this.endCapCenter.x, this.endCapCenter.y, this.strokeWidth / 2.0F, this.paint);
      paramCanvas.drawCircle(this.startCapCenter.x, this.startCapCenter.y, this.strokeWidth / 2.0F, this.paint);
    } 
    if (!this.percentText.isEmpty()) {
      this.paint.setStyle(Paint.Style.FILL);
      this.paint.setColor(this.percentTextColor);
      this.paint.setTextSize(this.percentTextSize);
      Paint paint = this.paint;
      String str = this.percentText;
      paint.getTextBounds(str, 0, str.length(), this.rectText);
      paramCanvas.drawText(this.percentText, getWidth() / 2.0F - this.rectText.width() / 2.0F, getHeight() / 2.0F + this.rectText.height() / 2.0F, this.paint);
    } 
  }
  
  private void drawLine(Canvas paramCanvas) {
    this.paint.setColor(this.baseColor);
    this.paint.setStrokeWidth(this.strokeWidth);
    paramCanvas.drawLine(this.strokeWidth / 2.0F, getHeight() / 2.0F, getWidth() - this.strokeWidth / 2.0F, getHeight() / 2.0F, this.paint);
    paramCanvas.drawCircle(this.strokeWidth / 2.0F, getHeight() / 2.0F, this.strokeWidth / 2.0F, this.paint);
    paramCanvas.drawCircle(getWidth() - this.strokeWidth / 2.0F, getHeight() / 2.0F, this.strokeWidth / 2.0F, this.paint);
    if (this.progress != 0.0F) {
      this.paint.setColor(this.progressColor);
      paramCanvas.drawLine(this.strokeWidth / 2.0F, getHeight() / 2.0F, getProgress() - this.strokeWidth / 2.0F, getHeight() / 2.0F, this.paint);
      paramCanvas.drawCircle(this.strokeWidth / 2.0F, getHeight() / 2.0F, this.strokeWidth / 2.0F, this.paint);
      paramCanvas.drawCircle(getProgress() - this.strokeWidth / 2.0F, getHeight() / 2.0F, this.strokeWidth / 2.0F, this.paint);
    } 
  }
  
  private int getProgress() {
    int i = this.style;
    if (i != 0) {
      if (i != 1)
        return 0; 
      float f4 = this.progress / this.max;
      float f3 = getWidth();
      return (int)(f4 * f3);
    } 
    if (this.showPercentAuto) {
      String str;
      int j = (int)(this.progress / this.max * 100.0F);
      i = j;
      if (j > 100)
        i = 100; 
      if (i == 0) {
        str = "";
      } else {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append("%");
        str = stringBuilder.toString();
      } 
      this.percentText = str;
    } 
    float f2 = this.progress / this.max;
    float f1 = 360.0F;
    return (int)(f2 * f1);
  }
  
  private void init() {
    Paint paint = new Paint();
    this.paint = paint;
    paint.setFlags(1);
  }
  
  protected void onDraw(Canvas paramCanvas) {
    int i = this.style;
    if (i != 0) {
      if (i == 1)
        drawLine(paramCanvas); 
    } else {
      drawCircle(paramCanvas);
    } 
  }
  
  protected void onLayout(boolean paramBoolean, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    if (paramBoolean) {
      this.radius = Math.min(paramInt3 - paramInt1, paramInt4 - paramInt2) / 2;
      this.rectOval.left = getWidth() / 2.0F - this.radius + this.strokeWidth / 2.0F;
      this.rectOval.top = getHeight() / 2.0F - this.radius + this.strokeWidth / 2.0F;
      this.rectOval.right = getWidth() - this.rectOval.left;
      this.rectOval.bottom = getHeight() - this.rectOval.top;
      this.startCapCenter.x = (float)((this.rectOval.left - this.strokeWidth / 2.0F + this.radius) - Math.sin((this.startAngle - 90) * Math.PI / 180.0D) * (this.radius - this.strokeWidth / 2.0F));
      this.startCapCenter.y = (float)((this.rectOval.bottom + this.strokeWidth / 2.0F - this.radius) + Math.cos((this.startAngle - 90) * Math.PI / 180.0D) * (this.radius - this.strokeWidth / 2.0F));
      calculateEndCapCenter();
    } 
  }
  
  public void setBaseColor(int paramInt) {
    this.baseColor = paramInt;
    invalidate();
  }
  
  public void setPercentText(String paramString) {
    this.percentText = paramString;
    invalidate();
  }
  
  public void setPercentTextColor(int paramInt) {
    this.percentTextColor = paramInt;
    invalidate();
  }
  
  public void setPercentTextSize(float paramFloat) {
    this.percentTextSize = paramFloat;
    invalidate();
  }
  
  public void setProgress(float paramFloat) {
    this.progress = this.max * paramFloat;
    calculateEndCapCenter();
    invalidate();
  }
  
  public void setProgressColor(int paramInt) {
    this.progressColor = paramInt;
    invalidate();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\CustomView\ProgressView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */