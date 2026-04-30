package Il1iLLi;

import java.util.ArrayList;
import java.util.function.Predicate;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class LiL1 extends org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I implements TypeConstants {

    /* JADX INFO: renamed from: Il1, reason: collision with root package name */
    public int f21607Il1;

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public ArrayList f21608LLl;

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public C3742il f21609Ll;

    /* JADX INFO: renamed from: iLl, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL f21610iLl;

    /* JADX INFO: renamed from: ilI丨L丨I, reason: contains not printable characters */
    public Boolean f423ilILI;

    /* JADX INFO: renamed from: lili, reason: collision with root package name */
    public LlIII.ILL f21611lili;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public long f424lilIL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public char[][] f425ILlLl;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public LiL1 f426II;

    /* JADX INFO: renamed from: 丨i1iIiI, reason: contains not printable characters */
    public LlIII.Ll1 f427i1iIiI;

    public LiL1(char[][] cArr, C3742il c3742il) {
        this.f424lilIL = 0L;
        this.f21607Il1 = -1;
        this.f425ILlLl = cArr;
        this.f21609Ll = c3742il;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final boolean m674ILLIi(char[][] cArr, char[][] cArr2) {
        int length;
        if (cArr2 == null || (length = cArr.length) != cArr2.length - 1) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (!p046LIIi.ILil.I11li1(cArr[i], cArr2[i])) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I m676L11(char[] r11, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL r12, boolean r13) {
        /*
            r10 = this;
            r0 = 1
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r1 = r10.m693(r11)
            r2 = 30
            r3 = 4
            r4 = 0
            r5 = 0
            if (r1 == 0) goto L5a
            Il1iLLi.丨IillIi r6 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il.f18590lLILiL
            if (r1 == r6) goto L5a
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r6 = r10.f21609Ll
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding.m14714iIlI(r1, r6, r4)
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r1 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl) r1
            boolean r6 = r1.m14865IillIi()
            if (r6 == 0) goto L28
            Il1iLLi.丨IillIi r12 = new Il1iLLi.丨IillIi
            char[][] r13 = new char[r0][]
            r13[r4] = r11
            r12.<init>(r13, r1, r3)
            return r12
        L28:
            boolean r6 = r10 instanceof Il1iLLi.IL1iLI
            if (r6 == 0) goto L33
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL r6 = r1.iiLl()
            if (r6 != r12) goto L38
            goto L4e
        L33:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL r6 = r10.f21610iLl
            if (r6 != r12) goto L38
            goto L4e
        L38:
            boolean r6 = r1.Lil()
            if (r6 == 0) goto L4e
            Il1iLLi.LiL1 r6 = r1.f18399lll
            boolean r6 = r12.llI(r6)
            if (r6 != 0) goto L4e
            Il1iLLi.丨IillIi r5 = new Il1iLLi.丨IillIi
            char[][] r6 = r1.f32435l1
            r5.<init>(r6, r1, r2)
            goto L5a
        L4e:
            long r6 = r1.f18424ILlLl
            r8 = 128(0x80, double:6.32E-322)
            long r6 = r6 & r8
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L5a
            return r1
        L5a:
            Il1iLLi.LiL1 r6 = r10.mo675IIi(r11)
            if (r6 == 0) goto L6c
            Il1iLLi.lI1I1 r7 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il.f32588I1iIi
            if (r6 == r7) goto L6c
            if (r13 != 0) goto L6b
            Il1iLLi.LiL1 r11 = r6.mo679LlIl(r12, r4)
            return r11
        L6b:
            return r6
        L6c:
            if (r1 != 0) goto La2
            if (r5 != 0) goto La2
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r1 = r10.f21609Ll
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r1 = r1.m14913IL(r10, r11, r12)
            if (r1 == 0) goto L9f
            boolean r5 = r1.m14865IillIi()
            if (r5 == 0) goto L88
            Il1iLLi.丨IillIi r12 = new Il1iLLi.丨IillIi
            char[][] r13 = new char[r0][]
            r13[r4] = r11
            r12.<init>(r13, r1, r3)
            return r12
        L88:
            boolean r0 = r1.Lil()
            if (r0 == 0) goto L9e
            Il1iLLi.LiL1 r0 = r1.f18399lll
            boolean r0 = r12.llI(r0)
            if (r0 != 0) goto L9e
            Il1iLLi.丨IillIi r5 = new Il1iLLi.丨IillIi
            char[][] r0 = r1.f32435l1
            r5.<init>(r0, r1, r2)
            goto La2
        L9e:
            return r1
        L9f:
            r10.llliI(r11)
        La2:
            if (r6 != 0) goto Lbf
            Il1iLLi.LiL1 r0 = r10.mo690(r11, r12)
            if (r0 == 0) goto Lb2
            if (r13 != 0) goto Lb1
            Il1iLLi.LiL1 r11 = r0.mo679LlIl(r12, r4)
            return r11
        Lb1:
            return r0
        Lb2:
            if (r1 == 0) goto Lbc
            Il1iLLi.丨IillIi r12 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il.f18590lLILiL
            if (r1 == r12) goto Lbc
            if (r5 == 0) goto Lbb
            return r5
        Lbb:
            return r1
        Lbc:
            r10.I11L(r11)
        Lbf:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.LiL1.m676L11(char[], org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL, boolean):org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I");
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m677L111() {
        LiL1 liL1 = this;
        do {
            liL1.f424lilIL &= -129;
            liL1 = liL1.f426II;
        } while (liL1 != null);
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public LiL1 mo679LlIl(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill, boolean z) {
        return this;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public abstract C1 mo680L1l(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill);

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public AbstractC3741ILl mo683ill(char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        AbstractC3741ILl abstractC3741ILlM693 = m693(cArr);
        if (abstractC3741ILlM693 == null && (abstractC3741ILlM693 = this.f21609Ll.m14913IL(this, cArr, ill)) == null) {
            llliI(cArr);
            return null;
        }
        if (abstractC3741ILlM693 == C3742il.f18590lLILiL) {
            return null;
        }
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) BinaryTypeBinding.m14714iIlI(abstractC3741ILlM693, this.f21609Ll, false);
        return abstractC3741ILl.m14865IillIi() ? new IillIi(new char[][]{cArr}, abstractC3741ILl, 4) : !ill.llI(this) ? new IillIi(abstractC3741ILl.f32435l1, abstractC3741ILl, 30) : abstractC3741ILl;
    }

    public void I11L(char[] cArr) {
        if (this.f21609Ll.f18604lll) {
            return;
        }
        this.f21611lili.ILil(cArr, C3742il.f32588I1iIi);
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean m672I1L11L() {
        if (this.f423ilILI == null) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill = this.f21610iLl;
            if (ill.f18386lll) {
                this.f423ilILI = Boolean.TRUE;
            } else {
                ill.LLL();
                if (this.f423ilILI == null) {
                    this.f423ilILI = Boolean.FALSE;
                }
            }
        }
        return this.f423ilILI == Boolean.TRUE;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean m673IIiI(boolean z) {
        LlIII.Ll1 ll1 = this.f427i1iIiI;
        if (ll1 != null) {
            for (AbstractC3741ILl abstractC3741ILl : ll1.f23149ILil) {
                if (abstractC3741ILl != null && abstractC3741ILl != C3742il.f18590lLILiL && !abstractC3741ILl.mo837iLI()) {
                    return true;
                }
            }
        }
        C3742il c3742il = this.f21609Ll;
        if (c3742il.f18592ILi) {
            return ((IModuleAwareNameEnvironment) c3742il.f32594LIL).mo2817lIiI(this.f425ILlLl, this.f21610iLl.mo707i11i(), z);
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public LiL1 mo675IIi(char[] cArr) {
        return this.f21611lili.IL1Iii(cArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        return p046LIIi.ILil.Lil(this.f425ILlLl, IOUtils.DIR_SEPARATOR_UNIX);
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public LiL1 mo678LIll(char[] cArr) {
        return this.f21611lili.IL1Iii(cArr);
    }

    public void LL1IL(AbstractC3741ILl abstractC3741ILl) {
        C3742il c3742il = this.f21609Ll;
        if (c3742il.f18599ilILI == this && p046LIIi.ILil.m1975l(abstractC3741ILl.f32435l1, c3742il.L1iI1())) {
            abstractC3741ILl.f32433IiIllLI |= 64;
            if (abstractC3741ILl instanceof IlL1ll1) {
                return;
            }
            this.f21609Ll.f18599ilILI = null;
            return;
        }
        C3742il c3742il2 = this.f21609Ll;
        if (c3742il2.f32603iii == this && p046LIIi.ILil.m1975l(abstractC3741ILl.f32435l1, c3742il2.m14932iiIIi11())) {
            abstractC3741ILl.f32433IiIllLI |= 32;
            if (abstractC3741ILl instanceof IlL1ll1) {
                return;
            }
            this.f21609Ll.f32603iii = null;
            return;
        }
        C3742il c3742il3 = this.f21609Ll;
        if (c3742il3.f18595IlL != this || !p046LIIi.ILil.m1975l(abstractC3741ILl.f32435l1, c3742il3.m14930iILilI())) {
            abstractC3741ILl.f32433IiIllLI |= this.f21609Ll.I1(abstractC3741ILl.f32435l1);
            return;
        }
        abstractC3741ILl.f32433IiIllLI |= 128;
        if (abstractC3741ILl instanceof IlL1ll1) {
            return;
        }
        this.f21609Ll.f18595IlL = null;
    }

    public final void LLL() {
        if (this.f21607Il1 == -1) {
            AbstractC3741ILl abstractC3741ILlMo683ill = mo683ill(TypeConstants.f32527LiiLIiIL, this.f21610iLl);
            if (abstractC3741ILlMo683ill == null) {
                this.f21607Il1 = 0;
                return;
            }
            abstractC3741ILlMo683ill.mo490L11I();
            if (abstractC3741ILlMo683ill instanceof LL) {
                this.f21607Il1 = ((LL) abstractC3741ILlMo683ill).f408LLllil;
            } else {
                this.f21607Il1 = ((BinaryTypeBinding) abstractC3741ILlMo683ill).f18356ilI1ILI;
            }
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m681LlLLL(IL1iLI iL1iLI) {
        if (this.f21608LLl == null) {
            this.f21608LLl = new ArrayList();
        }
        this.f21608LLl.add(iL1iLI);
    }

    public boolean i1(LiL1 liL1) {
        return liL1 == this;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean mo682iI1iI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        return this.f21610iLl == ill;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        return p046LIIi.ILil.Lil(this.f425ILlLl, FilenameUtils.EXTENSION_SEPARATOR);
    }

    public void iIilII1(int i) {
        this.f21607Il1 = i;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m685lIII() {
        C3742il c3742il = this.f21609Ll;
        if (c3742il.f18600i1i.f19117iiIIi11) {
            if (m674ILLIi(this.f425ILlLl, c3742il.L1iI1())) {
                c3742il.f18599ilILI = this;
            }
            if (m674ILLIi(this.f425ILlLl, c3742il.m14932iiIIi11())) {
                c3742il.f32603iii = this;
            }
            if (m674ILLIi(this.f425ILlLl, c3742il.m14930iILilI())) {
                c3742il.f18595IlL = this;
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: lI丨lii */
    public int mo605lIlii() {
        return (this.f424lilIL & 128) != 0 ? 1 : 0;
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] llI() {
        return new org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[]{this.f21610iLl};
    }

    public final void llliI(char[] cArr) {
        if (this.f21609Ll.f18604lll) {
            return;
        }
        if (this.f427i1iIiI == null) {
            this.f427i1iIiI = new LlIII.Ll1(25);
        }
        this.f427i1iIiI.I1I(cArr, C3742il.f18590lLILiL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo507llL1ii() {
        return 16;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final boolean m687li11() {
        AbstractC3741ILl abstractC3741ILlMo683ill;
        long j = this.f424lilIL;
        if ((j & 17179869184L) == 0) {
            this.f424lilIL = j | 17179869184L;
            if (this.f425ILlLl != p046LIIi.ILil.f22452ILil && (abstractC3741ILlMo683ill = mo683ill(TypeConstants.f32527LiiLIiIL, this.f21610iLl)) != null) {
                abstractC3741ILlMo683ill.ILL();
                this.f424lilIL |= abstractC3741ILlMo683ill.f18424ILlLl & 8646911250191613952L;
            }
        }
        return (this.f424lilIL & 70368744177664L) != 0;
    }

    public String toString() {
        String string;
        if (this.f425ILlLl == p046LIIi.ILil.f22452ILil) {
            string = "The Default Package";
        } else {
            StringBuilder sb = new StringBuilder("package ");
            char[][] cArr = this.f425ILlLl;
            sb.append(cArr != null ? p046LIIi.ILil.m1960iILilI(cArr) : "UNNAMED");
            string = sb.toString();
        }
        if ((this.f424lilIL & 128) == 0) {
            return string;
        }
        return String.valueOf(string) + "[MISSING]";
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public LiL1 mo689l(LiL1 liL1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        if ((liL1.f424lilIL & 128) == 0) {
            m677L111();
        }
        this.f21611lili.ILil(liL1.f425ILlLl[r0.length - 1], liL1);
        return liL1;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public LiL1 mo690(char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        return ill.m14743LIl(p046LIIi.ILil.I1I(this.f425ILlLl, cArr));
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m6921(AbstractC3741ILl abstractC3741ILl) {
        ArrayList<IL1iLI> arrayList;
        AbstractC3741ILl abstractC3741ILlIL1Iii;
        if ((abstractC3741ILl.f18424ILlLl & 128) == 0) {
            m677L111();
        }
        if (this.f427i1iIiI == null) {
            this.f427i1iIiI = new LlIII.Ll1(25);
        }
        char[] cArr = abstractC3741ILl.f32435l1[r0.length - 1];
        AbstractC3741ILl abstractC3741ILlILil = this.f427i1iIiI.ILil(cArr, abstractC3741ILl);
        if (abstractC3741ILlILil != null && abstractC3741ILlILil.mo837iLI() && !abstractC3741ILl.mo837iLI()) {
            ((IlL1ll1) abstractC3741ILlILil).Ll11(abstractC3741ILl, this.f21609Ll);
        }
        if (this.f21609Ll.f18600i1i.f19117iiIIi11 && (abstractC3741ILl.mo14730Ll1() || (abstractC3741ILl instanceof IlL1ll1))) {
            LL1IL(abstractC3741ILl);
        }
        if (abstractC3741ILl.mo837iLI() || (arrayList = this.f21608LLl) == null) {
            return;
        }
        for (IL1iLI iL1iLI : arrayList) {
            LlIII.Ll1 ll1 = iL1iLI.f427i1iIiI;
            if (ll1 != null && (abstractC3741ILlIL1Iii = ll1.IL1Iii(cArr)) != null && abstractC3741ILlIL1Iii.mo837iLI() && !abstractC3741ILl.mo837iLI()) {
                ((IlL1ll1) abstractC3741ILlIL1Iii).Ll11(abstractC3741ILl, this.f21609Ll);
                iL1iLI.f427i1iIiI.I1I(cArr, null);
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public AbstractC3741ILl m693(char[] cArr) {
        LlIII.Ll1 ll1 = this.f427i1iIiI;
        if (ll1 == null) {
            return null;
        }
        return ll1.IL1Iii(cArr);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public int m684l1IIi1() {
        LLL();
        int i = this.f21607Il1;
        if (i == 0) {
            return this.f21610iLl.m14755lliiI1();
        }
        return i;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean mo686lliiI1(char[] cArr) {
        AbstractC3741ILl abstractC3741ILlM693 = m693(cArr);
        if (abstractC3741ILlM693 != null && abstractC3741ILlM693.Lil() && !(abstractC3741ILlM693 instanceof IlL1ll1)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public LiL1 m688iILLl(char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        LiL1 liL1Mo675IIi = mo675IIi(cArr);
        if (liL1Mo675IIi != null) {
            if (liL1Mo675IIi == C3742il.f32588I1iIi) {
                return null;
            }
            return liL1Mo675IIi;
        }
        LiL1 liL1Mo690 = mo690(cArr, ill);
        if (liL1Mo690 != null) {
            return liL1Mo690;
        }
        I11L(cArr);
        return null;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I m691LLlI1(Predicate predicate) {
        LLL();
        if (predicate.test(Integer.valueOf(this.f21607Il1))) {
            return this;
        }
        if (this.f21607Il1 == 0 && predicate.test(Integer.valueOf(this.f21610iLl.m14755lliiI1()))) {
            return this.f21610iLl;
        }
        return null;
    }

    public LiL1(char[][] cArr, LiL1 liL1, C3742il c3742il, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        this.f424lilIL = 0L;
        this.f21607Il1 = -1;
        this.f425ILlLl = cArr;
        this.f426II = liL1;
        this.f21609Ll = c3742il;
        this.f427i1iIiI = null;
        this.f21611lili = new LlIII.ILL(3);
        if (cArr != p046LIIi.ILil.f22452ILil) {
            m685lIII();
        }
        if (ill != null) {
            this.f21610iLl = ill;
        } else if (liL1 != null) {
            this.f21610iLl = liL1.f21610iLl;
        }
        if (this.f21610iLl == null) {
            throw new IllegalStateException("Package should have an enclosing module");
        }
    }
}
