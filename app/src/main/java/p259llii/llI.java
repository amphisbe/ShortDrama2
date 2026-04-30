package p259llii;

import java.util.ArrayList;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3734lIII;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLLL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.lLi1LL;
import p046LIIi.ILil;
import p185lil.IIi;
import p185lil.ILI;
import p185lil.LII;
import p185lil.iILLL1;
import p234LI.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class llI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f33913I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f33914IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public LlLI1 f33915ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public char f20252IL;

    public final void IL1Iii(String str, int i, int i2, int i3, ArrayList arrayList) {
        if (i3 != 1) {
            arrayList.add(m16897Ll1(str, i, i2 - 1, i3));
            return;
        }
        char[] cArr = new char[i2 - i];
        str.getChars(i, i2, cArr, 0);
        arrayList.add(cArr);
    }

    public IIi ILil(String[] strArr, int i, int i2, boolean z, int i3) {
        int length = strArr.length;
        long[] jArr = new long[length];
        long j = (((long) i) << 32) + ((long) i2);
        char[][] cArr = new char[length][];
        for (int i4 = 0; i4 < length; i4++) {
            cArr[i4] = strArr[i4].toCharArray();
            jArr[i4] = j;
        }
        return new IIi(cArr, jArr, z, i3);
    }

    public TypeReference Ilil(char[] cArr, int i, int i2) {
        int length = cArr.length;
        this.f33914IL1Iii = 0;
        return m16896IiL(cArr, length, i, i2, false);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public TypeReference m16900lLi1LL(char[] cArr, int i, int i2, boolean z) {
        int length = cArr.length;
        this.f33914IL1Iii = 0;
        return m16896IiL(cArr, length, i, i2, true);
    }

    public iILLl I1I(char[] cArr, char[][] cArr2, int i, int i2) {
        int length;
        iILLl iilll = new iILLl();
        iilll.f17851i1i = cArr;
        iilll.f32219ilIlIiI = i;
        iilll.f32218ILiL = i2;
        if (cArr2 != null && (length = cArr2.length) > 0) {
            iilll.f17850Ill = Ilil(cArr2[0], i, i2);
            if (length > 1) {
                iilll.f32356l11IL = new TypeReference[length - 1];
                for (int i3 = 1; i3 < length; i3++) {
                    TypeReference typeReferenceIlil = Ilil(cArr2[i3], i, i2);
                    typeReferenceIlil.f18149lILiL |= 16;
                    iilll.f32356l11IL[i3 - 1] = typeReferenceIlil;
                }
            }
        }
        return iilll;
    }

    public final TypeReference[] ILL(char[] cArr, int i, int i2, int i3, boolean z) {
        ArrayList arrayList = new ArrayList(1);
        int i4 = 0;
        while (this.f33914IL1Iii < i) {
            TypeReference typeReferenceM16896IiL = m16896IiL(cArr, i, i2, i3, z);
            boolean z2 = z;
            int i5 = i3;
            int i6 = i2;
            int i7 = i;
            char[] cArr2 = cArr;
            i4++;
            arrayList.add(typeReferenceM16896IiL);
            int i8 = this.f33914IL1Iii;
            if (i8 >= i7 || cArr2[i8] == '>') {
                break;
            }
            this.f33914IL1Iii = i8 + 1;
            cArr = cArr2;
            i = i7;
            i2 = i6;
            i3 = i5;
            z = z2;
        }
        TypeReference[] typeReferenceArr = new TypeReference[i4];
        arrayList.toArray(typeReferenceArr);
        return typeReferenceArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0101, code lost:
    
        return m16898L11I(r17, r18, r19, r20, r8, r10, r2, r11, r9);
     */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference m16896IiL(char[] r17, int r18, int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p259llii.llI.m16896IiL(char[], int, int, int, boolean):org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference");
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final char[][] m16897Ll1(String str, int i, int i2, int i3) {
        char[][] cArr = new char[i3][];
        int i4 = i;
        int i5 = 0;
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt == this.f20252IL || cCharAt == '.') {
                char[] cArr2 = new char[i - i4];
                cArr[i5] = cArr2;
                str.getChars(i4, i, cArr2, 0);
                i4 = i + 1;
                i = i4;
                i5++;
            } else {
                i++;
            }
        }
        int i6 = i + 1;
        char[] cArr3 = new char[(i - i4) + 1];
        cArr[i5] = cArr3;
        str.getChars(i4, i6, cArr3, 0);
        return cArr;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final TypeReference m16898L11I(char[] cArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, ArrayList arrayList) {
        char[] cArr2 = cArr;
        int i8 = i7 < 0 ? this.f33914IL1Iii - 1 : i7;
        int i9 = 0;
        if (arrayList == null) {
            if (i4 != 1) {
                long[] jArr = new long[i4];
                long j = (((long) i2) << 32) + ((long) i3);
                while (i9 < i4) {
                    jArr[i9] = j;
                    i9++;
                }
                char[][] cArrM1950LIl = ILil.m1950LIl(FilenameUtils.EXTENSION_SEPARATOR, cArr2, i6, i8 + 1);
                return i5 == 0 ? new LII(cArrM1950LIl, jArr) : new iILLL1(cArrM1950LIl, i5, jArr);
            }
            if (i5 != 0) {
                int i10 = (i8 - i6) + 1;
                char[] cArr3 = new char[i10];
                System.arraycopy(cArr2, i6, cArr3, 0, i10);
                return new lLi1LL(cArr3, i5, (((long) i2) << 32) + ((long) i3));
            }
            if (i6 != 0 || i8 >= 0) {
                int i11 = (i8 - i6) + 1;
                char[] cArr4 = new char[i11];
                System.arraycopy(cArr2, i6, cArr4, 0, i11);
                cArr2 = cArr4;
            }
            return new ILI(cArr2, (((long) i2) << 32) + ((long) i3));
        }
        if (i6 > 0 && i6 < i) {
            arrayList.add(ILil.m1950LIl(FilenameUtils.EXTENSION_SEPARATOR, cArr2, i6, i8 + 1));
        }
        int size = arrayList.size();
        if (size == 2) {
            char[][] cArr5 = (char[][]) arrayList.get(0);
            if (cArr5.length == 1) {
                return new C3734lIII(cArr5[0], (TypeReference[]) arrayList.get(1), i5, (((long) i2) << 32) + ((long) i3));
            }
        }
        int length = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = arrayList.get(i12);
            if (obj instanceof char[][]) {
                length += ((char[][]) obj).length;
            }
        }
        char[][] cArr6 = new char[length][];
        TypeReference[][] typeReferenceArr = new TypeReference[length][];
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            Object obj2 = arrayList.get(i14);
            if (obj2 instanceof char[][]) {
                char[][] cArr7 = (char[][]) obj2;
                int length2 = cArr7.length;
                System.arraycopy(cArr7, 0, cArr6, i13, length2);
                i13 += length2;
            } else {
                typeReferenceArr[i13 - 1] = (TypeReference[]) obj2;
            }
        }
        long[] jArr2 = new long[length];
        long j2 = (((long) i2) << 32) + ((long) i3);
        while (i9 < length) {
            jArr2[i9] = j2;
            i9++;
        }
        return new LlLLL(cArr6, typeReferenceArr, i5, jArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x022a, code lost:
    
        r3 = r17.f33914IL1Iii;
        r11 = r3 - 1;
        r17.f33914IL1Iii = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0233, code lost:
    
        if (r5 != null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0235, code lost:
    
        if (r10 != 1) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0237, code lost:
    
        if (r13 != 0) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0239, code lost:
    
        r4 = new char[(r3 - r2) + 1];
        r1.getChars(r2, r3 + 1, r4, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x024c, code lost:
    
        return new p185lil.ILI(r4, (((long) r20) << r16) + ((long) r21));
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x024d, code lost:
    
        r4 = new char[(r3 - r2) + 1];
        r1.getChars(r2, r3 + 1, r4, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0260, code lost:
    
        return new org.greenrobot.eclipse.jdt.internal.compiler.ast.lLi1LL(r4, r13, (((long) r20) << r16) + ((long) r21));
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0261, code lost:
    
        r11 = new long[r10];
        r14 = (((long) r20) << r16) + ((long) r21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0269, code lost:
    
        if (r9 < r10) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x026b, code lost:
    
        r1 = m16897Ll1(r1, r2, r3, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x026f, code lost:
    
        if (r13 != 0) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0276, code lost:
    
        return new p185lil.LII(r1, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x027c, code lost:
    
        return new p185lil.iILLL1(r1, r13, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x027d, code lost:
    
        r11[r9] = r14;
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0282, code lost:
    
        if (r4 == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0284, code lost:
    
        IL1Iii(r1, r2, r3 + 1, r10, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0289, code lost:
    
        r1 = r5.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x028d, code lost:
    
        if (r1 != 2) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x028f, code lost:
    
        r2 = r5.get(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0295, code lost:
    
        if ((r2 instanceof char[]) == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02ac, code lost:
    
        return new org.greenrobot.eclipse.jdt.internal.compiler.ast.C3734lIII((char[]) r2, (org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference[]) r5.get(1), r13, (((long) r20) << r16) + ((long) r21));
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02ad, code lost:
    
        r2 = 0;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02af, code lost:
    
        if (r2 < r1) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02b1, code lost:
    
        r4 = new char[r3][];
        r8 = new org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference[r3][];
        r2 = 0;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02b7, code lost:
    
        if (r2 < r1) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02b9, code lost:
    
        r11 = new long[r3];
        r14 = (((long) r20) << r16) + ((long) r21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02c1, code lost:
    
        if (r9 < r3) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02c8, code lost:
    
        return new org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLLL(r4, r8, r13, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02c9, code lost:
    
        r11[r9] = r14;
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02ce, code lost:
    
        r11 = r5.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02d4, code lost:
    
        if ((r11 instanceof char[][]) == false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02d6, code lost:
    
        r11 = (char[][]) r11;
        r12 = r11.length;
        java.lang.System.arraycopy(r11, 0, r4, r10, r12);
        r10 = r10 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02e0, code lost:
    
        if ((r11 instanceof char[]) == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02e2, code lost:
    
        r4[r10] = (char[]) r11;
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02ea, code lost:
    
        r8[r10 - 1] = (org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference[]) r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02f0, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02f3, code lost:
    
        r4 = r5.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02f9, code lost:
    
        if ((r4 instanceof char[][]) == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02fb, code lost:
    
        r3 = r3 + ((char[][]) r4).length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0302, code lost:
    
        if ((r4 instanceof char[]) == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0304, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0306, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x031c, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x018d, code lost:
    
        r3 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x030e  */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference m16899iILLL1(java.lang.String r18, int r19, int r20, int r21) {
        /*
            Method dump skipped, instruction units count: 816
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p259llii.llI.m16899iILLL1(java.lang.String, int, int, int):org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference");
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final TypeReference[] m16901il(String str, int i, int i2, int i3) {
        ArrayList arrayList = new ArrayList(1);
        int i4 = 0;
        while (this.f33914IL1Iii < i) {
            i4++;
            arrayList.add(m16899iILLL1(str, i, i2, i3));
            int i5 = this.f33914IL1Iii;
            if (i5 >= i || str.charAt(i5) == '>') {
                break;
            }
        }
        TypeReference[] typeReferenceArr = new TypeReference[i4];
        arrayList.toArray(typeReferenceArr);
        return typeReferenceArr;
    }

    public llI(LlLI1 llLI1, char c) {
        boolean z;
        this.f33915ILil = llLI1;
        if (llLI1.f33450I1I.f19101IiL >= 3211264) {
            z = true;
        } else {
            z = false;
        }
        this.f33913I1I = z;
        this.f20252IL = c;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public TypeReference m16895IL(String str, int i, int i2) {
        int length = str.length();
        this.f33914IL1Iii = 0;
        return m16899iILLL1(str, length, i, i2);
    }
}
