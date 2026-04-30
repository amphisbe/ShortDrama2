package p178lLIL;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.LI11;
import Il1iLLi.LlLLL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortMethod;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class iIi1 extends IiL {

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public HashMap f17717IIi;

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public Set f17718LIll;

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public int[] f17719L1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ArrayList f17720ill;

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public int f17721iILLl;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ArrayList f17722;

    public static class IL1Iii implements Comparable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Lil f17723ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f17724;

        public Lil IL1Iii() {
            return this.f17723ill;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            if (obj instanceof IL1Iii) {
                return this.f17724 - ((IL1Iii) obj).f17724;
            }
            return 0;
        }

        public boolean equals(Object obj) {
            if (obj instanceof IL1Iii) {
                IL1Iii iL1Iii = (IL1Iii) obj;
                if (this.f17724 == iL1Iii.f17724 && this.f17723ill.equals(iL1Iii.f17723ill)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f17724 + p046LIIi.ILil.m1966lIII(this.f17723ill.mo549IIi());
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append('(');
            stringBuffer.append(this.f17724);
            stringBuffer.append(AbstractJsonLexerKt.COMMA);
            stringBuffer.append(this.f17723ill.mo549IIi());
            stringBuffer.append(')');
            return String.valueOf(stringBuffer);
        }

        public IL1Iii(int i, Lil lil) {
            this.f17724 = i;
            this.f17723ill = lil;
        }
    }

    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f31893IL1Iii;
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: I丨L */
    public void mo13726IL(AbstractC1188ili abstractC1188ili, int i) {
        int i2;
        for (int i3 = 0; i3 < this.f17561L111; i3++) {
            IIiI iIiI = this.f31771LL1IL[i3];
            if (iIiI != null && m138241ILLL1(abstractC1188ili, i, iIiI) && ((i2 = iIiI.f364IlL) == 0 || iIiI.f21559iii[((i2 - 1) << 1) + 1] != -1)) {
                iIiI.m529ill(this.f31764I11L);
            }
        }
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: II丨L */
    public void mo13708IIL(Lil lil, int i, boolean z) {
        int i2;
        if (!z || (i2 = lil.f18423lilIL) == 6) {
            return;
        }
        if (i2 == 7 || i2 == 8) {
            this.f17573l += 2;
        } else {
            this.f17573l++;
        }
    }

    /* JADX INFO: renamed from: II丨LLi, reason: contains not printable characters */
    public boolean m13910IILLi() {
        return this.f17717IIi.size() != 0;
    }

    @Override // p178lLIL.IiL
    public void LIIL(AbstractC1188ili abstractC1188ili, int i) {
        int i2 = this.f17561L111;
        for (int i3 = 0; i3 < i2; i3++) {
            IIiI iIiI = this.f31771LL1IL[i3];
            if (iIiI != null && iIiI.f364IlL > 0 && !m138241ILLL1(abstractC1188ili, i, iIiI)) {
                if (this.f17719L1l != null) {
                    int i4 = this.f17721iILLl;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (m138241ILLL1(abstractC1188ili, this.f17719L1l[i5], iIiI)) {
                            break;
                        }
                    }
                    iIiI.m527LIll(this.f31764I11L);
                } else {
                    iIiI.m527LIll(this.f31764I11L);
                }
            }
        }
    }

    @Override // p178lLIL.IiL
    public void LIiiILi(Object[] objArr, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, I1I i1i, AbstractC1188ili abstractC1188ili) {
        int i = this.f31764I11L;
        super.LIiiILi(objArr, iL1Iii, i1i, abstractC1188ili);
        if (i == this.f31764I11L) {
            throw new AbortMethod(abstractC1188ili.Li().f18235Ill, null);
        }
    }

    /* JADX INFO: renamed from: L丨1ILI丨I, reason: contains not printable characters */
    public void m13911L1ILII() {
        int length = this.f31773LlLI1.length;
        for (int i = 0; i < length; i++) {
            IIiI iIiI = this.f31773LlLI1[i];
            if (iIiI != null && iIiI.llI()) {
                iIiI.m535();
            }
        }
    }

    public int[] iLLlI() {
        Set setKeySet = this.f17717IIi.keySet();
        int[] iArr = new int[setKeySet.size()];
        Iterator it = setKeySet.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Integer) it.next()).intValue();
            i++;
        }
        Arrays.sort(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: i丨1Ii11l, reason: contains not printable characters */
    public IL1Iii[] m13913i1Ii11l() {
        Set set = this.f17718LIll;
        if (set == null) {
            return null;
        }
        IL1Iii[] iL1IiiArr = new IL1Iii[set.size()];
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            iL1IiiArr[i] = (IL1Iii) it.next();
            i++;
        }
        Arrays.sort(iL1IiiArr);
        return iL1IiiArr;
    }

    /* JADX INFO: renamed from: lL1i丨, reason: contains not printable characters */
    public void m13914lL1i(int i, Lil lil) {
        if (this.f17718LIll == null) {
            this.f17718LIll = new HashSet();
        }
        this.f17718LIll.add(new IL1Iii(i, lil));
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo13819lLi1LL(IIiI iIiI) {
        if (iIiI.f21559iii == null) {
            m13742LLLlI11(iIiI);
        }
        iIiI.m529ill(this.f31764I11L);
    }

    /* JADX INFO: renamed from: 丨iL1II, reason: contains not printable characters */
    public void m13915iL1II() {
        this.f17721iILLl--;
    }

    /* JADX INFO: renamed from: 丨iLL, reason: contains not printable characters */
    public void m13916iLL(int i) {
        if (this.f17719L1l == null) {
            this.f17719L1l = new int[3];
        }
        int[] iArr = this.f17719L1l;
        int length = iArr.length;
        if (length == this.f17721iILLl) {
            int[] iArr2 = new int[length * 2];
            this.f17719L1l = iArr2;
            System.arraycopy(iArr, 0, iArr2, 0, length);
        }
        int[] iArr3 = this.f17719L1l;
        int i2 = this.f17721iILLl;
        this.f17721iILLl = i2 + 1;
        iArr3[i2] = i;
    }

    public iIi1(L1IIlli.ILil iLil) {
        super(iLil);
        this.f17563L11I |= 16;
    }

    @Override // p178lLIL.IiL
    public void I11L() {
        super.I11L();
        lI1(this.f31764I11L);
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: I1IL丨II1 */
    public void mo13703I1ILII1() {
        m13911L1ILII();
        super.mo13703I1ILII1();
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: IL丨丨l */
    public void mo13713ILl() {
        super.mo13713ILl();
        lI1(this.f31764I11L);
    }

    @Override // p178lLIL.IiL
    public void IiIllLI(int i, I1I i1i) {
        super.IiIllLI(i, i1i);
        m13912iilIl(i);
    }

    @Override // p178lLIL.IiL
    public void IlLlL(Lil lil) {
        super.IlLlL(lil);
        m13914lL1i(this.f31764I11L, lil);
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: IlL丨Ll */
    public void mo13718IlLLl(I1I i1i) {
        super.mo13718IlLLl(i1i);
        lI1(this.f31764I11L);
    }

    @Override // p178lLIL.IiL
    public void L1ii1(AbstractC1188ili abstractC1188ili, Lil lil, LlLLL llLLL) {
        String strReplace;
        if (lil.ill1LI1l() && lil != Lil.f32458iIiII) {
            IlILI(lil.f18423lilIL);
            return;
        }
        if (this.f17567lIII >= 3211264) {
            ilIlIiI(lil);
            return;
        }
        I1I i1i = new I1I(this);
        if (llLLL != null) {
            LII((byte) -78, llLLL, null);
            I1();
            m13841L1l(i1i);
            m13862l();
        }
        LI11 li11 = Lil.f32458iIiII;
        ILL ill = new ILL(this, li11);
        ill.mo13699IL();
        if (lil == li11) {
            strReplace = "java.lang.Object";
        } else {
            strReplace = String.valueOf(lil.mo549IIi()).replace(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR);
        }
        i1IlIiLI(strReplace);
        m13872lL1();
        ill.I1I();
        if (llLLL != null) {
            I1();
            LII((byte) -77, llLLL, null);
        }
        i1iL1(i1i);
        int i = this.f17573l;
        IlLlL(abstractC1188ili.iI());
        ill.ILil();
        m13777iLLILi();
        l1Lll();
        IiLIl1I();
        m13839L1();
        Ii();
        I11L();
        i1i.mo13696L11I();
        this.f17573l = i;
    }

    @Override // p178lLIL.IiL
    public void LIii1II(L1IIlli.ILil iLil) {
        super.LIii1II(iLil);
        this.f17721iILLl = 0;
        HashMap map = this.f17717IIi;
        if (map != null) {
            map.clear();
        }
        Set set = this.f17718LIll;
        if (set != null) {
            set.clear();
        }
        ArrayList arrayList = this.f17720ill;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList arrayList2 = this.f17722;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
    }

    @Override // p178lLIL.IiL
    public void LiiLI(L1IIlli.ILil iLil) {
        super.LiiLI(iLil);
        this.f17721iILLl = 0;
        HashMap map = this.f17717IIi;
        if (map != null) {
            map.clear();
        }
        Set set = this.f17718LIll;
        if (set != null) {
            set.clear();
        }
        ArrayList arrayList = this.f17720ill;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList arrayList2 = this.f17722;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
    }

    @Override // p178lLIL.IiL
    public void i1iL1(I1I i1i) {
        super.i1iL1(i1i);
        lI1(this.f31764I11L);
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: iLiLI丨 */
    public void mo13773iLiLI() {
        super.mo13773iLiLI();
        lI1(this.f31764I11L);
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: iL丨1 */
    public void mo13776iL1(I1I i1i) {
        super.mo13776iL1(i1i);
        lI1(i1i.f31760ILil);
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: iL丨i */
    public void mo13778iLi(I1I i1i, int i) {
        super.mo13778iLi(i1i, i);
        lI1(i1i.f31760ILil);
    }

    @Override // p178lLIL.IiL
    public void ii(I1L11L i1l11l) {
        super.ii(i1l11l);
        HashMap map = this.f17717IIi;
        if (map == null) {
            this.f17717IIi = new HashMap();
        } else {
            map.clear();
        }
    }

    /* JADX INFO: renamed from: iilI丨l丨, reason: contains not printable characters */
    public void m13912iilIl(int i) {
        Integer numValueOf = Integer.valueOf(i);
        ILil iLil = (ILil) this.f17717IIi.get(numValueOf);
        if (iLil != null) {
            int i2 = iLil.f31893IL1Iii - 1;
            iLil.f31893IL1Iii = i2;
            if (i2 <= 0) {
                this.f17717IIi.remove(numValueOf);
            }
        }
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: ilI丨1ILI */
    public void mo13784ilI1ILI() {
        m13911L1ILII();
        super.mo13784ilI1ILI();
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: ili丨11 */
    public void mo13786ili11() {
        super.mo13786ili11();
        lI1(this.f31764I11L);
    }

    @Override // p178lLIL.IiL
    public void l1LIiIl() {
        super.l1LIiIl();
        lI1(this.f31764I11L);
    }

    @Override // p178lLIL.IiL
    public void l1i(I1I i1i) {
        super.l1i(i1i);
        lI1(i1i.f31760ILil);
    }

    public void lI1(int i) {
        Integer numValueOf = Integer.valueOf(i);
        ILil iLil = (ILil) this.f17717IIi.get(numValueOf);
        if (iLil != null) {
            iLil.f31893IL1Iii++;
        } else {
            this.f17717IIi.put(numValueOf, new ILil());
        }
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: lL1丨lLI */
    public void mo13809lL1lLI(int i, int i2) {
        super.mo13809lL1lLI(i, i2);
        lI1(this.f31764I11L);
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: 丨i丨i1 */
    public void mo13861ii1() {
        super.mo13861ii1();
        lI1(this.f31764I11L);
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: 丨lI */
    public void mo13863lI() {
        super.mo13863lI();
        lI1(this.f31764I11L);
    }
}
