package p135ii1LI1;

import liLi.ILil;
import p165lil.InterfaceC1101;

/* JADX INFO: renamed from: i丨i1丨LI1.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class lIiI implements ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public C3408il f30743I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f30744IL1Iii = false;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public InterfaceC1101 f30745ILil;

    @Override // liLi.ILil
    /* JADX INFO: renamed from: I丨L */
    public boolean mo2227IL() {
        return true;
    }

    @Override // liLi.ILil
    public boolean IL1Iii(String str) {
        return str.equals(this.f30745ILil.mo13227lIII(0)) || str.equals(this.f30745ILil.toString());
    }

    @Override // liLi.ILil
    public void ILil() {
        this.f30743I1I.m11041ILl(this.f30745ILil, mo10982lLi1LL());
    }

    @Override // liLi.ILil
    public String Ilil() {
        return this.f30745ILil.toString();
    }

    @Override // liLi.ILil
    public void cancel() {
        this.f30743I1I.m11042IIi(this.f30745ILil);
        this.f30744IL1Iii = true;
    }

    /* JADX INFO: renamed from: l丨Li1LL */
    public Integer mo10982lLi1LL() {
        return C3408il.f30747L1iI1;
    }

    public lIiI(InterfaceC1101 interfaceC1101, C3408il c3408il) {
        this.f30745ILil = interfaceC1101;
        this.f30743I1I = c3408il;
    }
}
