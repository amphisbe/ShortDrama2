package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1;
import Il1iLLi.C1183li11;
import Il1iLLi.C1189lL;
import Il1iLLi.C1192l1L;
import Il1iLLi.C11931;
import Il1iLLi.I1L11L;
import Il1iLLi.IL1iLI;
import Il1iLLi.ILI1Ll;
import Il1iLLi.IillIi;
import Il1iLLi.IlL1ll1;
import Il1iLLi.IliLL1i;
import Il1iLLi.InterfaceC1181lIII;
import Il1iLLi.L111;
import Il1iLLi.LIiiILi;
import Il1iLLi.LL;
import Il1iLLi.LLil;
import Il1iLLi.Li1IL1;
import Il1iLLi.Li1l;
import Il1iLLi.LiL1;
import Il1iLLi.i1;
import Il1iLLi.iI1LI;
import Il1iLLi.iIi1;
import Il1iLLi.iIilII1;
import Il1iLLi.iil1;
import Il1iLLi.lI1I1;
import Il1iLLi.li;
import LlIII.iILLL1;
import LlIII.l;
import androidx.activity.Ll1;
import com.tapjoy.TJAdUnitConstants;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IIi;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119;
import org.greenrobot.eclipse.jdt.internal.compiler.env.LIll;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilation;
import p185lil.L1iI1;
import p18811.IL;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class C3742il implements li, TypeConstants {

    /* JADX INFO: renamed from: I1iIi, reason: collision with root package name */
    public static final lI1I1 f32588I1iIi;

    /* JADX INFO: renamed from: IiIllLI, reason: collision with root package name */
    public static final ILL f32589IiIllLI;

    /* JADX INFO: renamed from: 丨丨lLILiL, reason: contains not printable characters */
    public static final IillIi f18590lLILiL;

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public ILL f32590I1LI11;

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public int f18591I1l;

    /* JADX INFO: renamed from: ILiL, reason: collision with root package name */
    public L111[] f32591ILiL;

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public boolean f18592ILi;

    /* JADX INFO: renamed from: Il1, reason: collision with root package name */
    public boolean f32592Il1;

    /* JADX INFO: renamed from: Il1丨Ll丨1, reason: contains not printable characters */
    public Il1iLLi.ILil f18593Il1Ll1;

    /* JADX INFO: renamed from: I丨Ii丨I, reason: contains not printable characters */
    public InterfaceC1181lIII[] f18594IIiI;

    /* JADX INFO: renamed from: I丨lL, reason: contains not printable characters */
    public LiL1 f18595IlL;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public p234LI.LlLI1 f18596Ill;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public C1 f32593LIIiL;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public InterfaceC1119 f32594LIL;

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public L11I[] f32595LLl;

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public iIilII1 f32596Ll;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public l f32597Ll11LL11;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public LlIII.ILL f32598LlIILI;

    /* JADX INFO: renamed from: i1丨l丨il, reason: contains not printable characters */
    public String f18597i1lil;

    /* JADX INFO: renamed from: iIL, reason: collision with root package name */
    public final List f32599iIL;

    /* JADX INFO: renamed from: iIiII, reason: collision with root package name */
    public Il1iLLi.ILil f32600iIiII;

    /* JADX INFO: renamed from: iLl, reason: collision with root package name */
    public boolean f32601iLl;

    /* JADX INFO: renamed from: iL丨LILi丨, reason: contains not printable characters */
    public IiL f18598iLLILi;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public int f32602ii1IlLLL;

    /* JADX INFO: renamed from: iii, reason: collision with root package name */
    public LiL1 f32603iii;

    /* JADX INFO: renamed from: ilIlIiI, reason: collision with root package name */
    public Map f32604ilIlIiI;

    /* JADX INFO: renamed from: ilI丨L丨I, reason: contains not printable characters */
    public LiL1 f18599ilILI;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public IL f18600i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public C1192l1L f18601iI1II;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public Map f32605l1;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public int f32606l11IL;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public l f32607l1LIiIl;

    /* JADX INFO: renamed from: lili, reason: collision with root package name */
    public Set f32608lili;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public ILL f32609liliiL1;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public iILLL1 f18602lilIL;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public l f18603lIliI;

    /* JADX INFO: renamed from: l丨ll, reason: contains not printable characters */
    public boolean f18604lll;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public L1IIlli.I1I f18605I1IlL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public L11I f18606ILlLl;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public Object f18607II;

    /* JADX INFO: renamed from: 丨Li, reason: contains not printable characters */
    public ILL f18608Li;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public p18811.ILL f18609Lii;

    /* JADX INFO: renamed from: 丨i1iIiI, reason: contains not printable characters */
    public ArrayList f18610i1iIiI;

    /* JADX INFO: renamed from: 丨l丨ILiL, reason: contains not printable characters */
    public final C3742il f18611lILiL;

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il$IL1Iii */
    public class IL1Iii implements Comparator {
        public IL1Iii() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(Lil lil, Lil lil2) {
            if (lil.LiL1()) {
                return -1;
            }
            if (lil2.LiL1()) {
                return 1;
            }
            return p046LIIi.ILil.m1947IiL(lil.iIi1(), lil2.iIi1());
        }
    }

    public C3742il(p18811.ILL ill, IL il2, p234LI.LlLI1 llLI1, InterfaceC1119 interfaceC1119) {
        this.f32602ii1IlLLL = -1;
        this.f18591I1l = -1;
        this.f18606ILlLl = null;
        this.f18607II = null;
        this.f32595LLl = new L11I[4];
        this.f32592Il1 = false;
        this.f32601iLl = false;
        this.f32605l1 = null;
        this.f18611lILiL = this;
        ILL.IL1Iii iL1Iii = new ILL.IL1Iii(this);
        this.f18608Li = iL1Iii;
        this.f32609liliiL1 = iL1Iii;
        this.f18609Lii = ill;
        this.f18600i1i = il2;
        this.f18596Ill = llLI1;
        this.f32593LIIiL = new C1(this);
        this.f32591ILiL = null;
        this.f32594LIL = interfaceC1119;
        this.f32598LlIILI = new LlIII.ILL();
        this.f32597Ll11LL11 = new l(3);
        this.f32607l1LIiIl = new l(3);
        this.f18610i1iIiI = null;
        this.f32604ilIlIiI = new HashMap(3);
        this.f18605I1IlL = L1IIlli.I1I.I1I();
        this.f32608lili = new HashSet();
        this.f32599iIL = new ArrayList();
        IL il3 = this.f18600i1i;
        this.f18601iI1II = (il3.f19110L11I < 3407872 || !il3.f32979iIilII1) ? new C1192l1L(this) : new Il1iLLi.IL1Iii(this);
        this.f18602lilIL = new iILLL1();
        this.f18592ILi = (interfaceC1119 instanceof IModuleAwareNameEnvironment) && il2.f19115iILLL1 >= 3473408;
        this.f18594IIiI = new InterfaceC1181lIII[0];
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Il1iLLi.ILil[] m14908I1L11L(Il1iLLi.ILil[] iLilArr) {
        if (iLilArr.length != 0) {
            Il1iLLi.ILil[] iLilArr2 = new Il1iLLi.ILil[iLilArr.length];
            int i = 0;
            for (Il1iLLi.ILil iLil : iLilArr) {
                if (iLil == null) {
                    i++;
                } else if (!iLil.f21567IL1Iii.m14773LII1(96)) {
                    iLilArr2[i] = iLil;
                    i++;
                }
            }
            if (i == 0) {
                return I1I.f18364Ill;
            }
            if (i != iLilArr.length) {
                Il1iLLi.ILil[] iLilArr3 = new Il1iLLi.ILil[i];
                System.arraycopy(iLilArr2, 0, iLilArr3, 0, i);
                return iLilArr3;
            }
        }
        return iLilArr;
    }

    public AbstractC3741ILl LL(char[] cArr, int i, int i2, boolean z, char[][][] cArr2, IIi iIi) {
        if (i2 == -1) {
            i2 = cArr.length;
        }
        char[][] cArrM1950LIl = p046LIIi.ILil.m1950LIl(IOUtils.DIR_SEPARATOR_UNIX, cArr, i, i2);
        boolean z2 = false;
        if (cArr2 != null) {
            int length = cArr2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (p046LIIi.ILil.m1975l(cArrM1950LIl, cArr2[i3])) {
                    z2 = true;
                    break;
                }
                i3++;
            }
        }
        AbstractC3741ILl abstractC3741ILlLiL1 = LiL1(cArrM1950LIl, z, z2);
        return iIi != IIi.f32384ILil ? (AbstractC3741ILl) I1I(abstractC3741ILlLiL1, iIi, cArr2) : abstractC3741ILlLiL1;
    }

    public boolean Lil(Il1iLLi.ILil[] iLilArr) {
        if (iLilArr.length == 0) {
            return false;
        }
        for (Il1iLLi.ILil iLil : iLilArr) {
            if (iLil.f21567IL1Iii.m14773LII1(96)) {
                return true;
            }
        }
        return false;
    }

    public boolean LlLI1(org.greenrobot.eclipse.jdt.internal.compiler.env.L11I[] l11iArr) {
        if (l11iArr.length == 0) {
            return false;
        }
        for (org.greenrobot.eclipse.jdt.internal.compiler.env.L11I l11i : l11iArr) {
            char[] typeName = l11i.getTypeName();
            if (typeName != null && typeName.length >= 3 && typeName[0] == 'L' && I1(p046LIIi.ILil.m1950LIl(IOUtils.DIR_SEPARATOR_UNIX, typeName, 1, typeName.length - 1)) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public Ll1 m14922L1l(I1L11L i1l11l, Lil[] lilArr) {
        return m14954iILLl(i1l11l, lilArr, null);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public BinaryTypeBinding m14924LlLLL(org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, LiL1 liL1, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        return m14941lIII(lil, liL1, true, iL1Iii);
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public AbstractC3741ILl m14927iIl1il(char[][] cArr, ILL ill) {
        AbstractC3741ILl abstractC3741ILlM14913IL;
        if (cArr.length == 1) {
            abstractC3741ILlM14913IL = this.f32593LIIiL.m693(cArr[0]);
            if (abstractC3741ILlM14913IL == null) {
                LiL1 liL1LL = lL(cArr[0]);
                if (liL1LL != null && liL1LL != f32588I1iIi) {
                    return null;
                }
                abstractC3741ILlM14913IL = m14913IL(this.f32593LIIiL, cArr[0], ill);
            }
        } else {
            LiL1 liL1LL2 = lL(cArr[0]);
            if (liL1LL2 == f32588I1iIi) {
                return null;
            }
            if (liL1LL2 != null) {
                int length = cArr.length - 1;
                for (int i = 1; i < length; i++) {
                    liL1LL2 = liL1LL2.mo675IIi(cArr[i]);
                    if (liL1LL2 == null) {
                        break;
                    }
                    if (liL1LL2 == f32588I1iIi) {
                        return null;
                    }
                }
            }
            if (liL1LL2 == null) {
                abstractC3741ILlM14913IL = Ilil(cArr, ill);
            } else {
                AbstractC3741ILl abstractC3741ILlM693 = liL1LL2.m693(cArr[cArr.length - 1]);
                abstractC3741ILlM14913IL = abstractC3741ILlM693 == null ? m14913IL(liL1LL2, cArr[cArr.length - 1], ill) : abstractC3741ILlM693;
            }
        }
        if (abstractC3741ILlM14913IL == null || abstractC3741ILlM14913IL == f18590lLILiL) {
            return null;
        }
        return (AbstractC3741ILl) BinaryTypeBinding.m14714iIlI(abstractC3741ILlM14913IL, this, false);
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public Il1iLLi.ILil[] m14933iil1(long j) {
        if (j == 72057594037927936L) {
            return new Il1iLLi.ILil[]{m14911I()};
        }
        if (j == 36028797018963968L) {
            return new Il1iLLi.ILil[]{m14952i11i()};
        }
        return null;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public AbstractC3741ILl m14934ili11(char[][] cArr) {
        lI1I1 li1i1;
        LiL1 liL1Mo680L1l;
        if (cArr.length == 1) {
            return this.f32593LIIiL.m693(cArr[0]);
        }
        LiL1 liL1LL = lL(cArr[0]);
        if (liL1LL != null && liL1LL != (li1i1 = f32588I1iIi) && (liL1Mo680L1l = liL1LL.mo680L1l(this.f32609liliiL1)) != null && liL1Mo680L1l != li1i1) {
            int length = cArr.length - 1;
            for (int i = 1; i < length; i++) {
                liL1Mo680L1l = liL1Mo680L1l.mo678LIll(cArr[i]);
                if (liL1Mo680L1l != null && liL1Mo680L1l != f32588I1iIi) {
                }
            }
            return liL1Mo680L1l.m693(cArr[cArr.length - 1]);
        }
        return null;
    }

    public i1 llI(LiL1 liL1, char[][] cArr) {
        if (liL1 == null && (liL1 = m14910ILl(cArr, true)) == f32588I1iIi) {
            liL1 = this.f32593LIIiL;
        }
        i1 i1Var = new i1(liL1, cArr, this);
        if (i1Var.f18423lilIL != 1) {
            char[][] cArr2 = TypeConstants.f18510iLI;
            AbstractC3741ILl abstractC3741ILlM14927iIl1il = m14927iIl1il(cArr2, LIlLi());
            if (abstractC3741ILlM14927iIl1il == null) {
                abstractC3741ILlM14927iIl1il = llI(null, cArr2);
            }
            i1Var.m723Li(abstractC3741ILlM14927iIl1il);
        }
        liL1.m6921(i1Var);
        if (this.f18610i1iIiI == null) {
            this.f18610i1iIiI = new ArrayList(3);
        }
        this.f18610i1iIiI.add(i1Var);
        return i1Var;
    }

    public Il1iLLi.ILil llliI(AbstractC3741ILl abstractC3741ILl, iILLL1[] iilll1Arr) {
        if (iilll1Arr.length == 0) {
            return this.f18601iI1II.m952IiL(abstractC3741ILl, true);
        }
        Il1iLLi.ILil.m565L11I(abstractC3741ILl, iilll1Arr);
        return new Il1iLLi.ILil(abstractC3741ILl, iilll1Arr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.greenrobot.eclipse.jdt.internal.compiler.env.LIll[] m14945lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL r6, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] r7, java.util.function.Function r8) {
        /*
            r5 = this;
            r0 = 0
            r1 = 1
            if (r6 == 0) goto L20
            char[] r2 = r6.L1iI1()
            int r2 = r2.length
            if (r2 != 0) goto L20
            java.lang.Object r6 = com.google.android.gms.internal.ads.lliiI1.IL1Iii(r8, r6)
            org.greenrobot.eclipse.jdt.internal.compiler.env.LI丨丨l丨l r6 = (org.greenrobot.eclipse.jdt.internal.compiler.env.LIll) r6
            if (r6 == 0) goto L1b
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r7 = r5.f18611lILiL
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL r7 = r7.m14920LlLiLL(r6)
            r6.f18333iILLL1 = r7
        L1b:
            org.greenrobot.eclipse.jdt.internal.compiler.env.LI丨丨l丨l[] r7 = new org.greenrobot.eclipse.jdt.internal.compiler.env.LIll[r1]
            r7[r0] = r6
            return r7
        L20:
            if (r6 == 0) goto L37
            int r2 = r7.length
            int r3 = r2 + 1
            org.greenrobot.eclipse.jdt.internal.compiler.env.LI丨丨l丨l[] r3 = new org.greenrobot.eclipse.jdt.internal.compiler.env.LIll[r3]
            java.lang.Object r4 = com.google.android.gms.internal.ads.lliiI1.IL1Iii(r8, r6)
            org.greenrobot.eclipse.jdt.internal.compiler.env.LI丨丨l丨l r4 = (org.greenrobot.eclipse.jdt.internal.compiler.env.LIll) r4
            if (r4 == 0) goto L35
            r4.f18333iILLL1 = r6
            r3[r2] = r4
            r6 = r1
            goto L3b
        L35:
            r6 = r0
            goto L3b
        L37:
            int r6 = r7.length
            org.greenrobot.eclipse.jdt.internal.compiler.env.LI丨丨l丨l[] r3 = new org.greenrobot.eclipse.jdt.internal.compiler.env.LIll[r6]
            goto L35
        L3b:
            int r2 = r7.length
            if (r0 < r2) goto L43
            if (r6 == 0) goto L41
            return r3
        L41:
            r6 = 0
            return r6
        L43:
            r2 = r7[r0]
            java.lang.Object r2 = com.google.android.gms.internal.ads.lliiI1.IL1Iii(r8, r2)
            org.greenrobot.eclipse.jdt.internal.compiler.env.LI丨丨l丨l r2 = (org.greenrobot.eclipse.jdt.internal.compiler.env.LIll) r2
            if (r2 == 0) goto L6d
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL r6 = r2.f18333iILLL1
            if (r6 != 0) goto L6a
            char[] r6 = r2.m14700lIiI()
            r4 = r7[r0]
            char[] r4 = r4.f18385lilIL
            boolean r4 = p046LIIi.ILil.I11li1(r6, r4)
            if (r4 == 0) goto L64
            r6 = r7[r0]
            r2.f18333iILLL1 = r6
            goto L6a
        L64:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL r6 = r5.iI(r6)
            r2.f18333iILLL1 = r6
        L6a:
            r3[r0] = r2
            r6 = r1
        L6d:
            int r0 = r0 + r1
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il.m14945lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[], java.util.function.Function):org.greenrobot.eclipse.jdt.internal.compiler.env.LI丨丨l丨l[]");
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public Il1iLLi.ILil m14946lliiI1(AbstractC3741ILl abstractC3741ILl, iILLL1[] iilll1Arr) {
        return iilll1Arr.length != 0 ? new LLil(abstractC3741ILl, iilll1Arr, this) : this.f18601iI1II.m952IiL(abstractC3741ILl, false);
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public final Lil m149481(LlLI1 llLI1, int i, Il1iLLi.ILil[][] iLilArr, IIi iIi, char[][][] cArr) {
        Il1iLLi.ILil[] iLilArrM14715il = BinaryTypeBinding.m14715il(iIi.mo2547ILl(-1, false), this, cArr);
        if (iLilArrM14715il != null && iLilArrM14715il != I1I.f18364Ill) {
            llLI1 = (LlLI1) I11L(llLI1, new Il1iLLi.ILil[][]{iLilArrM14715il});
        }
        return i == 0 ? llLI1 : this.f18601iI1II.mo545il(llLI1, i, Il1iLLi.IL1Iii.m536l(iLilArr));
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public Ll1 m14954iILLl(I1L11L i1l11l, Lil[] lilArr, Lil lil) {
        return m14912IIi(i1l11l, lilArr, false, false, lil);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public Lil m14957lL(Lil lil, Il1iLLi.ILil[] iLilArr) {
        int length = iLilArr == null ? 0 : iLilArr.length;
        if (lil == null || length == 0) {
            return lil;
        }
        Il1iLLi.ILil[] iLilArrM14856iILilI = lil.m14856iILilI();
        int length2 = iLilArrM14856iILilI == null ? 0 : iLilArrM14856iILilI.length;
        if (length2 > 0) {
            Il1iLLi.ILil[] iLilArr2 = new Il1iLLi.ILil[length + length2];
            System.arraycopy(iLilArr, 0, iLilArr2, 0, length);
            System.arraycopy(iLilArrM14856iILilI, 0, iLilArr2, length, length2);
            iLilArr = iLilArr2;
        }
        if (this.f18600i1i.f19117iiIIi11) {
            Il1iLLi.ILil[] iLilArr3 = new Il1iLLi.ILil[iLilArr.length];
            int i = 0;
            long j = 0;
            for (int i2 = 0; i2 < iLilArr.length; i2++) {
                Il1iLLi.ILil iLil = iLilArr[i2];
                if (iLil == null) {
                    iLilArr3[i] = null;
                    i++;
                    j = 0;
                } else {
                    long j2 = iLil.f21567IL1Iii.m14773LII1(32) ? 72057594037927936L : iLilArr[i2].f21567IL1Iii.m14773LII1(64) ? 36028797018963968L : 0L;
                    if ((j & j2) == 0) {
                        j |= j2;
                        iLilArr3[i] = iLilArr[i2];
                        i++;
                    }
                }
            }
            if (i < iLilArr.length) {
                iLilArr = new Il1iLLi.ILil[i];
                System.arraycopy(iLilArr3, 0, iLilArr, 0, i);
            }
        }
        return this.f18601iI1II.mo544lLi1LL(lil, new Il1iLLi.ILil[][]{iLilArr});
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public Lil m14960LLlI1(AbstractC3741ILl[] abstractC3741ILlArr) {
        if (!abstractC3741ILlArr[0].LiL1()) {
            Arrays.sort(abstractC3741ILlArr, new IL1Iii());
        }
        return this.f18601iI1II.m954lIiI(abstractC3741ILlArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0086 A[PHI: r6
  0x0086: PHI (r6v11 Il1iLLi.LiL1) = (r6v6 Il1iLLi.LiL1), (r6v5 Il1iLLi.LiL1) binds: [B:44:0x00bc, B:29:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Il1iLLi.C1 m14962(char[][] r12) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il.m14962(char[][]):Il1iLLi.丨1");
    }

    static {
        char[] cArr = p046LIIi.ILil.f22451IL1Iii;
        f32588I1iIi = new lI1I1(cArr, 1, (C3742il) null);
        f18590lLILiL = new IillIi(p046LIIi.ILil.f22452ILil, null, 1);
        f32589IiIllLI = new ILL(cArr);
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static LIll m14907ILLIi(IModuleAwareNameEnvironment iModuleAwareNameEnvironment, ILL ill, LiL1 liL1, char[] cArr) {
        AbstractC3741ILl abstractC3741ILlM829LlLiLL;
        if ((liL1 instanceof IL1iLI) && (abstractC3741ILlM829LlLiLL = ((IL1iLI) liL1).m829LlLiLL(ill, cArr)) != null && abstractC3741ILlM829LlLiLL.Lil()) {
            if (abstractC3741ILlM829LlLiLL instanceof IlL1ll1) {
                abstractC3741ILlM829LlLiLL = ((IlL1ll1) abstractC3741ILlM829LlLiLL).m838ili(ill.f18379Il1Ll1, false);
            }
            if (abstractC3741ILlM829LlLiLL.Lil()) {
                return new LIll(abstractC3741ILlM829LlLiLL, ill);
            }
        }
        return iModuleAwareNameEnvironment.Lil(cArr, liL1.f425ILlLl, ill.L1iI1());
    }

    public int I1(char[][] cArr) {
        if (this.f32605l1 == null) {
            HashMap map = new HashMap();
            this.f32605l1 = map;
            map.put(p046LIIi.ILil.m1960iILilI(this.f18600i1i.f32958I1), 32);
            this.f32605l1.put(p046LIIi.ILil.m1960iILilI(this.f18600i1i.f19116iILilI), 64);
            this.f32605l1.put(p046LIIi.ILil.m1960iILilI(this.f18600i1i.f19131i11i), 128);
            for (String str : this.f18600i1i.f32967L1iI1) {
                this.f32605l1.put(str, 64);
            }
            for (String str2 : this.f18600i1i.f32983lL) {
                this.f32605l1.put(str2, 32);
            }
            for (String str3 : this.f18600i1i.f32982l1Lll) {
                this.f32605l1.put(str3, 128);
            }
        }
        Integer num = (Integer) this.f32605l1.get(p046LIIi.ILil.m1960iILilI(cArr));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public Lil I11L(Lil lil, Il1iLLi.ILil[][] iLilArr) {
        return this.f18601iI1II.mo544lLi1LL(lil, iLilArr);
    }

    public final Lil I1I(Lil lil, IIi iIi, char[][][] cArr) {
        if (iIi == IIi.f32384ILil) {
            return lil;
        }
        int iMo840 = lil.mo840() + 1;
        if (iMo840 > 1) {
            if (lil.mo837iLI()) {
                lil = ((IlL1ll1) lil).m838ili(this, true);
            }
            iMo840 = I11li1(lil) + 1;
        }
        Il1iLLi.ILil[][] iLilArr = null;
        int i = 0;
        while (i < iMo840) {
            Il1iLLi.ILil[] iLilArrM14715il = BinaryTypeBinding.m14715il(iIi.mo2547ILl(lil.f18423lilIL, i == iMo840 + (-1)), this, cArr);
            if (iLilArrM14715il != null && iLilArrM14715il.length > 0) {
                if (iLilArr == null) {
                    iLilArr = new Il1iLLi.ILil[iMo840][];
                }
                iLilArr[i] = iLilArrM14715il;
            }
            iIi = iIi.mo2593L11I();
            i++;
        }
        return iLilArr != null ? I11L(lil, iLilArr) : lil;
    }

    public AbstractC3741ILl I1IILIIL(char[][] cArr, AbstractC1188ili abstractC1188ili) {
        return ill1LI1l(cArr, abstractC1188ili == null ? this.f18608Li : abstractC1188ili.mo878LL(), abstractC1188ili);
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public iil1 m14909IIiI(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2, Il1iLLi.ILil[] iLilArr) {
        return this.f18601iI1II.mo542lIlii(abstractC3741ILl, abstractC3741ILl2, iLilArr);
    }

    public Lil ILI1Ll(Lil lil) {
        return this.f18601iI1II.iIi1(lil);
    }

    public void ILL(L11I l11i) {
        C3742il c3742il = this.f18611lILiL;
        if (this != c3742il) {
            c3742il.ILL(l11i);
            return;
        }
        int i = this.f32606l11IL;
        if (i == 4) {
            m14955il();
            return;
        }
        C1189lL c1189lL = l11i.f32303LIL;
        if (c1189lL == null) {
            return;
        }
        if (i >= 2) {
            this.f18606ILlLl = l11i;
            c1189lL.IlILI();
        }
        if (this.f32606l11IL >= 3) {
            this.f18606ILlLl = l11i;
            l11i.f32303LIL.illl();
        }
        this.f18606ILlLl = null;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final LiL1 m14910ILl(char[][] cArr, boolean z) {
        if (cArr.length == 1) {
            return this.f32593LIIiL;
        }
        LiL1 liL1LL = lL(cArr[0]);
        if (liL1LL == null || liL1LL == f32588I1iIi) {
            if (this.f18592ILi) {
                if (this.f32609liliiL1.I1()) {
                    char[][] cArrIIlLiL = ((IModuleAwareNameEnvironment) this.f32594LIL).iIlLiL(new char[][]{cArr[0]}, ILL.f18377I);
                    if (cArrIIlLiL != null) {
                        for (char[] cArr2 : cArrIIlLiL) {
                            ILL illII = this.f18611lILiL.iI(cArr2);
                            if (illII != null) {
                                liL1LL = IL1iLI.m828LIl(illII.i1(cArr[0]), liL1LL, this.f32609liliiL1);
                            }
                        }
                    }
                } else {
                    liL1LL = this.f32609liliiL1.i1(cArr[0]);
                }
            }
            if (liL1LL == null || liL1LL == f32588I1iIi) {
                liL1LL = this.f32609liliiL1.m14752ill(cArr[0]);
            }
            if (z) {
                liL1LL.f424lilIL |= 128;
            }
            this.f32598LlIILI.ILil(cArr[0], liL1LL);
        }
        int length = cArr.length - 1;
        for (int i = 1; i < length; i++) {
            LiL1 liL1Mo675IIi = liL1LL.mo675IIi(cArr[i]);
            if (liL1Mo675IIi == null || liL1Mo675IIi == f32588I1iIi) {
                if (this.f18592ILi) {
                    if (this.f32609liliiL1.I1()) {
                        char[][] cArrI1I = p046LIIi.ILil.I1I(liL1LL.f425ILlLl, cArr[i]);
                        char[][] cArrMo2819lIlii = ((IModuleAwareNameEnvironment) this.f32594LIL).mo2819lIlii(cArrI1I, ILL.f18377I);
                        if (cArrMo2819lIlii != null) {
                            for (char[] cArr3 : cArrMo2819lIlii) {
                                ILL illII2 = this.f18611lILiL.iI(cArr3);
                                if (illII2 != null) {
                                    liL1Mo675IIi = IL1iLI.m828LIl(illII2.m14743LIl(cArrI1I), liL1Mo675IIi, this.f32609liliiL1);
                                }
                            }
                        }
                    } else {
                        liL1Mo675IIi = this.f32609liliiL1.m14751ili11(liL1LL, cArr[i]);
                    }
                }
                if (liL1Mo675IIi == null || liL1Mo675IIi == f32588I1iIi) {
                    liL1Mo675IIi = this.f32609liliiL1.m14744LIll(p046LIIi.ILil.m1953LlLiLL(cArr, 0, i + 1), liL1LL);
                }
                if (z) {
                    liL1Mo675IIi.f424lilIL |= 128;
                }
                liL1LL = liL1LL.mo689l(liL1Mo675IIi, this.f32609liliiL1);
            } else {
                liL1LL = liL1Mo675IIi;
            }
        }
        if (liL1LL instanceof IL1iLI) {
            Iterator it = ((IL1iLI) liL1LL).f471IlL.iterator();
            LiL1 liL1 = null;
            LiL1 liL12 = null;
            while (true) {
                if (!it.hasNext()) {
                    liL1 = liL12;
                    break;
                }
                LiL1 liL13 = (LiL1) it.next();
                if (liL13.m673IIiI(false)) {
                    if (liL12 != null) {
                        break;
                    }
                    liL12 = liL13;
                }
            }
            if (liL1 != null) {
                return liL1;
            }
        }
        return liL1LL;
    }

    public AbstractC3741ILl Ilil(final char[][] cArr, ILL ill) {
        LIll[] lIllArrM14945lLi1LL;
        AbstractC3741ILl abstractC3741ILlM14923L11I = null;
        if (this.f18592ILi) {
            final IModuleAwareNameEnvironment iModuleAwareNameEnvironment = (IModuleAwareNameEnvironment) this.f32594LIL;
            lIllArrM14945lLi1LL = m14945lLi1LL(ill, ill.mo665LlIl(), new Function() { // from class: Il1iLLi.l丨liiI1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return iModuleAwareNameEnvironment.mo2812ILl(cArr, ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL) obj).L1iI1());
                }
            });
        } else {
            LIll lIllI1I = this.f32594LIL.I1I(cArr);
            if (lIllI1I != null) {
                lIllI1I.f18333iILLL1 = this.f32609liliiL1;
                lIllArrM14945lLi1LL = new LIll[]{lIllI1I};
            } else {
                lIllArrM14945lLi1LL = null;
            }
        }
        if (lIllArrM14945lLi1LL == null) {
            return null;
        }
        for (LIll lIll : lIllArrM14945lLi1LL) {
            if (lIll != null) {
                ILL ill2 = lIll.f18333iILLL1;
                if (ill2 == null) {
                    ill2 = this.f18608Li;
                }
                if (lIll.m14698L11I()) {
                    LiL1 liL1M14910ILl = ill2.f18379Il1Ll1.m14910ILl(cArr, false);
                    this.f18609Lii.I1I(lIll.ILil(), liL1M14910ILl, lIll.IL1Iii());
                    AbstractC3741ILl abstractC3741ILlM693 = liL1M14910ILl.m693(cArr[cArr.length - 1]);
                    if (abstractC3741ILlM693 instanceof BinaryTypeBinding) {
                        ((BinaryTypeBinding) abstractC3741ILlM693).f32397LIii1II = ill2;
                        if (liL1M14910ILl.f21610iLl == null) {
                            liL1M14910ILl.f21610iLl = ill2;
                        }
                    }
                } else if (lIll.m14702il()) {
                    this.f18609Lii.ILil(lIll.I1I(), lIll.IL1Iii());
                } else if (lIll.m14697Ll1()) {
                    LiL1 liL1M14910ILl2 = ill2.f18379Il1Ll1.m14910ILl(cArr, false);
                    this.f18609Lii.IL1Iii(lIll.m14701lLi1LL(), liL1M14910ILl2, lIll.IL1Iii());
                    AbstractC3741ILl abstractC3741ILlM6932 = liL1M14910ILl2.m693(cArr[cArr.length - 1]);
                    if (abstractC3741ILlM6932 instanceof LL) {
                        ((LL) abstractC3741ILlM6932).f413LL1L11 = ill2;
                        if (liL1M14910ILl2.f21610iLl == null) {
                            liL1M14910ILl2.f21610iLl = ill2;
                        }
                    }
                }
                abstractC3741ILlM14923L11I = m14923L11I(abstractC3741ILlM14923L11I, ill2.f18379Il1Ll1.i1(cArr), ill);
            }
        }
        return abstractC3741ILlM14923L11I;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public Il1iLLi.ILil m14911I() {
        Il1iLLi.ILil iLil = this.f32600iIiII;
        if (iLil != null) {
            return iLil;
        }
        C3742il c3742il = this.f18611lILiL;
        if (c3742il != this) {
            Il1iLLi.ILil iLilM14911I = c3742il.m14911I();
            this.f32600iIiII = iLilM14911I;
            return iLilM14911I;
        }
        Il1iLLi.ILil iLilM952IiL = this.f18601iI1II.m952IiL(I1IILIIL(this.f18600i1i.f32958I1, null), true);
        this.f32600iIiII = iLilM952IiL;
        return iLilM952IiL;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public Ll1 m14912IIi(I1L11L i1l11l, Lil[] lilArr, boolean z, boolean z2, Lil lil) {
        Lil lil2;
        boolean z3;
        int i;
        Ll1[] ll1Arr;
        Ll1[] ll1Arr2 = (Ll1[]) this.f32597Ll11LL11.ILil(i1l11l);
        int length = lilArr == null ? 0 : lilArr.length;
        if (ll1Arr2 != null) {
            int length2 = ll1Arr2.length;
            i = 0;
            while (i < length2) {
                Ll1 ll1 = ll1Arr2[i];
                if (ll1 == null) {
                    break;
                }
                if (!ll1.f18434IIiI && ll1.f32465IiIllLI == lil && ll1.f18438lLILiL == z) {
                    Lil[] lilArr2 = ll1.f32466iIL;
                    int length3 = lilArr2 == null ? 0 : lilArr2.length;
                    if (length != length3) {
                        continue;
                    } else {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length3) {
                                if (z) {
                                    if (!ll1.f361II.iIlL1() && !ll1.f361II.mo14863IL1iLI()) {
                                        for (AbstractC3741ILl abstractC3741ILl : ll1.f362i1iIiI) {
                                            if (abstractC3741ILl.iIlL1() || abstractC3741ILl.mo14863IL1iLI()) {
                                                break;
                                            }
                                        }
                                    }
                                }
                                return ll1;
                            }
                            if (lilArr[i2] != lilArr2[i2]) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
                i++;
            }
            z3 = true;
            lil2 = lil;
        } else {
            lil2 = lil;
            ll1Arr2 = new Ll1[5];
            this.f32597Ll11LL11.Ilil(i1l11l, ll1Arr2);
            z3 = false;
            i = 0;
        }
        int length4 = ll1Arr2.length;
        if (z3 && i == length4) {
            Ll1[] ll1Arr3 = new Ll1[length4 * 2];
            System.arraycopy(ll1Arr2, 0, ll1Arr3, 0, length4);
            this.f32597Ll11LL11.Ilil(i1l11l, ll1Arr3);
            ll1Arr = ll1Arr3;
        } else {
            ll1Arr = ll1Arr2;
        }
        Ll1 ll12 = new Ll1(i1l11l, lilArr, this, z, z2, lil2);
        ll1Arr[i] = ll12;
        return ll12;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public AbstractC3741ILl m14913IL(final LiL1 liL1, final char[] cArr, ILL ill) {
        LIll[] lIllArrM14945lLi1LL;
        LiL1 liL1Mo680L1l;
        if (liL1 == null) {
            liL1 = this.f32593LIIiL;
        }
        if (this.f18592ILi) {
            final IModuleAwareNameEnvironment iModuleAwareNameEnvironment = (IModuleAwareNameEnvironment) this.f32594LIL;
            lIllArrM14945lLi1LL = m14945lLi1LL(null, liL1.llI(), new Function() { // from class: Il1iLLi.LLL
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return C3742il.m14907ILLIi(iModuleAwareNameEnvironment, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL) obj, liL1, cArr);
                }
            });
        } else {
            LIll lIllIL1Iii = this.f32594LIL.IL1Iii(cArr, liL1.f425ILlLl);
            if (lIllIL1Iii != null) {
                lIllIL1Iii.f18333iILLL1 = this.f32609liliiL1;
                lIllArrM14945lLi1LL = new LIll[]{lIllIL1Iii};
            } else {
                lIllArrM14945lLi1LL = null;
            }
        }
        if (lIllArrM14945lLi1LL == null) {
            return null;
        }
        AbstractC3741ILl abstractC3741ILlM14923L11I = null;
        for (LIll lIll : lIllArrM14945lLi1LL) {
            if (lIll != null) {
                if (abstractC3741ILlM14923L11I != null && abstractC3741ILlM14923L11I.mo605lIlii() == 3) {
                    return abstractC3741ILlM14923L11I;
                }
                ILL ill2 = lIll.f18333iILLL1;
                if (ill2 == null) {
                    ill2 = this.f18608Li;
                }
                if (ill2 == null) {
                    liL1Mo680L1l = liL1;
                } else if (liL1.mo682iI1iI(ill2)) {
                    liL1Mo680L1l = liL1.mo680L1l(ill2);
                } else {
                    continue;
                }
                if (lIll.ILL()) {
                    abstractC3741ILlM14923L11I = m14923L11I(abstractC3741ILlM14923L11I, lIll.Ilil(), ill);
                } else {
                    if (lIll.m14698L11I()) {
                        this.f18609Lii.I1I(lIll.ILil(), liL1Mo680L1l, lIll.IL1Iii());
                        AbstractC3741ILl abstractC3741ILlM693 = liL1Mo680L1l.m693(cArr);
                        if (abstractC3741ILlM693 instanceof BinaryTypeBinding) {
                            ((BinaryTypeBinding) abstractC3741ILlM693).f32397LIii1II = ill2;
                        }
                    } else if (lIll.m14702il()) {
                        try {
                            this.f18609Lii.ILil(lIll.I1I(), lIll.IL1Iii());
                        } catch (AbortCompilation e) {
                            if (p046LIIi.ILil.I11li1(cArr, TypeConstants.f32527LiiLIiIL)) {
                                return null;
                            }
                            throw e;
                        }
                    } else if (lIll.m14697Ll1()) {
                        this.f18609Lii.IL1Iii(lIll.m14701lLi1LL(), liL1Mo680L1l, lIll.IL1Iii());
                        AbstractC3741ILl abstractC3741ILlM6932 = liL1Mo680L1l.m693(cArr);
                        boolean z = abstractC3741ILlM6932 instanceof LL;
                        if (z) {
                            ((LL) abstractC3741ILlM6932).f413LL1L11 = ill2;
                        }
                        String strM14695IL = lIll.m14695IL();
                        if (strM14695IL != null && this.f18600i1i.f19117iiIIi11 && z) {
                            C11931.m957llL1ii((LL) abstractC3741ILlM6932, strM14695IL);
                        }
                        abstractC3741ILlM14923L11I = m14923L11I(abstractC3741ILlM14923L11I, abstractC3741ILlM6932, ill);
                    }
                    abstractC3741ILlM14923L11I = m14923L11I(abstractC3741ILlM14923L11I, liL1Mo680L1l.m693(cArr), ill);
                }
            }
        }
        return abstractC3741ILlM14923L11I;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Il1iLLi.l m14915L11(Il1iLLi.I1L11L r10, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r11, Il1iLLi.AbstractC1188ili r12) {
        /*
            r9 = this;
            java.lang.String r0 = new java.lang.String
            char[] r1 = r10.f360ILlLl
            r0.<init>(r1)
            LlIII.丨l丨 r1 = r9.f32607l1LIiIl
            java.lang.Object r1 = r1.ILil(r0)
            Il1iLLi.l丨[] r1 = (Il1iLLi.l[]) r1
            r2 = 0
            if (r11 != 0) goto L14
            r3 = r2
            goto L15
        L14:
            int r3 = r11.length
        L15:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r4 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[r3]
            r5 = r2
        L18:
            if (r5 < r3) goto L57
            if (r1 == 0) goto L33
            int r11 = r1.length
            r12 = r2
        L1e:
            if (r12 < r11) goto L21
            goto L25
        L21:
            r3 = r1[r12]
            if (r3 != 0) goto L27
        L25:
            r11 = 1
            goto L3d
        L27:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r5 = r10.f361II
            boolean r5 = r3.m821iliiL(r4, r5)
            if (r5 == 0) goto L30
            return r3
        L30:
            int r12 = r12 + 1
            goto L1e
        L33:
            r11 = 5
            Il1iLLi.l丨[] r1 = new Il1iLLi.l[r11]
            LlIII.丨l丨 r11 = r9.f32607l1LIiIl
            r11.Ilil(r0, r1)
            r11 = r2
            r12 = r11
        L3d:
            int r3 = r1.length
            if (r11 == 0) goto L4f
            if (r12 != r3) goto L4f
            int r11 = r3 * 2
            Il1iLLi.l丨[] r11 = new Il1iLLi.l[r11]
            java.lang.System.arraycopy(r1, r2, r11, r2, r3)
            LlIII.丨l丨 r1 = r9.f32607l1LIiIl
            r1.Ilil(r0, r11)
            r1 = r11
        L4f:
            Il1iLLi.l丨 r11 = new Il1iLLi.l丨
            r11.<init>(r10, r4)
            r1[r12] = r11
            return r11
        L57:
            r6 = r11[r5]
            int r7 = r6.f18423lilIL
            r8 = 12
            if (r7 != r8) goto L6c
            char[][] r6 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants.f18516iLl
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL r7 = r9.LIlLi()
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r6 = r9.m14927iIl1il(r6, r7)
            r4[r5] = r6
            goto L9e
        L6c:
            boolean r7 = r6.mo551iI1L1Ll()
            if (r7 == 0) goto L98
            Il1iLLi.ILI1Ll r6 = (Il1iLLi.ILI1Ll) r6
            boolean r7 = r12 instanceof Il1iLLi.C1187il
            if (r7 == 0) goto L91
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r7 = r6.f21562l1
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r8 = r7.f32223LlIILI
            if (r8 != 0) goto L91
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r8 = r12.lL()
            r7.mo14030IliLL1i(r8)
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r6 = r6.f21562l1
            r7 = r12
            Il1iLLi.丨il r7 = (Il1iLLi.C1187il) r7
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r6 = r6.mo14022IlL1ll1(r7)
            r4[r5] = r6
            goto L9e
        L91:
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r6 = r6.f21562l1
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r6 = r6.f32223LlIILI
            r4[r5] = r6
            goto L9e
        L98:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r6 = r6.mo569I1L11L()
            r4[r5] = r6
        L9e:
            int r5 = r5 + 1
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il.m14915L11(Il1iLLi.I1L丨11L, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[], Il1iLLi.丨ili丨):Il1iLLi.l丨");
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public iI1LI m14916L111(Lil lil, I1L11L i1l11l, AbstractC1188ili abstractC1188ili) {
        iI1LI ii1li;
        l lVar = this.f18603lIliI;
        if (lVar == null) {
            this.f18603lIliI = new l(3);
            ii1li = null;
        } else {
            ii1li = (iI1LI) lVar.ILil(lil);
        }
        if (ii1li != null) {
            return ii1li;
        }
        iI1LI ii1liM768iliiL = iI1LI.m768iliiL(lil, i1l11l, abstractC1188ili);
        this.f18603lIliI.Ilil(lil, ii1liM768iliiL);
        return ii1liM768iliiL;
    }

    public char[][] L1iI1() {
        return this.f18600i1i.f19116iILilI;
    }

    public final Lil[] LI11(Li1IL1 li1IL1, LlLI1[] llLI1Arr, AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2, char[][][] cArr, IIi iIi) {
        char[] cArr2;
        int i;
        ArrayList arrayList = new ArrayList(2);
        int i2 = 0;
        do {
            int i3 = i2;
            i2 = i3 + 1;
            arrayList.add(m14937iILiiLl(li1IL1, llLI1Arr, abstractC3741ILl, abstractC3741ILl2, i3, cArr, iIi.mo2551iILLL1(i3)));
            cArr2 = li1IL1.f21604IL1Iii;
            i = li1IL1.f21605ILil;
        } while (cArr2[i] != '>');
        li1IL1.f21605ILil = i + 1;
        Lil[] lilArr = new Lil[arrayList.size()];
        arrayList.toArray(lilArr);
        return lilArr;
    }

    public boolean LII(LiL1 liL1) {
        return this.f32603iii == liL1 || this.f18599ilILI == liL1 || this.f18595IlL == liL1;
    }

    public ILL LIlLi() {
        ILL ill = this.f32590I1LI11;
        if (ill != null) {
            return ill;
        }
        C3742il c3742il = this.f18611lILiL;
        if (c3742il != this) {
            ILL illLIlLi = c3742il.LIlLi();
            this.f32590I1LI11 = illLIlLi;
            return illLIlLi;
        }
        ILL illII = this.f18592ILi ? iI(TypeConstants.f32538i1IlIiLI) : null;
        if (illII == null) {
            illII = this.f18608Li;
        }
        this.f32590I1LI11 = illII;
        return illII;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public I1I m14917LIl(char[][] cArr, ILL ill) {
        ILL illII;
        LiL1 liL1M14743LIl;
        C3742il c3742il = this.f18611lILiL;
        if (c3742il != this) {
            return c3742il.m14917LIl(cArr, ill);
        }
        InterfaceC1119 interfaceC1119 = this.f32594LIL;
        if (interfaceC1119 instanceof IModuleAwareNameEnvironment) {
            IModuleAwareNameEnvironment iModuleAwareNameEnvironment = (IModuleAwareNameEnvironment) interfaceC1119;
            int length = cArr.length;
            for (int i = length; i > 0; i--) {
                char[][] cArrM1953LlLiLL = p046LIIi.ILil.m1953LlLiLL(cArr, 0, i);
                char[][] cArrMo2819lIlii = iModuleAwareNameEnvironment.mo2819lIlii(cArrM1953LlLiLL, ILL.f18377I);
                if (cArrMo2819lIlii != null) {
                    LiL1 liL1 = null;
                    for (char[] cArr2 : cArrMo2819lIlii) {
                        if (cArr2 != ILL.f32415I1I1LL1 && (illII = iI(cArr2)) != null && (liL1M14743LIl = illII.m14743LIl(cArrM1953LlLiLL)) != null && liL1M14743LIl.Lil()) {
                            if (ill.llI(liL1M14743LIl)) {
                                return null;
                            }
                            liL1 = liL1M14743LIl;
                        }
                    }
                    if (liL1 == null) {
                        return null;
                    }
                    if (i < length) {
                        AbstractC3741ILl abstractC3741ILlMo683ill = liL1.mo683ill(cArr[i], liL1.f21610iLl);
                        if (Ll1.IL1Iii(abstractC3741ILlMo683ill) && abstractC3741ILlMo683ill.Lil()) {
                            return new IillIi(cArr, abstractC3741ILlMo683ill, 30);
                        }
                    }
                    return new lI1I1(cArrM1953LlLiLL, 30, this);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public lIiI m14918LIll(AbstractC3741ILl abstractC3741ILl, Lil[] lilArr, AbstractC3741ILl abstractC3741ILl2) {
        Il1iLLi.ILil[] iLilArr = abstractC3741ILl.f18425II;
        return iLilArr != I1I.f18364Ill ? this.f18601iI1II.LlLI1((AbstractC3741ILl) abstractC3741ILl.mo577iL11ll(), lilArr, abstractC3741ILl2, iLilArr) : this.f18601iI1II.Lil(abstractC3741ILl, lilArr, abstractC3741ILl2);
    }

    public iIi1 LL1IL(IliLL1i iliLL1i, AbstractC3741ILl abstractC3741ILl, int i, int i2, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, int i3) {
        return this.f18601iI1II.ILL(iliLL1i, abstractC3741ILl, i, i2, iL1Iii, i3);
    }

    public IliLL1i LLL(AbstractC3741ILl abstractC3741ILl, int i, Lil lil, Lil[] lilArr, int i2) {
        Il1iLLi.ILil[] iLilArr;
        return (abstractC3741ILl == null || (iLilArr = abstractC3741ILl.f18425II) == I1I.f18364Ill) ? this.f18601iI1II.iIlLiL(abstractC3741ILl, i, lil, lilArr, i2) : this.f18601iI1II.I11li1((AbstractC3741ILl) abstractC3741ILl.mo577iL11ll(), i, lil, lilArr, i2, iLilArr);
    }

    public AbstractC3741ILl Liil1L1l(char[] cArr, int i, int i2, boolean z, char[][][] cArr2) {
        return LL(cArr, i, i2, z, cArr2, IIi.f32384ILil);
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public iil1 m14919LlIl(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2) {
        Il1iLLi.ILil[] iLilArr = abstractC3741ILl.f18425II;
        return iLilArr != I1I.f18364Ill ? this.f18601iI1II.mo542lIlii((AbstractC3741ILl) abstractC3741ILl.mo577iL11ll(), abstractC3741ILl2, iLilArr) : this.f18601iI1II.mo543llL1ii(abstractC3741ILl, abstractC3741ILl2);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m14921Ll1(L11I l11i, boolean z) {
        C1189lL c1189lL = l11i.f32303LIL;
        if (c1189lL == null) {
            return;
        }
        C3742il c3742il = this.f18611lILiL;
        L11I l11i2 = c3742il.f18606ILlLl;
        c3742il.f18606ILlLl = l11i;
        c1189lL.IlILI();
        l11i.f32303LIL.illl();
        l11i.f32303LIL.m936IlLLl();
        if (z) {
            l11i.f32303LIL.m940iIli1();
        }
        c3742il.f18606ILlLl = l11i2;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final AbstractC3741ILl m14923L11I(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2, ILL ill) {
        if (abstractC3741ILl == null) {
            return abstractC3741ILl2;
        }
        if (abstractC3741ILl2 != null) {
            LiL1 liL1 = abstractC3741ILl.f18399lll;
            if (liL1 == null || !ill.llI(liL1)) {
                return abstractC3741ILl2;
            }
            LiL1 liL12 = abstractC3741ILl2.f18399lll;
            if (liL12 != null && ill.llI(liL12) && abstractC3741ILl != abstractC3741ILl2) {
                return new IillIi(abstractC3741ILl.f32435l1, abstractC3741ILl, 3);
            }
        }
        return abstractC3741ILl;
    }

    public ILL iI(char[] cArr) {
        C3742il c3742il = this.f18611lILiL;
        if (c3742il != this) {
            return c3742il.iI(cArr);
        }
        if (cArr == null || cArr == ILL.f32416IiIllLI || p046LIIi.ILil.I11li1(cArr, ILL.f18378l)) {
            return this.f18608Li;
        }
        ILL illIL1Iii = this.f18602lilIL.IL1Iii(cArr);
        if (illIL1Iii == null) {
            if (!this.f18592ILi) {
                return this.f18608Li;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.env.l lVarMo2815Ll1 = ((IModuleAwareNameEnvironment) this.f32594LIL).mo2815Ll1(cArr);
            if (lVarMo2815Ll1 != null) {
                this.f18609Lii.mo1634IL(lVarMo2815Ll1, this);
                return this.f18611lILiL.f18602lilIL.IL1Iii(cArr);
            }
        }
        return illIL1Iii;
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public I1L11L m14925iI1L1Ll(Il1iLLi.l lVar, Lil lil) {
        boolean z;
        int i;
        String str = new String(lVar.f360ILlLl);
        Il1iLLi.l[] lVarArr = (Il1iLLi.l[]) this.f32607l1LIiIl.ILil(str);
        Lil[] lilArr = lVar.f21547LLl;
        if (lVarArr != null) {
            int length = lVarArr.length;
            i = 0;
            while (i < length) {
                Il1iLLi.l lVar2 = lVarArr[i];
                if (lVar2 == null) {
                    break;
                }
                if (lVar2.m821iliiL(lilArr, lil)) {
                    return lVar2;
                }
                i++;
            }
            z = true;
        } else {
            lVarArr = new Il1iLLi.l[5];
            this.f32607l1LIiIl.Ilil(str, lVarArr);
            z = false;
            i = 0;
        }
        int length2 = lVarArr.length;
        if (z && i == length2) {
            Il1iLLi.l[] lVarArr2 = new Il1iLLi.l[length2 * 2];
            System.arraycopy(lVarArr, 0, lVarArr2, 0, length2);
            this.f32607l1LIiIl.Ilil(str, lVarArr2);
            lVarArr = lVarArr2;
        }
        Il1iLLi.l lVar3 = new Il1iLLi.l(lVar.mo503iILiiLl(), lil, lilArr);
        lVarArr[i] = lVar3;
        return lVar3;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public IliLL1i m14926iI1iI(AbstractC3741ILl abstractC3741ILl, int i, Lil lil, Lil[] lilArr, int i2, Il1iLLi.ILil[] iLilArr) {
        return this.f18601iI1II.I11li1(abstractC3741ILl, i, lil, lilArr, i2, iLilArr);
    }

    public AbstractC3741ILl[] iIi1(AbstractC3741ILl[] abstractC3741ILlArr, boolean z, boolean z2) {
        if (abstractC3741ILlArr == null) {
            return null;
        }
        int length = abstractC3741ILlArr.length;
        AbstractC3741ILl[] abstractC3741ILlArr2 = abstractC3741ILlArr;
        for (int i = 0; i < length; i++) {
            AbstractC3741ILl abstractC3741ILl = abstractC3741ILlArr[i];
            AbstractC3741ILl abstractC3741ILl2 = (AbstractC3741ILl) m14942lIlii(z ? abstractC3741ILl.mo569I1L11L() : abstractC3741ILl, z2);
            if (Lil.lIlIl(abstractC3741ILl2, abstractC3741ILl)) {
                if (abstractC3741ILlArr2 == abstractC3741ILlArr) {
                    abstractC3741ILlArr2 = new AbstractC3741ILl[length];
                    System.arraycopy(abstractC3741ILlArr, 0, abstractC3741ILlArr2, 0, i);
                }
                abstractC3741ILlArr2[i] = abstractC3741ILl2;
            } else if (abstractC3741ILlArr2 != abstractC3741ILlArr) {
                abstractC3741ILlArr2[i] = abstractC3741ILl;
            }
        }
        return abstractC3741ILlArr2;
    }

    public Lil[] iIilII1(Lil lil) {
        return this.f18601iI1II.mo540iILLL1(lil);
    }

    public void iIlL1() {
        C3742il c3742il = this.f18611lILiL;
        if (c3742il != this) {
            c3742il.iIlL1();
            return;
        }
        this.f32606l11IL = 0;
        this.f18602lilIL = new iILLL1();
        ILL.IL1Iii iL1Iii = new ILL.IL1Iii(this);
        this.f18608Li = iL1Iii;
        this.f32609liliiL1 = iL1Iii;
        this.f32590I1LI11 = null;
        this.f32593LIIiL = new C1(this);
        this.f32591ILiL = null;
        this.f32598LlIILI = new LlIII.ILL();
        this.f32604ilIlIiI = new HashMap(3);
        this.f32596Ll = null;
        this.f32597Ll11LL11 = new l(3);
        this.f32607l1LIiIl = new l(3);
        this.f18603lIliI = null;
        this.f18610i1iIiI = null;
        this.f32608lili = new HashSet();
        int length = this.f32595LLl.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f18591I1l = -1;
                this.f32602ii1IlLLL = -1;
                this.f18606ILlLl = null;
                this.f18605I1IlL.m1345IL();
                this.f18601iI1II.I11L();
                return;
            }
            this.f32595LLl[length] = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x006c, code lost:
    
        r2 = r2.mo764lliiI1();
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bd  */
    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m14928iI1LI(Il1iLLi.Li1IL1 r18, org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] r19, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl r20, char[][][] r21, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi r22) {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il.m14928iI1LI(Il1iLLi.Li1丨IL1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[], org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l, char[][][], org.greenrobot.eclipse.jdt.internal.compiler.env.I丨Ii):org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m14929iILLL1(L11I l11i, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        C1189lL c1189lL;
        L1iI1 l1iI1 = l11i.f32307LlIILI;
        if (l1iI1 != null) {
            char[] cArr = l1iI1.f17872II;
            c1189lL = new C1189lL(l11i, this.f18600i1i);
            l11i.f32307LlIILI.LiL1(new Li1l(cArr, c1189lL, this.f18611lILiL));
        } else {
            ILL illLI11 = l11i.LI11(this);
            c1189lL = new C1189lL(l11i, illLI11 != null ? illLI11.f18379Il1Ll1 : this);
        }
        c1189lL.IliI(iL1Iii);
        C3742il c3742il = this.f18611lILiL;
        L11I[] l11iArr = c3742il.f32595LLl;
        int length = l11iArr.length;
        int i = c3742il.f18591I1l + 1;
        c3742il.f18591I1l = i;
        if (i >= length) {
            L11I[] l11iArr2 = new L11I[length * 2];
            c3742il.f32595LLl = l11iArr2;
            System.arraycopy(l11iArr, 0, l11iArr2, 0, length);
        }
        c3742il.f32595LLl[c3742il.f18591I1l] = l11i;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public char[][] m14930iILilI() {
        return this.f18600i1i.f19131i11i;
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public boolean m14931iLiLI() {
        return this.f18601iI1II.mo546lL();
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public char[][] m14932iiIIi11() {
        return this.f18600i1i.f32958I1;
    }

    public AbstractC3741ILl ill1LI1l(char[][] cArr, ILL ill, AbstractC1188ili abstractC1188ili) {
        if (this.f32609liliiL1 != ill) {
            return ill.f18379Il1Ll1.ill1LI1l(cArr, ill, abstractC1188ili);
        }
        AbstractC3741ILl abstractC3741ILlM14927iIl1il = m14927iIl1il(cArr, ill);
        if (abstractC3741ILlM14927iIl1il != null) {
            return abstractC3741ILlM14927iIl1il;
        }
        this.f18596Ill.lI1(cArr, abstractC1188ili == null ? this.f18611lILiL.f18606ILlLl : abstractC1188ili.Li(), this.f18607II);
        return llI(null, cArr);
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public lIiI m14935ill(AbstractC3741ILl abstractC3741ILl, Lil[] lilArr, AbstractC3741ILl abstractC3741ILl2, Il1iLLi.ILil[] iLilArr) {
        return this.f18601iI1II.LlLI1(abstractC3741ILl, lilArr, abstractC3741ILl2, iLilArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m14936i1I1I1l(char[] r11, int r12, int r13, boolean r14, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r15, char[][][] r16, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi r17) {
        /*
            r10 = this;
            r5 = r16
            r0 = 0
            r6 = r0
        L4:
            char r1 = r11[r12]
            r2 = 91
            if (r1 == r2) goto Lab
            r1 = 0
            r2 = 1
            if (r6 <= 0) goto L34
            org.greenrobot.eclipse.jdt.internal.compiler.env.I丨Ii r3 = org.greenrobot.eclipse.jdt.internal.compiler.env.IIi.f32384ILil
            r4 = r17
            if (r4 == r3) goto L36
            r3 = r0
            r7 = r1
        L16:
            if (r3 < r6) goto L1b
            r8 = r7
        L19:
            r7 = r4
            goto L38
        L1b:
            org.greenrobot.eclipse.jdt.internal.compiler.env.L丨1丨1丨I[] r8 = r4.mo2547ILl(r0, r2)
            Il1iLLi.ILil[] r8 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding.m14715il(r8, r10, r5)
            Il1iLLi.ILil[] r9 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill
            if (r8 == r9) goto L2d
            if (r7 != 0) goto L2b
            Il1iLLi.ILil[][] r7 = new Il1iLLi.ILil[r6][]
        L2b:
            r7[r3] = r8
        L2d:
            org.greenrobot.eclipse.jdt.internal.compiler.env.I丨Ii r4 = r4.mo2550Ll1()
            int r3 = r3 + 1
            goto L16
        L34:
            r4 = r17
        L36:
            r8 = r1
            goto L19
        L38:
            r0 = -1
            if (r13 != r0) goto L3f
            int r0 = r11.length
            int r0 = r0 - r2
            r3 = r0
            goto L40
        L3f:
            r3 = r13
        L40:
            if (r12 != r3) goto L81
            char r0 = r11[r12]
            r2 = 70
            if (r0 == r2) goto L7e
            r2 = 83
            if (r0 == r2) goto L7b
            r2 = 86
            if (r0 == r2) goto L78
            r2 = 90
            if (r0 == r2) goto L75
            r2 = 73
            if (r0 == r2) goto L72
            r2 = 74
            if (r0 == r2) goto L6f
            switch(r0) {
                case 66: goto L6c;
                case 67: goto L69;
                case 68: goto L66;
                default: goto L5f;
            }
        L5f:
            丨L丨I.LlLI1 r0 = r10.f18596Ill
            r0.m16058iLI(r15, r11, r12)
        L64:
            r9 = r5
            goto L8a
        L66:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32460iii
            goto L64
        L69:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32455Il1
            goto L64
        L6c:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18422i1iIiI
            goto L64
        L6f:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32459iLl
            goto L64
        L72:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll
            goto L64
        L75:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18420IlL
            goto L64
        L78:
            Il1iLLi.LIIl丨丨L r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1
            goto L64
        L7b:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32461lili
            goto L64
        L7e:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18421ilILI
            goto L64
        L81:
            int r2 = r2 + r12
            r0 = r10
            r1 = r11
            r4 = r14
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r1 = r0.Liil1L1l(r1, r2, r3, r4, r5)
            goto L64
        L8a:
            if (r14 == 0) goto L95
            if (r6 != 0) goto L8f
            return r1
        L8f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            r11.<init>()
            throw r11
        L95:
            org.greenrobot.eclipse.jdt.internal.compiler.env.I丨Ii r11 = org.greenrobot.eclipse.jdt.internal.compiler.env.IIi.f32384ILil
            if (r7 == r11) goto L9d
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r1 = r10.I1I(r1, r7, r9)
        L9d:
            if (r6 == 0) goto Laa
            Il1iLLi.丨丨l丨1L r11 = r10.f18601iI1II
            Il1iLLi.ILil[] r12 = Il1iLLi.IL1Iii.m536l(r8)
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii r11 = r11.mo545il(r1, r6, r12)
            return r11
        Laa:
            return r1
        Lab:
            r4 = r17
            r9 = r5
            int r12 = r12 + 1
            int r6 = r6 + 1
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il.m14936i1I1I1l(char[], int, int, boolean, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, char[][][], org.greenrobot.eclipse.jdt.internal.compiler.env.I丨Ii):org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil");
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public Lil m14937iILiiLl(Li1IL1 li1IL1, LlLI1[] llLI1Arr, AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2, int i, char[][][] cArr, IIi iIi) {
        char[] cArr2 = li1IL1.f21604IL1Iii;
        int i2 = li1IL1.f21605ILil;
        char c = cArr2[i2];
        if (c == '*') {
            li1IL1.f21605ILil = i2 + 1;
            return this.f18601iI1II.I11li1(abstractC3741ILl2, i, null, null, 0, BinaryTypeBinding.m14715il(iIi.mo2547ILl(-1, false), this, cArr));
        }
        if (c == '+') {
            li1IL1.f21605ILil = i2 + 1;
            return this.f18601iI1II.I11li1(abstractC3741ILl2, i, m14928iI1LI(li1IL1, llLI1Arr, abstractC3741ILl, cArr, iIi.mo2549IiL()), null, 1, BinaryTypeBinding.m14715il(iIi.mo2547ILl(-1, false), this, cArr));
        }
        if (c != '-') {
            return m14928iI1LI(li1IL1, llLI1Arr, abstractC3741ILl, cArr, iIi);
        }
        li1IL1.f21605ILil = i2 + 1;
        return this.f18601iI1II.I11li1(abstractC3741ILl2, i, m14928iI1LI(li1IL1, llLI1Arr, abstractC3741ILl, cArr, iIi.mo2549IiL()), null, 2, BinaryTypeBinding.m14715il(iIi.mo2547ILl(-1, false), this, cArr));
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public Ll1 m14938l1IIi1(I1L11L i1l11l, iil1 iil1Var) {
        boolean z;
        int i;
        Ll1[] ll1Arr = (Ll1[]) this.f32597Ll11LL11.ILil(i1l11l);
        if (ll1Arr != null) {
            int length = ll1Arr.length;
            i = 0;
            while (i < length) {
                Ll1 ll1 = ll1Arr[i];
                if (ll1 == null) {
                    break;
                }
                if (ll1.f18434IIiI) {
                    if (ll1.f21552lili == (iil1Var == null ? i1l11l.f21552lili : iil1Var)) {
                        return ll1;
                    }
                }
                i++;
            }
            z = true;
        } else {
            ll1Arr = new Ll1[5];
            this.f32597Ll11LL11.Ilil(i1l11l, ll1Arr);
            z = false;
            i = 0;
        }
        int length2 = ll1Arr.length;
        if (z && i == length2) {
            Ll1[] ll1Arr2 = new Ll1[length2 * 2];
            System.arraycopy(ll1Arr, 0, ll1Arr2, 0, length2);
            this.f32597Ll11LL11.Ilil(i1l11l, ll1Arr2);
            ll1Arr = ll1Arr2;
        }
        Ll1 ll12 = new Ll1(i1l11l, iil1Var, this);
        ll1Arr[i] = ll12;
        return ll12;
    }

    public AbstractC3741ILl lI1I1(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2) {
        return (abstractC3741ILl2 == null || (!abstractC3741ILl2.iIlL1() && !abstractC3741ILl2.m14851IL11L()) || abstractC3741ILl.mo14788llI11I()) ? abstractC3741ILl : m14918LIll(abstractC3741ILl, null, abstractC3741ILl2);
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public LiL1 m14939lIIiIlL(char[] cArr) {
        if (this.f18592ILi) {
            return this.f32609liliiL1.i1(cArr);
        }
        LiL1 liL1LL = lL(cArr);
        if (liL1LL != null) {
            if (liL1LL == f32588I1iIi) {
                return null;
            }
            return liL1LL;
        }
        if (!this.f32594LIL.mo2813IL(null, cArr)) {
            this.f32598LlIILI.ILil(cArr, f32588I1iIi);
            return null;
        }
        LlIII.ILL ill = this.f32598LlIILI;
        C1 c1M14752ill = this.f32609liliiL1.m14752ill(cArr);
        ill.ILil(cArr, c1M14752ill);
        return c1M14752ill;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Lil m14940lIiI(Lil lil) {
        int i = lil.f18423lilIL;
        if (i == 2) {
            char[][] cArr = TypeConstants.f32522Li;
            AbstractC3741ILl abstractC3741ILlM14927iIl1il = m14927iIl1il(cArr, LIlLi());
            return abstractC3741ILlM14927iIl1il != null ? abstractC3741ILlM14927iIl1il : new IillIi(cArr, null, 1);
        }
        if (i == 3) {
            char[][] cArr2 = TypeConstants.f32534Lli;
            AbstractC3741ILl abstractC3741ILlM14927iIl1il2 = m14927iIl1il(cArr2, LIlLi());
            return abstractC3741ILlM14927iIl1il2 != null ? abstractC3741ILlM14927iIl1il2 : new IillIi(cArr2, null, 1);
        }
        if (i == 4) {
            char[][] cArr3 = TypeConstants.f18539IiIi;
            AbstractC3741ILl abstractC3741ILlM14927iIl1il3 = m14927iIl1il(cArr3, LIlLi());
            return abstractC3741ILlM14927iIl1il3 != null ? abstractC3741ILlM14927iIl1il3 : new IillIi(cArr3, null, 1);
        }
        if (i == 5) {
            char[][] cArr4 = TypeConstants.f18575Lii;
            AbstractC3741ILl abstractC3741ILlM14927iIl1il4 = m14927iIl1il(cArr4, LIlLi());
            return abstractC3741ILlM14927iIl1il4 != null ? abstractC3741ILlM14927iIl1il4 : new IillIi(cArr4, null, 1);
        }
        switch (i) {
            case 7:
                char[][] cArr5 = TypeConstants.f18454IliLL1i;
                AbstractC3741ILl abstractC3741ILlM14927iIl1il5 = m14927iIl1il(cArr5, LIlLi());
                return abstractC3741ILlM14927iIl1il5 != null ? abstractC3741ILlM14927iIl1il5 : new IillIi(cArr5, null, 1);
            case 8:
                char[][] cArr6 = TypeConstants.f18508i1lL1l;
                AbstractC3741ILl abstractC3741ILlM14927iIl1il6 = m14927iIl1il(cArr6, LIlLi());
                return abstractC3741ILlM14927iIl1il6 != null ? abstractC3741ILlM14927iIl1il6 : new IillIi(cArr6, null, 1);
            case 9:
                char[][] cArr7 = TypeConstants.f18542L;
                AbstractC3741ILl abstractC3741ILlM14927iIl1il7 = m14927iIl1il(cArr7, LIlLi());
                return abstractC3741ILlM14927iIl1il7 != null ? abstractC3741ILlM14927iIl1il7 : new IillIi(cArr7, null, 1);
            case 10:
                char[][] cArr8 = TypeConstants.f18467LIIlL;
                AbstractC3741ILl abstractC3741ILlM14927iIl1il8 = m14927iIl1il(cArr8, LIlLi());
                return abstractC3741ILlM14927iIl1il8 != null ? abstractC3741ILlM14927iIl1il8 : new IillIi(cArr8, null, 1);
            default:
                switch (i) {
                    case 26:
                        return Lil.f18422i1iIiI;
                    case 27:
                        return Lil.f32461lili;
                    case 28:
                        return Lil.f32455Il1;
                    case 29:
                        return Lil.f32457Ll;
                    case 30:
                        return Lil.f32459iLl;
                    case 31:
                        return Lil.f18421ilILI;
                    case 32:
                        return Lil.f32460iii;
                    case 33:
                        return Lil.f18420IlL;
                    default:
                        int iMo507llL1ii = lil.mo507llL1ii();
                        if (iMo507llL1ii == 516 || iMo507llL1ii == 4100 || iMo507llL1ii == 8196 || iMo507llL1ii == 32772) {
                            switch (lil.mo569I1L11L().f18423lilIL) {
                                case 26:
                                    return Lil.f18422i1iIiI;
                                case 27:
                                    return Lil.f32461lili;
                                case 28:
                                    return Lil.f32455Il1;
                                case 29:
                                    return Lil.f32457Ll;
                                case 30:
                                    return Lil.f32459iLl;
                                case 31:
                                    return Lil.f18421ilILI;
                                case 32:
                                    return Lil.f32460iii;
                                case 33:
                                    return Lil.f18420IlL;
                            }
                        }
                        if (iMo507llL1ii == 65540) {
                            return ((ILI1Ll) lil).i1iL1();
                        }
                        return lil;
                }
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public BinaryTypeBinding m14941lIII(org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, LiL1 liL1, boolean z, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        C3742il c3742il = liL1.f21609Ll;
        if (this != c3742il) {
            return c3742il.m14941lIII(lil, liL1, z, iL1Iii);
        }
        BinaryTypeBinding binaryTypeBinding = new BinaryTypeBinding(liL1, lil, this);
        AbstractC3741ILl abstractC3741ILlM693 = liL1.m693(binaryTypeBinding.f32435l1[r1.length - 1]);
        if (abstractC3741ILlM693 != null && !abstractC3741ILlM693.mo837iLI()) {
            if (abstractC3741ILlM693.m14775iIi()) {
                return (BinaryTypeBinding) abstractC3741ILlM693;
            }
            return null;
        }
        liL1.m6921(binaryTypeBinding);
        m14950ILI(binaryTypeBinding, iL1Iii);
        binaryTypeBinding.Ll11(lil, z);
        return binaryTypeBinding;
    }

    public LiL1 lL(char[] cArr) {
        return this.f32598LlIILI.IL1Iii(cArr);
    }

    public void lLIL1(IlL1ll1 ilL1ll1, AbstractC3741ILl abstractC3741ILl) {
        this.f18601iI1II.llliI(ilL1ll1, abstractC3741ILl);
    }

    public iIilII1 li() {
        if (this.f32596Ll == null) {
            this.f32596Ll = m14951IillIi();
        }
        return this.f32596Ll;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public AbstractC3741ILl m14943llL1ii(AbstractC3741ILl abstractC3741ILl) {
        AbstractC3741ILl abstractC3741ILlM14943llL1ii;
        boolean zLIlIl;
        if (abstractC3741ILl == null) {
            return abstractC3741ILl;
        }
        boolean zMo646l = abstractC3741ILl.mo646l();
        if (!zMo646l && !abstractC3741ILl.m14772LI1l()) {
            return abstractC3741ILl;
        }
        AbstractC3741ILl abstractC3741ILlMo764lliiI1 = abstractC3741ILl.mo764lliiI1();
        if (abstractC3741ILlMo764lliiI1 == null || !abstractC3741ILl.m14772LI1l()) {
            abstractC3741ILlM14943llL1ii = abstractC3741ILlMo764lliiI1;
            zLIlIl = zMo646l;
        } else {
            abstractC3741ILlM14943llL1ii = m14943llL1ii(abstractC3741ILlMo764lliiI1);
            zLIlIl = Lil.lIlIl(abstractC3741ILlMo764lliiI1, abstractC3741ILlM14943llL1ii) | zMo646l;
        }
        if (zLIlIl) {
            return m14918LIll(abstractC3741ILl, zMo646l ? abstractC3741ILl.mo636iiLL() : null, abstractC3741ILlM14943llL1ii);
        }
        return abstractC3741ILl;
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public final void m14944l() {
        IL il2 = this.f18600i1i;
        il2.f19120i1I1I1l = Boolean.FALSE;
        if (!il2.f19117iiIIi11 || il2.f19134il < 3407872) {
            return;
        }
        boolean z = this.f32601iLl;
        this.f32601iLl = true;
        try {
            Il1iLLi.ILil iLil = this.f18593Il1Ll1;
            AbstractC3741ILl abstractC3741ILlMo568lLi1LL = iLil != null ? iLil.mo568lLi1LL() : m14927iIl1il(L1iI1(), this.f18608Li);
            Il1iLLi.ILil iLil2 = this.f32600iIiII;
            AbstractC3741ILl abstractC3741ILlMo568lLi1LL2 = iLil2 != null ? iLil2.mo568lLi1LL() : m14927iIl1il(m14932iiIIi11(), this.f18608Li);
            this.f32601iLl = z;
            if ((abstractC3741ILlMo568lLi1LL == null && abstractC3741ILlMo568lLi1LL2 == null) || abstractC3741ILlMo568lLi1LL == null || abstractC3741ILlMo568lLi1LL2 == null) {
                return;
            }
            long jMo490L11I = abstractC3741ILlMo568lLi1LL.mo490L11I() & 9007199254740992L;
            if (jMo490L11I == (9007199254740992L & abstractC3741ILlMo568lLi1LL2.mo490L11I()) && jMo490L11I != 0) {
                this.f18600i1i.f19120i1I1I1l = Boolean.TRUE;
            }
        } catch (Throwable th) {
            this.f32601iLl = z;
            throw th;
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii m14947li11(Lil lil) {
        return (org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii) this.f32604ilIlIiI.get(lil);
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public boolean m149491iIl(char[] cArr) {
        ArrayList arrayList = this.f18610i1iIiI;
        int size = arrayList == null ? 0 : arrayList.size();
        do {
            size--;
            if (size < 0) {
                return false;
            }
        } while (!p046LIIi.ILil.I11li1(((i1) this.f18610i1iIiI.get(size)).f32434iIL, cArr));
        return true;
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public void m14950ILI(AbstractC3741ILl abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        if (iL1Iii == null) {
            return;
        }
        abstractC3741ILl.f18398iLLILi |= 262144;
        this.f32604ilIlIiI.put(abstractC3741ILl, iL1Iii);
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public iIilII1 m14951IillIi() {
        return new C1183li11(this);
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public Il1iLLi.ILil m14952i11i() {
        Il1iLLi.ILil iLil = this.f18593Il1Ll1;
        if (iLil != null) {
            return iLil;
        }
        C3742il c3742il = this.f18611lILiL;
        if (c3742il != this) {
            Il1iLLi.ILil iLilM14952i11i = c3742il.m14952i11i();
            this.f18593Il1Ll1 = iLilM14952i11i;
            return iLilM14952i11i;
        }
        Il1iLLi.ILil iLilM952IiL = this.f18601iI1II.m952IiL(I1IILIIL(this.f18600i1i.f19116iILilI, null), true);
        this.f18593Il1Ll1 = iLilM952IiL;
        return iLilM952IiL;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public AbstractC3741ILl m14953i11LL(char[][] cArr) {
        return m14927iIl1il(cArr, this.f18608Li);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m14955il() {
        C3742il c3742il = this.f18611lILiL;
        if (this != c3742il) {
            c3742il.m14955il();
            return;
        }
        this.f32606l11IL = 1;
        for (int i = this.f32602ii1IlLLL + 1; i <= this.f18591I1l; i++) {
            L11I l11i = this.f32595LLl[i];
            this.f18606ILlLl = l11i;
            l11i.f32303LIL.IlILI();
        }
        this.f32606l11IL = 2;
        for (int i2 = this.f32602ii1IlLLL + 1; i2 <= this.f18591I1l; i2++) {
            L11I l11i2 = this.f32595LLl[i2];
            this.f18606ILlLl = l11i2;
            l11i2.f32303LIL.illl();
        }
        this.f32606l11IL = 3;
        int i3 = this.f32602ii1IlLLL + 1;
        while (true) {
            int i4 = this.f18591I1l;
            if (i3 > i4) {
                this.f32606l11IL = 4;
                this.f32602ii1IlLLL = i4;
                this.f18606ILlLl = null;
                return;
            } else {
                L11I l11i3 = this.f32595LLl[i3];
                this.f18606ILlLl = l11i3;
                C1189lL c1189lL = l11i3.f32303LIL;
                c1189lL.m936IlLLl();
                c1189lL.m940iIli1();
                this.f32595LLl[i3] = null;
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public boolean m14956ili() {
        C3742il c3742il = this.f18611lILiL;
        if (c3742il != this) {
            return c3742il.m14956ili();
        }
        Boolean bool = this.f18600i1i.f19120i1I1I1l;
        if (bool != null) {
            return bool.booleanValue();
        }
        m14944l();
        for (I1L11L i1l11l : this.f32599iIL) {
            int i = p046LIIi.ILil.I11li1(i1l11l.f360ILlLl, TypeConstants.f18469LIl) ? 10 : p046LIIi.ILil.I11li1(i1l11l.f360ILlLl, TypeConstants.f18504ili11) ? 9 : 0;
            if (i != 0) {
                LIiiILi.m606IL11L(i1l11l, i, this);
            }
        }
        this.f32599iIL.clear();
        return this.f18600i1i.f19120i1I1I1l.booleanValue();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii m14958l(Lil lil, int i) {
        return this.f18601iI1II.mo538L11I(lil, i);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public AbstractC3741ILl m14959(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2) {
        return this.f18601iI1II.mo537ILl(abstractC3741ILl, abstractC3741ILl2);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii m149611(Lil lil, int i, Il1iLLi.ILil[] iLilArr) {
        return this.f18601iI1II.mo545il(lil, i, iLilArr);
    }

    public final int I11li1(Lil lil) {
        if (!lil.mo837iLI()) {
            int i = -1;
            while (lil != null) {
                i++;
                if (lil.mo14788llI11I()) {
                    return i;
                }
                lil = lil.mo764lliiI1();
            }
            return i;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m14914IiL(LL ll2, AbstractC1188ili abstractC1188ili) {
        return abstractC1188ili.mo878LL().llI(ll2.f18399lll);
    }

    public final AbstractC3741ILl LiL1(char[][] cArr, boolean z, boolean z2) {
        AbstractC3741ILl abstractC3741ILlI1 = i1(cArr);
        if (abstractC3741ILlI1 == null) {
            LiL1 liL1M14910ILl = m14910ILl(cArr, false);
            if (this.f18592ILi) {
                abstractC3741ILlI1 = liL1M14910ILl.m693(cArr[cArr.length - 1]);
            }
            if (abstractC3741ILlI1 == null) {
                abstractC3741ILlI1 = new IlL1ll1(cArr, liL1M14910ILl);
                if (z2) {
                    abstractC3741ILlI1.f18424ILlLl |= 128;
                }
                liL1M14910ILl.m6921(abstractC3741ILlI1);
            }
        }
        if (abstractC3741ILlI1 == f18590lLILiL) {
            if (!z2) {
                this.f18596Ill.lI1(cArr, this.f18611lILiL.f18606ILlLl, this.f18607II);
            }
            return llI(null, cArr);
        }
        if (!z) {
            return (AbstractC3741ILl) iIlLiL(abstractC3741ILlI1);
        }
        return abstractC3741ILlI1;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final ILL m14920LlLiLL(LIll lIll) {
        String str;
        char[] cArrM14700lIiI = lIll.m14700lIiI();
        if (cArrM14700lIiI != null) {
            if (this.f18592ILi && cArrM14700lIiI != ILL.f32416IiIllLI) {
                ILL illIL1Iii = this.f18602lilIL.IL1Iii(cArrM14700lIiI);
                if (illIL1Iii == null) {
                    InterfaceC1119 interfaceC1119 = this.f32594LIL;
                    if (interfaceC1119 instanceof IModuleAwareNameEnvironment) {
                        org.greenrobot.eclipse.jdt.internal.compiler.env.l lVarMo2815Ll1 = ((IModuleAwareNameEnvironment) interfaceC1119).mo2815Ll1(cArrM14700lIiI);
                        try {
                            this.f18609Lii.mo1634IL(lVarMo2815Ll1, this);
                            return this.f18602lilIL.IL1Iii(cArrM14700lIiI);
                        } catch (NullPointerException e) {
                            PrintStream printStream = System.err;
                            StringBuilder sb = new StringBuilder("Bug 529367: moduleName: ");
                            sb.append(new String(cArrM14700lIiI));
                            sb.append("iModule null");
                            if (lVarMo2815Ll1 == null) {
                                str = "true";
                            } else {
                                str = TJAdUnitConstants.String.FALSE;
                            }
                            sb.append(str);
                            printStream.println(sb.toString());
                            throw e;
                        }
                    }
                }
                return illIL1Iii;
            }
            return this.f18608Li;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl i1(char[][] r6) {
        /*
            r5 = this;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r0 = r5.m14934ili11(r6)
            if (r0 != 0) goto L40
            boolean r1 = r5.f18592ILi
            if (r1 == 0) goto L40
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL r1 = r5.f32609liliiL1
            boolean r1 = r1.I1()
            if (r1 != 0) goto L1e
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL r1 = r5.f32609liliiL1
            boolean r2 = r1.f18386lll
            if (r2 == 0) goto L19
            goto L1e
        L19:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] r1 = r1.mo665LlIl()
            goto L24
        L1e:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r1 = r5.f18611lILiL
            LlIII.iI丨LLL1 r1 = r1.f18602lilIL
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] r1 = r1.f23161ILil
        L24:
            int r2 = r1.length
            r3 = 0
        L26:
            if (r3 < r2) goto L29
            return r0
        L29:
            r4 = r1[r3]
            if (r4 != 0) goto L2e
            goto L3d
        L2e:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r0 = r4.f18379Il1Ll1
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r0 = r0.m14934ili11(r6)
            if (r0 == 0) goto L3d
            boolean r4 = r0.Lil()
            if (r4 == 0) goto L3d
            return r0
        L3d:
            int r3 = r3 + 1
            goto L26
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il.i1(char[][]):org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil iIlLiL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r7) {
        /*
            r6 = this;
            int r0 = r7.mo507llL1ii()
            r1 = 68
            r2 = 0
            r3 = 132(0x84, float:1.85E-43)
            r4 = 1
            if (r0 == r1) goto L27
            if (r0 == r3) goto L92
            r1 = 516(0x204, float:7.23E-43)
            if (r0 == r1) goto L92
            r1 = 1028(0x404, float:1.44E-42)
            if (r0 == r1) goto L92
            r1 = 4100(0x1004, float:5.745E-42)
            if (r0 == r1) goto L92
            r1 = 8196(0x2004, float:1.1485E-41)
            if (r0 == r1) goto L92
            int r0 = r7.f18423lilIL
            if (r0 != r4) goto L24
            goto L92
        L24:
            r1 = r7
            r0 = r2
            goto L2f
        L27:
            int r0 = r7.mo14733L11()
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r1 = r7.IL1()
        L2f:
            int r5 = r1.mo507llL1ii()
            if (r5 == r3) goto L92
            r3 = 260(0x104, float:3.64E-43)
            if (r5 == r3) goto L40
            r3 = 2052(0x804, float:2.875E-42)
            if (r5 == r3) goto L3e
            goto L4b
        L3e:
            r2 = r4
            goto L4b
        L40:
            r2 = r1
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIi丨I r2 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI) r2
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r2 = r2.ilii()
            boolean r2 = r2.mo646l()
        L4b:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r3 = r1.mo764lliiI1()
            if (r3 != 0) goto L5f
            if (r2 == 0) goto L83
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r2 = r1.mo569I1L11L()
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r2 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl) r2
            r3 = 0
            Il1iLLi.iil1丨 r2 = r6.m14919LlIl(r2, r3)
            goto L84
        L5f:
            if (r2 != 0) goto L68
            boolean r5 = r1.mo14788llI11I()
            if (r5 == 0) goto L68
            return r1
        L68:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r5 = r6.iIlLiL(r3)
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r5 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl) r5
            boolean r3 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(r5, r3)
            if (r3 == 0) goto L75
            goto L76
        L75:
            r4 = r2
        L76:
            if (r4 == 0) goto L83
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r2 = r1.mo569I1L11L()
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r2 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl) r2
            Il1iLLi.iil1丨 r2 = r6.m14919LlIl(r2, r5)
            goto L84
        L83:
            r2 = r1
        L84:
            boolean r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(r1, r2)
            if (r1 == 0) goto L92
            if (r0 <= 0) goto L91
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii r7 = r6.m14958l(r2, r0)
            return r7
        L91:
            return r2
        L92:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il.iIlLiL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil):org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil");
    }

    public AbstractC3741ILl l1Lll(char[][] cArr, AbstractC1188ili abstractC1188ili) {
        return ill1LI1l(cArr, LIlLi(), abstractC1188ili);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1  */
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m14942lIlii(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il.m14942lIlii(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, boolean):org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil");
    }

    public C3742il(C3742il c3742il, ILL ill) {
        this.f32602ii1IlLLL = -1;
        this.f18591I1l = -1;
        this.f18606ILlLl = null;
        this.f18607II = null;
        this.f32595LLl = new L11I[4];
        this.f32592Il1 = false;
        this.f32601iLl = false;
        this.f32605l1 = null;
        this.f18611lILiL = c3742il;
        this.f18608Li = c3742il.f18608Li;
        this.f32609liliiL1 = ill;
        this.f18609Lii = c3742il.f18609Lii;
        this.f18600i1i = c3742il.f18600i1i;
        this.f18596Ill = c3742il.f18596Ill;
        this.f32593LIIiL = new C1(this);
        this.f32591ILiL = null;
        this.f32594LIL = c3742il.f32594LIL;
        this.f32598LlIILI = new LlIII.ILL();
        this.f32597Ll11LL11 = new l(3);
        this.f32607l1LIiIl = new l(3);
        this.f18610i1iIiI = null;
        this.f32604ilIlIiI = new HashMap(3);
        this.f18605I1IlL = c3742il.f18605I1IlL;
        this.f32608lili = c3742il.f32608lili;
        this.f32599iIL = c3742il.f32599iIL;
        this.f18601iI1II = c3742il.f18601iI1II;
        this.f18592ILi = c3742il.f18592ILi;
    }
}
