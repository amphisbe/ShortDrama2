package L1IIlli;

import Il1iLLi.LL;
import LlIII.llI;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p259llii.LL1IL;

/* JADX INFO: renamed from: L1IIlli.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IL {

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public static final int[] f22092llliI = llI.f2055LlIl;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static final Comparator f1005l = new IL1Iii();

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public boolean f22093I11L;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f22095I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public p046LIIi.IL1Iii[] f22096IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int[] f22097ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public p046LIIi.IL1Iii[] f22098ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f1006ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public lIlii f22099Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f1007IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f1008IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f22100Lil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public LL1IL f1009Ll1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public char[][] f22103iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Set f1011iILLL1;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public char[] f1014llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Map f1015lLi1LL;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int f1017lL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f1010L11I = false;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f1016il = false;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Map f1012lIiI = new Hashtable(11);

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public boolean f22101LlLI1 = false;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f1013lIlii = false;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public boolean f22102iIi1 = false;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public boolean f22094I11li1 = false;

    /* JADX INFO: renamed from: L1IIlli.I丨L$IL1Iii */
    public class IL1Iii implements Comparator {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((p046LIIi.IL1Iii) obj).mo1982iILLL1() - ((p046LIIi.IL1Iii) obj2).mo1982iILLL1();
        }
    }

    public IL(char[] cArr, int i, int i2, int i3) {
        this.f1014llL1ii = cArr;
        this.f1006ILl = i;
        this.f22100Lil = i2;
        this.f1008IiL = i3;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public IL m1568lIlii() {
        this.f22101LlLI1 = true;
        this.f1015lLi1LL = null;
        this.f1011iILLL1 = null;
        return this;
    }

    public p046LIIi.IL1Iii[] I1I() {
        int i;
        int i2;
        int i3;
        if (this.f22096IL1Iii != null) {
            p046LIIi.IL1Iii[] iL1IiiArr = new p046LIIi.IL1Iii[this.f22095I1I];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = this.f22095I1I;
                if (i4 >= i) {
                    break;
                }
                p046LIIi.IL1Iii iL1Iii = this.f22096IL1Iii[i4];
                if (iL1Iii.ILil() != 536871825) {
                    i3 = i5 + 1;
                    iL1IiiArr[i5] = iL1Iii;
                } else {
                    lIlii lilii = this.f22099Ilil;
                    if (lilii == null || !p046LIIi.ILil.I11li1(lilii.I1(), TypeConstants.f32527LiiLIiIL)) {
                        i4++;
                    } else {
                        i3 = i5 + 1;
                        iL1IiiArr[i5] = iL1Iii;
                    }
                }
                i5 = i3;
                i4++;
            }
            if (i5 < i) {
                p046LIIi.IL1Iii[] iL1IiiArr2 = new p046LIIi.IL1Iii[i5];
                System.arraycopy(iL1IiiArr, 0, iL1IiiArr2, 0, i5);
                this.f22095I1I = i5;
                iL1IiiArr = iL1IiiArr2;
            }
            this.f22096IL1Iii = iL1IiiArr;
            int i6 = this.f1008IiL;
            if (i6 > 0 && (i2 = this.f22095I1I) > i6) {
                m1564Ll1(iL1IiiArr, 0, i2 - 1);
                int i7 = this.f1008IiL;
                this.f22095I1I = i7;
                p046LIIi.IL1Iii[] iL1IiiArr3 = this.f22096IL1Iii;
                p046LIIi.IL1Iii[] iL1IiiArr4 = new p046LIIi.IL1Iii[i7];
                this.f22096IL1Iii = iL1IiiArr4;
                System.arraycopy(iL1IiiArr3, 0, iL1IiiArr4, 0, i7);
            }
            p046LIIi.IL1Iii[] iL1IiiArr5 = this.f22096IL1Iii;
            Arrays.sort(iL1IiiArr5, 0, iL1IiiArr5.length, f1005l);
        }
        return this.f22096IL1Iii;
    }

    public boolean ILL() {
        return this.f22093I11L;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m1561ILl(char[] cArr, ILil iLil) {
        LL ll2 = iLil.f991Lii;
        if (ll2 != null && !ll2.lI1I1() && ll2.m148621iIl()) {
            this.f1013lIlii = true;
        }
        this.f1012lIiI.put(cArr, iLil);
    }

    public lIlii Ilil() {
        return this.f22099Ilil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ILil[] m1562IL() {
        ILil[] iLilArr = new ILil[this.f1012lIiI.size()];
        this.f1012lIiI.values().toArray(iLilArr);
        return iLilArr;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int[] m1563IiL() {
        int[] iArr = this.f22097ILL;
        return iArr == null ? f22092llliI : iArr;
    }

    public void Lil(char[][] cArr) {
        this.f22103iIlLiL = cArr;
    }

    public final void LlLI1(p046LIIi.IL1Iii iL1Iii) {
        int i = this.f1007IL;
        if (i == 0) {
            this.f22098ILil = new p046LIIi.IL1Iii[5];
        } else {
            p046LIIi.IL1Iii[] iL1IiiArr = this.f22098ILil;
            if (i == iL1IiiArr.length) {
                p046LIIi.IL1Iii[] iL1IiiArr2 = new p046LIIi.IL1Iii[i * 2];
                this.f22098ILil = iL1IiiArr2;
                System.arraycopy(iL1IiiArr, 0, iL1IiiArr2, 0, i);
            }
        }
        p046LIIi.IL1Iii[] iL1IiiArr3 = this.f22098ILil;
        int i2 = this.f1007IL;
        this.f1007IL = i2 + 1;
        iL1IiiArr3[i2] = iL1Iii;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m1564Ll1(p046LIIi.IL1Iii[] iL1IiiArr, int i, int i2) {
        if (i >= i2) {
            return;
        }
        int iIL1Iii = IL1Iii(iL1IiiArr[((i2 - i) / 2) + i]);
        int i3 = i;
        int i4 = i2;
        while (true) {
            if (IL1Iii(iL1IiiArr[i4]) >= iIL1Iii) {
                while (iIL1Iii < IL1Iii(iL1IiiArr[i3])) {
                    i3++;
                }
                if (i3 <= i4) {
                    p046LIIi.IL1Iii iL1Iii = iL1IiiArr[i3];
                    iL1IiiArr[i3] = iL1IiiArr[i4];
                    iL1IiiArr[i4] = iL1Iii;
                    i3++;
                    i4--;
                }
                if (i3 > i4) {
                    break;
                }
            } else {
                i4--;
            }
        }
        if (i < i4) {
            m1564Ll1(iL1IiiArr, i, i4);
        }
        if (i3 < i2) {
            m1564Ll1(iL1IiiArr, i3, i2);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public p046LIIi.IL1Iii[] m1565L11I() {
        int i;
        p046LIIi.IL1Iii[] iL1IiiArr = this.f22096IL1Iii;
        if (iL1IiiArr != null) {
            int i2 = this.f22095I1I;
            if (i2 != iL1IiiArr.length) {
                p046LIIi.IL1Iii[] iL1IiiArr2 = new p046LIIi.IL1Iii[i2];
                this.f22096IL1Iii = iL1IiiArr2;
                System.arraycopy(iL1IiiArr, 0, iL1IiiArr2, 0, i2);
            }
            int i3 = this.f1008IiL;
            if (i3 > 0 && (i = this.f22095I1I) > i3) {
                m1564Ll1(this.f22096IL1Iii, 0, i - 1);
                int i4 = this.f1008IiL;
                this.f22095I1I = i4;
                p046LIIi.IL1Iii[] iL1IiiArr3 = this.f22096IL1Iii;
                p046LIIi.IL1Iii[] iL1IiiArr4 = new p046LIIi.IL1Iii[i4];
                this.f22096IL1Iii = iL1IiiArr4;
                System.arraycopy(iL1IiiArr3, 0, iL1IiiArr4, 0, i4);
            }
            p046LIIi.IL1Iii[] iL1IiiArr5 = this.f22096IL1Iii;
            Arrays.sort(iL1IiiArr5, 0, iL1IiiArr5.length, f1005l);
        }
        return this.f22096IL1Iii;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public char[] m1566iILLL1() {
        return this.f1014llL1ii;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m1569llL1ii(p046LIIi.IL1Iii iL1Iii) {
        Map map = this.f1015lLi1LL;
        if (map != null) {
            map.remove(iL1Iii);
        }
        Set set = this.f1011iILLL1;
        if (set != null) {
            set.remove(iL1Iii);
        }
        if (iL1Iii.Ilil()) {
            this.f1017lL--;
        }
        this.f22095I1I--;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f1014llL1ii != null) {
            stringBuffer.append("Filename : ");
            stringBuffer.append(this.f1014llL1ii);
            stringBuffer.append('\n');
        }
        if (this.f1012lIiI != null) {
            stringBuffer.append("COMPILED type(s)\t\n");
            for (char[] cArr : this.f1012lIiI.keySet()) {
                stringBuffer.append("\t - ");
                stringBuffer.append(cArr);
                stringBuffer.append('\n');
            }
        } else {
            stringBuffer.append("No COMPILED type\n");
        }
        if (this.f22096IL1Iii != null) {
            stringBuffer.append(this.f22095I1I);
            stringBuffer.append(" PROBLEM(s) detected \n");
            for (int i = 0; i < this.f22095I1I; i++) {
                stringBuffer.append("\t - ");
                stringBuffer.append(this.f22096IL1Iii[i]);
                stringBuffer.append('\n');
            }
        } else {
            stringBuffer.append("No PROBLEM\n");
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public p046LIIi.IL1Iii[] m1571il() {
        p046LIIi.IL1Iii[] iL1IiiArr = this.f22098ILil;
        if (iL1IiiArr != null) {
            int i = this.f1007IL;
            if (i != iL1IiiArr.length) {
                p046LIIi.IL1Iii[] iL1IiiArr2 = new p046LIIi.IL1Iii[i];
                this.f22098ILil = iL1IiiArr2;
                System.arraycopy(iL1IiiArr, 0, iL1IiiArr2, 0, i);
            }
            p046LIIi.IL1Iii[] iL1IiiArr3 = this.f22098ILil;
            Arrays.sort(iL1IiiArr3, 0, iL1IiiArr3.length, f1005l);
        }
        return this.f22098ILil;
    }

    public final int IL1Iii(p046LIIi.IL1Iii iL1Iii) {
        p18811.Lil lil;
        int iMo1981IiL = 10000 - iL1Iii.mo1981IiL();
        if (iMo1981IiL < 0) {
            iMo1981IiL = 0;
        }
        if (iL1Iii.Ilil()) {
            iMo1981IiL += 100000;
        }
        Map map = this.f1015lLi1LL;
        if (map == null) {
            lil = null;
        } else {
            lil = (p18811.Lil) map.get(iL1Iii);
        }
        if (lil != null) {
            if (lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) {
                if (((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) lil).mo14538i1I1I1l()) {
                    iMo1981IiL += 10000;
                }
            } else {
                iMo1981IiL += 40000;
            }
            if (this.f1011iILLL1.contains(iL1Iii)) {
                return iMo1981IiL + 20000;
            }
            return iMo1981IiL;
        }
        return iMo1981IiL + 40000;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p046LIIi.IL1Iii[] ILil() {
        /*
            r13 = this;
            LII丨i.IL1Iii[] r0 = r13.m1565L11I()
            r1 = 0
            if (r0 == 0) goto L9
            int r2 = r0.length
            goto La
        L9:
            r2 = r1
        La:
            LII丨i.IL1Iii[] r3 = r13.m1571il()
            if (r3 == 0) goto L12
            int r4 = r3.length
            goto L13
        L12:
            r4 = r1
        L13:
            if (r4 != 0) goto L16
            return r0
        L16:
            if (r2 != 0) goto L19
            return r3
        L19:
            int r5 = r2 + r4
            LII丨i.IL1Iii[] r6 = new p046LIIi.IL1Iii[r5]
            r7 = r1
            r8 = r7
        L1f:
            int r9 = r1 + r7
            if (r9 < r5) goto L24
            return r6
        L24:
            r9 = 0
            if (r1 >= r4) goto L2a
            r10 = r3[r1]
            goto L2b
        L2a:
            r10 = r9
        L2b:
            if (r7 >= r2) goto L30
            r11 = r0[r7]
            goto L31
        L30:
            r11 = r9
        L31:
            if (r11 == 0) goto L47
            if (r10 == 0) goto L3f
            int r9 = r11.mo1982iILLL1()
            int r12 = r10.mo1982iILLL1()
            if (r9 >= r12) goto L43
        L3f:
            int r7 = r7 + 1
            r9 = r11
            goto L4a
        L43:
            int r1 = r1 + 1
            r9 = r10
            goto L4a
        L47:
            if (r10 == 0) goto L4a
            goto L43
        L4a:
            int r10 = r8 + 1
            r6[r8] = r9
            r8 = r10
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: L1IIlli.IL.ILil():LII丨i.IL1Iii[]");
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m1567lIiI(p046LIIi.IL1Iii iL1Iii, p18811.Lil lil, boolean z) {
        if (iL1Iii.ILil() == 536871362) {
            LlLI1(iL1Iii);
            return;
        }
        int i = this.f22095I1I;
        if (i == 0) {
            this.f22096IL1Iii = new p046LIIi.IL1Iii[5];
        } else {
            p046LIIi.IL1Iii[] iL1IiiArr = this.f22096IL1Iii;
            if (i == iL1IiiArr.length) {
                p046LIIi.IL1Iii[] iL1IiiArr2 = new p046LIIi.IL1Iii[i * 2];
                this.f22096IL1Iii = iL1IiiArr2;
                System.arraycopy(iL1IiiArr, 0, iL1IiiArr2, 0, i);
            }
        }
        p046LIIi.IL1Iii[] iL1IiiArr3 = this.f22096IL1Iii;
        int i2 = this.f22095I1I;
        this.f22095I1I = i2 + 1;
        iL1IiiArr3[i2] = iL1Iii;
        if (lil != null) {
            if (this.f1015lLi1LL == null) {
                this.f1015lLi1LL = new HashMap(5);
            }
            if (this.f1011iILLL1 == null) {
                this.f1011iILLL1 = new HashSet(5);
            }
            if (iL1Iii.Ilil() && !lil.mo14062lIiI()) {
                this.f1011iILLL1.add(iL1Iii);
            }
            this.f1015lLi1LL.put(iL1Iii, lil);
        }
        if (iL1Iii.Ilil()) {
            this.f1017lL++;
            if (z) {
                this.f22093I11L = true;
            }
            if ((iL1Iii.ILil() & 1073741824) != 0) {
                this.f22102iIi1 = true;
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public p046LIIi.IL1Iii[] m1570lLi1LL() {
        int i;
        p046LIIi.IL1Iii[] iL1IiiArrM1565L11I = m1565L11I();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.f22095I1I;
            if (i2 >= i) {
                break;
            }
            if (iL1IiiArrM1565L11I[i2].Ilil()) {
                i3++;
            }
            i2++;
        }
        if (i3 == i) {
            return iL1IiiArrM1565L11I;
        }
        p046LIIi.IL1Iii[] iL1IiiArr = new p046LIIi.IL1Iii[i3];
        int i4 = 0;
        for (int i5 = 0; i5 < this.f22095I1I; i5++) {
            if (iL1IiiArrM1565L11I[i5].Ilil()) {
                iL1IiiArr[i4] = iL1IiiArrM1565L11I[i5];
                i4++;
            }
        }
        return iL1IiiArr;
    }

    public IL(lIlii lilii, int i, int i2, int i3) {
        this.f1014llL1ii = lilii.getFileName();
        this.f22099Ilil = lilii;
        this.f1006ILl = i;
        this.f22100Lil = i2;
        this.f1008IiL = i3;
    }
}
