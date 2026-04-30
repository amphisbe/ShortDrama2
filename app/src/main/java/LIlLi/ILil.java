package LiLli;

import com.safedk.android.analytics.brandsafety.m;
import com.tapjoy.TJAdUnitConstants;
import com.thinkup.core.common.n.mo;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import p2841.AbstractC3823ILl;
import p2841.AbstractC3824IiL;
import p2841.AbstractC3826Lil;
import p2841.AbstractC3828Ll1;
import p2841.C1;
import p2841.C1151;
import p2841.C1iIl;
import p2841.C3825Li1l;
import p2841.C3827LlIl;
import p2841.C3829iIL;
import p2841.C3830iLiLI;
import p2841.C3831il;
import p2841.C3832ill;
import p2841.C3835l11;
import p2841.C3836l1L;
import p2841.C3837lIII;
import p2841.C3838lL;
import p2841.C3839li11;
import p2841.C3841IiIi;
import p2841.C3842L;
import p2841.C3843L1l;
import p2841.C3846ili;
import p2841.C3847lL;
import p2841.C3848l;
import p2841.C38491;
import p2841.C3850IiL;
import p2841.C3851I;
import p2841.C3852LLlI1;
import p2841.C3854l1L;
import p2841.I;
import p2841.I11IIi;
import p2841.I11L;
import p2841.I11li1;
import p2841.I1LilL;
import p2841.I1i1LL1;
import p2841.IIi;
import p2841.IIi1II;
import p2841.IIiI;
import p2841.IL1;
import p2841.IL11L;
import p2841.ILI1Ll;
import p2841.ILLIi;
import p2841.IiILI;
import p2841.IiL;
import p2841.IiLi;
import p2841.IillIi;
import p2841.IlILI;
import p2841.IlL1ll1;
import p2841.Ili;
import p2841.IliI;
import p2841.IliLL1i;
import p2841.L11;
import p2841.L111;
import p2841.L11LlL;
import p2841.L1iI1;
import p2841.L1li1;
import p2841.LI1;
import p2841.LI1l;
import p2841.LII;
import p2841.LIIIiI;
import p2841.LIIlL;
import p2841.LIiiILi;
import p2841.LIl;
import p2841.LIlIlIL;
import p2841.LIlLi;
import p2841.LL1IL;
import p2841.LLIIllII;
import p2841.LLii1I;
import p2841.LLil;
import p2841.LLlIiil;
import p2841.Li1IL1;
import p2841.Lii1ii;
import p2841.Ll1;
import p2841.LlLLL;
import p2841.LlLiLL;
import p2841.LllL;
import p2841.i1;
import p2841.i11i;
import p2841.i1I1I1l;
import p2841.i1iL1;
import p2841.i1lL1l;
import p2841.iI;
import p2841.iI1L1Ll;
import p2841.iI1LI;
import p2841.iIIi1;
import p2841.iILiiLl;
import p2841.iILilI;
import p2841.iIi1;
import p2841.iIlLiL;
import p2841.iIli1;
import p2841.iL11ll;
import p2841.ii1;
import p2841.iiIIi11;
import p2841.iiLL;
import p2841.iil1;
import p2841.il1L;
import p2841.ili11;
import p2841.illl;
import p2841.l;
import p2841.l1IIi1;
import p2841.l1ILIl;
import p2841.lI11lLL;
import p2841.lI1I1;
import p2841.lILi1lLl;
import p2841.lIiI;
import p2841.lIiILl1;
import p2841.lIlIl;
import p2841.lIlii;
import p2841.li;
import p2841.llI;
import p2841.llI11I;
import p2841.llL1ii;
import p2841.lliiI1;
import p2841.llliI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILil extends AbstractC3828Ll1 {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f22926ILil = 0;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public StringBuffer f22925IL1Iii = new StringBuffer();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2322iILLL1() {
        for (int i = 0; i < this.f22926ILil; i++) {
            this.f22925IL1Iii.append("  ");
        }
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(llL1ii lll1ii) {
        if (lll1ii.iI() != null) {
            lll1ii.iI().ILil(this);
        }
        m2322iILLL1();
        m2321L11I(lll1ii.l1Lll());
        this.f22925IL1Iii.append("@interface ");
        lll1ii.m17718lIIiIlL().ILil(this);
        this.f22925IL1Iii.append(" {");
        Iterator it = lll1ii.ill1LI1l().iterator();
        while (it.hasNext()) {
            ((LL1IL) it.next()).ILil(this);
        }
        this.f22925IL1Iii.append("}\n");
        return false;
    }

    public String ILil() {
        return this.f22925IL1Iii.toString();
    }

    public final void LlLI1(List list) {
        this.f22925IL1Iii.append("::");
        if (list.isEmpty()) {
            return;
        }
        this.f22925IL1Iii.append(Typography.less);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((LllL) it.next()).ILil(this);
            if (it.hasNext()) {
                this.f22925IL1Iii.append(AbstractJsonLexerKt.COMMA);
            }
        }
        this.f22925IL1Iii.append(Typography.greater);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m2325llL1ii(AbstractC3824IiL abstractC3824IiL) {
        this.f22925IL1Iii.append("switch (");
        boolean z = abstractC3824IiL instanceof LI1;
        if (z) {
            ((LI1) abstractC3824IiL).m17359LlLiLL().ILil(this);
        } else if (abstractC3824IiL instanceof IiILI) {
            ((IiILI) abstractC3824IiL).iI().ILil(this);
        }
        this.f22925IL1Iii.append(") ");
        this.f22925IL1Iii.append("{\n");
        this.f22926ILil++;
        if (z) {
            Iterator it = ((LI1) abstractC3824IiL).I1().iterator();
            while (it.hasNext()) {
                ((IlILI) it.next()).ILil(this);
                this.f22926ILil--;
            }
        } else if (abstractC3824IiL instanceof IiILI) {
            Iterator it2 = ((IiILI) abstractC3824IiL).m17329iiIIi11().iterator();
            while (it2.hasNext()) {
                ((IlILI) it2.next()).ILil(this);
                this.f22926ILil--;
            }
        }
        this.f22926ILil--;
        m2322iILLL1();
        this.f22925IL1Iii.append("}\n");
    }

    public static LllL I1I(iI1L1Ll ii1l1ll) {
        return ii1l1ll.Liil1L1l();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static I11IIi m2316IL(C3851I c3851i) {
        return c3851i.m17808iI1LI();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static List m2317Ll1(iI1L1Ll ii1l1ll) {
        return ii1l1ll.m17448iI1L1Ll();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static C3851I m2318lLi1LL(C3831il c3831il) {
        return c3831il.m17638LlLiLL();
    }

    public final I11IIi IL1Iii(IIi iIi) {
        return iIi.m17290iILilI();
    }

    public final List ILL(C3851I c3851i) {
        return c3851i.m17809iil1();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m2319ILl(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AbstractC3826Lil) it.next()).ILil(this);
            this.f22925IL1Iii.append(' ');
        }
    }

    public final I Ilil(C3829iIL c3829iIL) {
        return c3829iIL.m17481LlLiLL();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m2320IiL(int i) {
        if (IIi1II.m17228i11i(i)) {
            this.f22925IL1Iii.append("public ");
        }
        if (IIi1II.I1(i)) {
            this.f22925IL1Iii.append("protected ");
        }
        if (IIi1II.m17225iILilI(i)) {
            this.f22925IL1Iii.append("private ");
        }
        if (IIi1II.L1iI1(i)) {
            this.f22925IL1Iii.append("static ");
        }
        if (IIi1II.m17224LlLiLL(i)) {
            this.f22925IL1Iii.append("abstract ");
        }
        if (IIi1II.m17223I(i)) {
            this.f22925IL1Iii.append("final ");
        }
        if (IIi1II.l1Lll(i)) {
            this.f22925IL1Iii.append("synchronized ");
        }
        if (IIi1II.ill1LI1l(i)) {
            this.f22925IL1Iii.append("volatile ");
        }
        if (IIi1II.m17226iiIIi11(i)) {
            this.f22925IL1Iii.append("native ");
        }
        if (IIi1II.lL(i)) {
            this.f22925IL1Iii.append("strictfp ");
        }
        if (IIi1II.I1IILIIL(i)) {
            this.f22925IL1Iii.append("transient ");
        }
    }

    public final void Lil(I11L i11l) {
        i11l.lL().ILil(this);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m2321L11I(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AbstractC3824IiL) it.next()).ILil(this);
            this.f22925IL1Iii.append(" ");
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m2323lIiI(llI11I lli11i, String str) {
        m2322iILLL1();
        this.f22925IL1Iii.append(str);
        this.f22925IL1Iii.append(" ");
        lli11i.m17790LlLiLL().ILil(this);
        m2326il(lli11i.m17791i11i(), "to");
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m2324lIlii(AbstractC3823ILl abstractC3823ILl) {
        if (abstractC3823ILl.m17309Ll1().IL1Iii() >= 8) {
            m2319ILl(abstractC3823ILl.L1iI1());
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m2326il(List list, String str) {
        if (list.size() > 0) {
            this.f22925IL1Iii.append(" " + str + " ");
            ((LllL) list.get(0)).ILil(this);
            int size = list.size();
            for (int i = 1; i < size; i++) {
                this.f22925IL1Iii.append(",");
                ((LllL) list.get(0)).ILil(this);
            }
        }
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lIlii lilii) {
        if (lilii.iI() != null) {
            lilii.iI().ILil(this);
        }
        m2322iILLL1();
        m2321L11I(lilii.l1Lll());
        lilii.m17722i11LL().ILil(this);
        this.f22925IL1Iii.append(" ");
        lilii.m17721lIIiIlL().ILil(this);
        this.f22925IL1Iii.append("()");
        if (lilii.ill1LI1l() != null) {
            this.f22925IL1Iii.append(" default ");
            lilii.ill1LI1l().ILil(this);
        }
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iIi1 iii1) {
        this.f22925IL1Iii.append("{\n");
        this.f22926ILil++;
        Iterator it = iii1.iI().iterator();
        while (it.hasNext()) {
            ((LL1IL) it.next()).ILil(this);
        }
        this.f22926ILil--;
        m2322iILLL1();
        this.f22925IL1Iii.append("}\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iIlLiL iillil) {
        iillil.m17495LlLiLL().ILil(this);
        this.f22925IL1Iii.append("[");
        iillil.m17494I().ILil(this);
        this.f22925IL1Iii.append("]");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(I11li1 i11li1) {
        this.f22925IL1Iii.append("new ");
        I11L i11lM17210iiIIi11 = i11li1.m17210iiIIi11();
        int iL1Lll = i11lM17210iiIIi11.l1Lll();
        i11lM17210iiIIi11.I1IILIIL().ILil(this);
        Iterator it = i11li1.m17209LlLiLL().iterator();
        while (it.hasNext()) {
            this.f22925IL1Iii.append("[");
            ((I) it.next()).ILil(this);
            this.f22925IL1Iii.append("]");
            iL1Lll--;
        }
        for (int i = 0; i < iL1Lll; i++) {
            this.f22925IL1Iii.append("[]");
        }
        if (i11li1.m17208I() != null) {
            i11li1.m17208I().ILil(this);
        }
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3847lL c3847lL) {
        this.f22925IL1Iii.append("{");
        Iterator it = c3847lL.m17786LlLiLL().iterator();
        while (it.hasNext()) {
            ((I) it.next()).ILil(this);
            if (it.hasNext()) {
                this.f22925IL1Iii.append(",");
            }
        }
        this.f22925IL1Iii.append("}");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(I11L i11l) {
        if (i11l.m17309Ll1().IL1Iii() < 8) {
            Lil(i11l);
            this.f22925IL1Iii.append("[]");
        } else {
            i11l.I1IILIIL().ILil(this);
            List listL1iI1 = i11l.L1iI1();
            int size = listL1iI1.size();
            for (int i = 0; i < size; i++) {
                ((ILLIi) listL1iI1.get(i)).ILil(this);
            }
        }
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(llliI lllii) {
        m2322iILLL1();
        this.f22925IL1Iii.append("assert ");
        lllii.iI().ILil(this);
        if (lllii.m17734LlLiLL() != null) {
            this.f22925IL1Iii.append(" : ");
            lllii.m17734LlLiLL().ILil(this);
        }
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3848l c3848l) {
        c3848l.m17794LlLiLL().ILil(this);
        this.f22925IL1Iii.append(c3848l.m17793I().toString());
        c3848l.m17795iiIIi11().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LlLLL llLLL) {
        this.f22925IL1Iii.append("{\n");
        this.f22926ILil++;
        Iterator it = llLLL.m17437LlLiLL().iterator();
        while (it.hasNext()) {
            ((IlILI) it.next()).ILil(this);
        }
        this.f22926ILil--;
        m2322iILLL1();
        this.f22925IL1Iii.append("}\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3837lIII c3837lIII) {
        m2322iILLL1();
        this.f22925IL1Iii.append("/* */");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(L111 l111) {
        if (l111.m17344LlLiLL()) {
            this.f22925IL1Iii.append("true");
            return false;
        }
        this.f22925IL1Iii.append(TJAdUnitConstants.String.FALSE);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3852LLlI1 c3852LLlI1) {
        m2322iILLL1();
        this.f22925IL1Iii.append("break");
        if (c3852LLlI1.m17816LlLiLL() != null) {
            this.f22925IL1Iii.append(" ");
            c3852LLlI1.m17816LlLiLL().ILil(this);
        }
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C1151 c1151) {
        this.f22925IL1Iii.append("(");
        c1151.m17798I().ILil(this);
        this.f22925IL1Iii.append(")");
        c1151.m17799LlLiLL().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(llI lli2) {
        this.f22925IL1Iii.append("catch (");
        lli2.m17730LlLiLL().ILil(this);
        this.f22925IL1Iii.append(") ");
        lli2.iI().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(l1IIi1 l1iii1) {
        this.f22925IL1Iii.append(l1iii1.m17688LlLiLL());
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IIi iIi) {
        if (iIi.m17291iiIIi11() != null) {
            iIi.m17291iiIIi11().ILil(this);
            this.f22925IL1Iii.append(mo.ono);
        }
        this.f22925IL1Iii.append("new ");
        if (iIi.m17309Ll1().IL1Iii() == 2) {
            IL1Iii(iIi).ILil(this);
        }
        if (iIi.m17309Ll1().IL1Iii() >= 3) {
            if (!iIi.m17294i11LL().isEmpty()) {
                this.f22925IL1Iii.append("<");
                Iterator it = iIi.m17294i11LL().iterator();
                while (it.hasNext()) {
                    ((LllL) it.next()).ILil(this);
                    if (it.hasNext()) {
                        this.f22925IL1Iii.append(",");
                    }
                }
                this.f22925IL1Iii.append(">");
            }
            iIi.I1().ILil(this);
        }
        this.f22925IL1Iii.append("(");
        Iterator it2 = iIi.m17289LlLiLL().iterator();
        while (it2.hasNext()) {
            ((I) it2.next()).ILil(this);
            if (it2.hasNext()) {
                this.f22925IL1Iii.append(",");
            }
        }
        this.f22925IL1Iii.append(")");
        if (iIi.m17288I() == null) {
            return false;
        }
        iIi.m17288I().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3832ill c3832ill) {
        if (c3832ill.m17309Ll1().IL1Iii() >= 9 && c3832ill.m17661iILilI() != null) {
            c3832ill.m17661iILilI().ILil(this);
        }
        if (c3832ill.I1() != null) {
            c3832ill.I1().ILil(this);
        }
        Iterator it = c3832ill.lL().iterator();
        while (it.hasNext()) {
            ((iI1LI) it.next()).ILil(this);
        }
        Iterator it2 = c3832ill.LL().iterator();
        while (it2.hasNext()) {
            ((lIiI) it2.next()).ILil(this);
        }
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(L11 l112) {
        l112.m17339I().ILil(this);
        this.f22925IL1Iii.append(" ? ");
        l112.m17341iiIIi11().ILil(this);
        this.f22925IL1Iii.append(" : ");
        l112.m17340LlLiLL().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3827LlIl c3827LlIl) {
        m2322iILLL1();
        if (c3827LlIl.m17309Ll1().IL1Iii() >= 3 && !c3827LlIl.m17422I().isEmpty()) {
            this.f22925IL1Iii.append("<");
            Iterator it = c3827LlIl.m17422I().iterator();
            while (it.hasNext()) {
                ((LllL) it.next()).ILil(this);
                if (it.hasNext()) {
                    this.f22925IL1Iii.append(",");
                }
            }
            this.f22925IL1Iii.append(">");
        }
        this.f22925IL1Iii.append("this(");
        Iterator it2 = c3827LlIl.iI().iterator();
        while (it2.hasNext()) {
            ((I) it2.next()).ILil(this);
            if (it2.hasNext()) {
                this.f22925IL1Iii.append(",");
            }
        }
        this.f22925IL1Iii.append(");\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IIiI iIiI) {
        m2322iILLL1();
        this.f22925IL1Iii.append("continue");
        if (iIiI.iI() != null) {
            this.f22925IL1Iii.append(" ");
            iIiI.iI().ILil(this);
        }
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lliiI1 lliii1) {
        lliii1.m17738iILilI().ILil(this);
        LlLI1(lliii1.L1iI1());
        this.f22925IL1Iii.append("new");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(ILLIi iLLIi) {
        List listII = iLLIi.iI();
        if (listII.size() > 0) {
            this.f22925IL1Iii.append(' ');
        }
        m2319ILl(listII);
        this.f22925IL1Iii.append("[]");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3839li11 c3839li11) {
        m2322iILLL1();
        this.f22925IL1Iii.append("do ");
        c3839li11.iI().ILil(this);
        this.f22925IL1Iii.append(" while (");
        c3839li11.m17741LlLiLL().ILil(this);
        this.f22925IL1Iii.append(");\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(i1 i1Var) {
        m2322iILLL1();
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(ili11 ili11Var) {
        m2322iILLL1();
        this.f22925IL1Iii.append("for (");
        ili11Var.m17647I().ILil(this);
        this.f22925IL1Iii.append(" : ");
        ili11Var.m17648LlLiLL().ILil(this);
        this.f22925IL1Iii.append(") ");
        ili11Var.iI().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LIl lIl) {
        if (lIl.iI() != null) {
            lIl.iI().ILil(this);
        }
        m2322iILLL1();
        m2321L11I(lIl.l1Lll());
        lIl.m17388i11LL().ILil(this);
        if (!lIl.ill1LI1l().isEmpty()) {
            this.f22925IL1Iii.append("(");
            Iterator it = lIl.ill1LI1l().iterator();
            while (it.hasNext()) {
                ((I) it.next()).ILil(this);
                if (it.hasNext()) {
                    this.f22925IL1Iii.append(",");
                }
            }
            this.f22925IL1Iii.append(")");
        }
        if (lIl.m17387lIIiIlL() == null) {
            return false;
        }
        lIl.m17387lIIiIlL().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iI iIVar) {
        if (iIVar.iI() != null) {
            iIVar.iI().ILil(this);
        }
        m2322iILLL1();
        m2321L11I(iIVar.l1Lll());
        this.f22925IL1Iii.append("enum ");
        iIVar.m17718lIIiIlL().ILil(this);
        this.f22925IL1Iii.append(" ");
        if (!iIVar.m17446iILiiLl().isEmpty()) {
            this.f22925IL1Iii.append("implements ");
            Iterator it = iIVar.m17446iILiiLl().iterator();
            while (it.hasNext()) {
                ((LllL) it.next()).ILil(this);
                if (it.hasNext()) {
                    this.f22925IL1Iii.append(", ");
                }
            }
            this.f22925IL1Iii.append(" ");
        }
        this.f22925IL1Iii.append("{");
        Iterator it2 = iIVar.m17445iI1LI().iterator();
        while (it2.hasNext()) {
            ((LIl) it2.next()).ILil(this);
            if (it2.hasNext()) {
                this.f22925IL1Iii.append(", ");
            }
        }
        if (!iIVar.ill1LI1l().isEmpty()) {
            this.f22925IL1Iii.append("; ");
            Iterator it3 = iIVar.ill1LI1l().iterator();
            while (it3.hasNext()) {
                ((LL1IL) it3.next()).ILil(this);
            }
        }
        this.f22925IL1Iii.append("}\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LlLiLL llLiLL) {
        return m2323lIiI(llLiLL, "exports");
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iiIIi11 iiiii11) {
        iiiii11.m17626iILilI().ILil(this);
        LlLI1(iiiii11.l1Lll());
        iiiii11.I1().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iILilI iilili) {
        m2322iILLL1();
        iilili.iI().ILil(this);
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(i11i i11iVar) {
        i11iVar.m17771LlLiLL().ILil(this);
        this.f22925IL1Iii.append(mo.ono);
        i11iVar.m17770I().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(L1iI1 l1iI1) {
        if (l1iI1.iI() != null) {
            l1iI1.iI().ILil(this);
        }
        m2322iILLL1();
        if (l1iI1.m17309Ll1().IL1Iii() == 2) {
            m2320IiL(l1iI1.m17391LlLiLL());
        }
        if (l1iI1.m17309Ll1().IL1Iii() >= 3) {
            m2321L11I(l1iI1.l1Lll());
        }
        l1iI1.m17350lIIiIlL().ILil(this);
        this.f22925IL1Iii.append(" ");
        Iterator it = l1iI1.ill1LI1l().iterator();
        while (it.hasNext()) {
            ((lIiILl1) it.next()).ILil(this);
            if (it.hasNext()) {
                this.f22925IL1Iii.append(", ");
            }
        }
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3838lL c3838lL) {
        m2322iILLL1();
        this.f22925IL1Iii.append("for (");
        Iterator it = c3838lL.m17724I().iterator();
        while (it.hasNext()) {
            ((I) it.next()).ILil(this);
            if (it.hasNext()) {
                this.f22925IL1Iii.append(", ");
            }
        }
        this.f22925IL1Iii.append("; ");
        if (c3838lL.m17725LlLiLL() != null) {
            c3838lL.m17725LlLiLL().ILil(this);
        }
        this.f22925IL1Iii.append("; ");
        Iterator it2 = c3838lL.m17727i11i().iterator();
        while (it2.hasNext()) {
            ((I) it2.next()).ILil(this);
            if (it2.hasNext()) {
                this.f22925IL1Iii.append(", ");
            }
        }
        this.f22925IL1Iii.append(") ");
        c3838lL.iI().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(i1I1I1l i1i1i1l) {
        m2322iILLL1();
        this.f22925IL1Iii.append("if (");
        i1i1i1l.m17668LlLiLL().ILil(this);
        this.f22925IL1Iii.append(") ");
        i1i1i1l.m17667I().ILil(this);
        if (i1i1i1l.iI() == null) {
            return false;
        }
        this.f22925IL1Iii.append(" else ");
        i1i1i1l.iI().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iI1LI ii1li) {
        m2322iILLL1();
        this.f22925IL1Iii.append("import ");
        if (ii1li.m17309Ll1().IL1Iii() >= 3 && ii1li.m17498I()) {
            this.f22925IL1Iii.append("static ");
        }
        ii1li.iI().ILil(this);
        if (ii1li.m17499LlLiLL()) {
            this.f22925IL1Iii.append(".*");
        }
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C1 c1) {
        c1.m17744I().ILil(this);
        this.f22925IL1Iii.append(' ');
        this.f22925IL1Iii.append(c1.m17747iiIIi11().toString());
        this.f22925IL1Iii.append(' ');
        c1.m17746iILilI().ILil(this);
        List listM17745LlLiLL = c1.m17745LlLiLL();
        if (listM17745LlLiLL.size() == 0) {
            return false;
        }
        this.f22925IL1Iii.append(' ');
        Iterator it = listM17745LlLiLL.iterator();
        while (it.hasNext()) {
            StringBuffer stringBuffer = this.f22925IL1Iii;
            stringBuffer.append(c1.m17747iiIIi11().toString());
            stringBuffer.append(' ');
            ((I) it.next()).ILil(this);
        }
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iILiiLl iiliill) {
        if (iiliill.iI() != null) {
            iiliill.iI().ILil(this);
        }
        if (iiliill.m17309Ll1().IL1Iii() == 2) {
            m2320IiL(iiliill.m17391LlLiLL());
        }
        if (iiliill.m17309Ll1().IL1Iii() >= 3) {
            m2321L11I(iiliill.l1Lll());
        }
        iiliill.ill1LI1l().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(ILI1Ll iLI1Ll) {
        iLI1Ll.m17271LlLiLL().ILil(this);
        this.f22925IL1Iii.append(" instanceof ");
        iLI1Ll.m17270I().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(l lVar) {
        Iterator it = lVar.lL().iterator();
        while (it.hasNext()) {
            ((LllL) it.next()).ILil(this);
            if (it.hasNext()) {
                this.f22925IL1Iii.append(" & ");
            }
        }
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C1iIl c1iIl) {
        m2322iILLL1();
        this.f22925IL1Iii.append("/** ");
        Iterator it = c1iIl.I1().iterator();
        while (it.hasNext()) {
            ((AbstractC3824IiL) it.next()).ILil(this);
        }
        this.f22925IL1Iii.append("\n */\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LII lii) {
        m2322iILLL1();
        lii.m17366LlLiLL().ILil(this);
        this.f22925IL1Iii.append(": ");
        lii.iI().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LIlLi lIlLi) {
        boolean zM17382I = lIlLi.m17382I();
        if (zM17382I) {
            this.f22925IL1Iii.append('(');
        }
        Iterator it = lIlLi.m17384iiIIi11().iterator();
        while (it.hasNext()) {
            ((L11LlL) it.next()).ILil(this);
            if (it.hasNext()) {
                this.f22925IL1Iii.append(",");
            }
        }
        if (zM17382I) {
            this.f22925IL1Iii.append(')');
        }
        this.f22925IL1Iii.append(" -> ");
        lIlLi.m17383LlLiLL().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lI1I1 li1i1) {
        this.f22925IL1Iii.append("//\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(li liVar) {
        this.f22925IL1Iii.append("@");
        liVar.m17417LlLiLL().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IillIi iillIi) {
        if (iillIi.m17757LlLiLL() != null) {
            iillIi.m17757LlLiLL().ILil(this);
        }
        this.f22925IL1Iii.append("#");
        iillIi.iI().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iil1 iil1Var) {
        iil1Var.iI().ILil(this);
        this.f22925IL1Iii.append(m.ae);
        iil1Var.m17628LlLiLL().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iI1L1Ll ii1l1ll) {
        LllL lllLLiL1;
        if (ii1l1ll.iI() != null) {
            ii1l1ll.iI().ILil(this);
        }
        m2322iILLL1();
        if (ii1l1ll.m17309Ll1().IL1Iii() == 2) {
            m2320IiL(ii1l1ll.m17391LlLiLL());
        }
        if (ii1l1ll.m17309Ll1().IL1Iii() >= 3) {
            m2321L11I(ii1l1ll.l1Lll());
            if (!ii1l1ll.m17451iLiLI().isEmpty()) {
                this.f22925IL1Iii.append("<");
                Iterator it = ii1l1ll.m17451iLiLI().iterator();
                while (it.hasNext()) {
                    ((LLlIiil) it.next()).ILil(this);
                    if (it.hasNext()) {
                        this.f22925IL1Iii.append(",");
                    }
                }
                this.f22925IL1Iii.append(">");
            }
        }
        if (!ii1l1ll.m17454iILiiLl()) {
            if (ii1l1ll.m17309Ll1().IL1Iii() == 2) {
                I1I(ii1l1ll).ILil(this);
            } else if (ii1l1ll.LL() != null) {
                ii1l1ll.LL().ILil(this);
            } else {
                this.f22925IL1Iii.append("void");
            }
            this.f22925IL1Iii.append(" ");
        }
        ii1l1ll.m17449iIl1il().ILil(this);
        this.f22925IL1Iii.append("(");
        if (ii1l1ll.m17309Ll1().IL1Iii() >= 8 && (lllLLiL1 = ii1l1ll.LiL1()) != null) {
            lllLLiL1.ILil(this);
            this.f22925IL1Iii.append(' ');
            iL11ll il11llLI11 = ii1l1ll.LI11();
            if (il11llLI11 != null) {
                il11llLI11.ILil(this);
                this.f22925IL1Iii.append(FilenameUtils.EXTENSION_SEPARATOR);
            }
            this.f22925IL1Iii.append("this");
            if (ii1l1ll.ILI1Ll().size() > 0) {
                this.f22925IL1Iii.append(AbstractJsonLexerKt.COMMA);
            }
        }
        Iterator it2 = ii1l1ll.ILI1Ll().iterator();
        while (it2.hasNext()) {
            ((C3835l11) it2.next()).ILil(this);
            if (it2.hasNext()) {
                this.f22925IL1Iii.append(",");
            }
        }
        this.f22925IL1Iii.append(")");
        int iM17460i11LL = ii1l1ll.m17460i11LL();
        if (ii1l1ll.m17309Ll1().IL1Iii() >= 8) {
            List listIll1LI1l = ii1l1ll.ill1LI1l();
            for (int i = 0; i < iM17460i11LL; i++) {
                visit((ILLIi) listIll1LI1l.get(i));
            }
        } else {
            for (int i2 = 0; i2 < iM17460i11LL; i2++) {
                this.f22925IL1Iii.append("[]");
            }
        }
        if (ii1l1ll.m17309Ll1().IL1Iii() < 8) {
            if (!m2317Ll1(ii1l1ll).isEmpty()) {
                this.f22925IL1Iii.append(" throws ");
                Iterator it3 = m2317Ll1(ii1l1ll).iterator();
                while (it3.hasNext()) {
                    ((I11IIi) it3.next()).ILil(this);
                    if (it3.hasNext()) {
                        this.f22925IL1Iii.append(", ");
                    }
                }
                this.f22925IL1Iii.append(" ");
            }
        } else if (!ii1l1ll.lLIL1().isEmpty()) {
            this.f22925IL1Iii.append(" throws ");
            Iterator it4 = ii1l1ll.lLIL1().iterator();
            while (it4.hasNext()) {
                ((LllL) it4.next()).ILil(this);
                if (it4.hasNext()) {
                    this.f22925IL1Iii.append(", ");
                }
            }
            this.f22925IL1Iii.append(" ");
        }
        if (ii1l1ll.m17455lIIiIlL() == null) {
            this.f22925IL1Iii.append(";\n");
        } else {
            ii1l1ll.m17455lIIiIlL().ILil(this);
        }
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3830iLiLI c3830iLiLI) {
        if (c3830iLiLI.m17621I() != null) {
            c3830iLiLI.m17621I().ILil(this);
            this.f22925IL1Iii.append(mo.ono);
        }
        if (c3830iLiLI.m17309Ll1().IL1Iii() >= 3 && !c3830iLiLI.L1iI1().isEmpty()) {
            this.f22925IL1Iii.append("<");
            Iterator it = c3830iLiLI.L1iI1().iterator();
            while (it.hasNext()) {
                ((LllL) it.next()).ILil(this);
                if (it.hasNext()) {
                    this.f22925IL1Iii.append(",");
                }
            }
            this.f22925IL1Iii.append(">");
        }
        c3830iLiLI.m17623iiIIi11().ILil(this);
        this.f22925IL1Iii.append("(");
        Iterator it2 = c3830iLiLI.m17622LlLiLL().iterator();
        while (it2.hasNext()) {
            ((I) it2.next()).ILil(this);
            if (it2.hasNext()) {
                this.f22925IL1Iii.append(",");
            }
        }
        this.f22925IL1Iii.append(")");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3846ili c3846ili) {
        if (c3846ili.m17783LlLiLL() != null) {
            c3846ili.m17783LlLiLL().ILil(this);
        }
        this.f22925IL1Iii.append("#");
        c3846ili.iI().ILil(this);
        this.f22925IL1Iii.append("(");
        Iterator it = c3846ili.m17782I().iterator();
        while (it.hasNext()) {
            ((Li1IL1) it.next()).ILil(this);
            if (it.hasNext()) {
                this.f22925IL1Iii.append(",");
            }
        }
        this.f22925IL1Iii.append(")");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(Li1IL1 li1IL1) {
        li1IL1.m17409LlLiLL().ILil(this);
        if (li1IL1.m17309Ll1().IL1Iii() >= 3 && li1IL1.m17408I()) {
            this.f22925IL1Iii.append("...");
        }
        if (li1IL1.iI() == null) {
            return false;
        }
        this.f22925IL1Iii.append(" ");
        li1IL1.iI().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IIi1II iIi1II) {
        this.f22925IL1Iii.append(iIi1II.iI().toString());
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(L1li1 l1li1) {
        if (l1li1.m17353LlLiLL() != null) {
            l1li1.m17353LlLiLL().ILil(this);
        }
        m2321L11I(l1li1.iI());
        if (l1li1.m17355iiIIi11()) {
            this.f22925IL1Iii.append("open ");
        }
        this.f22925IL1Iii.append("module");
        this.f22925IL1Iii.append(" ");
        l1li1.m17352I().ILil(this);
        this.f22925IL1Iii.append(" {\n");
        this.f22926ILil++;
        Iterator it = l1li1.m17354iILilI().iterator();
        while (it.hasNext()) {
            ((IL11L) it.next()).ILil(this);
        }
        this.f22926ILil--;
        this.f22925IL1Iii.append("}");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3825Li1l c3825Li1l) {
        this.f22925IL1Iii.append(c3825Li1l.iI().toString());
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lI11lLL li11lll) {
        li11lll.m17701lIIiIlL().ILil(this);
        this.f22925IL1Iii.append(FilenameUtils.EXTENSION_SEPARATOR);
        m2324lIlii(li11lll);
        li11lll.ill1LI1l().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IL1 il1) {
        this.f22925IL1Iii.append("@");
        il1.m17417LlLiLL().ILil(this);
        this.f22925IL1Iii.append("(");
        Iterator it = il1.L1iI1().iterator();
        while (it.hasNext()) {
            ((iil1) it.next()).ILil(this);
            if (it.hasNext()) {
                this.f22925IL1Iii.append(",");
            }
        }
        this.f22925IL1Iii.append(")");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(Ll1 ll1) {
        this.f22925IL1Iii.append(AbstractJsonLexerKt.NULL);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LIiiILi lIiiILi) {
        this.f22925IL1Iii.append(lIiiILi.m17375LlLiLL());
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lIlIl lilil) {
        return m2323lIiI(lilil, "opens");
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iIIi1 iiii1) {
        if (iiii1.m17309Ll1().IL1Iii() >= 3) {
            if (iiii1.m17777LlLiLL() != null) {
                iiii1.m17777LlLiLL().ILil(this);
            }
            Iterator it = iiii1.iI().iterator();
            while (it.hasNext()) {
                ((AbstractC3826Lil) it.next()).ILil(this);
                this.f22925IL1Iii.append(" ");
            }
        }
        m2322iILLL1();
        this.f22925IL1Iii.append("package ");
        iiii1.m17776I().ILil(this);
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3854l1L c3854l1L) {
        c3854l1L.L1iI1().ILil(this);
        this.f22925IL1Iii.append("<");
        Iterator it = c3854l1L.I1IILIIL().iterator();
        while (it.hasNext()) {
            ((LllL) it.next()).ILil(this);
            if (it.hasNext()) {
                this.f22925IL1Iii.append(",");
            }
        }
        this.f22925IL1Iii.append(">");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LLil lLil) {
        this.f22925IL1Iii.append("(");
        lLil.m17399LlLiLL().ILil(this);
        this.f22925IL1Iii.append(")");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IlL1ll1 ilL1ll1) {
        ilL1ll1.m17762LlLiLL().ILil(this);
        this.f22925IL1Iii.append(ilL1ll1.m17761I().toString());
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3841IiIi c3841IiIi) {
        this.f22925IL1Iii.append(c3841IiIi.m17753I().toString());
        c3841IiIi.m17754LlLiLL().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LIIlL lIIlL) {
        m2324lIlii(lIIlL);
        this.f22925IL1Iii.append(lIIlL.ill1LI1l().toString());
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IliLL1i iliLL1i) {
        m2322iILLL1();
        this.f22925IL1Iii.append("provides");
        this.f22925IL1Iii.append(" ");
        iliLL1i.iI().ILil(this);
        m2326il(iliLL1i.m17286LlLiLL(), "with");
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3842L c3842l) {
        c3842l.m17764i11i().ILil(this);
        this.f22925IL1Iii.append(mo.ono);
        c3842l.I1().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(i1lL1l i1ll1l) {
        i1ll1l.m17673lIIiIlL().ILil(this);
        this.f22925IL1Iii.append(mo.ono);
        m2324lIlii(i1ll1l);
        i1ll1l.ill1LI1l().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(ii1 ii1Var) {
        m2322iILLL1();
        this.f22925IL1Iii.append("requires");
        this.f22925IL1Iii.append(" ");
        m2321L11I(ii1Var.m17632LlLiLL());
        ii1Var.iI().ILil(this);
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iiLL iill) {
        m2322iILLL1();
        this.f22925IL1Iii.append("return");
        if (iill.iI() != null) {
            this.f22925IL1Iii.append(" ");
            iill.iI().ILil(this);
        }
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iL11ll il11ll) {
        this.f22925IL1Iii.append(il11ll.I1());
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iIli1 iili1) {
        m2324lIlii(iili1);
        iili1.ill1LI1l().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IliI iliI) {
        this.f22925IL1Iii.append("@");
        iliI.m17417LlLiLL().ILil(this);
        this.f22925IL1Iii.append("(");
        iliI.m17284i11i().ILil(this);
        this.f22925IL1Iii.append(")");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3835l11 c3835l11) {
        m2322iILLL1();
        if (c3835l11.m17309Ll1().IL1Iii() == 2) {
            m2320IiL(c3835l11.LL());
        }
        if (c3835l11.m17309Ll1().IL1Iii() >= 3) {
            m2321L11I(c3835l11.m17682iILiiLl());
        }
        c3835l11.m17681i1I1I1l().ILil(this);
        if (c3835l11.m17309Ll1().IL1Iii() >= 3 && c3835l11.m176841()) {
            if (c3835l11.m17309Ll1().IL1Iii() >= 8) {
                List listLIlLi = c3835l11.LIlLi();
                if (listLIlLi.size() > 0) {
                    this.f22925IL1Iii.append(' ');
                }
                m2319ILl(listLIlLi);
            }
            this.f22925IL1Iii.append("...");
        }
        this.f22925IL1Iii.append(" ");
        c3835l11.m17335iILilI().ILil(this);
        int iM17333LlLiLL = c3835l11.m17333LlLiLL();
        if (c3835l11.m17309Ll1().IL1Iii() >= 8) {
            List listII = c3835l11.iI();
            for (int i = 0; i < iM17333LlLiLL; i++) {
                visit((ILLIi) listII.get(i));
            }
        } else {
            for (int i2 = 0; i2 < iM17333LlLiLL; i2++) {
                this.f22925IL1Iii.append("[]");
            }
        }
        if (c3835l11.m17336iiIIi11() != null) {
            this.f22925IL1Iii.append(m.ae);
            c3835l11.m17336iiIIi11().ILil(this);
        }
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(i1iL1 i1il1) {
        this.f22925IL1Iii.append(i1il1.m17440LlLiLL());
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3836l1L c3836l1L) {
        m2322iILLL1();
        if (c3836l1L.m17696LlLiLL() != null) {
            c3836l1L.m17696LlLiLL().ILil(this);
            this.f22925IL1Iii.append(mo.ono);
        }
        if (c3836l1L.m17309Ll1().IL1Iii() >= 3 && !c3836l1L.m17697iILilI().isEmpty()) {
            this.f22925IL1Iii.append("<");
            Iterator it = c3836l1L.m17697iILilI().iterator();
            while (it.hasNext()) {
                ((LllL) it.next()).ILil(this);
                if (it.hasNext()) {
                    this.f22925IL1Iii.append(",");
                }
            }
            this.f22925IL1Iii.append(">");
        }
        this.f22925IL1Iii.append("super(");
        Iterator it2 = c3836l1L.iI().iterator();
        while (it2.hasNext()) {
            ((I) it2.next()).ILil(this);
            if (it2.hasNext()) {
                this.f22925IL1Iii.append(",");
            }
        }
        this.f22925IL1Iii.append(");\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LIlIlIL lIlIlIL) {
        if (lIlIlIL.m17378I() != null) {
            lIlIlIL.m17378I().ILil(this);
            this.f22925IL1Iii.append(mo.ono);
        }
        this.f22925IL1Iii.append("super.");
        lIlIlIL.m17379LlLiLL().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(illl illlVar) {
        if (illlVar.m17654iiIIi11() != null) {
            illlVar.m17654iiIIi11().ILil(this);
            this.f22925IL1Iii.append(mo.ono);
        }
        this.f22925IL1Iii.append("super.");
        if (illlVar.m17309Ll1().IL1Iii() >= 3 && !illlVar.L1iI1().isEmpty()) {
            this.f22925IL1Iii.append("<");
            Iterator it = illlVar.L1iI1().iterator();
            while (it.hasNext()) {
                ((LllL) it.next()).ILil(this);
                if (it.hasNext()) {
                    this.f22925IL1Iii.append(",");
                }
            }
            this.f22925IL1Iii.append(">");
        }
        illlVar.m17652I().ILil(this);
        this.f22925IL1Iii.append("(");
        Iterator it2 = illlVar.m17653LlLiLL().iterator();
        while (it2.hasNext()) {
            ((I) it2.next()).ILil(this);
            if (it2.hasNext()) {
                this.f22925IL1Iii.append(",");
            }
        }
        this.f22925IL1Iii.append(")");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(I1i1LL1 i1i1LL1) {
        if (i1i1LL1.I1() != null) {
            i1i1LL1.I1().ILil(this);
            this.f22925IL1Iii.append(FilenameUtils.EXTENSION_SEPARATOR);
        }
        this.f22925IL1Iii.append("super");
        LlLI1(i1i1LL1.l1Lll());
        i1i1LL1.m17221iILilI().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3829iIL c3829iIL) {
        String str;
        if (c3829iIL.m17309Ll1().m17262il()) {
            if (c3829iIL.m17480I()) {
                this.f22925IL1Iii.append("default");
                this.f22925IL1Iii.append(c3829iIL.m17482iiIIi11() ? " ->" : ":");
            } else {
                this.f22925IL1Iii.append("case ");
                Iterator it = c3829iIL.iI().iterator();
                while (it.hasNext()) {
                    ((I) it.next()).ILil(this);
                    StringBuffer stringBuffer = this.f22925IL1Iii;
                    if (it.hasNext()) {
                        str = ", ";
                    } else {
                        str = c3829iIL.m17482iiIIi11() ? " ->" : ":";
                    }
                    stringBuffer.append(str);
                }
            }
        } else if (c3829iIL.m17480I()) {
            this.f22925IL1Iii.append("default :\n");
        } else {
            this.f22925IL1Iii.append("case ");
            Ilil(c3829iIL).ILil(this);
            this.f22925IL1Iii.append(":\n");
        }
        this.f22926ILil++;
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LI1 li12) {
        m2325llL1ii(li12);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IiILI iiILI) {
        m2325llL1ii(iiILI);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3850IiL c3850IiL) {
        this.f22925IL1Iii.append("synchronized (");
        c3850IiL.m17805LlLiLL().ILil(this);
        this.f22925IL1Iii.append(") ");
        c3850IiL.iI().ILil(this);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    @Override // p2841.AbstractC3828Ll1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean visit(p2841.IlILil r10) {
        /*
            r9 = this;
            boolean r0 = r10.m17278I()
            java.lang.String r1 = "\n * "
            if (r0 == 0) goto L10
            java.lang.StringBuffer r0 = r9.f22925IL1Iii
            java.lang.String r2 = "{"
            r0.append(r2)
            goto L15
        L10:
            java.lang.StringBuffer r0 = r9.f22925IL1Iii
            r0.append(r1)
        L15:
            java.lang.String r0 = r10.m17279LlLiLL()
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L28
            java.lang.StringBuffer r0 = r9.f22925IL1Iii
            java.lang.String r4 = r10.m17279LlLiLL()
            r0.append(r4)
            r0 = r2
            goto L29
        L28:
            r0 = r3
        L29:
            java.util.List r4 = r10.iI()
            java.util.Iterator r4 = r4.iterator()
            r5 = r3
        L32:
            boolean r6 = r4.hasNext()
            if (r6 != 0) goto L46
            boolean r10 = r10.m17278I()
            if (r10 == 0) goto L45
            java.lang.StringBuffer r10 = r9.f22925IL1Iii
            java.lang.String r0 = "}"
            r10.append(r0)
        L45:
            return r3
        L46:
            java.lang.Object r6 = r4.next()
            丨丨丨1.I丨iL r6 = (p2841.AbstractC3824IiL) r6
            boolean r7 = r6 instanceof p2841.Ili
            if (r7 == 0) goto L69
            r7 = r6
            丨丨丨1.Ili r7 = (p2841.Ili) r7
            java.lang.String r7 = r7.iI()
            int r8 = r7.length()
            if (r8 <= 0) goto L69
            char r7 = r7.charAt(r3)
            boolean r7 = p259llii.AbstractC3814LLlI1.m169431(r7)
            if (r7 == 0) goto L69
            r7 = r2
            goto L6a
        L69:
            r7 = r3
        L6a:
            if (r5 == 0) goto L73
            if (r7 == 0) goto L73
            java.lang.StringBuffer r5 = r9.f22925IL1Iii
            r5.append(r1)
        L73:
            if (r0 == 0) goto L7e
            if (r7 != 0) goto L7e
            java.lang.StringBuffer r0 = r9.f22925IL1Iii
            java.lang.String r5 = " "
            r0.append(r5)
        L7e:
            r6.ILil(r9)
            if (r7 != 0) goto L89
            boolean r0 = r6 instanceof p2841.IlILil
            if (r0 != 0) goto L89
            r0 = r2
            goto L8a
        L89:
            r0 = r3
        L8a:
            r5 = r7
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: LiLli.ILil.visit(丨丨丨1.IlIL丨il):boolean");
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LLii1I lLii1I) {
        this.f22925IL1Iii.append(lLii1I.m17397LlLiLL());
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(Ili ili2) {
        this.f22925IL1Iii.append(ili2.iI());
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IiL iiL) {
        if (iiL.m17275LlLiLL() != null) {
            iiL.m17275LlLiLL().ILil(this);
            this.f22925IL1Iii.append(mo.ono);
        }
        this.f22925IL1Iii.append("this");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LIIIiI lIIIiI) {
        m2322iILLL1();
        this.f22925IL1Iii.append("throw ");
        lIIIiI.iI().ILil(this);
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(l1ILIl l1ilil) {
        m2322iILLL1();
        this.f22925IL1Iii.append("try ");
        if (l1ilil.m17309Ll1().IL1Iii() >= 4) {
            List listM17693iILilI = l1ilil.m17693iILilI();
            if (!listM17693iILilI.isEmpty()) {
                this.f22925IL1Iii.append('(');
                Iterator it = listM17693iILilI.iterator();
                while (it.hasNext()) {
                    ((I) it.next()).ILil(this);
                    if (it.hasNext()) {
                        this.f22925IL1Iii.append(';');
                    }
                }
                this.f22925IL1Iii.append(')');
            }
        }
        l1ilil.m17692LlLiLL().ILil(this);
        this.f22925IL1Iii.append(" ");
        Iterator it2 = l1ilil.iI().iterator();
        while (it2.hasNext()) {
            ((llI) it2.next()).ILil(this);
        }
        if (l1ilil.m17691I() == null) {
            return false;
        }
        this.f22925IL1Iii.append(" finally ");
        l1ilil.m17691I().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3851I c3851i) {
        if (c3851i.iI() != null) {
            c3851i.iI().ILil(this);
        }
        if (c3851i.m17309Ll1().IL1Iii() == 2) {
            m2320IiL(c3851i.m17391LlLiLL());
        }
        if (c3851i.m17309Ll1().IL1Iii() >= 3) {
            m2321L11I(c3851i.l1Lll());
        }
        this.f22925IL1Iii.append(c3851i.m178131iIl() ? "interface " : "class ");
        c3851i.m17718lIIiIlL().ILil(this);
        if (c3851i.m17309Ll1().IL1Iii() >= 3 && !c3851i.iIlL1().isEmpty()) {
            this.f22925IL1Iii.append("<");
            Iterator it = c3851i.iIlL1().iterator();
            while (it.hasNext()) {
                ((LLlIiil) it.next()).ILil(this);
                if (it.hasNext()) {
                    this.f22925IL1Iii.append(",");
                }
            }
            this.f22925IL1Iii.append(">");
        }
        this.f22925IL1Iii.append(" ");
        if (c3851i.m17309Ll1().IL1Iii() == 2) {
            if (m2316IL(c3851i) != null) {
                this.f22925IL1Iii.append("extends ");
                m2316IL(c3851i).ILil(this);
                this.f22925IL1Iii.append(" ");
            }
            if (!ILL(c3851i).isEmpty()) {
                this.f22925IL1Iii.append(c3851i.m178131iIl() ? "extends " : "implements ");
                Iterator it2 = ILL(c3851i).iterator();
                while (it2.hasNext()) {
                    ((I11IIi) it2.next()).ILil(this);
                    if (it2.hasNext()) {
                        this.f22925IL1Iii.append(", ");
                    }
                }
                this.f22925IL1Iii.append(" ");
            }
        }
        if (c3851i.m17309Ll1().IL1Iii() >= 3) {
            if (c3851i.m178121() != null) {
                this.f22925IL1Iii.append("extends ");
                c3851i.m178121().ILil(this);
                this.f22925IL1Iii.append(" ");
            }
            if (!c3851i.m17814IillIi().isEmpty()) {
                this.f22925IL1Iii.append(c3851i.m178131iIl() ? "extends " : "implements ");
                Iterator it3 = c3851i.m17814IillIi().iterator();
                while (it3.hasNext()) {
                    ((LllL) it3.next()).ILil(this);
                    if (it3.hasNext()) {
                        this.f22925IL1Iii.append(", ");
                    }
                }
                this.f22925IL1Iii.append(" ");
            }
        }
        this.f22925IL1Iii.append("{\n");
        this.f22926ILil++;
        Iterator it4 = c3851i.ill1LI1l().iterator();
        while (it4.hasNext()) {
            ((LL1IL) it4.next()).ILil(this);
        }
        this.f22926ILil--;
        m2322iILLL1();
        this.f22925IL1Iii.append("}\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3831il c3831il) {
        if (c3831il.m17309Ll1().IL1Iii() == 2) {
            m2318lLi1LL(c3831il).ILil(this);
        }
        if (c3831il.m17309Ll1().IL1Iii() < 3) {
            return false;
        }
        c3831il.iI().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(Lii1ii lii1ii) {
        lii1ii.m17414LlLiLL().ILil(this);
        this.f22925IL1Iii.append(".class");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LLIIllII lLIIllII) {
        lLIIllII.I1().ILil(this);
        LlLI1(lLIIllII.l1Lll());
        lLIIllII.m17393iILilI().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LLlIiil lLlIiil) {
        if (lLlIiil.m17309Ll1().IL1Iii() >= 8) {
            m2321L11I(lLlIiil.m17402LlLiLL());
        }
        lLlIiil.iI().ILil(this);
        if (lLlIiil.I1().isEmpty()) {
            return false;
        }
        this.f22925IL1Iii.append(" extends ");
        Iterator it = lLlIiil.I1().iterator();
        while (it.hasNext()) {
            ((LllL) it.next()).ILil(this);
            if (it.hasNext()) {
                this.f22925IL1Iii.append(" & ");
            }
        }
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IiLi iiLi) {
        Iterator it = iiLi.lL().iterator();
        while (it.hasNext()) {
            ((LllL) it.next()).ILil(this);
            if (it.hasNext()) {
                this.f22925IL1Iii.append('|');
            }
        }
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(I1LilL i1LilL) {
        m2322iILLL1();
        this.f22925IL1Iii.append("uses");
        this.f22925IL1Iii.append(" ");
        i1LilL.iI().ILil(this);
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lILi1lLl lili1lll) {
        if (lili1lll.m17309Ll1().IL1Iii() == 2) {
            m2320IiL(lili1lll.m17712I());
        }
        if (lili1lll.m17309Ll1().IL1Iii() >= 3) {
            m2321L11I(lili1lll.I1());
        }
        lili1lll.m17715iiIIi11().ILil(this);
        this.f22925IL1Iii.append(" ");
        Iterator it = lili1lll.m17713LlLiLL().iterator();
        while (it.hasNext()) {
            ((lIiILl1) it.next()).ILil(this);
            if (it.hasNext()) {
                this.f22925IL1Iii.append(", ");
            }
        }
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lIiILl1 liiill1) {
        liiill1.m17335iILilI().ILil(this);
        int iM17333LlLiLL = liiill1.m17333LlLiLL();
        if (liiill1.m17309Ll1().IL1Iii() >= 8) {
            List listII = liiill1.iI();
            for (int i = 0; i < iM17333LlLiLL; i++) {
                visit((ILLIi) listII.get(i));
            }
        } else {
            for (int i2 = 0; i2 < iM17333LlLiLL; i2++) {
                this.f22925IL1Iii.append("[]");
            }
        }
        if (liiill1.m17336iiIIi11() != null) {
            this.f22925IL1Iii.append(m.ae);
            liiill1.m17336iiIIi11().ILil(this);
        }
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(il1L il1l) {
        m2322iILLL1();
        if (il1l.m17309Ll1().IL1Iii() == 2) {
            m2320IiL(il1l.m17642LlLiLL());
        }
        if (il1l.m17309Ll1().IL1Iii() >= 3) {
            m2321L11I(il1l.m17643iILilI());
        }
        il1l.m17641I().ILil(this);
        this.f22925IL1Iii.append(" ");
        Iterator it = il1l.iI().iterator();
        while (it.hasNext()) {
            ((lIiILl1) it.next()).ILil(this);
            if (it.hasNext()) {
                this.f22925IL1Iii.append(", ");
            }
        }
        this.f22925IL1Iii.append(";\n");
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LI1l lI1l) {
        m2322iILLL1();
        this.f22925IL1Iii.append("while (");
        lI1l.m17362LlLiLL().ILil(this);
        this.f22925IL1Iii.append(") ");
        lI1l.iI().ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C38491 c38491) {
        m2324lIlii(c38491);
        this.f22925IL1Iii.append("?");
        LllL lllLIll1LI1l = c38491.ill1LI1l();
        if (lllLIll1LI1l == null) {
            return false;
        }
        if (c38491.m17803lIIiIlL()) {
            this.f22925IL1Iii.append(" extends ");
        } else {
            this.f22925IL1Iii.append(" super ");
        }
        lllLIll1LI1l.ILil(this);
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3843L1l c3843L1l) {
        if (c3843L1l.m17309Ll1().m17262il() && c3843L1l.m17767LlLiLL() && c3843L1l.iI() == null) {
            return false;
        }
        m2322iILLL1();
        this.f22925IL1Iii.append("yield");
        if (c3843L1l.iI() != null) {
            this.f22925IL1Iii.append(" ");
            c3843L1l.iI().ILil(this);
        }
        this.f22925IL1Iii.append(";\n");
        return false;
    }
}
