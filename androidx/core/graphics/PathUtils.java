package androidx.core.graphics;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collection;

public final class PathUtils {
  public static Collection<PathSegment> flatten(Path paramPath) {
    return flatten(paramPath, 0.5F);
  }
  
  public static Collection<PathSegment> flatten(Path paramPath, float paramFloat) {
    float[] arrayOfFloat = paramPath.approximate(paramFloat);
    int i = arrayOfFloat.length / 3;
    ArrayList<PathSegment> arrayList = new ArrayList(i);
    for (byte b = 1; b < i; b++) {
      int k = b * 3;
      int j = (b - 1) * 3;
      paramFloat = arrayOfFloat[k];
      float f2 = arrayOfFloat[k + 1];
      float f4 = arrayOfFloat[k + 2];
      float f5 = arrayOfFloat[j];
      float f3 = arrayOfFloat[j + 1];
      float f1 = arrayOfFloat[j + 2];
      if (paramFloat != f5 && (f2 != f3 || f4 != f1))
        arrayList.add(new PathSegment(new PointF(f3, f1), f5, new PointF(f2, f4), paramFloat)); 
    } 
    return arrayList;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\core\graphics\PathUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */