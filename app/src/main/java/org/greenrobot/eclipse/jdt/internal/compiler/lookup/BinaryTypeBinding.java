package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1189lL;
import Il1iLLi.I1L11L;
import Il1iLLi.IillIi;
import Il1iLLi.IlL1ll1;
import Il1iLLi.IliLL1i;
import Il1iLLi.Li1IL1;
import Il1iLLi.LiL1;
import Il1iLLi.LlLLL;
import LlIII.l;
import LlILli11.I11L;
import java.util.ArrayList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IIi;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3739il;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lLi1LL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.iILLL1;
import p18811.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class BinaryTypeBinding extends AbstractC3741ILl {

    /* JADX INFO: renamed from: I1IL丨II1, reason: contains not printable characters */
    public l f18350I1ILII1;

    /* JADX INFO: renamed from: I1丨IL, reason: contains not printable characters */
    public AbstractC3741ILl f18351I1IL;

    /* JADX INFO: renamed from: II丨L, reason: contains not printable characters */
    public AbstractC3741ILl f18352IIL;

    /* JADX INFO: renamed from: I丨ilL丨丨, reason: contains not printable characters */
    public BinaryTypeBinding f18353IilL;

    /* JADX INFO: renamed from: LIIL, reason: collision with root package name */
    public I1L11L[] f32396LIIL;

    /* JADX INFO: renamed from: LIii1II, reason: collision with root package name */
    public ILL f32397LIii1II;

    /* JADX INFO: renamed from: LLl丨lil, reason: contains not printable characters */
    public boolean f18354LLllil;

    /* JADX INFO: renamed from: LL丨il1iI, reason: contains not printable characters */
    public AbstractC3741ILl[] f18355LLil1iI;

    /* JADX INFO: renamed from: ilI丨1ILI, reason: contains not printable characters */
    public int f18356ilI1ILI;

    /* JADX INFO: renamed from: lii1, reason: collision with root package name */
    public ExternalAnnotationStatus f32398lii1;

    /* JADX INFO: renamed from: 丨LL1L11丨, reason: contains not printable characters */
    public C3742il f18357LL1L11;

    /* JADX INFO: renamed from: 丨LLi1丨丨, reason: contains not printable characters */
    public LlLLL[] f18358LLi1;

    /* JADX INFO: renamed from: 丨Li丨lil, reason: contains not printable characters */
    public AbstractC3741ILl[] f18359Lilil;

    /* JADX INFO: renamed from: 丨LlI丨1, reason: contains not printable characters */
    public AbstractC3741ILl f18360LlI1;

    /* JADX INFO: renamed from: 丨li丨lli, reason: contains not printable characters */
    public LlLI1[] f18361lilli;

    /* JADX INFO: renamed from: 丨i丨i1, reason: contains not printable characters */
    public static final char[] f18349ii1 = "TypeQualifierDefault".toCharArray();

    /* JADX INFO: renamed from: i丨, reason: contains not printable characters */
    public static final Ll1[] f18348i = new Ll1[0];

    public enum ExternalAnnotationStatus {
        FROM_SOURCE,
        NOT_EEA_CONFIGURED,
        NO_EEA_FILE,
        TYPE_IS_ANNOTATED;

        private static /* synthetic */ int[] $SWITCH_TABLE$org$eclipse$jdt$internal$compiler$lookup$BinaryTypeBinding$ExternalAnnotationStatus;

        public static /* synthetic */ int[] $SWITCH_TABLE$org$eclipse$jdt$internal$compiler$lookup$BinaryTypeBinding$ExternalAnnotationStatus() {
            int[] iArr = $SWITCH_TABLE$org$eclipse$jdt$internal$compiler$lookup$BinaryTypeBinding$ExternalAnnotationStatus;
            if (iArr != null) {
                return iArr;
            }
            int[] iArr2 = new int[valuesCustom().length];
            try {
                iArr2[FROM_SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr2[NOT_EEA_CONFIGURED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[NO_EEA_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TYPE_IS_ANNOTATED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $SWITCH_TABLE$org$eclipse$jdt$internal$compiler$lookup$BinaryTypeBinding$ExternalAnnotationStatus = iArr2;
            return iArr2;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static ExternalAnnotationStatus[] valuesCustom() {
            ExternalAnnotationStatus[] externalAnnotationStatusArrValuesCustom = values();
            int length = externalAnnotationStatusArrValuesCustom.length;
            ExternalAnnotationStatus[] externalAnnotationStatusArr = new ExternalAnnotationStatus[length];
            System.arraycopy(externalAnnotationStatusArrValuesCustom, 0, externalAnnotationStatusArr, 0, length);
            return externalAnnotationStatusArr;
        }

        public boolean isPotentiallyUnannotatedLib() {
            int i = $SWITCH_TABLE$org$eclipse$jdt$internal$compiler$lookup$BinaryTypeBinding$ExternalAnnotationStatus()[ordinal()];
            if (i != 1 && i != 4) {
                return true;
            }
            return false;
        }
    }

    public BinaryTypeBinding() {
        this.f18350I1ILII1 = null;
        this.f18356ilI1ILI = 0;
        this.f18354LLllil = false;
        this.f32398lii1 = ExternalAnnotationStatus.NOT_EEA_CONFIGURED;
        this.f18353IilL = this;
    }

    /* JADX INFO: renamed from: i丨l, reason: contains not printable characters */
    public static Il1iLLi.ILil[] m14715il(L11I[] l11iArr, C3742il c3742il, char[][][] cArr) {
        int length = l11iArr == null ? 0 : l11iArr.length;
        Il1iLLi.ILil[] iLilArr = length == 0 ? I1I.f18364Ill : new Il1iLLi.ILil[length];
        for (int i = 0; i < length; i++) {
            iLilArr[i] = m14717ll(l11iArr[i], c3742il, cArr);
        }
        return iLilArr;
    }

    /* JADX INFO: renamed from: 丨l丨ILiL, reason: contains not printable characters */
    public static char[][] m14716lILiL(char[] cArr) {
        return p046LIIi.ILil.m1950LIl(IOUtils.DIR_SEPARATOR_UNIX, cArr, 1, cArr.length - 1);
    }

    /* JADX INFO: renamed from: i丨丨L, reason: contains not printable characters */
    public final void m14722iL(org.greenrobot.eclipse.jdt.internal.compiler.env.ILL ill, LlLLL llLLL, boolean z, IIi iIi) {
        boolean z2 = false;
        if (!m14712I1L()) {
            throw new IllegalStateException();
        }
        if (z && (ill.getModifiers() & 16384) != 0) {
            llLLL.f475i1iIiI |= 72057594037927936L;
            return;
        }
        if (!p046LIIi.ILil.m1975l(this.f18399lll.f425ILlLl, TypeConstants.f18505iliiL) && this.f18357LL1L11.m14956ili()) {
            Lil lil = llLLL.f473ILlLl;
            if (lil == null || lil.ill1LI1l() || (lil.f18424ILlLl & 108086391056891904L) != 0 || !lil.I11L()) {
                return;
            }
            int iM14727L = m14727L(ill.getAnnotations());
            if (iM14727L == 0) {
                if (!mo662I11(32, -1)) {
                    return;
                }
            } else if ((iM14727L & 32) == 0) {
                return;
            }
            C3742il c3742il = this.f18357LL1L11;
            llLLL.f473ILlLl = c3742il.m14957lL(lil, new Il1iLLi.ILil[]{c3742il.m14911I()});
            return;
        }
        Lil lil2 = llLLL.f473ILlLl;
        if (lil2 == null || lil2.ill1LI1l()) {
            return;
        }
        L11I[] l11iArrMo2547ILl = iIi != IIi.f32384ILil ? iIi.mo2547ILl(llLLL.f473ILlLl.f18423lilIL, false) : ill.getAnnotations();
        if (l11iArrMo2547ILl != null) {
            for (L11I l11i : l11iArrMo2547ILl) {
                char[] typeName = l11i.getTypeName();
                if (typeName[0] == 'L') {
                    int iI1 = this.f18357LL1L11.I1(m14716lILiL(typeName));
                    if (iI1 == 32) {
                        llLLL.f475i1iIiI |= 72057594037927936L;
                    } else if (iI1 == 64) {
                        llLLL.f475i1iIiI |= 36028797018963968L;
                    }
                    z2 = true;
                    break;
                }
            }
        }
        if (z2 && this.f32398lii1.isPotentiallyUnannotatedLib()) {
            this.f32398lii1 = ExternalAnnotationStatus.TYPE_IS_ANNOTATED;
        }
        if (z2) {
            return;
        }
        int iM14727L2 = m14727L(ill.getAnnotations());
        if (iM14727L2 == 0) {
            if (!mo662I11(32, -1)) {
                return;
            }
        } else if ((iM14727L2 & 32) == 0) {
            return;
        }
        llLLL.f475i1iIiI |= 72057594037927936L;
    }

    /* JADX INFO: renamed from: 丨L丨, reason: contains not printable characters */
    public final int m14727L(L11I[] l11iArr) {
        if (l11iArr == null) {
            return 0;
        }
        int iI11LI = 0;
        for (L11I l11i : l11iArr) {
            if (this.f18357LL1L11.I1(m14716lILiL(l11i.getTypeName())) == 128) {
                iI11LI |= i11LI(l11i, this.f18357LL1L11);
            }
        }
        return iI11LI;
    }

    /* JADX INFO: renamed from: I丨1L, reason: contains not printable characters */
    private boolean m14712I1L() {
        return this == this.f18353IilL;
    }

    public static Object ilii(Object obj, C3742il c3742il, char[][][] cArr, boolean z) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof iILLL1) {
            return obj;
        }
        if (obj instanceof lLi1LL) {
            return c3742il.m14936i1I1I1l(((lLi1LL) obj).IL1Iii(), 0, -1, false, null, cArr, IIi.f32384ILil);
        }
        if (obj instanceof L11I) {
            return m14717ll((L11I) obj, c3742il, cArr);
        }
        if (obj instanceof org.greenrobot.eclipse.jdt.internal.compiler.env.iILLL1) {
            org.greenrobot.eclipse.jdt.internal.compiler.env.iILLL1 iilll1 = (org.greenrobot.eclipse.jdt.internal.compiler.env.iILLL1) obj;
            AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) c3742il.m14936i1I1I1l(iilll1.ILil(), 0, -1, false, null, cArr, IIi.f32384ILil);
            return (!abstractC3741ILl.mo837iLI() || z) ? ((AbstractC3741ILl) m14714iIlI(abstractC3741ILl, c3742il, false)).LLlIiil(iilll1.IL1Iii(), false) : new iILLL1.IL1Iii(abstractC3741ILl, c3742il, iilll1.IL1Iii());
        }
        if (!(obj instanceof Object[])) {
            throw new IllegalStateException();
        }
        Object[] objArr = (Object[]) obj;
        int length = objArr.length;
        if (length == 0) {
            return objArr;
        }
        Object[] objArr2 = new Object[length];
        for (int i = 0; i < length; i++) {
            objArr2[i] = ilii(objArr[i], c3742il, cArr, z);
        }
        return objArr2;
    }

    /* JADX INFO: renamed from: 丨l丨l, reason: contains not printable characters */
    public static Il1iLLi.ILil m14717ll(L11I l11i, C3742il c3742il, char[][][] cArr) {
        RuntimeException runtimeException;
        if ((l11i instanceof LlILli11.IL1Iii) && (runtimeException = ((LlILli11.IL1Iii) l11i).f2095iI1iI) != null) {
            new IllegalStateException("Accessing annotation with decode error", runtimeException).printStackTrace();
        }
        InterfaceC3739il[] interfaceC3739ilArrMo2555IiL = l11i.mo2555IiL();
        int length = interfaceC3739ilArrMo2555IiL == null ? 0 : interfaceC3739ilArrMo2555IiL.length;
        iILLL1[] iilll1Arr = length == 0 ? I1I.f18368I1IlL : new iILLL1[length];
        int i = 0;
        while (i < length) {
            char[][][] cArr2 = cArr;
            iilll1Arr[i] = new iILLL1(interfaceC3739ilArrMo2555IiL[i].getName(), ilii(interfaceC3739ilArrMo2555IiL[i].getValue(), c3742il, cArr2, false), (I1L11L) null);
            i++;
            cArr = cArr2;
        }
        char[] typeName = l11i.getTypeName();
        if (l11i.iIlLiL()) {
            c3742il = c3742il.f18611lILiL;
        }
        C3742il c3742il2 = c3742il;
        return c3742il2.m14946lliiI1(c3742il2.Liil1L1l(typeName, 1, typeName.length - 1, false, cArr), iilll1Arr);
    }

    public final void ILIIiI() {
        AbstractC3741ILl abstractC3741ILlMo581i1lL1l = this.f18352IIL;
        AbstractC3741ILl abstractC3741ILl = null;
        int i = 20;
        int i2 = 0;
        while (abstractC3741ILlMo581i1lL1l != null && !abstractC3741ILlMo581i1lL1l.m147901()) {
            if (Lil.m14849iI1iI(abstractC3741ILlMo581i1lL1l, this) || Lil.m14849iI1iI(abstractC3741ILlMo581i1lL1l, abstractC3741ILl)) {
                abstractC3741ILlMo581i1lL1l.f18424ILlLl |= 131072;
                if (abstractC3741ILlMo581i1lL1l.m14775iIi()) {
                    m14721ili();
                    return;
                }
                return;
            }
            if (i2 == i) {
                i *= 2;
                abstractC3741ILl = abstractC3741ILlMo581i1lL1l;
                i2 = 0;
            }
            if (!abstractC3741ILlMo581i1lL1l.mo572I1ii()) {
                return;
            }
            abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l();
            i2++;
        }
        for (AbstractC3741ILl abstractC3741ILlMo581i1lL1l2 = this; Lil.lIlIl(abstractC3741ILlMo581i1lL1l, abstractC3741ILlMo581i1lL1l2); abstractC3741ILlMo581i1lL1l2 = abstractC3741ILlMo581i1lL1l2.mo581i1lL1l()) {
            abstractC3741ILlMo581i1lL1l2.Ii1I1LlI();
        }
    }

    public boolean ILiL(int i) {
        this.f18356ilI1ILI = i;
        return i != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public void Ii1I1LlI() {
        this.f18424ILlLl |= 768;
    }

    /* JADX INFO: renamed from: L11Li丨, reason: contains not printable characters */
    public final I1L11L m14718L11Li(char[] cArr, char[][][] cArr2) {
        int i;
        Lil[] lilArr;
        int i2;
        char c;
        char[] cArr3 = cArr;
        if (!m14712I1L()) {
            throw new IllegalStateException();
        }
        int i3 = -1;
        while (true) {
            i = i3 + 1;
            if (cArr3[i] == '(') {
                break;
            }
            cArr3 = cArr;
            i3 = i;
        }
        char[] cArr4 = new char[i];
        System.arraycopy(cArr3, 0, cArr4, 0, i);
        Lil[] lilArr2 = I1I.f32409liliiL1;
        int i4 = i;
        int i5 = 0;
        while (true) {
            i4++;
            char c2 = cArr3[i4];
            if (c2 == ')') {
                break;
            }
            if (c2 != '[') {
                i5++;
                if (c2 == 'L') {
                    do {
                        i4++;
                    } while (cArr[i4] != ';');
                }
            }
            cArr3 = cArr;
        }
        if (i5 > 0) {
            lilArr = new Lil[i5];
            int i6 = i3 + 2;
            int i7 = i;
            int i8 = 0;
            while (i8 < i5) {
                while (true) {
                    i7++;
                    c = cArr3[i7];
                    if (c != '[') {
                        break;
                    }
                    cArr3 = cArr;
                }
                if (c == 'L') {
                    do {
                        i7++;
                    } while (cArr3[i7] != ';');
                }
                int i9 = i8;
                int i10 = i7;
                Lil lilM14936i1I1I1l = this.f18357LL1L11.m14936i1I1I1l(cArr3, i6, i10, false, this, cArr2, IIi.f32384ILil);
                if (lilM14936i1I1I1l instanceof IlL1ll1) {
                    lilM14936i1I1I1l = m14714iIlI(lilM14936i1I1I1l, this.f18357LL1L11, true);
                }
                lilArr[i9] = lilM14936i1I1I1l;
                i6 = i10 + 1;
                i8 = i9 + 1;
                i7 = i10;
                cArr3 = cArr;
            }
        } else {
            lilArr = lilArr2;
        }
        int length = lilArr.length;
        for (I1L11L i1l11l : this.f18360LlI1.L11LlL(cArr4, length)) {
            Lil[] lilArr3 = i1l11l.f21547LLl;
            int length2 = lilArr3.length;
            if (length == length2) {
                for (0; i2 < length2; i2 + 1) {
                    i2 = (Lil.lIlIl(lilArr[i2], lilArr3[i2]) && Lil.lIlIl(lilArr[i2].mo569I1L11L(), lilArr3[i2].mo569I1L11L())) ? 0 : i2 + 1;
                }
                return i1l11l;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x033c  */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Il1iLLi.I1L11L LIii(org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1 r28, org.greenrobot.eclipse.jdt.internal.compiler.env.Lil r29, long r30, char[][][] r32) {
        /*
            Method dump skipped, instruction units count: 1116
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding.LIii(org.greenrobot.eclipse.jdt.internal.compiler.env.Ll丨1, org.greenrobot.eclipse.jdt.internal.compiler.env.Lil, long, char[][][]):Il1iLLi.I1L丨11L");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX INFO: renamed from: LLI丨l11l, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m14719LLIl11l(org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1 r18, Il1iLLi.I1L11L r19, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi r20, boolean r21) {
        /*
            Method dump skipped, instruction units count: 551
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding.m14719LLIl11l(org.greenrobot.eclipse.jdt.internal.compiler.env.Ll丨1, Il1iLLi.I1L丨11L, org.greenrobot.eclipse.jdt.internal.compiler.env.I丨Ii, boolean):void");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LLi丨l */
    public Lil mo609LLil() {
        return this.f18353IilL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ce A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x000c, B:6:0x001e, B:8:0x0021, B:10:0x0028, B:13:0x0034, B:14:0x004a, B:16:0x0054, B:17:0x0059, B:19:0x0074, B:21:0x0078, B:22:0x007c, B:24:0x0096, B:25:0x009e, B:27:0x00a4, B:29:0x00b3, B:31:0x00d6, B:33:0x00de, B:35:0x00e4, B:38:0x00f2, B:40:0x00f8, B:42:0x0120, B:44:0x012a, B:46:0x012d, B:48:0x0134, B:50:0x013e, B:68:0x01de, B:70:0x01e6, B:75:0x01f1, B:77:0x01f9, B:79:0x01fd, B:81:0x0203, B:82:0x0208, B:85:0x020f, B:87:0x0217, B:88:0x021c, B:90:0x0220, B:94:0x0237, B:96:0x0241, B:99:0x0249, B:102:0x0250, B:104:0x025a, B:105:0x025f, B:106:0x0261, B:108:0x026b, B:109:0x0270, B:110:0x0272, B:114:0x027d, B:117:0x0281, B:119:0x0287, B:120:0x028f, B:123:0x02a1, B:126:0x02a5, B:128:0x02ab, B:129:0x02b3, B:133:0x02c6, B:135:0x02ce, B:159:0x033f, B:161:0x0345, B:138:0x02e3, B:140:0x02e9, B:142:0x02ef, B:145:0x02f8, B:147:0x0300, B:150:0x0317, B:152:0x0323, B:154:0x0329, B:156:0x0331, B:157:0x033b, B:158:0x033d, B:51:0x015d, B:55:0x017c, B:57:0x0190, B:58:0x0197, B:62:0x01bb, B:64:0x01c4), top: B:178:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0345 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x000c, B:6:0x001e, B:8:0x0021, B:10:0x0028, B:13:0x0034, B:14:0x004a, B:16:0x0054, B:17:0x0059, B:19:0x0074, B:21:0x0078, B:22:0x007c, B:24:0x0096, B:25:0x009e, B:27:0x00a4, B:29:0x00b3, B:31:0x00d6, B:33:0x00de, B:35:0x00e4, B:38:0x00f2, B:40:0x00f8, B:42:0x0120, B:44:0x012a, B:46:0x012d, B:48:0x0134, B:50:0x013e, B:68:0x01de, B:70:0x01e6, B:75:0x01f1, B:77:0x01f9, B:79:0x01fd, B:81:0x0203, B:82:0x0208, B:85:0x020f, B:87:0x0217, B:88:0x021c, B:90:0x0220, B:94:0x0237, B:96:0x0241, B:99:0x0249, B:102:0x0250, B:104:0x025a, B:105:0x025f, B:106:0x0261, B:108:0x026b, B:109:0x0270, B:110:0x0272, B:114:0x027d, B:117:0x0281, B:119:0x0287, B:120:0x028f, B:123:0x02a1, B:126:0x02a5, B:128:0x02ab, B:129:0x02b3, B:133:0x02c6, B:135:0x02ce, B:159:0x033f, B:161:0x0345, B:138:0x02e3, B:140:0x02e9, B:142:0x02ef, B:145:0x02f8, B:147:0x0300, B:150:0x0317, B:152:0x0323, B:154:0x0329, B:156:0x0331, B:157:0x033b, B:158:0x033d, B:51:0x015d, B:55:0x017c, B:57:0x0190, B:58:0x0197, B:62:0x01bb, B:64:0x01c4), top: B:178:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x020e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d5 A[PHI: r2
  0x00d5: PHI (r2v5 Il1iLLi.Li1丨IL1) = (r2v4 Il1iLLi.Li1丨IL1), (r2v36 Il1iLLi.Li1丨IL1) binds: [B:26:0x00a2, B:28:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0208 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x000c, B:6:0x001e, B:8:0x0021, B:10:0x0028, B:13:0x0034, B:14:0x004a, B:16:0x0054, B:17:0x0059, B:19:0x0074, B:21:0x0078, B:22:0x007c, B:24:0x0096, B:25:0x009e, B:27:0x00a4, B:29:0x00b3, B:31:0x00d6, B:33:0x00de, B:35:0x00e4, B:38:0x00f2, B:40:0x00f8, B:42:0x0120, B:44:0x012a, B:46:0x012d, B:48:0x0134, B:50:0x013e, B:68:0x01de, B:70:0x01e6, B:75:0x01f1, B:77:0x01f9, B:79:0x01fd, B:81:0x0203, B:82:0x0208, B:85:0x020f, B:87:0x0217, B:88:0x021c, B:90:0x0220, B:94:0x0237, B:96:0x0241, B:99:0x0249, B:102:0x0250, B:104:0x025a, B:105:0x025f, B:106:0x0261, B:108:0x026b, B:109:0x0270, B:110:0x0272, B:114:0x027d, B:117:0x0281, B:119:0x0287, B:120:0x028f, B:123:0x02a1, B:126:0x02a5, B:128:0x02ab, B:129:0x02b3, B:133:0x02c6, B:135:0x02ce, B:159:0x033f, B:161:0x0345, B:138:0x02e3, B:140:0x02e9, B:142:0x02ef, B:145:0x02f8, B:147:0x0300, B:150:0x0317, B:152:0x0323, B:154:0x0329, B:156:0x0331, B:157:0x033b, B:158:0x033d, B:51:0x015d, B:55:0x017c, B:57:0x0190, B:58:0x0197, B:62:0x01bb, B:64:0x01c4), top: B:178:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x020f A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x000c, B:6:0x001e, B:8:0x0021, B:10:0x0028, B:13:0x0034, B:14:0x004a, B:16:0x0054, B:17:0x0059, B:19:0x0074, B:21:0x0078, B:22:0x007c, B:24:0x0096, B:25:0x009e, B:27:0x00a4, B:29:0x00b3, B:31:0x00d6, B:33:0x00de, B:35:0x00e4, B:38:0x00f2, B:40:0x00f8, B:42:0x0120, B:44:0x012a, B:46:0x012d, B:48:0x0134, B:50:0x013e, B:68:0x01de, B:70:0x01e6, B:75:0x01f1, B:77:0x01f9, B:79:0x01fd, B:81:0x0203, B:82:0x0208, B:85:0x020f, B:87:0x0217, B:88:0x021c, B:90:0x0220, B:94:0x0237, B:96:0x0241, B:99:0x0249, B:102:0x0250, B:104:0x025a, B:105:0x025f, B:106:0x0261, B:108:0x026b, B:109:0x0270, B:110:0x0272, B:114:0x027d, B:117:0x0281, B:119:0x0287, B:120:0x028f, B:123:0x02a1, B:126:0x02a5, B:128:0x02ab, B:129:0x02b3, B:133:0x02c6, B:135:0x02ce, B:159:0x033f, B:161:0x0345, B:138:0x02e3, B:140:0x02e9, B:142:0x02ef, B:145:0x02f8, B:147:0x0300, B:150:0x0317, B:152:0x0323, B:154:0x0329, B:156:0x0331, B:157:0x033b, B:158:0x033d, B:51:0x015d, B:55:0x017c, B:57:0x0190, B:58:0x0197, B:62:0x01bb, B:64:0x01c4), top: B:178:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0220 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x000c, B:6:0x001e, B:8:0x0021, B:10:0x0028, B:13:0x0034, B:14:0x004a, B:16:0x0054, B:17:0x0059, B:19:0x0074, B:21:0x0078, B:22:0x007c, B:24:0x0096, B:25:0x009e, B:27:0x00a4, B:29:0x00b3, B:31:0x00d6, B:33:0x00de, B:35:0x00e4, B:38:0x00f2, B:40:0x00f8, B:42:0x0120, B:44:0x012a, B:46:0x012d, B:48:0x0134, B:50:0x013e, B:68:0x01de, B:70:0x01e6, B:75:0x01f1, B:77:0x01f9, B:79:0x01fd, B:81:0x0203, B:82:0x0208, B:85:0x020f, B:87:0x0217, B:88:0x021c, B:90:0x0220, B:94:0x0237, B:96:0x0241, B:99:0x0249, B:102:0x0250, B:104:0x025a, B:105:0x025f, B:106:0x0261, B:108:0x026b, B:109:0x0270, B:110:0x0272, B:114:0x027d, B:117:0x0281, B:119:0x0287, B:120:0x028f, B:123:0x02a1, B:126:0x02a5, B:128:0x02ab, B:129:0x02b3, B:133:0x02c6, B:135:0x02ce, B:159:0x033f, B:161:0x0345, B:138:0x02e3, B:140:0x02e9, B:142:0x02ef, B:145:0x02f8, B:147:0x0300, B:150:0x0317, B:152:0x0323, B:154:0x0329, B:156:0x0331, B:157:0x033b, B:158:0x033d, B:51:0x015d, B:55:0x017c, B:57:0x0190, B:58:0x0197, B:62:0x01bb, B:64:0x01c4), top: B:178:0x000c }] */
    /* JADX WARN: Type inference failed for: r0v15, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il] */
    /* JADX WARN: Type inference failed for: r1v0, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding, org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding, org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding, org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r1v6, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding] */
    /* JADX WARN: Type inference failed for: r1v8, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r1v9, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding] */
    /* JADX WARN: Type inference failed for: r3v4, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l] */
    /* JADX WARN: Type inference failed for: r5v4, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il] */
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
    public void Ll11(org.greenrobot.eclipse.jdt.internal.compiler.env.Lil r30, boolean r31) {
        /*
            Method dump skipped, instruction units count: 880
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding.Ll11(org.greenrobot.eclipse.jdt.internal.compiler.env.Lil, boolean):void");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iL1丨1ll */
    public Lil mo577iL11ll() {
        return this.f18353IilL;
    }

    /* JADX INFO: renamed from: i丨iIiiL, reason: contains not printable characters */
    public final AbstractC3741ILl[] m14720iiIiiL() {
        if ((this.f18424ILlLl & 268435456) != 0) {
            return this.f18355LLil1iI;
        }
        if (!this.f18354LLllil) {
            AbstractC3741ILl[] abstractC3741ILlArr = this.f18355LLil1iI;
            int length = abstractC3741ILlArr.length;
            if (length > 1) {
                AbstractC3741ILl.IlLLII1I(abstractC3741ILlArr, 0, length);
            }
            this.f18354LLllil = true;
        }
        return this.f18355LLil1iI;
    }

    /* JADX INFO: renamed from: i丨li丨, reason: contains not printable characters */
    public final void m14721ili() {
        AbstractC3741ILl abstractC3741ILl = null;
        for (AbstractC3741ILl abstractC3741ILlMo581i1lL1l = this.f18352IIL; abstractC3741ILlMo581i1lL1l != null; abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l()) {
            long j = abstractC3741ILlMo581i1lL1l.f18424ILlLl;
            if ((j & 512) != 0 && (abstractC3741ILl instanceof BinaryTypeBinding)) {
                ((BinaryTypeBinding) abstractC3741ILl).f18352IIL = this.f18357LL1L11.I1IILIIL(TypeConstants.f18510iLI, null);
                return;
            } else {
                abstractC3741ILlMo581i1lL1l.f18424ILlLl = j | 512;
                abstractC3741ILl = abstractC3741ILlMo581i1lL1l;
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public int lILi1lLl() {
        return this.f18356ilI1ILI;
    }

    /* JADX INFO: renamed from: liIl丨il, reason: contains not printable characters */
    public final void m14723liIlil(LlLI1 llLI1, LlLI1[] llLI1Arr, Li1IL1 li1IL1, char[][][] cArr, IIi iIi) {
        AbstractC3741ILl abstractC3741ILlL1Lll;
        short s;
        AbstractC3741ILl abstractC3741ILl;
        AbstractC3741ILl[] abstractC3741ILlArr;
        if (!m14712I1L()) {
            throw new IllegalStateException();
        }
        int iM1949L111 = p046LIIi.ILil.m1949L111(AbstractJsonLexerKt.COLON, li1IL1.f21604IL1Iii, li1IL1.f21605ILil) + 1;
        li1IL1.f21605ILil = iM1949L111;
        if (li1IL1.f21604IL1Iii[iM1949L111] == ':') {
            abstractC3741ILlL1Lll = this.f18357LL1L11.l1Lll(TypeConstants.f18510iLI, null);
            s = (short) 1;
            abstractC3741ILl = null;
        } else {
            short s2 = (short) 1;
            Lil lilM14928iI1LI = this.f18357LL1L11.m14928iI1LI(li1IL1, llLI1Arr, this, cArr, iIi.mo2548IL((short) 0));
            abstractC3741ILlL1Lll = lilM14928iI1LI instanceof AbstractC3741ILl ? (AbstractC3741ILl) lilM14928iI1LI : this.f18357LL1L11.l1Lll(TypeConstants.f18510iLI, null);
            s = s2;
            abstractC3741ILl = abstractC3741ILlL1Lll;
        }
        llLI1.f18398iLLILi |= 33554432;
        llLI1.LliLiLl(abstractC3741ILlL1Lll);
        if (li1IL1.f21604IL1Iii[li1IL1.f21605ILil] == ':') {
            ArrayList arrayList = new ArrayList(2);
            while (true) {
                li1IL1.f21605ILil++;
                short s3 = (short) (s + 1);
                arrayList.add(this.f18357LL1L11.m14928iI1LI(li1IL1, llLI1Arr, this, cArr, iIi.mo2548IL(s)));
                if (li1IL1.f21604IL1Iii[li1IL1.f21605ILil] != ':') {
                    break;
                } else {
                    s = s3;
                }
            }
            abstractC3741ILlArr = new AbstractC3741ILl[arrayList.size()];
            arrayList.toArray(abstractC3741ILlArr);
        } else {
            abstractC3741ILlArr = null;
        }
        if (abstractC3741ILlArr == null) {
            abstractC3741ILlArr = I1I.f18366iI1II;
        }
        llLI1.m14877iL(abstractC3741ILlArr);
        if (abstractC3741ILl == null) {
            AbstractC3741ILl[] abstractC3741ILlArr2 = llLI1.f32462LIIL;
            abstractC3741ILl = abstractC3741ILlArr2.length != 0 ? abstractC3741ILlArr2[0] : null;
        }
        llLI1.LiiLIiIL(abstractC3741ILl);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: l丨liiI1 */
    public AbstractC3741ILl mo764lliiI1() {
        if ((this.f18424ILlLl & 134217728) == 0) {
            return this.f18360LlI1;
        }
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) m14714iIlI(this.f18360LlI1, this.f18357LL1L11, false);
        this.f18360LlI1 = abstractC3741ILl;
        this.f18424ILlLl &= -134217729;
        return abstractC3741ILl;
    }

    /* JADX INFO: renamed from: 丨L1I1Ll, reason: contains not printable characters */
    public final LlLI1[] m14726L1I1Ll(Li1IL1 li1IL1, boolean z, char[][][] cArr, IIi iIi, boolean z2) {
        char[][][] cArr2;
        int i;
        if (!m14712I1L()) {
            throw new IllegalStateException();
        }
        Li1IL1 li1IL12 = li1IL1;
        char[] cArr3 = li1IL12.f21604IL1Iii;
        int length = cArr3.length;
        ArrayList arrayList = new ArrayList(1);
        int i2 = 0;
        int i3 = 1;
        boolean z3 = true;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i3 >= length) {
                cArr2 = cArr;
                break;
            }
            char c = cArr3[i3];
            if (c != ';') {
                if (c == '<') {
                    i4++;
                } else if (c == '>') {
                    cArr2 = cArr;
                    i4--;
                    if (i4 < 0) {
                        break;
                    }
                } else if (z3) {
                    LlLI1 llLI1 = new LlLI1(p046LIIi.ILil.iI(cArr3, i3, p046LIIi.ILil.m1949L111(AbstractJsonLexerKt.COLON, cArr3, i3)), this, i5, this.f18357LL1L11);
                    int i6 = i5 + 1;
                    Il1iLLi.ILil[] iLilArrM14715il = m14715il(iIi.mo2553lLi1LL(z2, i5).mo2547ILl(0, false), this.f18357LL1L11, cArr);
                    if (iLilArrM14715il != null && iLilArrM14715il != I1I.f18364Ill) {
                        llLI1.mo587IiIi(iLilArrM14715il, this.f18357LL1L11.f18600i1i.f19117iiIIi11);
                    }
                    arrayList.add(llLI1);
                    i5 = i6;
                    z3 = false;
                }
            } else if (i4 == 0 && (i = i3 + 1) < length && cArr3[i] != ':') {
                z3 = true;
            }
            i3++;
            li1IL12 = li1IL1;
        }
        LlLI1[] llLI1Arr = new LlLI1[i5];
        arrayList.toArray(llLI1Arr);
        if (z) {
            this.f18361lilli = llLI1Arr;
        }
        while (i2 < i5) {
            m14723liIlil(llLI1Arr[i2], llLI1Arr, li1IL12, cArr2, iIi.mo2554il(z2, i2));
            LlLI1[] llLI1Arr2 = llLI1Arr;
            if (this.f32398lii1.isPotentiallyUnannotatedLib() && llLI1Arr2[i2].I1()) {
                this.f32398lii1 = ExternalAnnotationStatus.TYPE_IS_ANNOTATED;
            }
            i2++;
            cArr2 = cArr;
            llLI1Arr = llLI1Arr2;
            li1IL12 = li1IL1;
        }
        return llLI1Arr;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x010d  */
    /* JADX INFO: renamed from: 丨li, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m14728li(org.greenrobot.eclipse.jdt.internal.compiler.env.ILL[] r21, org.greenrobot.eclipse.jdt.internal.compiler.env.Lil r22, long r23, char[][][] r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding.m14728li(org.greenrobot.eclipse.jdt.internal.compiler.env.ILL[], org.greenrobot.eclipse.jdt.internal.compiler.env.Lil, long, char[][][]):void");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨 */
    public Lil mo598(Lil lil) {
        BinaryTypeBinding binaryTypeBinding = new BinaryTypeBinding(this);
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) lil;
        binaryTypeBinding.f18360LlI1 = abstractC3741ILl;
        if (abstractC3741ILl != null) {
            binaryTypeBinding.f18424ILlLl |= 134217728;
        } else {
            binaryTypeBinding.f18424ILlLl &= -134217729;
        }
        binaryTypeBinding.f18424ILlLl |= 268435456;
        return binaryTypeBinding;
    }

    /* JADX INFO: renamed from: 丨丨1lIii, reason: contains not printable characters */
    public final Ll1[] m147291lIii(Ll1[] ll1Arr, org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, long j, char[][][] cArr) {
        int i;
        int i2;
        int i3;
        int i4;
        Ll1[] ll1Arr2 = ll1Arr;
        if (!m14712I1L()) {
            throw new IllegalStateException();
        }
        C3742il c3742il = this.f18357LL1L11;
        boolean z = c3742il.f32601iLl;
        boolean z2 = true;
        c3742il.f32601iLl = true;
        int i5 = 0;
        int[] iArr = null;
        if (ll1Arr2 != null) {
            try {
                int length = ll1Arr2.length;
                if (j >= 3211264) {
                    z2 = false;
                }
                int i6 = length;
                int i7 = i6;
                int i8 = -1;
                while (true) {
                    i6--;
                    if (i6 < 0) {
                        break;
                    }
                    Ll1 ll1 = ll1Arr2[i6];
                    if ((ll1.getModifiers() & 4096) != 0) {
                        if (!z2 || (ll1.getModifiers() & 64) == 0) {
                            if (iArr == null) {
                                iArr = new int[ll1Arr2.length];
                            }
                            iArr[i6] = -1;
                            i7--;
                        }
                    } else if (i8 == -1) {
                        char[] selector = ll1.getSelector();
                        if (selector.length == 8 && selector[0] == '<') {
                            i7--;
                            i8 = i6;
                        }
                    }
                }
                i = i7;
                i2 = i8;
                i3 = length;
            } catch (Throwable th) {
                this.f18357LL1L11.f32601iLl = z;
                throw th;
            }
        } else {
            i = 0;
            i3 = 0;
            i2 = -1;
        }
        int[] iArr2 = iArr;
        if (i == 0) {
            this.f32396LIIL = I1I.f18362I1l;
            ll1Arr2 = f18348i;
        } else {
            boolean zI1i = I1i();
            I1L11L[] i1l11lArr = new I1L11L[i];
            if (i != i3) {
                Ll1[] ll1Arr3 = new Ll1[i];
                int i9 = 0;
                while (i5 < i3) {
                    if (i2 == i5 || (iArr2 != null && iArr2[i5] == -1)) {
                        i4 = i5;
                    } else {
                        int i10 = i5;
                        i4 = i10;
                        I1L11L i1l11lLIii = LIii(ll1Arr2[i10], lil, j, cArr);
                        if (zI1i) {
                            i1l11lLIii.f359lilIL |= 262144;
                        }
                        ll1Arr3[i9] = ll1Arr2[i4];
                        int i11 = i9 + 1;
                        i1l11lArr[i9] = i1l11lLIii;
                        i9 = i11;
                    }
                    i5 = i4 + 1;
                }
                this.f32396LIIL = i1l11lArr;
                this.f18357LL1L11.f32601iLl = z;
                return ll1Arr3;
            }
            for (int i12 = 0; i12 < i3; i12++) {
                I1L11L i1l11lLIii2 = LIii(ll1Arr2[i12], lil, j, cArr);
                if (zI1i) {
                    i1l11lLIii2.f359lilIL |= 262144;
                }
                i1l11lArr[i12] = i1l11lLIii2;
            }
            this.f32396LIIL = i1l11lArr;
        }
        this.f18357LL1L11.f32601iLl = z;
        return ll1Arr2;
    }

    /* JADX INFO: renamed from: LLi丨, reason: contains not printable characters */
    public static int m14713LLi(AbstractC3741ILl abstractC3741ILl) {
        iILLL1[] iilll1ArrMo567iILLL1;
        for (Il1iLLi.ILil iLil : abstractC3741ILl.mo518il()) {
            if (p046LIIi.ILil.I11li1(iLil.mo568lLi1LL().f32435l1[iLil.f21567IL1Iii.f32435l1.length - 1], f18349ii1) && (iilll1ArrMo567iILLL1 = iLil.mo567iILLL1()) != null) {
                for (iILLL1 iilll1 : iilll1ArrMo567iILLL1) {
                    if (p046LIIi.ILil.I11li1(iilll1.ILil(), TypeConstants.f32536i1)) {
                        Object objI1I = iilll1.I1I();
                        if (objI1I instanceof Object[]) {
                            Object[] objArr = (Object[]) objI1I;
                            int iLLlIiil = 0;
                            for (Object obj : objArr) {
                                iLLlIiil |= Annotation.LLlIiil(obj);
                            }
                            return iLLlIiil;
                        }
                        return Annotation.LLlIiil(objI1I);
                    }
                }
            }
        }
        return 0;
    }

    private LlLLL LiiLIiIL(LlLLL llLLL) {
        if (!m14712I1L()) {
            return this.f18353IilL.LiiLIiIL(llLLL);
        }
        if ((llLLL.f472lilIL & 33554432) == 0) {
            return llLLL;
        }
        Lil lilM14714iIlI = m14714iIlI(llLLL.f473ILlLl, this.f18357LL1L11, true);
        llLLL.f473ILlLl = lilM14714iIlI;
        if ((lilM14714iIlI.f18424ILlLl & 128) != 0) {
            llLLL.f475i1iIiI |= 128;
        }
        llLLL.f472lilIL &= -33554433;
        return llLLL;
    }

    public static int i11LI(L11I l11i, C3742il c3742il) {
        char[][] cArrM14716lILiL = m14716lILiL(l11i.getTypeName());
        InterfaceC3739il[] interfaceC3739ilArrMo2555IiL = l11i.mo2555IiL();
        if (interfaceC3739ilArrMo2555IiL != null && interfaceC3739ilArrMo2555IiL.length != 0) {
            if (interfaceC3739ilArrMo2555IiL.length > 0) {
                int iLLIIllII = 0;
                for (InterfaceC3739il interfaceC3739il : interfaceC3739ilArrMo2555IiL) {
                    iLLIIllII |= Annotation.LLIIllII(interfaceC3739il.getValue());
                }
                return iLLIIllII;
            }
            return 2;
        }
        AbstractC3741ILl abstractC3741ILlM14927iIl1il = c3742il.m14927iIl1il(cArrM14716lILiL, c3742il.f18608Li);
        if (abstractC3741ILlM14927iIl1il == null) {
            return 0;
        }
        if (abstractC3741ILlM14927iIl1il.mo837iLI()) {
            abstractC3741ILlM14927iIl1il = ((IlL1ll1) abstractC3741ILlM14927iIl1il).m838ili(c3742il, false);
        }
        int iM14713LLi = m14713LLi(abstractC3741ILlM14927iIl1il);
        if (iM14713LLi != 0) {
            return iM14713LLi;
        }
        I1L11L[] i1l11lArrLiIi = abstractC3741ILlM14927iIl1il.liIi();
        if (i1l11lArrLiIi != null && i1l11lArrLiIi.length == 1) {
            return Annotation.LLIIllII(i1l11lArrLiIi[0].m525());
        }
        return 56;
    }

    /* JADX INFO: renamed from: iIl丨I, reason: contains not printable characters */
    public static Lil m14714iIlI(Lil lil, C3742il c3742il, boolean z) {
        int iMo507llL1ii = lil.mo507llL1ii();
        if (iMo507llL1ii != 68) {
            if (iMo507llL1ii != 260) {
                if (iMo507llL1ii != 516) {
                    if (iMo507llL1ii != 2052) {
                        if (iMo507llL1ii != 4100) {
                            if (iMo507llL1ii != 8196) {
                                if (lil instanceof IlL1ll1) {
                                    return ((IlL1ll1) lil).m838ili(c3742il, z);
                                }
                                if (z) {
                                    return c3742il.iIlLiL(lil);
                                }
                            }
                        } else {
                            ((LlLI1) lil).m14873iIlI();
                            return lil;
                        }
                    } else if (z) {
                        return c3742il.iIlLiL(lil);
                    }
                }
                return ((IliLL1i) lil).m593li();
            }
            ((lIiI) lil).m148991lIii();
            return lil;
        }
        IL1Iii iL1Iii = (IL1Iii) lil;
        Lil lil2 = iL1Iii.f32412l1;
        m14714iIlI(lil2, c3742il, z);
        if (lil2.I1() && c3742il.m14956ili()) {
            if (iL1Iii.f18373IIiI == null) {
                iL1Iii.f18373IIiI = new long[iL1Iii.f32411iIL + 1];
            }
            iL1Iii.f18373IIiI[iL1Iii.f32411iIL] = lil2.f18424ILlLl & 108086391056891904L;
        }
        return lil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public I1L11L[] II() {
        if (!m14712I1L()) {
            return this.f18353IilL.II();
        }
        return this.f32396LIIL;
    }

    public void III(AbstractC3741ILl abstractC3741ILl) {
        for (AbstractC3741ILl abstractC3741ILl2 : abstractC3741ILl.mo654LillIL()) {
            abstractC3741ILl2.f18424ILlLl = 4611686018427387904L | abstractC3741ILl2.f18424ILlLl;
            III(abstractC3741ILl2);
        }
        I1L11L[] i1l11lArrII = abstractC3741ILl.II();
        if (i1l11lArrII != null) {
            for (I1L11L i1l11l : i1l11lArrII) {
                i1l11l.f358ilILI |= 4611686018427387904L;
            }
        }
        LlLLL[] llLLLArrMo6601l1 = abstractC3741ILl.mo6601l1();
        if (llLLLArrMo6601l1 != null) {
            for (LlLLL llLLL : llLLLArrMo6601l1) {
                llLLL.f475i1iIiI |= 4611686018427387904L;
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public Il1iLLi.ILil[] Ii11i(I1I i1i) {
        if (!m14712I1L()) {
            return this.f18353IilL.Ii11i(i1i);
        }
        return Il1iLLi.ILil.IL1Iii(super.Ii11i(i1i), i1i.mo490L11I(), this.f18357LL1L11);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public Lil IlILI() {
        if (!I1()) {
            return this;
        }
        Il1iLLi.ILil[] iLilArrM14908I1L11L = this.f18357LL1L11.m14908I1L11L(this.f18425II);
        if (iLilArrM14908I1L11L.length > 0) {
            return this.f18357LL1L11.m14957lL(this.f18353IilL, iLilArrM14908I1L11L);
        }
        return this.f18353IilL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: I丨1丨丨丨ii */
    public boolean mo572I1ii() {
        if (!m14712I1L()) {
            return this.f18353IilL.mo572I1ii();
        }
        if ((this.f18424ILlLl & 100663296) == 0) {
            return true;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public I1L11L[] L11LlL(char[] cArr, int i) {
        if (!m14712I1L()) {
            return this.f18353IilL.L11LlL(cArr, i);
        }
        long j = this.f18424ILlLl;
        if ((32768 & j) != 0) {
            return mo632LlLiLL(cArr);
        }
        int i2 = 0;
        if ((j & 16384) == 0) {
            I1L11L[] i1l11lArr = this.f32396LIIL;
            int length = i1l11lArr.length;
            if (length > 1) {
                AbstractC3741ILl.lI(i1l11lArr, 0, length);
            }
            this.f18424ILlLl = 16384 | this.f18424ILlLl;
        }
        long jI1i1LL1 = AbstractC3741ILl.I1i1LL1(cArr, this.f32396LIIL);
        if (jI1i1LL1 >= 0) {
            int i3 = (int) jI1i1LL1;
            int i4 = (int) (jI1i1LL1 >> 32);
            int i5 = (i4 - i3) + 1;
            int i6 = 0;
            for (int i7 = i3; i7 <= i4; i7++) {
                if (this.f32396LIIL[i7].m522(i)) {
                    i6++;
                }
            }
            if (i6 == 0) {
                I1L11L[] i1l11lArr2 = new I1L11L[i5];
                while (i3 <= i4) {
                    i1l11lArr2[i2] = LliLiLl(this.f32396LIIL[i3]);
                    i3++;
                    i2++;
                }
                return i1l11lArr2;
            }
            I1L11L[] i1l11lArr3 = new I1L11L[i6];
            while (i3 <= i4) {
                if (this.f32396LIIL[i3].m522(i)) {
                    i1l11lArr3[i2] = LliLiLl(this.f32396LIIL[i3]);
                    i2++;
                }
                i3++;
            }
            return i1l11lArr3;
        }
        return I1I.f18362I1l;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public boolean mo627L111(AbstractC1188ili abstractC1188ili) {
        if (abstractC1188ili.mo878LL().llI(this.f18399lll) && super.mo627L111(abstractC1188ili)) {
            return true;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean L1iI1(int i) {
        if (!m14712I1L()) {
            return this.f18353IilL.L1iI1(i);
        }
        C3742il c3742il = this.f18357LL1L11;
        boolean z = c3742il.f32601iLl;
        c3742il.f32601iLl = true;
        try {
            mo581i1lL1l();
            mo589L();
            this.f18357LL1L11.f32601iLl = z;
            if ((i & this.f32433IiIllLI) != 0) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            this.f18357LL1L11.f32601iLl = z;
            throw th;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LI丨丨l丨l */
    public AbstractC3741ILl mo628LIll() {
        if (m14712I1L()) {
            AbstractC3741ILl abstractC3741ILl = this.f18351I1IL;
            if (abstractC3741ILl instanceof IlL1ll1) {
                this.f18351I1IL = (AbstractC3741ILl) m14714iIlI(abstractC3741ILl, this.f18357LL1L11, false);
            }
            return this.f18351I1IL;
        }
        throw new IllegalStateException();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public I1L11L LLIIllII(char[] cArr, Lil[] lilArr, C1189lL c1189lL) {
        boolean z;
        if (!m14712I1L()) {
            return this.f18353IilL.LLIIllII(cArr, lilArr, c1189lL);
        }
        if ((this.f18424ILlLl & 16384) == 0) {
            I1L11L[] i1l11lArr = this.f32396LIIL;
            int length = i1l11lArr.length;
            if (length > 1) {
                AbstractC3741ILl.lI(i1l11lArr, 0, length);
            }
            this.f18424ILlLl = 16384 | this.f18424ILlLl;
        }
        int length2 = lilArr.length;
        long jI1i1LL1 = AbstractC3741ILl.I1i1LL1(cArr, this.f32396LIIL);
        if (jI1i1LL1 >= 0) {
            int i = (int) jI1i1LL1;
            int i2 = (int) (jI1i1LL1 >> 32);
            z = true;
            while (i <= i2) {
                I1L11L i1l11l = this.f32396LIIL[i];
                if (i1l11l.f21547LLl.length == length2) {
                    LliLiLl(i1l11l);
                    Lil[] lilArr2 = i1l11l.f21547LLl;
                    for (int i3 = 0; i3 < length2; i3++) {
                        if (Lil.lIlIl(lilArr2[i3], lilArr[i3])) {
                            break;
                        }
                    }
                    return i1l11l;
                }
                i++;
                z = false;
            }
        } else {
            z = true;
        }
        if (z) {
            if (LII()) {
                if (mo589L().length == 1) {
                    if (c1189lL != null) {
                        c1189lL.LLlIiil(this.f18359Lilil[0]);
                    }
                    return this.f18359Lilil[0].LLIIllII(cArr, lilArr, c1189lL);
                }
                return null;
            }
            if (mo581i1lL1l() != null) {
                if (c1189lL != null) {
                    c1189lL.LLlIiil(this.f18352IIL);
                }
                return this.f18352IIL.LLIIllII(cArr, lilArr, c1189lL);
            }
            return null;
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public LlLLL LLlIiil(char[] cArr, boolean z) {
        if (!m14712I1L()) {
            return this.f18353IilL.LLlIiil(cArr, z);
        }
        if ((this.f18424ILlLl & 4096) == 0) {
            LlLLL[] llLLLArr = this.f18358LLi1;
            int length = llLLLArr.length;
            if (length > 1) {
                AbstractC3741ILl.m14763IILLI(llLLLArr, 0, length);
            }
            this.f18424ILlLl |= 4096;
        }
        LlLLL llLLLM14764iIL = AbstractC3741ILl.m14764iIL(cArr, this.f18358LLi1);
        if (z && llLLLM14764iIL != null) {
            return LiiLIiIL(llLLLM14764iIL);
        }
        return llLLLM14764iIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public AbstractC3741ILl Li1iLi(char[] cArr) {
        if (!m14712I1L()) {
            AbstractC3741ILl abstractC3741ILlLi1iLi = this.f18353IilL.Li1iLi(cArr);
            if (abstractC3741ILlLi1iLi == null) {
                return null;
            }
            return this.f18357LL1L11.m14959(abstractC3741ILlLi1iLi, this);
        }
        AbstractC3741ILl[] abstractC3741ILlArrM14720iiIiiL = m14720iiIiiL();
        if (!this.f18354LLllil) {
            int length = abstractC3741ILlArrM14720iiIiiL.length;
            while (true) {
                length--;
                if (length < 0) {
                    return null;
                }
                AbstractC3741ILl abstractC3741ILl = abstractC3741ILlArrM14720iiIiiL[length];
                if (abstractC3741ILl instanceof IlL1ll1) {
                    char[] cArr2 = abstractC3741ILl.f32434iIL;
                    char[][] cArr3 = this.f32435l1;
                    int length2 = cArr3[cArr3.length - 1].length + 1;
                    if (cArr2.length == cArr.length + length2 && p046LIIi.ILil.m1957LlLLL(cArr, cArr2, length2, true)) {
                        AbstractC3741ILl abstractC3741ILl2 = (AbstractC3741ILl) m14714iIlI(abstractC3741ILl, this.f18357LL1L11, false);
                        abstractC3741ILlArrM14720iiIiiL[length] = abstractC3741ILl2;
                        return abstractC3741ILl2;
                    }
                } else if (p046LIIi.ILil.I11li1(cArr, abstractC3741ILl.f32434iIL)) {
                    return abstractC3741ILl;
                }
            }
        } else {
            int iIlll = AbstractC3741ILl.illl(cArr, abstractC3741ILlArrM14720iiIiiL);
            if (iIlll < 0) {
                return null;
            }
            return abstractC3741ILlArrM14720iiIiiL[iIlll];
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean Li1l() {
        if (m14712I1L()) {
            if (this.f18351I1IL != null) {
                return true;
            }
            return false;
        }
        throw new IllegalStateException();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: Lii1i丨i */
    public I1L11L mo631Lii1ii(Lil[] lilArr) {
        if (!m14712I1L()) {
            return this.f18353IilL.mo631Lii1ii(lilArr);
        }
        if ((this.f18424ILlLl & 16384) == 0) {
            I1L11L[] i1l11lArr = this.f32396LIIL;
            int length = i1l11lArr.length;
            if (length > 1) {
                AbstractC3741ILl.lI(i1l11lArr, 0, length);
            }
            this.f18424ILlLl = 16384 | this.f18424ILlLl;
        }
        int length2 = lilArr.length;
        long jI1i1LL1 = AbstractC3741ILl.I1i1LL1(TypeConstants.f32553ilii, this.f32396LIIL);
        if (jI1i1LL1 >= 0) {
            int i = (int) (jI1i1LL1 >> 32);
            for (int i2 = (int) jI1i1LL1; i2 <= i; i2++) {
                I1L11L i1l11l = this.f32396LIIL[i2];
                if (i1l11l.f21547LLl.length == length2) {
                    LliLiLl(i1l11l);
                    Lil[] lilArr2 = i1l11l.f21547LLl;
                    for (int i3 = 0; i3 < length2; i3++) {
                        if (Lil.lIlIl(lilArr2[i3], lilArr[i3])) {
                            break;
                        }
                    }
                    return i1l11l;
                }
            }
            return null;
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public I1L11L[] mo632LlLiLL(char[] cArr) {
        if (!m14712I1L()) {
            return this.f18353IilL.mo632LlLiLL(cArr);
        }
        long j = this.f18424ILlLl;
        int i = 0;
        if ((j & 32768) != 0) {
            long jI1i1LL1 = AbstractC3741ILl.I1i1LL1(cArr, this.f32396LIIL);
            if (jI1i1LL1 >= 0) {
                int i2 = (int) jI1i1LL1;
                int i3 = (((int) (jI1i1LL1 >> 32)) - i2) + 1;
                if ((32768 & this.f18424ILlLl) != 0) {
                    I1L11L[] i1l11lArr = new I1L11L[i3];
                    System.arraycopy(this.f32396LIIL, i2, i1l11lArr, 0, i3);
                    return i1l11lArr;
                }
            }
            return I1I.f18362I1l;
        }
        if ((j & 16384) == 0) {
            I1L11L[] i1l11lArr2 = this.f32396LIIL;
            int length = i1l11lArr2.length;
            if (length > 1) {
                AbstractC3741ILl.lI(i1l11lArr2, 0, length);
            }
            this.f18424ILlLl |= 16384;
        }
        long jI1i1LL12 = AbstractC3741ILl.I1i1LL1(cArr, this.f32396LIIL);
        if (jI1i1LL12 >= 0) {
            int i4 = (int) jI1i1LL12;
            int i5 = (int) (jI1i1LL12 >> 32);
            I1L11L[] i1l11lArr3 = new I1L11L[(i5 - i4) + 1];
            while (i4 <= i5) {
                i1l11lArr3[i] = LliLiLl(this.f32396LIIL[i4]);
                i4++;
                i++;
            }
            return i1l11lArr3;
        }
        return I1I.f18362I1l;
    }

    public I1L11L LliLiLl(I1L11L i1l11l) {
        if (!m14712I1L()) {
            return this.f18353IilL.LliLiLl(i1l11l);
        }
        if ((i1l11l.f359lilIL & 33554432) == 0) {
            return i1l11l;
        }
        if (!i1l11l.i1()) {
            Lil lilM14714iIlI = m14714iIlI(i1l11l.f361II, this.f18357LL1L11, true);
            i1l11l.f361II = lilM14714iIlI;
            if ((lilM14714iIlI.f18424ILlLl & 128) != 0) {
                i1l11l.f358ilILI |= 128;
            }
        }
        int length = i1l11l.f21547LLl.length;
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            Lil lilM14714iIlI2 = m14714iIlI(i1l11l.f21547LLl[length], this.f18357LL1L11, true);
            i1l11l.f21547LLl[length] = lilM14714iIlI2;
            if ((lilM14714iIlI2.f18424ILlLl & 128) != 0) {
                i1l11l.f358ilILI |= 128;
            }
        }
        int length2 = i1l11l.f362i1iIiI.length;
        while (true) {
            length2--;
            if (length2 < 0) {
                break;
            }
            AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) m14714iIlI(i1l11l.f362i1iIiI[length2], this.f18357LL1L11, true);
            i1l11l.f362i1iIiI[length2] = abstractC3741ILl;
            if ((abstractC3741ILl.f18424ILlLl & 128) != 0) {
                i1l11l.f358ilILI |= 128;
            }
        }
        int length3 = i1l11l.f21546Il1.length;
        while (true) {
            length3--;
            if (length3 < 0) {
                i1l11l.f359lilIL &= -33554433;
                return i1l11l;
            }
            i1l11l.f21546Il1[length3].m14873iIlI();
        }
    }

    public final void i1IlIiLI(org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, char[][][] cArr) {
        if (m14712I1L()) {
            L11I[] annotations = lil.getAnnotations();
            if (annotations != null) {
                int length = annotations.length;
                for (int i = 0; i < length; i++) {
                    if (p046LIIi.ILil.I11li1(annotations[i].getTypeName(), p178lLIL.L11I.f17644iL)) {
                        InterfaceC3739il[] interfaceC3739ilArrMo2555IiL = annotations[i].mo2555IiL();
                        if (interfaceC3739ilArrMo2555IiL != null && interfaceC3739ilArrMo2555IiL.length == 1) {
                            Object value = interfaceC3739ilArrMo2555IiL[0].getValue();
                            if (value instanceof lLi1LL) {
                                this.f18351I1IL = (AbstractC3741ILl) this.f18357LL1L11.m14936i1I1I1l(((lLi1LL) value).IL1Iii(), 0, -1, false, null, cArr, IIi.f32384ILil);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public void i1iI(AbstractC3741ILl abstractC3741ILl) {
        if (m14712I1L()) {
            this.f18351I1IL = abstractC3741ILl;
            return;
        }
        throw new IllegalStateException();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iI丨1LI */
    public boolean mo635iI1LI(Lil lil) {
        if (Lil.m14849iI1iI(this, lil)) {
            return true;
        }
        if (lil == null) {
            return false;
        }
        int iMo507llL1ii = lil.mo507llL1ii();
        if (iMo507llL1ii != 260) {
            if (iMo507llL1ii != 516) {
                if (iMo507llL1ii != 1028) {
                    if (iMo507llL1ii != 8196) {
                        return false;
                    }
                }
            }
            return ((IliLL1i) lil).m583ili(this);
        }
        return Lil.m14849iI1iI(lil.mo569I1L11L(), this);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public boolean ii1() {
        if (!m14712I1L()) {
            return this.f18353IilL.ii1();
        }
        if (this.f18355LLil1iI.length > 0) {
            return true;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public ILL iiLl() {
        if (!m14712I1L()) {
            return this.f18353IilL.f32397LIii1II;
        }
        return this.f32397LIii1II;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public l iiilI(boolean z, boolean z2) {
        if (!m14712I1L()) {
            return this.f18353IilL.iiilI(z, z2);
        }
        if (z && this.f18350I1ILII1 == null) {
            if (!this.f18357LL1L11.f18600i1i.f32979iIilII1 && !z2) {
                return null;
            }
            this.f18350I1ILII1 = new l(3);
        }
        return this.f18350I1ILII1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: ii丨丨LL */
    public LlLI1[] mo636iiLL() {
        if (!m14712I1L()) {
            LlLI1[] llLI1ArrMo636iiLL = this.f18353IilL.mo636iiLL();
            this.f18361lilli = llLI1ArrMo636iiLL;
            return llLI1ArrMo636iiLL;
        }
        if ((this.f18424ILlLl & 16777216) == 0) {
            return this.f18361lilli;
        }
        int length = this.f18361lilli.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f18424ILlLl &= -16777217;
                return this.f18361lilli;
            }
            this.f18361lilli[length].m14873iIlI();
        }
    }

    public final void ilIlIiI(org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, LiL1 liL1) {
        if (m14712I1L()) {
            char[][] cArrM14930iILilI = this.f18357LL1L11.m14930iILilI();
            if (cArrM14930iILilI != null && !p046LIIi.ILil.m1975l(p046LIIi.ILil.m1962ili11(IOUtils.DIR_SEPARATOR_UNIX, lil.getName()), cArrM14930iILilI)) {
                for (String str : this.f18357LL1L11.f18600i1i.f32982l1Lll) {
                    if (p046LIIi.ILil.m1960iILilI(this.f32435l1).equals(str)) {
                        return;
                    }
                }
                L11I[] annotations = lil.getAnnotations();
                boolean zI11li1 = p046LIIi.ILil.I11li1(mo550LIIlL(), TypeConstants.f32527LiiLIiIL);
                if (annotations != null) {
                    int length = annotations.length;
                    int iI11LI = 0;
                    for (int i = 0; i < length; i++) {
                        char[] typeName = annotations[i].getTypeName();
                        if (typeName[0] == 'L' && this.f18357LL1L11.I1(m14716lILiL(typeName)) == 128) {
                            iI11LI |= i11LI(annotations[i], this.f18357LL1L11);
                        }
                    }
                    this.f18356ilI1ILI = iI11LI;
                    if (iI11LI != 0) {
                        if (zI11li1) {
                            liL1.iIilII1(iI11LI);
                            return;
                        }
                        return;
                    }
                }
                if (zI11li1) {
                    liL1.iIilII1(0);
                    return;
                }
                AbstractC3741ILl abstractC3741ILl = this.f18360LlI1;
                if (abstractC3741ILl == null || !ILiL(abstractC3741ILl.lILi1lLl())) {
                    if (liL1.m684l1IIi1() == 0 && !zI11li1 && (this.f32433IiIllLI & 224) == 0 && liL1.mo683ill(TypeConstants.f32527LiiLIiIL, liL1.f21610iLl) == null) {
                        liL1.iIilII1(0);
                    }
                    ILiL(liL1.m684l1IIi1());
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: ili丨11 */
    public char[] mo578ili11() {
        if (!m14712I1L()) {
            return this.f18353IilL.m14770IlILil(this.f18361lilli);
        }
        return m14770IlILil(this.f18361lilli);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i丨1lL1l */
    public AbstractC3741ILl mo581i1lL1l() {
        if (!m14712I1L()) {
            AbstractC3741ILl abstractC3741ILlMo581i1lL1l = this.f18353IilL.mo581i1lL1l();
            this.f18352IIL = abstractC3741ILlMo581i1lL1l;
            return abstractC3741ILlMo581i1lL1l;
        }
        if ((this.f18424ILlLl & 33554432) == 0) {
            return this.f18352IIL;
        }
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) m14714iIlI(this.f18352IIL, this.f18357LL1L11, true);
        this.f18352IIL = abstractC3741ILl;
        this.f18424ILlLl &= -33554433;
        if (abstractC3741ILl.mo605lIlii() == 1) {
            this.f18424ILlLl |= 131072;
        } else {
            C3742il c3742il = this.f18357LL1L11;
            boolean z = c3742il.f32601iLl;
            c3742il.f32601iLl = true;
            try {
                this.f18352IIL.mo581i1lL1l();
                this.f18352IIL.mo589L();
            } finally {
                this.f18357LL1L11.f32601iLl = z;
            }
        }
        int i = this.f32433IiIllLI | (this.f18352IIL.f32433IiIllLI & 1811);
        this.f32433IiIllLI = i;
        if ((i & 3) != 0) {
            this.f32433IiIllLI = i | l1L();
        }
        ILIIiI();
        return this.f18352IIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public I1L11L[] liIi() {
        if (!m14712I1L()) {
            I1L11L[] i1l11lArrLiIi = this.f18353IilL.liIi();
            this.f32396LIIL = i1l11lArrLiIi;
            return i1l11lArrLiIi;
        }
        long j = this.f18424ILlLl;
        if ((j & 32768) != 0) {
            return this.f32396LIIL;
        }
        if ((j & 16384) == 0) {
            I1L11L[] i1l11lArr = this.f32396LIIL;
            int length = i1l11lArr.length;
            if (length > 1) {
                AbstractC3741ILl.lI(i1l11lArr, 0, length);
            }
            this.f18424ILlLl |= 16384;
        }
        int length2 = this.f32396LIIL.length;
        while (true) {
            length2--;
            if (length2 < 0) {
                this.f18424ILlLl |= 32768;
                return this.f32396LIIL;
            }
            LliLiLl(this.f32396LIIL[length2]);
        }
    }

    /* JADX INFO: renamed from: li丨1, reason: contains not printable characters */
    public final IIi m14724li1(org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] llLI1Arr, int i) {
        if (m14712I1L()) {
            if (llLI1Arr != null && llLI1Arr.length != 0 && this.f18357LL1L11.m14931iLiLI()) {
                if (this.f18357LL1L11.f18600i1i.f19117iiIIi11) {
                    if (i == 0) {
                        i = lILi1lLl();
                    }
                    if (i > 2) {
                        return new I11L(llLI1Arr, i, this.f18357LL1L11);
                    }
                }
                return new LlILli11.l(llLI1Arr);
            }
            if (this.f18357LL1L11.f18600i1i.f19117iiIIi11) {
                if (i == 0) {
                    i = lILi1lLl();
                }
                if (i > 2) {
                    return new I11L(i, this.f18357LL1L11);
                }
            }
            return IIi.f32384ILil;
        }
        throw new IllegalStateException();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public int mo507llL1ii() {
        if (!m14712I1L()) {
            return this.f18353IilL.mo507llL1ii();
        }
        if (this.f18361lilli != I1I.f18365i1i) {
            return 2052;
        }
        return 4;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: l丨 */
    public boolean mo646l() {
        if (!m14712I1L()) {
            return this.f18353IilL.mo646l();
        }
        if (this.f18361lilli != I1I.f18365i1i) {
            return true;
        }
        return false;
    }

    public String toString() {
        String strM1960iILilI;
        String strMo580ill;
        String str;
        String str2;
        String str3;
        String strMo580ill2;
        if (m14866i11i()) {
            return mo6001();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (LlLl111l()) {
            stringBuffer.append("deprecated ");
        }
        if (m14781l1iII()) {
            stringBuffer.append("public ");
        }
        if (m14789lL1()) {
            stringBuffer.append("protected ");
        }
        if (m14786LIL1li()) {
            stringBuffer.append("private ");
        }
        if (m14767II1LL() && LiL1()) {
            stringBuffer.append("abstract ");
        }
        if (mo14788llI11I() && m14865IillIi()) {
            stringBuffer.append("static ");
        }
        if (ililL1L1()) {
            stringBuffer.append("final ");
        }
        if (mo14778i1I1I1l()) {
            stringBuffer.append("enum ");
        } else if (mo14730Ll1()) {
            stringBuffer.append("@interface ");
        } else if (LiL1()) {
            stringBuffer.append("class ");
        } else {
            stringBuffer.append("interface ");
        }
        char[][] cArr = this.f32435l1;
        if (cArr != null) {
            strM1960iILilI = p046LIIi.ILil.m1960iILilI(cArr);
        } else {
            strM1960iILilI = "UNNAMED TYPE";
        }
        stringBuffer.append(strM1960iILilI);
        LlLI1[] llLI1Arr = this.f18361lilli;
        if (llLI1Arr == null) {
            stringBuffer.append("<NULL TYPE VARIABLES>");
        } else if (llLI1Arr != I1I.f18365i1i) {
            stringBuffer.append("<");
            int length = this.f18361lilli.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(", ");
                }
                LlLI1 llLI1 = this.f18361lilli[i];
                if (llLI1 == null) {
                    stringBuffer.append("NULL TYPE VARIABLE");
                } else {
                    stringBuffer.append(llLI1.toString().toCharArray(), 1, r5.length - 2);
                }
            }
            stringBuffer.append(">");
        }
        stringBuffer.append("\n\textends ");
        AbstractC3741ILl abstractC3741ILl = this.f18352IIL;
        if (abstractC3741ILl == null) {
            strMo580ill = "NULL TYPE";
        } else {
            strMo580ill = abstractC3741ILl.mo580ill();
        }
        stringBuffer.append(strMo580ill);
        AbstractC3741ILl[] abstractC3741ILlArr = this.f18359Lilil;
        if (abstractC3741ILlArr != null) {
            if (abstractC3741ILlArr != I1I.f18366iI1II) {
                stringBuffer.append("\n\timplements : ");
                int length2 = this.f18359Lilil.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    if (i2 > 0) {
                        stringBuffer.append(", ");
                    }
                    AbstractC3741ILl abstractC3741ILl2 = this.f18359Lilil[i2];
                    if (abstractC3741ILl2 == null) {
                        strMo580ill2 = "NULL TYPE";
                    } else {
                        strMo580ill2 = abstractC3741ILl2.mo580ill();
                    }
                    stringBuffer.append(strMo580ill2);
                }
            }
        } else {
            stringBuffer.append("NULL SUPERINTERFACES");
        }
        if (this.f18360LlI1 != null) {
            stringBuffer.append("\n\tenclosing type : ");
            stringBuffer.append(this.f18360LlI1.mo580ill());
        }
        LlLLL[] llLLLArr = this.f18358LLi1;
        if (llLLLArr != null) {
            if (llLLLArr != I1I.f32405ii1IlLLL) {
                stringBuffer.append("\n/*   fields   */");
                int length3 = this.f18358LLi1.length;
                for (int i3 = 0; i3 < length3; i3++) {
                    if (this.f18358LLi1[i3] != null) {
                        str3 = IOUtils.LINE_SEPARATOR_UNIX + this.f18358LLi1[i3].toString();
                    } else {
                        str3 = "\nNULL FIELD";
                    }
                    stringBuffer.append(str3);
                }
            }
        } else {
            stringBuffer.append("NULL FIELDS");
        }
        I1L11L[] i1l11lArr = this.f32396LIIL;
        if (i1l11lArr != null) {
            if (i1l11lArr != I1I.f18362I1l) {
                stringBuffer.append("\n/*   methods   */");
                int length4 = this.f32396LIIL.length;
                for (int i4 = 0; i4 < length4; i4++) {
                    if (this.f32396LIIL[i4] != null) {
                        str2 = IOUtils.LINE_SEPARATOR_UNIX + this.f32396LIIL[i4].toString();
                    } else {
                        str2 = "\nNULL METHOD";
                    }
                    stringBuffer.append(str2);
                }
            }
        } else {
            stringBuffer.append("NULL METHODS");
        }
        AbstractC3741ILl[] abstractC3741ILlArr2 = this.f18355LLil1iI;
        if (abstractC3741ILlArr2 != null) {
            if (abstractC3741ILlArr2 != I1I.f32402LIL) {
                stringBuffer.append("\n/*   members   */");
                int length5 = this.f18355LLil1iI.length;
                for (int i5 = 0; i5 < length5; i5++) {
                    if (this.f18355LLil1iI[i5] != null) {
                        str = IOUtils.LINE_SEPARATOR_UNIX + this.f18355LLil1iI[i5].toString();
                    } else {
                        str = "\nNULL TYPE";
                    }
                    stringBuffer.append(str);
                }
            }
        } else {
            stringBuffer.append("NULL MEMBER TYPES");
        }
        stringBuffer.append("\n\n\n");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨1ILLL1, reason: contains not printable characters */
    public final LlLI1[] m147251ILLL1(LlLI1[] llLI1Arr) {
        LlLI1[] llLI1Arr2;
        if (m14712I1L()) {
            LlLI1[] llLI1Arr3 = this.f18361lilli;
            if (llLI1Arr3 != null && llLI1Arr3 != (llLI1Arr2 = I1I.f18365i1i)) {
                if (llLI1Arr != null && llLI1Arr != llLI1Arr2) {
                    int length = llLI1Arr3.length + llLI1Arr.length;
                    LlLI1[] llLI1Arr4 = new LlLI1[length];
                    System.arraycopy(llLI1Arr3, 0, llLI1Arr4, 0, llLI1Arr3.length);
                    int length2 = this.f18361lilli.length;
                    int length3 = llLI1Arr.length;
                    int i = length2;
                    for (int i2 = 0; i2 < length3; i2++) {
                        int length4 = this.f18361lilli.length - 1;
                        while (true) {
                            if (length4 < 0) {
                                llLI1Arr4[i] = llLI1Arr[i2];
                                i++;
                                break;
                            }
                            if (p046LIIi.ILil.I11li1(llLI1Arr[i2].f32434iIL, this.f18361lilli[length4].f32434iIL)) {
                                break;
                            }
                            length4--;
                        }
                    }
                    if (i != length) {
                        LlLI1[] llLI1Arr5 = new LlLI1[i];
                        System.arraycopy(llLI1Arr4, 0, llLI1Arr5, 0, i);
                        return llLI1Arr5;
                    }
                    return llLI1Arr4;
                }
                return llLI1Arr3;
            }
            return llLI1Arr;
        }
        throw new IllegalStateException();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨L */
    public AbstractC3741ILl[] mo589L() {
        if (!m14712I1L()) {
            AbstractC3741ILl[] abstractC3741ILlArrMo589L = this.f18353IilL.mo589L();
            this.f18359Lilil = abstractC3741ILlArrMo589L;
            return abstractC3741ILlArrMo589L;
        }
        if ((this.f18424ILlLl & 67108864) == 0) {
            return this.f18359Lilil;
        }
        int length = this.f18359Lilil.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f18424ILlLl &= -67108865;
                return this.f18359Lilil;
            }
            AbstractC3741ILl[] abstractC3741ILlArr = this.f18359Lilil;
            abstractC3741ILlArr[length] = (AbstractC3741ILl) m14714iIlI(abstractC3741ILlArr[length], this.f18357LL1L11, true);
            if (this.f18359Lilil[length].mo605lIlii() == 1) {
                this.f18424ILlLl = 131072 | this.f18424ILlLl;
            } else {
                C3742il c3742il = this.f18357LL1L11;
                boolean z = c3742il.f32601iLl;
                c3742il.f32601iLl = true;
                try {
                    this.f18359Lilil[length].mo581i1lL1l();
                    if (this.f18359Lilil[length].iIlL1() && Lil.m14849iI1iI(this.f18359Lilil[length].llliI(), this)) {
                        this.f18424ILlLl = 131072 | this.f18424ILlLl;
                    } else {
                        this.f18359Lilil[length].mo589L();
                        this.f18357LL1L11.f32601iLl = z;
                    }
                } finally {
                    this.f18357LL1L11.f32601iLl = z;
                }
            }
            int i = this.f32433IiIllLI | (this.f18359Lilil[length].f32433IiIllLI & 1811);
            this.f32433IiIllLI = i;
            if ((i & 3) != 0) {
                this.f32433IiIllLI = i | LIlIlIL();
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: 丨L1 */
    public void mo650L1() {
        if (m14712I1L()) {
            AbstractC3741ILl abstractC3741ILl = this.f18351I1IL;
            if (abstractC3741ILl != null && abstractC3741ILl.Lil()) {
                AbstractC3741ILl abstractC3741ILl2 = this.f18351I1IL;
                this.f18351I1IL = new IillIi(abstractC3741ILl2.f32435l1, abstractC3741ILl2, 22);
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: 丨Lill丨IL */
    public AbstractC3741ILl[] mo654LillIL() {
        int length;
        if (!m14712I1L()) {
            if ((268435456 & this.f18424ILlLl) == 0) {
                return this.f18355LLil1iI;
            }
            AbstractC3741ILl[] abstractC3741ILlArrMo654LillIL = this.f18353IilL.mo654LillIL();
            if (abstractC3741ILlArrMo654LillIL == null) {
                length = 0;
            } else {
                length = abstractC3741ILlArrMo654LillIL.length;
            }
            if (length > 0) {
                this.f18355LLil1iI = new AbstractC3741ILl[length];
                for (int i = 0; i < length; i++) {
                    this.f18355LLil1iI[i] = this.f18357LL1L11.m14959(abstractC3741ILlArrMo654LillIL[i], this);
                }
            }
            this.f18424ILlLl = (-268435457) & this.f18424ILlLl;
            this.f18354LLllil = true;
            return this.f18355LLil1iI;
        }
        if ((268435456 & this.f18424ILlLl) == 0) {
            return m14720iiIiiL();
        }
        int length2 = this.f18355LLil1iI.length;
        while (true) {
            length2--;
            if (length2 < 0) {
                this.f18424ILlLl = (-268435457) & this.f18424ILlLl;
                return m14720iiIiiL();
            }
            AbstractC3741ILl[] abstractC3741ILlArr = this.f18355LLil1iI;
            abstractC3741ILlArr[length2] = (AbstractC3741ILl) m14714iIlI(abstractC3741ILlArr[length2], this.f18357LL1L11, false);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: 丨丨1l1丨 */
    public LlLLL[] mo6601l1() {
        if (!m14712I1L()) {
            return this.f18353IilL.mo6601l1();
        }
        return this.f18358LLi1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: 丨丨I丨 */
    public LlLLL[] mo663I() {
        if (!m14712I1L()) {
            LlLLL[] llLLLArrMo663I = this.f18353IilL.mo663I();
            this.f18358LLi1 = llLLLArrMo663I;
            return llLLLArrMo663I;
        }
        long j = this.f18424ILlLl;
        if ((j & 8192) != 0) {
            return this.f18358LLi1;
        }
        if ((j & 4096) == 0) {
            LlLLL[] llLLLArr = this.f18358LLi1;
            int length = llLLLArr.length;
            if (length > 1) {
                AbstractC3741ILl.m14763IILLI(llLLLArr, 0, length);
            }
            this.f18424ILlLl |= 4096;
        }
        int length2 = this.f18358LLi1.length;
        while (true) {
            length2--;
            if (length2 < 0) {
                this.f18424ILlLl |= 8192;
                return this.f18358LLi1;
            }
            LiiLIiIL(this.f18358LLi1[length2]);
        }
    }

    public BinaryTypeBinding(BinaryTypeBinding binaryTypeBinding) {
        super(binaryTypeBinding);
        this.f18350I1ILII1 = null;
        this.f18356ilI1ILI = 0;
        this.f18354LLllil = false;
        this.f32398lii1 = ExternalAnnotationStatus.NOT_EEA_CONFIGURED;
        this.f18352IIL = binaryTypeBinding.f18352IIL;
        this.f18360LlI1 = binaryTypeBinding.f18360LlI1;
        this.f18359Lilil = binaryTypeBinding.f18359Lilil;
        this.f18358LLi1 = binaryTypeBinding.f18358LLi1;
        this.f32396LIIL = binaryTypeBinding.f32396LIIL;
        this.f18355LLil1iI = binaryTypeBinding.f18355LLil1iI;
        this.f18361lilli = binaryTypeBinding.f18361lilli;
        this.f18353IilL = binaryTypeBinding.f18353IilL;
        this.f18357LL1L11 = binaryTypeBinding.f18357LL1L11;
        this.f18350I1ILII1 = binaryTypeBinding.f18350I1ILII1;
    }

    public BinaryTypeBinding(LiL1 liL1, org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, C3742il c3742il) {
        this(liL1, lil, c3742il, false);
    }

    public BinaryTypeBinding(LiL1 liL1, org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, C3742il c3742il, boolean z) {
        this.f18350I1ILII1 = null;
        this.f18356ilI1ILI = 0;
        this.f18354LLllil = false;
        this.f32398lii1 = ExternalAnnotationStatus.NOT_EEA_CONFIGURED;
        this.f18353IilL = this;
        this.f32435l1 = p046LIIi.ILil.m1962ili11(IOUtils.DIR_SEPARATOR_UNIX, lil.getName());
        LLii1I();
        this.f18424ILlLl |= 64;
        this.f18357LL1L11 = c3742il;
        this.f18399lll = liL1;
        this.f18397i1lil = lil.getFileName();
        char[] cArrMo2567IL = lil.mo2567IL();
        this.f18361lilli = (cArrMo2567IL == null || cArrMo2567IL.length <= 0 || cArrMo2567IL[0] != '<') ? I1I.f18365i1i : null;
        this.f32434iIL = lil.mo2576();
        this.f18398iLLILi = lil.getModifiers();
        if ((lil.ILil() & 131072) != 0) {
            this.f18424ILlLl |= 131072;
        }
        if (lil.Ilil()) {
            this.f18424ILlLl |= 2100;
        } else if (lil.mo2572lLi1LL()) {
            this.f18424ILlLl |= 2068;
        } else if (lil.mo2574il()) {
            this.f18424ILlLl |= 2060;
        }
        char[] cArrMo2570l1IIi1 = lil.mo2570l1IIi1();
        if (cArrMo2570l1IIi1 != null) {
            this.f18360LlI1 = c3742il.Liil1L1l(cArrMo2570l1IIi1, 0, -1, true, null);
            this.f18424ILlLl |= 134219788;
            if (mo764lliiI1().Ilii()) {
                this.f18398iLLILi |= 2048;
            }
            if (mo764lliiI1().LlLl111l()) {
                this.f18398iLLILi |= 2097152;
            }
        }
        if (z) {
            Ll11(lil, true);
        }
    }
}
