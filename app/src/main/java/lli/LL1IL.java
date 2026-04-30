package lli;

import androidx.privacysandbox.ads.adservices.topics.IL1Iii;
import com.thinkup.core.common.n.mo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import lli.C3678LLlI1;
import org.greenrobot.greendao.generator.PropertyType;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class LL1IL {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public String f31509I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public String f31510I11li1;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final llI f31512IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f31514ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List f17344IL;

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean f17346L111;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public boolean f31516LL1IL;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public String f31519iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public String f31520iIlLiL;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public boolean f17352lIII;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f17353lIlii;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public C3678LLlI1 f31521llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public String f17354llL1ii;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public String f17357lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public String f17358l;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public Boolean f17359;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public Boolean f17360LLlI1;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean f173611;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f31511I1I = new ArrayList();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final List f31515Ilil = new ArrayList();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final List f17355lLi1LL = new ArrayList();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Set f17350iILLL1 = new HashSet();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final List f17345IiL = new ArrayList();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final List f17348L11I = new ArrayList();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final List f17356il = new ArrayList();

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final List f31513ILL = new ArrayList();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final List f17347Ll1 = new ArrayList();

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final Collection f17351lIiI = new TreeSet();

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final Collection f17343ILl = new TreeSet();

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final List f31517Lil = new ArrayList();

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final List f31518LlLI1 = new ArrayList();

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean f17349LlLLL = true;

    public l1IIi1 I1I(LL1IL ll1il, C3678LLlI1 c3678LLlI1) {
        return Ilil(null, ll1il, new C3678LLlI1[]{c3678LLlI1});
    }

    public void LL1IL() {
        for (int i = 0; i < this.f17345IiL.size(); i++) {
            L111 l111 = (L111) this.f17345IiL.get(i);
            if (l111.Ilil() == null) {
                String str = "IDX_" + m13490llL1ii();
                List listI1I = l111.I1I();
                for (int i2 = 0; i2 < listI1I.size(); i2++) {
                    str = str + "_" + ((C3678LLlI1) listI1I.get(i2)).m13535llL1ii();
                    if ("DESC".equalsIgnoreCase((String) l111.m13523IL().get(i2))) {
                        str = str + "_DESC";
                    }
                }
                l111.m13467iILLL1(str);
            }
        }
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public LL1IL m13483iI1iI() {
        this.f173611 = true;
        return this;
    }

    public List I11L() {
        return this.f31511I1I;
    }

    public String I11li1() {
        return this.f31509I11L;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public void m13469I1L11L(C3678LLlI1 c3678LLlI1) {
        if (this.f31511I1I.contains(c3678LLlI1)) {
            return;
        }
        throw new RuntimeException("Property " + c3678LLlI1 + " does not exist in " + this);
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m13470IIiI(boolean z) {
        this.f17346L111 = z;
    }

    public LL1IL IL1Iii(L111 l111) {
        this.f17345IiL.add(l111);
        return this;
    }

    public C3678LLlI1.IL1Iii ILil(PropertyType propertyType, String str) {
        if (this.f17350iILLL1.add(str)) {
            C3678LLlI1.IL1Iii iL1Iii = new C3678LLlI1.IL1Iii(this.f31512IL1Iii, this, propertyType, str);
            this.f31511I1I.add(iL1Iii.m13539IL());
            return iL1Iii;
        }
        throw new RuntimeException("Property already defined: " + str);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public String m13471ILl() {
        return this.f31519iIi1;
    }

    public l1IIi1 Ilil(C3678LLlI1[] c3678LLlI1Arr, LL1IL ll1il, C3678LLlI1[] c3678LLlI1Arr2) {
        if (this.f173611) {
            throw new IllegalStateException("Protobuf entities do not support relations, currently");
        }
        l1IIi1 l1iii1 = new l1IIi1(this.f31512IL1Iii, this, c3678LLlI1Arr, ll1il, c3678LLlI1Arr2);
        this.f31513ILL.add(l1iii1);
        ll1il.f17347Ll1.add(l1iii1);
        return l1iii1;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void m13472IIi(Boolean bool) {
        this.f17360LLlI1 = bool;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public void m13475L11(String str) {
        this.f17357lL = str;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m13476L111() {
        if (this.f17354llL1ii == null) {
            this.f17354llL1ii = AbstractC3677lIII.I1I(this.f31514ILil);
            this.f17353lIlii = false;
        }
        if (this.f31519iIi1 == null) {
            this.f31519iIi1 = this.f31514ILil + "Dao";
        }
        if (this.f31520iIlLiL == null) {
            this.f31520iIlLiL = this.f31514ILil + "Test";
        }
        if (this.f31510I11li1 == null) {
            this.f31510I11li1 = this.f31512IL1Iii.I1I();
        }
        if (this.f17357lL == null) {
            String strM13513IL = this.f31512IL1Iii.m13513IL();
            this.f17357lL = strM13513IL;
            if (strM13513IL == null) {
                this.f17357lL = this.f31510I11li1;
            }
        }
        if (this.f31509I11L == null) {
            String strIlil = this.f31512IL1Iii.Ilil();
            this.f31509I11L = strIlil;
            if (strIlil == null) {
                this.f31509I11L = this.f31510I11li1;
            }
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m13477LIll(boolean z) {
        this.f17349LlLLL = z;
    }

    public void LLL(boolean z) {
        this.f31516LL1IL = z;
    }

    public String Lil() {
        return this.f31520iIlLiL;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m13478LlIl(String str) {
        this.f31509I11L = str;
    }

    public List LlLI1() {
        return this.f31518LlLI1;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Boolean m13479Ll1() {
        return this.f17360LLlI1;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public boolean m13480L1l() {
        return this.f17352lIII;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IIi m13481L11I(String str, LL1IL ll1il, String str2, boolean z, boolean z2) {
        C3678LLlI1.IL1Iii iL1Iii = new C3678LLlI1.IL1Iii(this.f31512IL1Iii, this, null, str);
        if (z) {
            iL1Iii.m13542iILLL1();
        }
        if (z2) {
            iL1Iii.m13541L11I();
        }
        iL1Iii.I1I(str2);
        IIi iIi = new IIi(this.f31512IL1Iii, this, ll1il, new C3678LLlI1[]{iL1Iii.m13539IL()}, false);
        iIi.m13463L11I(str);
        this.f17356il.add(iIi);
        return iIi;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public List m13482LlLLL() {
        return this.f17356il;
    }

    public String iIi1() {
        return this.f31510I11li1;
    }

    public String iIlLiL() {
        return this.f17357lL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public IIi m13484iILLL1(LL1IL ll1il, C3678LLlI1 c3678LLlI1) {
        if (this.f173611) {
            throw new IllegalStateException("Protobuf entities do not support realtions, currently");
        }
        IIi iIi = new IIi(this.f31512IL1Iii, this, ll1il, new C3678LLlI1[]{c3678LLlI1}, true);
        this.f17356il.add(iIi);
        return iIi;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m13485ill(String str) {
        this.f17354llL1ii = str;
        this.f17353lIlii = str != null;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public boolean m13486l1IIi1() {
        return this.f173611;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public String m13487lIiI() {
        return this.f31514ILil;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public Boolean m13489lIlii() {
        return this.f17359;
    }

    public final void llI() {
        HashSet hashSet = new HashSet();
        for (IIi iIi : this.f17356il) {
            iIi.m13464iILLL1();
            if (!hashSet.add(iIi.I1I().toLowerCase())) {
                throw new RuntimeException("Duplicate name for " + iIi);
            }
        }
        HashSet hashSet2 = new HashSet();
        for (L1l l1l : this.f31513ILL) {
            l1l.mo13501IL();
            if (l1l instanceof l1IIi1) {
                LL1IL ll1ilILil = l1l.ILil();
                for (C3678LLlI1 c3678LLlI1 : ((l1IIi1) l1l).m13508IiL()) {
                    if (!ll1ilILil.f17344IL.contains(c3678LLlI1)) {
                        ll1ilILil.f17344IL.add(c3678LLlI1);
                    }
                }
            }
            if (!hashSet2.add(l1l.IL1Iii().toLowerCase())) {
                throw new RuntimeException("Duplicate name for " + l1l);
            }
        }
    }

    public List llliI() {
        return this.f31515Ilil;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public String m13490llL1ii() {
        return this.f17354llL1ii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public iILLl m13491lLi1LL(LL1IL ll1il, LL1IL ll1il2, C3678LLlI1 c3678LLlI1, C3678LLlI1 c3678LLlI12) {
        iILLl iilll = new iILLl(this.f31512IL1Iii, this, ll1il, ll1il2, c3678LLlI1, c3678LLlI12);
        this.f31513ILL.add(iilll);
        ll1il.f17347Ll1.add(iilll);
        return iilll;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m13492lliiI1(boolean z) {
        this.f17352lIII = z;
    }

    public String toString() {
        return "Entity " + this.f31514ILil + " (package: " + this.f31510I11li1 + ")";
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public boolean m13493iILLl() {
        return this.f31516LL1IL;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public C3678LLlI1 m13495lL() {
        return this.f31521llliI;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public llI m13496l() {
        return this.f31512IL1Iii;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m13497() {
        String strIlil;
        if (this.f17360LLlI1.booleanValue() && !this.f31510I11li1.equals(this.f17357lL)) {
            this.f17351lIiI.add(this.f17357lL + mo.ono + this.f31519iIi1);
        }
        Iterator it = this.f17356il.iterator();
        while (it.hasNext()) {
            LL1IL ll1ilIlil = ((IIi) it.next()).Ilil();
            ILL(ll1ilIlil);
            m13494il(ll1ilIlil);
        }
        Iterator it2 = this.f31513ILL.iterator();
        while (it2.hasNext()) {
            ILL(((L1l) it2.next()).ILil());
        }
        for (L1l l1l : this.f17347Ll1) {
            if (l1l instanceof iILLl) {
                m13494il(((iILLl) l1l).m13522IiL());
            }
        }
        for (C3678LLlI1 c3678LLlI1 : this.f31511I1I) {
            String strLlLI1 = c3678LLlI1.LlLI1();
            if (strLlLI1 != null) {
                String strIlil2 = AbstractC3677lIII.Ilil(strLlLI1);
                if (strIlil2 != null && !strIlil2.equals(this.f31510I11li1)) {
                    this.f17351lIiI.add(strLlLI1);
                }
                if (strIlil2 != null && !strIlil2.equals(this.f17357lL)) {
                    this.f17343ILl.add(strLlLI1);
                }
            }
            String strLil = c3678LLlI1.Lil();
            if (strLil != null && (strIlil = AbstractC3677lIII.Ilil(strLil)) != null && !strIlil.equals(this.f17357lL)) {
                this.f17343ILl.add(strLil);
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m13498LLlI1() {
        Iterator it = this.f31511I1I.iterator();
        while (it.hasNext()) {
            ((C3678LLlI1) it.next()).I11li1();
        }
        llI();
        m13497();
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public List m134991() {
        return this.f31513ILL;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m13500(String str) {
        this.f31510I11li1 = str;
    }

    public LL1IL(llI lli2, String str) {
        this.f31512IL1Iii = lli2;
        this.f31514ILil = str;
    }

    public final void ILL(LL1IL ll1il) {
        if (!ll1il.iIi1().equals(this.f31510I11li1)) {
            this.f17351lIiI.add(ll1il.iIi1() + mo.ono + ll1il.m13487lIiI());
        }
        if (!ll1il.iIlLiL().equals(this.f31510I11li1)) {
            this.f17351lIiI.add(ll1il.iIlLiL() + mo.ono + ll1il.m13471ILl());
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public l1IIi1 m13473IL(LL1IL ll1il, C3678LLlI1 c3678LLlI1, String str) {
        l1IIi1 l1iii1I1I = I1I(ll1il, c3678LLlI1);
        l1iii1I1I.m13502iILLL1(str);
        return l1iii1I1I;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IIi m13474IiL(LL1IL ll1il, C3678LLlI1 c3678LLlI1, String str) {
        IIi iIiM13484iILLL1 = m13484iILLL1(ll1il, c3678LLlI1);
        iIiM13484iILLL1.m13463L11I(str);
        return iIiM13484iILLL1;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m13488lIII() {
        m13476L111();
        boolean z = false;
        for (int i = 0; i < this.f31511I1I.size(); i++) {
            C3678LLlI1 c3678LLlI1 = (C3678LLlI1) this.f31511I1I.get(i);
            c3678LLlI1.m135381(i);
            c3678LLlI1.iIlLiL();
            if (c3678LLlI1.llliI()) {
                this.f31515Ilil.add(c3678LLlI1);
            } else {
                this.f17355lLi1LL.add(c3678LLlI1);
            }
        }
        for (int i2 = 0; i2 < this.f17345IiL.size(); i2++) {
            L111 l111 = (L111) this.f17345IiL.get(i2);
            int size = l111.I1I().size();
            if (size == 1) {
                ((C3678LLlI1) l111.I1I().get(0)).m13537l(l111);
            } else if (size > 1) {
                this.f17348L11I.add(l111);
            }
        }
        if (this.f31515Ilil.size() == 1) {
            C3678LLlI1 c3678LLlI12 = (C3678LLlI1) this.f31515Ilil.get(0);
            this.f31521llliI = c3678LLlI12;
            this.f17358l = this.f31512IL1Iii.LlLI1(c3678LLlI12.iIi1());
        } else {
            this.f17358l = "Void";
        }
        this.f17344IL = new ArrayList(this.f31511I1I);
        for (IIi iIi : this.f17356il) {
            iIi.m13465lLi1LL();
            for (C3678LLlI1 c3678LLlI13 : iIi.ILil()) {
                if (!this.f17344IL.contains(c3678LLlI13)) {
                    this.f17344IL.add(c3678LLlI13);
                }
            }
        }
        Iterator it = this.f31513ILL.iterator();
        while (it.hasNext()) {
            ((L1l) it.next()).I1I();
        }
        if (this.f17360LLlI1 == null) {
            this.f17360LLlI1 = Boolean.valueOf(this.f31512IL1Iii.m13518lIiI());
        }
        boolean zBooleanValue = this.f17360LLlI1.booleanValue();
        if (!this.f17356il.isEmpty() || !this.f31513ILL.isEmpty()) {
            z = true;
        }
        this.f17360LLlI1 = Boolean.valueOf(z | zBooleanValue);
        if (this.f17359 == null) {
            this.f17359 = Boolean.valueOf(this.f31512IL1Iii.m13515Ll1());
        }
        LL1IL();
        Iterator it2 = this.f31518LlLI1.iterator();
        if (!it2.hasNext()) {
            return;
        }
        IL1Iii.IL1Iii(it2.next());
        throw null;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m13494il(LL1IL ll1il) {
        if (!ll1il.iIi1().equals(this.f17357lL)) {
            this.f17343ILl.add(ll1il.iIi1() + mo.ono + ll1il.m13487lIiI());
        }
    }
}
