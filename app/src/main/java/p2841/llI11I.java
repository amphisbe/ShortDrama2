package p2841;

import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.丨ll丨I11I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class llI11I extends IL11L {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34447ILL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I11IIi f20906il;

    /* JADX INFO: renamed from: I丨 */
    public abstract L1l mo17424I();

    /* JADX INFO: renamed from: iI丨Li丨lI */
    public abstract iILLl mo17425iILilI();

    public static final iILLl I1(Class cls) {
        return new iILLl(cls, "name", I11IIi.class, true, false);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static final L1l m17789iiIIi11(Class cls) {
        return new L1l(cls, "modules", I11IIi.class, false);
    }

    public void L1iI1(I11IIi i11IIi) {
        if (i11IIi == null) {
            throw new IllegalArgumentException();
        }
        I11IIi i11IIi2 = this.f20906il;
        iILLl iilllMo17425iILilI = mo17425iILilI();
        m17310L1l(i11IIi2, i11IIi, iilllMo17425iILilI);
        this.f20906il = i11IIi;
        m17323(i11IIi2, i11IIi, iilllMo17425iILilI);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I11IIi m17790LlLiLL() {
        if (this.f20906il == null) {
            synchronized (this) {
                try {
                    if (this.f20906il == null) {
                        m17316l1IIi1();
                        this.f20906il = this.f34162IL1Iii.LL1IL(new iL11ll(this.f34162IL1Iii), new iL11ll(this.f34162IL1Iii));
                        m17324LLlI1(this.f20906il, mo17425iILilI());
                    }
                } finally {
                }
            }
        }
        return this.f20906il;
    }

    public void iI(boolean z, AbstractC3828Ll1 abstractC3828Ll1) {
        if (z) {
            m17303IL(abstractC3828Ll1, m17790LlLiLL());
            Ilil(abstractC3828Ll1, this.f34447ILL);
        }
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public List m17791i11i() {
        return this.f34447ILL;
    }

    public llI11I(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20906il = null;
        this.f34447ILL = null;
        this.f34447ILL = new AbstractC3824IiL.IL1Iii(mo17424I());
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        if (l1l == mo17424I()) {
            return m17791i11i();
        }
        return super.I11L(l1l);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == mo17425iILilI()) {
            if (z) {
                return m17790LlLiLL();
            }
            L1iI1((I11IIi) abstractC3824IiL);
            return null;
        }
        return super.mo17206l(iilll, z, abstractC3824IiL);
    }
}
