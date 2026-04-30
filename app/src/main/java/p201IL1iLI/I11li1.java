package p201IL1iLI;

import L1ii1.InterfaceC1231il;
import java.util.concurrent.Executor;
import p176lIli1lL.IL1Iii;
import p256li1Ii1i.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class I11li1 implements InterfaceC1231il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL1Iii f33052I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f33053IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f33054ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IL1Iii f19222IL;

    public static iIlLiL I1I(Executor executor, IL il2, lL lLVar, lI11lLL.IL1Iii iL1Iii) {
        return new iIlLiL(executor, il2, lLVar, iL1Iii);
    }

    public static I11li1 IL1Iii(IL1Iii iL1Iii, IL1Iii iL1Iii2, IL1Iii iL1Iii3, IL1Iii iL1Iii4) {
        return new I11li1(iL1Iii, iL1Iii2, iL1Iii3, iL1Iii4);
    }

    @Override // p176lIli1lL.IL1Iii
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public iIlLiL get() {
        return I1I((Executor) this.f33053IL1Iii.get(), (IL) this.f33054ILil.get(), (lL) this.f33052I1I.get(), (lI11lLL.IL1Iii) this.f19222IL.get());
    }

    public I11li1(IL1Iii iL1Iii, IL1Iii iL1Iii2, IL1Iii iL1Iii3, IL1Iii iL1Iii4) {
        this.f33053IL1Iii = iL1Iii;
        this.f33054ILil = iL1Iii2;
        this.f33052I1I = iL1Iii3;
        this.f19222IL = iL1Iii4;
    }
}
