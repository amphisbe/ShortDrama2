package p139il1Li;

import io.adjoe.core.net.e0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class iIilII1 implements InterfaceC3512il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final llL1ii f30835IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final C3510ill f30836ILil;

    @Override // p139il1Li.InterfaceC3512il
    public final void a(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        this.f30836ILil.m11100IL(tag, message, null, e0.b, this.f30835IL1Iii.I1I());
    }

    public iIilII1(InterfaceC3512il ctx, llL1ii loggerFields) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(loggerFields, "loggerFields");
        this.f30835IL1Iii = new llL1ii(loggerFields);
        this.f30836ILil = ctx.a();
    }

    @Override // p139il1Li.InterfaceC3512il
    public final void I1I(String tag, String message, Throwable t) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(t, "t");
        this.f30836ILil.m11100IL(tag, message, t, e0.b, this.f30835IL1Iii.I1I());
    }

    @Override // p139il1Li.InterfaceC3512il
    public final InterfaceC3512il IL1Iii(llL1ii loggerFields) {
        Intrinsics.checkNotNullParameter(loggerFields, "loggerFields");
        llL1ii lll1ii = new llL1ii();
        lll1ii.IL1Iii(this.f30835IL1Iii);
        lll1ii.IL1Iii(loggerFields);
        return new iIilII1(this.f30836ILil, lll1ii);
    }

    @Override // p139il1Li.InterfaceC3512il
    public final void ILil(String tag, String message, Throwable th, e0 severity) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(severity, "severity");
        this.f30836ILil.m11100IL(tag, message, th, severity, this.f30835IL1Iii.I1I());
    }

    @Override // p139il1Li.InterfaceC3512il
    public final C3510ill a() {
        return this.f30836ILil;
    }
}
