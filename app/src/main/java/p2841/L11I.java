package p2841;

import com.tapjoy.TJAdUnitConstants;
import iiiL.iIlLiL;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import org.greenrobot.eclipse.jdt.core.LLL;
import org.greenrobot.eclipse.jdt.core.LlLI1;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.i1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3735il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import p046LIIi.IL;
import p077Li1.L1l;
import p165lil.iIilII1;
import p165lil.llI;
import p172ll1lLI.C3696il;
import p172ll1lLI.ILil;
import p259llii.C3812lIII;
import p259llii.L111;
import p259llii.LL1IL;

/* JADX INFO: renamed from: 丨丨丨1.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class L11I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Map f34239I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f34240IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f34242ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public String[] f20620ILl;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f20621IL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f34244Lil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public String[] f20623Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public String[] f20626lIiI;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public char[] f34243Ilil = null;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public LLL f20627lLi1LL = null;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f20625iILLL1 = 0;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f20622IiL = -1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public i1 f20624L11I = iIlLiL.f30261ILil;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public LlLLL f20628il = null;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public String f34241ILL = null;

    public AbstractC3824IiL IL1Iii(llI lli2) {
        iIilII1 iiilii1M13242il = iIilII1.m13242il(lli2, 1);
        try {
            if (this.f34243Ilil == null && this.f20627lLi1LL == null) {
                throw new IllegalStateException("source not specified");
            }
            AbstractC3824IiL abstractC3824IiLM17429IL = m17429IL(iiilii1M13242il.iIi1(1));
            I1I();
            return abstractC3824IiLM17429IL;
        } catch (Throwable th) {
            I1I();
            throw th;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static L11I m17427lLi1LL(int i) {
        return new L11I(i);
    }

    public final void I1I() {
        this.f34242ILil = 8;
        this.f34243Ilil = null;
        this.f20627lLi1LL = null;
        this.f34244Lil = 0;
        this.f20622IiL = -1;
        this.f20625iILLL1 = 0;
        this.f20624L11I = iIlLiL.f30261ILil;
        this.f34241ILL = null;
        this.f20628il = null;
        this.f20623Ll1 = null;
        this.f20626lIiI = null;
        this.f20620ILl = null;
        Hashtable hashtableILL = I1L11L.ILL();
        hashtableILL.remove("org.greenrobot.eclipse.jdt.core.compiler.taskTags");
        this.f34239I1I = hashtableILL;
    }

    public void ILL(String[] strArr, String[] strArr2, String[] strArr3, boolean z) {
        this.f20623Ll1 = strArr;
        this.f20626lIiI = strArr2;
        this.f20620ILl = strArr3;
        if (strArr3 != null && (strArr2 == null || strArr2.length != strArr3.length)) {
            throw new IllegalArgumentException();
        }
        if (z) {
            this.f34244Lil |= 32;
        }
    }

    public final List ILil() {
        L1l l1l = new L1l(new PrintWriter(System.out), new PrintWriter(System.err), false, null, null);
        ArrayList arrayList = new ArrayList();
        try {
            if ((this.f34244Lil & 32) != 0) {
                LlIII.llI.Ilil(arrayList);
            }
            String[] strArr = this.f20626lIiI;
            if (strArr != null) {
                int length = strArr.length;
                for (int i = 0; i < length; i++) {
                    String[] strArr2 = this.f20620ILl;
                    l1l.m2801iILLL1(4, arrayList, this.f20626lIiI[i], strArr2 == null ? null : strArr2[i], true, false);
                }
            }
            String[] strArr3 = this.f20623Ll1;
            if (strArr3 != null) {
                int length2 = strArr3.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    l1l.m2801iILLL1(4, arrayList, this.f20623Ll1[i2], null, false, false);
                }
            }
            ArrayList arrayList2 = l1l.f23449I1;
            if (arrayList2 != null && arrayList2.size() != 0) {
                throw new IllegalStateException("invalid environment settings");
            }
            return arrayList;
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("invalid environment settings", e);
        }
    }

    public final AbstractC3824IiL Ilil() {
        iILLL1 iilll1 = new iILLL1(this.f34239I1I, false, null);
        char[] cArr = this.f34243Ilil;
        iilll1.f20683IL = cArr;
        iilll1.f34288Ilil = cArr.length;
        iilll1.f20685Ll1.m16580i1I1I1l(cArr);
        IL1Iii iL1IiiM17236lIiI = IL1Iii.m17236lIiI(this.f34240IL1Iii, TJAdUnitConstants.String.ENABLED.equals(this.f34239I1I.get("org.greenrobot.eclipse.jdt.core.compiler.problem.enablePreviewFeatures")));
        iL1IiiM17236lIiI.m17260li11(2);
        iL1IiiM17236lIiI.m17239ILLIi(new C38551());
        if ((this.f34244Lil & 4) != 0) {
            iL1IiiM17236lIiI.iIilII1(2);
        }
        iL1IiiM17236lIiI.f34138ILL.f33809Ilil = TJAdUnitConstants.String.ENABLED.equals(this.f34239I1I.get("org.greenrobot.eclipse.jdt.core.compiler.problem.enablePreviewFeatures"));
        iilll1.m17568lIiILl1(iL1IiiM17236lIiI);
        ILil iLil = new ILil((this.f34244Lil & 8) != 0);
        C3832ill c3832illM17256lIlii = iL1IiiM17236lIiI.m17256lIlii();
        if (this.f20622IiL == -1) {
            this.f20622IiL = this.f34243Ilil.length;
        }
        int i = this.f34242ILil;
        if (i == 1) {
            ILL illI1I = iLil.I1I(this.f34243Ilil, this.f20625iILLL1, this.f20622IiL, this.f34239I1I, true);
            C3696il c3696il = iLil.f31618IL1Iii;
            int[][] iArr = c3696il.f17517IL;
            if (iArr != null) {
                iilll1.m17546iILLL1(c3832illM17256lIlii, iArr);
            }
            c3832illM17256lIlii.m17663lIIiIlL(c3696il.f31671I1I);
            if (illI1I != null) {
                AbstractC3824IiL abstractC3824IiLIIilII1 = iilll1.iIilII1(illI1I);
                m17430IiL(abstractC3824IiLIIilII1.m17309Ll1(), c3832illM17256lIlii, abstractC3824IiLIIilII1, iLil.f31618IL1Iii, null);
                iL1IiiM17236lIiI.m17260li11(0);
                iL1IiiM17236lIiI.i1(iL1IiiM17236lIiI.ILL());
                return abstractC3824IiLIIilII1;
            }
            IL[] ilArr = c3696il.f31672IL1Iii;
            if (ilArr != null) {
                c3832illM17256lIlii.LI11(ilArr);
            }
            iL1IiiM17236lIiI.m17260li11(0);
            iL1IiiM17236lIiI.i1(iL1IiiM17236lIiI.ILL());
            return c3832illM17256lIlii;
        }
        if (i != 2) {
            if (i != 4) {
                throw new IllegalStateException();
            }
            IL1Iii[] iL1IiiArrILil = iLil.ILil(this.f34243Ilil, this.f20625iILLL1, this.f20622IiL, this.f34239I1I, true, (this.f34244Lil & 4) != 0);
            C3696il c3696il2 = iLil.f31618IL1Iii;
            int[][] iArr2 = c3696il2.f17517IL;
            if (iArr2 != null) {
                iilll1.m17546iILLL1(c3832illM17256lIlii, iArr2);
            }
            c3832illM17256lIlii.m17663lIIiIlL(c3696il2.f31671I1I);
            if (iL1IiiArrILil == null) {
                IL[] ilArr2 = c3696il2.f31672IL1Iii;
                if (ilArr2 != null) {
                    c3832illM17256lIlii.LI11(ilArr2);
                }
                iL1IiiM17236lIiI.m17260li11(0);
                iL1IiiM17236lIiI.i1(iL1IiiM17236lIiI.ILL());
                return c3832illM17256lIlii;
            }
            AbstractC3824IiL abstractC3824IiLM17529Li1IL1 = iilll1.m17529Li1IL1(iL1IiiArrILil);
            int i2 = this.f20625iILLL1;
            abstractC3824IiLM17529Li1IL1.m17305L11(i2, this.f20622IiL + i2);
            m17430IiL(abstractC3824IiLM17529Li1IL1.m17309Ll1(), c3832illM17256lIlii, abstractC3824IiLM17529Li1IL1, iLil.f31618IL1Iii, null);
            iL1IiiM17236lIiI.m17260li11(0);
            iL1IiiM17236lIiI.i1(iL1IiiM17236lIiI.ILL());
            return abstractC3824IiLM17529Li1IL1;
        }
        C3735il c3735ilM13623IL = iLil.m13623IL(this.f34243Ilil, this.f20625iILLL1, this.f20622IiL, this.f34239I1I, true, (this.f34244Lil & 4) != 0);
        LL1IL ll1il = c3735ilM13623IL.f18151ILi.f1009Ll1;
        if (ll1il != null) {
            L111 l111 = iilll1.f20685Ll1;
            C3812lIII c3812lIII = new C3812lIII(l111, ll1il.IL1Iii());
            iilll1.f20685Ll1 = c3812lIII;
            iilll1.f20689lLi1LL.f19980i1I1I1l = c3812lIII;
            c3812lIII.m16580i1I1I1l(l111.f33814LlLI1);
            c3832illM17256lIlii.LiL1(ll1il);
        }
        C3696il c3696il3 = iLil.f31618IL1Iii;
        int[][] iArr3 = c3696il3.f17517IL;
        if (iArr3 != null) {
            iilll1.m17546iILLL1(c3832illM17256lIlii, iArr3);
        }
        c3832illM17256lIlii.m17663lIIiIlL(c3696il3.f31671I1I);
        LlLLL llLLLM17257llL1ii = iL1IiiM17236lIiI.m17257llL1ii();
        int i3 = this.f20625iILLL1;
        llLLLM17257llL1ii.m17305L11(i3, this.f20622IiL + i3);
        p185lil.LL1IL ll1il2 = c3735ilM13623IL.f18295lilIL;
        if (ll1il2 != null && ll1il2.f32044ii1IlLLL != 1) {
            llLLLM17257llL1ii.m17437LlLiLL().add(iilll1.LIlLi(ll1il2));
        }
        org.greenrobot.eclipse.jdt.internal.compiler.ast.L111[] l111Arr = c3735ilM13623IL.f18152Ill;
        if (l111Arr != null) {
            int length = l111Arr.length;
            for (int i4 = 0; i4 < length; i4++) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.L111 l1112 = l111Arr[i4];
                if (l1112 instanceof I11li1) {
                    iilll1.m17538L11I(l111Arr, i4, llLLLM17257llL1ii.m17437LlLiLL());
                } else {
                    IlILI ilILIM17585IillIi = iilll1.m17585IillIi(l1112);
                    if (ilILIM17585IillIi != null) {
                        llLLLM17257llL1ii.m17437LlLiLL().add(ilILIM17585IillIi);
                    }
                }
            }
        }
        m17430IiL(iL1IiiM17236lIiI, c3832illM17256lIlii, llLLLM17257llL1ii, c3696il3, ll1il);
        iL1IiiM17236lIiI.m17260li11(0);
        iL1IiiM17236lIiI.i1(iL1IiiM17236lIiI.ILL());
        return llLLLM17257llL1ii;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016b A[Catch: all -> 0x0173, TryCatch #2 {all -> 0x0173, blocks: (B:94:0x0161, B:96:0x016b, B:100:0x0176, B:105:0x0184), top: B:157:0x0161 }] */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p2841.AbstractC3824IiL m17429IL(p165lil.llI r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 533
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p2841.L11I.m17429IL(li丨l.llI):丨丨丨1.I丨iL");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m17430IiL(IL1Iii iL1Iii, C3832ill c3832ill, AbstractC3824IiL abstractC3824IiL, C3696il c3696il, LL1IL ll1il) {
        int i = c3696il.f31673ILil;
        int iLlLI1 = abstractC3824IiL.LlLI1();
        if (iLlLI1 == 8) {
            LlLLL llLLL = (LlLLL) abstractC3824IiL;
            if (i != 0) {
                p046LIIi.IL1Iii[] iL1IiiArr = c3696il.f31672IL1Iii;
                m17433iILLL1(llLLL, iL1IiiArr, ll1il);
                c3832ill.LI11(iL1IiiArr);
            }
            C3851I c3851iM17248L1l = iL1Iii.m17248L1l();
            iILiiLl iiliillM17263lL = iL1Iii.m17263lL();
            iiliillM17263lL.m17675i11LL(llLLL);
            c3851iM17248L1l.ill1LI1l().add(iiliillM17263lL);
            c3832ill.LL().add(c3851iM17248L1l);
            return;
        }
        if (iLlLI1 == 55) {
            C3851I c3851i = (C3851I) abstractC3824IiL;
            if (i != 0) {
                p046LIIi.IL1Iii[] iL1IiiArr2 = c3696il.f31672IL1Iii;
                m17433iILLL1(c3851i, iL1IiiArr2, ll1il);
                c3832ill.LI11(iL1IiiArr2);
            }
            c3832ill.LL().add(c3851i);
            return;
        }
        if (abstractC3824IiL instanceof I) {
            I i2 = (I) abstractC3824IiL;
            if (i != 0) {
                p046LIIi.IL1Iii[] iL1IiiArr3 = c3696il.f31672IL1Iii;
                m17433iILLL1(i2, iL1IiiArr3, ll1il);
                c3832ill.LI11(iL1IiiArr3);
            }
            iILilI iililiIIlLiL = iL1Iii.iIlLiL(i2);
            LlLLL llLLLM17257llL1ii = iL1Iii.m17257llL1ii();
            llLLLM17257llL1ii.m17437LlLiLL().add(iililiIIlLiL);
            iILiiLl iiliillM17263lL2 = iL1Iii.m17263lL();
            iiliillM17263lL2.m17675i11LL(llLLLM17257llL1ii);
            C3851I c3851iM17248L1l2 = iL1Iii.m17248L1l();
            c3851iM17248L1l2.ill1LI1l().add(iiliillM17263lL2);
            c3832ill.LL().add(c3851iM17248L1l2);
        }
    }

    public void Lil(LLL lll2) {
        this.f20627lLi1LL = lll2;
        this.f34243Ilil = null;
        if (lll2 != null) {
            LlLLL llLLLMo14419i11LL = lll2.mo14419i11LL();
            this.f20628il = llLLLMo14419i11LL;
            Map<String, String> mapMo14476ILLIi = llLLLMo14419i11LL.mo14476ILLIi(true);
            mapMo14476ILLIi.remove("org.greenrobot.eclipse.jdt.core.compiler.taskTags");
            this.f34239I1I = mapMo14476ILLIi;
        }
    }

    public void LlLI1(char[] cArr) {
        this.f34243Ilil = cArr;
        this.f20627lLi1LL = null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m17431Ll1(int i) {
        if (i != 8 && i != 4 && i != 1 && i != 2) {
            throw new IllegalArgumentException();
        }
        this.f34242ILil = i;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m17432L11I(boolean z) {
        if (z) {
            this.f34244Lil |= 16;
        } else {
            this.f34244Lil &= -17;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m17433iILLL1(AbstractC3824IiL abstractC3824IiL, p046LIIi.IL1Iii[] iL1IiiArr, LL1IL ll1il) {
        abstractC3824IiL.ILil(new ILL(iL1IiiArr));
        if (ll1il != null) {
            abstractC3824IiL.ILil(new C3845il(iL1IiiArr, ll1il));
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m17434lIiI(boolean z) {
        if (z) {
            this.f34244Lil |= 1;
        } else {
            this.f34244Lil &= -2;
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m17435llL1ii(String str) {
        this.f34241ILL = str;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m17436il(Map map) {
        Map mapILL = map == null ? I1L11L.ILL() : new HashMap(map);
        mapILL.remove("org.greenrobot.eclipse.jdt.core.compiler.taskTags");
        this.f34239I1I = mapILL;
    }

    public L11I(int i) {
        if (i != 2 && i != 3 && i != 4) {
            switch (i) {
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        }
        this.f34240IL1Iii = i;
        I1I();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m17428ILl(LlLI1 llLI1) {
        Lil(llLI1);
    }
}
