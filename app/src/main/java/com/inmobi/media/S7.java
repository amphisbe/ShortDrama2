package com.inmobi.media;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class S7 extends AbstractC2217gc {
    public final /* synthetic */ T7 a;

    @Override // com.inmobi.media.AbstractC2217gc
    public final void a(HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        P0 p0 = this.a.w;
        if (p0 != null) {
            p0.a();
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void d(GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        P0 p0 = this.a.w;
        if (p0 != null) {
            p0.b();
        }
    }

    public S7(T7 t7) {
        this.a = t7;
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void c() {
        P0 p0 = this.a.w;
        if (p0 != null) {
            p0.c();
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void e(GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        P0 p0 = this.a.w;
        if (p0 != null) {
            p0.d();
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc, com.inmobi.media.Fe
    public final void a() {
        P0 p0 = this.a.w;
        if (p0 != null) {
            p0.g();
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void d() {
        P0 p0;
        T7 t7 = this.a;
        if (t7.a != 0 || (p0 = t7.w) == null) {
            return;
        }
        p0.e();
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void a(Yd telemetryOnAdImpression) {
        Intrinsics.checkNotNullParameter(telemetryOnAdImpression, "telemetryOnAdImpression");
        P0 p0 = this.a.w;
        if (p0 != null) {
            Intrinsics.checkNotNullParameter(telemetryOnAdImpression, "telemetryOnAdImpression");
            telemetryOnAdImpression.getClass();
            Intrinsics.checkNotNullParameter("nativeBeacon", "<set-?>");
            telemetryOnAdImpression.e = "nativeBeacon";
            if (p0.a.Z()) {
                telemetryOnAdImpression.b();
            } else {
                p0.a.D.a(telemetryOnAdImpression);
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void a(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        P0 p0 = this.a.w;
        if (p0 != null) {
            Intrinsics.checkNotNullParameter(log, "log");
            InterfaceC2513z5 interfaceC2513z5 = p0.a.j;
            if (interfaceC2513z5 != null) {
                String strE = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                ((A5) interfaceC2513z5).a(strE, "onImraidLog");
            }
            if (p0.a.Z()) {
                return;
            }
            F0 f0 = (F0) p0.b.get();
            if (f0 != null) {
                f0.a(log);
                return;
            }
            InterfaceC2513z5 interfaceC2513z52 = p0.a.j;
            if (interfaceC2513z52 != null) {
                String strE2 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                ((A5) interfaceC2513z52).b(strE2, "listener is null");
            }
        }
    }
}
