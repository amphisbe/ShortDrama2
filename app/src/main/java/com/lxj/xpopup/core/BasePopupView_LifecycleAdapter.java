package com.lxj.xpopup.core;

import androidx.lifecycle.GeneratedAdapter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MethodCallsLogger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class BasePopupView_LifecycleAdapter implements GeneratedAdapter {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final BasePopupView f27674IL1Iii;

    @Override // androidx.lifecycle.GeneratedAdapter
    public void callMethods(LifecycleOwner lifecycleOwner, Lifecycle.Event event, boolean z, MethodCallsLogger methodCallsLogger) {
        boolean z2 = methodCallsLogger != null;
        if (!z && event == Lifecycle.Event.ON_DESTROY) {
            if (!z2 || methodCallsLogger.approveCall("onDestroy", 1)) {
                this.f27674IL1Iii.onDestroy();
            }
        }
    }

    public BasePopupView_LifecycleAdapter(BasePopupView basePopupView) {
        this.f27674IL1Iii = basePopupView;
    }
}
