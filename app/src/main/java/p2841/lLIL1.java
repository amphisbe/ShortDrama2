package p2841;

import Il1iLLi.I1L11L;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lLIL1 implements iIl1il {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final LiL1[] f34379Ilil = new LiL1[0];

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Liil1L1l[] f20813lLi1LL = new Liil1L1l[0];

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public volatile LiL1 f34380I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public I1L11L f34381IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public C38551 f34382ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public volatile String f20814IL;

    public static class IL1Iii extends lLIL1 {

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public I1IILIIL f20815IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public lLIL1 f20816iILLL1;

        @Override // p2841.lLIL1, p2841.I1IILIIL
        public String getKey() {
            return this.f20816iILLL1.getKey();
        }

        public IL1Iii(iI1iI ii1ii, I1L11L i1l11l, I1L11L i1l11l2, I1IILIIL i1iiliil) {
            super(ii1ii, i1l11l);
            this.f20816iILLL1 = new lLIL1(ii1ii, i1l11l2);
            this.f20815IiL = i1iiliil;
        }

        @Override // p2841.lLIL1
        public String toString() {
            return super.toString().replace("public abstract ", "public ");
        }
    }

    @Override // p2841.I1IILIIL
    public String getKey() {
        if (this.f20814IL == null) {
            this.f20814IL = new String(this.f34381IL1Iii.m14731iILLL1());
        }
        return this.f20814IL;
    }

    @Override // p2841.iIl1il
    public LiL1 getReturnType() {
        if (this.f34380I1I == null) {
            this.f34380I1I = this.f34382ILil.Ilil(this.f34381IL1Iii.f361II);
        }
        return this.f34380I1I;
    }

    public String toString() {
        return this.f34381IL1Iii.toString();
    }

    public lLIL1(C38551 c38551, I1L11L i1l11l) {
        this.f34382ILil = c38551;
        this.f34381IL1Iii = i1l11l;
    }
}
