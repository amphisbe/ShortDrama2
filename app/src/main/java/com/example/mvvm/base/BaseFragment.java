package com.example.mvvm.base;

import I1IILIIL.IL1Iii;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.example.mvvm.R$id;
import com.example.mvvm.ui.IUiView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H$¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0011H$¢\u0006\u0004\b\u0018\u0010\u0006J\u0019\u0010\u001b\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H\u0016¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u0010\u0006J\r\u0010#\u001a\u00020\u0011¢\u0006\u0004\b#\u0010\u0006J\u0017\u0010#\u001a\u00020\u00112\b\b\u0002\u0010$\u001a\u00020\u0019¢\u0006\u0004\b#\u0010\u001cJ!\u0010#\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010$\u001a\u00020\u0019¢\u0006\u0004\b#\u0010'J\u000f\u0010(\u001a\u00020\u0011H\u0016¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b)\u0010\u0006J\u0017\u0010+\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u0019H\u0016¢\u0006\u0004\b+\u0010\u001cJ\u000f\u0010,\u001a\u00020\u0011H\u0014¢\u0006\u0004\b,\u0010\u0006J\u000f\u0010-\u001a\u00020\u0011H\u0014¢\u0006\u0004\b-\u0010\u0006J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0019H\u0016¢\u0006\u0004\b/\u0010\u001cJ\u000f\u00100\u001a\u00020\u0011H\u0016¢\u0006\u0004\b0\u0010\u0006J\u000f\u00101\u001a\u00020\u0011H\u0016¢\u0006\u0004\b1\u0010\u0006J\u000f\u00102\u001a\u00020\u0011H\u0016¢\u0006\u0004\b2\u0010\u0006R$\u00103\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R$\u0010>\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010<R\u0016\u0010E\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010<¨\u0006F"}, d2 = {"Lcom/example/mvvm/base/BaseFragment;", "Landroidx/databinding/ViewDataBinding;", "T", "Landroidx/fragment/app/Fragment;", "Lcom/example/mvvm/ui/IUiView;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getLayoutRes", "()I", "initView", "lazyInitData", "", "isAppearanceLightStatusBars", "findBaseView", "(Z)V", "Landroid/content/Context;", AdminPermission.CONTEXT, "onAttach", "(Landroid/content/Context;)V", "onRightIconClick", "dismissLoading", "showLoading", "cancelable", "", "msg", "(Ljava/lang/String;Z)V", "showLoadingCancel", "onDestroy", "isVisibleToUser", "setUserVisibleHint", "onVisible", "onInvisible", "hidden", "onHiddenChanged", "onResume", "onPause", "onDestroyView", "binding", "Landroidx/databinding/ViewDataBinding;", "getBinding", "()Landroidx/databinding/ViewDataBinding;", "setBinding", "(Landroidx/databinding/ViewDataBinding;)V", "mContext", "Landroid/content/Context;", "isLoad", "Z", "LI1IILIIL/IL1Iii;", "mmLoading", "LI1IILIIL/IL1Iii;", "getMmLoading", "()LI1IILIIL/IL1Iii;", "setMmLoading", "(LI1IILIIL/IL1Iii;)V", "mIsVisible", "mIsViewCreated", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFragment.kt\ncom/example/mvvm/base/BaseFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,256:1\n1#2:257\n*E\n"})
public abstract class BaseFragment<T extends ViewDataBinding> extends Fragment implements IUiView {

    @Nullable
    private T binding;
    private boolean isLoad;
    private Context mContext;
    private boolean mIsViewCreated;
    private boolean mIsVisible;

    @Nullable
    private I1IILIIL.IL1Iii mmLoading;

    public static /* synthetic */ void showLoading$default(BaseFragment baseFragment, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        baseFragment.showLoading(z);
    }

    public abstract int getLayoutRes();

    public abstract void initView();

    public abstract void lazyInitData();

    public void onInvisible() {
    }

    public void onRightIconClick() {
    }

    public void onVisible() {
    }

    public final void showLoading() {
        showLoading(true);
    }

    public static /* synthetic */ void findBaseView$default(BaseFragment baseFragment, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findBaseView");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        baseFragment.findBaseView(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat findBaseView$lambda$2$lambda$0(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.statusBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        Insets insets3 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
        v.setPadding(insets3.left, insets2.f23568top, insets3.right, insets3.bottom);
        return insets;
    }

    public static /* synthetic */ void showLoading$default(BaseFragment baseFragment, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        baseFragment.showLoading(str, z);
    }

    @Override // com.example.mvvm.ui.IUiView
    public void dismissLoading() {
        I1IILIIL.IL1Iii iL1Iii;
        I1IILIIL.IL1Iii iL1Iii2 = this.mmLoading;
        if (iL1Iii2 == null || iL1Iii2 == null || !iL1Iii2.isShowing() || (iL1Iii = this.mmLoading) == null) {
            return;
        }
        iL1Iii.dismiss();
    }

    @Nullable
    public final T getBinding() {
        return this.binding;
    }

    @Nullable
    public final I1IILIIL.IL1Iii getMmLoading() {
        return this.mmLoading;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mContext = context;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.binding == null) {
            this.binding = (T) DataBindingUtil.inflate(inflater, getLayoutRes(), container, false);
        }
        T t = this.binding;
        Intrinsics.checkNotNull(t);
        return t.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        I1IILIIL.IL1Iii iL1Iii = this.mmLoading;
        if (iL1Iii != null) {
            iL1Iii.dismiss();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.isLoad = false;
        initView();
        findBaseView$default(this, false, 1, null);
    }

    public final void setBinding(@Nullable T t) {
        this.binding = t;
    }

    public final void setMmLoading(@Nullable I1IILIIL.IL1Iii iL1Iii) {
        this.mmLoading = iL1Iii;
    }

    public final void showLoading(boolean cancelable) {
        I1IILIIL.IL1Iii IL1Iii2;
        I1IILIIL.IL1Iii iL1Iii = this.mmLoading;
        if (iL1Iii == null) {
            IL1Iii.C0001IL1Iii c0001IL1IiiILil = new IL1Iii.C0001IL1Iii(getActivity()).Ilil(false).I1I(cancelable).ILil(cancelable);
            Intrinsics.checkNotNullExpressionValue(c0001IL1IiiILil, "setCancelOutside(...)");
            IL1Iii2 = c0001IL1IiiILil.IL1Iii();
        } else {
            if (iL1Iii != null) {
                iL1Iii.dismiss();
            }
            IL1Iii2 = this.mmLoading;
        }
        this.mmLoading = IL1Iii2;
        if (IL1Iii2 != null) {
            IL1Iii2.show();
        }
    }

    public void showLoadingCancel() {
        I1IILIIL.IL1Iii IL1Iii2;
        I1IILIIL.IL1Iii iL1Iii = this.mmLoading;
        if (iL1Iii == null) {
            IL1Iii.C0001IL1Iii c0001IL1IiiILil = new IL1Iii.C0001IL1Iii(getActivity()).Ilil(false).I1I(false).ILil(false);
            Intrinsics.checkNotNullExpressionValue(c0001IL1IiiILil, "setCancelOutside(...)");
            IL1Iii2 = c0001IL1IiiILil.IL1Iii();
        } else {
            if (iL1Iii != null) {
                iL1Iii.dismiss();
            }
            IL1Iii2 = this.mmLoading;
        }
        this.mmLoading = IL1Iii2;
        if (IL1Iii2 != null) {
            IL1Iii2.show();
        }
    }

    public void findBaseView(boolean isAppearanceLightStatusBars) {
        View viewFindViewById;
        WindowInsetsControllerCompat insetsController;
        Window window;
        View view = getView();
        if (view != null && (viewFindViewById = view.findViewById(R$id.root)) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.example.mvvm.base.ILil
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    return BaseFragment.findBaseView$lambda$2$lambda$0(view2, windowInsetsCompat);
                }
            });
            FragmentActivity activity = getActivity();
            if (activity != null && (window = activity.getWindow()) != null) {
                insetsController = WindowCompat.getInsetsController(window, viewFindViewById);
            } else {
                insetsController = null;
            }
            if (insetsController != null) {
                insetsController.setAppearanceLightStatusBars(isAppearanceLightStatusBars);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            this.mIsVisible = false;
            onInvisible();
        } else {
            this.mIsVisible = true;
            onVisible();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        if (isVisible() || this.mIsVisible) {
            onInvisible();
            this.mIsVisible = false;
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.isLoad) {
            lazyInitData();
            this.isLoad = true;
        }
        if (isAdded() && !isHidden()) {
            onVisible();
            this.mIsVisible = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (this.mIsViewCreated) {
            if (getUserVisibleHint()) {
                if (!this.mIsVisible) {
                    this.mIsVisible = true;
                    onVisible();
                    return;
                }
                return;
            }
            if (this.mIsVisible) {
                this.mIsVisible = false;
                onInvisible();
            }
        }
    }

    public final void showLoading(@Nullable String msg, boolean cancelable) {
        I1IILIIL.IL1Iii IL1Iii2;
        I1IILIIL.IL1Iii iL1Iii = this.mmLoading;
        if (iL1Iii == null) {
            IL1Iii.C0001IL1Iii c0001IL1IiiILil = new IL1Iii.C0001IL1Iii(getActivity()).Ilil(true).m59IL(msg).I1I(cancelable).ILil(cancelable);
            Intrinsics.checkNotNullExpressionValue(c0001IL1IiiILil, "setCancelOutside(...)");
            IL1Iii2 = c0001IL1IiiILil.IL1Iii();
        } else {
            Intrinsics.checkNotNull(iL1Iii);
            iL1Iii.dismiss();
            IL1Iii2 = this.mmLoading;
        }
        this.mmLoading = IL1Iii2;
        if (IL1Iii2 != null) {
            IL1Iii2.show();
        }
    }
}
