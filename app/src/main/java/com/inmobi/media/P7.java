package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class P7 implements InterfaceC2459w {
    public final /* synthetic */ T7 a;

    @Override // com.inmobi.media.InterfaceC2459w
    public final void a() {
        Intrinsics.checkNotNullExpressionValue(this.a.m, "access$getTAG$p(...)");
        P0 p0 = this.a.w;
        if (p0 != null) {
            p0.c();
        }
    }

    public P7(T7 t7) {
        this.a = t7;
    }

    @Override // com.inmobi.media.InterfaceC2459w
    public final void b(Object obj) {
        P0 p0 = this.a.w;
        if (p0 != null) {
            p0.b();
        }
        InterfaceC2513z5 interfaceC2513z5 = this.a.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a();
        }
    }

    @Override // com.inmobi.media.InterfaceC2459w
    public final void a(Object obj) {
        P0 p0;
        if (this.a.f() == null || (p0 = this.a.w) == null) {
            return;
        }
        p0.d();
    }
}
