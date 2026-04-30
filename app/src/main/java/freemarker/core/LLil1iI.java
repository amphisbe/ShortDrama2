package freemarker.core;

import java.util.Collections;
import java.util.Enumeration;
import javax.swing.tree.TreeNode;

/* JADX INFO: renamed from: freemarker.core.LL丨il1iI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class LLil1iI extends ilI1ILI implements TreeNode {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f14670I1L11L;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public LLil1iI[] f29557LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f14671iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public LLil1iI f14672lliiI1;

    public abstract LLil1iI[] I1(Environment environment);

    public final LLil1iI ILI1Ll() {
        LLil1iI lLil1iIM9528iILiiLl = this;
        while (!lLil1iIM9528iILiiLl.lI1I1() && !(lLil1iIM9528iILiiLl instanceof LLIl11l) && !(lLil1iIM9528iILiiLl instanceof C3257Ll1)) {
            lLil1iIM9528iILiiLl = lLil1iIM9528iILiiLl.m9528iILiiLl();
        }
        return lLil1iIM9528iILiiLl;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public final String mo9438L111() {
        return mo9467lIIiIlL(true);
    }

    public boolean LII() {
        return false;
    }

    public boolean LIlLi(boolean z) {
        return false;
    }

    public final String LL() {
        return mo9467lIIiIlL(false);
    }

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public final void m9521Li1IL1() {
        this.f14670I1L11L = 0;
        this.f14672lliiI1 = null;
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public final LLil1iI m9524iI1LI() {
        LLil1iI lLil1iIM9527i1I1I1l = this;
        while (!lLil1iIM9527i1I1I1l.lI1I1() && !(lLil1iIM9527i1I1I1l instanceof LLIl11l) && !(lLil1iIM9527i1I1I1l instanceof C3257Ll1)) {
            lLil1iIM9527i1I1I1l = lLil1iIM9527i1I1I1l.m9527i1I1I1l();
        }
        return lLil1iIM9527i1I1I1l;
    }

    /* JADX INFO: renamed from: lIIiIlL丨 */
    public abstract String mo9467lIIiIlL(boolean z);

    public boolean li() {
        return false;
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public int m95301(TreeNode treeNode) {
        for (int i = 0; i < this.f14671iI1iI; i++) {
            if (this.f29557LLL[i].equals(treeNode)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public boolean mo95311iIl() {
        return false;
    }

    public static String Liil1L1l(LLil1iI[] lLil1iIArr) {
        if (lLil1iIArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (LLil1iI lLil1iI : lLil1iIArr) {
            if (lLil1iI == null) {
                break;
            }
            sb.append(lLil1iI.mo9438L111());
        }
        return sb.toString();
    }

    public final void I1IILIIL(LLil1iI lLil1iI) {
        lL(this.f14671iI1iI, lLil1iI);
    }

    public int LI11() {
        return this.f14671iI1iI;
    }

    public final String LiL1() {
        return Liil1L1l(this.f29557LLL);
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public void m9522iI1L1Ll(int i, LLil1iI lLil1iI) {
        if (i < this.f14671iI1iI && i >= 0) {
            this.f29557LLL[i] = lLil1iI;
            lLil1iI.f14670I1L11L = i;
            lLil1iI.f14672lliiI1 = this;
        } else {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + this.f14671iI1iI);
        }
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public final LLil1iI[] m9523iIl1il() {
        return this.f29557LLL;
    }

    public LLil1iI iIlL1(boolean z) {
        int i = this.f14671iI1iI;
        if (i != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                LLil1iI lLil1iIIIlL1 = this.f29557LLL[i2].iIlL1(z);
                this.f29557LLL[i2] = lLil1iIIIlL1;
                lLil1iIIIlL1.f14672lliiI1 = this;
                lLil1iIIIlL1.f14670I1L11L = i2;
            }
            int i3 = 0;
            while (i3 < i) {
                if (this.f29557LLL[i3].LIlLi(z)) {
                    i--;
                    int i4 = i3;
                    while (i4 < i) {
                        LLil1iI[] lLil1iIArr = this.f29557LLL;
                        int i5 = i4 + 1;
                        LLil1iI lLil1iI = lLil1iIArr[i5];
                        lLil1iIArr[i4] = lLil1iI;
                        lLil1iI.f14670I1L11L = i4;
                        i4 = i5;
                    }
                    this.f29557LLL[i] = null;
                    this.f14671iI1iI = i;
                    i3--;
                }
                i3++;
            }
            if (i == 0) {
                this.f29557LLL = null;
                return this;
            }
            LLil1iI[] lLil1iIArr2 = this.f29557LLL;
            if (i < lLil1iIArr2.length && i <= (lLil1iIArr2.length * 3) / 4) {
                LLil1iI[] lLil1iIArr3 = new LLil1iI[i];
                for (int i6 = 0; i6 < i; i6++) {
                    lLil1iIArr3[i6] = this.f29557LLL[i6];
                }
                this.f29557LLL = lLil1iIArr3;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public final void m9525iLiLI(int i) {
        int i2 = this.f14671iI1iI;
        LLil1iI[] lLil1iIArr = new LLil1iI[i];
        for (int i3 = 0; i3 < i2; i3++) {
            lLil1iIArr[i3] = this.f29557LLL[i3];
        }
        this.f29557LLL = lLil1iIArr;
    }

    public Enumeration ill1LI1l() {
        LLil1iI[] lLil1iIArr = this.f29557LLL;
        return lLil1iIArr != null ? new lL1i(lLil1iIArr, this.f14671iI1iI) : Collections.enumeration(Collections.EMPTY_LIST);
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public final LLil1iI m9527i1I1I1l() {
        if (this.f14671iI1iI == 0) {
            return null;
        }
        return this.f29557LLL[0];
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public final LLil1iI m9528iILiiLl() {
        int i = this.f14671iI1iI;
        if (i == 0) {
            return null;
        }
        return this.f29557LLL[i - 1];
    }

    public boolean lI1I1() {
        return this.f14671iI1iI == 0;
    }

    public final void lL(int i, LLil1iI lLil1iI) {
        int i2 = this.f14671iI1iI;
        LLil1iI[] lLil1iIArr = this.f29557LLL;
        if (lLil1iIArr == null) {
            lLil1iIArr = new LLil1iI[6];
            this.f29557LLL = lLil1iIArr;
        } else if (i2 == lLil1iIArr.length) {
            m9525iLiLI(i2 != 0 ? i2 * 2 : 1);
            lLil1iIArr = this.f29557LLL;
        }
        for (int i3 = i2; i3 > i; i3--) {
            LLil1iI lLil1iI2 = lLil1iIArr[i3 - 1];
            lLil1iI2.f14670I1L11L = i3;
            lLil1iIArr[i3] = lLil1iI2;
        }
        lLil1iI.f14670I1L11L = i;
        lLil1iI.f14672lliiI1 = this;
        lLil1iIArr[i] = lLil1iI;
        this.f14671iI1iI = i2 + 1;
    }

    public LLil1iI lLIL1() {
        int i;
        LLil1iI lLil1iI = this.f14672lliiI1;
        if (lLil1iI != null && (i = this.f14670I1L11L) > 0) {
            return lLil1iI.f29557LLL[i - 1];
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public final LLil1iI m9529l() {
        return this.f14672lliiI1;
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public LLil1iI m9533IillIi() {
        LLil1iI lLil1iI = this.f14672lliiI1;
        if (lLil1iI == null) {
            return null;
        }
        int i = this.f14670I1L11L;
        if (i + 1 < lLil1iI.f14671iI1iI) {
            return lLil1iI.f29557LLL[i + 1];
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public final LLil1iI m9534i11LL(int i) {
        return this.f29557LLL[i];
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public LLil1iI m9526iil1() {
        LLil1iI lLil1iIM9533IillIi = m9533IillIi();
        if (lLil1iIM9533IillIi != null) {
            return lLil1iIM9533IillIi.m9524iI1LI();
        }
        LLil1iI lLil1iI = this.f14672lliiI1;
        if (lLil1iI != null) {
            return lLil1iI.m9526iil1();
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public LLil1iI m9532ILI() {
        LLil1iI lLil1iILLIL1 = lLIL1();
        if (lLil1iILLIL1 != null) {
            return lLil1iILLIL1.ILI1Ll();
        }
        LLil1iI lLil1iI = this.f14672lliiI1;
        if (lLil1iI != null) {
            return lLil1iI.m9532ILI();
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public final void m9535ili(C3330lilli c3330lilli) {
        LLil1iI[] lLil1iIArrILil = c3330lilli.ILil();
        int iI1I = c3330lilli.I1I();
        for (int i = 0; i < iI1I; i++) {
            LLil1iI lLil1iI = lLil1iIArrILil[i];
            lLil1iI.f14670I1L11L = i;
            lLil1iI.f14672lliiI1 = this;
        }
        this.f29557LLL = lLil1iIArrILil;
        this.f14671iI1iI = iI1I;
    }
}
