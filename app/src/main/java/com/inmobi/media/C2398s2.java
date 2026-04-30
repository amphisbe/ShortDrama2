package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.s2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2398s2 {
    public final InterfaceC2414t2 a;
    public final InterfaceC2513z5 b;

    public C2398s2(InterfaceC2414t2 mEventHandler, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(mEventHandler, "mEventHandler");
        this.a = mEventHandler;
        this.b = interfaceC2513z5;
    }

    public final void a(C2287l2 click) {
        HashMap map;
        Intrinsics.checkNotNullParameter(click, "click");
        try {
            InterfaceC2513z5 interfaceC2513z5 = this.b;
            if (interfaceC2513z5 != null) {
                String strF = C2478x2.f();
                Intrinsics.checkNotNullExpressionValue(strF, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5).c(strF, "ping - " + click.a);
            }
            N9 mRequest = new N9(click.b, this.b);
            HashMap mapA = C2478x2.a(C2478x2.a, click);
            if (!mapA.isEmpty()) {
                mRequest.i.putAll(mapA);
            }
            mRequest.x = false;
            mRequest.t = false;
            mRequest.u = false;
            Map map2 = click.c;
            if (map2 != null && (map = mRequest.j) != null) {
                map.putAll(map2);
            }
            mRequest.r = click.d;
            AdConfig.ImaiConfig imaiConfig = C2478x2.g;
            if (imaiConfig != null) {
                mRequest.p = imaiConfig.getPingTimeout() * 1000;
                mRequest.q = imaiConfig.getPingTimeout() * 1000;
            }
            Intrinsics.checkNotNullParameter(mRequest, "mRequest");
            P9 p9B = mRequest.b();
            if (!p9B.b()) {
                this.a.a(click);
                return;
            }
            I9 i9 = p9B.d;
            EnumC2337o4 enumC2337o4 = i9 != null ? i9.a : EnumC2337o4.e;
            if (EnumC2337o4.k == enumC2337o4) {
                this.a.a(click);
                return;
            }
            if (!click.d && (EnumC2337o4.v == enumC2337o4 || EnumC2337o4.x == enumC2337o4)) {
                this.a.a(click);
                return;
            }
            if (T9.a && (enumC2337o4 == EnumC2337o4.q || enumC2337o4 == EnumC2337o4.p || enumC2337o4 == EnumC2337o4.o || enumC2337o4 == EnumC2337o4.n || enumC2337o4 == EnumC2337o4.r)) {
                return;
            }
            this.a.a(click, enumC2337o4);
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue(C2478x2.f(), "access$getTAG$p(...)");
            InterfaceC2414t2 interfaceC2414t2 = this.a;
            EnumC2337o4 errorCode = EnumC2337o4.e;
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            interfaceC2414t2.a(click, errorCode);
        }
    }
}
