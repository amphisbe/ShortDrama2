package org.greenrobot.eclipse.jdt.internal.core;

import iiiL.IL11L;
import iiiL.iILilI;
import iiiL.iiIIi11;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.core.IIi;
import org.greenrobot.eclipse.jdt.core.IIiI;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.i1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IUpdatableModule;
import org.greenrobot.eclipse.jdt.internal.compiler.env.LIll;
import org.greenrobot.eclipse.jdt.internal.compiler.env.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.core.LlLLL;
import org.greenrobot.eclipse.jdt.internal.core.llliI;
import p077Li1.IiL;
import p165lil.InterfaceC1101;
import p18811.IL;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class LlLLL implements IModuleAwareNameEnvironment, p274Il1.IL1Iii {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static /* synthetic */ int[] f18744ILLIi;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Map f18745I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f18746IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public i1 f18747L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f32711LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public lIlii f18748LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public iiIIi11 f18749iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public llliI f18750ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public Map f18751lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.LlLI1[] f18752;

    public LlLLL(lIlii lilii, org.greenrobot.eclipse.jdt.core.LlLI1[] llLI1Arr, boolean z) throws JavaModelException {
        this.f18748LlIl = lilii;
        this.f32711LLL = z;
        this.f18746IIiI = ("ignore".equals(lilii.mo14477LlIl("org.greenrobot.eclipse.jdt.core.compiler.problem.forbiddenReference", true)) && "ignore".equals(lilii.mo14477LlIl("org.greenrobot.eclipse.jdt.core.compiler.problem.discouragedReference", true))) ? false : true;
        this.f18752 = llLI1Arr;
        this.f18750ill = lilii.m15140LI1l(llLI1Arr, z);
        if (IL.m15572llL1ii(lilii.mo14477LlIl("org.greenrobot.eclipse.jdt.core.compiler.compliance", true)) >= 3473408) {
            this.f18751lliiI1 = new HashMap();
        }
        if (IL.m15572llL1ii(lilii.mo14477LlIl("org.greenrobot.eclipse.jdt.core.compiler.compliance", true)) >= 3473408) {
            this.f18749iI1iI = new iiIIi11(lilii);
            if (!z) {
                org.greenrobot.eclipse.jdt.core.Lil[] lilArrLLi = lilii.lLi();
                if (Arrays.stream(lilArrLLi).anyMatch(new Predicate() { // from class: iiiL.i丨ILiiLl
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return ((org.greenrobot.eclipse.jdt.core.Lil) obj).mo14464IL();
                    }
                })) {
                    this.f18749iI1iI.m10476IL(lilii, lilArrLLi);
                }
            }
            for (org.greenrobot.eclipse.jdt.core.Lil lil : lilii.lILi1lLl()) {
                if (!z || !lil.mo14464IL()) {
                    this.f18749iI1iI.m10477lLi1LL(lil);
                }
            }
        }
    }

    public final String I11L(org.greenrobot.eclipse.jdt.core.Lil lil) {
        if (lil == null) {
            return null;
        }
        this.f18748LlIl.L1iI1();
        InterfaceC1101 interfaceC1101LlliI = ClasspathEntry.llliI(lil, null, true);
        if (interfaceC1101LlliI == null) {
            return null;
        }
        return interfaceC1101LlliI.mo13234LLlI1();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119
    public /* synthetic */ LIll I1I(char[][] cArr) {
        return org.greenrobot.eclipse.jdt.internal.compiler.env.LlLLL.ILil(this, cArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119
    public /* synthetic */ LIll IL1Iii(char[] cArr, char[][] cArr2) {
        return org.greenrobot.eclipse.jdt.internal.compiler.env.LlLLL.IL1Iii(this, cArr, cArr2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    /* JADX INFO: renamed from: IL丨丨l */
    public LIll mo2812ILl(char[][] cArr, char[] cArr2) {
        if (cArr == null) {
            return null;
        }
        org.greenrobot.eclipse.jdt.core.LIll[] lIllArrM15112lL = IModuleAwareNameEnvironment.LookupStrategy.get(cArr2) == IModuleAwareNameEnvironment.LookupStrategy.Named ? m15112lL(cArr2) : null;
        int length = cArr.length;
        if (length <= 1) {
            if (length == 0) {
                return null;
            }
            return I11li1(new String(cArr[0]), null, lIllArrM15112lL);
        }
        int i = length - 1;
        char[][] cArr3 = new char[i][];
        System.arraycopy(cArr, 0, cArr3, 0, i);
        return I11li1(new String(cArr[i]), p046LIIi.ILil.m1960iILilI(cArr3), lIllArrM15112lL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119
    /* JADX INFO: renamed from: I丨L */
    public /* synthetic */ boolean mo2813IL(char[][] cArr, char[] cArr2) {
        return org.greenrobot.eclipse.jdt.internal.compiler.env.LlLLL.m14704IL(this, cArr, cArr2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    public LIll Lil(char[] cArr, char[][] cArr2, char[] cArr3) {
        String strM1960iILilI = null;
        if (cArr == null) {
            return null;
        }
        org.greenrobot.eclipse.jdt.core.LIll[] lIllArrM15112lL = IModuleAwareNameEnvironment.LookupStrategy.get(cArr3) == IModuleAwareNameEnvironment.LookupStrategy.Named ? m15112lL(cArr3) : null;
        String str = new String(cArr);
        if (cArr2 != null && cArr2.length != 0) {
            strM1960iILilI = p046LIIi.ILil.m1960iILilI(cArr2);
        }
        return I11li1(str, strM1960iILilI, lIllArrM15112lL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    public /* synthetic */ char[][] iIlLiL(char[][] cArr, char[] cArr2) {
        return org.greenrobot.eclipse.jdt.internal.compiler.env.LlLLL.I1I(this, cArr, cArr2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    /* JADX INFO: renamed from: lIi丨I */
    public boolean mo2817lIiI(char[][] cArr, char[] cArr2, boolean z) {
        org.greenrobot.eclipse.jdt.core.LIll[] lIllArrM15112lL;
        IModuleAwareNameEnvironment.LookupStrategy lookupStrategy = IModuleAwareNameEnvironment.LookupStrategy.get(cArr2);
        int i = m15109lLi1LL()[lookupStrategy.ordinal()];
        if (i == 1) {
            return (this.f18751lliiI1 == null || (lIllArrM15112lL = m15112lL(cArr2)) == null || !this.f18750ill.iIi1(cArr, lIllArrM15112lL)) ? false : true;
        }
        if (i != 2) {
            if (i != 3 && i != 4) {
                throw new IllegalArgumentException("Unexpected LookupStrategy " + lookupStrategy);
            }
            if (this.f18751lliiI1 == null && this.f18750ill.iIi1(cArr, null)) {
                return true;
            }
        }
        for (org.greenrobot.eclipse.jdt.core.LIll lIll : this.f18750ill.f18792ill) {
            org.greenrobot.eclipse.jdt.core.LIll[] lIllArr = {lIll};
            if (lookupStrategy.matches(lIllArr, new Predicate() { // from class: iiiL.ILI1Ll
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return LlLLL.m15107L11I(this.f30198IL1Iii, (org.greenrobot.eclipse.jdt.core.LIll[]) obj);
                }
            }) && this.f18750ill.iIi1(cArr, lIllArr)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    /* JADX INFO: renamed from: lI丨lii */
    public char[][] mo2819lIlii(char[][] cArr, char[] cArr2) {
        org.greenrobot.eclipse.jdt.core.LIll[] lIllArrM15112lL;
        char[] charArray;
        String[] strArr = (String[]) Arrays.stream(cArr).map(new Function() { // from class: iiiL.l丨
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new String((char[]) obj);
            }
        }).toArray(new IntFunction() { // from class: iiiL.丨1丨iIl
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                return LlLLL.m15108iILLL1(i);
            }
        });
        IModuleAwareNameEnvironment.LookupStrategy lookupStrategy = IModuleAwareNameEnvironment.LookupStrategy.get(cArr2);
        int i = m15109lLi1LL()[lookupStrategy.ordinal()];
        if (i == 1) {
            if (this.f18751lliiI1 == null || (lIllArrM15112lL = m15112lL(cArr2)) == null || !this.f18750ill.I11li1(strArr, lIllArrM15112lL)) {
                return null;
            }
            return new char[][]{cArr2};
        }
        if (i != 2) {
            if (i != 3 && i != 4) {
                throw new IllegalArgumentException("Unexpected LookupStrategy " + lookupStrategy);
            }
            if (this.f18751lliiI1 == null) {
                i1 i1Var = this.f18747L11;
                if ((i1Var == null || !i1Var.m14483IL(strArr)) && !this.f18750ill.iIlLiL(strArr)) {
                    return null;
                }
                return new char[][]{org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.f32416IiIllLI};
            }
        }
        char[][] cArrI1I = p046LIIi.ILil.f22452ILil;
        boolean z = false;
        for (org.greenrobot.eclipse.jdt.core.LIll lIll : this.f18750ill.f18792ill) {
            org.greenrobot.eclipse.jdt.core.LIll[] lIllArr = {lIll};
            if (lookupStrategy.matches(lIllArr, new Predicate() { // from class: iiiL.LII
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return LlLLL.ILL(this.f30213IL1Iii, (org.greenrobot.eclipse.jdt.core.LIll[]) obj);
                }
            }) && this.f18750ill.I11li1(strArr, lIllArr)) {
                org.greenrobot.eclipse.jdt.core.llI lliLlliI = llliI(lIllArr);
                if (lliLlliI != null) {
                    charArray = lliLlliI.IL1Iii().toCharArray();
                } else if (!z) {
                    charArray = org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.f32416IiIllLI;
                    z = true;
                }
                cArrI1I = p046LIIi.ILil.I1I(cArrI1I, charArray);
            }
        }
        if (cArrI1I == p046LIIi.ILil.f22452ILil) {
            return null;
        }
        return cArrI1I;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ char[][] m15106IiL(int i) {
        return new char[i][];
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ String[] m15108iILLL1(int i) {
        return new String[i];
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ int[] m15109lLi1LL() {
        int[] iArr = f18744ILLIi;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[IModuleAwareNameEnvironment.LookupStrategy.values().length];
        try {
            iArr2[IModuleAwareNameEnvironment.LookupStrategy.Any.ordinal()] = 3;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[IModuleAwareNameEnvironment.LookupStrategy.AnyNamed.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[IModuleAwareNameEnvironment.LookupStrategy.Named.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[IModuleAwareNameEnvironment.LookupStrategy.Unnamed.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f18744ILLIi = iArr2;
        return iArr2;
    }

    public LIll I11li1(String str, String str2, org.greenrobot.eclipse.jdt.core.LIll[] lIllArr) {
        String strILil;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        i1 i1Var = this.f18747L11;
        if (i1Var != null && (strILil = i1Var.ILil(str, str3)) != null) {
            return new LIll(new iiiL.IL(strILil.toCharArray(), p046LIIi.ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, str3.toCharArray()), String.valueOf(str) + p172ll1lLI.LlLI1.m13651lLi1LL(), (lIllArr == null || lIllArr.length <= 0) ? null : lIllArr[0]), (org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii) null);
        }
        llliI.ILil iLilM15156ILl = this.f18750ill.m15156ILl(str, str3, false, 30, this.f18746IIiI, lIllArr);
        if (iLilM15156ILl != null) {
            IIiI iIiI = iLilM15156ILl.f32751IL1Iii;
            if (iIiI instanceof iILLL1) {
                try {
                    org.greenrobot.eclipse.jdt.core.llI lli2 = iLilM15156ILl.f32752ILil;
                    return new LIll((org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) ((iILLL1) iLilM15156ILl.f32751IL1Iii).m15092IIiI(), iLilM15156ILl.f32750I1I, lli2 != null ? lli2.IL1Iii().toCharArray() : null);
                } catch (JavaModelException unused) {
                }
            } else {
                try {
                    C3748LLlI1 c3748LLlI1 = (C3748LLlI1) ((IL11L) iIiI).m15092IIiI();
                    iILLl iilllLI11 = c3748LLlI1;
                    while (iilllLI11.LI11() != null) {
                        iilllLI11 = iilllLI11.LI11();
                    }
                    Object[] objArrMo14470IiL = c3748LLlI1.m152031iIl().m14463lIiI().mo14470IiL();
                    iILLl[] iilllArr = new iILLl[objArrMo14470IiL.length];
                    iilllArr[0] = c3748LLlI1;
                    int length = objArrMo14470IiL.length;
                    int i = 1;
                    for (Object obj : objArrMo14470IiL) {
                        iILLl iilll = (iILLl) ((LlLI1) obj).m15092IIiI();
                        if (!iilll.equals(iilllLI11) && i < length) {
                            iilllArr[i] = iilll;
                            i++;
                        }
                    }
                    org.greenrobot.eclipse.jdt.core.llI lli3 = iLilM15156ILl.f32752ILil;
                    return new LIll(iilllArr, iLilM15156ILl.f32750I1I, I11L(iLilM15156ILl.f18795IL), lli3 != null ? lli3.IL1Iii().toCharArray() : null);
                } catch (JavaModelException e) {
                    if (e.isDoesNotExist() && String.valueOf(TypeConstants.f32527LiiLIiIL).equals(str)) {
                        return new LIll((lIlii) iLilM15156ILl.f32751IL1Iii.getParent(), iLilM15156ILl.f32750I1I);
                    }
                }
            }
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    /* JADX INFO: renamed from: Ll丨1 */
    public l mo2815Ll1(char[] cArr) {
        llliI.ILil iLilM15157IiL = this.f18750ill.m15157IiL(cArr);
        if (iLilM15157IiL != null) {
            return llliI.m15155llL1ii(iLilM15157IiL.f32752ILil);
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    public void iIi1(IUpdatableModule iUpdatableModule, IUpdatableModule.UpdateKind updateKind) {
        iiIIi11 iiiii11 = this.f18749iI1iI;
        if (iiiii11 != null) {
            iiiii11.Ilil(iUpdatableModule, updateKind);
        }
    }

    public final org.greenrobot.eclipse.jdt.core.llI llliI(org.greenrobot.eclipse.jdt.core.LIll[] lIllArr) {
        if (this.f18745I1L11L == null) {
            this.f18745I1L11L = new HashMap();
        }
        for (org.greenrobot.eclipse.jdt.core.LIll lIll : lIllArr) {
            lIlii lilii = this.f18748LlIl;
            Map map = this.f18745I1L11L;
            Map map2 = this.f18750ill.f18789L11;
            map2.getClass();
            org.greenrobot.eclipse.jdt.core.llI lliLlLI1 = llliI.LlLI1(lilii, lIll, map, new iILilI(map2));
            if (lliLlLI1 != null) {
                return lliLlLI1;
            }
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    /* JADX INFO: renamed from: ll丨L1ii */
    public char[][] mo2820llL1ii() {
        return p046LIIi.ILil.f22452ILil;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.core.LIll[] m15112lL(char[] cArr) {
        llliI.ILil iLilM15157IiL;
        Map map = this.f18751lliiI1;
        if (map == null || cArr == null || cArr.length <= 0) {
            return null;
        }
        org.greenrobot.eclipse.jdt.core.LIll[] lIllArrM15111l = (org.greenrobot.eclipse.jdt.core.LIll[]) map.get(String.valueOf(cArr));
        if (lIllArrM15111l == null && (iLilM15157IiL = this.f18750ill.m15157IiL(cArr)) != null) {
            iLilM15157IiL.f32752ILil.mo14419i11LL().L1iI1();
            org.greenrobot.eclipse.jdt.core.I11L parent = iLilM15157IiL.f32752ILil.getParent();
            while (lIllArrM15111l == null && parent != null) {
                int iMo103301iIl = parent.mo103301iIl();
                if (iMo103301iIl == 2) {
                    try {
                        lIllArrM15111l = m15111l((org.greenrobot.eclipse.jdt.core.LlLLL) parent);
                    } catch (JavaModelException unused) {
                    }
                } else if (iMo103301iIl != 3) {
                    parent = parent.getParent();
                    if (parent != null) {
                        try {
                            parent.LIlLi();
                        } catch (JavaModelException e) {
                            p172ll1lLI.LlLI1.m13657(e, "Failed to find package fragment root for " + parent);
                        }
                    }
                } else {
                    org.greenrobot.eclipse.jdt.core.LIll lIll = (org.greenrobot.eclipse.jdt.core.LIll) parent;
                    if (lIll.isExternal() || (parent instanceof Lil)) {
                        lIllArrM15111l = new org.greenrobot.eclipse.jdt.core.LIll[]{lIll};
                    } else {
                        parent = parent.mo14419i11LL();
                        lIllArrM15111l = m15111l((org.greenrobot.eclipse.jdt.core.LlLLL) parent);
                    }
                }
            }
            this.f18751lliiI1.put(String.valueOf(cArr), lIllArrM15111l);
        }
        return lIllArrM15111l;
    }

    public static /* synthetic */ boolean ILL(LlLLL llLLL, org.greenrobot.eclipse.jdt.core.LIll[] lIllArr) {
        llLLL.getClass();
        if (!(lIllArr[0] instanceof iIlLiL) && llLLL.llliI(lIllArr) == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static /* synthetic */ boolean m15107L11I(LlLLL llLLL, org.greenrobot.eclipse.jdt.core.LIll[] lIllArr) {
        llLLL.getClass();
        if (!(lIllArr[0] instanceof iIlLiL) && llLLL.llliI(lIllArr) == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static org.greenrobot.eclipse.jdt.core.LIll[] m15111l(org.greenrobot.eclipse.jdt.core.LlLLL llLLL) throws JavaModelException {
        org.greenrobot.eclipse.jdt.core.LIll[] lIllArrMo144811 = llLLL.mo144811();
        org.greenrobot.eclipse.jdt.core.LIll[] lIllArr = (org.greenrobot.eclipse.jdt.core.LIll[]) Arrays.copyOf(lIllArrMo144811, lIllArrMo144811.length);
        int i = 0;
        for (org.greenrobot.eclipse.jdt.core.LIll lIll : lIllArrMo144811) {
            if (lIll.getKind() == 2) {
                if (!(lIll instanceof Lil)) {
                    lIll.li();
                }
            } else {
                lIllArr[i] = lIll;
                i++;
            }
        }
        if (i < lIllArrMo144811.length) {
            return (org.greenrobot.eclipse.jdt.core.LIll[]) Arrays.copyOf(lIllArr, i);
        }
        return lIllArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    public char[][] LlLI1(char[] cArr) {
        if (m15109lLi1LL()[IModuleAwareNameEnvironment.LookupStrategy.get(cArr).ordinal()] == 1) {
            org.greenrobot.eclipse.jdt.core.LIll[] lIllArrM15112lL = m15112lL(cArr);
            HashSet hashSet = new HashSet();
            for (org.greenrobot.eclipse.jdt.core.LIll lIll : lIllArrM15112lL) {
                try {
                    for (org.greenrobot.eclipse.jdt.core.I11L i11l : lIll.getChildren()) {
                        if ((i11l instanceof IIi) && !((IIi) i11l).I1IILIIL()) {
                            hashSet.add(i11l.IL1Iii());
                        }
                    }
                } catch (JavaModelException e) {
                    p172ll1lLI.LlLI1.m13657(e, "Failed to retrieve packages from " + lIll);
                }
            }
            return (char[][]) hashSet.stream().map(new IiL()).toArray(new IntFunction() { // from class: iiiL.LIlLi
                @Override // java.util.function.IntFunction
                public final Object apply(int i) {
                    return LlLLL.m15106IiL(i);
                }
            });
        }
        throw new UnsupportedOperationException("can list packages only of a named module");
    }

    public LlLLL(lIlii lilii, i1 i1Var, boolean z) {
        this(lilii, i1Var == null ? null : JavaModelManager.m15021().m15037LlLiLL(i1Var, true), z);
        this.f18747L11 = i1Var;
    }
}
