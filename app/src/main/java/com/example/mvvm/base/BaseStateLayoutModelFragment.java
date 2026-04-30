package com.example.mvvm.base;

import androidx.annotation.CallSuper;
import androidx.databinding.ViewDataBinding;
import com.drake.statelayout.StateLayout;
import com.example.mvvm.base.BaseRecyclerViewModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\tH&J\b\u0010\n\u001a\u00020\u000bH\u0017J\b\u0010\f\u001a\u00020\u000bH\u0002¨\u0006\r"}, d2 = {"Lcom/example/mvvm/base/BaseStateLayoutModelFragment;", "VM", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/example/mvvm/base/BaseViewModelFragment;", "<init>", "()V", "getStateLayout", "Lcom/drake/statelayout/StateLayout;", "observe", "", "observeStatus", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseStateLayoutModelFragment<VM extends BaseRecyclerViewModel, T extends ViewDataBinding> extends BaseViewModelFragment<VM, T> {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    @Nullable
    public abstract StateLayout getStateLayout();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeStatus$lambda$0(BaseStateLayoutModelFragment baseStateLayoutModelFragment, DataState dataState) {
        int i = dataState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[dataState.ordinal()];
        if (i == 1) {
            StateLayout stateLayout = baseStateLayoutModelFragment.getStateLayout();
            if (stateLayout != null) {
                StateLayout.showLoading$default(stateLayout, null, false, false, 3, null);
            }
        } else if (i == 2) {
            StateLayout stateLayout2 = baseStateLayoutModelFragment.getStateLayout();
            if (stateLayout2 != null) {
                StateLayout.showContent$default(stateLayout2, null, 1, null);
            }
        } else if (i == 3) {
            StateLayout stateLayout3 = baseStateLayoutModelFragment.getStateLayout();
            if (stateLayout3 != null) {
                StateLayout.showEmpty$default(stateLayout3, null, 1, null);
            }
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            StateLayout stateLayout4 = baseStateLayoutModelFragment.getStateLayout();
            if (stateLayout4 != null) {
                StateLayout.showError$default(stateLayout4, null, 1, null);
            }
        }
        return Unit.INSTANCE;
    }

    private final void observeStatus() {
        getMViewModel().getVmDataState().observe(getViewLifecycleOwner(), new BaseStateLayoutModelFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.example.mvvm.base.ILL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseStateLayoutModelFragment.observeStatus$lambda$0(this.f4714ill, (DataState) obj);
            }
        }));
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @CallSuper
    public void observe() {
        observeStatus();
    }
}
