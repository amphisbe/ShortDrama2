package com.drake.brv;

import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.listener.OnBindViewHolderListener;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.smartdigimkt.q0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tR\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"com/drake/brv/PageRefreshLayout$onBindViewHolderListener$1", "Lcom/drake/brv/listener/OnBindViewHolderListener;", "onBindViewHolder", "", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "adapter", "Lcom/drake/brv/BindingAdapter;", "holder", "Lcom/drake/brv/BindingAdapter$BindingViewHolder;", b.b0, "", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PageRefreshLayout$onBindViewHolderListener$1 implements OnBindViewHolderListener {
    final /* synthetic */ PageRefreshLayout this$0;

    public PageRefreshLayout$onBindViewHolderListener$1(PageRefreshLayout pageRefreshLayout) {
        this.this$0 = pageRefreshLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onBindViewHolder$lambda-0, reason: not valid java name */
    public static final void m4340onBindViewHolder$lambda0(PageRefreshLayout this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getState() == RefreshState.None) {
            this$0.notifyStateChanged(RefreshState.Loading);
            this$0.onLoadMore(this$0);
        }
    }

    @Override // com.drake.brv.listener.OnBindViewHolderListener
    public void onBindViewHolder(@NotNull RecyclerView rv, @NotNull BindingAdapter adapter, @NotNull BindingAdapter.BindingViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!((SmartRefreshLayout) this.this$0).mEnableLoadMore || ((SmartRefreshLayout) this.this$0).mFooterNoMoreData || rv.getScrollState() == 0 || this.this$0.getPreloadIndex() == -1 || adapter.getItemCount() - this.this$0.getPreloadIndex() > position) {
            return;
        }
        final PageRefreshLayout pageRefreshLayout = this.this$0;
        pageRefreshLayout.post(new Runnable() { // from class: com.drake.brv.iI丨LLL1
            @Override // java.lang.Runnable
            public final void run() {
                PageRefreshLayout$onBindViewHolderListener$1.m4340onBindViewHolder$lambda0(pageRefreshLayout);
            }
        });
    }
}
