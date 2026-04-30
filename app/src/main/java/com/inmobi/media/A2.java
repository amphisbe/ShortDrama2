package com.inmobi.media;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.inmobi.media.A2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class A2 {
    public final GestureDetectorOnGestureListenerC2185ec a;
    public final boolean b;
    public final boolean c;
    public final InterfaceC2513z5 d;

    public final void a(final Bf insets) {
        Handler handler;
        Intrinsics.checkNotNullParameter(insets, "insets");
        final ViewGroup viewGroup = (ViewGroup) this.a.getRootView().findViewById(65534);
        if (viewGroup == null || (handler = viewGroup.getHandler()) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: i丨l.LL丨
            @Override // java.lang.Runnable
            public final void run() {
                A2.a(this.f16239ill, viewGroup, insets);
            }
        });
    }

    public A2(GestureDetectorOnGestureListenerC2185ec renderView, boolean z, boolean z2, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        this.a = renderView;
        this.b = z;
        this.c = z2;
        this.d = interfaceC2513z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.inmobi.media.A2 r11, android.view.ViewGroup r12, com.inmobi.media.Bf r13) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.A2.a(com.inmobi.media.A2, android.view.ViewGroup, com.inmobi.media.Bf):void");
    }

    public final Pair a() {
        float f = U3.d().c;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: i丨l.I11II丨i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                A2.a(this.f16123ill, view);
            }
        };
        int i = (int) (50 * f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
        layoutParams.addRule(11);
        return TuplesKt.to(onClickListener, layoutParams);
    }

    public static final void a(A2 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            tf webViewFactory = this$0.a.getWebViewFactory();
            webViewFactory.getClass();
            Intrinsics.checkNotNullParameter("default", "id");
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) webViewFactory.b.get("default");
            if (gestureDetectorOnGestureListenerC2185ec != null) {
                gestureDetectorOnGestureListenerC2185ec.i();
            }
        } catch (Exception unused) {
            AbstractC2228h7.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
        }
    }
}
