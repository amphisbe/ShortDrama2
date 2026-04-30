package com.inmobi.media;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.r6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2386r6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final InterfaceC2513z5 b;
    public int c;
    public int d;

    public ViewTreeObserverOnGlobalLayoutListenerC2386r6(FrameLayout view, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = interfaceC2513z5;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        try {
            InterfaceC2513z5 interfaceC2513z5 = this.b;
            if (interfaceC2513z5 != null) {
                String str = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5).a(str, "close called");
            }
            this.c = B2.b(this.a.getWidth() / U3.b());
            this.d = B2.b(this.a.getHeight() / U3.b());
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            Boolean bool = Boolean.FALSE;
            synchronized (bool) {
                bool.notify();
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z52 = this.b;
            if (interfaceC2513z52 != null) {
                String str2 = AbstractC2466w6.a;
                ((A5) interfaceC2513z52).b(str2, rf.a(e, H6.a(str2, "access$getTAG$p(...)", "SDK encountered unexpected error in JavaScriptBridge$1.onGlobalLayout(); ")));
            }
        }
    }
}
