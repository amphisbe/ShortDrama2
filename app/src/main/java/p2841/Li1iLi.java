package p2841;

import Il1iLLi.AbstractC1185IiIi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Li1iLi implements Liil1L1l {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public C38551 f34216I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public AbstractC1185IiIi f34217IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f34218ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public LiL1 f20599IL;

    @Override // p2841.I1IILIIL
    public String getKey() {
        if (this.f34218ILil == null) {
            this.f34218ILil = new String(this.f34217IL1Iii.m14731iILLL1());
        }
        return this.f34218ILil;
    }

    @Override // p2841.Liil1L1l
    public LiL1 getType() {
        if (this.f20599IL == null) {
            this.f20599IL = this.f34216I1I.Ilil(this.f34217IL1Iii.f473ILlLl);
        }
        return this.f20599IL;
    }

    public String toString() {
        return this.f34217IL1Iii.toString();
    }

    public Li1iLi(C38551 c38551, AbstractC1185IiIi abstractC1185IiIi) {
        this.f34216I1I = c38551;
        this.f34217IL1Iii = abstractC1185IiIi;
    }
}
