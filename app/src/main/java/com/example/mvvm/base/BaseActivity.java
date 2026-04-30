package com.example.mvvm.base;

import I1IILIIL.IL1Iii;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import com.example.mvvm.R$id;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.ui.IUiView;
import com.example.mvvm.utils.IiL;
import com.example.mvvm.utils.iILLL1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H$¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u0007H$¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0007H\u0014¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0006J\r\u0010%\u001a\u00020\u0007¢\u0006\u0004\b%\u0010\u0006J\u0019\u0010%\u001a\u00020\u00072\b\b\u0002\u0010&\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010'J#\u0010%\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010&\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0014¢\u0006\u0004\b+\u0010\u0006R\"\u0010,\u001a\u00028\u00008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u00109\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b9\u0010 \"\u0004\b;\u0010'R\"\u0010<\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u001c\"\u0004\b?\u0010@R\"\u0010A\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010G\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010=\u001a\u0004\bH\u0010\u001c\"\u0004\bI\u0010@R\"\u0010J\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010B\u001a\u0004\bK\u0010D\"\u0004\bL\u0010FR$\u0010N\u001a\u0004\u0018\u00010M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006T"}, d2 = {"Lcom/example/mvvm/base/BaseActivity;", "Landroidx/databinding/ViewDataBinding;", "T", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/example/mvvm/ui/IUiView;", "<init>", "()V", "", "setupEdgeToEdge", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isAppearanceLightStatusBars", "isJustPaddingBottom", "findBaseView", "(ZZ)V", "Landroid/view/View;", "view", "setStatusBarState", "(ZLandroid/view/View;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "", "getLayoutRes", "()I", "initView", "initData", "openDataBinding", "()Z", "setContentViewDataBinding", "onResume", "onPause", "dismissLoading", "showLoading", "cancelable", "(Z)V", "", "msg", "(Ljava/lang/String;Z)V", "onDestroy", "binding", "Landroidx/databinding/ViewDataBinding;", "getBinding", "()Landroidx/databinding/ViewDataBinding;", "setBinding", "(Landroidx/databinding/ViewDataBinding;)V", "Lcom/example/mvvm/base/ActivityPlusListener;", "activityPlusListener", "Lcom/example/mvvm/base/ActivityPlusListener;", "getActivityPlusListener", "()Lcom/example/mvvm/base/ActivityPlusListener;", "setActivityPlusListener", "(Lcom/example/mvvm/base/ActivityPlusListener;)V", "isFront", "Z", "setFront", "prePageId", "I", "getPrePageId", "setPrePageId", "(I)V", "prePageType", "Ljava/lang/String;", "getPrePageType", "()Ljava/lang/String;", "setPrePageType", "(Ljava/lang/String;)V", "pageId", "getPageId", "setPageId", "pageType", "getPageType", "setPageType", "LI1IILIIL/IL1Iii;", "mmLoading", "LI1IILIIL/IL1Iii;", "getMmLoading", "()LI1IILIIL/IL1Iii;", "setMmLoading", "(LI1IILIIL/IL1Iii;)V", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseActivity.kt\ncom/example/mvvm/base/BaseActivity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,244:1\n19#2,4:245\n19#2,4:249\n*S KotlinDebug\n*F\n+ 1 BaseActivity.kt\ncom/example/mvvm/base/BaseActivity\n*L\n66#1:245,4\n79#1:249,4\n*E\n"})
public abstract class BaseActivity<T extends ViewDataBinding> extends AppCompatActivity implements IUiView {

    @Nullable
    private ActivityPlusListener activityPlusListener;
    public T binding;
    private boolean isFront;

    @Nullable
    private I1IILIIL.IL1Iii mmLoading;
    private int pageId;
    private int prePageId;

    @NotNull
    private String prePageType = "";

    @NotNull
    private String pageType = "";

    public static /* synthetic */ void showLoading$default(BaseActivity baseActivity, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        baseActivity.showLoading(z);
    }

    public abstract int getLayoutRes();

    public abstract void initData();

    public abstract void initView();

    public boolean openDataBinding() {
        return false;
    }

    public void setContentViewDataBinding() {
    }

    public final void showLoading() {
        showLoading(true);
    }

    public static /* synthetic */ void findBaseView$default(BaseActivity baseActivity, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findBaseView");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        baseActivity.findBaseView(z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat findBaseView$lambda$5$lambda$4(boolean z, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.statusBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        Insets insets3 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
        v.setPadding(insets3.left, z ? 0 : insets2.f23568top, insets3.right, insets3.bottom);
        return insets;
    }

    public static /* synthetic */ void setStatusBarState$default(BaseActivity baseActivity, boolean z, View view, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setStatusBarState");
        }
        if ((i & 2) != 0) {
            view = null;
        }
        baseActivity.setStatusBarState(z, view);
    }

    public static /* synthetic */ void showLoading$default(BaseActivity baseActivity, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        baseActivity.showLoading(str, z);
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

    public void findBaseView(boolean isAppearanceLightStatusBars, final boolean isJustPaddingBottom) {
        View viewFindViewById = findViewById(R$id.root);
        if (viewFindViewById != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.example.mvvm.base.IL1Iii
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return BaseActivity.findBaseView$lambda$5$lambda$4(isJustPaddingBottom, view, windowInsetsCompat);
                }
            });
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
            if (insetsController != null) {
                insetsController.setAppearanceLightStatusBars(isAppearanceLightStatusBars);
            }
        }
    }

    @Nullable
    public final ActivityPlusListener getActivityPlusListener() {
        return this.activityPlusListener;
    }

    @NotNull
    public final T getBinding() {
        T t = this.binding;
        if (t != null) {
            return t;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Nullable
    public final I1IILIIL.IL1Iii getMmLoading() {
        return this.mmLoading;
    }

    public final int getPageId() {
        return this.pageId;
    }

    @NotNull
    public final String getPageType() {
        return this.pageType;
    }

    public final int getPrePageId() {
        return this.prePageId;
    }

    @NotNull
    public final String getPrePageType() {
        return this.prePageType;
    }

    /* JADX INFO: renamed from: isFront, reason: from getter */
    public final boolean getIsFront() {
        return this.isFront;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        I1IILIIL.IL1Iii iL1Iii = this.mmLoading;
        if (iL1Iii != null) {
            iL1Iii.dismiss();
        }
        super.onDestroy();
        ActivityPlusListener activityPlusListener = this.activityPlusListener;
        if (activityPlusListener != null) {
            activityPlusListener.destroyExtra(this);
            return;
        }
        ActivityPlusListener activityPlusListener2 = ActivityPlusUtil.INSTANCE.getActivityPlusListener();
        if (activityPlusListener2 != null) {
            activityPlusListener2.destroyExtra(this);
        }
    }

    public final void setActivityPlusListener(@Nullable ActivityPlusListener activityPlusListener) {
        this.activityPlusListener = activityPlusListener;
    }

    public final void setBinding(@NotNull T t) {
        Intrinsics.checkNotNullParameter(t, "<set-?>");
        this.binding = t;
    }

    public final void setFront(boolean z) {
        this.isFront = z;
    }

    public final void setMmLoading(@Nullable I1IILIIL.IL1Iii iL1Iii) {
        this.mmLoading = iL1Iii;
    }

    public final void setPageId(int i) {
        this.pageId = i;
    }

    public final void setPageType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageType = str;
    }

    public final void setPrePageId(int i) {
        this.prePageId = i;
    }

    public final void setPrePageType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prePageType = str;
    }

    public final void setStatusBarState(boolean isAppearanceLightStatusBars, @Nullable View view) {
        if (view != null) {
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), view);
            Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
            insetsController.setAppearanceLightStatusBars(isAppearanceLightStatusBars);
            return;
        }
        View viewFindViewById = findViewById(R$id.root);
        if (viewFindViewById != null) {
            WindowInsetsControllerCompat insetsController2 = WindowCompat.getInsetsController(getWindow(), viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(insetsController2, "getInsetsController(...)");
            if (insetsController2 != null) {
                insetsController2.setAppearanceLightStatusBars(isAppearanceLightStatusBars);
            }
        }
    }

    public void showLoading(boolean cancelable) {
        I1IILIIL.IL1Iii IL1Iii2;
        I1IILIIL.IL1Iii iL1Iii = this.mmLoading;
        if (iL1Iii == null) {
            IL1Iii.C0001IL1Iii c0001IL1IiiILil = new IL1Iii.C0001IL1Iii(this).Ilil(false).I1I(cancelable).ILil(cancelable);
            Intrinsics.checkNotNullExpressionValue(c0001IL1IiiILil, "setCancelOutside(...)");
            IL1Iii2 = c0001IL1IiiILil.IL1Iii();
        } else {
            Intrinsics.checkNotNull(iL1Iii);
            iL1Iii.dismiss();
            IL1Iii.C0001IL1Iii c0001IL1IiiILil2 = new IL1Iii.C0001IL1Iii(this).Ilil(false).I1I(cancelable).ILil(cancelable);
            Intrinsics.checkNotNullExpressionValue(c0001IL1IiiILil2, "setCancelOutside(...)");
            c0001IL1IiiILil2.IL1Iii();
            IL1Iii2 = this.mmLoading;
        }
        this.mmLoading = IL1Iii2;
        if (IL1Iii2 != null) {
            IL1Iii2.show();
        }
    }

    @RequiresApi(21)
    private final void setupEdgeToEdge() {
        Window window = getWindow();
        window.setStatusBarColor(-1);
        window.setNavigationBarColor(0);
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(window, window.getDecorView());
        windowInsetsControllerCompat.setAppearanceLightStatusBars(true);
        windowInsetsControllerCompat.setAppearanceLightNavigationBars(true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(@Nullable Context newBase) {
        ContextWrapper contextWrapperIL1Iii = iILLL1.IL1Iii(newBase, IiL.I1I());
        Intrinsics.checkNotNullExpressionValue(contextWrapperIL1Iii, "wrap(...)");
        super.attachBaseContext(contextWrapperIL1Iii);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupEdgeToEdge();
        WindowCompat.enableEdgeToEdge(getWindow());
        setBinding(DataBindingUtil.setContentView(this, getLayoutRes()));
        findBaseView$default(this, false, false, 3, null);
        initView();
        if (savedInstanceState == null) {
            initData();
        }
        p2691lIii.IL1Iii.ILil(Bus.INSTANCE.getLoadingState(), Boolean.class).mo15763IL(this, new Observer() { // from class: com.example.mvvm.base.BaseActivity$onCreate$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                if (((Boolean) t).booleanValue() && this.this$0.getIsFront()) {
                    this.this$0.showLoading();
                } else {
                    this.this$0.dismissLoading();
                }
            }
        });
        ActivityPlusListener activityPlusListener = this.activityPlusListener;
        if (activityPlusListener != null) {
            activityPlusListener.observeExtraKey(this);
        } else {
            ActivityPlusListener activityPlusListener2 = ActivityPlusUtil.INSTANCE.getActivityPlusListener();
            if (activityPlusListener2 != null) {
                activityPlusListener2.observeExtraKey(this);
            }
        }
        ActivityPlusListener activityPlusListener3 = this.activityPlusListener;
        if (activityPlusListener3 != null) {
            activityPlusListener3.createExtra(this);
        } else {
            ActivityPlusListener activityPlusListener4 = ActivityPlusUtil.INSTANCE.getActivityPlusListener();
            if (activityPlusListener4 != null) {
                activityPlusListener4.createExtra(this);
            }
        }
        p2691lIii.IL1Iii.ILil("close_all_process", String.class).mo15763IL(this, new Observer() { // from class: com.example.mvvm.base.BaseActivity$onCreate$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.this$0.finish();
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.isFront = false;
        ActivityPlusListener activityPlusListener = this.activityPlusListener;
        if (activityPlusListener != null) {
            activityPlusListener.pauseExtra(this);
            return;
        }
        ActivityPlusListener activityPlusListener2 = ActivityPlusUtil.INSTANCE.getActivityPlusListener();
        if (activityPlusListener2 != null) {
            activityPlusListener2.pauseExtra(this);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.isFront = true;
        ActivityPlusListener activityPlusListener = this.activityPlusListener;
        if (activityPlusListener != null) {
            activityPlusListener.resumeExtra(this);
            return;
        }
        ActivityPlusListener activityPlusListener2 = ActivityPlusUtil.INSTANCE.getActivityPlusListener();
        if (activityPlusListener2 != null) {
            activityPlusListener2.resumeExtra(this);
        }
    }

    public void showLoading(@Nullable String msg, boolean cancelable) {
        I1IILIIL.IL1Iii IL1Iii2;
        I1IILIIL.IL1Iii iL1Iii = this.mmLoading;
        if (iL1Iii == null) {
            IL1Iii.C0001IL1Iii c0001IL1IiiILil = new IL1Iii.C0001IL1Iii(this).Ilil(true).m59IL(msg).I1I(cancelable).ILil(cancelable);
            Intrinsics.checkNotNullExpressionValue(c0001IL1IiiILil, "setCancelOutside(...)");
            IL1Iii2 = c0001IL1IiiILil.IL1Iii();
        } else {
            Intrinsics.checkNotNull(iL1Iii);
            iL1Iii.dismiss();
            IL1Iii.C0001IL1Iii c0001IL1IiiILil2 = new IL1Iii.C0001IL1Iii(this).Ilil(true).m59IL(msg).I1I(cancelable).ILil(cancelable);
            Intrinsics.checkNotNullExpressionValue(c0001IL1IiiILil2, "setCancelOutside(...)");
            c0001IL1IiiILil2.IL1Iii();
            IL1Iii2 = this.mmLoading;
        }
        this.mmLoading = IL1Iii2;
        if (IL1Iii2 != null) {
            IL1Iii2.show();
        }
    }
}
