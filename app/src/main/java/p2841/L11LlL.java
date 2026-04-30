package p2841;

import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class L11LlL extends AbstractC3824IiL {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f34167ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20532Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public I f20533lIiI;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public iL11ll f20534il;

    public abstract L1l I1();

    public abstract LilI L1iI1();

    public abstract iILLl ill1LI1l();

    public abstract iILLl l1Lll();

    public static final iILLl I1IILIIL(Class cls) {
        return new iILLl(cls, "initializer", I.class, false, true);
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static final iILLl m17330lIIiIlL(Class cls) {
        return new iILLl(cls, "name", iL11ll.class, true, false);
    }

    public static final LilI lL(Class cls) {
        return new LilI(cls, "extraDimensions", Integer.TYPE, true);
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static final L1l m17331i11i(Class cls) {
        return new L1l(cls, "extraDimensions2", ILLIi.class, true);
    }

    public void Liil1L1l(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iILLl iilllIll1LI1l = ill1LI1l();
        iL11ll il11ll2 = this.f20534il;
        m17310L1l(il11ll2, il11ll, iilllIll1LI1l);
        this.f20534il = il11ll;
        m17323(il11ll2, il11ll, iilllIll1LI1l);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int m17333LlLiLL() {
        AbstractC3824IiL.IL1Iii iL1Iii = this.f20532Ll1;
        return iL1Iii == null ? this.f34167ILL : iL1Iii.size();
    }

    public List iI() {
        if (this.f20532Ll1 == null) {
            m17314ili11();
        }
        return this.f20532Ll1;
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public Liil1L1l m17334iIl1il() {
        return this.f34162IL1Iii.m17258lLi1LL().I11li1(this);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public iL11ll m17335iILilI() {
        if (this.f20534il == null) {
            synchronized (this) {
                try {
                    if (this.f20534il == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20534il = il11ll;
                        m17324LLlI1(il11ll, ill1LI1l());
                    }
                } finally {
                }
            }
        }
        return this.f20534il;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public I m17336iiIIi11() {
        return this.f20533lIiI;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public final void m17337i11LL(int i) {
        if (this.f20532Ll1 != null) {
            m17299I1L11L();
        }
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        LilI lilIL1iI1 = L1iI1();
        m17321iILLl(lilIL1iI1);
        this.f34167ILL = i;
        llI(lilIL1iI1);
    }

    public L11LlL(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20534il = null;
        this.f34167ILL = 0;
        this.f20532Ll1 = null;
        this.f20533lIiI = null;
        if (iL1Iii.f34137IL1Iii >= 8) {
            this.f20532Ll1 = new AbstractC3824IiL.IL1Iii(m17332I());
        }
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final L1l m17332I() {
        return I1();
    }

    public void LI11(int i) {
        m17337i11LL(i);
    }

    public void LiL1(I i) {
        iILLl iilllL1Lll = l1Lll();
        I i2 = this.f20533lIiI;
        m17310L1l(i2, i, iilllL1Lll);
        this.f20533lIiI = i;
        m17323(i2, i, iilllL1Lll);
    }
}
