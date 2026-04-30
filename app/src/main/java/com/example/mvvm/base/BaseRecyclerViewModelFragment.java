package com.example.mvvm.base;

import androidx.annotation.CallSuper;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\tH&J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\rH\u0017J\b\u0010\u000e\u001a\u00020\rH\u0002¨\u0006\u000f"}, d2 = {"Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "VM", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/example/mvvm/base/BaseViewModelFragment;", "<init>", "()V", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "observe", "", "observeStatus", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseRecyclerViewModelFragment<VM extends BaseRecyclerViewModel, T extends ViewDataBinding> extends BaseViewModelFragment<VM, T> {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DataState.values().length];
            try {
                iArr[DataState.Loading.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DataState.ShowContent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DataState.Empty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DataState.Error.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[LoadMoreStatus.values().length];
            try {
                iArr2[LoadMoreStatus.Complete.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[LoadMoreStatus.Fail.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[LoadMoreStatus.End.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Nullable
    public abstract PageRefreshLayout getPageRefreshLayout();

    @Nullable
    public abstract RecyclerView getRecycleView();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeStatus$lambda$0(BaseRecyclerViewModelFragment baseRecyclerViewModelFragment, DataState dataState) {
        PageRefreshLayout pageRefreshLayout;
        RecyclerView recycleView;
        List<Object> models;
        PageRefreshLayout pageRefreshLayout2;
        int i = dataState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[dataState.ordinal()];
        if (i == 1) {
            RecyclerView recycleView2 = baseRecyclerViewModelFragment.getRecycleView();
            if (((recycleView2 != null ? RecyclerUtilsKt.getModels(recycleView2) : null) == null || ((recycleView = baseRecyclerViewModelFragment.getRecycleView()) != null && (models = RecyclerUtilsKt.getModels(recycleView)) != null && models.isEmpty())) && (pageRefreshLayout = baseRecyclerViewModelFragment.getPageRefreshLayout()) != null) {
                PageRefreshLayout.showLoading$default(pageRefreshLayout, null, false, 1, null);
            }
        } else if (i == 2) {
            PageRefreshLayout pageRefreshLayout3 = baseRecyclerViewModelFragment.getPageRefreshLayout();
            if (pageRefreshLayout3 != null) {
                PageRefreshLayout.showContent$default(pageRefreshLayout3, true, null, 2, null);
            }
        } else if (i == 3) {
            PageRefreshLayout pageRefreshLayout4 = baseRecyclerViewModelFragment.getPageRefreshLayout();
            if (pageRefreshLayout4 != null) {
                PageRefreshLayout.showEmpty$default(pageRefreshLayout4, null, 1, null);
            }
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            RecyclerView recycleView3 = baseRecyclerViewModelFragment.getRecycleView();
            if ((recycleView3 != null ? RecyclerUtilsKt.getModels(recycleView3) : null) == null && (pageRefreshLayout2 = baseRecyclerViewModelFragment.getPageRefreshLayout()) != null) {
                PageRefreshLayout.showError$default(pageRefreshLayout2, null, false, 3, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeStatus$lambda$1(BaseRecyclerViewModelFragment baseRecyclerViewModelFragment, LoadMoreStatus loadMoreStatus) {
        PageRefreshLayout pageRefreshLayout;
        int i = loadMoreStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$1[loadMoreStatus.ordinal()];
        if (i == 1) {
            PageRefreshLayout pageRefreshLayout2 = baseRecyclerViewModelFragment.getPageRefreshLayout();
            if (pageRefreshLayout2 != null) {
                pageRefreshLayout2.finishLoadMore(true);
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == 3 && (pageRefreshLayout = baseRecyclerViewModelFragment.getPageRefreshLayout()) != null) {
                pageRefreshLayout.setNoMoreData(true);
                return;
            }
            return;
        }
        PageRefreshLayout pageRefreshLayout3 = baseRecyclerViewModelFragment.getPageRefreshLayout();
        if (pageRefreshLayout3 != null) {
            pageRefreshLayout3.finishLoadMore(false);
        }
    }

    private final void observeStatus() {
        getMViewModel().getVmDataState().observe(getViewLifecycleOwner(), new BaseRecyclerViewModelFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.example.mvvm.base.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseRecyclerViewModelFragment.observeStatus$lambda$0(this.f4716ill, (DataState) obj);
            }
        }));
        getMViewModel().getLoadMoreStatus().observe(getViewLifecycleOwner(), new Observer() { // from class: com.example.mvvm.base.I丨iL
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaseRecyclerViewModelFragment.observeStatus$lambda$1(this.f25035IL1Iii, (LoadMoreStatus) obj);
            }
        });
        getMViewModel().getRefreshState().observe(getViewLifecycleOwner(), new BaseRecyclerViewModelFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.example.mvvm.base.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseRecyclerViewModelFragment.observeStatus$lambda$2(this.f4715ill, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeStatus$lambda$2(BaseRecyclerViewModelFragment baseRecyclerViewModelFragment, Boolean bool) {
        PageRefreshLayout pageRefreshLayout = baseRecyclerViewModelFragment.getPageRefreshLayout();
        if (pageRefreshLayout != null) {
            pageRefreshLayout.finishRefresh();
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @CallSuper
    public void observe() {
        observeStatus();
    }
}
