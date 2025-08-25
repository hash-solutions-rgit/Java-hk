package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

public class ContentLoadingProgressBar extends ProgressBar {
  private static final int MIN_DELAY = 500;
  
  private static final int MIN_SHOW_TIME = 500;
  
  private final Runnable mDelayedHide = new Runnable() {
      final ContentLoadingProgressBar this$0;
      
      public void run() {
        ContentLoadingProgressBar.this.mPostedHide = false;
        ContentLoadingProgressBar.this.mStartTime = -1L;
        ContentLoadingProgressBar.this.setVisibility(8);
      }
    };
  
  private final Runnable mDelayedShow = new Runnable() {
      final ContentLoadingProgressBar this$0;
      
      public void run() {
        ContentLoadingProgressBar.this.mPostedShow = false;
        if (!ContentLoadingProgressBar.this.mDismissed) {
          ContentLoadingProgressBar.this.mStartTime = System.currentTimeMillis();
          ContentLoadingProgressBar.this.setVisibility(0);
        } 
      }
    };
  
  boolean mDismissed = false;
  
  boolean mPostedHide = false;
  
  boolean mPostedShow = false;
  
  long mStartTime = -1L;
  
  public ContentLoadingProgressBar(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public ContentLoadingProgressBar(Context paramContext, AttributeSet paramAttributeSet) {
    super(paramContext, paramAttributeSet, 0);
  }
  
  private void removeCallbacks() {
    removeCallbacks(this.mDelayedHide);
    removeCallbacks(this.mDelayedShow);
  }
  
  public void hide() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: iconst_1
    //   4: putfield mDismissed : Z
    //   7: aload_0
    //   8: aload_0
    //   9: getfield mDelayedShow : Ljava/lang/Runnable;
    //   12: invokevirtual removeCallbacks : (Ljava/lang/Runnable;)Z
    //   15: pop
    //   16: aload_0
    //   17: iconst_0
    //   18: putfield mPostedShow : Z
    //   21: invokestatic currentTimeMillis : ()J
    //   24: lstore_3
    //   25: aload_0
    //   26: getfield mStartTime : J
    //   29: lstore_1
    //   30: lload_3
    //   31: lload_1
    //   32: lsub
    //   33: lstore_3
    //   34: lload_3
    //   35: ldc2_w 500
    //   38: lcmp
    //   39: ifge -> 82
    //   42: lload_1
    //   43: ldc2_w -1
    //   46: lcmp
    //   47: ifne -> 53
    //   50: goto -> 82
    //   53: aload_0
    //   54: getfield mPostedHide : Z
    //   57: ifne -> 88
    //   60: aload_0
    //   61: aload_0
    //   62: getfield mDelayedHide : Ljava/lang/Runnable;
    //   65: ldc2_w 500
    //   68: lload_3
    //   69: lsub
    //   70: invokevirtual postDelayed : (Ljava/lang/Runnable;J)Z
    //   73: pop
    //   74: aload_0
    //   75: iconst_1
    //   76: putfield mPostedHide : Z
    //   79: goto -> 88
    //   82: aload_0
    //   83: bipush #8
    //   85: invokevirtual setVisibility : (I)V
    //   88: aload_0
    //   89: monitorexit
    //   90: return
    //   91: astore #5
    //   93: aload_0
    //   94: monitorexit
    //   95: aload #5
    //   97: athrow
    // Exception table:
    //   from	to	target	type
    //   2	30	91	finally
    //   53	79	91	finally
    //   82	88	91	finally
  }
  
  public void onAttachedToWindow() {
    super.onAttachedToWindow();
    removeCallbacks();
  }
  
  public void onDetachedFromWindow() {
    super.onDetachedFromWindow();
    removeCallbacks();
  }
  
  public void show() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: ldc2_w -1
    //   6: putfield mStartTime : J
    //   9: aload_0
    //   10: iconst_0
    //   11: putfield mDismissed : Z
    //   14: aload_0
    //   15: aload_0
    //   16: getfield mDelayedHide : Ljava/lang/Runnable;
    //   19: invokevirtual removeCallbacks : (Ljava/lang/Runnable;)Z
    //   22: pop
    //   23: aload_0
    //   24: iconst_0
    //   25: putfield mPostedHide : Z
    //   28: aload_0
    //   29: getfield mPostedShow : Z
    //   32: ifne -> 52
    //   35: aload_0
    //   36: aload_0
    //   37: getfield mDelayedShow : Ljava/lang/Runnable;
    //   40: ldc2_w 500
    //   43: invokevirtual postDelayed : (Ljava/lang/Runnable;J)Z
    //   46: pop
    //   47: aload_0
    //   48: iconst_1
    //   49: putfield mPostedShow : Z
    //   52: aload_0
    //   53: monitorexit
    //   54: return
    //   55: astore_1
    //   56: aload_0
    //   57: monitorexit
    //   58: aload_1
    //   59: athrow
    // Exception table:
    //   from	to	target	type
    //   2	52	55	finally
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\core\widget\ContentLoadingProgressBar.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */