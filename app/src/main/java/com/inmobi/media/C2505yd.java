package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.yd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2505yd extends Lambda implements Function0 {
    public final /* synthetic */ Bd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2505yd(Bd bd) {
        super(0);
        this.a = bd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("StateMachine", " WebView Show called and started rendering from LOADING");
        }
        return Unit.INSTANCE;
    }
}
