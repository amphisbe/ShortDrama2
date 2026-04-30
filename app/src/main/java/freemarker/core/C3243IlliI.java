package freemarker.core;

import freemarker.template.Version;

/* JADX INFO: renamed from: freemarker.core.IlliI丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class C3243IlliI implements i1iIiI {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final i1iIiI f14623L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final AbstractC3304lIliI f14624ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Integer f14625;

    @Override // freemarker.core.i1iIiI
    public boolean IL1Iii() {
        return false;
    }

    @Override // freemarker.core.i1iIiI
    public int I1I() {
        return this.f14623L11.I1I();
    }

    @Override // freemarker.core.i1iIiI
    public boolean ILil() {
        return this.f14623L11.ILil();
    }

    @Override // freemarker.core.i1iIiI
    public int Ilil() {
        return this.f14623L11.Ilil();
    }

    @Override // freemarker.core.i1iIiI
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Version mo9490IL() {
        return this.f14623L11.mo9490IL();
    }

    @Override // freemarker.core.i1iIiI
    public IL Lil() {
        return this.f14623L11.Lil();
    }

    @Override // freemarker.core.i1iIiI
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean mo9491L11I() {
        return this.f14623L11.mo9491L11I();
    }

    @Override // freemarker.core.i1iIiI
    public AbstractC3304lIliI getOutputFormat() {
        AbstractC3304lIliI abstractC3304lIliI = this.f14624ill;
        return abstractC3304lIliI != null ? abstractC3304lIliI : this.f14623L11.getOutputFormat();
    }

    @Override // freemarker.core.i1iIiI
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int mo9492lIiI() {
        return this.f14623L11.mo9492lIiI();
    }

    @Override // freemarker.core.i1iIiI
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int mo9493lLi1LL() {
        return this.f14623L11.mo9493lLi1LL();
    }

    @Override // freemarker.core.i1iIiI
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int mo9494il() {
        Integer num = this.f14625;
        return num != null ? num.intValue() : this.f14623L11.mo9494il();
    }

    public C3243IlliI(i1iIiI i1iiii, AbstractC3304lIliI abstractC3304lIliI, Integer num) {
        this.f14624ill = abstractC3304lIliI;
        this.f14625 = num;
        this.f14623L11 = i1iiii;
    }
}
