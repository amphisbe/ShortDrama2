package p151lIiI11i;

import iI11.ILL;
import iI11.lL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ll.C1;
import ll.I11L;
import ll.I11li1;
import ll.llL1ii;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import p233L1.I1I;
import p233L1.lLi1LL;
import p259llii.LL1IL;
import p2841.AbstractC3824IiL;
import p2841.C3832ill;
import p2841.IlLLl;
import p2841.L1l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final I11L f31072I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final p2841.IL1Iii f31073IL1Iii;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public I1I f16918IL = null;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Object f31075Ilil = null;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Object f16919lLi1LL = null;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final C1 f31074ILil = new C1();

    public static IL1Iii IL1Iii(p2841.IL1Iii iL1Iii) {
        return new IL1Iii(iL1Iii);
    }

    public final p2841.IL1Iii I1I() {
        return this.f31073IL1Iii;
    }

    public final AbstractC3824IiL ILil(String str, int i) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        AbstractC3824IiL abstractC3824IiLM13296IL = m12900lLi1LL().m13296IL(i);
        if (abstractC3824IiLM13296IL != null) {
            m12900lLi1LL().I1I(abstractC3824IiLM13296IL, str);
            return abstractC3824IiLM13296IL;
        }
        throw new IllegalArgumentException("String placeholder is not supported for type" + i);
    }

    public final ILil Ilil(AbstractC3824IiL abstractC3824IiL, L1l l1l) {
        if (abstractC3824IiL == null || l1l == null) {
            throw new IllegalArgumentException();
        }
        ILL(abstractC3824IiL);
        m12896Ll1(l1l);
        m12899lIiI(l1l, abstractC3824IiL);
        return new ILil(this, abstractC3824IiL, l1l);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final I1I m12894IL() {
        if (this.f16918IL == null) {
            this.f16918IL = new I1I();
        }
        return this.f16918IL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final lLi1LL m12897L11I(char[] cArr, I11li1 i11li1, String str, List list, Map map, AbstractC3824IiL abstractC3824IiL, LL1IL ll1il) {
        I1I i1i = new I1I();
        I1I i1iM12894IL = m12894IL();
        this.f31074ILil.m13400llL1ii(i1iM12894IL);
        abstractC3824IiL.ILil(new llL1ii(cArr, i11li1, str, i1i, this.f31074ILil, this.f31072I1I, list, map, i1iM12894IL, ll1il));
        this.f31074ILil.I11li1();
        return i1i;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final C1 m12898iILLL1() {
        return this.f31074ILil;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final I11L m12900lLi1LL() {
        return this.f31072I1I;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Events:\n");
        C1 c1 = this.f31074ILil;
        if (c1 != null) {
            stringBuffer.append(c1.toString());
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public lLi1LL m12901il(ILL ill, Map map) {
        if (ill == null) {
            throw new IllegalArgumentException();
        }
        AbstractC3824IiL abstractC3824IiLM12895IiL = m12895IiL();
        if (abstractC3824IiLM12895IiL == null) {
            return new I1I();
        }
        char[] charArray = ill.get().toCharArray();
        I11li1 i11li1IL1Iii = I11li1.IL1Iii(ill);
        String strILil = lL.ILil(ill);
        AbstractC3824IiL abstractC3824IiLIIlLiL = abstractC3824IiLM12895IiL.iIlLiL();
        List listII = abstractC3824IiLIIlLiL instanceof C3832ill ? ((C3832ill) abstractC3824IiLIIlLiL).iI() : null;
        if (map == null) {
            map = I1L11L.ILL();
        }
        return m12897L11I(charArray, i11li1IL1Iii, strILil, listII, map, abstractC3824IiLM12895IiL, (LL1IL) ((C3832ill) abstractC3824IiLIIlLiL).L1iI1());
    }

    public IL1Iii(p2841.IL1Iii iL1Iii) {
        this.f31073IL1Iii = iL1Iii;
        this.f31072I1I = new I11L(iL1Iii);
    }

    public final void ILL(AbstractC3824IiL abstractC3824IiL) {
        if (abstractC3824IiL.m17309Ll1() == I1I()) {
        } else {
            throw new IllegalArgumentException("Node is not inside the AST");
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final AbstractC3824IiL m12895IiL() {
        AbstractC3824IiL abstractC3824IiL;
        Iterator itI1I = m12898iILLL1().I1I();
        AbstractC3824IiL abstractC3824IiLM17318lIlii = null;
        int i = -1;
        int i2 = -1;
        while (itI1I.hasNext()) {
            AbstractC3824IiL abstractC3824IiL2 = (AbstractC3824IiL) itI1I.next();
            if (!C1.Lil(abstractC3824IiL2)) {
                int iI11li1 = abstractC3824IiL2.I11li1();
                int iM17302ILl = abstractC3824IiL2.m17302ILl() + iI11li1;
                if (abstractC3824IiLM17318lIlii != null && (iI11li1 >= i || iM17302ILl <= i2)) {
                    if (iI11li1 < i) {
                        i = iI11li1;
                    } else if (iM17302ILl > i2) {
                        i2 = iM17302ILl;
                    }
                } else {
                    abstractC3824IiLM17318lIlii = abstractC3824IiL2;
                    i = iI11li1;
                    i2 = iM17302ILl;
                }
            }
        }
        if (abstractC3824IiLM17318lIlii != null) {
            int iI11li12 = abstractC3824IiLM17318lIlii.I11li1();
            int iM17302ILl2 = abstractC3824IiLM17318lIlii.m17302ILl();
            while (true) {
                int i3 = iM17302ILl2 + iI11li12;
                if (i >= iI11li12 && i2 <= i3) {
                    break;
                }
                abstractC3824IiLM17318lIlii = abstractC3824IiLM17318lIlii.m17318lIlii();
                iI11li12 = abstractC3824IiLM17318lIlii.I11li1();
                iM17302ILl2 = abstractC3824IiLM17318lIlii.m17302ILl();
            }
            AbstractC3824IiL abstractC3824IiLM17318lIlii2 = abstractC3824IiLM17318lIlii.m17318lIlii();
            while (true) {
                abstractC3824IiL = abstractC3824IiLM17318lIlii;
                abstractC3824IiLM17318lIlii = abstractC3824IiLM17318lIlii2;
                if (abstractC3824IiLM17318lIlii == null || abstractC3824IiLM17318lIlii.I11li1() != abstractC3824IiL.I11li1() || abstractC3824IiLM17318lIlii.m17302ILl() != abstractC3824IiL.m17302ILl()) {
                    break;
                }
                abstractC3824IiLM17318lIlii2 = abstractC3824IiLM17318lIlii.m17318lIlii();
            }
            return abstractC3824IiL;
        }
        return abstractC3824IiLM17318lIlii;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m12896Ll1(IlLLl ilLLl) {
        if (ilLLl.I1I()) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(ilLLl.IL1Iii()) + " is not a list property");
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m12899lIiI(IlLLl ilLLl, AbstractC3824IiL abstractC3824IiL) {
        if (ilLLl.ILil().isInstance(abstractC3824IiL)) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(ilLLl.IL1Iii()) + " is not a property of type " + abstractC3824IiL.getClass().getName());
    }
}
