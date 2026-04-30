package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.J0;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class J0 extends G1 {
    public final /* synthetic */ S0 d;

    @Override // com.inmobi.media.G1
    public final void a() {
        S0 s0 = (S0) this.b.get();
        if (s0 != null) {
            try {
                byte bJ = s0.J();
                JSONObject pubContent = new JSONObject(s0.L());
                AdConfig adConfig = s0.j();
                Intrinsics.checkNotNull(adConfig);
                HashMap mapA = null;
                if (s0.y() != null) {
                    boolean z = T9.a;
                    C2492y0 c2492y0Y = s0.y();
                    mapA = T9.a(c2492y0Y != null ? c2492y0Y.h() : null);
                }
                HashMap map = mapA;
                InterfaceC2513z5 interfaceC2513z5 = this.d.j;
                Intrinsics.checkNotNullParameter(pubContent, "pubContent");
                Intrinsics.checkNotNullParameter(adConfig, "adConfig");
                final C2357p8 c2357p8 = new C2357p8(bJ, pubContent, null, false, adConfig, map, null, interfaceC2513z5);
                Handler handlerD = this.d.D();
                if (handlerD != null) {
                    final S0 s02 = this.d;
                    handlerD.post(new Runnable() { // from class: i丨l.illl
                        @Override // java.lang.Runnable
                        public final void run() {
                            J0.a(c2357p8, s02);
                        }
                    });
                }
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z52 = this.d.j;
                if (interfaceC2513z52 != null) {
                    String strE = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                    ((A5) interfaceC2513z52).a(strE, "Exception for handleInterActive ", e);
                }
                s0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 76);
                S5 s5 = S5.a;
                S5.d.a(AbstractC2465w5.a(e, "event"));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(S0 s0) {
        super(s0);
        this.d = s0;
    }

    @Override // com.inmobi.media.G1
    public final void c() {
        super.c();
        S0 s0 = (S0) this.b.get();
        if (s0 != null) {
            s0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), true, (short) 40);
        }
    }

    public static final void a(C2357p8 dataModel, S0 this$0) {
        String strU;
        Intrinsics.checkNotNullParameter(dataModel, "$dataModel");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            F9 f9 = dataModel.r;
            C2220h c2220hM = this$0.m();
            if (f9 == null || this$0.t() == null || c2220hM == null) {
                return;
            }
            String strB = this$0.I().b();
            String strO = c2220hM.o();
            boolean zC = this$0.c(0);
            C2220h c2220hM2 = this$0.m();
            AdQualityControl adQualityControlE = c2220hM2 != null ? c2220hM2.e() : null;
            C2220h c2220hM3 = this$0.m();
            if (c2220hM3 == null || (strU = c2220hM3.u()) == null) {
                strU = "html";
            }
            Q q = new Q(strB, this$0.b(c2220hM), this$0.I().l(), zC, strO, null, strU, null, null, null, null, Boolean.valueOf(this$0.I().p()), null, adQualityControlE, this$0.J(), this$0.e(0), this$0.n(), null, null, null, 3020704);
            tf tfVarC = S0.c(this$0);
            Cc cc = new Cc("interactiveAdUnit", "default");
            Context contextT = this$0.t();
            Intrinsics.checkNotNull(contextT);
            this$0.n = tfVarC.a(cc, contextT, (short) 0, q);
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecX = this$0.x();
            if (gestureDetectorOnGestureListenerC2185ecX != null) {
                AbstractC2217gc abstractC2217gc = this$0.L;
                AdConfig adConfigJ = this$0.j();
                Intrinsics.checkNotNull(adConfigJ);
                gestureDetectorOnGestureListenerC2185ecX.a(abstractC2217gc, adConfigJ);
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecX2 = this$0.x();
            if (gestureDetectorOnGestureListenerC2185ecX2 != null) {
                InterfaceC2513z5 interfaceC2513z5 = gestureDetectorOnGestureListenerC2185ecX2.i;
                if (interfaceC2513z5 != null) {
                    String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).a(TAG, "disableUrlsToOpenInExternalApp " + gestureDetectorOnGestureListenerC2185ecX2);
                }
                gestureDetectorOnGestureListenerC2185ecX2.y = true;
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecX3 = this$0.x();
            if (gestureDetectorOnGestureListenerC2185ecX3 != null) {
                gestureDetectorOnGestureListenerC2185ecX3.setBlobProvider(this$0);
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecX4 = this$0.x();
            if (gestureDetectorOnGestureListenerC2185ecX4 != null) {
                gestureDetectorOnGestureListenerC2185ecX4.setPreloadView(true);
            }
            if (this$0.T() == 0) {
                this$0.a(true, this$0.x());
            }
            if (Intrinsics.areEqual("URL", f9.y)) {
                GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecX5 = this$0.x();
                if (gestureDetectorOnGestureListenerC2185ecX5 != null) {
                    Object obj = f9.e;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    gestureDetectorOnGestureListenerC2185ecX5.e((String) obj);
                    return;
                }
                return;
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecX6 = this$0.x();
            if (gestureDetectorOnGestureListenerC2185ecX6 != null) {
                Object obj2 = f9.e;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                gestureDetectorOnGestureListenerC2185ecX6.d((String) obj2);
            }
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z52 = this$0.j;
            if (interfaceC2513z52 != null) {
                String strE = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                ((A5) interfaceC2513z52).a(strE, "Exception for handleInterActive ", e);
            }
            this$0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 76);
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }
}
