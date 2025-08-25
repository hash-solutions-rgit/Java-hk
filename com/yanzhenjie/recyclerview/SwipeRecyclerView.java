package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.yanzhenjie.recyclerview.touch.DefaultItemTouchHelper;
import com.yanzhenjie.recyclerview.touch.OnItemMoveListener;
import com.yanzhenjie.recyclerview.touch.OnItemMovementListener;
import com.yanzhenjie.recyclerview.touch.OnItemStateChangedListener;
import com.yanzhenjie.recyclerview.widget.DefaultLoadMoreView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

public class SwipeRecyclerView extends RecyclerView {
  private static final int INVALID_POSITION = -1;
  
  public static final int LEFT_DIRECTION = 1;
  
  public static final int RIGHT_DIRECTION = -1;
  
  private boolean allowSwipeDelete;
  
  private boolean isAutoLoadMore = true;
  
  private boolean isLoadError = false;
  
  private boolean isLoadMore = false;
  
  private RecyclerView.AdapterDataObserver mAdapterDataObserver = new RecyclerView.AdapterDataObserver() {
      final SwipeRecyclerView this$0;
      
      public void onChanged() {
        SwipeRecyclerView.this.mAdapterWrapper.notifyDataSetChanged();
      }
      
      public void onItemRangeChanged(int param1Int1, int param1Int2) {
        int i = SwipeRecyclerView.this.getHeaderCount();
        SwipeRecyclerView.this.mAdapterWrapper.notifyItemRangeChanged(param1Int1 + i, param1Int2);
      }
      
      public void onItemRangeChanged(int param1Int1, int param1Int2, Object param1Object) {
        int i = SwipeRecyclerView.this.getHeaderCount();
        SwipeRecyclerView.this.mAdapterWrapper.notifyItemRangeChanged(param1Int1 + i, param1Int2, param1Object);
      }
      
      public void onItemRangeInserted(int param1Int1, int param1Int2) {
        int i = SwipeRecyclerView.this.getHeaderCount();
        SwipeRecyclerView.this.mAdapterWrapper.notifyItemRangeInserted(param1Int1 + i, param1Int2);
      }
      
      public void onItemRangeMoved(int param1Int1, int param1Int2, int param1Int3) {
        int i = SwipeRecyclerView.this.getHeaderCount();
        param1Int3 = SwipeRecyclerView.this.getHeaderCount();
        SwipeRecyclerView.this.mAdapterWrapper.notifyItemMoved(param1Int1 + i, param1Int2 + param1Int3);
      }
      
      public void onItemRangeRemoved(int param1Int1, int param1Int2) {
        int i = SwipeRecyclerView.this.getHeaderCount();
        SwipeRecyclerView.this.mAdapterWrapper.notifyItemRangeRemoved(param1Int1 + i, param1Int2);
      }
    };
  
  private AdapterWrapper mAdapterWrapper;
  
  private boolean mDataEmpty = true;
  
  private List<Integer> mDisableSwipeItemMenuList = new ArrayList<Integer>();
  
  private int mDownX;
  
  private int mDownY;
  
  private List<View> mFooterViewList = new ArrayList<View>();
  
  private boolean mHasMore = false;
  
  private List<View> mHeaderViewList = new ArrayList<View>();
  
  private DefaultItemTouchHelper mItemTouchHelper;
  
  private LoadMoreListener mLoadMoreListener;
  
  private LoadMoreView mLoadMoreView;
  
  protected SwipeMenuLayout mOldSwipedLayout;
  
  protected int mOldTouchedPosition = -1;
  
  private OnItemClickListener mOnItemClickListener;
  
  private OnItemLongClickListener mOnItemLongClickListener;
  
  private OnItemMenuClickListener mOnItemMenuClickListener;
  
  protected int mScaleTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
  
  private int mScrollState = -1;
  
  private boolean mSwipeItemMenuEnable = true;
  
  private SwipeMenuCreator mSwipeMenuCreator;
  
  public SwipeRecyclerView(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public SwipeRecyclerView(Context paramContext, AttributeSet paramAttributeSet) {
    this(paramContext, paramAttributeSet, 0);
  }
  
  public SwipeRecyclerView(Context paramContext, AttributeSet paramAttributeSet, int paramInt) {
    super(paramContext, paramAttributeSet, paramInt);
  }
  
  private void checkAdapterExist(String paramString) {
    if (this.mAdapterWrapper == null)
      return; 
    throw new IllegalStateException(paramString);
  }
  
  private void dispatchLoadMore() {
    if (this.isLoadError)
      return; 
    if (!this.isAutoLoadMore) {
      LoadMoreView loadMoreView = this.mLoadMoreView;
      if (loadMoreView != null)
        loadMoreView.onWaitToLoadMore(this.mLoadMoreListener); 
    } else if (!this.isLoadMore && !this.mDataEmpty && this.mHasMore) {
      this.isLoadMore = true;
      LoadMoreView loadMoreView = this.mLoadMoreView;
      if (loadMoreView != null)
        loadMoreView.onLoading(); 
      LoadMoreListener loadMoreListener = this.mLoadMoreListener;
      if (loadMoreListener != null)
        loadMoreListener.onLoadMore(); 
    } 
  }
  
  private View getSwipeMenuView(View paramView) {
    if (paramView instanceof SwipeMenuLayout)
      return paramView; 
    ArrayList<View> arrayList = new ArrayList();
    arrayList.add(paramView);
    while (!arrayList.isEmpty()) {
      byte b = 0;
      View view = arrayList.remove(0);
      if (!(view instanceof ViewGroup))
        continue; 
      if (view instanceof SwipeMenuLayout)
        return view; 
      ViewGroup viewGroup = (ViewGroup)view;
      int i = viewGroup.getChildCount();
      while (b < i) {
        arrayList.add(viewGroup.getChildAt(b));
        b++;
      } 
    } 
    return paramView;
  }
  
  private boolean handleUnDown(int paramInt1, int paramInt2, boolean paramBoolean) {
    paramInt1 = this.mDownX - paramInt1;
    paramInt2 = this.mDownY - paramInt2;
    return (Math.abs(paramInt1) > this.mScaleTouchSlop && Math.abs(paramInt1) > Math.abs(paramInt2)) ? false : ((Math.abs(paramInt2) < this.mScaleTouchSlop && Math.abs(paramInt1) < this.mScaleTouchSlop) ? false : paramBoolean);
  }
  
  private void initializeItemTouchHelper() {
    if (this.mItemTouchHelper == null) {
      DefaultItemTouchHelper defaultItemTouchHelper = new DefaultItemTouchHelper();
      this.mItemTouchHelper = defaultItemTouchHelper;
      defaultItemTouchHelper.attachToRecyclerView(this);
    } 
  }
  
  public void addFooterView(View paramView) {
    this.mFooterViewList.add(paramView);
    AdapterWrapper adapterWrapper = this.mAdapterWrapper;
    if (adapterWrapper != null)
      adapterWrapper.addFooterViewAndNotify(paramView); 
  }
  
  public void addHeaderView(View paramView) {
    this.mHeaderViewList.add(paramView);
    AdapterWrapper adapterWrapper = this.mAdapterWrapper;
    if (adapterWrapper != null)
      adapterWrapper.addHeaderViewAndNotify(paramView); 
  }
  
  public int getFooterCount() {
    AdapterWrapper adapterWrapper = this.mAdapterWrapper;
    return (adapterWrapper == null) ? 0 : adapterWrapper.getFooterCount();
  }
  
  public int getHeaderCount() {
    AdapterWrapper adapterWrapper = this.mAdapterWrapper;
    return (adapterWrapper == null) ? 0 : adapterWrapper.getHeaderCount();
  }
  
  public int getItemViewType(int paramInt) {
    AdapterWrapper adapterWrapper = this.mAdapterWrapper;
    return (adapterWrapper == null) ? 0 : adapterWrapper.getItemViewType(paramInt);
  }
  
  public RecyclerView.Adapter getOriginAdapter() {
    AdapterWrapper adapterWrapper = this.mAdapterWrapper;
    return (adapterWrapper == null) ? null : adapterWrapper.getOriginAdapter();
  }
  
  public boolean isItemViewSwipeEnabled() {
    initializeItemTouchHelper();
    return this.mItemTouchHelper.isItemViewSwipeEnabled();
  }
  
  public boolean isLongPressDragEnabled() {
    initializeItemTouchHelper();
    return this.mItemTouchHelper.isLongPressDragEnabled();
  }
  
  public boolean isSwipeItemMenuEnabled() {
    return this.mSwipeItemMenuEnable;
  }
  
  public boolean isSwipeItemMenuEnabled(int paramInt) {
    return this.mDisableSwipeItemMenuList.contains(Integer.valueOf(paramInt)) ^ true;
  }
  
  public void loadMoreError(int paramInt, String paramString) {
    this.isLoadMore = false;
    this.isLoadError = true;
    LoadMoreView loadMoreView = this.mLoadMoreView;
    if (loadMoreView != null)
      loadMoreView.onLoadError(paramInt, paramString); 
  }
  
  public final void loadMoreFinish(boolean paramBoolean1, boolean paramBoolean2) {
    this.isLoadMore = false;
    this.isLoadError = false;
    this.mDataEmpty = paramBoolean1;
    this.mHasMore = paramBoolean2;
    LoadMoreView loadMoreView = this.mLoadMoreView;
    if (loadMoreView != null)
      loadMoreView.onLoadFinish(paramBoolean1, paramBoolean2); 
  }
  
  public boolean onInterceptTouchEvent(MotionEvent paramMotionEvent) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: invokespecial onInterceptTouchEvent : (Landroid/view/MotionEvent;)Z
    //   5: istore #7
    //   7: iload #7
    //   9: istore #6
    //   11: aload_0
    //   12: getfield allowSwipeDelete : Z
    //   15: ifne -> 449
    //   18: aload_0
    //   19: getfield mSwipeMenuCreator : Lcom/yanzhenjie/recyclerview/SwipeMenuCreator;
    //   22: ifnonnull -> 32
    //   25: iload #7
    //   27: istore #6
    //   29: goto -> 449
    //   32: aload_1
    //   33: invokevirtual getPointerCount : ()I
    //   36: istore_2
    //   37: iconst_1
    //   38: istore #8
    //   40: iload_2
    //   41: iconst_1
    //   42: if_icmple -> 47
    //   45: iconst_1
    //   46: ireturn
    //   47: aload_1
    //   48: invokevirtual getAction : ()I
    //   51: istore_2
    //   52: aload_1
    //   53: invokevirtual getX : ()F
    //   56: f2i
    //   57: istore #5
    //   59: aload_1
    //   60: invokevirtual getY : ()F
    //   63: f2i
    //   64: istore #4
    //   66: aload_0
    //   67: aload_0
    //   68: iload #5
    //   70: i2f
    //   71: iload #4
    //   73: i2f
    //   74: invokevirtual findChildViewUnder : (FF)Landroid/view/View;
    //   77: invokevirtual getChildAdapterPosition : (Landroid/view/View;)I
    //   80: istore_3
    //   81: aload_0
    //   82: iload_3
    //   83: invokevirtual findViewHolderForAdapterPosition : (I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;
    //   86: astore_1
    //   87: aload_1
    //   88: ifnull -> 115
    //   91: aload_0
    //   92: aload_1
    //   93: getfield itemView : Landroid/view/View;
    //   96: invokespecial getSwipeMenuView : (Landroid/view/View;)Landroid/view/View;
    //   99: astore_1
    //   100: aload_1
    //   101: instanceof com/yanzhenjie/recyclerview/SwipeMenuLayout
    //   104: ifeq -> 115
    //   107: aload_1
    //   108: checkcast com/yanzhenjie/recyclerview/SwipeMenuLayout
    //   111: astore_1
    //   112: goto -> 117
    //   115: aconst_null
    //   116: astore_1
    //   117: aload_0
    //   118: getfield mSwipeItemMenuEnable : Z
    //   121: ifeq -> 146
    //   124: aload_0
    //   125: getfield mDisableSwipeItemMenuList : Ljava/util/List;
    //   128: iload_3
    //   129: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   132: invokeinterface contains : (Ljava/lang/Object;)Z
    //   137: ifne -> 146
    //   140: iconst_1
    //   141: istore #6
    //   143: goto -> 149
    //   146: iconst_0
    //   147: istore #6
    //   149: aload_1
    //   150: ifnull -> 159
    //   153: aload_1
    //   154: iload #6
    //   156: invokevirtual setSwipeEnable : (Z)V
    //   159: iload #6
    //   161: ifne -> 167
    //   164: iload #7
    //   166: ireturn
    //   167: iload_2
    //   168: ifeq -> 350
    //   171: iload #7
    //   173: istore #6
    //   175: iload_2
    //   176: iconst_1
    //   177: if_icmpeq -> 335
    //   180: iload_2
    //   181: iconst_2
    //   182: if_icmpeq -> 201
    //   185: iload #7
    //   187: istore #6
    //   189: iload_2
    //   190: iconst_3
    //   191: if_icmpeq -> 335
    //   194: iload #7
    //   196: istore #6
    //   198: goto -> 449
    //   201: aload_0
    //   202: iload #5
    //   204: iload #4
    //   206: iload #7
    //   208: invokespecial handleUnDown : (IIZ)Z
    //   211: istore #6
    //   213: aload_0
    //   214: getfield mOldSwipedLayout : Lcom/yanzhenjie/recyclerview/SwipeMenuLayout;
    //   217: ifnonnull -> 223
    //   220: goto -> 449
    //   223: aload_0
    //   224: invokevirtual getParent : ()Landroid/view/ViewParent;
    //   227: astore_1
    //   228: aload_1
    //   229: ifnonnull -> 235
    //   232: goto -> 449
    //   235: aload_0
    //   236: getfield mDownX : I
    //   239: iload #5
    //   241: isub
    //   242: istore_3
    //   243: iload_3
    //   244: ifle -> 272
    //   247: aload_0
    //   248: getfield mOldSwipedLayout : Lcom/yanzhenjie/recyclerview/SwipeMenuLayout;
    //   251: invokevirtual hasRightMenu : ()Z
    //   254: ifne -> 267
    //   257: aload_0
    //   258: getfield mOldSwipedLayout : Lcom/yanzhenjie/recyclerview/SwipeMenuLayout;
    //   261: invokevirtual isLeftCompleteOpen : ()Z
    //   264: ifeq -> 272
    //   267: iconst_1
    //   268: istore_2
    //   269: goto -> 274
    //   272: iconst_0
    //   273: istore_2
    //   274: iload_3
    //   275: ifge -> 303
    //   278: aload_0
    //   279: getfield mOldSwipedLayout : Lcom/yanzhenjie/recyclerview/SwipeMenuLayout;
    //   282: invokevirtual hasLeftMenu : ()Z
    //   285: ifne -> 298
    //   288: aload_0
    //   289: getfield mOldSwipedLayout : Lcom/yanzhenjie/recyclerview/SwipeMenuLayout;
    //   292: invokevirtual isRightCompleteOpen : ()Z
    //   295: ifeq -> 303
    //   298: iconst_1
    //   299: istore_3
    //   300: goto -> 305
    //   303: iconst_0
    //   304: istore_3
    //   305: iload #8
    //   307: istore #7
    //   309: iload_2
    //   310: ifne -> 327
    //   313: iload_3
    //   314: ifeq -> 324
    //   317: iload #8
    //   319: istore #7
    //   321: goto -> 327
    //   324: iconst_0
    //   325: istore #7
    //   327: aload_1
    //   328: iload #7
    //   330: invokeinterface requestDisallowInterceptTouchEvent : (Z)V
    //   335: aload_0
    //   336: iload #5
    //   338: iload #4
    //   340: iload #6
    //   342: invokespecial handleUnDown : (IIZ)Z
    //   345: istore #6
    //   347: goto -> 449
    //   350: aload_0
    //   351: iload #5
    //   353: putfield mDownX : I
    //   356: aload_0
    //   357: iload #4
    //   359: putfield mDownY : I
    //   362: iload_3
    //   363: aload_0
    //   364: getfield mOldTouchedPosition : I
    //   367: if_icmpeq -> 402
    //   370: aload_0
    //   371: getfield mOldSwipedLayout : Lcom/yanzhenjie/recyclerview/SwipeMenuLayout;
    //   374: astore #9
    //   376: aload #9
    //   378: ifnull -> 402
    //   381: aload #9
    //   383: invokevirtual isMenuOpen : ()Z
    //   386: ifeq -> 402
    //   389: aload_0
    //   390: getfield mOldSwipedLayout : Lcom/yanzhenjie/recyclerview/SwipeMenuLayout;
    //   393: invokevirtual smoothCloseMenu : ()V
    //   396: iconst_1
    //   397: istore #7
    //   399: goto -> 405
    //   402: iconst_0
    //   403: istore #7
    //   405: iload #7
    //   407: ifeq -> 427
    //   410: aload_0
    //   411: aconst_null
    //   412: putfield mOldSwipedLayout : Lcom/yanzhenjie/recyclerview/SwipeMenuLayout;
    //   415: aload_0
    //   416: iconst_m1
    //   417: putfield mOldTouchedPosition : I
    //   420: iload #7
    //   422: istore #6
    //   424: goto -> 449
    //   427: iload #7
    //   429: istore #6
    //   431: aload_1
    //   432: ifnull -> 449
    //   435: aload_0
    //   436: aload_1
    //   437: putfield mOldSwipedLayout : Lcom/yanzhenjie/recyclerview/SwipeMenuLayout;
    //   440: aload_0
    //   441: iload_3
    //   442: putfield mOldTouchedPosition : I
    //   445: iload #7
    //   447: istore #6
    //   449: iload #6
    //   451: ireturn
  }
  
  public void onScrollStateChanged(int paramInt) {
    this.mScrollState = paramInt;
  }
  
  public void onScrolled(int paramInt1, int paramInt2) {
    RecyclerView.LayoutManager layoutManager = getLayoutManager();
    if (layoutManager instanceof LinearLayoutManager) {
      LinearLayoutManager linearLayoutManager = (LinearLayoutManager)layoutManager;
      paramInt1 = layoutManager.getItemCount();
      if (paramInt1 <= 0)
        return; 
      if (paramInt1 == linearLayoutManager.findLastVisibleItemPosition() + 1) {
        paramInt1 = this.mScrollState;
        if (paramInt1 == 1 || paramInt1 == 2)
          dispatchLoadMore(); 
      } 
    } else if (layoutManager instanceof StaggeredGridLayoutManager) {
      StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager)layoutManager;
      paramInt1 = layoutManager.getItemCount();
      if (paramInt1 <= 0)
        return; 
      int[] arrayOfInt = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null);
      if (paramInt1 == arrayOfInt[arrayOfInt.length - 1] + 1) {
        paramInt1 = this.mScrollState;
        if (paramInt1 == 1 || paramInt1 == 2)
          dispatchLoadMore(); 
      } 
    } 
  }
  
  public boolean onTouchEvent(MotionEvent paramMotionEvent) {
    if (paramMotionEvent.getAction() == 2) {
      SwipeMenuLayout swipeMenuLayout = this.mOldSwipedLayout;
      if (swipeMenuLayout != null && swipeMenuLayout.isMenuOpen())
        this.mOldSwipedLayout.smoothCloseMenu(); 
    } 
    return super.onTouchEvent(paramMotionEvent);
  }
  
  public void removeFooterView(View paramView) {
    this.mFooterViewList.remove(paramView);
    AdapterWrapper adapterWrapper = this.mAdapterWrapper;
    if (adapterWrapper != null)
      adapterWrapper.removeFooterViewAndNotify(paramView); 
  }
  
  public void removeHeaderView(View paramView) {
    this.mHeaderViewList.remove(paramView);
    AdapterWrapper adapterWrapper = this.mAdapterWrapper;
    if (adapterWrapper != null)
      adapterWrapper.removeHeaderViewAndNotify(paramView); 
  }
  
  public void setAdapter(RecyclerView.Adapter paramAdapter) {
    AdapterWrapper adapterWrapper = this.mAdapterWrapper;
    if (adapterWrapper != null)
      adapterWrapper.getOriginAdapter().unregisterAdapterDataObserver(this.mAdapterDataObserver); 
    if (paramAdapter == null) {
      this.mAdapterWrapper = null;
    } else {
      paramAdapter.registerAdapterDataObserver(this.mAdapterDataObserver);
      paramAdapter = new AdapterWrapper(getContext(), paramAdapter);
      this.mAdapterWrapper = (AdapterWrapper)paramAdapter;
      paramAdapter.setOnItemClickListener(this.mOnItemClickListener);
      this.mAdapterWrapper.setOnItemLongClickListener(this.mOnItemLongClickListener);
      this.mAdapterWrapper.setSwipeMenuCreator(this.mSwipeMenuCreator);
      this.mAdapterWrapper.setOnItemMenuClickListener(this.mOnItemMenuClickListener);
      if (this.mHeaderViewList.size() > 0)
        for (View view : this.mHeaderViewList)
          this.mAdapterWrapper.addHeaderView(view);  
      if (this.mFooterViewList.size() > 0)
        for (View view : this.mFooterViewList)
          this.mAdapterWrapper.addFooterView(view);  
    } 
    super.setAdapter(this.mAdapterWrapper);
  }
  
  public void setAutoLoadMore(boolean paramBoolean) {
    this.isAutoLoadMore = paramBoolean;
  }
  
  public void setItemViewSwipeEnabled(boolean paramBoolean) {
    initializeItemTouchHelper();
    this.allowSwipeDelete = paramBoolean;
    this.mItemTouchHelper.setItemViewSwipeEnabled(paramBoolean);
  }
  
  public void setLayoutManager(RecyclerView.LayoutManager paramLayoutManager) {
    if (paramLayoutManager instanceof GridLayoutManager) {
      final GridLayoutManager gridLayoutManager = (GridLayoutManager)paramLayoutManager;
      gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            final SwipeRecyclerView this$0;
            
            final GridLayoutManager val$gridLayoutManager;
            
            final GridLayoutManager.SpanSizeLookup val$spanSizeLookupHolder;
            
            public int getSpanSize(int param1Int) {
              if (SwipeRecyclerView.this.mAdapterWrapper.isHeader(param1Int) || SwipeRecyclerView.this.mAdapterWrapper.isFooter(param1Int))
                return gridLayoutManager.getSpanCount(); 
              GridLayoutManager.SpanSizeLookup spanSizeLookup = spanSizeLookupHolder;
              return (spanSizeLookup != null) ? spanSizeLookup.getSpanSize(param1Int - SwipeRecyclerView.this.getHeaderCount()) : 1;
            }
          });
    } 
    super.setLayoutManager(paramLayoutManager);
  }
  
  public void setLoadMoreListener(LoadMoreListener paramLoadMoreListener) {
    this.mLoadMoreListener = paramLoadMoreListener;
  }
  
  public void setLoadMoreView(LoadMoreView paramLoadMoreView) {
    this.mLoadMoreView = paramLoadMoreView;
  }
  
  public void setLongPressDragEnabled(boolean paramBoolean) {
    initializeItemTouchHelper();
    this.mItemTouchHelper.setLongPressDragEnabled(paramBoolean);
  }
  
  public void setOnItemClickListener(OnItemClickListener paramOnItemClickListener) {
    if (paramOnItemClickListener == null)
      return; 
    checkAdapterExist("Cannot set item click listener, setAdapter has already been called.");
    this.mOnItemClickListener = new ItemClickListener(this, paramOnItemClickListener);
  }
  
  public void setOnItemLongClickListener(OnItemLongClickListener paramOnItemLongClickListener) {
    if (paramOnItemLongClickListener == null)
      return; 
    checkAdapterExist("Cannot set item long click listener, setAdapter has already been called.");
    this.mOnItemLongClickListener = new ItemLongClickListener(this, paramOnItemLongClickListener);
  }
  
  public void setOnItemMenuClickListener(OnItemMenuClickListener paramOnItemMenuClickListener) {
    if (paramOnItemMenuClickListener == null)
      return; 
    checkAdapterExist("Cannot set menu item click listener, setAdapter has already been called.");
    this.mOnItemMenuClickListener = new ItemMenuClickListener(this, paramOnItemMenuClickListener);
  }
  
  public void setOnItemMoveListener(OnItemMoveListener paramOnItemMoveListener) {
    initializeItemTouchHelper();
    this.mItemTouchHelper.setOnItemMoveListener(paramOnItemMoveListener);
  }
  
  public void setOnItemMovementListener(OnItemMovementListener paramOnItemMovementListener) {
    initializeItemTouchHelper();
    this.mItemTouchHelper.setOnItemMovementListener(paramOnItemMovementListener);
  }
  
  public void setOnItemStateChangedListener(OnItemStateChangedListener paramOnItemStateChangedListener) {
    initializeItemTouchHelper();
    this.mItemTouchHelper.setOnItemStateChangedListener(paramOnItemStateChangedListener);
  }
  
  public void setSwipeItemMenuEnabled(int paramInt, boolean paramBoolean) {
    if (paramBoolean) {
      if (this.mDisableSwipeItemMenuList.contains(Integer.valueOf(paramInt)))
        this.mDisableSwipeItemMenuList.remove(Integer.valueOf(paramInt)); 
    } else if (!this.mDisableSwipeItemMenuList.contains(Integer.valueOf(paramInt))) {
      this.mDisableSwipeItemMenuList.add(Integer.valueOf(paramInt));
    } 
  }
  
  public void setSwipeItemMenuEnabled(boolean paramBoolean) {
    this.mSwipeItemMenuEnable = paramBoolean;
  }
  
  public void setSwipeMenuCreator(SwipeMenuCreator paramSwipeMenuCreator) {
    if (paramSwipeMenuCreator == null)
      return; 
    checkAdapterExist("Cannot set menu creator, setAdapter has already been called.");
    this.mSwipeMenuCreator = paramSwipeMenuCreator;
  }
  
  public void smoothCloseMenu() {
    SwipeMenuLayout swipeMenuLayout = this.mOldSwipedLayout;
    if (swipeMenuLayout != null && swipeMenuLayout.isMenuOpen())
      this.mOldSwipedLayout.smoothCloseMenu(); 
  }
  
  public void smoothOpenLeftMenu(int paramInt) {
    smoothOpenMenu(paramInt, 1, 200);
  }
  
  public void smoothOpenLeftMenu(int paramInt1, int paramInt2) {
    smoothOpenMenu(paramInt1, 1, paramInt2);
  }
  
  public void smoothOpenMenu(int paramInt1, int paramInt2, int paramInt3) {
    SwipeMenuLayout swipeMenuLayout = this.mOldSwipedLayout;
    if (swipeMenuLayout != null && swipeMenuLayout.isMenuOpen())
      this.mOldSwipedLayout.smoothCloseMenu(); 
    paramInt1 += getHeaderCount();
    RecyclerView.ViewHolder viewHolder = findViewHolderForAdapterPosition(paramInt1);
    if (viewHolder != null) {
      View view = getSwipeMenuView(viewHolder.itemView);
      if (view instanceof SwipeMenuLayout) {
        SwipeMenuLayout swipeMenuLayout1 = (SwipeMenuLayout)view;
        this.mOldSwipedLayout = swipeMenuLayout1;
        if (paramInt2 == -1) {
          this.mOldTouchedPosition = paramInt1;
          swipeMenuLayout1.smoothOpenRightMenu(paramInt3);
        } else if (paramInt2 == 1) {
          this.mOldTouchedPosition = paramInt1;
          swipeMenuLayout1.smoothOpenLeftMenu(paramInt3);
        } 
      } 
    } 
  }
  
  public void smoothOpenRightMenu(int paramInt) {
    smoothOpenMenu(paramInt, -1, 200);
  }
  
  public void smoothOpenRightMenu(int paramInt1, int paramInt2) {
    smoothOpenMenu(paramInt1, -1, paramInt2);
  }
  
  public void startDrag(RecyclerView.ViewHolder paramViewHolder) {
    initializeItemTouchHelper();
    this.mItemTouchHelper.startDrag(paramViewHolder);
  }
  
  public void startSwipe(RecyclerView.ViewHolder paramViewHolder) {
    initializeItemTouchHelper();
    this.mItemTouchHelper.startSwipe(paramViewHolder);
  }
  
  public void useDefaultLoadMore() {
    DefaultLoadMoreView defaultLoadMoreView = new DefaultLoadMoreView(getContext());
    addFooterView((View)defaultLoadMoreView);
    setLoadMoreView((LoadMoreView)defaultLoadMoreView);
  }
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface DirectionMode {}
  
  private static class ItemClickListener implements OnItemClickListener {
    private OnItemClickListener mListener;
    
    private SwipeRecyclerView mRecyclerView;
    
    public ItemClickListener(SwipeRecyclerView param1SwipeRecyclerView, OnItemClickListener param1OnItemClickListener) {
      this.mRecyclerView = param1SwipeRecyclerView;
      this.mListener = param1OnItemClickListener;
    }
    
    public void onItemClick(View param1View, int param1Int) {
      param1Int -= this.mRecyclerView.getHeaderCount();
      if (param1Int >= 0)
        this.mListener.onItemClick(param1View, param1Int); 
    }
  }
  
  private static class ItemLongClickListener implements OnItemLongClickListener {
    private OnItemLongClickListener mListener;
    
    private SwipeRecyclerView mRecyclerView;
    
    public ItemLongClickListener(SwipeRecyclerView param1SwipeRecyclerView, OnItemLongClickListener param1OnItemLongClickListener) {
      this.mRecyclerView = param1SwipeRecyclerView;
      this.mListener = param1OnItemLongClickListener;
    }
    
    public void onItemLongClick(View param1View, int param1Int) {
      param1Int -= this.mRecyclerView.getHeaderCount();
      if (param1Int >= 0)
        this.mListener.onItemLongClick(param1View, param1Int); 
    }
  }
  
  private static class ItemMenuClickListener implements OnItemMenuClickListener {
    private OnItemMenuClickListener mListener;
    
    private SwipeRecyclerView mRecyclerView;
    
    public ItemMenuClickListener(SwipeRecyclerView param1SwipeRecyclerView, OnItemMenuClickListener param1OnItemMenuClickListener) {
      this.mRecyclerView = param1SwipeRecyclerView;
      this.mListener = param1OnItemMenuClickListener;
    }
    
    public void onItemClick(SwipeMenuBridge param1SwipeMenuBridge, int param1Int) {
      param1Int -= this.mRecyclerView.getHeaderCount();
      if (param1Int >= 0)
        this.mListener.onItemClick(param1SwipeMenuBridge, param1Int); 
    }
  }
  
  public static interface LoadMoreListener {
    void onLoadMore();
  }
  
  public static interface LoadMoreView {
    void onLoadError(int param1Int, String param1String);
    
    void onLoadFinish(boolean param1Boolean1, boolean param1Boolean2);
    
    void onLoading();
    
    void onWaitToLoadMore(SwipeRecyclerView.LoadMoreListener param1LoadMoreListener);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\SwipeRecyclerView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */