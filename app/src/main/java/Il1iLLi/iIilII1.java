package Il1iLLi;

import LlIII.AbstractC1294LLlI1;
import LlIII.C1;
import LlIII.IiL;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p185lil.IL11L;
import p18811.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class iIilII1 extends LL1IL {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public IiL f21622Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public LL f441IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public IiL f442iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IiL f443lLi1LL;

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a1, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static Il1iLLi.I1L11L m732iILLl(Il1iLLi.I1L11L r11, Il1iLLi.I1L11L r12, org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il r13) {
        /*
            r0 = 0
            if (r11 != 0) goto L4
            return r0
        L4:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r1 = r12.f21547LLl
            int r1 = r1.length
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r2 = r11.f21547LLl
            int r2 = r2.length
            if (r1 == r2) goto Ld
            return r0
        Ld:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r0 = r12.f21552lili
            boolean r1 = r0 instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding
            if (r1 == 0) goto L18
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding r0 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding) r0
            r0.LliLiLl(r12)
        L18:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r0 = r11.f21552lili
            boolean r1 = r0 instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding
            if (r1 == 0) goto L23
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding r0 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding) r0
            r0.LliLiLl(r11)
        L23:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] r0 = r11.f21546Il1
            int r1 = r0.length
            if (r1 != 0) goto L2a
            goto L98
        L2a:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] r12 = r12.f21546Il1
            int r2 = r12.length
            if (r2 != 0) goto L34
            Il1iLLi.I1L丨11L r11 = r11.m5241(r13)
            return r11
        L34:
            if (r2 == r1) goto L37
            goto L98
        L37:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r3 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[r2]
            r4 = 0
            java.lang.System.arraycopy(r12, r4, r3, r4, r2)
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Ll丨1 r12 = r13.m14922L1l(r11, r3)
            r13 = r4
        L42:
            if (r13 < r1) goto L45
            return r12
        L45:
            r2 = r0[r13]
            r5 = r3[r13]
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 r5 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) r5
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r6 = r5.f18430Lilil
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r7 = r2.f18430Lilil
            boolean r6 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(r6, r7)
            if (r6 == 0) goto L5a
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r6 = r5.f18430Lilil
            if (r6 != 0) goto L6f
            goto L8a
        L5a:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r6 = r5.f18430Lilil
            if (r6 == 0) goto L6f
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r7 = r2.f18430Lilil
            if (r7 == 0) goto L6f
            boolean r6 = r6.LiL1()
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r7 = r2.f18430Lilil
            boolean r7 = r7.LiL1()
            if (r6 == r7) goto L6f
            goto L98
        L6f:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r6 = r2.f18429LLi1
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r6 = Il1iLLi.AbstractC1188ili.m858i1lL1l(r12, r6)
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r7 = r5.f18429LLi1
            boolean r6 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(r6, r7)
            if (r6 == 0) goto L7e
            goto L98
        L7e:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r6 = r2.f32462LIIL
            int r6 = r6.length
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r5 = r5.f32462LIIL
            int r7 = r5.length
            if (r6 == r7) goto L87
            goto L98
        L87:
            r7 = r4
        L88:
            if (r7 < r6) goto L8d
        L8a:
            int r13 = r13 + 1
            goto L42
        L8d:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r8 = r2.f32462LIIL
            r8 = r8[r7]
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r8 = Il1iLLi.AbstractC1188ili.m858i1lL1l(r12, r8)
            r9 = r4
        L96:
            if (r9 < r6) goto L99
        L98:
            return r11
        L99:
            r10 = r5[r9]
            boolean r10 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(r8, r10)
            if (r10 == 0) goto La4
            int r7 = r7 + 1
            goto L88
        La4:
            int r9 = r9 + 1
            goto L96
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.iIilII1.m732iILLl(Il1iLLi.I1L丨11L, Il1iLLi.I1L丨11L, org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il):Il1iLLi.I1L丨11L");
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public abstract void mo735I(I1L11L i1l11l, I1L11L i1l11l2);

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int[] m736L11(I1L11L[] i1l11lArr, int i) {
        int i2 = 0;
        AbstractC3741ILl abstractC3741ILl = i1l11lArr[0].f21552lili;
        int[] iArr = null;
        if (!abstractC3741ILl.LII()) {
            AbstractC3741ILl abstractC3741ILl2 = i1l11lArr[1].f21552lili;
            int i3 = 1;
            while (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILl, abstractC3741ILl2)) {
                i3++;
                if (i3 == i) {
                    return null;
                }
                abstractC3741ILl2 = i1l11lArr[i3].f21552lili;
            }
            if (!abstractC3741ILl2.LII()) {
                if (abstractC3741ILl.f18399lll != abstractC3741ILl2.f18399lll && i1l11lArr[i3].m500ili11()) {
                    return null;
                }
                int[] iArr2 = new int[i];
                do {
                    iArr2[i3] = -1;
                    i3++;
                    if (i3 == i) {
                        return iArr2;
                    }
                } while (!i1l11lArr[i3].f21552lili.LII());
                iArr = iArr2;
            }
            i2 = i3;
        }
        while (i2 < i) {
            if (iArr == null || iArr[i2] != -1) {
                AbstractC3741ILl abstractC3741ILl3 = i1l11lArr[i2].f21552lili;
                int i4 = i2 + 1;
                while (true) {
                    if (i4 < i) {
                        if (iArr == null || iArr[i4] != -1) {
                            AbstractC3741ILl abstractC3741ILl4 = i1l11lArr[i4].f21552lili;
                            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILl3, abstractC3741ILl4)) {
                                continue;
                            } else if (abstractC3741ILl3.I1II(abstractC3741ILl4, true)) {
                                if (iArr == null) {
                                    iArr = new int[i];
                                }
                                iArr[i4] = -1;
                            } else if (abstractC3741ILl4.I1II(abstractC3741ILl3, true)) {
                                if (iArr == null) {
                                    iArr = new int[i];
                                }
                                iArr[i2] = -1;
                            }
                        }
                        i4++;
                    }
                }
            }
            i2++;
        }
        return iArr;
    }

    public abstract void LL1IL();

    public abstract boolean LLL(I1L11L i1l11l, I1L11L i1l11l2, AbstractC3741ILl abstractC3741ILl);

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public abstract C1 mo740LlIl(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl[] abstractC3741ILlArr);

    public abstract boolean iIi1(I1L11L i1l11l, I1L11L i1l11l2);

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public abstract boolean mo749lIII(I1L11L i1l11l, I1L11L i1l11l2);

    public abstract void llliI(I1L11L i1l11l, I1L11L i1l11l2, I1L11L[] i1l11lArr);

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m756LLlI1(AbstractC3741ILl[] abstractC3741ILlArr, Set set, List list) {
        for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArr) {
            if (set.add(abstractC3741ILl)) {
                list.add(abstractC3741ILl);
                m756LLlI1(abstractC3741ILl.mo589L(), set, list);
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public I1L11L m758(I1L11L[] i1l11lArr, int i) {
        loop0: for (int i2 = 0; i2 < i; i2++) {
            I1L11L i1l11l = i1l11lArr[i2];
            if (i1l11l.m510li11() || i1l11l.iI()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= i) {
                        break loop0;
                    }
                    if (i2 == i3 || mo749lIII(i1l11l, i1l11lArr[i3])) {
                        i3++;
                    } else if (!this.f441IL.LII() || i1l11lArr[i3].f21552lili.f18423lilIL != 1) {
                    }
                }
                return i1l11l;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static boolean m729IIi(I1L11L i1l11l, I1L11L i1l11l2) {
        if (!p046LIIi.ILil.I11li1(i1l11l.f360ILlLl, i1l11l2.f360ILlLl) || i1l11l == i1l11l2 || i1l11l.m516i11LL() || i1l11l2.m516i11LL() || i1l11l2.I1IILIIL()) {
            return false;
        }
        if (i1l11l2.m500ili11() && i1l11l.f21552lili.mo548I() != i1l11l2.f21552lili.mo548I()) {
            return false;
        }
        if (i1l11l.m505lIIiIlL()) {
            return true;
        }
        if (i1l11l2.m505lIIiIlL()) {
            return false;
        }
        return !i1l11l2.ill1LI1l() || i1l11l.ill1LI1l();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static boolean m731lIlii(I1L11L i1l11l, I1L11L i1l11l2, C3742il c3742il) {
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(i1l11l.f361II, i1l11l2.f361II)) {
            return true;
        }
        if (c3742il.f18600i1i.f19110L11I < 3211264) {
            return LL1IL.I1I(i1l11l.f361II.mo569I1L11L(), i1l11l2.f361II.mo569I1L11L());
        }
        if (i1l11l.f361II.ill1LI1l()) {
            return false;
        }
        return (i1l11l.f21552lili.LII() || i1l11l.f21552lili.f18423lilIL != 1) ? i1l11l.f361II.Liil1L1l(i1l11l2.f361II) : i1l11l2.f361II.Liil1L1l(i1l11l.f361II);
    }

    public void I1(LL ll2) {
        if (this.f441IL != null) {
            this.f21589I1I.m14951IillIi().I1(ll2);
            return;
        }
        try {
            this.f441IL = ll2;
            mo745iILilI();
        } finally {
            this.f441IL = null;
        }
    }

    public void I11li1(I1L11L i1l11l, I1L11L[] i1l11lArr, int i, I1L11L[] i1l11lArr2) {
        if (this.f441IL.mo14730Ll1()) {
            m738LIl().m15931L111(i1l11l, i1l11lArr[i - 1]);
            return;
        }
        IL ilM872IiL = this.f441IL.f419lilli.m872IiL();
        int[] iArrM736L11 = i > 1 ? m736L11(i1l11lArr, i) : null;
        int i2 = i;
        while (true) {
            i2--;
            if (i2 < 0) {
                break;
            }
            I1L11L i1l11l2 = i1l11lArr[i2];
            if (iArrM736L11 == null || iArrM736L11[i2] == 0) {
                if (i1l11l.m516i11LL() != i1l11l2.m516i11LL()) {
                    iI(i1l11l).m16264liL1l(i1l11l, i1l11l2);
                } else {
                    if (i1l11l2.m510li11()) {
                        if (i1l11l2.f21552lili.LII()) {
                            i1l11l.f359lilIL |= 536870912;
                        } else {
                            i1l11l.f359lilIL |= C.ENCODING_PCM_32BIT;
                        }
                    } else if (i1l11l2.m505lIIiIlL() || !this.f441IL.LII()) {
                        if (i1l11l.iI() && !i1l11l2.m480I() && i1l11l2.f21552lili.f18423lilIL == 1) {
                            iI(i1l11l).Ll1(i1l11l);
                        } else if (i1l11l2.iI()) {
                            i1l11l.f359lilIL |= 536870912;
                        } else {
                            i1l11l.f359lilIL |= 268435456;
                        }
                    }
                    if (m750llL1ii(i1l11l, i1l11l2) || (i1l11l.f361II.f18424ILlLl & 128) != 0 || !mo741LlLiLL(i1l11l, i1l11l2)) {
                        mo735I(i1l11l, i1l11l2);
                        if (i1l11l.f362i1iIiI != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32401LIIiL) {
                            I11L(i1l11l, i1l11l2);
                        }
                        if (i1l11l2.m480I()) {
                            iI(i1l11l).m15885II1LL(i1l11l, i1l11l2);
                        }
                        if (!m751lliiI1(i1l11l, i1l11l2)) {
                            iI(i1l11l).LLi1(i1l11l, i1l11l2);
                        }
                        if (i1l11l2.LI11() && !i1l11l.LI11()) {
                            iI(i1l11l).iI11(i1l11l, i1l11l2);
                        }
                        if (ilM872IiL.f19135lL && i1l11l2.m502i1I1I1l() && (!i1l11l.m502i1I1I1l() || ilM872IiL.f32960I11li1)) {
                            AbstractC3741ILl abstractC3741ILl = i1l11l2.f21552lili;
                            if (abstractC3741ILl.LII()) {
                                int i3 = i;
                                while (true) {
                                    i3--;
                                    if (i3 < 0) {
                                        break;
                                    } else if (i2 == i3 || !i1l11lArr[i3].f21552lili.I1II(abstractC3741ILl, false)) {
                                    }
                                }
                            }
                            iI(i1l11l).m161361ILll(i1l11l, i1l11l2);
                        }
                    }
                }
            }
            if (!i1l11l2.m516i11LL() && !i1l11l2.m480I()) {
                llliI(i1l11l, i1l11l2, i1l11lArr2);
            }
        }
        I1L11L[] i1l11lArr3 = (I1L11L[]) this.f442iILLL1.I1I(i1l11l.f360ILlLl);
        if (i1l11lArr3 == null) {
            return;
        }
        int length = i1l11lArr3.length;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            I1L11L i1l11l3 = i1l11lArr3[length];
            if (m744iI1iI(i1l11l, i1l11l3) && !i1l11l3.m516i11LL() && !i1l11l3.m480I()) {
                llliI(i1l11l, i1l11l3, i1l11lArr2);
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m734ILl(I1L11L i1l11l) {
        I1L11L[] i1l11lArr;
        I1L11L[] i1l11lArr2 = (I1L11L[]) this.f442iILLL1.I1I(i1l11l.f360ILlLl);
        if (i1l11lArr2 == null) {
            i1l11lArr = new I1L11L[]{i1l11l};
        } else {
            int length = i1l11lArr2.length;
            I1L11L[] i1l11lArr3 = new I1L11L[length + 1];
            System.arraycopy(i1l11lArr2, 0, i1l11lArr3, 0, length);
            i1l11lArr3[length] = i1l11l;
            i1l11lArr = i1l11lArr3;
        }
        this.f442iILLL1.m2485IL(i1l11l.f360ILlLl, i1l11lArr);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m737L111(I1L11L i1l11l) {
        LiL1 liL1 = i1l11l.f21552lili.f18399lll;
        LL ll2 = this.f441IL;
        if (liL1 == ll2.f18399lll) {
            return;
        }
        AbstractC3741ILl abstractC3741ILlMo581i1lL1l = ll2.mo581i1lL1l();
        char[] cArr = i1l11l.f360ILlLl;
        while (abstractC3741ILlMo581i1lL1l.Lil() && abstractC3741ILlMo581i1lL1l.m14767II1LL()) {
            if (liL1 == abstractC3741ILlMo581i1lL1l.f18399lll) {
                I1L11L[] i1l11lArrMo632LlLiLL = abstractC3741ILlMo581i1lL1l.mo632LlLiLL(cArr);
                int length = i1l11lArrMo632LlLiLL.length;
                while (true) {
                    length--;
                    if (length < 0) {
                        break;
                    }
                    I1L11L i1l11l2 = i1l11lArrMo632LlLiLL[length];
                    if (!i1l11l2.I1IILIIL() && !i1l11l2.i1() && !i1l11l2.m484LIl() && Lil(i1l11l2, i1l11l)) {
                        return;
                    }
                }
            }
            abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l();
            if (!org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(abstractC3741ILlMo581i1lL1l, i1l11l.f21552lili)) {
                m738LIl().m16223lL(this.f441IL, i1l11l);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public p234LI.LlLI1 m738LIl() {
        return this.f441IL.f419lilli.mo559IlL1ll1();
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public boolean m739LIll(I1L11L i1l11l, I1L11L i1l11l2) {
        return m730ill(i1l11l, i1l11l2, this.f21589I1I);
    }

    public boolean Lil(I1L11L i1l11l, I1L11L i1l11l2) {
        return LlLI1(i1l11l, i1l11l2, this.f21589I1I);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public I1L11L m742L1l(I1L11L i1l11l, I1L11L i1l11l2) {
        return m732iILLl(i1l11l, i1l11l2, this.f21589I1I);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void mo743LlLLL(I1L11L[] i1l11lArr, int i, boolean[] zArr, boolean[] zArr2) {
        I1L11L i1l11l;
        I1L11L i1l11l2 = (this.f441IL.LII() || i1l11lArr[0].m510li11()) ? null : i1l11lArr[0];
        if (i1l11l2 == null) {
            I1L11L i1l11lM758 = i == 1 ? i1l11lArr[0] : m758(i1l11lArr, i);
            boolean z = i1l11lM758 == null;
            if (z) {
                i1l11lM758 = i1l11lArr[0];
            }
            if (!i1(i1l11lM758.f21552lili)) {
                if (z) {
                    m738LIl().m15901Il1Ll1(this.f441IL, i1l11lArr, i, zArr);
                    return;
                }
                return;
            }
            IL11L il11l = this.f441IL.f419lilli.f18404lLi1LL;
            I1L11L i1l11l3 = i1l11lArr[0];
            if (i1l11l3 == i1l11lM758 || i1l11l3.f21552lili.LII()) {
                if (il11l != null) {
                    il11l.LII(i1l11lM758).f32225I1LI11.mo559IlL1ll1().m16232l(this.f441IL, i1l11lM758);
                    return;
                } else {
                    m738LIl().m16232l(this.f441IL, i1l11lM758);
                    return;
                }
            }
            if (il11l != null) {
                il11l.LII(i1l11lM758).f32225I1LI11.mo559IlL1ll1().m162691(this.f441IL, i1l11lM758, i1l11l3);
                return;
            } else {
                m738LIl().m162691(this.f441IL, i1l11lM758, i1l11l3);
                return;
            }
        }
        if (i < 2) {
            return;
        }
        int i2 = i;
        do {
            i2--;
            if (i2 <= 0) {
                break;
            }
        } while (mo749lIII(i1l11l2, i1l11lArr[i2]));
        if (i2 > 0) {
            I1L11L i1l11lM7582 = m758(i1l11lArr, i);
            if (i1l11lM7582 == null) {
                m738LIl().m15901Il1Ll1(this.f441IL, i1l11lArr, i, zArr);
                return;
            } else {
                m738LIl().m162691(this.f441IL, i1l11lM7582, i1l11l2);
                return;
            }
        }
        int i3 = i - 1;
        I1L11L[] i1l11lArr2 = new I1L11L[i3];
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            if (i1l11lArr[i5].m510li11() || ((i1l11l = i1l11lArr[i5]) != i1l11l2 && i1l11l.iI())) {
                i1l11lArr2[i4] = i1l11lArr[i5];
                i4++;
            }
        }
        if (i4 == 0) {
            return;
        }
        if (i4 < i3) {
            I1L11L[] i1l11lArr3 = new I1L11L[i4];
            System.arraycopy(i1l11lArr2, 0, i1l11lArr3, 0, i4);
            i1l11lArr2 = i1l11lArr3;
        }
        mo753lL(i1l11l2, i1l11lArr2);
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean m744iI1iI(I1L11L i1l11l, I1L11L i1l11l2) {
        return m727I1L11L(i1l11l, i1l11l2, this.f21589I1I);
    }

    public void iIlLiL(I1L11L i1l11l) {
        if (i1(i1l11l.f21552lili)) {
            IL11L il11l = this.f441IL.f419lilli.f18404lLi1LL;
            if (il11l != null) {
                il11l.LII(i1l11l).f32225I1LI11.mo559IlL1ll1().m16232l(this.f441IL, i1l11l);
            } else {
                m738LIl().m16232l(this.f441IL, i1l11l);
            }
        }
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public AbstractC3741ILl[] m746iiIIi11(I1L11L i1l11l) {
        AbstractC3741ILl[] abstractC3741ILlArr = i1l11l.f362i1iIiI;
        if ((i1l11l.f359lilIL & 33554432) == 0) {
            return abstractC3741ILlArr;
        }
        if (!(i1l11l.f21552lili instanceof BinaryTypeBinding)) {
            return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32401LIIiL;
        }
        int length = abstractC3741ILlArr.length;
        while (true) {
            length--;
            if (length < 0) {
                return abstractC3741ILlArr;
            }
            abstractC3741ILlArr[length] = (AbstractC3741ILl) BinaryTypeBinding.m14714iIlI(abstractC3741ILlArr[length], this.f21589I1I, true);
        }
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean m747ili11() {
        return (this.f441IL.LII() || this.f441IL.m14767II1LL()) ? false : true;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m748l1IIi1() {
        I1L11L[] i1l11lArr;
        I1L11L[] i1l11lArrLiIi = this.f441IL.liIi();
        int length = i1l11lArrLiIi.length;
        this.f443lLi1LL = new IiL(length == 0 ? 1 : length);
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            I1L11L i1l11l = i1l11lArrLiIi[length];
            if (!i1l11l.i1() && !i1l11l.m484LIl()) {
                I1L11L[] i1l11lArr2 = (I1L11L[]) this.f443lLi1LL.I1I(i1l11l.f360ILlLl);
                if (i1l11lArr2 == null) {
                    i1l11lArr = new I1L11L[1];
                } else {
                    int length2 = i1l11lArr2.length;
                    I1L11L[] i1l11lArr3 = new I1L11L[length2 + 1];
                    System.arraycopy(i1l11lArr2, 0, i1l11lArr3, 0, length2);
                    i1l11lArr = i1l11lArr3;
                }
                i1l11lArr[i1l11lArr.length - 1] = i1l11l;
                this.f443lLi1LL.m2485IL(i1l11l.f360ILlLl, i1l11lArr);
            }
        }
    }

    public void llI(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl[] abstractC3741ILlArr) {
        I1L11L[] i1l11lArr;
        I1L11L[] i1l11lArr2;
        I1L11L[] i1l11lArr3;
        this.f21622Ilil = new IiL(51);
        this.f442iILLL1 = new IiL(11);
        IiL iiL = new IiL(3);
        for (AbstractC3741ILl abstractC3741ILlMo581i1lL1l = abstractC3741ILl; abstractC3741ILlMo581i1lL1l != null && abstractC3741ILlMo581i1lL1l.Lil(); abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l()) {
            I1L11L[] i1l11lArrII = abstractC3741ILlMo581i1lL1l.II();
            int length = i1l11lArrII.length;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                I1L11L i1l11l = i1l11lArrII[length];
                if (!i1l11l.I1IILIIL() && !i1l11l.i1() && !i1l11l.m484LIl()) {
                    I1L11L[] i1l11lArr4 = (I1L11L[]) this.f21622Ilil.I1I(i1l11l.f360ILlLl);
                    if (i1l11lArr4 != null) {
                        for (I1L11L i1l11l2 : i1l11lArr4) {
                            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(i1l11l2.f21552lili, i1l11l.f21552lili) && Lil(i1l11l2, i1l11l) && !iIi1(i1l11l2, i1l11l)) {
                                if (i1l11l.m500ili11()) {
                                    if (i1l11l.m510li11()) {
                                        m737L111(i1l11l);
                                    } else {
                                        LiL1 liL1 = i1l11l2.f21552lili.f18399lll;
                                        LiL1 liL12 = i1l11l.f21552lili.f18399lll;
                                        if (liL1 == liL12 || this.f441IL.f18399lll != liL12 || m750llL1ii(i1l11l, i1l11l2)) {
                                        }
                                    }
                                }
                                if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(i1l11l.f361II.mo569I1L11L(), i1l11l2.f361II.mo569I1L11L()) && m750llL1ii(i1l11l2, i1l11l)) {
                                    m734ILl(i1l11l);
                                }
                            }
                        }
                    }
                    if (!i1l11l.m500ili11() || i1l11l.f21552lili.f18399lll == this.f441IL.f18399lll) {
                        if (i1l11lArr4 == null) {
                            i1l11lArr2 = new I1L11L[]{i1l11l};
                        } else {
                            int length2 = i1l11lArr4.length;
                            I1L11L[] i1l11lArr5 = new I1L11L[length2 + 1];
                            System.arraycopy(i1l11lArr4, 0, i1l11lArr5, 0, length2);
                            i1l11lArr5[length2] = i1l11l;
                            i1l11lArr2 = i1l11lArr5;
                        }
                        this.f21622Ilil.m2485IL(i1l11l.f360ILlLl, i1l11lArr2);
                    } else {
                        I1L11L[] i1l11lArr6 = (I1L11L[]) iiL.I1I(i1l11l.f360ILlLl);
                        if (i1l11lArr6 != null && i1l11l.m510li11()) {
                            for (I1L11L i1l11l3 : i1l11lArr6) {
                                if (Lil(i1l11l3, i1l11l)) {
                                    break;
                                }
                            }
                        }
                        if (i1l11lArr6 == null) {
                            i1l11lArr3 = new I1L11L[]{i1l11l};
                        } else {
                            int length3 = i1l11lArr6.length;
                            I1L11L[] i1l11lArr7 = new I1L11L[length3 + 1];
                            System.arraycopy(i1l11lArr6, 0, i1l11lArr7, 0, length3);
                            i1l11lArr7[length3] = i1l11l;
                            i1l11lArr3 = i1l11lArr7;
                        }
                        iiL.m2485IL(i1l11l.f360ILlLl, i1l11lArr3);
                        if (i1l11l.m510li11() && !this.f441IL.m14767II1LL()) {
                            m738LIl().m16223lL(this.f441IL, i1l11l);
                        }
                        I1L11L[] i1l11lArr8 = (I1L11L[]) this.f443lLi1LL.I1I(i1l11l.f360ILlLl);
                        if (i1l11lArr8 != null && !i1l11l.m516i11LL()) {
                            int length4 = i1l11lArr8.length;
                            int i = 0;
                            while (true) {
                                if (i < length4) {
                                    if (!i1l11lArr8[i].m516i11LL() && Lil(i1l11lArr8[i], i1l11l)) {
                                        m738LIl().m16161IlIli(i1l11lArr8[i], i1l11l);
                                        break;
                                    }
                                    i++;
                                }
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        m756LLlI1(abstractC3741ILlArr, hashSet, arrayList);
        for (AbstractC3741ILl abstractC3741ILlMo581i1lL1l2 = abstractC3741ILl; abstractC3741ILlMo581i1lL1l2 != null && abstractC3741ILlMo581i1lL1l2.f18423lilIL != 1; abstractC3741ILlMo581i1lL1l2 = abstractC3741ILlMo581i1lL1l2.mo581i1lL1l()) {
            m756LLlI1(abstractC3741ILlMo581i1lL1l2.mo589L(), hashSet, arrayList);
        }
        if (arrayList.size() == 0) {
            return;
        }
        AbstractC3741ILl[] abstractC3741ILlArrIlil = arrayList.size() == 1 ? new AbstractC3741ILl[]{(AbstractC3741ILl) arrayList.get(0)} : AbstractC1294LLlI1.Ilil((AbstractC3741ILl[]) arrayList.toArray(new AbstractC3741ILl[arrayList.size()]));
        C1 c1Mo740LlIl = mo740LlIl(abstractC3741ILl, abstractC3741ILlArrIlil);
        for (int length5 = abstractC3741ILlArrIlil.length - 1; length5 >= 0; length5--) {
            AbstractC3741ILl abstractC3741ILl2 = abstractC3741ILlArrIlil[length5];
            if (abstractC3741ILl2.Lil() && (c1Mo740LlIl == null || !c1Mo740LlIl.I1I(abstractC3741ILl2))) {
                I1L11L[] i1l11lArrII2 = abstractC3741ILl2.II();
                int length6 = i1l11lArrII2.length;
                while (true) {
                    length6--;
                    if (length6 < 0) {
                        break;
                    }
                    I1L11L i1l11l4 = i1l11lArrII2[length6];
                    if (!i1l11l4.m516i11LL() && !i1l11l4.I1IILIIL()) {
                        I1L11L[] i1l11lArr9 = (I1L11L[]) this.f21622Ilil.I1I(i1l11l4.f360ILlLl);
                        if (i1l11lArr9 == null) {
                            i1l11lArr = new I1L11L[]{i1l11l4};
                        } else {
                            int length7 = i1l11lArr9.length;
                            for (int i2 = 0; i2 < length7; i2++) {
                                if (LLL(i1l11l4, i1l11lArr9[i2], abstractC3741ILl2)) {
                                    if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(i1l11l4.f361II.mo569I1L11L(), i1l11lArr9[i2].f361II.mo569I1L11L())) {
                                        m734ILl(i1l11l4);
                                    }
                                    if (!iIi1(i1l11lArr9[i2], i1l11l4)) {
                                        break;
                                    }
                                }
                            }
                            I1L11L[] i1l11lArr10 = new I1L11L[length7 + 1];
                            System.arraycopy(i1l11lArr9, 0, i1l11lArr10, 0, length7);
                            i1l11lArr10[length7] = i1l11l4;
                            i1l11lArr = i1l11lArr10;
                        }
                        this.f21622Ilil.m2485IL(i1l11l4.f360ILlLl, i1l11lArr);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m750llL1ii(I1L11L i1l11l, I1L11L i1l11l2) {
        return m731lIlii(i1l11l, i1l11l2, this.f441IL.f419lilli.llliI());
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean m751lliiI1(I1L11L i1l11l, I1L11L i1l11l2) {
        if (i1l11l2.f359lilIL == i1l11l.f359lilIL || i1l11l.m505lIIiIlL()) {
            return true;
        }
        if (i1l11l2.m505lIIiIlL()) {
            return false;
        }
        if (i1l11l.ill1LI1l()) {
            return true;
        }
        if (i1l11l2.ill1LI1l()) {
            return false;
        }
        return !i1l11l.I1IILIIL();
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean m752li11(I1L11L i1l11l, I1L11L i1l11l2) {
        return iIilII1(i1l11l, i1l11l2, this.f21589I1I);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(10);
        stringBuffer.append("MethodVerifier for type: ");
        stringBuffer.append(this.f441IL.iIi1());
        stringBuffer.append('\n');
        stringBuffer.append("\t-inherited methods: ");
        stringBuffer.append(this.f21622Ilil);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m754l() {
        boolean z;
        I1L11L i1l11lLLIIllII;
        I1L11L[] i1l11lArrMo632LlLiLL = this.f441IL.mo632LlLiLL(TypeConstants.f32491ILL);
        int length = i1l11lArrMo632LlLiLL.length;
        loop0: while (true) {
            z = false;
            while (!z && length - 1 >= 0) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = i1l11lArrMo632LlLiLL[length].f21547LLl;
                if (lilArr.length != 1 || lilArr[0].f18423lilIL != 1) {
                    break;
                } else {
                    z = true;
                }
            }
        }
        if (z && (i1l11lLLIIllII = this.f441IL.LLIIllII(TypeConstants.f18521lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32409liliiL1, null)) != null && i1l11lLLIIllII.f21552lili.f18423lilIL == 1) {
            m738LIl().m16080lIiI(this.f441IL);
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m755() {
        AbstractC3741ILl abstractC3741ILlLL = this.f441IL.LII() ? this.f441IL.f419lilli.lL() : this.f441IL.mo581i1lL1l();
        llI(abstractC3741ILlLL, this.f441IL.mo589L());
        m7571(abstractC3741ILlLL, this.f441IL.mo589L());
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m7571(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl[] abstractC3741ILlArr) {
        int i;
        AbstractC3741ILl[] abstractC3741ILlArr2;
        if (abstractC3741ILlArr == org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
            return;
        }
        C1 c1 = new C1(abstractC3741ILlArr.length);
        int length = abstractC3741ILlArr.length;
        int i2 = 0;
        C1 c12 = null;
        int i3 = 0;
        while (true) {
            i = 3;
            if (i3 >= length) {
                break;
            }
            AbstractC3741ILl abstractC3741ILl2 = abstractC3741ILlArr[i3];
            for (int i4 = 0; i4 < length; i4++) {
                AbstractC3741ILl abstractC3741ILl3 = abstractC3741ILlArr[i4];
                if (i3 != i4 && abstractC3741ILl2.I1II(abstractC3741ILl3, true)) {
                    if (c12 == null) {
                        c12 = new C1(3);
                    } else if (c12.I1I(abstractC3741ILl3)) {
                    }
                    C1 c13 = c12;
                    c13.IL1Iii(abstractC3741ILl3);
                    TypeReference[] typeReferenceArr = this.f441IL.f419lilli.f18404lLi1LL.f17834iI1II;
                    int length2 = typeReferenceArr.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length2) {
                            break;
                        }
                        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(typeReferenceArr[i5].f32223LlIILI, abstractC3741ILl2)) {
                            m738LIl().m16165I(this.f441IL, typeReferenceArr[i4], abstractC3741ILl3, abstractC3741ILl2);
                            break;
                        }
                        i5++;
                    }
                    c12 = c13;
                }
            }
            c1.IL1Iii(abstractC3741ILl2);
            i3++;
            i2 = 0;
        }
        C1 c14 = new C1(5);
        for (AbstractC3741ILl abstractC3741ILlMo581i1lL1l = abstractC3741ILl; abstractC3741ILlMo581i1lL1l != null && abstractC3741ILlMo581i1lL1l.Lil(); abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l()) {
            AbstractC3741ILl[] abstractC3741ILlArrMo589L = abstractC3741ILlMo581i1lL1l.mo589L();
            if (abstractC3741ILlArrMo589L != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
                int length3 = abstractC3741ILlArrMo589L.length;
                for (int i6 = i2; i6 < length3; i6++) {
                    AbstractC3741ILl abstractC3741ILl4 = abstractC3741ILlArrMo589L[i6];
                    if (!c14.I1I(abstractC3741ILl4) && abstractC3741ILl4.Lil()) {
                        if (c1.I1I(abstractC3741ILl4)) {
                            if (c12 == null) {
                                c12 = new C1(3);
                            } else if (c12.I1I(abstractC3741ILl4)) {
                            }
                            C1 c15 = c12;
                            c15.IL1Iii(abstractC3741ILl4);
                            TypeReference[] typeReferenceArr2 = this.f441IL.f419lilli.f18404lLi1LL.f17834iI1II;
                            int length4 = typeReferenceArr2.length;
                            int i7 = i2;
                            while (true) {
                                if (i7 >= length4) {
                                    break;
                                }
                                if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(typeReferenceArr2[i7].f32223LlIILI, abstractC3741ILl4)) {
                                    m738LIl().m16165I(this.f441IL, typeReferenceArr2[i7], abstractC3741ILl4, abstractC3741ILlMo581i1lL1l);
                                    break;
                                }
                                i7++;
                            }
                            c12 = c15;
                        } else {
                            c14.IL1Iii(abstractC3741ILl4);
                        }
                    }
                }
            }
        }
        int i8 = c14.f2076;
        if (i8 == 0) {
            return;
        }
        AbstractC3741ILl[] abstractC3741ILlArr3 = new AbstractC3741ILl[i8];
        c14.ILil(abstractC3741ILlArr3);
        int i9 = i2;
        while (i9 < i8) {
            AbstractC3741ILl abstractC3741ILl5 = abstractC3741ILlArr3[i9];
            AbstractC3741ILl[] abstractC3741ILlArrMo589L2 = abstractC3741ILl5.mo589L();
            if (abstractC3741ILlArrMo589L2 != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
                int length5 = abstractC3741ILlArrMo589L2.length;
                int i10 = i8 + length5;
                if (i10 >= abstractC3741ILlArr3.length) {
                    abstractC3741ILlArr2 = new AbstractC3741ILl[i10 + 5];
                    System.arraycopy(abstractC3741ILlArr3, i2, abstractC3741ILlArr2, i2, i8);
                } else {
                    abstractC3741ILlArr2 = abstractC3741ILlArr3;
                }
                int i11 = i2;
                while (i11 < length5) {
                    AbstractC3741ILl abstractC3741ILl6 = abstractC3741ILlArrMo589L2[i11];
                    if (!c14.I1I(abstractC3741ILl6) && abstractC3741ILl6.Lil()) {
                        if (c1.I1I(abstractC3741ILl6)) {
                            if (c12 == null) {
                                c12 = new C1(i);
                            } else if (c12.I1I(abstractC3741ILl6)) {
                            }
                            C1 c16 = c12;
                            c16.IL1Iii(abstractC3741ILl6);
                            TypeReference[] typeReferenceArr3 = this.f441IL.f419lilli.f18404lLi1LL.f17834iI1II;
                            int length6 = typeReferenceArr3.length;
                            while (true) {
                                if (i2 >= length6) {
                                    break;
                                }
                                if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(typeReferenceArr3[i2].f32223LlIILI, abstractC3741ILl6)) {
                                    m738LIl().m16165I(this.f441IL, typeReferenceArr3[i2], abstractC3741ILl6, abstractC3741ILl5);
                                    break;
                                }
                                i2++;
                            }
                            c12 = c16;
                        } else {
                            c14.IL1Iii(abstractC3741ILl6);
                            abstractC3741ILlArr2[i8] = abstractC3741ILl6;
                            i8++;
                        }
                    }
                    i11++;
                    i2 = 0;
                    i = 3;
                }
                abstractC3741ILlArr3 = abstractC3741ILlArr2;
            }
            i9++;
            i2 = 0;
            i = 3;
        }
    }

    public iIilII1(C3742il c3742il) {
        super(c3742il);
        this.f441IL = null;
        this.f21622Ilil = null;
        this.f443lLi1LL = null;
        this.f442iILLL1 = null;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static boolean m727I1L11L(I1L11L i1l11l, I1L11L i1l11l2, C3742il c3742il) {
        I1L11L i1l11lM732iILLl = m732iILLl(i1l11l2, i1l11l, c3742il);
        if (i1l11lM732iILLl != null && iIilII1(i1l11l, i1l11lM732iILLl, c3742il)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static boolean m728IIiI(I1L11L i1l11l) {
        if (i1l11l.m481IIi() == null) {
            return false;
        }
        for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil : i1l11l.f21547LLl) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIL1 = lil.IL1();
            if ((lilIL1 instanceof AbstractC3741ILl) && (((AbstractC3741ILl) lilIL1).f18398iLLILi & 1073741824) != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean LlLI1(I1L11L i1l11l, I1L11L i1l11l2, C3742il c3742il) {
        I1L11L i1l11lMo503iILiiLl = i1l11l.mo503iILiiLl();
        I1L11L i1l11lMo489L1l = i1l11lMo503iILiiLl.mo489L1l(i1l11l2);
        if (i1l11lMo489L1l == null) {
            return false;
        }
        return m727I1L11L(i1l11lMo503iILiiLl, i1l11lMo489L1l, c3742il);
    }

    public static boolean iIilII1(I1L11L i1l11l, I1L11L i1l11l2, C3742il c3742il) {
        if (!LL1IL.ILil(i1l11l, i1l11l2)) {
            if (i1l11l2.mo479ILLIi() && i1l11l.I11L(i1l11l2)) {
                if (i1l11l.f21546Il1 != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i || m728IIiI(i1l11l)) {
                    return false;
                }
                return true;
            }
            if (!i1l11l.f21552lili.m14851IL11L() || !i1l11l2.f21552lili.m14851IL11L() || !i1l11l.mo479ILLIi() || !i1l11l2.mo479ILLIi()) {
                return false;
            }
            return LlLI1(i1l11l, i1l11l2, c3742il);
        }
        if (i1l11l2 instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.Ll1) {
            if (i1l11l.f21546Il1 != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i) {
                return !((org.greenrobot.eclipse.jdt.internal.compiler.lookup.Ll1) i1l11l2).f18434IIiI;
            }
            return !m728IIiI(i1l11l);
        }
        if (i1l11l.f21546Il1 != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static boolean m730ill(I1L11L i1l11l, I1L11L i1l11l2, C3742il c3742il) {
        if (m729IIi(i1l11l, i1l11l2) && LlLI1(i1l11l, i1l11l2, c3742il)) {
            return true;
        }
        return false;
    }

    public void I11L(I1L11L i1l11l, I1L11L i1l11l2) {
        AbstractC3741ILl[] abstractC3741ILlArrM746iiIIi11 = m746iiIIi11(i1l11l);
        AbstractC3741ILl[] abstractC3741ILlArrM746iiIIi112 = m746iiIIi11(i1l11l2);
        int length = abstractC3741ILlArrM746iiIIi11.length;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            AbstractC3741ILl abstractC3741ILl = abstractC3741ILlArrM746iiIIi11[length];
            int length2 = abstractC3741ILlArrM746iiIIi112.length;
            do {
                length2--;
                if (length2 <= -1) {
                    break;
                }
            } while (!m733ILLIi(abstractC3741ILl, abstractC3741ILlArrM746iiIIi112[length2]));
            if (length2 == -1 && !abstractC3741ILl.lI11lLL(false) && (abstractC3741ILl.f18424ILlLl & 128) == 0) {
                iI(i1l11l).m16104lilIL(this.f441IL, i1l11l, i1l11l2, abstractC3741ILl);
            }
        }
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean m733ILLIi(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2) {
        while (!org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILl, abstractC3741ILl2)) {
            abstractC3741ILl = abstractC3741ILl.mo581i1lL1l();
            if (abstractC3741ILl == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean mo741LlLiLL(I1L11L i1l11l, I1L11L i1l11l2) {
        iI(i1l11l).m16154ILlLl(i1l11l, i1l11l2);
        return true;
    }

    public boolean i1(AbstractC3741ILl abstractC3741ILl) {
        if (!m747ili11()) {
            return false;
        }
        AbstractC3741ILl abstractC3741ILlMo581i1lL1l = this.f441IL.mo581i1lL1l();
        if (abstractC3741ILl.LiL1()) {
            while (abstractC3741ILlMo581i1lL1l.m14767II1LL() && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(abstractC3741ILlMo581i1lL1l, abstractC3741ILl)) {
                abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l();
            }
        } else {
            if (this.f441IL.I1II(abstractC3741ILl, false) && !abstractC3741ILlMo581i1lL1l.I1II(abstractC3741ILl, true)) {
                return true;
            }
            while (abstractC3741ILlMo581i1lL1l.m14767II1LL() && !abstractC3741ILlMo581i1lL1l.I1II(abstractC3741ILl, false)) {
                abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l();
            }
        }
        return abstractC3741ILlMo581i1lL1l.m14767II1LL();
    }

    public p234LI.LlLI1 iI(I1L11L i1l11l) {
        p234LI.LlLI1 llLI1M738LIl = m738LIl();
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(i1l11l.f21552lili, this.f441IL) && i1l11l.lLIL1() != null) {
            llLI1M738LIl.f19728iILLL1 = i1l11l.lLIL1();
        }
        return llLI1M738LIl;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void mo745iILilI() {
        m748l1IIi1();
        m755();
        LL1IL();
        if (this.f441IL.LiL1()) {
            m754l();
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void mo753lL(I1L11L i1l11l, I1L11L[] i1l11lArr) {
        if (i1l11l.m516i11LL()) {
            m738LIl().IiIiII(this.f441IL, i1l11l, i1l11lArr);
        }
        if (!i1l11l.m505lIIiIlL()) {
            int length = i1l11lArr.length;
            int i = 0;
            if (i1l11l.ill1LI1l()) {
                while (i < length && !i1l11lArr[i].m505lIIiIlL()) {
                    i++;
                }
            } else if (i1l11l.m500ili11()) {
                while (i < length && i1l11lArr[i].m500ili11()) {
                    i++;
                }
            }
            if (i < length) {
                m738LIl().m15925IlL(this.f441IL, i1l11l, i1l11lArr);
            }
        }
        if (i1l11l.f362i1iIiI != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32401LIIiL) {
            int length2 = i1l11lArr.length;
            while (true) {
                length2--;
                if (length2 < 0) {
                    break;
                } else {
                    I11L(i1l11l, i1l11lArr[length2]);
                }
            }
        }
        if (i1l11l.m515i11i()) {
            i1l11l.mo503iILiiLl().f359lilIL |= androidx.media3.common.C.BUFFER_FLAG_FIRST_SAMPLE;
        }
    }
}
