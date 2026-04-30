package com.novelah.widget.dialog;

import android.content.Context;
import android.os.Build;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.lxj.xpopup.core.BottomPopupView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class BaseBottomPopupView extends BottomPopupView {
    private boolean isInitialThreeButtonNav;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m8651lLi1LL() {
        WindowInsets rootWindowInsets;
        return Build.VERSION.SDK_INT < 29 || (rootWindowInsets = getHostWindow().getDecorView().getRootWindowInsets()) == null || rootWindowInsets.getSystemGestureInsets().bottom != 0;
    }

    public BaseBottomPopupView(@NonNull Context context) {
        super(context);
    }

    public final void Ilil() {
        if (getPopupImplView() != null) {
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getHostWindow(), getPopupImplView());
            insetsController.hide(WindowInsetsCompat.Type.navigationBars());
            insetsController.setSystemBarsBehavior(2);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m8650iILLL1() {
        if (getPopupImplView() != null) {
            WindowCompat.getInsetsController(getHostWindow(), getPopupImplView()).show(WindowInsetsCompat.Type.navigationBars());
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        if (this.isInitialThreeButtonNav) {
            m8650iILLL1();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
        boolean zM8651lLi1LL = m8651lLi1LL();
        this.isInitialThreeButtonNav = zM8651lLi1LL;
        if (zM8651lLi1LL) {
            Ilil();
        }
    }
}
