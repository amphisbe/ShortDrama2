package com.inmobi.media;

import android.os.Message;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2335o2 implements InterfaceC2414t2 {
    public final /* synthetic */ HandlerC2351p2 a;

    @Override // com.inmobi.media.InterfaceC2414t2
    public final void a(C2287l2 click) {
        Intrinsics.checkNotNullParameter(click, "click");
        HandlerC2351p2 handlerC2351p2 = this.a;
        handlerC2351p2.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        messageObtain.obj = click;
        handlerC2351p2.sendMessage(messageObtain);
    }

    public C2335o2(HandlerC2351p2 handlerC2351p2) {
        this.a = handlerC2351p2;
    }

    @Override // com.inmobi.media.InterfaceC2414t2
    public final void a(C2287l2 click, EnumC2337o4 errorCode) {
        Intrinsics.checkNotNullParameter(click, "click");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        InterfaceC2513z5 interfaceC2513z5 = this.a.a;
        if (interfaceC2513z5 != null) {
            String strF = C2478x2.f();
            StringBuilder sbA = H6.a(strF, "access$getTAG$p(...)", "Pinging click (");
            sbA.append(click.b);
            sbA.append(") via WebView failed ...");
            ((A5) interfaceC2513z5).b(strF, sbA.toString());
        }
        C2478x2.c(C2478x2.a, click);
        this.a.b(click);
    }
}
