package Il1iLLi;

import java.util.Set;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;

/* JADX INFO: renamed from: Il1iLLi.丨丨丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C0018 extends AbstractC3741ILl {

    /* JADX INFO: renamed from: II丨L, reason: contains not printable characters */
    public AbstractC3741ILl[] f526IIL;

    /* JADX INFO: renamed from: 丨Li丨lil, reason: contains not printable characters */
    public int f527Lilil;

    /* JADX INFO: renamed from: 丨LlI丨1, reason: contains not printable characters */
    public AbstractC3741ILl f528LlI1;

    public C0018(AbstractC3741ILl[] abstractC3741ILlArr, C3742il c3742il) {
        this.f526IIL = abstractC3741ILlArr;
        this.f527Lilil = abstractC3741ILlArr.length;
        if (abstractC3741ILlArr[0].LiL1()) {
            return;
        }
        this.f528LlI1 = c3742il.l1Lll(TypeConstants.f18510iLI, null);
        this.f18398iLLILi |= 512;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I1L丨11L */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo569I1L11L() {
        int i = 0;
        int i2 = -1;
        while (true) {
            AbstractC3741ILl[] abstractC3741ILlArr = this.f526IIL;
            if (i >= abstractC3741ILlArr.length) {
                break;
            }
            if (abstractC3741ILlArr[i].LiL1() && this.f526IIL[i].f18423lilIL != 1) {
                if (i2 != -1) {
                    i2 = Integer.MAX_VALUE;
                    break;
                }
                i2 = i;
            }
            i++;
        }
        return (i2 <= -1 || i2 >= Integer.MAX_VALUE) ? this : this.f526IIL[i2].mo569I1L11L();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public boolean mo960IiILI(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2) {
        for (int i = 0; i < this.f527Lilil; i++) {
            if (!this.f526IIL[i].mo960IiILI(abstractC3741ILl, abstractC3741ILl2)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public boolean mo627L111(AbstractC1188ili abstractC1188ili) {
        for (int i = 0; i < this.f527Lilil; i++) {
            if (!this.f526IIL[i].mo627L111(abstractC1188ili)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean L1iI1(int i) {
        for (int i2 = 0; i2 < this.f527Lilil; i2++) {
            if (this.f526IIL[i2].L1iI1(i)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public boolean LI1(LiL1 liL1) {
        for (int i = 0; i < this.f527Lilil; i++) {
            if (!this.f526IIL[i].LI1(liL1)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean LIlLi() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean LL1IL() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: l1IIi1丨 */
    public void mo584l1IIi1(Set set) {
        int i = 0;
        while (true) {
            AbstractC3741ILl[] abstractC3741ILlArr = this.f526IIL;
            if (i >= abstractC3741ILlArr.length) {
                return;
            }
            abstractC3741ILlArr[i].mo584l1IIi1(set);
            i++;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public char[] I1Iili1() {
        StringBuffer stringBuffer = new StringBuffer(16);
        for (int i = 0; i < this.f527Lilil; i++) {
            stringBuffer.append(this.f526IIL[i].I1Iili1());
            if (i != this.f527Lilil - 1) {
                stringBuffer.append(" & ");
            }
        }
        return stringBuffer.toString().toCharArray();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public I1L11L[] I1LilL(AbstractC1188ili abstractC1188ili, boolean z, boolean z2) throws InvalidInputException {
        int length = this.f526IIL.length;
        I1L11L[][] i1l11lArr = new I1L11L[length][];
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            I1L11L[] i1l11lArrI1LilL = this.f526IIL[i].I1LilL(abstractC1188ili, z, true);
            i1l11lArr[i] = i1l11lArrI1LilL;
            length2 += i1l11lArrI1LilL.length;
        }
        I1L11L[] i1l11lArr2 = new I1L11L[length2];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            I1L11L[] i1l11lArr3 = i1l11lArr[i3];
            int length3 = i1l11lArr3.length;
            System.arraycopy(i1l11lArr3, 0, i1l11lArr2, i2, length3);
            i2 += length3;
        }
        return i1l11lArr2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I丨 */
    public LiL1 mo548I() {
        throw new UnsupportedOperationException();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIIiI */
    public AbstractC3741ILl mo725LlIl(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[this.f526IIL.length];
        int i = 0;
        while (true) {
            AbstractC3741ILl[] abstractC3741ILlArr2 = this.f526IIL;
            if (i >= abstractC3741ILlArr2.length) {
                return (AbstractC3741ILl) abstractC1188ili.llliI().m14960LLlI1(abstractC3741ILlArr);
            }
            abstractC3741ILlArr[i] = abstractC3741ILlArr2[i].mo725LlIl(abstractC1188ili, lilArr);
            i++;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIl丨丨L */
    public char[] mo550LIIlL() {
        StringBuffer stringBuffer = new StringBuffer(16);
        for (int i = 0; i < this.f527Lilil; i++) {
            stringBuffer.append(this.f526IIL[i].mo550LIIlL());
            if (i != this.f527Lilil - 1) {
                stringBuffer.append(" & ");
            }
        }
        return stringBuffer.toString().toCharArray();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public AbstractC3741ILl[] iI() {
        return this.f526IIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        StringBuffer stringBuffer = new StringBuffer(16);
        for (int i = 0; i < this.f527Lilil; i++) {
            stringBuffer.append(this.f526IIL[i].iIi1());
            if (i != this.f527Lilil - 1) {
                stringBuffer.append(" & ");
            }
        }
        return stringBuffer.toString().toCharArray();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨l丨 */
    public String mo580ill() {
        StringBuffer stringBuffer = new StringBuffer(16);
        for (int i = 0; i < this.f527Lilil; i++) {
            stringBuffer.append(this.f526IIL[i].mo580ill());
            if (i != this.f527Lilil - 1) {
                stringBuffer.append(" & ");
            }
        }
        return stringBuffer.toString();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i丨1lL1l */
    public AbstractC3741ILl mo581i1lL1l() {
        return this.f526IIL[0].LiL1() ? this.f526IIL[0] : this.f528LlI1;
    }

    /* JADX INFO: renamed from: 丨1ILLL1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m9611ILLL1(AbstractC1188ili abstractC1188ili) {
        int length = this.f526IIL.length;
        for (int i = 0; i < length; i++) {
            AbstractC3741ILl abstractC3741ILl = this.f526IIL[i];
            I1L11L i1l11lMo770iiIIi11 = abstractC3741ILl.mo770iiIIi11(abstractC1188ili, true);
            if (i1l11lMo770iiIIi11 != null && i1l11lMo770iiIIi11.mo605lIlii() != 17) {
                return abstractC3741ILl;
            }
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨L */
    public AbstractC3741ILl[] mo589L() {
        if (!this.f526IIL[0].LiL1()) {
            return this.f526IIL;
        }
        int i = this.f527Lilil;
        AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[i - 1];
        System.arraycopy(this.f526IIL, 1, abstractC3741ILlArr, 0, i - 1);
        return abstractC3741ILlArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public boolean mo962i11LL() {
        return this.f526IIL[0].mo962i11LL();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iIli1 */
    public long mo590iIli1() {
        for (AbstractC3741ILl abstractC3741ILl : this.f526IIL) {
            this.f18424ILlLl |= abstractC3741ILl.mo590iIli1();
        }
        return super.mo590iIli1();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨lI */
    public AbstractC3741ILl IliI(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[this.f526IIL.length];
        int i = 0;
        while (true) {
            AbstractC3741ILl[] abstractC3741ILlArr2 = this.f526IIL;
            if (i >= abstractC3741ILlArr2.length) {
                return (AbstractC3741ILl) abstractC1188ili.llliI().m14960LLlI1(abstractC3741ILlArr);
            }
            abstractC3741ILlArr[i] = abstractC3741ILlArr2[i].IliI(abstractC1188ili, lilArr);
            i++;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨lL */
    public char[] mo520lL() {
        StringBuffer stringBuffer = new StringBuffer(16);
        for (int i = 0; i < this.f527Lilil; i++) {
            stringBuffer.append(this.f526IIL[i].mo520lL());
            if (i != this.f527Lilil - 1) {
                stringBuffer.append(" & ");
            }
        }
        return stringBuffer.toString().toCharArray();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo598(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        return new C0018(this);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I11II丨i */
    public boolean mo769I11IIi(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, boolean z) {
        AbstractC3741ILl[] abstractC3741ILlArrII;
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this, lil)) {
            return true;
        }
        if ((lil instanceof AbstractC3741ILl) && (abstractC3741ILlArrII = ((AbstractC3741ILl) lil).iI()) != null && abstractC3741ILlArrII.length > 1) {
            int length = abstractC3741ILlArrII.length;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length];
            System.arraycopy(abstractC3741ILlArrII, 0, lilArr, 0, length);
            int i = length;
            for (int i2 = 0; i2 < this.f527Lilil; i2++) {
                AbstractC3741ILl abstractC3741ILl = this.f526IIL[i2];
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = lilArr[i3];
                        if (lil2 != null && abstractC3741ILl.mo769I11IIi(lil2, z)) {
                            lilArr[i3] = null;
                            i--;
                            if (i == 0) {
                                return true;
                            }
                        } else {
                            i3++;
                        }
                    }
                }
            }
            return false;
        }
        int i4 = 0;
        while (true) {
            AbstractC3741ILl[] abstractC3741ILlArr = this.f526IIL;
            if (i4 >= abstractC3741ILlArr.length) {
                return false;
            }
            if (abstractC3741ILlArr[i4].mo769I11IIi(lil, false)) {
                return true;
            }
            i4++;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I丨Ii */
    public char[] mo549IIi() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo569I1L11L = mo569I1L11L();
        if (lilMo569I1L11L != this) {
            return lilMo569I1L11L.mo549IIi();
        }
        AbstractC3741ILl[] abstractC3741ILlArr = this.f526IIL;
        AbstractC3741ILl abstractC3741ILl = abstractC3741ILlArr[0];
        if (abstractC3741ILl.f18423lilIL == 1 && abstractC3741ILlArr.length > 1) {
            return abstractC3741ILlArr[1].mo549IIi();
        }
        return abstractC3741ILl.mo549IIi();
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r10, Il1iLLi.AbstractC1188ili r11) {
        /*
            r9 = this;
            boolean r0 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(r9, r10)
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r10.mo507llL1ii()
            r2 = 8196(0x2004, float:1.1485E-41)
            if (r0 != r2) goto L26
            int r2 = r10.mo585lIII()
            if (r2 != r1) goto L26
            r0 = r10
            Il1iLLi.Il丨iLL1i r0 = (Il1iLLi.IliLL1i) r0
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r0 = r0.m5861ILLL1()
            boolean r2 = r0 instanceof Il1iLLi.C0018
            if (r2 == 0) goto L31
            Il1iLLi.丨丨丨丨 r0 = (Il1iLLi.C0018) r0
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r0 = r0.f526IIL
            goto L32
        L26:
            r2 = 32772(0x8004, float:4.5923E-41)
            if (r0 != r2) goto L31
            r0 = r10
            Il1iLLi.丨丨丨丨 r0 = (Il1iLLi.C0018) r0
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r0 = r0.f526IIL
            goto L32
        L31:
            r0 = 0
        L32:
            r2 = 0
            if (r0 == 0) goto L51
            int r3 = r0.length
            r4 = r2
        L37:
            if (r4 < r3) goto L3a
            return r1
        L3a:
            r5 = r0[r4]
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r6 = r9.f526IIL
            int r7 = r6.length
            r10 = r2
        L40:
            if (r10 < r7) goto L43
            return r2
        L43:
            r8 = r6[r10]
            boolean r8 = r8.LL(r5, r11)
            if (r8 == 0) goto L4e
            int r4 = r4 + 1
            goto L37
        L4e:
            int r10 = r10 + 1
            goto L40
        L51:
            r0 = r2
        L52:
            int r3 = r9.f527Lilil
            if (r0 < r3) goto L57
            return r2
        L57:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r3 = r9.f526IIL
            r3 = r3[r0]
            boolean r3 = r3.LL(r10, r11)
            if (r3 == 0) goto L62
            return r1
        L62:
            int r0 = r0 + 1
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.C0018.LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, Il1iLLi.丨ili丨):boolean");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean Ll1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, int i) {
        if (super.Ll1(lilArr, i)) {
            return true;
        }
        int i2 = 0;
        while (true) {
            AbstractC3741ILl[] abstractC3741ILlArr = this.f526IIL;
            if (i2 >= abstractC3741ILlArr.length) {
                return false;
            }
            if (abstractC3741ILlArr[i2].Ll1(lilArr, -1)) {
                return true;
            }
            i2++;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public int mo507llL1ii() {
        return 32772;
    }

    public String toString() {
        return mo580ill();
    }

    public C0018(C0018 c0018) {
        AbstractC3741ILl[] abstractC3741ILlArr = c0018.f526IIL;
        this.f526IIL = abstractC3741ILlArr;
        this.f527Lilil = c0018.f527Lilil;
        if (abstractC3741ILlArr[0].LiL1()) {
            return;
        }
        this.f528LlI1 = c0018.f528LlI1;
        this.f18398iLLILi |= 512;
    }
}
