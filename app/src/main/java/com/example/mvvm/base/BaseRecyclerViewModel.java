package com.example.mvvm.base;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.MutableLiveData;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0014J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/example/mvvm/base/BaseRecyclerViewModel;", "Lcom/example/mvvm/base/BaseViewModel;", "<init>", "()V", "refreshState", "Landroidx/lifecycle/MutableLiveData;", "", "getRefreshState", "()Landroidx/lifecycle/MutableLiveData;", "loadMoreStatus", "Lcom/chad/library/adapter/base/loadmore/LoadMoreStatus;", "getLoadMoreStatus", "onError", "", "setRefreshState", TypedValues.Custom.S_BOOLEAN, "setLoadMoreStatus", "loadMoreStart", "setDataState", "value", "Lcom/example/mvvm/base/DataState;", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseRecyclerViewModel extends BaseViewModel {

    @NotNull
    private final MutableLiveData<Boolean> refreshState = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<LoadMoreStatus> loadMoreStatus = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<LoadMoreStatus> getLoadMoreStatus() {
        return this.loadMoreStatus;
    }

    @NotNull
    public final MutableLiveData<Boolean> getRefreshState() {
        return this.refreshState;
    }

    public final void loadMoreStart() {
        this.loadMoreStatus.setValue(LoadMoreStatus.Loading);
    }

    public final void setDataState(@NotNull DataState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getVmDataState().setValue(value);
    }

    public final void setLoadMoreStatus(boolean z) {
        this.loadMoreStatus.setValue(z ? LoadMoreStatus.Complete : LoadMoreStatus.End);
    }

    public final void setRefreshState(boolean z) {
        this.refreshState.setValue(Boolean.valueOf(z));
    }

    @Override // com.example.mvvm.base.BaseViewModel
    public void onError() {
        super.onError();
        this.refreshState.setValue(Boolean.FALSE);
        this.loadMoreStatus.setValue(LoadMoreStatus.Fail);
    }
}
