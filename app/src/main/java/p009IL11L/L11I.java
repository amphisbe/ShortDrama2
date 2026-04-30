package p009IL11L;

import L1ii1.InterfaceC1231il;
import android.content.Context;
import p176lIli1lL.IL1Iii;

/* JADX INFO: renamed from: IL11L丨.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class L11I implements InterfaceC1231il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL1Iii f21261I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f21262IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f21263ILil;

    public static IiL I1I(Context context, p133iLI.IL1Iii iL1Iii, p133iLI.IL1Iii iL1Iii2) {
        return new IiL(context, iL1Iii, iL1Iii2);
    }

    public static L11I IL1Iii(IL1Iii iL1Iii, IL1Iii iL1Iii2, IL1Iii iL1Iii3) {
        return new L11I(iL1Iii, iL1Iii2, iL1Iii3);
    }

    @Override // p176lIli1lL.IL1Iii
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public IiL get() {
        return I1I((Context) this.f21262IL1Iii.get(), (p133iLI.IL1Iii) this.f21263ILil.get(), (p133iLI.IL1Iii) this.f21261I1I.get());
    }

    public L11I(IL1Iii iL1Iii, IL1Iii iL1Iii2, IL1Iii iL1Iii3) {
        this.f21262IL1Iii = iL1Iii;
        this.f21263ILil = iL1Iii2;
        this.f21261I1I = iL1Iii3;
    }
}
