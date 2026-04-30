package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.C1187il;
import Il1iLLi.IIiI;
import Il1iLLi.LIiiILi;
import Il1iLLi.LlLLL;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import p178lLIL.IiL;
import p178lLIL.lLi1LL;
import p185lil.C3706ILl;
import p185lil.L1li1;
import p185lil.llL1ii;
import p18811.IL;
import p18811.iILLL1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class C1118 extends ILL {

    /* JADX INFO: renamed from: iLl, reason: collision with root package name */
    public static final char[] f32359iLl = " switchDispatchString".toCharArray();

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public ILL f18303I1l;

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public String[] f18304ILi;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public p178lLIL.I1I f18305Ill;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public C1187il f32361LIL;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public int f32364Ll11LL11;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public int f18306i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public L111[] f18307iI1II;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public llL1ii f32365l11IL;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public int[] f32366l1LIiIl;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public int[] f18309lIliI;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public llL1ii[] f18310I1IlL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public int f18311ILlLl;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public LIiiILi f18312II;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public int f18313Lii;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public boolean f18308lilIL = false;

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public int f32362LLl = -1;

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public int f32363Ll = -1;

    /* JADX INFO: renamed from: 丨i1iIiI, reason: contains not printable characters */
    public llL1ii[] f18314i1iIiI = null;

    /* JADX INFO: renamed from: lili, reason: collision with root package name */
    public int f32367lili = 0;

    /* JADX INFO: renamed from: Il1, reason: collision with root package name */
    public IIiI f32360Il1 = null;

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.丨丨$IL1Iii */
    public class IL1Iii implements Comparable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public p178lLIL.I1I f18315L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f18317ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public String f18318;

        public IL1Iii(int i, String str, p178lLIL.I1I i1i) {
            this.f18317ill = i;
            this.f18318 = str;
            this.f18315L11 = i1i;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            int i = this.f18317ill;
            int i2 = ((IL1Iii) obj).f18317ill;
            if (i == i2) {
                return 0;
            }
            return i > i2 ? 1 : -1;
        }

        public String toString() {
            return "StringSwitchCase :\ncase " + this.f18317ill + ":(" + this.f18318 + ")\n";
        }
    }

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public int mo14675LilI(L111 l111, C1187il c1187il) {
        if (this.f18308lilIL) {
            if (((l111 instanceof ILL) && ((ILL) l111).mo14528iLI()) || (l111 instanceof L1li1)) {
                return 3;
            }
            if (l111 instanceof C3706ILl) {
                C3706ILl c3706ILl = (C3706ILl) l111;
                if (c3706ILl.ill1LI1l()) {
                    return 3;
                }
                int i = c3706ILl.f32218ILiL;
                p185lil.LlLI1 llLI1 = new p185lil.LlLI1(null, i - 1, i);
                L111[] l111Arr = c3706ILl.f31998I1LI11;
                int length = l111Arr == null ? 0 : l111Arr.length;
                if (length == 0) {
                    c3706ILl.f31998I1LI11 = new L111[]{llLI1};
                    c3706ILl.f31999LIIiL = this.f32361LIL;
                } else {
                    L111[] l111Arr2 = new L111[1 + length];
                    System.arraycopy(l111Arr, 0, l111Arr2, 0, length);
                    l111Arr2[length] = llLI1;
                    c3706ILl.f31998I1LI11 = l111Arr2;
                }
                return 3;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public void mo14677iiLL(C1187il c1187il) {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: i丨LI */
    public boolean mo14528iLI() {
        return false;
    }

    public boolean l11() {
        return true;
    }

    public final void IlILI(llL1ii lll1ii, llL1ii lll1ii2, int i) {
        if (this.f18314i1iIiI != null) {
            for (int i2 = 2; i2 < this.f32367lili; i2++) {
                if (this.f18314i1iIiI[i2] == lll1ii) {
                    return;
                }
            }
            this.f32361LIL.mo559IlL1ll1().IlILI(lll1ii);
            llL1ii[] lll1iiArr = this.f18314i1iIiI;
            int i3 = this.f32367lili;
            this.f32367lili = i3 + 1;
            lll1iiArr[i3] = lll1ii;
            return;
        }
        this.f32361LIL.mo559IlL1ll1().IlILI(lll1ii2);
        if (lll1ii != lll1ii2) {
            this.f32361LIL.mo559IlL1ll1().IlILI(lll1ii);
        }
        llL1ii[] lll1iiArr2 = new llL1ii[i];
        this.f18314i1iIiI = lll1iiArr2;
        int i4 = this.f32367lili;
        int i5 = i4 + 1;
        this.f32367lili = i5;
        lll1iiArr2[i4] = lll1ii2;
        if (lll1ii != lll1ii2) {
            this.f32367lili = i4 + 2;
            lll1iiArr2[i5] = lll1ii;
        }
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public final void m14674IlLLl() {
        int i = this.f32364Ll11LL11;
        if (i == 0) {
            llL1ii lll1ii = this.f32365l11IL;
            this.f18308lilIL = lll1ii != null ? lll1ii.f32105ii1IlLLL : this.f18308lilIL;
            return;
        }
        boolean z = this.f18310I1IlL[0].f32105ii1IlLLL;
        this.f18308lilIL = z;
        for (int i2 = 1; i2 < i; i2++) {
            if (this.f18310I1IlL[i2].f32105ii1IlLLL != z) {
                this.f32361LIL.mo559IlL1ll1().m16082lIil1IL(this.f18310I1IlL[i2]);
                return;
            }
        }
        llL1ii lll1ii2 = this.f32365l11IL;
        if (lll1ii2 == null || lll1ii2.f32105ii1IlLLL == z) {
            return;
        }
        this.f32361LIL.mo559IlL1ll1().m16082lIil1IL(this.f32365l11IL);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x010a A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:3:0x0007, B:5:0x0018, B:7:0x001c, B:9:0x0022, B:15:0x0031, B:17:0x0053, B:21:0x005e, B:23:0x0067, B:24:0x006c, B:26:0x0076, B:28:0x007c, B:30:0x0084, B:32:0x008a, B:33:0x0095, B:56:0x0101, B:58:0x010a, B:61:0x0115, B:62:0x0118, B:35:0x00a1, B:37:0x00a5, B:39:0x00ab, B:41:0x00b1, B:42:0x00bc, B:43:0x00c5, B:45:0x00c9, B:47:0x00d7, B:49:0x00db, B:51:0x00e2, B:53:0x00f2, B:55:0x00fd, B:63:0x011e, B:65:0x0128, B:66:0x0136, B:68:0x013a, B:70:0x0140, B:75:0x015a, B:14:0x002c), top: B:84:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0118 A[SYNTHETIC] */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lLL.iIl1il mo14023I(Il1iLLi.C1187il r19, lLL.i11LL r20, lLL.iIl1il r21) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.C1118.mo14023I(Il1iLLi.丨il, lLL.丨i1丨1丨LL, lLL.iIl1il丨):lLL.iIl1il丨");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7, types: [org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        lLi1LL[] lli1llArr;
        ?? r6;
        int i;
        int i2;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        int i3;
        llL1ii lll1ii;
        if (this.f18303I1l.f32223LlIILI.f18423lilIL == 11) {
            m14676iL11ll(c1187il, iiL);
            return;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = null;
        try {
            if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
                C1187il c1187il2 = this.f32361LIL;
                if (c1187il2 != null) {
                    c1187il2.f487ILl = null;
                    return;
                }
                return;
            }
            int i4 = iiL.f31764I11L;
            this.f18305Ill.m13697iILLL1(iiL);
            int[] iArr = this.f32366l1LIiIl;
            int i5 = 0;
            int length = iArr == null ? 0 : iArr.length;
            if (c1187il.m872IiL().f19115iILLL1 >= 3670016) {
                int i6 = this.f32364Ll11LL11;
                int i7 = 0;
                for (int i8 = 0; i8 < i6; i8++) {
                    llL1ii lll1ii2 = this.f18310I1IlL[i8];
                    int length2 = lll1ii2.f32103LIIiL.length;
                    i7 += length2;
                    lll1ii2.f32104LlIILI = new p178lLIL.I1I[length2];
                }
                lLi1LL[] lli1llArr2 = new lLi1LL[i7];
                int i9 = this.f32364Ll11LL11;
                int i10 = 0;
                for (int i11 = 0; i11 < i9; i11++) {
                    llL1ii lll1ii3 = this.f18310I1IlL[i11];
                    int length3 = lll1ii3.f32103LIIiL.length;
                    int i12 = 0;
                    while (i12 < length3) {
                        p178lLIL.I1I[] i1iArr = lll1ii3.f32104LlIILI;
                        lLi1LL lli1ll = new lLi1LL(iiL);
                        lli1llArr2[i10] = lli1ll;
                        i1iArr[i12] = lli1ll;
                        int i13 = i10 + 1;
                        lli1llArr2[i10].f17530lLi1LL |= 2;
                        i12++;
                        i10 = i13;
                    }
                }
                lli1llArr = lli1llArr2;
            } else {
                int i14 = this.f32364Ll11LL11;
                lLi1LL[] lli1llArr3 = new lLi1LL[i14];
                int i15 = 0;
                while (i15 < i14) {
                    int i16 = i4;
                    int i17 = length;
                    llL1ii lll1ii4 = this.f18310I1IlL[i15];
                    lLi1LL lli1ll2 = new lLi1LL(iiL);
                    lli1llArr3[i15] = lli1ll2;
                    lll1ii4.f32106liliiL1 = lli1ll2;
                    lli1ll2.f17530lLi1LL |= 2;
                    i15++;
                    i4 = i16;
                    length = i17;
                    lil2 = null;
                    i5 = 0;
                }
                lli1llArr = lli1llArr3;
            }
            lLi1LL lli1ll3 = new lLi1LL(iiL);
            int i18 = this.f32364Ll11LL11 != 0 ? 1 : i5;
            if (i18 != 0) {
                lli1ll3.f17530lLi1LL |= 2;
            }
            llL1ii lll1ii5 = this.f32365l11IL;
            if (lll1ii5 != null) {
                lll1ii5.f32106liliiL1 = lli1ll3;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = this.f18303I1l.f32223LlIILI;
            if (lil3.mo14778i1I1I1l()) {
                iiL.m13722I1ii((byte) -72, this.f18312II, lil2);
                this.f18303I1l.mo14025ILI(c1187il, iiL, true);
                iiL.m13774iLiliI(lil3.mo549IIi());
                iiL.m13880IiL();
                if (i18 == 0) {
                    iiL.m13862l();
                }
                r6 = i18;
            } else {
                ?? r5 = this.f18303I1l;
                ?? r62 = (r5.f32221I1LI11 == iILLL1.f32995IL1Iii || i18 != 0) ? 1 : i5;
                r5.mo14025ILI(c1187il, iiL, r62);
                r6 = r62;
            }
            if (i18 != 0) {
                int[] iArr2 = new int[length];
                int i19 = i5;
                while (i19 < length) {
                    iArr2[i19] = i19;
                    i19++;
                    i4 = i4;
                    lil3 = lil3;
                    length = length;
                    i5 = 0;
                }
                int[] iArr3 = new int[length];
                System.arraycopy(this.f32366l1LIiIl, i5, iArr3, i5, length);
                int i20 = length - 1;
                IiL.m13700ll1111i(iArr3, i5, i20, iArr2);
                int i21 = iArr3[i20];
                int i22 = iArr3[i5];
                i = i4;
                lil = lil3;
                i2 = length;
                if (((long) (((double) length) * 2.5d)) <= ((long) i21) - ((long) i22)) {
                    iiL.l11IL(lli1ll3, this.f32366l1LIiIl, iArr2, lli1llArr);
                } else if (i21 <= 2147418112 || c1187il.m872IiL().f19115iILLL1 >= 3145728) {
                    iiL.m13740LL111l(lli1ll3, i22, i21, this.f32366l1LIiIl, iArr2, this.f18309lIliI, lli1llArr);
                } else {
                    iiL.l11IL(lli1ll3, this.f32366l1LIiIl, iArr2, lli1llArr);
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f18303I1l.f32218ILiL);
            } else {
                i = i4;
                i2 = length;
                lil = lil3;
                if (r6 != 0) {
                    iiL.m13862l();
                }
            }
            L111[] l111Arr = this.f18307iI1II;
            if (l111Arr != null) {
                int length4 = l111Arr.length;
                int i23 = 0;
                int i24 = 0;
                while (i23 < length4) {
                    L111 l111 = this.f18307iI1II[i23];
                    int i25 = i2;
                    if (i24 >= i25 || l111 != (lll1ii = this.f18310I1IlL[i24])) {
                        llL1ii lll1ii6 = this.f32365l11IL;
                        if (l111 == lll1ii6) {
                            this.f32361LIL.f487ILl = lll1ii6;
                            int i26 = this.f32362LLl;
                            if (i26 != -1) {
                                iiL.LIIL(c1187il, i26);
                            }
                        }
                    } else {
                        this.f32361LIL.f487ILl = lll1ii;
                        int i27 = this.f32362LLl;
                        if (i27 != -1) {
                            iiL.LIIL(c1187il, i27);
                        }
                        i24++;
                    }
                    l1L(c1187il, iiL, l111);
                    i23++;
                    i2 = i25;
                }
            }
            boolean z = lil.mo14778i1I1I1l() && (this instanceof C3736LLlI1);
            boolean z2 = this.f32365l11IL == null && z;
            if (z2) {
                int i28 = this.f32362LLl;
                if (i28 != -1) {
                    iiL.LIIL(c1187il, i28);
                }
                lli1ll3.mo13696L11I();
                iiL.iIL();
                iiL.I1();
                iiL.m13811li();
                iiL.I11L();
            }
            int i29 = this.f32363Ll;
            if (i29 != -1) {
                iiL.LIIL(c1187il, i29);
                iiL.mo13726IL(c1187il, this.f32363Ll);
            }
            C1187il c1187il3 = this.f32361LIL;
            if (c1187il3 != c1187il) {
                iiL.ill1LI1l(c1187il3);
            }
            this.f18305Ill.mo13696L11I();
            if (this.f32365l11IL != null || z) {
                i3 = 1;
            } else {
                i3 = 1;
                iiL.m13848Lilil(iiL.f31764I11L, this.f32218ILiL, true);
                lli1ll3.mo13696L11I();
            }
            if (this instanceof C3736LLlI1) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo569I1L11L = this.f32223LlIILI;
                if (mo14552lIIiIlL() != null) {
                    lilMo569I1L11L = mo14552lIIiIlL().mo569I1L11L();
                }
                int i30 = iiL.f17562Ll1 == -1 ? i3 : 0;
                iiL.mo13708IIL(lilMo569I1L11L, i30 ^ 1, (i30 != 0 || z2) ? i3 : false);
            }
            iiL.m13849LlI1(i, this.f32219ilIlIiI);
            C1187il c1187il4 = this.f32361LIL;
            if (c1187il4 != null) {
                c1187il4.f487ILl = null;
            }
        } catch (Throwable th) {
            C1187il c1187il5 = this.f32361LIL;
            if (c1187il5 != null) {
                c1187il5.f487ILl = null;
            }
            throw th;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: iI丨Li丨lI */
    public void mo14091iILilI(p178lLIL.I1I i1i) {
        if (this.f18305Ill.Ilil() > 0) {
            i1i.ILil(this.f18305Ill);
        }
    }

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public void m14676iL11ll(C1187il c1187il, IiL iiL) {
        p178lLIL.I1I[] i1iArr;
        llL1ii lll1ii;
        try {
            if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
                C1187il c1187il2 = this.f32361LIL;
                if (c1187il2 != null) {
                    c1187il2.f487ILl = null;
                    return;
                }
                return;
            }
            int i = iiL.f31764I11L;
            boolean z = this.f32364Ll11LL11 != 0;
            int length = z ? this.f18304ILi.length : 0;
            if (c1187il.m872IiL().f19115iILLL1 >= 3670016) {
                int i2 = this.f32364Ll11LL11;
                for (int i3 = 0; i3 < i2; i3++) {
                    llL1ii lll1ii2 = this.f18310I1IlL[i3];
                    lll1ii2.f32104LlIILI = new p178lLIL.I1I[lll1ii2.f32103LIIiL.length];
                }
                i1iArr = new p178lLIL.I1I[this.f18311ILlLl];
                int i4 = this.f32364Ll11LL11;
                int i5 = 0;
                for (int i6 = 0; i6 < i4; i6++) {
                    llL1ii lll1ii3 = this.f18310I1IlL[i6];
                    int length2 = lll1ii3.f32103LIIiL.length;
                    int i7 = 0;
                    while (i7 < length2) {
                        p178lLIL.I1I[] i1iArr2 = lll1ii3.f32104LlIILI;
                        p178lLIL.I1I i1i = new p178lLIL.I1I(iiL);
                        i1iArr[i5] = i1i;
                        i1iArr2[i7] = i1i;
                        i1iArr[i5].f17530lLi1LL |= 2;
                        i7++;
                        i5++;
                    }
                }
            } else {
                int i8 = this.f32364Ll11LL11;
                i1iArr = new p178lLIL.I1I[i8];
                for (int i9 = 0; i9 < i8; i9++) {
                    llL1ii lll1ii4 = this.f18310I1IlL[i9];
                    p178lLIL.I1I i1i2 = new p178lLIL.I1I(iiL);
                    i1iArr[i9] = i1i2;
                    lll1ii4.f32106liliiL1 = i1i2;
                    i1i2.f17530lLi1LL |= 2;
                }
            }
            IL1Iii[] iL1IiiArr = new IL1Iii[length];
            lLi1LL[] lli1llArr = new lLi1LL[length];
            this.f32366l1LIiIl = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                iL1IiiArr[i10] = new IL1Iii(this.f18304ILi[i10].hashCode(), this.f18304ILi[i10], i1iArr[this.f18309lIliI[i10]]);
                lLi1LL lli1ll = new lLi1LL(iiL);
                lli1llArr[i10] = lli1ll;
                lli1ll.f17530lLi1LL |= 2;
            }
            Arrays.sort(iL1IiiArr);
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < length; i13++) {
                int i14 = iL1IiiArr[i13].f18317ill;
                if (i13 == 0 || i14 != i12) {
                    this.f32366l1LIiIl[i11] = i14;
                    i12 = i14;
                    i11++;
                }
            }
            if (i11 != length) {
                int[] iArr = this.f32366l1LIiIl;
                int[] iArr2 = new int[i11];
                this.f32366l1LIiIl = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, i11);
                lLi1LL[] lli1llArr2 = new lLi1LL[i11];
                System.arraycopy(lli1llArr, 0, lli1llArr2, 0, i11);
                lli1llArr = lli1llArr2;
            }
            int[] iArr3 = new int[i11];
            for (int i15 = 0; i15 < i11; i15++) {
                iArr3[i15] = i15;
            }
            lLi1LL lli1ll2 = new lLi1LL(iiL);
            lli1ll2.f17530lLi1LL |= 2;
            this.f18305Ill.m13697iILLL1(iiL);
            p178lLIL.I1I i1i3 = new p178lLIL.I1I(iiL);
            if (z) {
                i1i3.f17530lLi1LL |= 2;
            }
            llL1ii lll1ii5 = this.f32365l11IL;
            if (lll1ii5 != null) {
                lll1ii5.f32106liliiL1 = i1i3;
            }
            this.f18303I1l.mo14025ILI(c1187il, iiL, true);
            iiL.m138261L1il(this.f32360Il1, true);
            iiL.mo13819lLi1LL(this.f32360Il1);
            iiL.lI();
            if (z) {
                iiL.l11IL(lli1ll2, this.f32366l1LIiIl, iArr3, lli1llArr);
                int i16 = 0;
                for (int i17 = 0; i17 < length; i17++) {
                    int i18 = iL1IiiArr[i17].f18317ill;
                    if (i17 == 0 || i18 != i12) {
                        if (i17 != 0) {
                            iiL.i1iL1(i1i3);
                        }
                        lli1llArr[i16].mo13696L11I();
                        i16++;
                        i12 = i18;
                    }
                    iiL.m13791i1i(this.f32360Il1);
                    iiL.i1IlIiLI(iL1IiiArr[i17].f18318);
                    iiL.IlLLII1I();
                    iiL.m138751(iL1IiiArr[i17].f18315L11);
                }
                iiL.i1iL1(i1i3);
            } else {
                iiL.m13862l();
            }
            L111[] l111Arr = this.f18307iI1II;
            if (l111Arr != null) {
                int length3 = l111Arr.length;
                int i19 = 0;
                for (int i20 = 0; i20 < length3; i20++) {
                    L111 l111 = this.f18307iI1II[i20];
                    if (i19 < this.f32364Ll11LL11 && l111 == (lll1ii = this.f18310I1IlL[i19])) {
                        this.f32361LIL.f487ILl = lll1ii;
                        int i21 = this.f32362LLl;
                        if (i21 != -1) {
                            iiL.LIIL(c1187il, i21);
                        }
                        i19++;
                    } else if (l111 == this.f32365l11IL) {
                        lli1ll2.mo13696L11I();
                        this.f32361LIL.f487ILl = this.f32365l11IL;
                        int i22 = this.f32362LLl;
                        if (i22 != -1) {
                            iiL.LIIL(c1187il, i22);
                        }
                    }
                    l1L(c1187il, iiL, l111);
                }
            }
            int i23 = this.f32363Ll;
            if (i23 != -1) {
                iiL.LIIL(c1187il, i23);
                iiL.mo13726IL(c1187il, this.f32363Ll);
            }
            iiL.m13868lilli(this.f32360Il1);
            C1187il c1187il3 = this.f32361LIL;
            if (c1187il3 != c1187il) {
                iiL.ill1LI1l(c1187il3);
            }
            this.f18305Ill.mo13696L11I();
            if (this.f32365l11IL == null) {
                iiL.m13848Lilil(iiL.f31764I11L, this.f32218ILiL, true);
                lli1ll2.mo13696L11I();
                i1i3.mo13696L11I();
            }
            if (mo14552lIIiIlL() != null) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo569I1L11L = mo14552lIIiIlL().mo569I1L11L();
                boolean z2 = iiL.f17562Ll1 == -1;
                iiL.mo13708IIL(lilMo569I1L11L, !z2, z2);
            }
            iiL.m13849LlI1(i, this.f32219ilIlIiI);
            C1187il c1187il4 = this.f32361LIL;
            if (c1187il4 != null) {
                c1187il4.f487ILl = null;
            }
        } catch (Throwable th) {
            C1187il c1187il5 = this.f32361LIL;
            if (c1187il5 != null) {
                c1187il5.f487ILl = null;
            }
            throw th;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean ill1LI1l() {
        L111[] l111Arr = this.f18307iI1II;
        if (l111Arr == null || l111Arr.length == 0) {
            return false;
        }
        int length = l111Arr.length;
        for (int i = 0; i < length; i++) {
            if (this.f18307iI1II[i].I1(null)) {
                return false;
            }
        }
        return this.f18307iI1II[r0.length - 1].ill1LI1l();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        boolean z;
        boolean z2;
        long j;
        L111 l111;
        String str;
        int i;
        try {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo14022IlL1ll1 = this.f18303I1l.mo14022IlL1ll1(c1187il);
            IL ilM872IiL = c1187il.m872IiL();
            long j2 = 3211264;
            int i2 = 0;
            if (lilMo14022IlL1ll1 != null) {
                this.f18303I1l.mo14083IillIi(c1187il, lilMo14022IlL1ll1, lilMo14022IlL1ll1);
                if (!lilMo14022IlL1ll1.Lil()) {
                    z = false;
                    z2 = false;
                    lilMo14022IlL1ll1 = null;
                } else if (lilMo14022IlL1ll1.ill1LI1l()) {
                    ILL ill = this.f18303I1l;
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil iLil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll;
                    if (ill.L1ii1(lilMo14022IlL1ll1, iLil) || lilMo14022IlL1ll1.Liil1L1l(iLil)) {
                        z = false;
                        z2 = false;
                    }
                    c1187il.mo559IlL1ll1().lili(this.f18303I1l, lilMo14022IlL1ll1);
                    z = false;
                    z2 = false;
                    lilMo14022IlL1ll1 = null;
                } else if (lilMo14022IlL1ll1.mo14778i1I1I1l()) {
                    if (ilM872IiL.f19115iILLL1 < 3211264) {
                        c1187il.mo559IlL1ll1().lili(this.f18303I1l, lilMo14022IlL1ll1);
                    }
                    z2 = true;
                    z = false;
                } else {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil iLil2 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll;
                    if (c1187il.LIlLi(lilMo14022IlL1ll1, iLil2)) {
                        this.f18303I1l.mo14083IillIi(c1187il, iLil2, lilMo14022IlL1ll1);
                        z = false;
                        z2 = false;
                    } else {
                        if (ilM872IiL.f19115iILLL1 >= 3342336 && lilMo14022IlL1ll1.f18423lilIL == 11) {
                            z = true;
                            z2 = false;
                        }
                        c1187il.mo559IlL1ll1().lili(this.f18303I1l, lilMo14022IlL1ll1);
                        z = false;
                        z2 = false;
                        lilMo14022IlL1ll1 = null;
                    }
                }
            } else {
                z = false;
                z2 = false;
            }
            if (z) {
                IIiI iIiI = new IIiI(f32359iLl, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) c1187il.l1Lll(), 0, false);
                this.f32360Il1 = iIiI;
                c1187il.IliI(iIiI);
                this.f32360Il1.mo774L111(iILLL1.f32995IL1Iii);
                this.f32360Il1.f21556Il1 = 1;
            }
            if (this.f18307iI1II != null) {
                this.f32361LIL = new C1187il(c1187il);
                int length = this.f18307iI1II.length;
                this.f18310I1IlL = new llL1ii[length];
                int iM14678iIli1 = m14678iIli1();
                this.f18311ILlLl = iM14678iIli1;
                if (z) {
                    this.f18304ILi = new String[iM14678iIli1];
                    this.f18309lIliI = new int[iM14678iIli1];
                } else {
                    this.f32366l1LIiIl = new int[iM14678iIli1];
                    this.f18309lIliI = new int[iM14678iIli1];
                }
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                while (i3 < length) {
                    int[] iArr = new int[this.f18311ILlLl];
                    long j3 = j2;
                    L111 l1112 = this.f18307iI1II[i3];
                    if (l1112 instanceof llL1ii) {
                        iILLL1[] iilll1ArrILI1Ll = l1112.ILI1Ll(this.f32361LIL, lilMo14022IlL1ll1, this);
                        if (iilll1ArrILI1Ll != iILLL1.f32996ILil) {
                            int length2 = iilll1ArrILI1Ll.length;
                            int i6 = 0;
                            while (i6 < length2) {
                                iILLL1 iilll1 = iilll1ArrILI1Ll[i6];
                                int i7 = i6;
                                if (iilll1 == iILLL1.f32995IL1Iii) {
                                    l111 = l1112;
                                } else {
                                    if (z) {
                                        l111 = l1112;
                                        String strMo15565LLlI1 = iilll1.mo15565LLlI1();
                                        int i8 = 0;
                                        while (i8 < i4) {
                                            if (this.f18304ILi[i8].equals(strMo15565LLlI1)) {
                                                str = strMo15565LLlI1;
                                                IlILI((llL1ii) l111, this.f18310I1IlL[iArr[i8]], length);
                                            } else {
                                                str = strMo15565LLlI1;
                                            }
                                            i8++;
                                            strMo15565LLlI1 = str;
                                        }
                                        this.f18304ILi[i4] = strMo15565LLlI1;
                                    } else {
                                        int iMo15562lIII = iilll1.mo15562lIII();
                                        int i9 = 0;
                                        while (i9 < i4) {
                                            L111 l1113 = l1112;
                                            if (this.f32366l1LIiIl[i9] == iMo15562lIII) {
                                                i = iMo15562lIII;
                                                IlILI((llL1ii) l1113, this.f18310I1IlL[iArr[i9]], length);
                                            } else {
                                                i = iMo15562lIII;
                                            }
                                            i9++;
                                            l1112 = l1113;
                                            iMo15562lIII = i;
                                        }
                                        this.f32366l1LIiIl[i4] = iMo15562lIII;
                                        l111 = l1112;
                                    }
                                    this.f18309lIliI[i4] = i4;
                                    iArr[i4] = i5;
                                    i4++;
                                }
                                i6 = i7 + 1;
                                l1112 = l111;
                            }
                        }
                        i5++;
                    } else {
                        l1112.mo14051iILiiLl(this.f32361LIL);
                    }
                    i3++;
                    j2 = j3;
                    i2 = 0;
                }
                if (length != i4) {
                    if (z) {
                        String[] strArr = this.f18304ILi;
                        String[] strArr2 = new String[i4];
                        this.f18304ILi = strArr2;
                        System.arraycopy(strArr, i2, strArr2, i2, i4);
                    } else {
                        int[] iArr2 = this.f32366l1LIiIl;
                        int[] iArr3 = new int[i4];
                        this.f32366l1LIiIl = iArr3;
                        System.arraycopy(iArr2, i2, iArr3, i2, i4);
                    }
                    int[] iArr4 = this.f18309lIliI;
                    int[] iArr5 = new int[i4];
                    this.f18309lIliI = iArr5;
                    System.arraycopy(iArr4, i2, iArr5, i2, i4);
                }
                j = j2;
            } else {
                j = 3211264;
                if ((this.f18149lILiL & 8) != 0) {
                    c1187il.mo559IlL1ll1().m16220l1(this.f18313Lii, this.f32218ILiL);
                }
            }
            m14674IlLLl();
            if (this.f32365l11IL == null) {
                if (!IliI(ilM872IiL, z2)) {
                    c1187il.mo559IlL1ll1().m16078lIIlil(this, z2, lilMo14022IlL1ll1);
                } else if (z2) {
                    c1187il.m924llI11I().f372 = true;
                }
            }
            if (z2 && ilM872IiL.f19115iILLL1 >= j && (this.f32365l11IL == null || ilM872IiL.f19122lIIiIlL)) {
                int[] iArr6 = this.f32366l1LIiIl;
                int length3 = iArr6 == null ? 0 : iArr6.length;
                if (length3 >= this.f32364Ll11LL11 && length3 != ((AbstractC3741ILl) lilMo14022IlL1ll1).m14791LllL()) {
                    for (LlLLL llLLL : ((AbstractC3741ILl) lilMo14022IlL1ll1.mo569I1L11L()).mo663I()) {
                        if ((llLLL.f472lilIL & 16384) != 0) {
                            for (int i10 = 0; i10 < length3; i10++) {
                                if (llLLL.f21672Ll + 1 == this.f32366l1LIiIl[i10]) {
                                    break;
                                }
                            }
                            llL1ii lll1ii = this.f32365l11IL;
                            if (lll1ii == null || (lll1ii.f18149lILiL & 1073741824) == 0) {
                                i1iL1(c1187il, llLLL);
                            }
                        }
                    }
                }
            }
        } finally {
            C1187il c1187il2 = this.f32361LIL;
            if (c1187il2 != null) {
                c1187il2.f487ILl = null;
            }
        }
    }

    public void l1L(C1187il c1187il, IiL iiL, L111 l111) {
        l111.LI11(this.f32361LIL, iiL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean l1Lll() {
        L111[] l111Arr = this.f18307iI1II;
        if (l111Arr == null || l111Arr.length == 0) {
            return false;
        }
        int length = l111Arr.length;
        for (int i = 0; i < length; i++) {
            if (this.f18307iI1II[i].l1Lll()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public final int m14678iIli1() {
        int length = this.f18307iI1II.length;
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            L111 l111 = this.f18307iI1II[i];
            if (l111 instanceof llL1ii) {
                llL1ii lll1ii = (llL1ii) l111;
                ILL[] illArr = lll1ii.f32103LIIiL;
                length2 += illArr != null ? illArr.length : lll1ii.f32102I1LI11 != null ? 1 : 0;
            }
        }
        return length2;
    }

    public boolean IliI(IL il2, boolean z) {
        if (il2.m15575IL(1073774592) == 256) {
            return true;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        return mo140651(i, stringBuffer);
    }

    public void i1iL1(C1187il c1187il, LlLLL llLLL) {
        c1187il.mo559IlL1ll1().m16041ilI1(this, llLLL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.mo1415iI1II(this, c1187il)) {
            this.f18303I1l.iI(iL1Iii, c1187il);
            L111[] l111Arr = this.f18307iI1II;
            if (l111Arr != null) {
                int length = l111Arr.length;
                for (int i = 0; i < length; i++) {
                    this.f18307iI1II[i].iI(iL1Iii, this.f32361LIL);
                }
            }
        }
        iL1Iii.m1423iLl(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer).append("switch (");
        this.f18303I1l.mo14032LLil(0, stringBuffer).append(") {");
        if (this.f18307iI1II != null) {
            for (int i2 = 0; i2 < this.f18307iI1II.length; i2++) {
                stringBuffer.append('\n');
                L111 l111 = this.f18307iI1II[i2];
                if (l111 instanceof llL1ii) {
                    l111.mo140651(i, stringBuffer);
                } else {
                    l111.mo140651(i + 2, stringBuffer);
                }
            }
        }
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        StringBuffer stringBufferM14511I1L11L = org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer);
        stringBufferM14511I1L11L.append(AbstractJsonLexerKt.END_OBJ);
        return stringBufferM14511I1L11L;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        LI11(c1187il, iiL);
    }
}
