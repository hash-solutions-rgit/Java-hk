package com.yanzhenjie.recyclerview.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import com.yanzhenjie.recyclerview.x.R;

public class DefaultLoadMoreView extends LinearLayout implements SwipeRecyclerView.LoadMoreView, View.OnClickListener {
  private SwipeRecyclerView.LoadMoreListener mLoadMoreListener;
  
  private ProgressBar mProgressBar;
  
  private TextView mTvMessage;
  
  public DefaultLoadMoreView(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public DefaultLoadMoreView(Context paramContext, AttributeSet paramAttributeSet) {
    super(paramContext, paramAttributeSet);
    setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
    setGravity(17);
    setVisibility(8);
    setMinimumHeight((int)(((getResources().getDisplayMetrics()).density * 60.0F) + 0.5D));
    inflate(getContext(), R.layout.x_recycler_view_load_more, (ViewGroup)this);
    this.mProgressBar = (ProgressBar)findViewById(R.id.progress_bar);
    this.mTvMessage = (TextView)findViewById(R.id.tv_load_more_message);
    setOnClickListener(this);
  }
  
  public void onClick(View paramView) {
    SwipeRecyclerView.LoadMoreListener loadMoreListener = this.mLoadMoreListener;
    if (loadMoreListener != null)
      loadMoreListener.onLoadMore(); 
  }
  
  public void onLoadError(int paramInt, String paramString) {
    setVisibility(0);
    this.mProgressBar.setVisibility(8);
    this.mTvMessage.setVisibility(0);
    TextView textView = this.mTvMessage;
    String str = paramString;
    if (TextUtils.isEmpty(paramString))
      str = getContext().getString(R.string.x_recycler_load_error); 
    textView.setText(str);
  }
  
  public void onLoadFinish(boolean paramBoolean1, boolean paramBoolean2) {
    if (!paramBoolean2) {
      setVisibility(0);
      if (paramBoolean1) {
        this.mProgressBar.setVisibility(8);
        this.mTvMessage.setVisibility(0);
        this.mTvMessage.setText(R.string.x_recycler_data_empty);
      } else {
        this.mProgressBar.setVisibility(8);
        this.mTvMessage.setVisibility(0);
        this.mTvMessage.setText(R.string.x_recycler_more_not);
      } 
    } else {
      setVisibility(4);
    } 
  }
  
  public void onLoading() {
    setVisibility(0);
    this.mProgressBar.setVisibility(0);
    this.mTvMessage.setVisibility(0);
    this.mTvMessage.setText(R.string.x_recycler_load_more_message);
  }
  
  public void onWaitToLoadMore(SwipeRecyclerView.LoadMoreListener paramLoadMoreListener) {
    this.mLoadMoreListener = paramLoadMoreListener;
    setVisibility(0);
    this.mProgressBar.setVisibility(8);
    this.mTvMessage.setVisibility(0);
    this.mTvMessage.setText(R.string.x_recycler_click_load_more);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\widget\DefaultLoadMoreView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */