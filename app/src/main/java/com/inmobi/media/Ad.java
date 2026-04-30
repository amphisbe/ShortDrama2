package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Ad extends Lambda implements Function0 {
    public final /* synthetic */ Bd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ad(Bd bd) {
        super(0);
        this.a = bd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("StateMachine", "WebView Show called on a view part of viewHierarchy but not on top");
        }
        return Unit.INSTANCE;
    }
}
