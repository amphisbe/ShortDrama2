package p223LL1L11;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final IL1Iii f33413I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final IL1Iii f33414ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final IL1Iii f19664ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final IL1Iii f33415Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final IL1Iii f19665IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final IL1Iii f19666IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final IL1Iii[] f33416Lil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final IL1Iii f19667Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final IL1Iii f19668L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final IL1Iii f19669iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final IL1Iii f19670lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final IL1Iii f19671lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final IL1Iii f19672il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f33417IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f33418ILil;

    static {
        IL1Iii iL1Iii = new IL1Iii(0, false);
        f33413I1I = iL1Iii;
        IL1Iii iL1Iii2 = new IL1Iii(1, true);
        f19665IL = iL1Iii2;
        IL1Iii iL1Iii3 = new IL1Iii(2, false);
        f33415Ilil = iL1Iii3;
        IL1Iii iL1Iii4 = new IL1Iii(3, true);
        f19671lLi1LL = iL1Iii4;
        IL1Iii iL1Iii5 = new IL1Iii(4, false);
        f19669iILLL1 = iL1Iii5;
        IL1Iii iL1Iii6 = new IL1Iii(5, true);
        f19666IiL = iL1Iii6;
        IL1Iii iL1Iii7 = new IL1Iii(6, false);
        f19668L11I = iL1Iii7;
        IL1Iii iL1Iii8 = new IL1Iii(7, true);
        f19672il = iL1Iii8;
        IL1Iii iL1Iii9 = new IL1Iii(8, false);
        f33414ILL = iL1Iii9;
        IL1Iii iL1Iii10 = new IL1Iii(9, true);
        f19667Ll1 = iL1Iii10;
        IL1Iii iL1Iii11 = new IL1Iii(10, false);
        f19670lIiI = iL1Iii11;
        IL1Iii iL1Iii12 = new IL1Iii(10, true);
        f19664ILl = iL1Iii12;
        f33416Lil = new IL1Iii[]{iL1Iii, iL1Iii2, iL1Iii3, iL1Iii4, iL1Iii5, iL1Iii6, iL1Iii7, iL1Iii8, iL1Iii9, iL1Iii10, iL1Iii11, iL1Iii12};
    }

    public IL1Iii I1I() {
        if (!this.f33418ILil) {
            return this;
        }
        IL1Iii iL1Iii = f33416Lil[this.f33417IL1Iii - 1];
        return !iL1Iii.f33418ILil ? iL1Iii : f33413I1I;
    }

    public boolean IL1Iii(IL1Iii iL1Iii) {
        int i = this.f33417IL1Iii;
        int i2 = iL1Iii.f33417IL1Iii;
        if (i >= i2) {
            return (!this.f33418ILil || f19667Ll1 == this) && i == i2;
        }
        return true;
    }

    public IL1Iii ILil() {
        return !this.f33418ILil ? f33416Lil[this.f33417IL1Iii + 1] : this;
    }

    public IL1Iii(int i, boolean z) {
        this.f33417IL1Iii = i;
        this.f33418ILil = z;
    }
}
