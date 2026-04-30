package IL1lIiiI;

import p156lL1Ll.IiL;
import p156lL1Ll.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f21278I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IiL f21279IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final C1163ILl f21280ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f21281Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f200IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int f201IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int f202L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f203iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f204lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final LlLI1 f205il;

    /* JADX INFO: renamed from: IL1lIiiI.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0007IL1Iii extends p156lL1Ll.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ int f21282IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ LlLI1 f21283ILil;

        @Override // p156lL1Ll.lLi1LL
        public int IL1Iii() {
            return 4;
        }

        public C0007IL1Iii(int i, LlLI1 llLI1) {
            this.f21282IL1Iii = i;
            this.f21283ILil = llLI1;
        }

        @Override // p156lL1Ll.lLi1LL
        public Class I1I() {
            return IL1Iii.class;
        }

        @Override // p156lL1Ll.lLi1LL
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii ILil(IiL iiL, long j) {
            return new IL1Iii(iiL, j, this.f21282IL1Iii, this.f21283ILil);
        }
    }

    public static lLi1LL Ilil(LlLI1 llLI1) {
        return m279IL(8, llLI1);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static lLi1LL m279IL(int i, LlLI1 llLI1) {
        return new C0007IL1Iii(i, llLI1);
    }

    public final long I1I(ILil iLil, long j, int i) {
        return iLil.m291il(j + ((long) this.f201IiL) + ((long) (i * 4)));
    }

    public final boolean IL1Iii(long j, llL1ii lll1ii) {
        if (j == 0) {
            return true;
        }
        ILil iLilLil = this.f21280ILil.Lil(j);
        int i = this.f21281Ilil - 1;
        while (i > 0 && m280lLi1LL(iLilLil, j, i - 1) == 0) {
            i--;
        }
        int i2 = 0;
        while (i2 < i) {
            int i3 = (i2 + i) / 2;
            long jM280lLi1LL = m280lLi1LL(iLilLil, j, i3);
            if (jM280lLi1LL != 0 && lll1ii.IL1Iii(jM280lLi1LL) < 0) {
                i2 = i3 + 1;
            } else {
                i = i3;
            }
        }
        while (i2 < this.f21281Ilil) {
            long jM280lLi1LL2 = m280lLi1LL(iLilLil, j, i2);
            if (jM280lLi1LL2 == 0) {
                break;
            }
            int iIL1Iii = lll1ii.IL1Iii(jM280lLi1LL2);
            if (iIL1Iii > 0) {
                return IL1Iii(I1I(iLilLil, j, i2), lll1ii);
            }
            if (iIL1Iii == 0 && (!IL1Iii(I1I(iLilLil, j, i2), lll1ii) || !lll1ii.ILil(jM280lLi1LL2))) {
                return false;
            }
            i2++;
        }
        return IL1Iii(I1I(iLilLil, j, i2), lll1ii);
    }

    public boolean ILil(llL1ii lll1ii) {
        return IL1Iii(this.f21280ILil.iIi1(this.f21278I1I), lll1ii);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final long m280lLi1LL(ILil iLil, long j, int i) {
        return iLil.m291il(j + ((long) (i * 4)));
    }

    public IL1Iii(IiL iiL, long j, int i, LlLI1 llLI1) {
        this.f21279IL1Iii = iiL;
        if (i >= 2) {
            this.f21280ILil = iiL.m12935lLi1LL();
            this.f21278I1I = j;
            this.f205il = llLI1;
            this.f200IL = i;
            this.f203iILLL1 = i - 1;
            int i2 = (i * 2) - 1;
            this.f21281Ilil = i2;
            this.f204lLi1LL = i * 2;
            this.f201IiL = i2 * 4;
            this.f202L11I = i - 1;
            return;
        }
        throw new IllegalArgumentException("Illegal degree " + i + " in tree");
    }
}
