package Il1iLLi;

import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;

/* JADX INFO: renamed from: Il1iLLi.丨IlL1ll1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IlL1ll1 extends AbstractC3741ILl {

    /* JADX INFO: renamed from: II丨L, reason: contains not printable characters */
    public AbstractC3741ILl f478IIL;

    /* JADX INFO: renamed from: 丨Li丨lil, reason: contains not printable characters */
    public IlL1ll1 f479Lilil;

    /* JADX INFO: renamed from: 丨LlI丨1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] f480LlI1;

    public IlL1ll1(char[][] cArr, LiL1 liL1) {
        this.f32435l1 = cArr;
        this.f32434iIL = cArr[cArr.length - 1];
        this.f18399lll = liL1;
        this.f480LlI1 = null;
        this.f479Lilil = this;
        LLii1I();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean L1iI1(int i) {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
    public boolean mo837iLI() {
        return true;
    }

    /* JADX INFO: renamed from: 丨1ILLL1, reason: contains not printable characters */
    public void m8391ILLL1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, C3742il c3742il) {
        AbstractC3741ILl abstractC3741ILl = this.f478IIL;
        if (abstractC3741ILl != null) {
            lil.mo599Lii(this, abstractC3741ILl, c3742il);
            return;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f480LlI1;
        if (lilArr == null) {
            this.f480LlI1 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{lil};
            return;
        }
        int length = lilArr.length;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[1 + length];
        this.f480LlI1 = lilArr2;
        System.arraycopy(lilArr, 0, lilArr2, 0, length);
        this.f480LlI1[length] = lil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LLi丨l */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo609LLil() {
        return this.f479Lilil;
    }

    public void Ll11(AbstractC3741ILl abstractC3741ILl, C3742il c3742il) {
        if (this.f478IIL == abstractC3741ILl) {
            return;
        }
        this.f478IIL = abstractC3741ILl;
        c3742il.lLIL1(this, abstractC3741ILl);
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f480LlI1;
        if (lilArr != null) {
            int length = lilArr.length;
            for (int i = 0; i < length; i++) {
                this.f480LlI1[i].mo599Lii(this, abstractC3741ILl, c3742il);
            }
        }
    }

    /* JADX INFO: renamed from: i丨li丨, reason: contains not printable characters */
    public AbstractC3741ILl m838ili(C3742il c3742il, boolean z) {
        IlL1ll1 ilL1ll1 = this.f479Lilil;
        if (this != ilL1ll1) {
            AbstractC3741ILl abstractC3741ILlM838ili = ilL1ll1.m838ili(c3742il, z);
            return (z && abstractC3741ILlM838ili != null && abstractC3741ILlM838ili.m14851IL11L()) ? (AbstractC3741ILl) c3742il.m14957lL(abstractC3741ILlM838ili, this.f18425II) : this.f478IIL;
        }
        AbstractC3741ILl abstractC3741ILlLlI = this.f478IIL;
        if (abstractC3741ILlLlI == null) {
            char[] cArr = this.f32435l1[r0.length - 1];
            AbstractC3741ILl abstractC3741ILlM693 = this.f18399lll.m693(cArr);
            if (abstractC3741ILlM693 == this || abstractC3741ILlM693 == null) {
                LiL1 liL1 = this.f18399lll;
                if (liL1 instanceof IL1iLI) {
                    abstractC3741ILlM693 = c3742il.m14913IL(liL1, cArr, liL1.f21610iLl);
                } else if (abstractC3741ILlM693 == this) {
                    abstractC3741ILlM693 = c3742il.Ilil(this.f32435l1, liL1.f21610iLl);
                }
            }
            if ((abstractC3741ILlM693 == null || abstractC3741ILlM693 == this) && p046LIIi.ILil.m1967lIlii(FilenameUtils.EXTENSION_SEPARATOR, cArr)) {
                abstractC3741ILlM693 = c3742il.m14913IL(this.f18399lll, p046LIIi.ILil.iIilII1(cArr, FilenameUtils.EXTENSION_SEPARATOR, Typography.dollar), this.f18399lll.f21610iLl);
            }
            if (abstractC3741ILlM693 == null || abstractC3741ILlM693 == this) {
                if ((this.f18424ILlLl & 128) == 0 && !c3742il.f32601iLl) {
                    c3742il.f18596Ill.lI1(this.f32435l1, c3742il.f18611lILiL.f18606ILlLl, c3742il.f18607II);
                }
                abstractC3741ILlLlI = c3742il.llI(null, this.f32435l1);
            } else {
                abstractC3741ILlLlI = abstractC3741ILlM693;
            }
            Ll11(abstractC3741ILlLlI, c3742il);
        }
        return z ? (AbstractC3741ILl) c3742il.iIlLiL(abstractC3741ILlLlI) : abstractC3741ILlLlI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo598(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        AbstractC3741ILl abstractC3741ILl = this.f478IIL;
        if (abstractC3741ILl != null) {
            return abstractC3741ILl.mo598(lil);
        }
        IlL1ll1 ilL1ll1 = new IlL1ll1(this);
        m8391ILLL1(ilL1ll1, null);
        return ilL1ll1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨Li丨i */
    public void mo599Lii(IlL1ll1 ilL1ll1, AbstractC3741ILl abstractC3741ILl, C3742il c3742il) {
        if (this.f478IIL != null) {
            return;
        }
        AbstractC3741ILl abstractC3741ILl2 = (AbstractC3741ILl) abstractC3741ILl.mo598(null);
        this.f478IIL = abstractC3741ILl2;
        abstractC3741ILl2.mo587IiIi(m14856iILilI(), c3742il.f18600i1i.f19117iiIIi11);
        c3742il.lLIL1(this, abstractC3741ILl2);
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f480LlI1;
        if (lilArr != null) {
            int length = lilArr.length;
            for (int i = 0; i < length; i++) {
                this.f480LlI1[i].mo599Lii(this, abstractC3741ILl2, c3742il);
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int mo840() {
        char[][] cArr = this.f32435l1;
        return p046LIIi.ILil.m1979(Typography.dollar, cArr[cArr.length - 1], 1);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨l丨 */
    public String mo580ill() {
        return toString();
    }

    public String toString() {
        String strM1960iILilI;
        if (m14866i11i()) {
            return String.valueOf(super.mo6001()) + "(unresolved)";
        }
        StringBuilder sb = new StringBuilder("Unresolved type ");
        char[][] cArr = this.f32435l1;
        if (cArr != null) {
            strM1960iILilI = p046LIIi.ILil.m1960iILilI(cArr);
        } else {
            strM1960iILilI = "UNNAMED";
        }
        sb.append(strM1960iILilI);
        return sb.toString();
    }

    public IlL1ll1(IlL1ll1 ilL1ll1) {
        super(ilL1ll1);
        this.f478IIL = ilL1ll1.f478IIL;
        this.f480LlI1 = null;
        this.f479Lilil = ilL1ll1.f479Lilil;
    }
}
