package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.j6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2259j6 extends Lambda implements Function0 {
    public final /* synthetic */ C2307m6 a;
    public final /* synthetic */ short b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AbstractC2228h7.a((byte) 2, "InMobiInterstitial", "RenderProcess of the WebView has crashed. Please create another adUnit");
        InterfaceC2513z5 interfaceC2513z5 = this.a.j;
        if (interfaceC2513z5 != null) {
            String strE = C2307m6.e();
            Intrinsics.checkNotNullExpressionValue(strE, "access$getTAG$cp(...)");
            ((A5) interfaceC2513z5).b(strE, "RenderProcess of the WebView has crashed. Please create another adUnit");
        }
        this.a.a(true, this.b);
        this.a.Q = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2259j6(C2307m6 c2307m6, short s) {
        super(0);
        this.a = c2307m6;
        this.b = s;
    }
}
