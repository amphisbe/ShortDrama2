package Il1iLLi;

import LlIII.IiL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.text.Typography;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IUpdatableModule;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.SourceTypeCollisionException;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p185lil.IIi;
import p185lil.IL11L;
import p185lil.InterfaceC1111;

/* JADX INFO: renamed from: Il1iLLi.丨lL, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class C1189lL extends AbstractC1188ili {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public boolean f21697I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public int f21698I11li1;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f21699ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public iliiL f501ILl;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public char[][] f502IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public IIi1II f21700Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public IIi1II f21701LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public IiL f503Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public C1 f504L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public LlIII.llliI f21702iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public LlIII.Ll1 f21703iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public L11I f505iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public LL[] f506lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public Set f507lIlii;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public boolean f21704llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public LinkedHashSet f508llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public C3742il f509lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public L111[] f510il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public L111[] f511lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public ArrayList f512l;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public Map f5131;

    public C1189lL(L11I l11i, C3742il c3742il) {
        this(l11i, c3742il.f18600i1i);
        this.f509lLi1LL = c3742il;
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I m935IlILil(char[][] cArr, int i) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iLI1 = LI1(cArr, cArr.length - 1);
        if (!i1iLI1.Lil()) {
            return i1iLI1;
        }
        char[] cArr2 = cArr[cArr.length - 1];
        if (i1iLI1 instanceof LiL1) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iM676L11 = ((LiL1) i1iLI1).m676L11(cArr2, mo878LL(), false);
            return (i1iM676L11 == null || !(i1iM676L11 instanceof AbstractC3741ILl)) ? i1iLI1 : new IillIi(cArr, (AbstractC3741ILl) i1iM676L11, 14);
        }
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) i1iLI1;
        LlLLL llLLLLL1IL = (i & 1) != 0 ? LL1IL(abstractC3741ILl, cArr2, null, true) : null;
        if (llLLLLL1IL != null && ((llLLLLL1IL.mo605lIlii() == 3 && ((LII) llLLLLL1IL).f389ilILI.m711L11()) || (llLLLLL1IL.Lil() && llLLLLL1IL.m711L11() && llLLLLL1IL.m720(abstractC3741ILl, null, this)))) {
            return llLLLLL1IL;
        }
        I1L11L i1l11lLLii1I = (i & 8) != 0 ? LLii1I(abstractC3741ILl, cArr2) : null;
        if (i1l11lLLii1I != null) {
            return i1l11lLLii1I;
        }
        AbstractC3741ILl abstractC3741ILlM926LLlI1 = m926LLlI1(cArr2, abstractC3741ILl);
        return (abstractC3741ILlM926LLlI1 == null || !abstractC3741ILlM926LLlI1.mo14788llI11I()) ? (llLLLLL1IL == null || llLLLLL1IL.Lil() || llLLLLL1IL.mo605lIlii() == 1) ? new IillIi(cArr, abstractC3741ILlM926LLlI1, 1) : llLLLLL1IL : (!abstractC3741ILlM926LLlI1.Lil() || abstractC3741ILlM926LLlI1.LI1(this.f504L11I)) ? abstractC3741ILlM926LLlI1.mo605lIlii() == 2 ? new IillIi(cArr, ((IillIi) abstractC3741ILlM926LLlI1).f476IIL, 2) : abstractC3741ILlM926LLlI1 : new IillIi(cArr, abstractC3741ILlM926LLlI1, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Il1iLLi.L111[] Ili() {
        /*
            r7 = this;
            r0 = 0
            r1 = 1
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r2 = r7.f509lLi1LL
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r3 = r2.f18611lILiL
            Il1iLLi.L11丨丨丨1[] r3 = r3.f32591ILiL
            if (r3 == 0) goto Lb
            return r3
        Lb:
            char[] r3 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants.f32488IL1Iii
            Il1iLLi.LiL1 r2 = r2.m14939lIIiIlL(r3)
            if (r2 == 0) goto L1f
            char[][] r3 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants.f18557ili
            r3 = r3[r1]
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL r4 = r7.mo878LL()
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I r2 = r2.m676L11(r3, r4, r0)
        L1f:
            r3 = 0
            if (r2 == 0) goto L28
            boolean r4 = r2.Lil()
            if (r4 != 0) goto L3f
        L28:
            丨L丨I.LlLI1 r2 = r7.mo559IlL1ll1()
            char[][] r4 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants.f18510iLI
            org.greenrobot.eclipse.jdt.internal.compiler.ast.L丨1丨1丨I r5 = r7.f505iILLL1
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r6 = r7.f509lLi1LL
            java.lang.Object r6 = r6.f18607II
            r2.lI1(r4, r5, r6)
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r2 = r7.f509lLi1LL
            Il1iLLi.i1 r2 = r2.llI(r3, r4)
            Il1iLLi.LiL1 r2 = r2.f18399lll
        L3f:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r4 = r7.f509lLi1LL
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r4 = r4.f18611lILiL
            Il1iLLi.L11丨丨丨1 r5 = new Il1iLLi.L11丨丨丨1
            char[][] r6 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants.f18557ili
            r5.<init>(r6, r1, r2, r3)
            Il1iLLi.L11丨丨丨1[] r1 = new Il1iLLi.L111[r1]
            r1[r0] = r5
            r4.f32591ILiL = r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.C1189lL.Ili():Il1iLLi.L11丨丨丨1[]");
    }

    public void IliI(org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        boolean z;
        Annotation[] annotationArr;
        char[] cArrL1Lll;
        char[][] packageName;
        this.f506lIiI = new LL[0];
        lIlii lilii = this.f505iILLL1.f18235Ill.f22099Ilil;
        if (lilii != null && (packageName = lilii.getPackageName()) != null && !this.f505iILLL1.m14613lIIiIlL() && !p046LIIi.ILil.m1975l(this.f502IiL, packageName)) {
            L11I l11i = this.f505iILLL1;
            if (l11i.f32300I1LI11 != null || l11i.f32302LIIiL != null || l11i.f32312liliiL1 != null) {
                mo559IlL1ll1().m161411iI1l(this.f505iILLL1);
            }
            if (packageName.length == 0) {
                packageName = p046LIIi.ILil.f22452ILil;
            }
            this.f502IiL = packageName;
        }
        char[][] cArr = this.f502IiL;
        if (cArr == p046LIIi.ILil.f22452ILil) {
            this.f504L11I = this.f509lLi1LL.f32593LIIiL;
            if (this.f505iILLL1.m14613lIIiIlL()) {
                p185lil.L1iI1 l1iI1 = this.f505iILLL1.f32307LlIILI;
                if (l1iI1 != null) {
                    l1iI1.L1iI1(this);
                    l1iI1.m14114i11i();
                }
            } else if (mo878LL() != this.f509lLi1LL.f18608Li) {
                mo559IlL1ll1().m15971LlIi1(mo878LL());
            }
            z = false;
        } else {
            C1 c1M14962 = this.f509lLi1LL.m14962(cArr);
            this.f504L11I = c1M14962;
            if (c1M14962 == null) {
                if (this.f505iILLL1.f32300I1LI11 != null) {
                    mo559IlL1ll1().m16111lIIIl(this.f505iILLL1);
                }
                this.f504L11I = this.f509lLi1LL.f32593LIIiL;
                return;
            }
            if (this.f505iILLL1.m14617i11LL()) {
                L11I l11i2 = this.f505iILLL1;
                IL11L[] il11lArr = l11i2.f32302LIIiL;
                if (il11lArr == null || il11lArr.length == 0) {
                    l11i2.f32302LIIiL = new IL11L[1];
                    l11i2.I1();
                    z = true;
                } else {
                    z = false;
                }
                L11I l11i3 = this.f505iILLL1;
                IIi iIi = l11i3.f32300I1LI11;
                if (iIi != null && (annotationArr = iIi.f17854iI1II) != null) {
                    l11i3.f32302LIIiL[0].f31975LlIILI = annotationArr;
                }
            } else {
                z = false;
            }
            m943LllL(this.f502IiL);
        }
        IL11L[] il11lArr2 = this.f505iILLL1.f32302LIIiL;
        int length = il11lArr2 == null ? 0 : il11lArr2.length;
        this.f506lIiI = new LL[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            IL11L il11l = il11lArr2[i2];
            C3742il c3742il = this.f509lLi1LL;
            if (c3742il.f18611lILiL.f32592Il1 && c3742il.m149491iIl(il11l.f31977ii1IlLLL)) {
                throw new SourceTypeCollisionException();
            }
            il(il11l.f31977ii1IlLLL);
            if (!this.f504L11I.mo686lliiI1(il11l.f31977ii1IlLLL)) {
                if ((il11l.f31968I1LI11 & 1) != 0 && (cArrL1Lll = this.f505iILLL1.l1Lll()) != null && !p046LIIi.ILil.I11li1(cArrL1Lll, il11l.f31977ii1IlLLL)) {
                    mo559IlL1ll1().m16100liL11ll(this.f505iILLL1, il11l);
                }
                LL llL1L = new IL(this, il11l).l1L(null, this.f504L11I, iL1Iii);
                if (z && i2 == 0) {
                    llL1L.f18398iLLILi |= 4096;
                }
                if (llL1L != null) {
                    this.f506lIiI[i] = llL1L;
                    i++;
                }
            } else {
                if (this.f509lLi1LL.f18611lILiL.f32592Il1) {
                    throw new SourceTypeCollisionException();
                }
                mo559IlL1ll1().lLi(this.f505iILLL1, il11l);
            }
        }
        LL[] llArr = this.f506lIiI;
        if (i != llArr.length) {
            LL[] llArr2 = new LL[i];
            this.f506lIiI = llArr2;
            System.arraycopy(llArr, 0, llArr2, 0, i);
        }
        if (this.f505iILLL1.f32307LlIILI != null) {
            mo878LL().m14741IIi(IUpdatableModule.UpdateKind.MODULE);
            this.f505iILLL1.f32307LlIILI.m14110iIl1il(this);
            mo878LL().m14741IIi(IUpdatableModule.UpdateKind.PACKAGE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002e, code lost:
    
        if (r1 != 65540) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl L11LlL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            boolean r1 = r4.I1IILIIL()
            if (r1 != 0) goto L40
            int r1 = r4.mo507llL1ii()
            r2 = 132(0x84, float:1.85E-43)
            if (r1 == r2) goto L3f
            r2 = 260(0x104, float:3.64E-43)
            if (r1 == r2) goto L31
            r2 = 516(0x204, float:7.23E-43)
            if (r1 == r2) goto L3f
            r2 = 1028(0x404, float:1.44E-42)
            if (r1 == r2) goto L31
            r2 = 4100(0x1004, float:5.745E-42)
            if (r1 == r2) goto L3f
            r2 = 8196(0x2004, float:1.1485E-41)
            if (r1 == r2) goto L3f
            r2 = 32772(0x8004, float:4.5923E-41)
            if (r1 == r2) goto L3f
            r2 = 65540(0x10004, float:9.1841E-41)
            if (r1 == r2) goto L3f
            goto L35
        L31:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r4 = r4.mo569I1L11L()
        L35:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r4 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl) r4
            boolean r1 = r4.lI1I1()
            if (r1 == 0) goto L3e
            return r0
        L3e:
            return r4
        L3f:
            return r0
        L40:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii r4 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) r4
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r4 = r4.IL1()
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.C1189lL.L11LlL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil):org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l");
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I m941IiL(char[][] cArr, int i, boolean z) {
        if (cArr.length != 1) {
            return z ? m935IlILil(cArr, i) : LI1(cArr, cArr.length);
        }
        if (m872IiL().f19115iILLL1 >= 3145728 && !this.f505iILLL1.m14613lIIiIlL()) {
            return new IillIi(cArr, null, 1);
        }
        AbstractC3741ILl abstractC3741ILlM919iILLl = m919iILLl(cArr[0], this.f509lLi1LL.f32593LIIiL, this.f504L11I);
        return abstractC3741ILlM919iILLl == null ? new IillIi(cArr, null, 1) : abstractC3741ILlM919iILLl;
    }

    public void I1LilL(InterfaceC1111 interfaceC1111) {
        if (this.f512l == null) {
            this.f512l = new ArrayList();
        }
        this.f512l.add(interfaceC1111);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I1i1LL1() {
        /*
            Method dump skipped, instruction units count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.C1189lL.I1i1LL1():void");
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I m933IiL(char[][] cArr, boolean z, boolean z2) {
        return z ? LI1(cArr, cArr.length) : m941IiL(cArr, 13, z2);
    }

    /* JADX INFO: renamed from: Ii丨丨Li, reason: contains not printable characters */
    public void m934IiLi(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        if (this.f508llL1ii == null || lilArr == null || lilArr.length == 0) {
            return;
        }
        for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil : lilArr) {
            AbstractC3741ILl abstractC3741ILlL11LlL = L11LlL(lil);
            if (abstractC3741ILlL11LlL != null) {
                this.f508llL1ii.add(new lLIL1(abstractC3741ILlL11LlL));
            }
        }
    }

    public void IlILI() {
        int i;
        int i2;
        IL11L[] il11lArr = this.f505iILLL1.f32302LIIiL;
        if (il11lArr != null) {
            for (IL11L il11l : il11lArr) {
                C1 c1 = this.f504L11I;
                if (c1 != this.f509lLi1LL.f32593LIIiL && c1.m688iILLl(il11l.f31977ii1IlLLL, mo878LL()) != null) {
                    mo559IlL1ll1().ilI1IIii(this.f505iILLL1, il11l);
                }
            }
        }
        p185lil.L1iI1 l1iI1 = this.f505iILLL1.f32307LlIILI;
        if (l1iI1 != null) {
            l1iI1.m14115i11LL(this);
        }
        IIi[] iIiArr = this.f505iILLL1.f32312liliiL1;
        if (iIiArr == null) {
            this.f510il = Ili();
            return;
        }
        int length = iIiArr.length;
        int i3 = length + 1;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                i = i3;
                break;
            }
            IIi iIi = this.f505iILLL1.f32312liliiL1[i4];
            if ((iIi.f18149lILiL & 131072) != 0 && p046LIIi.ILil.m1975l(TypeConstants.f18557ili, iIi.f32001I1LI11) && !iIi.m14099iiIIi11()) {
                i = length;
                break;
            }
            i4++;
        }
        L111[] l111Arr = new L111[i];
        l111Arr[0] = Ili()[0];
        int i5 = 1;
        for (int i6 = 0; i6 < length; i6++) {
            IIi iIi2 = this.f505iILLL1.f32312liliiL1[i6];
            char[][] cArr = iIi2.f32001I1LI11;
            while (true) {
                if (i2 < i5) {
                    L111 l111 = l111Arr[i2];
                    i2 = (l111.f387ILlLl == ((iIi2.f18149lILiL & 131072) != 0) && l111.I11L() == iIi2.m14099iiIIi11() && p046LIIi.ILil.m1975l(cArr, l111Arr[i2].f386lilIL)) ? 0 : i2 + 1;
                } else if ((iIi2.f18149lILiL & 131072) == 0) {
                    l111Arr[i5] = new L111(cArr, false, null, iIi2);
                    i5++;
                } else if (!p046LIIi.ILil.m1975l(cArr, this.f502IiL)) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iLI1 = LI1(cArr, cArr.length);
                    if (i1iLI1.Lil() && (!iIi2.m14099iiIIi11() || !(i1iLI1 instanceof LiL1))) {
                        l111Arr[i5] = new L111(cArr, true, i1iLI1, iIi2);
                        i5++;
                    }
                }
            }
        }
        if (i > i5) {
            L111[] l111Arr2 = new L111[i5];
            System.arraycopy(l111Arr, 0, l111Arr2, 0, i5);
            l111Arr = l111Arr2;
        }
        this.f510il = l111Arr;
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I m937IiILI(char[][] cArr, boolean z, boolean z2) {
        return z2 ? LI1(cArr, cArr.length) : m941IiL(cArr, 13, z);
    }

    public int LIIIiI() {
        int i = this.f21698I11li1;
        this.f21698I11li1 = i + 1;
        return i;
    }

    public char[] LIlIlIL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I l11i) {
        char[] cArr = l11i.f18396IIiI;
        if (cArr != null) {
            return cArr;
        }
        if (this.f21703iIlLiL == null) {
            this.f21703iIlLiL = new LlIII.Ll1();
        }
        LL llM922lL = l11i.f419lilli.IL1().m922lL();
        int i = 0;
        boolean z = m872IiL().f19115iILLL1 >= 3211264;
        while (true) {
            char[] cArrM1965lIiI = l11i.li() ? i == 0 ? p046LIIi.ILil.m1965lIiI(l11i.mo764lliiI1().mo549IIi(), l11i.f32434iIL, Typography.dollar) : p046LIIi.ILil.ILL(l11i.mo764lliiI1().mo549IIi(), Typography.dollar, String.valueOf(i).toCharArray(), Typography.dollar, l11i.f32434iIL) : l11i.l1Lll() ? z ? p046LIIi.ILil.m1965lIiI(l11i.f445ll1111i.mo549IIi(), String.valueOf(i + 1).toCharArray(), Typography.dollar) : p046LIIi.ILil.m1965lIiI(llM922lL.mo549IIi(), String.valueOf(i + 1).toCharArray(), Typography.dollar) : z ? p046LIIi.ILil.m1954Ll1(p046LIIi.ILil.m1965lIiI(l11i.mo764lliiI1().mo549IIi(), String.valueOf(i + 1).toCharArray(), Typography.dollar), l11i.f32434iIL) : p046LIIi.ILil.ILL(llM922lL.mo549IIi(), Typography.dollar, String.valueOf(i + 1).toCharArray(), Typography.dollar, l11i.f32434iIL);
            if (this.f21703iIlLiL.IL1Iii(cArrM1965lIiI) == null) {
                this.f21703iIlLiL.I1I(cArrM1965lIiI, l11i);
                return cArrM1965lIiI;
            }
            i++;
        }
    }

    public void LLlIiil(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        AbstractC3741ILl abstractC3741ILlL11LlL;
        if (this.f508llL1ii == null || (abstractC3741ILlL11LlL = L11LlL(lil)) == null) {
            return;
        }
        this.f508llL1ii.add(new lLIL1(abstractC3741ILlL11LlL));
    }

    @Override // Il1iLLi.AbstractC1188ili
    /* JADX INFO: renamed from: LL丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL mo878LL() {
        if (!this.f505iILLL1.m14613lIIiIlL()) {
            L11I l11i = this.f505iILLL1;
            if (l11i.f32302LIIiL == null && l11i.f32300I1LI11 == null && l11i.f32312liliiL1 == null) {
                C3742il c3742il = this.f509lLi1LL.f18608Li.f18379Il1Ll1;
                this.f509lLi1LL = c3742il;
                return c3742il.f18608Li;
            }
        }
        return super.mo878LL();
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I Li1iLi(L111 l111, int i) {
        if (l111.f21574LLl == null) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iM941IiL = m941IiL(l111.f386lilIL, i, l111.I11L());
            l111.f21574LLl = i1iM941IiL;
            if (!i1iM941IiL.Lil() || (l111.f21574LLl instanceof LiL1)) {
                if (l111.f21574LLl.mo605lIlii() == 3) {
                    return l111.f21574LLl;
                }
                L111[] l111Arr = this.f510il;
                if (l111Arr == null) {
                    return null;
                }
                L111[] l111Arr2 = new L111[l111Arr.length - 1];
                int length = l111Arr.length;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    L111 l1112 = this.f510il[i3];
                    if (l1112 != l111) {
                        l111Arr2[i2] = l1112;
                        i2++;
                    }
                }
                this.f510il = l111Arr2;
                return null;
            }
        }
        return l111.f21574LLl;
    }

    /* JADX INFO: renamed from: Lii1i丨i, reason: contains not printable characters */
    public void m938Lii1ii(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        AbstractC3741ILl abstractC3741ILlL11LlL;
        if (this.f21702iIi1 == null || (abstractC3741ILlL11LlL = L11LlL(lil)) == null || !this.f507lIlii.add(new lLIL1(abstractC3741ILlL11LlL))) {
            return;
        }
        this.f21702iIi1.IL1Iii(abstractC3741ILlL11LlL);
    }

    public void il(char[] cArr) {
        IIi1II iIi1II = this.f21700Lil;
        if (iIi1II == null) {
            return;
        }
        iIi1II.IL1Iii(cArr);
    }

    public void illl() {
        int length = this.f506lIiI.length;
        for (int i = 0; i < length; i++) {
            this.f506lIiI[i].f419lilli.m14792IiL();
        }
    }

    public final int l11(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i, LlIII.Ll1 ll1, IIi iIi, char[][] cArr) {
        long j;
        AbstractC3741ILl abstractC3741ILl = null;
        if (i1i instanceof I1L11L) {
            AbstractC3741ILl abstractC3741ILl2 = (AbstractC3741ILl) LL(cArr, cArr.length);
            if (abstractC3741ILl2.Lil() && (!iIi.m14099iiIIi11() || abstractC3741ILl2.mo14788llI11I())) {
                abstractC3741ILl = abstractC3741ILl2;
            }
        }
        char[] cArr2 = cArr[cArr.length - 1];
        boolean z = i1i instanceof AbstractC3741ILl;
        if (z || abstractC3741ILl != null) {
            AbstractC3741ILl abstractC3741ILl3 = abstractC3741ILl == null ? (AbstractC3741ILl) i1i : abstractC3741ILl;
            AbstractC3741ILl abstractC3741ILl4 = abstractC3741ILl3.mo605lIlii() == 3 ? ((IillIi) abstractC3741ILl3).f476IIL : abstractC3741ILl3;
            if (iIi.m14522LlIl(abstractC3741ILl4, this)) {
                j = 3407872;
                mo559IlL1ll1().Lli(abstractC3741ILl4, iIi);
            } else {
                j = 3407872;
            }
            AbstractC3741ILl abstractC3741ILlIL1Iii = ll1.IL1Iii(cArr2);
            if (abstractC3741ILlIL1Iii != null) {
                if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILlIL1Iii, abstractC3741ILl3)) {
                    for (int i = 0; i < this.f21699ILL; i++) {
                        L111 l111 = this.f511lL[i];
                        if (l111 instanceof C1191LLlI1) {
                            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(((C1191LLlI1) l111).f21706Ll, abstractC3741ILl3) && !iIi.m14099iiIIi11()) {
                                mo559IlL1ll1().LIlIlIL(iIi);
                                l1ILIl(new L111(cArr, false, i1i, iIi));
                            }
                        } else if (l111.f21574LLl == abstractC3741ILl3 && iIi.m14099iiIIi11() != l111.I11L()) {
                            l1ILIl(new L111(cArr, false, i1i, iIi));
                        }
                    }
                    return -1;
                }
                int length = this.f506lIiI.length;
                for (int i2 = 0; i2 < length; i2++) {
                    if (p046LIIi.ILil.I11li1(this.f506lIiI[i2].f32434iIL, abstractC3741ILlIL1Iii.f32434iIL)) {
                        mo559IlL1ll1().lLIL1(iIi);
                        return -1;
                    }
                }
                if (iIi.m14099iiIIi11() && z && m872IiL().f19110L11I >= j) {
                    for (int i3 = 0; i3 < this.f21699ILL; i3++) {
                        L111 l1112 = this.f511lL[i3];
                        if (l1112.I11L()) {
                            org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i2 = l1112.f21574LLl;
                            if ((i1i2 instanceof AbstractC3741ILl) && i1i != i1i2) {
                                char[][] cArr3 = l1112.f386lilIL;
                                if (p046LIIi.ILil.I11li1(cArr2, cArr3[cArr3.length - 1])) {
                                    l1112.f21574LLl = new IillIi(new char[][]{cArr2}, (AbstractC3741ILl) l1112.f21574LLl, 3);
                                    return -1;
                                }
                            }
                        }
                    }
                }
                mo559IlL1ll1().LIlIlIL(iIi);
                return -1;
            }
            ll1.I1I(cArr2, abstractC3741ILl3);
        } else if (i1i instanceof LlLLL) {
            for (int i4 = 0; i4 < this.f21699ILL; i4++) {
                L111 l1113 = this.f511lL[i4];
                if (l1113.I11L()) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i3 = l1113.f21574LLl;
                    if ((i1i3 instanceof LlLLL) && i1i != i1i3) {
                        char[][] cArr4 = l1113.f386lilIL;
                        if (p046LIIi.ILil.I11li1(cArr2, cArr4[cArr4.length - 1])) {
                            if (m872IiL().f19110L11I < 3407872) {
                                mo559IlL1ll1().LIlIlIL(iIi);
                                return -1;
                            }
                            LlLLL llLLL = (LlLLL) l1113.f21574LLl;
                            l1113.f21574LLl = new LII(llLLL, llLLL.f21620lili, cArr2, 3);
                            return -1;
                        }
                    }
                }
            }
        }
        if (abstractC3741ILl == null) {
            l1ILIl(new L111(cArr, false, i1i, iIi));
        } else {
            l1ILIl(new C1191LLlI1(cArr, i1i, abstractC3741ILl, iIi));
        }
        return this.f21699ILL;
    }

    public final void l1ILIl(L111 l111) {
        L111[] l111Arr = this.f511lL;
        int length = l111Arr.length;
        int i = this.f21699ILL;
        if (length == i) {
            L111[] l111Arr2 = new L111[i + 1];
            this.f511lL = l111Arr2;
            System.arraycopy(l111Arr, 0, l111Arr2, 0, i);
        }
        L111[] l111Arr3 = this.f511lL;
        int i2 = this.f21699ILL;
        this.f21699ILL = i2 + 1;
        l111Arr3[i2] = l111;
    }

    public void l1L() {
        ArrayList arrayList = this.f512l;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1111) it.next()).mo14031IL();
        }
        this.f512l = null;
    }

    public void lILi1lLl(iIilII1 iiilii1) {
        int length = this.f506lIiI.length;
        for (int i = 0; i < length; i++) {
            this.f506lIiI[i].iii(iiilii1);
        }
    }

    public void lLi(char[] cArr) {
        IIi1II iIi1II = this.f21701LlLI1;
        if (iIi1II == null) {
            return;
        }
        iIi1II.IL1Iii(cArr);
    }

    public String toString() {
        return "--- CompilationUnit Scope : " + new String(this.f505iILLL1.lL());
    }

    @Override // Il1iLLi.AbstractC1188ili
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public p234LI.LlLI1 mo559IlL1ll1() {
        L11I l11i = this.f505iILLL1;
        p234LI.LlLI1 llLI1 = l11i.f18236i1i;
        llLI1.f19728iILLL1 = l11i;
        return llLI1;
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public void m940iIli1() {
        int length = this.f506lIiI.length;
        for (int i = 0; i < length; i++) {
            this.f506lIiI[i].f419lilli.IliI();
        }
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public void m943LllL(char[][] cArr) {
        if (this.f501ILl == null) {
            return;
        }
        int length = cArr.length;
        if (length <= 1) {
            if (length == 1) {
                lLi(cArr[0]);
                il(cArr[0]);
                return;
            }
            return;
        }
        lLi(cArr[0]);
        while (this.f501ILl.IL1Iii(cArr)) {
            if (length == 2) {
                il(cArr[0]);
                il(cArr[1]);
                return;
            } else {
                length--;
                il(cArr[length]);
                char[][] cArr2 = new char[length][];
                System.arraycopy(cArr, 0, cArr2, 0, length);
                cArr = cArr2;
            }
        }
    }

    public C1189lL(L11I l11i, p18811.IL il2) {
        super(4, null);
        this.f21698I11li1 = 1;
        this.f5131 = new HashMap();
        this.f505iILLL1 = l11i;
        l11i.f32303LIL = this;
        IIi iIi = l11i.f32300I1LI11;
        this.f502IiL = iIi == null ? p046LIIi.ILil.f22452ILil : iIi.f32001I1LI11;
        if (il2.f19097ILl) {
            this.f501ILl = new iliiL();
            this.f21700Lil = new IIi1II();
            this.f21701LlLI1 = new IIi1II();
            this.f508llL1ii = new LinkedHashSet();
            this.f507lIlii = new HashSet();
            this.f21702iIi1 = new LlIII.llliI();
            return;
        }
        this.f501ILl = null;
        this.f21700Lil = null;
        this.f21701LlLI1 = null;
        this.f508llL1ii = null;
        this.f507lIlii = null;
        this.f21702iIi1 = null;
    }

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public static /* synthetic */ boolean m932LilI(int i, Integer num) {
        if (num.intValue() == i) {
            return true;
        }
        return false;
    }

    @Override // Il1iLLi.AbstractC1188ili
    public boolean ILI1Ll(int i, int i2) {
        int iM868IL11L = m868IL11L(i2);
        if (iM868IL11L != 0) {
            if ((i & iM868IL11L) != 0) {
                return true;
            }
            return false;
        }
        C1 c1 = this.f504L11I;
        if (c1 != null && (i & c1.m684l1IIi1()) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public void m936IlLLl() {
        if (m872IiL().f19110L11I >= 3211264) {
            int length = this.f506lIiI.length;
            for (int i = 0; i < length; i++) {
                IL il2 = this.f506lIiI[i].f419lilli;
                il2.m14795IiILI();
                il2.LI1();
            }
        }
    }

    @Override // Il1iLLi.AbstractC1188ili
    /* JADX INFO: renamed from: I丨L */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I mo555IL(final int i, int i2) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iL1li1 = L1li1(i, i2);
        if (i1iL1li1 != null) {
            return i1iL1li1;
        }
        C1 c1 = this.f504L11I;
        if (c1 != null) {
            return c1.m691LLlI1(new Predicate() { // from class: Il1iLLi.I11li1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return C1189lL.m932LilI(i, (Integer) obj);
                }
            });
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I LI1(char[][] r10, int r11) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.C1189lL.LI1(char[][], int):org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I");
    }

    public void LLIIllII(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2) {
        m938Lii1ii(lil2);
    }

    public final I1L11L LLii1I(AbstractC3741ILl abstractC3741ILl, char[] cArr) {
        if (!abstractC3741ILl.mo627L111(this)) {
            return null;
        }
        do {
            abstractC3741ILl.lL();
            I1L11L[] i1l11lArrMo632LlLiLL = abstractC3741ILl.mo632LlLiLL(cArr);
            if (i1l11lArrMo632LlLiLL != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18362I1l) {
                int length = i1l11lArrMo632LlLiLL.length;
                while (true) {
                    length--;
                    if (length < 0) {
                        break;
                    }
                    I1L11L i1l11l = i1l11lArrMo632LlLiLL[length];
                    if (i1l11l.m516i11LL() && i1l11l.m506lIII(this.f504L11I)) {
                        return i1l11l;
                    }
                }
            }
            abstractC3741ILl = abstractC3741ILl.mo581i1lL1l();
        } while (abstractC3741ILl != null);
        return null;
    }

    public final void i1iL1(char[][] cArr, LlIII.Ll1 ll1, int i, IIi iIi) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iM935IlILil = m935IlILil(cArr, i);
        if (i1iM935IlILil.Lil() || i1iM935IlILil.mo605lIlii() == 3) {
            l11(i1iM935IlILil, ll1, iIi, cArr);
        }
        if ((i & 8) != 0 && i1iM935IlILil.mo507llL1ii() == 8) {
            i1iL1(cArr, ll1, i & (-9), iIi);
        }
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public void m939iIL() throws Throwable {
        I1i1LL1();
        L11I l11i = this.f505iILLL1;
        p185lil.L1iI1 l1iI1 = l11i.f32307LlIILI;
        if (l1iI1 != null) {
            l1iI1.LI11(this);
        } else {
            IIi iIi = l11i.f32300I1LI11;
            if (iIi != null) {
                iIi.m14097LlLiLL(this);
            }
        }
        int length = this.f506lIiI.length;
        for (int i = 0; i < length; i++) {
            this.f506lIiI[i].ILiL();
        }
    }

    public void lILIlI(AbstractC3741ILl abstractC3741ILl, char[] cArr) {
        AbstractC3741ILl abstractC3741ILlL11LlL = L11LlL(abstractC3741ILl);
        if (abstractC3741ILlL11LlL != null) {
            m942I(abstractC3741ILlL11LlL.f32435l1, cArr);
        }
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public void m942I(char[][] cArr, char[] cArr2) {
        m943LllL(cArr);
        if (cArr.length == 0) {
            lLi(cArr2);
        }
        il(cArr2);
    }
}
