package org.greenrobot.eclipse.jdt.internal.core;

import LlIII.InterfaceC0066;
import LlIII.L11I;
import androidx.webkit.ProxyConfig;
import com.applovin.impl.AbstractC1805ILI;
import com.thinkup.core.common.n.mo;
import iiiL.IIi1II;
import iiiL.L11;
import iiiL.iILilI;
import iiiL.li;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.core.IIi;
import org.greenrobot.eclipse.jdt.core.IIiI;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LIll;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.core.ILil;
import p172ll1lLI.lLi1LL;
import p185lil.IL11L;
import p259llii.AbstractC3814LLlI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class llliI implements InterfaceC0066 {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static org.greenrobot.eclipse.jdt.core.llI f18785I1L11L = new IL1Iii(null, "Not a module");

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static boolean f18786ILLIi = false;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final IIiI[] f18787li11 = new IIiI[0];

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public HashMap f18788IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Map f18789L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Map f18790LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public lIlii f18791iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public LIll[] f18792ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public lLi1LL f18794;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public long f18793lliiI1 = 0;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public long f32749LLL = 0;

    public interface I1I {
        boolean IL1Iii(char[] cArr, char[] cArr2, boolean z);
    }

    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii f32750I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public IIiI f32751IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public org.greenrobot.eclipse.jdt.core.llI f32752ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public org.greenrobot.eclipse.jdt.core.Lil f18795IL;

        public ILil(IIiI iIiI, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii, org.greenrobot.eclipse.jdt.core.Lil lil) {
            this(iIiI, iL1Iii, lil, null);
        }

        public boolean ILil(ILil iLil) {
            org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii;
            if (iLil == null || (iL1Iii = this.f32750I1I) == null) {
                return true;
            }
            return iLil.f32750I1I != null && iL1Iii.IL1Iii() < iLil.f32750I1I.IL1Iii();
        }

        public ILil(IIiI iIiI, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii, org.greenrobot.eclipse.jdt.core.Lil lil, org.greenrobot.eclipse.jdt.core.llI lli2) {
            this.f32751IL1Iii = iIiI;
            this.f32750I1I = iL1Iii;
            this.f18795IL = lil;
            this.f32752ILil = lli2;
        }

        public boolean IL1Iii() {
            org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii = this.f32750I1I;
            return iL1Iii != null && iL1Iii.ILil();
        }

        public String toString() {
            return this.f32751IL1Iii.toString() + "from " + this.f32752ILil;
        }

        public ILil(org.greenrobot.eclipse.jdt.core.llI lli2) {
            this.f32752ILil = lli2;
            this.f32750I1I = null;
        }
    }

    public static /* synthetic */ boolean IL1Iii(char[] cArr, char[] cArr2, boolean z) {
        return true;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ boolean m15154IL(Object[] objArr) {
        return objArr != null;
    }

    public final boolean I11L(LIll lIll, LIll[] lIllArr) {
        for (LIll lIll2 : lIllArr) {
            if (lIll2.equals(lIll)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public ILil m15156ILl(String str, String str2, boolean z, int i, boolean z2, LIll[] lIllArr) {
        return m15165lIiI(str, str2, z, i, true, false, z2, null, lIllArr);
    }

    public boolean Ilil(IIiI iIiI, int i, boolean z) {
        int iLi1l;
        if (i == 0 || i == 30) {
            return true;
        }
        try {
            iLi1l = z ? IL11L.Li1l(((C3748LLlI1) ((iiiL.IL11L) iIiI).m15092IIiI()).getModifiers()) : IL11L.Li1l(((org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) ((iILLL1) iIiI).m15092IIiI()).getModifiers());
        } catch (JavaModelException unused) {
        }
        return iLi1l != 1 ? iLi1l != 2 ? iLi1l != 3 ? (i & 16) != 0 : (i & 8) != 0 : (i & 4) != 0 : (i & 2) != 0;
    }

    public void LL1IL(String str, IIi iIi, boolean z, int i, iiiL.llliI lllii) {
        m15158L111(str, iIi, z, i, lllii, true);
    }

    public final IIiI Lil(IIiI iIiI, String str, int i) {
        while (i != -1) {
            int i2 = i + 1;
            int iIndexOf = str.indexOf(46, i2);
            iIiI = iIiI.mo10336L11I(str.substring(i2, iIndexOf == -1 ? str.length() : iIndexOf));
            i = iIndexOf;
        }
        return iIiI;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IIi[] m15161L11I(String str, boolean z) {
        return m15169il(str, z, false);
    }

    public class IL1Iii extends IIi1II {
        public IL1Iii(LlLI1 llLI1, String str) {
            super(llLI1, str);
        }
    }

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
    public llliI(lIlii lilii, LIll[] lIllArr, lLi1LL lli1ll, org.greenrobot.eclipse.jdt.core.LlLI1[] llLI1Arr, Map map) {
        long jCurrentTimeMillis;
        int i;
        int i2;
        int i3;
        org.greenrobot.eclipse.jdt.core.LlLI1[] llLI1Arr2 = llLI1Arr;
        this.f18791iI1iI = lilii;
        if (f18786ILLIi) {
            p172ll1lLI.LlLI1.LLL(" BUILDING NameLoopkup");
            StringBuilder sb = new StringBuilder(" -> pkg roots size: ");
            sb.append(lIllArr == null ? 0 : lIllArr.length);
            p172ll1lLI.LlLI1.LLL(sb.toString());
            StringBuilder sb2 = new StringBuilder(" -> pkgs size: ");
            sb2.append(lli1ll == null ? 0 : lli1ll.m13667lIiI());
            p172ll1lLI.LlLI1.LLL(sb2.toString());
            StringBuilder sb3 = new StringBuilder(" -> working copy size: ");
            sb3.append(llLI1Arr2 == null ? 0 : llLI1Arr2.length);
            p172ll1lLI.LlLI1.LLL(sb3.toString());
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = -1;
        }
        this.f18790LlIl = new HashMap();
        this.f18792ill = lIllArr;
        if (llLI1Arr2 == null) {
            this.f18794 = lli1ll;
        } else {
            try {
                this.f18794 = (lLi1LL) lli1ll.clone();
            } catch (CloneNotSupportedException unused) {
            }
            this.f18788IIiI = new HashMap();
            L11I l11i = new L11I();
            int length = lIllArr.length;
            int i4 = 0;
            while (i4 < length) {
                l11i.ILil(lIllArr[i4], i4);
                i4++;
                llLI1Arr2 = llLI1Arr;
            }
            int length2 = llLI1Arr2.length;
            int i5 = 0;
            while (i5 < length2) {
                org.greenrobot.eclipse.jdt.core.LlLI1 llLI1 = llLI1Arr2[i5];
                l lVar = (l) llLI1.getParent();
                LIll lIll = (LIll) lVar.getParent();
                int iIL1Iii = l11i.IL1Iii(lIll);
                if (iIL1Iii == -1) {
                    i = i5;
                } else {
                    HashMap map2 = (HashMap) this.f18788IIiI.get(lVar);
                    if (map2 == null) {
                        map2 = new HashMap();
                        this.f18788IIiI.put(lVar, map2);
                    }
                    try {
                        IIiI[] iIiIArrMo14470IiL = llLI1.mo14470IiL();
                        int i6 = 0;
                        int length3 = iIiIArrMo14470IiL.length;
                        if (length3 == 0) {
                            map2.put(p172ll1lLI.LlLI1.LlLI1(llLI1.IL1Iii()), f18787li11);
                        } else {
                            int i7 = 0;
                            while (i7 < length3) {
                                IIiI iIiI = iIiIArrMo14470IiL[i7];
                                i = i5;
                                try {
                                    String strIL1Iii = iIiI.IL1Iii();
                                    Object obj = map2.get(strIL1Iii);
                                    if (obj == null) {
                                        map2.put(strIL1Iii, iIiI);
                                    } else if (obj instanceof IIiI) {
                                        IIiI iIiI2 = (IIiI) obj;
                                        IIiI[] iIiIArr = new IIiI[2];
                                        iIiIArr[i6] = iIiI2;
                                        iIiIArr[1] = iIiI;
                                        map2.put(strIL1Iii, iIiIArr);
                                    } else {
                                        IIiI[] iIiIArr2 = (IIiI[]) obj;
                                        int length4 = iIiIArr2.length;
                                        i2 = i7;
                                        IIiI[] iIiIArr3 = new IIiI[length4 + 1];
                                        i3 = length3;
                                        int i8 = i6;
                                        System.arraycopy(iIiIArr2, i8, iIiIArr3, i8, length4);
                                        iIiIArr3[length4] = iIiI;
                                        map2.put(strIL1Iii, iIiIArr3);
                                        i7 = i2 + 1;
                                        i5 = i;
                                        length3 = i3;
                                        i6 = 0;
                                    }
                                    i2 = i7;
                                    i3 = length3;
                                    i7 = i2 + 1;
                                    i5 = i;
                                    length3 = i3;
                                    i6 = 0;
                                } catch (JavaModelException unused2) {
                                }
                            }
                        }
                    } catch (JavaModelException unused3) {
                    }
                    i = i5;
                    String[] strArr = lVar.f32770iIilII1;
                    Object objILil = this.f18794.ILil(strArr);
                    if (objILil == null || objILil == iIi1.f18754iI1iI) {
                        this.f18794.m13666L11I(strArr, lIll);
                        iIi1.m15113iI1LI(strArr, this.f18794);
                    } else if (objILil instanceof C1) {
                        int iIL1Iii2 = l11i.IL1Iii(objILil);
                        if (iIL1Iii != iIL1Iii2) {
                            this.f18794.m13666L11I(strArr, iIL1Iii2 < iIL1Iii ? new LIll[]{(C1) objILil, lIll} : new LIll[]{lIll, (C1) objILil});
                        }
                    } else {
                        LIll[] lIllArr2 = (LIll[]) objILil;
                        int length5 = lIllArr2.length;
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= length5) {
                                break;
                            }
                            int iIL1Iii3 = l11i.IL1Iii(lIllArr2[i10]);
                            if (iIL1Iii <= iIL1Iii3) {
                                if (iIL1Iii != iIL1Iii3) {
                                    if (iIL1Iii < iIL1Iii3) {
                                        break;
                                    }
                                } else {
                                    i9 = -1;
                                    break;
                                }
                            } else {
                                i9 = i10;
                            }
                            i10++;
                        }
                        if (i9 != -1) {
                            LIll[] lIllArr3 = new LIll[length5 + 1];
                            System.arraycopy(lIllArr2, 0, lIllArr3, 0, i9);
                            lIllArr3[i9] = lIll;
                            System.arraycopy(lIllArr2, i9, lIllArr3, i9 + 1, length5 - i9);
                            this.f18794.m13666L11I(strArr, lIllArr3);
                        }
                    }
                }
                i5 = i + 1;
                llLI1Arr2 = llLI1Arr;
            }
        }
        this.f18789L11 = map;
        if (f18786ILLIi) {
            p172ll1lLI.LlLI1.LLL(" -> spent: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        }
    }

    public static /* synthetic */ boolean ILil(boolean z, String str, Object[] objArr) {
        return z || p172ll1lLI.LlLI1.m13633IL((String[]) objArr, FilenameUtils.EXTENSION_SEPARATOR).toLowerCase().startsWith(str);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static l m15155llL1ii(org.greenrobot.eclipse.jdt.core.llI lli2) {
        if (lli2 == null) {
            return null;
        }
        try {
            if (!(lli2 instanceof ILil.IL1Iii)) {
                return ((org.greenrobot.eclipse.jdt.internal.core.ILil) lli2).mo10329llL1ii();
            }
            return org.greenrobot.eclipse.jdt.internal.compiler.env.I11L.I1I(lli2.IL1Iii().toCharArray(), ((ILil.IL1Iii) lli2).m14995IliLL1i());
        } catch (JavaModelException e) {
            if (e.isDoesNotExist()) {
                return null;
            }
            p172ll1lLI.LlLI1.m13658LLlI1(e);
            return null;
        }
    }

    public boolean I11li1(String[] strArr, LIll[] lIllArr) {
        if (lIllArr == null) {
            return iIlLiL(strArr);
        }
        for (LIll lIll : lIllArr) {
            if (lIll.mo14460I(AbstractC1805ILI.IL1Iii(mo.ono, strArr)).exists()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ILil m15157IiL(char[] cArr) {
        L11 l112 = new L11();
        m15171l(cArr, false, l112);
        org.greenrobot.eclipse.jdt.core.llI[] lliArrIlil = l112.Ilil();
        if (lliArrIlil.length == 0) {
            try {
                JavaModelManager.m15013LlIl().I1I(cArr, false, l112);
                lliArrIlil = l112.Ilil();
            } catch (JavaModelException unused) {
            }
        }
        if (lliArrIlil.length > 0) {
            return new ILil(lliArrIlil[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m15158L111(String str, IIi iIi, boolean z, int i, iiiL.llliI lllii, boolean z2) {
        int i2;
        String strSubstring;
        if (z) {
            str = str.toLowerCase();
        }
        String str2 = str;
        if (iIi == null) {
            m15163iILLL1(str2, z, i, lllii);
            return;
        }
        try {
            int iIli2 = ((C1) iIi.getParent()).Ili();
            if (this.f18788IIiI != null || iIli2 == 1) {
                int iIndexOf = str2.indexOf(46);
                i2 = iIndexOf;
                strSubstring = z ? null : iIndexOf == -1 ? str2 : str2.substring(0, iIndexOf);
            } else {
                strSubstring = null;
                i2 = -1;
            }
            if (this.f18788IIiI == null || !m15160L1l(str2, iIi, i2, z, strSubstring, i, lllii, z2)) {
                if (iIli2 != 1) {
                    if (iIli2 != 2) {
                        return;
                    }
                    m15173LLlI1(str2.replace(FilenameUtils.EXTENSION_SEPARATOR, Typography.dollar), iIi, z, i, lllii);
                    return;
                }
                m15172(str2, iIi, i2, z, strSubstring, i, lllii);
                if (str2.indexOf(36) != -1) {
                    String strReplace = str2.replace(Typography.dollar, FilenameUtils.EXTENSION_SEPARATOR);
                    int iIndexOf2 = strReplace.indexOf(46);
                    if (!z) {
                        strSubstring = iIndexOf2 == -1 ? strReplace : strReplace.substring(0, iIndexOf2);
                    }
                    m15172(strReplace, iIi, iIndexOf2, z, strSubstring, i, lllii);
                }
            }
        } catch (JavaModelException unused) {
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public IIiI m15159Ll1(String str, IIi iIi, boolean z, int i, boolean z2, boolean z3) {
        if (iIi == null) {
            return null;
        }
        li liVar = new li();
        m15158L111(str, iIi, z, i, liVar, z3);
        IIiI iIiIIlil = liVar.Ilil();
        return (iIiIIlil == null && z3) ? ILL(iIi.IL1Iii(), str, iIi.mo14419i11LL(), z2, null) : iIiIIlil;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public boolean m15160L1l(String str, IIi iIi, int i, boolean z, String str2, int i2, iiiL.llliI lllii, boolean z2) {
        int i3 = i2;
        iiiL.llliI lllii2 = lllii;
        if (z) {
            HashMap map = this.f18788IIiI;
            HashMap map2 = (HashMap) (map != null ? map.get(iIi) : null);
            if (map2 != null) {
                Iterator it = map2.values().iterator();
                while (it.hasNext() && !lllii2.isCanceled()) {
                    Object next = it.next();
                    if (next instanceof IIiI) {
                        if (z2 || m15170lL(str, (IIiI) next, true)) {
                            llI(str, i, (IIiI) next, lllii2, i3);
                        }
                    } else if (next instanceof IIiI[]) {
                        for (IIiI iIiI : (IIiI[]) next) {
                            llI(str, i, iIiI, lllii, i2);
                        }
                    }
                    i3 = i2;
                    lllii2 = lllii;
                }
                return false;
            }
        } else {
            HashMap map3 = this.f18788IIiI;
            HashMap map4 = (HashMap) (map3 != null ? map3.get(iIi) : null);
            if (map4 != null) {
                Object obj = map4.get(str2);
                if (obj instanceof IIiI) {
                    IIiI iIiI2 = (IIiI) obj;
                    IIiI iIiILil = Lil(iIiI2, str, i);
                    if ((z2 || m15170lL(str, iIiI2, false)) && Ilil(iIiILil, i3, true)) {
                        lllii2.I1I(iIiILil);
                        return true;
                    }
                } else if (obj instanceof IIiI[]) {
                    if (obj == f18787li11) {
                        String strValueOf = String.valueOf(TypeConstants.f32527LiiLIiIL);
                        if (strValueOf.equals(str)) {
                            lllii2.I1I(iIi.iIlLiL(strValueOf.concat(".java")).mo14474L11I(str));
                        }
                        return true;
                    }
                    IIiI[] iIiIArr = (IIiI[]) obj;
                    int length = iIiIArr.length;
                    for (int i4 = 0; i4 < length && !lllii2.isCanceled(); i4++) {
                        IIiI iIiILil2 = Lil(iIiIArr[i4], str, i);
                        if (Ilil(iIiILil2, i3, true)) {
                            lllii2.I1I(iIiILil2);
                            return true;
                        }
                    }
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m15162LlLLL(String str, boolean z, iiiL.llliI lllii) {
        if (!z) {
            int iI1I = this.f18794.I1I(p172ll1lLI.LlLI1.m13638LlIl(FilenameUtils.EXTENSION_SEPARATOR, str, 0, str.length()));
            if (iI1I != -1) {
                lLi1LL lli1ll = this.f18794;
                Object obj = lli1ll.f17516[iI1I];
                String[] strArr = (String[]) lli1ll.f17515ill[iI1I];
                if (obj instanceof C1) {
                    lllii.mo10361IL(((C1) obj).LI1(strArr));
                    return;
                }
                LIll[] lIllArr = (LIll[]) obj;
                if (lIllArr != null) {
                    int length = lIllArr.length;
                    for (int i = 0; i < length && !lllii.isCanceled(); i++) {
                        lllii.mo10361IL(((C1) lIllArr[i]).LI1(strArr));
                    }
                    return;
                }
                return;
            }
            return;
        }
        String[] strArrM13638LlIl = p172ll1lLI.LlLI1.m13638LlIl(FilenameUtils.EXTENSION_SEPARATOR, str, 0, str.length());
        Object[][] objArr = this.f18794.f17515ill;
        int length2 = objArr.length;
        for (int i2 = 0; i2 < length2 && !lllii.isCanceled(); i2++) {
            String[] strArr2 = (String[]) objArr[i2];
            if (strArr2 != null && p172ll1lLI.LlLI1.m13630IIiI(strArr2, strArrM13638LlIl, z)) {
                Object obj2 = this.f18794.f17516[i2];
                if (obj2 instanceof C1) {
                    lllii.mo10361IL(((C1) obj2).LI1(strArr2));
                } else {
                    for (LIll lIll : (LIll[]) obj2) {
                        if (lllii.isCanceled()) {
                            return;
                        }
                        lllii.mo10361IL(((C1) lIll).LI1(strArr2));
                    }
                }
            }
        }
    }

    public boolean iIlLiL(String[] strArr) {
        return this.f18794.ILil(strArr) != null;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m15163iILLL1(String str, boolean z, int i, iiiL.llliI lllii) {
        int length = this.f18792ill.length;
        for (int i2 = 0; i2 < length && !lllii.isCanceled(); i2++) {
            try {
                org.greenrobot.eclipse.jdt.core.I11L[] children = this.f18792ill[i2].getChildren();
                if (children != null) {
                    for (org.greenrobot.eclipse.jdt.core.I11L i11l : children) {
                        if (lllii.isCanceled()) {
                            return;
                        }
                        LL1IL(str, (IIi) i11l, z, i, lllii);
                    }
                } else {
                    continue;
                }
            } catch (JavaModelException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public boolean m15164l1IIi1(String str, int i, IIiI iIiI, iiiL.llliI lllii, int i2) {
        String strSubstring;
        boolean z;
        try {
            IIiI[] iIiIArrMo10334IiL = iIiI.mo10334IiL();
            int length = iIiIArrMo10334IiL.length;
            if (length == 0) {
                return false;
            }
            if (i != -1) {
                strSubstring = str.substring(0, i);
                z = true;
            } else {
                strSubstring = str;
                z = false;
            }
            for (int i3 = 0; i3 < length && !lllii.isCanceled(); i3++) {
                IIiI iIiI2 = iIiIArrMo10334IiL[i3];
                if (iIiI2.IL1Iii().toLowerCase().startsWith(strSubstring)) {
                    if (z) {
                        String strSubstring2 = str.substring(i + 1, str.length());
                        return m15164l1IIi1(strSubstring2, strSubstring2.indexOf(46), iIiI2, lllii, i2);
                    }
                    if (Ilil(iIiI2, i2, true)) {
                        lllii.IL1Iii(iIiI2);
                        return true;
                    }
                }
            }
            return false;
        } catch (JavaModelException unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [org.greenrobot.eclipse.jdt.internal.core.llliI] */
    /* JADX WARN: Type inference failed for: r0v1, types: [org.greenrobot.eclipse.jdt.internal.core.llliI] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r16v0, types: [org.greenrobot.eclipse.jdt.internal.core.llliI] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2, types: [org.greenrobot.eclipse.jdt.core.LL1IL] */
    /* JADX WARN: Type inference failed for: r6v3, types: [org.greenrobot.eclipse.jdt.core.IIi丨丨I] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [org.greenrobot.eclipse.jdt.core.IIi丨丨I] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [org.greenrobot.eclipse.jdt.core.Lil, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii, org.greenrobot.eclipse.jdt.internal.core.llliI$ILil] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public ILil m15165lIiI(String str, String str2, boolean z, int i, boolean z2, boolean z3, boolean z4, p165lil.llI lli2, LIll[] lIllArr) {
        org.greenrobot.eclipse.jdt.core.LlLI1 llLI1M14463lIiI;
        ?? r0 = this;
        String str3 = str;
        String str4 = str2;
        int i2 = 0;
        ?? r8 = 0;
        if (str4 == null || str4.length() == 0) {
            str4 = "";
        } else if (str3.length() > 0 && AbstractC3814LLlI1.llliI(str3.charAt(0))) {
            if (r0.m15161L11I(str4 + mo.ono + str3, false) != null) {
                return null;
            }
        }
        L11 l112 = new L11();
        r0.m15166lIII(str4, false, l112, lIllArr);
        IIi[] iIiArrM10362lLi1LL = l112.m10362lLi1LL();
        int length = iIiArrM10362lLi1LL.length;
        int i3 = 0;
        LlLLL llLLLMo14419i11LL = null;
        ?? ILL2 = 0;
        ILil iLil = null;
        HashSet hashSet = null;
        ?? r02 = r0;
        while (i3 < length) {
            String str5 = str4;
            LlLLL llLLL = llLLLMo14419i11LL;
            IIiI iIiIM15159Ll1 = m15159Ll1(str, iIiArrM10362lLi1LL[i3], z, i, z3, z2);
            if (iIiIM15159Ll1 != null) {
                C1 c1 = (C1) iIiIM15159Ll1.llliI(3);
                ClasspathEntry classpathEntry = (ClasspathEntry) this.f18789L11.get(c1);
                ?? M15167lIlii = (classpathEntry == null || !z4) ? r8 : m15167lIlii(str, str5, classpathEntry, r8);
                lIlii lilii = this.f18791iI1iI;
                Map map = this.f18790LlIl;
                Map map2 = this.f18789L11;
                map2.getClass();
                ILil iLil2 = new ILil(iIiIM15159Ll1, M15167lIlii, classpathEntry, LlLI1(lilii, c1, map, new iILilI(map2)));
                if (iLil2.IL1Iii()) {
                    if (iLil2.ILil(iLil)) {
                        iLil = iLil2;
                    }
                } else if (iLil2.ILil(iLil)) {
                    return iLil2;
                }
            } else {
                if (iLil == null && z2) {
                    if (llLLL == null) {
                        llLLLMo14419i11LL = iIiArrM10362lLi1LL[i3].mo14419i11LL();
                    } else if (hashSet != null) {
                        hashSet.add(iIiArrM10362lLi1LL[i3].mo14419i11LL());
                    } else if (!llLLL.equals(iIiArrM10362lLi1LL[i3].mo14419i11LL())) {
                        hashSet = new HashSet(3);
                        hashSet.add(llLLL);
                        hashSet.add(iIiArrM10362lLi1LL[i3].mo14419i11LL());
                    }
                }
                i3++;
                i2 = 0;
                r8 = 0;
                r02 = this;
                ILL2 = iIiIM15159Ll1;
                str4 = str5;
                str3 = str;
            }
            llLLLMo14419i11LL = llLLL;
            i3++;
            i2 = 0;
            r8 = 0;
            r02 = this;
            ILL2 = iIiIM15159Ll1;
            str4 = str5;
            str3 = str;
        }
        if (iLil != null) {
            return iLil;
        }
        if (z2 && llLLLMo14419i11LL != null) {
            if (hashSet == null) {
                ILL2 = r02.ILL(str4, str3, llLLLMo14419i11LL, z3, lli2);
            } else {
                Iterator it = hashSet.iterator();
                ILL2 = ILL2;
                while (ILL2 == 0 && it.hasNext()) {
                    ILL2 = ILL(str4, str, (LlLLL) it.next(), z3, lli2);
                }
            }
            str3 = str;
        }
        if (ILL2 != 0 && (llLI1M14463lIiI = ILL2.m14463lIiI()) != null && llLI1M14463lIiI.mo14473L1l()) {
            try {
                IIiI[] iIiIArrMo14470IiL = llLI1M14463lIiI.mo14470IiL();
                int length2 = iIiIArrMo14470IiL == null ? i2 : iIiIArrMo14470IiL.length;
                while (true) {
                    if (i2 >= length2) {
                        ILL2 = r8;
                        break;
                    }
                    if (iIiIArrMo14470IiL[i2].IL1Iii().equals(str3)) {
                        break;
                    }
                    i2++;
                }
            } catch (JavaModelException unused) {
                return r8;
            }
        }
        return ILL2 == 0 ? r8 : new ILil(ILL2, r8, r8);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m15166lIII(String str, boolean z, iiiL.llliI lllii, LIll[] lIllArr) {
        if (lIllArr == null) {
            m15162LlLLL(str, z, lllii);
            return;
        }
        if (z) {
            m151741(str, lllii, lIllArr);
            return;
        }
        for (LIll lIll : lIllArr) {
            IIi iIiMo14460I = lIll.mo14460I(str);
            if (iIiMo14460I.exists()) {
                lllii.mo10361IL(iIiMo14460I);
            }
        }
    }

    public boolean llliI(String str, org.greenrobot.eclipse.jdt.core.I11L i11l, boolean z) {
        return z ? i11l.IL1Iii().toLowerCase().startsWith(str) : i11l.IL1Iii().equals(str);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m15168lLi1LL(iiiL.llliI lllii, LIll[] lIllArr, int i) {
        lLi1LL lli1ll = this.f18794;
        Object obj = lli1ll.f17516[i];
        String[] strArr = (String[]) lli1ll.f17515ill[i];
        if (obj instanceof C1) {
            C1 c1 = (C1) obj;
            if (I11L(c1, lIllArr)) {
                lllii.mo10361IL(c1.LI1(strArr));
                return;
            }
            return;
        }
        LIll[] lIllArr2 = (LIll[]) obj;
        if (lIllArr2 != null) {
            int length = lIllArr2.length;
            for (int i2 = 0; i2 < length && !lllii.isCanceled(); i2++) {
                C1 c12 = (C1) lIllArr2[i2];
                if (I11L(c12, lIllArr)) {
                    lllii.mo10361IL(c12.LI1(strArr));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public IIi[] m15169il(String str, boolean z, boolean z2) {
        int i;
        ?? r16;
        llliI lllii = this;
        boolean zEquals = str.equals(ProxyConfig.MATCH_ALL_SCHEMES);
        int i2 = 1;
        ?? r5 = 0;
        boolean z3 = zEquals || (z2 && (str.indexOf(42) >= 0 || str.indexOf(63) >= 0));
        ArrayList arrayList = null;
        if (!z && !z3) {
            int iI1I = lllii.f18794.I1I(p172ll1lLI.LlLI1.m13638LlIl(FilenameUtils.EXTENSION_SEPARATOR, str, 0, str.length()));
            if (iI1I == -1) {
                return null;
            }
            lLi1LL lli1ll = lllii.f18794;
            Object obj = lli1ll.f17516[iI1I];
            String[] strArr = (String[]) lli1ll.f17515ill[iI1I];
            if (obj instanceof C1) {
                return new IIi[]{((C1) obj).LI1(strArr)};
            }
            LIll[] lIllArr = (LIll[]) obj;
            IIi[] iIiArr = new IIi[lIllArr.length];
            for (int i3 = 0; i3 < lIllArr.length; i3++) {
                iIiArr[i3] = ((C1) lIllArr[i3]).LI1(strArr);
            }
            return iIiArr;
        }
        String[] strArrM13638LlIl = p172ll1lLI.LlLI1.m13638LlIl(FilenameUtils.EXTENSION_SEPARATOR, str, 0, str.length());
        char[] charArray = (!z3 || zEquals) ? null : str.toLowerCase().toCharArray();
        Object[][] objArr = lllii.f18794.f17515ill;
        int length = objArr.length;
        int i4 = 0;
        IIi[] iIiArr2 = null;
        while (i4 < length) {
            String[] strArr2 = (String[]) objArr[i4];
            if (strArr2 == null || (!zEquals && (!z3 ? !p172ll1lLI.LlLI1.m13630IIiI(strArr2, strArrM13638LlIl, z) : !p046LIIi.ILil.m1963ill(charArray, p172ll1lLI.LlLI1.I1I(strArr2), r5)))) {
                i = i2;
                r16 = r5;
            } else {
                Object obj2 = lllii.f18794.f17516[i4];
                if (obj2 instanceof C1) {
                    l lVarLI1 = ((C1) obj2).LI1(strArr2);
                    if (iIiArr2 == null) {
                        iIiArr2 = new IIi[i2];
                        iIiArr2[r5] = lVarLI1;
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            arrayList.add(iIiArr2[r5]);
                        }
                        arrayList.add(lVarLI1);
                    }
                    i = i2;
                    r16 = r5;
                } else {
                    LIll[] lIllArr2 = (LIll[]) obj2;
                    int length2 = lIllArr2.length;
                    r16 = r5;
                    for (?? r52 = r5; r52 < length2; r52++) {
                        l lVarLI12 = ((C1) lIllArr2[r52]).LI1(strArr2);
                        if (iIiArr2 == null) {
                            iIiArr2 = new IIi[1];
                            iIiArr2[r16 == true ? 1 : 0] = lVarLI12;
                        } else {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                arrayList.add(iIiArr2[r16 == true ? 1 : 0]);
                            }
                            arrayList.add(lVarLI12);
                        }
                        i2 = 1;
                    }
                    i = i2;
                }
            }
            i4++;
            lllii = this;
            r5 = r16;
            i2 = i;
        }
        if (arrayList == null) {
            return iIiArr2;
        }
        IIi[] iIiArr3 = new IIi[arrayList.size()];
        arrayList.toArray(iIiArr3);
        return iIiArr3;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m15171l(char[] cArr, boolean z, iiiL.llliI lllii) {
        I1I i1i = z ? p046LIIi.ILil.I11li1(cArr, p046LIIi.ILil.f1326IL) ? new I1I() { // from class: iiiL.丨i1丨1i
            @Override // org.greenrobot.eclipse.jdt.internal.core.llliI.I1I
            public final boolean IL1Iii(char[] cArr2, char[] cArr3, boolean z2) {
                return org.greenrobot.eclipse.jdt.internal.core.llliI.IL1Iii(cArr2, cArr3, z2);
            }
        } : new I1I() { // from class: iiiL.L1iI1
            @Override // org.greenrobot.eclipse.jdt.internal.core.llliI.I1I
            public final boolean IL1Iii(char[] cArr2, char[] cArr3, boolean z2) {
                return p046LIIi.ILil.m1970lliiI1(cArr2, cArr3, z2);
            }
        } : new I1I() { // from class: iiiL.lL
            @Override // org.greenrobot.eclipse.jdt.internal.core.llliI.I1I
            public final boolean IL1Iii(char[] cArr2, char[] cArr3, boolean z2) {
                return p046LIIi.ILil.llliI(cArr2, cArr3, z2);
            }
        };
        int length = this.f18792ill.length;
        for (int i = 0; i < length && !lllii.isCanceled(); i++) {
            LIll lIll = this.f18792ill[i];
            if (!(lIll instanceof iIlLiL) || i1i.IL1Iii(cArr, lIll.IL1Iii().toCharArray(), false)) {
                lIlii lilii = this.f18791iI1iI;
                Map map = this.f18790LlIl;
                Map map2 = this.f18789L11;
                map2.getClass();
                org.greenrobot.eclipse.jdt.core.llI lliLlLI1 = LlLI1(lilii, lIll, map, new iILilI(map2));
                if (lliLlLI1 != null && i1i.IL1Iii(cArr, lliLlLI1.IL1Iii().toCharArray(), false)) {
                    lllii.ILil(lliLlLI1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m15172(String str, IIi iIi, int i, boolean z, String str2, int i2, iiiL.llliI lllii) {
        String str3 = str;
        int i3 = i;
        long jCurrentTimeMillis = f18786ILLIi ? System.currentTimeMillis() : -1L;
        try {
            try {
            } finally {
                if (f18786ILLIi) {
                    this.f18793lliiI1 += System.currentTimeMillis() - jCurrentTimeMillis;
                }
            }
        } catch (JavaModelException unused) {
        }
        if (z) {
            int i4 = i2;
            iiiL.llliI lllii2 = lllii;
            String strSubstring = i3 == -1 ? str3 : str3.substring(0, i3);
            org.greenrobot.eclipse.jdt.core.I11L[] children = iIi.getChildren();
            int length = children.length;
            int i5 = 0;
            while (i5 < length) {
                if (lllii2.isCanceled()) {
                    if (!f18786ILLIi) {
                        return;
                    }
                }
                org.greenrobot.eclipse.jdt.core.I11L i11l = children[i5];
                if (i11l.IL1Iii().toLowerCase().startsWith(strSubstring)) {
                    try {
                        IIiI[] iIiIArrMo14470IiL = ((org.greenrobot.eclipse.jdt.core.LlLI1) i11l).mo14470IiL();
                        int length2 = iIiIArrMo14470IiL.length;
                        int i6 = 0;
                        while (i6 < length2) {
                            int i7 = length2;
                            int i8 = i4;
                            int i9 = i6;
                            llI(str3, i3, iIiIArrMo14470IiL[i6], lllii2, i8);
                            i6 = i9 + 1;
                            str3 = str;
                            i3 = i;
                            i4 = i2;
                            length2 = i7;
                            lllii2 = lllii;
                        }
                    } catch (JavaModelException unused2) {
                    }
                }
                i5++;
                str3 = str;
                i3 = i;
                i4 = i2;
                lllii2 = lllii;
            }
        } else {
            org.greenrobot.eclipse.jdt.core.I11L[] children2 = iIi.getChildren();
            int length3 = children2.length;
            int i10 = 0;
            while (true) {
                if (i10 < length3) {
                    if (lllii.isCanceled()) {
                        if (f18786ILLIi) {
                            this.f18793lliiI1 += System.currentTimeMillis() - jCurrentTimeMillis;
                            return;
                        }
                        return;
                    }
                    org.greenrobot.eclipse.jdt.core.I11L i11l2 = children2[i10];
                    String strIL1Iii = i11l2.IL1Iii();
                    int iLastIndexOf = strIL1Iii.lastIndexOf(46);
                    if (iLastIndexOf == str2.length() && str2.regionMatches(0, strIL1Iii, 0, iLastIndexOf) && (i11l2 instanceof org.greenrobot.eclipse.jdt.core.LlLI1)) {
                        IIiI iIiILil = Lil(((org.greenrobot.eclipse.jdt.core.LlLI1) i11l2).mo14474L11I(str2), str3, i3);
                        if (Ilil(iIiILil, i2, true)) {
                            lllii.I1I(iIiILil);
                            break;
                        }
                    }
                    i10++;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m15173LLlI1(java.lang.String r18, org.greenrobot.eclipse.jdt.core.IIi r19, boolean r20, int r21, iiiL.llliI r22) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.llliI.m15173LLlI1(java.lang.String, org.greenrobot.eclipse.jdt.core.I丨Ii, boolean, int, iiiL.llliI):void");
    }

    public static org.greenrobot.eclipse.jdt.core.llI LlLI1(lIlii lilii, LIll lIll, Map map, Function function) {
        org.greenrobot.eclipse.jdt.core.llI lli2;
        org.greenrobot.eclipse.jdt.core.llI lliMo14461iILLL1 = (org.greenrobot.eclipse.jdt.core.llI) map.get(lIll);
        if (lliMo14461iILLL1 != null) {
            if (lliMo14461iILLL1 == f18785I1L11L) {
                return null;
            }
            return lliMo14461iILLL1;
        }
        if (!Objects.equals(lilii, lIll.mo14419i11LL())) {
            org.greenrobot.eclipse.jdt.core.Lil lil = (org.greenrobot.eclipse.jdt.core.Lil) function.apply(lIll);
            if ((lil instanceof ClasspathEntry) && !((ClasspathEntry) lil).llI()) {
                map.put(lIll, f18785I1L11L);
                return null;
            }
        }
        try {
            if (lIll.getKind() == 1) {
                lliMo14461iILLL1 = lIll.mo14419i11LL().mo14478iILLL1();
            }
            if (lliMo14461iILLL1 == null) {
                org.greenrobot.eclipse.jdt.core.Lil lil2 = (org.greenrobot.eclipse.jdt.core.Lil) function.apply(lIll);
                if (lil2 instanceof ClasspathEntry) {
                    if (((ClasspathEntry) lil2).llI() && (lliMo14461iILLL1 = lIll.mo14461iILLL1()) == null) {
                        lliMo14461iILLL1 = ((C1) lIll).illl(lil2);
                    }
                } else if (lIll instanceof iIlLiL) {
                    lliMo14461iILLL1 = lIll.mo14461iILLL1();
                }
            }
            if (lliMo14461iILLL1 != null) {
                lli2 = lliMo14461iILLL1;
            } else {
                lli2 = f18785I1L11L;
            }
            map.put(lIll, lli2);
            return lliMo14461iILLL1;
        } catch (JavaModelException unused) {
            map.put(lIll, f18785I1L11L);
            return null;
        }
    }

    public final IIiI ILL(String str, String str2, LlLLL llLLL, boolean z, p165lil.llI lli2) {
        String str3;
        IIiI iIiI;
        try {
            Map mapIIlL1 = JavaModelManager.m15021().iIlL1(llLLL, z, lli2);
            if (mapIIlL1.size() > 0) {
                if (str == null) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                Map map = (Map) mapIIlL1.get(str3);
                if (map != null && map.size() > 0 && (iIiI = (IIiI) map.get(str2)) != null) {
                    if (JavaModelManager.f18675LlLiLL) {
                        p172ll1lLI.LlLI1.LLL("NameLookup FIND SECONDARY TYPES:");
                        p172ll1lLI.LlLI1.LLL(" -> pkg name: " + str);
                        p172ll1lLI.LlLI1.LLL(" -> type name: " + str2);
                        p172ll1lLI.LlLI1.LLL(" -> project: " + llLLL.IL1Iii());
                        p172ll1lLI.LlLI1.LLL(" -> type: " + iIiI.IL1Iii());
                    }
                    return iIiI;
                }
                return null;
            }
            return null;
        } catch (JavaModelException unused) {
            return null;
        }
    }

    public boolean iIi1(char[][] cArr, LIll[] lIllArr) {
        String strM1960iILilI = p046LIIi.ILil.m1960iILilI(cArr);
        if (strM1960iILilI == null || strM1960iILilI.length() == 0) {
            strM1960iILilI = "";
        }
        L11 l112 = new L11();
        m15166lIII(strM1960iILilI, false, l112, lIllArr);
        IIi[] iIiArrM10362lLi1LL = l112.m10362lLi1LL();
        for (IIi iIi : iIiArrM10362lLi1LL) {
            if (iIi.mo10356IillIi()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii m15167lIlii(String str, String str2, ClasspathEntry classpathEntry, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        org.greenrobot.eclipse.jdt.internal.compiler.env.I1I i1iI11li1 = classpathEntry.I11li1();
        if (i1iI11li1 != null) {
            return i1iI11li1.ILil(p046LIIi.ILil.LlLI1(p046LIIi.ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, str2.toCharArray()), str.toCharArray(), IOUtils.DIR_SEPARATOR_UNIX));
        }
        return iL1Iii;
    }

    public boolean llI(String str, int i, IIiI iIiI, iiiL.llliI lllii, int i2) {
        if (!iIiI.IL1Iii().toLowerCase().startsWith(str)) {
            return false;
        }
        if (i == -1) {
            if (!Ilil(iIiI, i2, true)) {
                return false;
            }
            lllii.I1I(iIiI);
            return true;
        }
        return m15164l1IIi1(str, i, iIiI, lllii, i2);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final boolean m15170lL(String str, IIiI iIiI, boolean z) {
        org.greenrobot.eclipse.jdt.core.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.core.LlLI1) iIiI.getParent();
        String strSubstring = llLI1.IL1Iii().substring(0, llLI1.IL1Iii().lastIndexOf(46));
        if (!strSubstring.equals(iIiI.IL1Iii())) {
            return false;
        }
        if (z) {
            return strSubstring.regionMatches(0, str, 0, str.length());
        }
        return strSubstring.equals(str);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m151741(String str, final iiiL.llliI lllii, final LIll[] lIllArr) {
        final boolean zI11li1 = p046LIIi.ILil.I11li1(str.toCharArray(), p046LIIi.ILil.f1326IL);
        final String lowerCase = str.toLowerCase();
        Arrays.stream(this.f18794.f17515ill).filter(new Predicate() { // from class: iiiL.l1Lll
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return org.greenrobot.eclipse.jdt.internal.core.llliI.m15154IL((Object[]) obj);
            }
        }).filter(new Predicate() { // from class: iiiL.I1IILIIL
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return org.greenrobot.eclipse.jdt.internal.core.llliI.ILil(zI11li1, lowerCase, (Object[]) obj);
            }
        }).forEach(new Consumer() { // from class: iiiL.ill1LI1l
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                org.greenrobot.eclipse.jdt.internal.core.llliI lllii2 = this.f15639ill;
                lllii2.m15168lLi1LL(lllii, lIllArr, lllii2.f18794.I1I((Object[]) obj));
            }
        });
    }
}
