package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;

class GhostViewHolder extends FrameLayout {
  private boolean mAttached;
  
  private ViewGroup mParent;
  
  GhostViewHolder(ViewGroup paramViewGroup) {
    super(paramViewGroup.getContext());
    setClipChildren(false);
    this.mParent = paramViewGroup;
    paramViewGroup.setTag(R.id.ghost_view_holder, this);
    ViewGroupUtils.getOverlay(this.mParent).add((View)this);
    this.mAttached = true;
  }
  
  static GhostViewHolder getHolder(ViewGroup paramViewGroup) {
    return (GhostViewHolder)paramViewGroup.getTag(R.id.ghost_view_holder);
  }
  
  private int getInsertIndex(ArrayList<View> paramArrayList) {
    ArrayList<View> arrayList = new ArrayList();
    int i = getChildCount() - 1;
    int j = 0;
    while (j <= i) {
      int k = (j + i) / 2;
      getParents(((GhostViewPort)getChildAt(k)).mView, arrayList);
      if (isOnTop(paramArrayList, arrayList)) {
        j = k + 1;
      } else {
        i = k - 1;
      } 
      arrayList.clear();
    } 
    return j;
  }
  
  private static void getParents(View paramView, ArrayList<View> paramArrayList) {
    ViewParent viewParent = paramView.getParent();
    if (viewParent instanceof ViewGroup)
      getParents((View)viewParent, paramArrayList); 
    paramArrayList.add(paramView);
  }
  
  private static boolean isOnTop(View paramView1, View paramView2) {
    // Byte code:
    //   0: aload_0
    //   1: invokevirtual getParent : ()Landroid/view/ViewParent;
    //   4: checkcast android/view/ViewGroup
    //   7: astore #7
    //   9: aload #7
    //   11: invokevirtual getChildCount : ()I
    //   14: istore_3
    //   15: getstatic android/os/Build$VERSION.SDK_INT : I
    //   18: istore_2
    //   19: iconst_0
    //   20: istore #4
    //   22: iconst_0
    //   23: istore #5
    //   25: iload_2
    //   26: bipush #21
    //   28: if_icmplt -> 65
    //   31: aload_0
    //   32: invokevirtual getZ : ()F
    //   35: aload_1
    //   36: invokevirtual getZ : ()F
    //   39: fcmpl
    //   40: ifeq -> 65
    //   43: iload #5
    //   45: istore #4
    //   47: aload_0
    //   48: invokevirtual getZ : ()F
    //   51: aload_1
    //   52: invokevirtual getZ : ()F
    //   55: fcmpl
    //   56: ifle -> 62
    //   59: iconst_1
    //   60: istore #4
    //   62: iload #4
    //   64: ireturn
    //   65: iconst_0
    //   66: istore_2
    //   67: iload_2
    //   68: iload_3
    //   69: if_icmpge -> 109
    //   72: aload #7
    //   74: aload #7
    //   76: iload_2
    //   77: invokestatic getChildDrawingOrder : (Landroid/view/ViewGroup;I)I
    //   80: invokevirtual getChildAt : (I)Landroid/view/View;
    //   83: astore #6
    //   85: aload #6
    //   87: aload_0
    //   88: if_acmpne -> 94
    //   91: goto -> 112
    //   94: aload #6
    //   96: aload_1
    //   97: if_acmpne -> 103
    //   100: goto -> 109
    //   103: iinc #2, 1
    //   106: goto -> 67
    //   109: iconst_1
    //   110: istore #4
    //   112: iload #4
    //   114: ireturn
  }
  
  private static boolean isOnTop(ArrayList<View> paramArrayList1, ArrayList<View> paramArrayList2) {
    boolean bool = paramArrayList1.isEmpty();
    boolean bool2 = true;
    boolean bool1 = bool2;
    if (!bool) {
      bool1 = bool2;
      if (!paramArrayList2.isEmpty())
        if (paramArrayList1.get(0) != paramArrayList2.get(0)) {
          bool1 = bool2;
        } else {
          int i = Math.min(paramArrayList1.size(), paramArrayList2.size());
          for (byte b = 1; b < i; b++) {
            View view2 = paramArrayList1.get(b);
            View view1 = paramArrayList2.get(b);
            if (view2 != view1)
              return isOnTop(view2, view1); 
          } 
          if (paramArrayList2.size() == i) {
            bool1 = bool2;
          } else {
            bool1 = false;
          } 
        }  
    } 
    return bool1;
  }
  
  void addGhostView(GhostViewPort paramGhostViewPort) {
    ArrayList<View> arrayList = new ArrayList();
    getParents(paramGhostViewPort.mView, arrayList);
    int i = getInsertIndex(arrayList);
    if (i < 0 || i >= getChildCount()) {
      addView((View)paramGhostViewPort);
      return;
    } 
    addView((View)paramGhostViewPort, i);
  }
  
  public void onViewAdded(View paramView) {
    if (this.mAttached) {
      super.onViewAdded(paramView);
      return;
    } 
    throw new IllegalStateException("This GhostViewHolder is detached!");
  }
  
  public void onViewRemoved(View paramView) {
    super.onViewRemoved(paramView);
    if ((getChildCount() == 1 && getChildAt(0) == paramView) || getChildCount() == 0) {
      this.mParent.setTag(R.id.ghost_view_holder, null);
      ViewGroupUtils.getOverlay(this.mParent).remove((View)this);
      this.mAttached = false;
    } 
  }
  
  void popToOverlayTop() {
    if (this.mAttached) {
      ViewGroupUtils.getOverlay(this.mParent).remove((View)this);
      ViewGroupUtils.getOverlay(this.mParent).add((View)this);
      return;
    } 
    throw new IllegalStateException("This GhostViewHolder is detached!");
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\transition\GhostViewHolder.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */