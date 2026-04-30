package com.example.mvvm.base;

import android.os.Bundle;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModelProvider;
import com.example.mvvm.base.BaseViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\b\u0012\u0004\u0012\u0002H\u00030\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u000fH$J\b\u0010\u0013\u001a\u00020\u000fH\u0002J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H$R\u001c\u0010\b\u001a\u00028\u0000X\u0094.¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/example/mvvm/base/BaseViewModelActivity;", "VM", "Lcom/example/mvvm/base/BaseViewModel;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/example/mvvm/base/BaseActivity;", "<init>", "()V", "mViewModel", "getMViewModel", "()Lcom/example/mvvm/base/BaseViewModel;", "setMViewModel", "(Lcom/example/mvvm/base/BaseViewModel;)V", "Lcom/example/mvvm/base/BaseViewModel;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "observe", "initViewModel", "getViewModelClass", "Ljava/lang/Class;", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseViewModelActivity<VM extends BaseViewModel, T extends ViewDataBinding> extends BaseActivity<T> {
    protected VM mViewModel;

    @NotNull
    public abstract Class<VM> getViewModelClass();

    public abstract void observe();

    private final void initViewModel() {
        setMViewModel((BaseViewModel) new ViewModelProvider(this).get(getViewModelClass()));
    }

    @NotNull
    public VM getMViewModel() {
        VM vm = this.mViewModel;
        if (vm != null) {
            return vm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        return null;
    }

    public void setMViewModel(@NotNull VM vm) {
        Intrinsics.checkNotNullParameter(vm, "<set-?>");
        this.mViewModel = vm;
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        initViewModel();
        super.onCreate(savedInstanceState);
        observe();
    }
}
