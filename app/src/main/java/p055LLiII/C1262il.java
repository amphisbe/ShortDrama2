package p055LLiII;

import iiiL.I11L;
import java.util.ArrayList;
import java.util.HashSet;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.core.LIll;
import org.greenrobot.eclipse.jdt.core.LL1IL;
import org.greenrobot.eclipse.jdt.core.Lil;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.llliI;
import org.greenrobot.eclipse.jdt.internal.compiler.env.I1I;
import org.greenrobot.eclipse.jdt.internal.core.C1;
import org.greenrobot.eclipse.jdt.internal.core.LlLI1;
import org.greenrobot.eclipse.jdt.internal.core.l;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;
import p165lil.InterfaceC1101;
import p165lil.LlIl;

/* JADX INFO: renamed from: LLi丨II.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C1262il extends IL1Iii {

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final I1I f1544Ll1 = new I1I(null, (byte) 0, null);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int[] f22742I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ArrayList f22743IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final boolean f22744ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public ArrayList f22745ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public String[] f22746Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String[] f1545IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f1546IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f1547L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public I1I[] f1548iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean[] f1549lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public InterfaceC1101[] f1550il;

    public C1262il(boolean z) {
        this(5, z);
    }

    public void Lil(int i) {
        this.f1546IiL = 0;
        this.f1547L11I = i;
        int i2 = (int) (i * 1.75f);
        if (i == i2) {
            i2++;
        }
        this.f22746Ilil = new String[i2];
        this.f1545IL = new String[i2];
        this.f22745ILil = new ArrayList();
        this.f22742I1I = new int[i2];
        this.f1549lLi1LL = new boolean[i2];
        this.f1548iILLL1 = null;
        this.f1550il = new InterfaceC1101[0];
    }

    public C1262il(int i, boolean z) {
        this.f22745ILil = new ArrayList();
        this.f22744ILL = z;
        Lil(i);
    }

    @Override // p274Il1.ILil
    public boolean IL1Iii(String str) {
        int iIndexOf = str.indexOf("|");
        return iIndexOf != -1 ? m2230ILl(str.substring(0, iIndexOf), str.substring(iIndexOf + 1)) >= 0 : m2236lIiI(str) >= 0;
    }

    @Override // p274Il1.ILil
    public InterfaceC1101[] ILil() {
        return this.f1550il;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final int m2230ILl(String str, String str2) {
        int length = this.f1545IL.length;
        int iHashCode = (str.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            String str3 = this.f1545IL[iHashCode];
            if (str3 == null) {
                return -1;
            }
            if (str3.equals(str) && m2234L11I(this.f22746Ilil[iHashCode], str2, iHashCode)) {
                return iHashCode;
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m2232IiL(InterfaceC1101 interfaceC1101) {
        int length = this.f1550il.length;
        for (int i = 0; i < length; i++) {
            if (this.f1550il[i].equals(interfaceC1101)) {
                return;
            }
        }
        InterfaceC1101[] interfaceC1101Arr = this.f1550il;
        InterfaceC1101[] interfaceC1101Arr2 = new InterfaceC1101[length + 1];
        this.f1550il = interfaceC1101Arr2;
        System.arraycopy(interfaceC1101Arr, 0, interfaceC1101Arr2, 0, length);
        this.f1550il[length] = interfaceC1101;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final int m2236lIiI(String str) {
        int length = this.f22746Ilil.length;
        for (int i = 0; i < length; i++) {
            String str2 = this.f22746Ilil[i];
            if (str2 != null) {
                String str3 = this.f1545IL[i];
                if (str2.length() != 0) {
                    str3 = String.valueOf(str3) + IOUtils.DIR_SEPARATOR_UNIX + str2;
                }
                if (m2234L11I(str3, str, i)) {
                    return i;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m2237llL1ii() {
        C1262il c1262il = new C1262il(this.f1546IiL * 2, this.f22744ILL);
        c1262il.f22745ILil.ensureCapacity(this.f22745ILil.size());
        int length = this.f22746Ilil.length;
        for (int i = 0; i < length; i++) {
            String str = this.f22746Ilil[i];
            if (str != null) {
                int i2 = this.f22742I1I[i];
                String str2 = i2 == -1 ? null : (String) this.f22745ILil.get(i2);
                String str3 = this.f1545IL[i];
                boolean z = this.f1549lLi1LL[i];
                I1I[] i1iArr = this.f1548iILLL1;
                c1262il.m2231IL(str2, str, str3, z, i1iArr != null ? i1iArr[i] : null);
            }
        }
        this.f22746Ilil = c1262il.f22746Ilil;
        this.f1545IL = c1262il.f1545IL;
        this.f22745ILil = c1262il.f22745ILil;
        this.f22742I1I = c1262il.f22742I1I;
        this.f1549lLi1LL = c1262il.f1549lLi1LL;
        this.f1548iILLL1 = c1262il.f1548iILLL1;
        this.f1547L11I = c1262il.f1547L11I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2238lLi1LL(lIlii lilii, int i, HashSet hashSet) {
        m2235iILLL1(lilii, null, i, hashSet, new HashSet(2), null);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("JavaSearchScope on ");
        int i = 0;
        if (this.f22743IL1Iii != null) {
            stringBuffer.append("[");
            int size = this.f22743IL1Iii.size();
            while (i < size) {
                LlLI1 llLI1 = (LlLI1) this.f22743IL1Iii.get(i);
                stringBuffer.append("\n\t");
                stringBuffer.append(llLI1.m15093LLil());
                i++;
            }
            stringBuffer.append("\n]");
        } else if (this.f1546IiL == 0) {
            stringBuffer.append("[empty scope]");
        } else {
            stringBuffer.append("[");
            String[] strArr = new String[this.f22746Ilil.length];
            int i2 = 0;
            int i3 = 0;
            while (true) {
                String[] strArr2 = this.f22746Ilil;
                if (i2 >= strArr2.length) {
                    String[] strArr3 = new String[i3];
                    System.arraycopy(strArr, 0, strArr3, 0, i3);
                    p172ll1lLI.LlLI1.m13660(strArr3);
                    while (i < i3) {
                        stringBuffer.append("\n\t");
                        stringBuffer.append(strArr3[i]);
                        i++;
                    }
                    stringBuffer.append("\n]");
                } else {
                    String str = strArr2[i2];
                    if (str != null) {
                        if (I11L.m10326il(new LlIl(this.f1545IL[i2]))) {
                            iiiL.LlIl.l1L(new LlIl(this.f1545IL[i2]));
                            throw null;
                        }
                        String str2 = this.f1545IL[i2];
                        if (str.length() > 0) {
                            strArr[i3] = String.valueOf(str2) + IOUtils.DIR_SEPARATOR_UNIX + str;
                            i3++;
                        } else {
                            strArr[i3] = str2;
                            i3++;
                        }
                    }
                    i2++;
                }
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m2239il(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        ArrayList arrayList = this.f22743IL1Iii;
        if (arrayList == null) {
            LIll lIll = (LIll) i11l.llliI(3);
            if (lIll == null || !lIll.mo14462iILilI()) {
                return m2236lIiI(m2233Ll1(i11l, false).toString()) >= 0;
            }
            InterfaceC1101 path = lIll.getPath();
            return m2230ILl(path.mo13222Ll1() == null ? path.toString() : path.mo13234LLlI1(), m2233Ll1(i11l, true).toString()) >= 0;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            org.greenrobot.eclipse.jdt.core.I11L i11l2 = (org.greenrobot.eclipse.jdt.core.I11L) this.f22743IL1Iii.get(i);
            for (org.greenrobot.eclipse.jdt.core.I11L parent = i11l; parent != null; parent = parent.getParent()) {
                if (parent.equals(i11l2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p055LLiII.ILil
    public void I1I(llliI lllii, int i) {
        int kind = lllii.getKind();
        int i2 = 0;
        if (kind != 2) {
            if (kind == 4) {
                llliI[] llliiArrIL1Iii = lllii.IL1Iii();
                int length = llliiArrIL1Iii.length;
                while (i2 < length) {
                    I1I(llliiArrIL1Iii[i2], i);
                    i2++;
                }
                return;
            }
            return;
        }
        org.greenrobot.eclipse.jdt.core.I11L element = lllii.getElement();
        if (m2239il(element)) {
            ArrayList arrayList = this.f22743IL1Iii;
            if (arrayList != null) {
                arrayList.remove(element);
            }
            int iMo103301iIl = element.mo103301iIl();
            if (iMo103301iIl != 2) {
                if (iMo103301iIl == 3) {
                    String string = ((LIll) element).getPath().toString();
                    while (i2 < this.f1546IiL) {
                        if (this.f22746Ilil[i2].equals(string)) {
                            this.f22746Ilil[i2] = null;
                            m2237llL1ii();
                            return;
                        }
                        i2++;
                    }
                    return;
                }
                return;
            }
            ((LlLLL) element).L1iI1();
            throw null;
        }
    }

    public I1I ILL(String str, String str2) {
        int iM2230ILl = m2230ILl(str2, str);
        if (iM2230ILl == -1) {
            return f1544Ll1;
        }
        I1I[] i1iArr = this.f1548iILLL1;
        if (i1iArr == null) {
            return null;
        }
        return i1iArr[iM2230ILl];
    }

    public void Ilil(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        C1 c1;
        InterfaceC1101 path;
        String strMo13234LLlI1;
        String strMo13234LLlI12;
        InterfaceC1101 interfaceC1101Mo15088IiL;
        String string;
        String strMo13234LLlI13;
        int iMo103301iIl = i11l.mo103301iIl();
        if (iMo103301iIl != 1) {
            if (iMo103301iIl != 2) {
                if (iMo103301iIl != 3) {
                    if (iMo103301iIl != 4) {
                        if (i11l instanceof LL1IL) {
                            if (this.f22743IL1Iii == null) {
                                this.f22743IL1Iii = new ArrayList();
                            }
                            this.f22743IL1Iii.add(i11l);
                        }
                        c1 = (C1) i11l.llliI(3);
                        String string2 = c1.mo14419i11LL().getPath().toString();
                        if (c1.getKind() == 1) {
                            interfaceC1101Mo15088IiL = c1.getParent().getPath();
                            string = p172ll1lLI.LlLI1.m13637LIll(m2233Ll1(i11l, false), 1);
                        } else {
                            interfaceC1101Mo15088IiL = c1.mo15088IiL();
                            string = m2233Ll1(i11l, true).toString();
                        }
                        if (interfaceC1101Mo15088IiL.mo13222Ll1() == null) {
                            strMo13234LLlI13 = interfaceC1101Mo15088IiL.toString();
                        } else {
                            strMo13234LLlI13 = interfaceC1101Mo15088IiL.mo13234LLlI1();
                        }
                        m2231IL(string2, string, strMo13234LLlI13, false, null);
                    } else {
                        c1 = (C1) i11l.getParent();
                        String string3 = c1.mo14419i11LL().getPath().toString();
                        if (c1.mo14462iILilI()) {
                            String strM13633IL = p172ll1lLI.LlLI1.m13633IL(((l) i11l).f32770iIilII1, IOUtils.DIR_SEPARATOR_UNIX);
                            InterfaceC1101 path2 = c1.getPath();
                            if (path2.mo13222Ll1() == null) {
                                strMo13234LLlI12 = path2.toString();
                            } else {
                                strMo13234LLlI12 = path2.mo13234LLlI1();
                            }
                            m2231IL(string3, strM13633IL, strMo13234LLlI12, true, null);
                        } else {
                            ((LlLI1) i11l).lI11lLL();
                        }
                    }
                } else {
                    c1 = (C1) i11l;
                    InterfaceC1101 interfaceC1101Mo15088IiL2 = c1.mo15088IiL();
                    if (c1.getKind() == 1) {
                        interfaceC1101Mo15088IiL2 = c1.getParent().getPath();
                    }
                    if (interfaceC1101Mo15088IiL2.mo13222Ll1() == null) {
                        strMo13234LLlI1 = interfaceC1101Mo15088IiL2.toString();
                    } else {
                        strMo13234LLlI1 = interfaceC1101Mo15088IiL2.mo13234LLlI1();
                    }
                    String str = strMo13234LLlI1;
                    c1.lI11lLL();
                    m2231IL(c1.mo14419i11LL().getPath().toString(), "", str, false, null);
                }
            } else {
                m2235iILLL1((lIlii) i11l, null, 7, new HashSet(2), new HashSet(2), null);
                c1 = null;
            }
        } else {
            c1 = null;
        }
        if (c1 != null) {
            if (c1.getKind() == 1) {
                path = c1.getParent().getPath();
            } else {
                path = c1.getPath();
            }
            m2232IiL(path);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = r4.f22745ILil.indexOf(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (r0 != (-1)) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        r4.f22745ILil.add(r5);
        r0 = r4.f22745ILil.indexOf(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        r4.f22742I1I[r1] = r0;
        r5 = r4.f22746Ilil;
        r5[r1] = r6;
        r4.f1545IL[r1] = r7;
        r4.f1549lLi1LL[r1] = r8;
        r6 = r4.f1548iILLL1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (r6 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        r6[r1] = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (r9 == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        r5 = new org.greenrobot.eclipse.jdt.internal.compiler.env.I1I[r5.length];
        r4.f1548iILLL1 = r5;
        r5[r1] = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        r5 = r4.f1546IiL + 1;
        r4.f1546IiL = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
    
        if (r5 <= r4.f1547L11I) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        m2237llL1ii();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2231IL(java.lang.String r5, java.lang.String r6, java.lang.String r7, boolean r8, org.greenrobot.eclipse.jdt.internal.compiler.env.I1I r9) {
        /*
            r4 = this;
            java.lang.String r7 = r4.LlLI1(r7)
            java.lang.String r6 = r4.LlLI1(r6)
            java.lang.String[] r0 = r4.f1545IL
            int r0 = r0.length
            int r1 = r7.hashCode()
            r2 = 2147483647(0x7fffffff, float:NaN)
            r1 = r1 & r2
            int r1 = r1 % r0
        L14:
            java.lang.String[] r2 = r4.f22746Ilil
            r2 = r2[r1]
            if (r2 == 0) goto L34
            java.lang.String[] r3 = r4.f1545IL
            r3 = r3[r1]
            if (r3 != 0) goto L21
            goto L34
        L21:
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L2e
            boolean r2 = r3.equals(r7)
            if (r2 == 0) goto L2e
            goto L75
        L2e:
            int r1 = r1 + 1
            if (r1 != r0) goto L14
            r1 = 0
            goto L14
        L34:
            java.util.ArrayList r0 = r4.f22745ILil
            int r0 = r0.indexOf(r5)
            r2 = -1
            if (r0 != r2) goto L48
            java.util.ArrayList r0 = r4.f22745ILil
            r0.add(r5)
            java.util.ArrayList r0 = r4.f22745ILil
            int r0 = r0.indexOf(r5)
        L48:
            int[] r5 = r4.f22742I1I
            r5[r1] = r0
            java.lang.String[] r5 = r4.f22746Ilil
            r5[r1] = r6
            java.lang.String[] r6 = r4.f1545IL
            r6[r1] = r7
            boolean[] r6 = r4.f1549lLi1LL
            r6[r1] = r8
            org.greenrobot.eclipse.jdt.internal.compiler.env.I1I[] r6 = r4.f1548iILLL1
            if (r6 == 0) goto L5f
            r6[r1] = r9
            goto L68
        L5f:
            if (r9 == 0) goto L68
            int r5 = r5.length
            org.greenrobot.eclipse.jdt.internal.compiler.env.I1I[] r5 = new org.greenrobot.eclipse.jdt.internal.compiler.env.I1I[r5]
            r4.f1548iILLL1 = r5
            r5[r1] = r9
        L68:
            int r5 = r4.f1546IiL
            int r5 = r5 + 1
            r4.f1546IiL = r5
            int r6 = r4.f1547L11I
            if (r5 <= r6) goto L75
            r4.m2237llL1ii()
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p055LLiII.C1262il.m2231IL(java.lang.String, java.lang.String, java.lang.String, boolean, org.greenrobot.eclipse.jdt.internal.compiler.env.I1I):void");
    }

    public final String LlLI1(String str) {
        int length = str.length() - 1;
        int i = length;
        while (i >= 0 && str.charAt(i) == '/') {
            i--;
        }
        if (i != length) {
            return str.substring(0, i + 1);
        }
        return str;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final InterfaceC1101 m2233Ll1(org.greenrobot.eclipse.jdt.core.I11L i11l, boolean z) {
        switch (i11l.mo103301iIl()) {
            case 1:
                return LlIl.f17207lliiI1;
            case 2:
                return i11l.getPath();
            case 3:
                if (z) {
                    return LlIl.f17207lliiI1;
                }
                return i11l.getPath();
            case 4:
                return m2233Ll1(i11l.getParent(), z).llI(new LlIl(p172ll1lLI.LlLI1.m13633IL(((l) i11l).f32770iIilII1, IOUtils.DIR_SEPARATOR_UNIX)));
            case 5:
            case 6:
                return m2233Ll1(i11l.getParent(), z).llI(new LlIl(i11l.IL1Iii()));
            default:
                return m2233Ll1(i11l.getParent(), z);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean m2234L11I(String str, String str2, int i) {
        String strLlLI1 = LlLI1(str2);
        int length = strLlLI1.length();
        int length2 = str.length();
        if (length < length2) {
            return false;
        }
        if (length2 == 0) {
            return true;
        }
        if (length == length2) {
            return strLlLI1.equals(str);
        }
        if (!this.f1549lLi1LL[i]) {
            if (!strLlLI1.startsWith(str) || strLlLI1.charAt(length2) != '/') {
                return false;
            }
            return true;
        }
        if (!strLlLI1.startsWith(str) || (str.length() != strLlLI1.lastIndexOf(47) && str.length() != strLlLI1.length())) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2235iILLL1(lIlii lilii, InterfaceC1101 interfaceC1101, int i, HashSet hashSet, HashSet hashSet2, Lil lil) {
        lilii.L1iI1();
        throw null;
    }
}
