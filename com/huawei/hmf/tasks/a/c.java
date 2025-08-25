package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.CancellationToken;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.OnTokenCanceledListener;

public final class c extends CancellationToken {
  public g<Void> a = new g<Void>();
  
  public final boolean isCancellationRequested() {
    return this.a.isComplete();
  }
  
  public final CancellationToken onCanceledRequested(OnTokenCanceledListener paramOnTokenCanceledListener) {
    this.a.addOnSuccessListener(new OnSuccessListener<Void>(this, paramOnTokenCanceledListener) {
          final OnTokenCanceledListener a;
          
          final c b;
        });
    return this;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\a\c.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */