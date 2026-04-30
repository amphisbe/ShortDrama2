package org.greenrobot.eclipse.jdt.internal.formatter;

import com.tapjoy.TJAdUnitConstants;
import iI11.I11li1;
import iI11.LlLI1;
import iiiL.IIi1II;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import lll.IiILI;
import lll.LIIlL;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import org.greenrobot.eclipse.jdt.core.i1;
import org.greenrobot.eclipse.jdt.core.llI;
import org.greenrobot.eclipse.jdt.internal.core.ILL;
import org.greenrobot.eclipse.jdt.internal.core.l;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;
import p18811.IL;
import p210IlL.C3772iLl;
import p210IlL.IL1;
import p210IlL.lI11lLL;
import p233L1.lLi1LL;
import p259llii.L111;
import p2841.AbstractC3824IiL;
import p2841.C1iIl;
import p2841.C3832ill;
import p2841.L11I;
import p2841.LIll;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILil extends p186ll.IL1Iii {

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final Map f18840Ll1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Object f32790I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public lI11lLL f32791IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public lLi1LL f32792ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public lI11lLL f32793ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f32794Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f18841IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public List f18842IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public AbstractC3824IiL f18843L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public char[] f18844iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String f18845lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List f18846il;

    public class IL1Iii extends lIlii {
        public IL1Iii() {
        }

        @Override // org.greenrobot.eclipse.jdt.internal.core.lIlii, org.greenrobot.eclipse.jdt.core.LlLLL
        /* JADX INFO: renamed from: ILL丨Ii */
        public Map mo14476ILLIi(boolean z) {
            return new HashMap();
        }

        @Override // org.greenrobot.eclipse.jdt.internal.core.lIlii, org.greenrobot.eclipse.jdt.core.LlLLL
        /* JADX INFO: renamed from: iI丨LLL1 */
        public llI mo14478iILLL1() {
            return new IIi1II(this, "");
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.formatter.ILil$ILil, reason: collision with other inner class name */
    public class C1122ILil extends ILL {

        /* JADX INFO: renamed from: iI, reason: collision with root package name */
        public final /* synthetic */ LlLLL f32795iI;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1122ILil(l lVar, String str, i1 i1Var, LlLLL llLLL) {
            super(lVar, str, i1Var);
            this.f32795iI = llLLL;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.core.ILL, org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
        public char[] Lil() {
            return ILil.this.f18844iILLL1;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L
        /* JADX INFO: renamed from: 丨i1丨1丨LL */
        public LlLLL mo14419i11LL() {
            return this.f32795iI;
        }
    }

    public ILil(lI11lLL li11lll) {
        this(li11lll, null);
    }

    public final boolean I11li1(LlLI1[] llLI1Arr, int i) {
        int length = llLI1Arr == null ? 0 : llLI1Arr.length;
        if (length == 0) {
            return false;
        }
        LlLI1 llLI1 = llLI1Arr[0];
        if (llLI1.getOffset() >= 0 && llLI1.getLength() >= 0 && llLI1.getOffset() + llLI1.getLength() <= i) {
            int offset = (llLI1.getOffset() + llLI1.getLength()) - 1;
            for (int i2 = 1; i2 < length; i2++) {
                LlLI1 llLI12 = llLI1Arr[i2];
                if (offset <= llLI12.getOffset() && llLI12.getOffset() >= 0 && llLI12.getLength() >= 0 && llLI12.getOffset() + llLI12.getLength() <= i) {
                    offset = (llLI12.getOffset() + llLI12.getLength()) - 1;
                }
            }
            return true;
        }
        return false;
    }

    static {
        HashMap map = new HashMap();
        f18840Ll1 = map;
        map.put(8, 8);
        map.put(128, 8);
        map.put(4, 4);
        map.put(2, 2);
        map.put(1, 1);
    }

    public ILil(Map map) {
        this(null, map);
    }

    public final void I11L(int i, String str, int i2) {
        lI11lLL li11lll = this.f32793ILil;
        if (str == null) {
            str = this.f32791IL1Iii.f19483liiIi;
        }
        li11lll.f19483liiIi = str;
        if (str == null) {
            li11lll.f19483liiIi = LlIII.llI.f2056ill;
        }
        li11lll.f19490ll1IL1 = i;
        boolean z = false;
        li11lll.f19543ili = this.f32791IL1Iii.f19543ili && m15250IL(i2, 64);
        this.f32793ILil.f33212IIi1II = this.f32791IL1Iii.f33212IIi1II && m15250IL(i2, 32);
        lI11lLL li11lll2 = this.f32793ILil;
        if (this.f32791IL1Iii.f19411Li1IL1 && m15250IL(i2, 16)) {
            z = true;
        }
        li11lll2.f19411Li1IL1 = z;
    }

    public final void I1I() {
        for (Token[] tokenArr : this.f32792ILL.m15313llL1ii()) {
            Token token = tokenArr[0];
            int i = token.f32804IL1Iii;
            int i2 = tokenArr[1].f32806ILil;
            token.m15277LIll(null);
            Token token2 = tokenArr[0];
            token2.m15296LLlI1(Math.min(token2.ILL(), this.f32792ILL.m15306L11I(i)));
            ArrayList arrayList = new ArrayList();
            for (LlLI1 llLI1 : this.f18842IiL) {
                int offset = llLI1.getOffset();
                int offset2 = (llLI1.getOffset() + llLI1.getLength()) - 1;
                if (i2 < offset || offset2 < i) {
                    arrayList.add(llLI1);
                } else if (i > offset || offset2 > i2) {
                    if (offset < i) {
                        arrayList.add(new I11li1(offset, i - offset));
                    }
                    if (i2 < offset2) {
                        arrayList.add(new I11li1(i2 + 1, offset2 - i2));
                    }
                }
            }
            this.f18842IiL = arrayList;
        }
    }

    @Override // p186ll.IL1Iii
    public String IL1Iii(int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        StringBuilder sb = new StringBuilder();
        lI11lLL li11lll = this.f32791IL1Iii;
        IL.m15261ILl(sb, li11lll.f33294iL, li11lll.f19373Ii11I1, i * li11lll.f19462i1lL1l, 0);
        return sb.toString();
    }

    @Override // p186ll.IL1Iii
    public lLi1LL ILil(int i, String str, int i2, int i3, int i4, String str2) {
        return m15251IiL(i, str, new LlLI1[]{new I11li1(i2, i3)}, i4, str2);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final AbstractC3824IiL m15249ILl(int i) {
        int i2 = i & 255;
        if (i2 != 0) {
            AbstractC3824IiL abstractC3824IiLIL1Iii = m15258lLi1LL(i2).IL1Iii(null);
            if (i2 == 8 || i2 == 128 || !ILL(abstractC3824IiLIL1Iii)) {
                return abstractC3824IiLIL1Iii;
            }
            return null;
        }
        int[] iArr = {8, 1, 4, 2, 128};
        for (int i3 = 0; i3 < 5; i3++) {
            int i4 = iArr[i3];
            AbstractC3824IiL abstractC3824IiLIL1Iii2 = m15258lLi1LL(i4).IL1Iii(null);
            if (!ILL(abstractC3824IiLIL1Iii2)) {
                if (i4 == 128) {
                    m15260lL(i4);
                }
                return abstractC3824IiLIL1Iii2;
            }
        }
        return null;
    }

    public final org.greenrobot.eclipse.jdt.core.LlLI1 Ilil() {
        return new C1122ILil(null, "module-info.java", null, new IL1Iii());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m15250IL(int i, int i2) {
        if ((i & 4096) != 0) {
            return true;
        }
        if (TJAdUnitConstants.String.FALSE.equals(this.f32790I1I)) {
            return false;
        }
        if ((i & 255) == i2) {
            return true;
        }
        return i == 0 && "true".equals(this.f32790I1I);
    }

    public final void Lil() {
        org.greenrobot.eclipse.jdt.internal.formatter.IL1Iii iL1Iii = new org.greenrobot.eclipse.jdt.internal.formatter.IL1Iii(this.f32792ILL, this.f32793ILil, this.f18841IL);
        Iterator it = ((C3832ill) this.f18843L11I.iIlLiL()).iI().iterator();
        while (it.hasNext()) {
            ((LIll) it.next()).ILil(iL1Iii);
        }
        iL1Iii.m15242il();
    }

    public List LlLI1(String str) {
        this.f18842IiL = Arrays.asList(new I11li1(0, str.length()));
        return m15257llL1ii(str, 0);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m15252Ll1(String str, int i) {
        this.f18845lLi1LL = str;
        this.f18844iILLL1 = str.toCharArray();
        this.f18846il.clear();
        this.f32792ILL = new lLi1LL(this.f18846il, str, this.f32793ILil);
        m15260lL(i);
        return !this.f18846il.isEmpty();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final lLi1LL m15253L11I(String str, int i) {
        p233L1.I1I i1i = new p233L1.I1I();
        if (m15252Ll1(str, i)) {
            org.greenrobot.eclipse.jdt.internal.formatter.IL1Iii iL1Iii = new org.greenrobot.eclipse.jdt.internal.formatter.IL1Iii(this.f32792ILL, this.f32793ILil, this.f18841IL);
            LIIlL lIIlL = new LIIlL(this.f32792ILL, this.f32793ILil);
            int i2 = 0;
            if (i == 16) {
                while (i2 < this.f18846il.size()) {
                    Token token = (Token) this.f18846il.get(i2);
                    if (token.f32803I1I == 1001) {
                        iL1Iii.m15244l(i2);
                        if (i2 >= this.f18846il.size() || this.f18846il.get(i2) != token) {
                            i2--;
                            token = (Token) this.f18846il.get(i2);
                        }
                        lIIlL.m13573lIlii(token, this.f32792ILL.m15306L11I(token.f32804IL1Iii));
                    }
                    i2++;
                }
            } else if (i == 32) {
                for (int i3 = 0; i3 < this.f18846il.size(); i3++) {
                    Token token2 = (Token) this.f18846il.get(i3);
                    if (token2.f32803I1I == 1002) {
                        iL1Iii.LlLI1(i3);
                        lIIlL.iIi1(token2, this.f32792ILL.m15306L11I(token2.f32804IL1Iii), false, false);
                    }
                }
            } else {
                if (i != 64) {
                    throw new AssertionError(String.valueOf(i));
                }
                for (Token token3 : this.f18846il) {
                    if (token3.f32803I1I == 1003) {
                        ((C1iIl) ((C3832ill) m15249ILl(8)).iI().get(0)).ILil(iL1Iii);
                        lIIlL.iIi1(token3, this.f32792ILL.m15306L11I(token3.f32804IL1Iii), false, false);
                    }
                }
            }
            I1I();
            IL il2 = new IL(str, this.f18842IiL, this.f32792ILL, this.f32793ILil);
            il2.m152691(2);
            for (Token token4 : this.f18846il) {
                List listM15279Ll1 = token4.m15279Ll1();
                if (token4.iIi1() && listM15279Ll1 != null && !listM15279Ll1.isEmpty()) {
                    il2.m15268l(token4);
                }
            }
            Iterator it = il2.iIlLiL().iterator();
            while (it.hasNext()) {
                i1i.ILil((lLi1LL) it.next());
            }
        }
        return i1i;
    }

    public final void iIi1() {
        C3772iLl c3772iLl = new C3772iLl(this.f32792ILL, this.f32793ILil);
        this.f18843L11I.ILil(c3772iLl);
        c3772iLl.m15680lIiI();
    }

    public final void iIlLiL(int i) {
        IiILI iiILI = new IiILI(this.f32792ILL, this.f32793ILil, i);
        this.f18843L11I.ILil(iiILI);
        I1I();
        iiILI.iIi1(this.f18843L11I, this.f18842IiL);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m15254iILLL1() {
        AbstractC3824IiL abstractC3824IiL = this.f18843L11I;
        if (abstractC3824IiL instanceof C3832ill) {
            C3832ill c3832ill = (C3832ill) abstractC3824IiL;
            List listLL = c3832ill.LL();
            AbstractC3824IiL abstractC3824IiLI1 = listLL.isEmpty() ? c3832ill.I1() : (AbstractC3824IiL) listLL.get(0);
            if (abstractC3824IiLI1 != null) {
                this.f32792ILL.m15319(this.f32792ILL.m15304Ll1(abstractC3824IiLI1, -1));
            }
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m15255lIiI(lI11lLL li11lll, Map map) {
        if (map != null) {
            this.f32791IL1Iii = new lI11lLL(map);
            this.f32793ILil = new lI11lLL(map);
            this.f32790I1I = m15259il(map);
            String str = (String) map.get("org.greenrobot.eclipse.jdt.core.compiler.source");
            this.f18841IL = str != null ? str : "13";
            this.f32794Ilil = TJAdUnitConstants.String.ENABLED.equals(map.get("org.greenrobot.eclipse.jdt.core.compiler.problem.enablePreviewFeatures"));
        } else {
            Map mapI1I = p186ll.ILil.I1I();
            this.f32791IL1Iii = new lI11lLL(mapI1I);
            this.f32793ILil = new lI11lLL(mapI1I);
            this.f32790I1I = "true";
            this.f18841IL = "13";
        }
        if (li11lll != null) {
            this.f32791IL1Iii.m15749LL(li11lll.m15748I11IIi());
            this.f32793ILil.m15749LL(li11lll.m15748I11IIi());
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m15256lIlii() {
        I1I i1i = new I1I(this.f32792ILL, this.f32793ILil);
        this.f18843L11I.ILil(i1i);
        i1i.m15217iILLL1();
        this.f18843L11I.ILil(new IL1(this.f32792ILL, this.f32793ILil));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final L11I m15258lLi1LL(int i) {
        L11I l11iM17427lLi1LL = L11I.m17427lLi1LL(13);
        if (i == 128) {
            l11iM17427lLi1LL.m17428ILl(Ilil());
        } else {
            l11iM17427lLi1LL.LlLI1(this.f18844iILLL1);
        }
        l11iM17427lLi1LL.m17431Ll1(((Integer) f18840Ll1.get(Integer.valueOf(i))).intValue());
        Hashtable hashtableILL = I1L11L.ILL();
        hashtableILL.put("org.greenrobot.eclipse.jdt.core.compiler.source", this.f18841IL);
        hashtableILL.put("org.greenrobot.eclipse.jdt.core.compiler.doc.comment.support", TJAdUnitConstants.String.ENABLED);
        hashtableILL.put("org.greenrobot.eclipse.jdt.core.compiler.problem.enablePreviewFeatures", TJAdUnitConstants.String.ENABLED);
        hashtableILL.put("org.greenrobot.eclipse.jdt.core.compiler.problem.reportPreviewFeatures", "ignore");
        l11iM17427lLi1LL.m17436il(hashtableILL);
        return l11iM17427lLi1LL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Object m15259il(Map map) {
        return map.get("org.greenrobot.eclipse.jdt.core.formatter.comment.format_comments");
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m15260lL(int i) {
        int iMo16582l1IIi1;
        this.f18846il.clear();
        L111 l111 = new L111(true, false, false, IL.m15572llL1ii(this.f18841IL), null, null, false, this.f32794Ilil);
        l111.m16580i1I1I1l(this.f18844iILLL1);
        l111.f20081LIll = (i & 128) != 0;
        while (true) {
            try {
                iMo16582l1IIi1 = l111.mo16582l1IIi1();
            } catch (InvalidInputException unused) {
                this.f18846il.add(Token.m15270IiL(l111, 0));
            }
            if (iMo16582l1IIi1 == 62) {
                return;
            } else {
                this.f18846il.add(Token.m15270IiL(l111, iMo16582l1IIi1));
            }
        }
    }

    public ILil(lI11lLL li11lll, Map map) {
        this.f18846il = new ArrayList();
        m15255lIiI(li11lll, map);
    }

    public final boolean ILL(AbstractC3824IiL abstractC3824IiL) {
        for (p046LIIi.IL il2 : ((C3832ill) abstractC3824IiL.iIlLiL()).m17664i11i()) {
            if (il2.Ilil()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public lLi1LL m15251IiL(int i, String str, LlLI1[] llLI1Arr, int i2, String str2) {
        if (I11li1(llLI1Arr, str.length())) {
            this.f18842IiL = Arrays.asList(llLI1Arr);
            I11L(i2, str2, i);
            int i3 = i & 112;
            if (i3 != 0) {
                return m15253L11I(str, i3);
            }
            if (m15257llL1ii(str, i) == null) {
                if (this.f18846il.isEmpty()) {
                    return new p233L1.I1I();
                }
                return null;
            }
            p233L1.I1I i1i = new p233L1.I1I();
            IL il2 = new IL(this.f18845lLi1LL, this.f18842IiL, this.f32792ILL, this.f32793ILil);
            this.f32792ILL.m15300IIi(0, il2);
            Iterator it = il2.iIlLiL().iterator();
            while (it.hasNext()) {
                i1i.ILil((lLi1LL) it.next());
            }
            return i1i;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final List m15257llL1ii(String str, int i) {
        if (!m15252Ll1(str, i)) {
            return null;
        }
        AbstractC3824IiL abstractC3824IiLM15249ILl = m15249ILl(i);
        this.f18843L11I = abstractC3824IiLM15249ILl;
        if (abstractC3824IiLM15249ILl == null) {
            return null;
        }
        if (i != 0) {
            m15254iILLL1();
        }
        iIi1();
        m15256lIlii();
        Lil();
        iIlLiL(i);
        return this.f18846il;
    }
}
