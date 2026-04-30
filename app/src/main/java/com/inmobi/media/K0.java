package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.K0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class K0 extends AbstractC2217gc {
    public final /* synthetic */ S0 a;

    public static final void a(S0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 43);
    }

    public K0(S0 s0) {
        this.a = s0;
    }

    public static final void b(S0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.q = true;
        this$0.f();
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void f(GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        if (2 == this.a.Q()) {
            this.a.q0();
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void g(GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Handler handler = new Handler(Looper.getMainLooper());
        final S0 s0 = this.a;
        handler.post(new Runnable() { // from class: i丨l.LI1
            @Override // java.lang.Runnable
            public final void run() {
                K0.a(s0);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void h(GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        if (2 == this.a.Q()) {
            Handler handler = new Handler(Looper.getMainLooper());
            final S0 s0 = this.a;
            handler.post(new Runnable() { // from class: i丨l.I丨丨iILI
                @Override // java.lang.Runnable
                public final void run() {
                    K0.b(s0);
                }
            });
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void a(Yd telemetryOnAdImpression) {
        Intrinsics.checkNotNullParameter(telemetryOnAdImpression, "telemetryOnAdImpression");
        this.a.a(telemetryOnAdImpression);
    }
}
