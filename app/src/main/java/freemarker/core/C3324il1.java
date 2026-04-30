package freemarker.core;

import java.io.IOException;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.丨il1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C3324il1 extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public char[] f14953ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final boolean f14954li11;

    public C3324il1(String str, boolean z) {
        this(str.toCharArray(), z);
    }

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public static char[] m9834LL(char[] cArr, int i) {
        return m9836IL1iLI(cArr, i, cArr.length);
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public static char[] m9835iliiL(char[] cArr, char[] cArr2) {
        char[] cArr3 = new char[cArr.length + cArr2.length];
        System.arraycopy(cArr, 0, cArr3, 0, cArr.length);
        System.arraycopy(cArr2, 0, cArr3, cArr.length, cArr2.length);
        return cArr3;
    }

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public static char[] m9836IL1iLI(char[] cArr, int i, int i2) {
        int i3 = i2 - i;
        char[] cArr2 = new char[i3];
        System.arraycopy(cArr, i, cArr2, 0, i3);
        return cArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0024, code lost:
    
        return false;
     */
    @Override // freemarker.core.LLil1iI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean LII() {
        /*
            r5 = this;
            r0 = 1
            boolean r1 = r5.LIlLi(r0)
            r2 = 0
            if (r1 == 0) goto L9
            return r2
        L9:
            r1 = r2
        La:
            char[] r3 = r5.f14953ILLIi
            int r4 = r3.length
            if (r1 >= r4) goto L25
            char r3 = r3[r1]
            r4 = 10
            if (r3 == r4) goto L24
            r4 = 13
            if (r3 != r4) goto L1a
            goto L24
        L1a:
            boolean r3 = java.lang.Character.isWhitespace(r3)
            if (r3 != 0) goto L21
            return r0
        L21:
            int r1 = r1 + 1
            goto La
        L24:
            return r2
        L25:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3324il1.LII():boolean");
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: 丨1丨iIl */
    public boolean mo95311iIl() {
        if (LIlLi(true)) {
            return false;
        }
        for (int length = this.f14953ILLIi.length - 1; length >= 0; length--) {
            char c = this.f14953ILLIi[length];
            if (c == '\n' || c == '\r') {
                return false;
            }
            if (!Character.isWhitespace(c)) {
                return true;
            }
        }
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 1;
    }

    public C3324il1(char[] cArr, boolean z) {
        this.f14953ILLIi = cArr;
        this.f14954li11 = z;
    }

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public final boolean m9838IL11L(LLil1iI lLil1iI) {
        if (lLil1iI != null) {
            return lLil1iI.m9529l() == null && (lLil1iI instanceof liliiL1);
        }
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14926LLlI1;
        }
        throw new IndexOutOfBoundsException();
    }

    public final int L1ii1() {
        char[] cArr = this.f14953ILLIi;
        for (int length = cArr.length - 1; length >= 0; length--) {
            char c = cArr[length];
            if (c == '\r' || c == '\n') {
                return length;
            }
        }
        return -1;
    }

    public final int L1li1() {
        char[] cArr = this.f14953ILLIi;
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            if (c == '\r' || c == '\n') {
                return i;
            }
        }
        return -1;
    }

    @Override // freemarker.core.LLil1iI
    public boolean LIlLi(boolean z) {
        char[] cArr = this.f14953ILLIi;
        if (cArr == null || cArr.length == 0) {
            return true;
        }
        if (!z || !IIi.LL1IL(cArr)) {
            return false;
        }
        boolean zM9838IL11L = m9838IL11L(m9529l());
        LLil1iI lLil1iILLIL1 = lLIL1();
        LLil1iI lLil1iIM9533IillIi = m9533IillIi();
        return ((lLil1iILLIL1 == null && zM9838IL11L) || Li1l(lLil1iILLIL1)) && ((lLil1iIM9533IillIi == null && zM9838IL11L) || Li1l(lLil1iIM9533IillIi));
    }

    public final boolean Li1l(LLil1iI lLil1iI) {
        return (lLil1iI instanceof LLIl11l) || (lLil1iI instanceof iILLL1) || (lLil1iI instanceof C3249IiL) || (lLil1iI instanceof C3279ilILI) || (lLil1iI instanceof C3244I1L) || (lLil1iI instanceof lILi1lLl);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#text";
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI iIlL1(boolean z) {
        if (this.f14953ILLIi.length != 0) {
            boolean zIIi1II = IIi1II();
            boolean zM9839i = m9839i();
            if (z && this.f14953ILLIi.length != 0 && (!m9838IL11L(m9529l()) || lLIL1() != null)) {
                int iM9840li1Ii1i = !zIIi1II ? m9840li1Ii1i() : 0;
                int iM9841llI11I = !zM9839i ? m9841llI11I() : 0;
                if (iM9841llI11I != 0 || iM9840li1Ii1i != 0) {
                    char[] cArr = this.f14953ILLIi;
                    this.f14953ILLIi = m9836IL1iLI(cArr, iM9841llI11I, cArr.length - iM9840li1Ii1i);
                    if (iM9841llI11I > 0) {
                        this.f14771L11++;
                        this.f14774 = 1;
                    }
                    if (iM9840li1Ii1i > 0) {
                        this.f14772LlIl = 0;
                    }
                }
            }
        }
        return this;
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        if (!z) {
            return "text " + IIi.llI(new String(this.f14953ILLIi));
        }
        String str = new String(this.f14953ILLIi);
        if (!this.f14954li11) {
            return str;
        }
        return "<#noparse>" + str + "</#noparse>";
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return new String(this.f14953ILLIi);
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws IOException {
        environment.m9359II1LL().write(this.f14953ILLIi);
        return null;
    }

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public void m9837I11IIi(String str) {
        this.f14953ILLIi = str.toCharArray();
    }

    public final boolean IIi1II() {
        boolean z = false;
        for (LLil1iI lLil1iIM9526iil1 = m9526iil1(); lLil1iIM9526iil1 != null && lLil1iIM9526iil1.f14771L11 == this.f14770IIiI; lLil1iIM9526iil1 = lLil1iIM9526iil1.m9526iil1()) {
            if (lLil1iIM9526iil1 instanceof IiLIl1I) {
                IiLIl1I iiLIl1I = (IiLIl1I) lLil1iIM9526iil1;
                boolean z2 = iiLIl1I.f14612ILLIi;
                if (!z2 && !iiLIl1I.f14613li11) {
                    z = true;
                }
                if (z2) {
                    int iL1ii1 = L1ii1();
                    if (iL1ii1 >= 0 || this.f14774 == 1) {
                        int i = iL1ii1 + 1;
                        char[] cArrM9836IL1iLI = m9836IL1iLI(this.f14953ILLIi, 0, i);
                        char[] cArrM9834LL = m9834LL(this.f14953ILLIi, i);
                        if (IIi.LL1IL(cArrM9834LL)) {
                            this.f14953ILLIi = cArrM9836IL1iLI;
                            this.f14772LlIl = 0;
                        } else {
                            int i2 = 0;
                            while (Character.isWhitespace(cArrM9834LL[i2])) {
                                i2++;
                            }
                            this.f14953ILLIi = m9835iliiL(cArrM9836IL1iLI, m9834LL(cArrM9834LL, i2));
                        }
                    }
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public final boolean m9839i() {
        boolean z = false;
        for (LLil1iI lLil1iIM9532ILI = m9532ILI(); lLil1iIM9532ILI != null && lLil1iIM9532ILI.f14770IIiI == this.f14771L11; lLil1iIM9532ILI = lLil1iIM9532ILI.m9532ILI()) {
            if (lLil1iIM9532ILI instanceof IiLIl1I) {
                IiLIl1I iiLIl1I = (IiLIl1I) lLil1iIM9532ILI;
                if (!iiLIl1I.f14612ILLIi && !iiLIl1I.f14613li11) {
                    z = true;
                }
                if (iiLIl1I.f14613li11) {
                    int iL1li1 = L1li1();
                    int i = iL1li1 + 1;
                    if (i == 0) {
                        return false;
                    }
                    char[] cArr = this.f14953ILLIi;
                    if (cArr.length > i && cArr[iL1li1] == '\r' && cArr[i] == '\n') {
                        i = iL1li1 + 2;
                    }
                    char[] cArrM9834LL = m9834LL(cArr, i);
                    char[] cArrM9836IL1iLI = m9836IL1iLI(this.f14953ILLIi, 0, i);
                    if (IIi.LL1IL(cArrM9836IL1iLI)) {
                        this.f14953ILLIi = cArrM9834LL;
                        this.f14771L11++;
                        this.f14774 = 1;
                    } else {
                        int length = cArrM9836IL1iLI.length - 1;
                        while (Character.isWhitespace(this.f14953ILLIi[length])) {
                            length--;
                        }
                        char[] cArrM9836IL1iLI2 = m9836IL1iLI(this.f14953ILLIi, 0, length + 1);
                        if (IIi.LL1IL(cArrM9834LL)) {
                            LLil1iI lLil1iIM9526iil1 = m9526iil1();
                            boolean z2 = true;
                            while (true) {
                                if (lLil1iIM9526iil1 == null || lLil1iIM9526iil1.f14771L11 != this.f14770IIiI) {
                                    break;
                                }
                                if (lLil1iIM9526iil1.mo95311iIl()) {
                                    z2 = false;
                                }
                                if ((lLil1iIM9526iil1 instanceof IiLIl1I) && ((IiLIl1I) lLil1iIM9526iil1).f14612ILLIi) {
                                    z2 = true;
                                    break;
                                }
                                lLil1iIM9526iil1 = lLil1iIM9526iil1.m9526iil1();
                            }
                            if (z2) {
                                cArrM9834LL = li1.I11L.f31173I1I;
                            }
                        }
                        this.f14953ILLIi = m9835iliiL(cArrM9836IL1iLI2, cArrM9834LL);
                    }
                    z = true;
                } else {
                    continue;
                }
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public final int m9840li1Ii1i() {
        int iL1ii1 = L1ii1();
        if (iL1ii1 == -1 && this.f14774 != 1) {
            return 0;
        }
        int i = iL1ii1 + 1;
        if (!IIi.m13031L111(this.f14953ILLIi, i)) {
            return 0;
        }
        for (LLil1iI lLil1iIM9526iil1 = m9526iil1(); lLil1iIM9526iil1 != null && lLil1iIM9526iil1.f14771L11 == this.f14770IIiI; lLil1iIM9526iil1 = lLil1iIM9526iil1.m9526iil1()) {
            if (lLil1iIM9526iil1.LII()) {
                return 0;
            }
        }
        return this.f14953ILLIi.length - i;
    }

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public final int m9841llI11I() {
        int iL1li1 = L1li1();
        if (iL1li1 == -1 && this.f14774 != 1) {
            return 0;
        }
        int i = iL1li1 + 1;
        char[] cArr = this.f14953ILLIi;
        if (cArr.length > i && i > 0 && cArr[iL1li1] == '\r' && cArr[i] == '\n') {
            i = iL1li1 + 2;
        }
        if (!IIi.m13059LLlI1(cArr, 0, i)) {
            return 0;
        }
        for (LLil1iI lLil1iIM9532ILI = m9532ILI(); lLil1iIM9532ILI != null && lLil1iIM9532ILI.f14770IIiI == this.f14771L11; lLil1iIM9532ILI = lLil1iIM9532ILI.m9532ILI()) {
            if (lLil1iIM9532ILI.mo95311iIl()) {
                return 0;
            }
        }
        return i;
    }
}
