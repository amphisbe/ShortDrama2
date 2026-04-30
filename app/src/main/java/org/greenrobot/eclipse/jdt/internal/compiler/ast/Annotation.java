package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.LiL1;
import Il1iLLi.LlLLL;
import java.util.Stack;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FileUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.iILLL1;
import p185lil.I1IILIIL;
import p185lil.ILI;
import p185lil.LII;
import p185lil.iILLL1;
import p185lil.iiIIi11;
import p185lil.lI1I1;
import p185lil.lLi1LL;
import p185lil.li1Ii1i;
import p18811.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class Annotation extends ILL {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public Annotation f18142I1l = this;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public Il1iLLi.ILil f18143Ill = null;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I f32205LIL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public TypeReference f18144i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public int f18145iI1II;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public static final iiIIi11[] f18140I1IlL = new iiIIi11[0];

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public static final int[] f32204l11IL = new int[2];

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public static final int[] f18141Lii = {1, 0};

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public static final int[] f32203Ll11LL11 = {2, 0};

    public enum AnnotationTargetAllowed {
        YES,
        TYPE_ANNOTATION_ON_QUALIFIED_NAME,
        NO;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static AnnotationTargetAllowed[] valuesCustom() {
            AnnotationTargetAllowed[] annotationTargetAllowedArrValuesCustom = values();
            int length = annotationTargetAllowedArrValuesCustom.length;
            AnnotationTargetAllowed[] annotationTargetAllowedArr = new AnnotationTargetAllowed[length];
            System.arraycopy(annotationTargetAllowedArrValuesCustom, 0, annotationTargetAllowedArr, 0, length);
            return annotationTargetAllowedArr;
        }
    }

    public class IL1Iii extends L1IIlli.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f32206I1I = true;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Stack f32207IL1Iii = new Stack();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Annotation f32208ILil;

        public final void Ll11LL11(Annotation[] annotationArr) {
            int length = annotationArr == null ? 0 : annotationArr.length;
            for (int i = 0; this.f32206I1I && i < length; i++) {
                if (annotationArr[i] == this.f32208ILil) {
                    this.f32206I1I = false;
                }
            }
        }

        public final void l1LIiIl(Annotation[][] annotationArr, int i) {
            for (int i2 = 0; this.f32206I1I && i2 < i; i2++) {
                Ll11LL11(annotationArr == null ? null : annotationArr[i2]);
                if (!this.f32206I1I) {
                    return;
                }
                this.f32207IL1Iii.push(Annotation.f32204l11IL);
            }
        }

        /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
        public final void m14499lIliI(TypeReference[] typeReferenceArr) {
            int length = typeReferenceArr == null ? 0 : typeReferenceArr.length;
            for (int i = 0; this.f32206I1I && i < length; i++) {
                int size = this.f32207IL1Iii.size();
                this.f32207IL1Iii.add(new int[]{3, i});
                typeReferenceArr[i].iI(this, null);
                if (!this.f32206I1I) {
                    return;
                }
                this.f32207IL1Iii.setSize(size);
            }
        }

        /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
        public boolean m14498ILi(TypeReference typeReference, C1187il c1187il) {
            if (this.f32206I1I) {
                l1LIiIl(typeReference.m14636IlILil(), typeReference.l1L());
                if (this.f32206I1I) {
                    int[] iArrM14500Lii = m14500Lii(typeReference);
                    Annotation[][] annotationArr = typeReference.f18254I1l;
                    TypeReference[][] typeReferenceArrL1ILIl = typeReference.l1ILIl();
                    int iMo14122IiL = typeReference.mo14122IiL();
                    int size = this.f32207IL1Iii.size();
                    while (true) {
                        iMo14122IiL--;
                        if (!this.f32206I1I || iMo14122IiL < 0) {
                            break;
                        }
                        this.f32207IL1Iii.setSize(size);
                        int i = iArrM14500Lii[iMo14122IiL];
                        for (int i2 = 0; i2 < i; i2++) {
                            this.f32207IL1Iii.add(Annotation.f18141Lii);
                        }
                        if (annotationArr != null) {
                            Ll11LL11(annotationArr[iMo14122IiL]);
                        }
                        if (this.f32206I1I && typeReferenceArrL1ILIl != null) {
                            m14499lIliI(typeReferenceArrL1ILIl[iMo14122IiL]);
                        }
                    }
                }
            }
            return false;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("search location for ");
            stringBuffer.append(this.f32208ILil);
            stringBuffer.append("\ncurrent type_path entries : ");
            int size = this.f32207IL1Iii.size();
            for (int i = 0; i < size; i++) {
                int[] iArr = (int[]) this.f32207IL1Iii.get(i);
                stringBuffer.append('(');
                stringBuffer.append(iArr[0]);
                stringBuffer.append(AbstractJsonLexerKt.COMMA);
                stringBuffer.append(iArr[1]);
                stringBuffer.append(')');
            }
            return String.valueOf(stringBuffer);
        }

        /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
        public final int[] m14500Lii(TypeReference typeReference) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = typeReference.f32223LlIILI;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIL1 = lil == null ? null : lil.IL1();
            int iMo14122IiL = typeReference.mo14122IiL();
            int[] iArr = new int[iMo14122IiL];
            if (lilIL1 != null && lilIL1.m14865IillIi()) {
                int i = 0;
                for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo764lliiI1 = lilIL1; lilMo764lliiI1 != null; lilMo764lliiI1 = lilMo764lliiI1.mo764lliiI1()) {
                    i += !lilMo764lliiI1.mo14788llI11I() ? 1 : 0;
                }
                for (int i2 = iMo14122IiL - 1; lilIL1 != null && i2 >= 0; i2--) {
                    iArr[i2] = i;
                    i -= !lilIL1.mo14788llI11I() ? 1 : 0;
                    lilIL1 = lilIL1.mo764lliiI1();
                }
            }
            return iArr;
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: 丨L丨 */
        public boolean mo1456L(IL il2, C1187il c1187il) {
            if (!this.f32206I1I) {
                return false;
            }
            l1LIiIl(il2.m14546iL11ll(), il2.f18162iI1II.length);
            if (this.f32206I1I) {
                il2.f18160I1l.iI(this, c1187il);
            }
            if (this.f32206I1I) {
                throw new IllegalStateException();
            }
            return false;
        }

        public IL1Iii(Annotation annotation) {
            this.f32208ILil = annotation;
        }

        @Override // L1IIlli.IL1Iii
        public boolean I1LI11(LlLLL llLLL, C1187il c1187il) {
            return m14498ILi(llLLL, c1187il);
        }

        @Override // L1IIlli.IL1Iii
        public boolean Ii1I1LlI(LII lii, C1187il c1187il) {
            return m14498ILi(lii, c1187il);
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: IlL丨Ll */
        public boolean mo1357IlLLl(iILLL1 iilll1, C1187il c1187il) {
            return m14498ILi(iilll1, c1187il);
        }

        @Override // L1IIlli.IL1Iii
        public boolean LIIiL(C3734lIII c3734lIII, C1187il c1187il) {
            return m14498ILi(c3734lIII, c1187il);
        }

        @Override // L1IIlli.IL1Iii
        public boolean iiilI(ILI ili2, C1187il c1187il) {
            return m14498ILi(ili2, c1187il);
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: li丨1 */
        public boolean mo562li1(lLi1LL lli1ll, C1187il c1187il) {
            return m14498ILi(lli1ll, c1187il);
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: 丨L1I1Ll */
        public boolean mo1451L1I1Ll(li1Ii1i li1ii1i, C1187il c1187il) {
            TypeReference typeReference;
            m14498ILi(li1ii1i, c1187il);
            if (this.f32206I1I && (typeReference = li1ii1i.f17968i1i) != null) {
                int size = this.f32207IL1Iii.size();
                this.f32207IL1Iii.push(Annotation.f32203Ll11LL11);
                typeReference.iI(this, c1187il);
                if (this.f32206I1I) {
                    this.f32207IL1Iii.setSize(size);
                    return false;
                }
                return false;
            }
            return false;
        }
    }

    public class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ long f32209I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public StringBuffer f32210IL1Iii = new StringBuffer();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ long f32211ILil;

        public ILil(long j, long j2) {
            this.f32211ILil = j;
            this.f32209I1I = j2;
        }

        public void I1I(char[] cArr) {
            if ((this.f32211ILil & 4398046511104L) == 0 || (this.f32209I1I & 4466765987840L) != 0) {
                return;
            }
            IL1Iii(cArr);
        }

        public final void IL1Iii(char[] cArr) {
            if (this.f32210IL1Iii.length() != 0) {
                this.f32210IL1Iii.append(", ");
            }
            this.f32210IL1Iii.append(cArr);
        }

        public void ILil(long j, char[] cArr) {
            long j2 = this.f32211ILil & j;
            long j3 = this.f32209I1I;
            if ((j2 & (~j3)) != 0) {
                if (j != 68719476736L || (9007199254740992L & j3) == 0) {
                    IL1Iii(cArr);
                }
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean m14501IL() {
            return this.f32210IL1Iii.length() != 0;
        }

        public String toString() {
            return this.f32210IL1Iii.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation.AnnotationTargetAllowed LIIIiI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I r9, Il1iLLi.C1187il r10, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r11, int r12, long r13) {
        /*
            Method dump skipped, instruction units count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation.LIIIiI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I, Il1iLLi.丨il, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, int, long):org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation$AnnotationTargetAllowed");
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public static int[] m14489iIL(ILL ill, Annotation annotation) {
        if (ill == null) {
            return null;
        }
        IL1Iii iL1Iii = new IL1Iii(annotation);
        ill.iI(iL1Iii, null);
        if (iL1Iii.f32207IL1Iii.isEmpty()) {
            return null;
        }
        int size = iL1Iii.f32207IL1Iii.size();
        int[] iArr = new int[size * 2];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int[] iArr2 = (int[]) iL1Iii.f32207IL1Iii.get(i2);
            int i3 = i + 1;
            iArr[i] = iArr2[0];
            i += 2;
            iArr[i3] = iArr2[1];
        }
        return iArr;
    }

    public static void lLi(TypeReference typeReference, AbstractC1188ili abstractC1188ili, Annotation[] annotationArr) {
        if (annotationArr == null || typeReference == null || typeReference.mo14122IiL() == 1 || abstractC1188ili.llliI().f18600i1i.f19110L11I < 3407872) {
            return;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = typeReference.f32223LlIILI;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIL1 = lil == null ? null : lil.IL1();
        if (lilIL1 == null || !lilIL1.m14865IillIi()) {
            return;
        }
        for (Annotation annotation : annotationArr) {
            long jMo490L11I = annotation.f32223LlIILI.mo490L11I();
            if ((9007199254740992L & jMo490L11I) != 0 && (jMo490L11I & 17523466567680L) == 0) {
                AbstractC3741ILl abstractC3741ILlMo764lliiI1 = (AbstractC3741ILl) lilIL1;
                while (true) {
                    if (abstractC3741ILlMo764lliiI1.m14865IillIi()) {
                        if (abstractC3741ILlMo764lliiI1.mo14788llI11I()) {
                            LII.m14120lilI1(abstractC1188ili, abstractC3741ILlMo764lliiI1, new Annotation[]{annotation});
                            break;
                        } else {
                            if (annotation.Ili(96)) {
                                abstractC1188ili.mo559IlL1ll1().m16001i1ii(annotation);
                                break;
                            }
                            abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Lii1i丨i */
    public abstract iiIIi11[] mo14095Lii1ii();

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public abstract void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il);

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public abstract void mo14048ii1(L1IIlli.IL1Iii iL1Iii, IL il2);

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public static long m14486IlILil(char[] cArr) {
        if (cArr == null || cArr.length == 0) {
            return 0L;
        }
        char c = cArr[0];
        if (c == 'A') {
            return p046LIIi.ILil.I11li1(cArr, TypeConstants.f32555ill1LI1l) ? 4398046511104L : 0L;
        }
        if (c == 'C') {
            if (p046LIIi.ILil.I11li1(cArr, TypeConstants.f32560l1Lll)) {
                return FileUtils.ONE_TB;
            }
            return 0L;
        }
        if (c == 'F') {
            return p046LIIi.ILil.I11li1(cArr, TypeConstants.f18550i11i) ? 137438953472L : 0L;
        }
        if (c == 'P') {
            if (p046LIIi.ILil.I11li1(cArr, TypeConstants.f32567lL)) {
                return 549755813888L;
            }
            return p046LIIi.ILil.I11li1(cArr, TypeConstants.f18519lIIiIlL) ? 8796093022208L : 0L;
        }
        if (c == 'T') {
            if (p046LIIi.ILil.I11li1(cArr, TypeConstants.f32471I1)) {
                return 68719476736L;
            }
            if (p046LIIi.ILil.I11li1(cArr, TypeConstants.f32514LL)) {
                return 9007199254740992L;
            }
            return p046LIIi.ILil.I11li1(cArr, TypeConstants.f18507i1I1I1l) ? 18014398509481984L : 0L;
        }
        if (c == 'L') {
            return p046LIIi.ILil.I11li1(cArr, TypeConstants.f32476I1IILIIL) ? 2199023255552L : 0L;
        }
        if (c != 'M') {
            return 0L;
        }
        if (p046LIIi.ILil.I11li1(cArr, TypeConstants.f32503L1iI1)) {
            return 274877906944L;
        }
        if (p046LIIi.ILil.I11li1(cArr, TypeConstants.f32525LiL1)) {
            return LockFreeTaskQueueCore.CLOSED_MASK;
        }
        return 0L;
    }

    public static void IliI(C1187il c1187il, AbstractC3741ILl abstractC3741ILl, Annotation[] annotationArr) {
        I1L11L[] i1l11lArrMo632LlLiLL = abstractC3741ILl.mo632LlLiLL(TypeConstants.f32536i1);
        if (i1l11lArrMo632LlLiLL.length != 1) {
            return;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = i1l11lArrMo632LlLiLL[0].f361II;
        if (lil.I1IILIIL() && lil.mo14733L11() == 1) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14732IlLLl = ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lil).m14732IlLLl();
            if (lilM14732IlLLl.Li1l()) {
                for (Annotation annotation : annotationArr) {
                    if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lilM14732IlLLl, annotation.f32223LlIILI)) {
                        c1187il.mo559IlL1ll1().m16067il1i1(annotation, abstractC3741ILl);
                        return;
                    }
                }
            }
        }
    }

    public static int LIlIlIL(Object obj) {
        char[] cArrIL1Iii = obj instanceof LlLLL ? ((LlLLL) obj).f474II : obj instanceof org.greenrobot.eclipse.jdt.internal.compiler.env.iILLL1 ? ((org.greenrobot.eclipse.jdt.internal.compiler.env.iILLL1) obj).IL1Iii() : obj instanceof iILLL1.IL1Iii ? ((iILLL1.IL1Iii) obj).IL1Iii() : null;
        if (cArrIL1Iii == null) {
            return 0;
        }
        int length = cArrIL1Iii.length;
        return length != 5 ? length != 6 ? (length == 9 && p046LIIi.ILil.I11li1(cArrIL1Iii, TypeConstants.f32567lL)) ? 8 : 0 : p046LIIi.ILil.I11li1(cArrIL1Iii, TypeConstants.f32503L1iI1) ? 16 : 0 : p046LIIi.ILil.I11li1(cArrIL1Iii, TypeConstants.f18550i11i) ? 32 : 0;
    }

    public static int LLIIllII(Object obj) {
        if (!(obj instanceof Object[])) {
            return l1L(obj);
        }
        Object[] objArr = (Object[]) obj;
        if (objArr.length == 0) {
            return 2;
        }
        int iL1L = 0;
        for (Object obj2 : objArr) {
            iL1L |= l1L(obj2);
        }
        return iL1L;
    }

    public static int LLlIiil(Object obj) {
        if (!(obj instanceof Object[])) {
            return LIlIlIL(obj);
        }
        Object[] objArr = (Object[]) obj;
        if (objArr.length == 0) {
            return 2;
        }
        int iLIlIlIL = 0;
        for (Object obj2 : objArr) {
            iLIlIlIL |= LIlIlIL(obj2);
        }
        return iLIlIlIL;
    }

    public static boolean il(TypeReference typeReference, AbstractC1188ili abstractC1188ili) {
        return typeReference == null || (typeReference instanceof ILI) || !(abstractC1188ili.m888iIl1il(typeReference.lILIlI()) instanceof LiL1);
    }

    public static int l1L(Object obj) {
        char[] cArrIL1Iii;
        if (obj instanceof LlLLL) {
            cArrIL1Iii = ((LlLLL) obj).f474II;
        } else if (obj instanceof org.greenrobot.eclipse.jdt.internal.compiler.env.iILLL1) {
            cArrIL1Iii = ((org.greenrobot.eclipse.jdt.internal.compiler.env.iILLL1) obj).IL1Iii();
        } else if (obj instanceof iILLL1.IL1Iii) {
            cArrIL1Iii = ((iILLL1.IL1Iii) obj).IL1Iii();
        } else {
            if (obj instanceof p18811.IL1Iii) {
                return ((p18811.IL1Iii) obj).IL1Iii() ? 56 : 2;
            }
            cArrIL1Iii = null;
        }
        if (cArrIL1Iii == null) {
            return 0;
        }
        int length = cArrIL1Iii.length;
        if (length == 5) {
            return p046LIIi.ILil.I11li1(cArrIL1Iii, TypeConstants.f18524liIlil) ? 32 : 0;
        }
        if (length == 13) {
            return p046LIIi.ILil.I11li1(cArrIL1Iii, TypeConstants.f18456I1L) ? 64 : 0;
        }
        if (length == 14) {
            if (p046LIIi.ILil.I11li1(cArrIL1Iii, TypeConstants.f32483III)) {
                return 128;
            }
            return p046LIIi.ILil.I11li1(cArrIL1Iii, TypeConstants.f18492iIlI) ? 512 : 0;
        }
        switch (length) {
            case 9:
                return p046LIIi.ILil.I11li1(cArrIL1Iii, TypeConstants.f18548L) ? 8 : 0;
            case 10:
                return p046LIIi.ILil.I11li1(cArrIL1Iii, TypeConstants.f18512iiIiiL) ? 256 : 0;
            case 11:
                return p046LIIi.ILil.I11li1(cArrIL1Iii, TypeConstants.f18526li1) ? 16 : 0;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public static long m14493IiL(char[] cArr) {
        if (cArr == null || cArr.length == 0) {
            return 0L;
        }
        char c = cArr[0];
        return c != 'C' ? c != 'R' ? (c == 'S' && p046LIIi.ILil.I11li1(cArr, TypeConstants.f32541iI)) ? 17592186044416L : 0L : p046LIIi.ILil.I11li1(cArr, TypeConstants.f18455I) ? 52776558133248L : 0L : p046LIIi.ILil.I11li1(cArr, TypeConstants.f18480LlLiLL) ? 35184372088832L : 0L;
    }

    public void I1LilL(p185lil.I11L i11l) {
        this.f18142I1l = i11l;
    }

    public Il1iLLi.ILil I1i1LL1() {
        return this.f18143Ill;
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.iILLL1[] IlILI() {
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18368I1IlL;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public final long m14495IlLLl(AbstractC3741ILl abstractC3741ILl, iiIIi11 iiiii11) {
        int iLLIIllII;
        long j = 0;
        Object objM525 = null;
        if (iiiii11 != null) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.iILLL1 iilll1 = iiiii11.f32073LlIILI;
            if (iilll1 != null) {
                objM525 = iilll1.f32582ILil;
            }
        } else {
            I1L11L[] i1l11lArrLiIi = abstractC3741ILl.liIi();
            if (i1l11lArrLiIi == null || i1l11lArrLiIi.length != 1) {
                j = 56;
            } else {
                objM525 = i1l11lArrLiIi[0].m525();
            }
        }
        if (objM525 instanceof p18811.IL1Iii) {
            iLLIIllII = ((p18811.IL1Iii) objM525).IL1Iii() ? 56 : 2;
        } else {
            if (objM525 == null) {
                int iM14713LLi = BinaryTypeBinding.m14713LLi(abstractC3741ILl);
                return iM14713LLi != 0 ? iM14713LLi : j;
            }
            iLLIIllII = LLIIllII(objM525);
        }
        return ((long) iLLIIllII) | j;
    }

    public boolean Ili(int i) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f32223LlIILI;
        return (lil instanceof AbstractC3741ILl) && ((AbstractC3741ILl) lil).m14773LII1(i);
    }

    public Annotation LI1() {
        return this.f18142I1l;
    }

    public long LLii1I(C1187il c1187il) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo14022IlL1ll1 = this.f32223LlIILI;
        if (lilMo14022IlL1ll1 == null) {
            lilMo14022IlL1ll1 = this.f18144i1i.mo14022IlL1ll1(c1187il);
            if (lilMo14022IlL1ll1 == null) {
                return 0L;
            }
            this.f32223LlIILI = lilMo14022IlL1ll1;
        }
        if (!lilMo14022IlL1ll1.mo14730Ll1()) {
            return 0L;
        }
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) lilMo14022IlL1ll1;
        if (!abstractC3741ILl.m14773LII1(128)) {
            return 0L;
        }
        I1L11L[] i1l11lArrLiIi = abstractC3741ILl.liIi();
        iiIIi11[] iiiii11ArrMo14095Lii1ii = mo14095Lii1ii();
        iiIIi11 iiiii11 = null;
        for (I1L11L i1l11l : i1l11lArrLiIi) {
            char[] cArr = i1l11l.f360ILlLl;
            for (iiIIi11 iiiii112 : iiiii11ArrMo14095Lii1ii) {
                if (iiiii112 != null) {
                    char[] cArr2 = iiiii112.f32071I1LI11;
                    if (p046LIIi.ILil.I11li1(cArr2, cArr) && iiiii11 == null && p046LIIi.ILil.I11li1(cArr2, TypeConstants.f32536i1)) {
                        iiiii112.f32072LIIiL = i1l11l;
                        iiiii112.m14157LlLiLL(c1187il, i1l11l.f361II);
                        iiiii11 = iiiii112;
                    }
                }
            }
        }
        return (int) (m14495IlLLl(abstractC3741ILl, iiiii11) & 1018);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        stringBuffer.append('@');
        this.f18144i1i.mo14032LLil(0, stringBuffer);
        return stringBuffer;
    }

    public final long i1iL1(AbstractC1188ili abstractC1188ili, AbstractC3741ILl abstractC3741ILl, iiIIi11 iiiii11) {
        long jM14493IiL;
        long jM14495IlLLl;
        LlLLL llLLLMo14044LilI;
        LlLLL llLLLMo14044LilI2;
        LlLLL llLLLMo14044LilI3;
        int i = abstractC3741ILl.f18423lilIL;
        if (i == 60) {
            jM14493IiL = 2251799813685248L;
        } else if (i == 61) {
            jM14493IiL = 4503599627370496L;
        } else if (i == 77) {
            jM14493IiL = 576460752303423488L;
        } else if (i != 90) {
            int i2 = 0;
            jM14493IiL = 0;
            switch (i) {
                case 44:
                    if (abstractC1188ili.m872IiL().f19115iILLL1 < 3473408) {
                        jM14493IiL = 70368744177664L;
                        break;
                    } else {
                        iiIIi11[] iiiii11ArrMo14095Lii1ii = mo14095Lii1ii();
                        int length = iiiii11ArrMo14095Lii1ii.length;
                        while (true) {
                            if (i2 < length) {
                                iiIIi11 iiiii112 = iiiii11ArrMo14095Lii1ii[i2];
                                if (!p046LIIi.ILil.I11li1(iiiii112.f32071I1LI11, TypeConstants.f32499IliI)) {
                                    i2++;
                                } else if (iiiii112.f32074liliiL1 instanceof l1IIi1) {
                                    jM14493IiL = 4611756387171565568L;
                                }
                                break;
                            }
                        }
                    }
                    break;
                case 45:
                    jM14493IiL = 140737488355328L;
                    break;
                case 46:
                    jM14493IiL = 281474976710656L;
                    break;
                case 47:
                    jM14493IiL = 562949953421312L;
                    break;
                case 48:
                    if (iiiii11 != null) {
                        ILL ill = iiiii11.f32074liliiL1;
                        if ((ill.f18149lILiL & 3) == 1 && (ill instanceof lI1I1) && (llLLLMo14044LilI = ((lI1I1) ill).mo14044LilI()) != null && llLLLMo14044LilI.f21620lili.f18423lilIL == 51) {
                            jM14493IiL = m14493IiL(llLLLMo14044LilI.f474II);
                        }
                    }
                    break;
                case 49:
                    jM14493IiL = FileUtils.ONE_PB;
                    break;
                case 50:
                    long j = 34359738368L;
                    if (iiiii11 == null) {
                        jM14493IiL = j;
                    } else {
                        ILL ill2 = iiiii11.f32074liliiL1;
                        if (ill2 instanceof lLi1LL) {
                            ILL[] illArr = ((lLi1LL) ill2).f17944I1l;
                            if (illArr != null) {
                                int length2 = illArr.length;
                                while (i2 < length2) {
                                    ILL ill3 = illArr[i2];
                                    if ((ill3.f18149lILiL & 3) == 1 && (llLLLMo14044LilI3 = ((lI1I1) ill3).mo14044LilI()) != null && llLLLMo14044LilI3.f21620lili.f18423lilIL == 52) {
                                        long jM14486IlILil = m14486IlILil(llLLLMo14044LilI3.f474II);
                                        if ((j & jM14486IlILil) != 0) {
                                            abstractC1188ili.mo559IlL1ll1().m16256LllL(abstractC3741ILl, (I1IILIIL) ill3);
                                        } else {
                                            j |= jM14486IlILil;
                                        }
                                    }
                                    i2++;
                                }
                            }
                        } else if ((ill2.f18149lILiL & 3) == 1 && (llLLLMo14044LilI2 = ((lI1I1) ill2).mo14044LilI()) != null && llLLLMo14044LilI2.f21620lili.f18423lilIL == 52) {
                            jM14493IiL = 34359738368L | m14486IlILil(llLLLMo14044LilI2.f474II);
                            break;
                        }
                        jM14493IiL = j;
                    }
                    break;
            }
        } else {
            jM14493IiL = 1152921504606846976L;
        }
        if (abstractC3741ILl.m14773LII1(64)) {
            jM14495IlLLl = 36028797018963968L;
        } else if (abstractC3741ILl.m14773LII1(32)) {
            jM14495IlLLl = 72057594037927936L;
        } else {
            if (!abstractC3741ILl.m14773LII1(128)) {
                return jM14493IiL;
            }
            jM14495IlLLl = m14495IlLLl(abstractC3741ILl, iiiii11);
        }
        return jM14495IlLLl | jM14493IiL;
    }

    public void l11(C1187il c1187il) {
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) this.f32205LIL;
        iiIIi11[] iiiii11ArrMo14095Lii1ii = mo14095Lii1ii();
        if (iiiii11ArrMo14095Lii1ii == null || iiiii11ArrMo14095Lii1ii.length != 1) {
            return;
        }
        Object obj = iiiii11ArrMo14095Lii1ii[0].f32073LlIILI.f32582ILil;
        if (obj instanceof AbstractC3741ILl) {
            AbstractC3741ILl abstractC3741ILl2 = (AbstractC3741ILl) obj;
            if (abstractC3741ILl2.mo14730Ll1()) {
                abstractC3741ILl.i1iI(abstractC3741ILl2);
                m14490iL11ll(iiiii11ArrMo14095Lii1ii[0], c1187il, abstractC3741ILl2, abstractC3741ILl, false);
            }
        }
    }

    public boolean l1ILIl() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f32223LlIILI;
        if (lil == null) {
            return false;
        }
        long jMo490L11I = lil.mo490L11I();
        if ((27021597764222976L & jMo490L11I) != 0 && (17523466567680L & jMo490L11I) == 0) {
            return false;
        }
        long j = jMo490L11I & 52776558133248L;
        return j == 0 || j == 35184372088832L;
    }

    public boolean lILIlI() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f32223LlIILI;
        if (lil == null) {
            return false;
        }
        long jMo490L11I = lil.mo490L11I();
        if ((2332882164804222976L & jMo490L11I) == 0 || (27021597764222976L & jMo490L11I) == 0) {
            return false;
        }
        long j = jMo490L11I & 52776558133248L;
        return j != 0 && j == 52776558133248L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f1, code lost:
    
        if (r11 != 2052) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0272  */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v29 */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14022IlL1ll1(Il1iLLi.C1187il r26) {
        /*
            Method dump skipped, instruction units count: 830
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation.mo14022IlL1ll1(Il1iLLi.丨il):org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil");
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public boolean m14496I() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f32223LlIILI;
        if (lil == null) {
            return false;
        }
        long jMo490L11I = lil.mo490L11I();
        if ((27021597764222976L & jMo490L11I) != 0 && (17523466567680L & jMo490L11I) == 0) {
            return false;
        }
        long j = jMo490L11I & 52776558133248L;
        return j != 0 && j == 52776558133248L;
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public boolean m14497LllL() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f32223LlIILI;
        if (lil == null) {
            return false;
        }
        long jMo490L11I = lil.mo490L11I();
        if ((2332882164804222976L & jMo490L11I) == 0 || (27021597764222976L & jMo490L11I) == 0) {
            return false;
        }
        long j = jMo490L11I & 52776558133248L;
        return j == 0 || j == 35184372088832L;
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public static AnnotationTargetAllowed m14485IiL(Annotation annotation, C1187il c1187il, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i) {
        long jMo490L11I = lil.mo490L11I();
        if ((2332882164804222976L & jMo490L11I) == 0) {
            if (i == 4100 || i == 16388) {
                c1187il.mo559IlL1ll1().m15936LI1l(annotation);
            }
            return AnnotationTargetAllowed.YES;
        }
        if ((17523466567680L & jMo490L11I) == 0 && (27021597764222976L & jMo490L11I) != 0 && c1187il.m872IiL().f19110L11I < 3407872 && (i == 1 || i == 2 || i == 4 || i == 8 || i == 16 || i == 2052)) {
            c1187il.mo559IlL1ll1().I1iIl(annotation);
        }
        return LIIIiI(annotation.f32205LIL, c1187il, lil, i, jMo490L11I);
    }

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public static void m14488LilI(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, AbstractC1188ili abstractC1188ili, AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2) {
        long jMo490L11I = abstractC3741ILl2.mo490L11I();
        long j = 17523466567680L;
        if ((jMo490L11I & 2332882164804222976L) == 0) {
            jMo490L11I = 17523466567680L;
        }
        long jMo490L11I2 = abstractC3741ILl.mo490L11I();
        if ((jMo490L11I2 & 2332882164804222976L) != 0) {
            j = jMo490L11I2;
        }
        long j2 = jMo490L11I & 2332882164804222976L;
        long j3 = 2332882164804222976L & j;
        if (((~j2) & j3) != 0) {
            ILil iLil = new ILil(j3, j2);
            iLil.ILil(68719476736L, TypeConstants.f32471I1);
            iLil.ILil(137438953472L, TypeConstants.f18550i11i);
            iLil.ILil(274877906944L, TypeConstants.f32503L1iI1);
            iLil.ILil(549755813888L, TypeConstants.f32567lL);
            iLil.ILil(FileUtils.ONE_TB, TypeConstants.f32560l1Lll);
            iLil.ILil(2199023255552L, TypeConstants.f32476I1IILIIL);
            iLil.I1I(TypeConstants.f32555ill1LI1l);
            iLil.ILil(8796093022208L, TypeConstants.f18519lIIiIlL);
            iLil.ILil(18014398509481984L, TypeConstants.f18507i1I1I1l);
            iLil.ILil(9007199254740992L, TypeConstants.f32514LL);
            iLil.ILil(LockFreeTaskQueueCore.CLOSED_MASK, TypeConstants.f32525LiL1);
            if (iLil.m14501IL()) {
                abstractC3741ILl2.mo650L1();
                abstractC1188ili.mo559IlL1ll1().m16024iLii(iL1Iii, abstractC3741ILl2, abstractC3741ILl, iLil.toString());
            }
        }
    }

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public static void m14490iL11ll(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, C1187il c1187il, AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2, boolean z) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii2;
        AbstractC3741ILl abstractC3741ILl3;
        AbstractC3741ILl abstractC3741ILl4;
        I1L11L[] i1l11lArrLiIi = abstractC3741ILl.liIi();
        int length = i1l11lArrLiIi.length;
        int i = 0;
        boolean z2 = false;
        while (i < length) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii3 = iL1Iii;
            AbstractC3741ILl abstractC3741ILl5 = abstractC3741ILl;
            AbstractC3741ILl abstractC3741ILl6 = abstractC3741ILl2;
            I1L11L i1l11l = i1l11lArrLiIi[i];
            if (p046LIIi.ILil.I11li1(i1l11l.f360ILlLl, TypeConstants.f32536i1)) {
                if (!i1l11l.f361II.I1IILIIL() || i1l11l.f361II.mo14733L11() != 1 || !org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) i1l11l.f361II).m14732IlLLl(), abstractC3741ILl6)) {
                    abstractC3741ILl6.mo650L1();
                    c1187il.mo559IlL1ll1().L1ii1(iL1Iii3, abstractC3741ILl5, abstractC3741ILl6, i1l11l.f361II);
                }
                z2 = true;
            } else if ((i1l11l.f359lilIL & 131072) == 0) {
                abstractC3741ILl6.mo650L1();
                c1187il.mo559IlL1ll1().L1li1(iL1Iii3, abstractC3741ILl5, i1l11l.f360ILlLl);
            }
            i++;
            iL1Iii = iL1Iii3;
            abstractC3741ILl2 = abstractC3741ILl6;
            abstractC3741ILl = abstractC3741ILl5;
        }
        if (!z2) {
            abstractC3741ILl2.mo650L1();
            c1187il.mo559IlL1ll1().Li1l(iL1Iii, abstractC3741ILl);
        }
        if (z) {
            m14492iIli1((Annotation) iL1Iii, c1187il, abstractC3741ILl, abstractC3741ILl2);
        } else {
            m14488LilI(iL1Iii, c1187il, abstractC3741ILl, abstractC3741ILl2);
        }
        long jIlll = illl(abstractC3741ILl2);
        long jIlll2 = illl(abstractC3741ILl);
        if (jIlll2 < jIlll) {
            abstractC3741ILl2.mo650L1();
            iL1Iii2 = iL1Iii;
            abstractC3741ILl3 = abstractC3741ILl;
            abstractC3741ILl4 = abstractC3741ILl2;
            c1187il.mo559IlL1ll1().m15886IL11L(iL1Iii2, abstractC3741ILl4, m14487IiILI(jIlll), abstractC3741ILl3, m14487IiILI(jIlll2));
        } else {
            iL1Iii2 = iL1Iii;
            abstractC3741ILl3 = abstractC3741ILl;
            abstractC3741ILl4 = abstractC3741ILl2;
        }
        if ((abstractC3741ILl4.mo490L11I() & 140737488355328L) != 0 && (abstractC3741ILl3.mo490L11I() & 140737488355328L) == 0) {
            abstractC3741ILl4.mo650L1();
            c1187il.mo559IlL1ll1().IlIil11(iL1Iii2, abstractC3741ILl4, abstractC3741ILl3);
        }
        if ((abstractC3741ILl4.mo490L11I() & 281474976710656L) != 0 && (abstractC3741ILl3.mo490L11I() & 281474976710656L) == 0) {
            abstractC3741ILl4.mo650L1();
            c1187il.mo559IlL1ll1().m15984LLl(iL1Iii2, abstractC3741ILl4, abstractC3741ILl3);
        }
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public static void m14491iiLL(Annotation annotation, C1187il c1187il, AbstractC3741ILl abstractC3741ILl, int i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i, long j) {
        AnnotationTargetAllowed annotationTargetAllowedM14485IiL;
        if (abstractC3741ILl.Lil() && (annotationTargetAllowedM14485IiL = m14485IiL(annotation, c1187il, abstractC3741ILl, i)) != AnnotationTargetAllowed.YES) {
            if (annotationTargetAllowedM14485IiL == AnnotationTargetAllowed.TYPE_ANNOTATION_ON_QUALIFIED_NAME) {
                c1187il.mo559IlL1ll1().l1i1LIl(annotation);
            } else {
                c1187il.mo559IlL1ll1().m16035ii1(annotation);
            }
            if (i1i instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) {
                ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) i1i).f18424ILlLl &= ~j;
            }
        }
    }

    public static long illl(AbstractC3741ILl abstractC3741ILl) {
        long jMo490L11I = abstractC3741ILl.mo490L11I() & 52776558133248L;
        if (jMo490L11I != 0) {
            return jMo490L11I;
        }
        return 35184372088832L;
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public static void m14492iIli1(Annotation annotation, C1187il c1187il, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2) {
        if (lil2.Lil() && m14485IiL(annotation, c1187il, lil, annotation.f32205LIL.mo507llL1ii()) != AnnotationTargetAllowed.YES) {
            c1187il.mo559IlL1ll1().m16039iiLL(annotation, lil);
        }
    }

    /* JADX INFO: renamed from: Ii丨丨Li, reason: contains not printable characters */
    public void m14494IiLi(AbstractC1188ili abstractC1188ili, int i, int i2, boolean z) {
        lIiI liii;
        iiIIi11[] iiiii11ArrMo14095Lii1ii = mo14095Lii1ii();
        int length = iiiii11ArrMo14095Lii1ii.length;
        int i3 = 0;
        while (true) {
            liii = null;
            if (i3 >= length) {
                break;
            }
            iiIIi11 iiiii11 = iiiii11ArrMo14095Lii1ii[i3];
            if (p046LIIi.ILil.I11li1(iiiii11.f32071I1LI11, TypeConstants.f32536i1)) {
                ILL ill = iiiii11.f32074liliiL1;
                if (ill instanceof lLi1LL) {
                    ILL[] illArr = ((lLi1LL) ill).f17944I1l;
                    if (illArr != null) {
                        int length2 = illArr.length;
                        for (int i4 = 0; i4 < length2; i4++) {
                            p18811.iILLL1 iilll1 = illArr[i4].f32221I1LI11;
                            if (iilll1 != p18811.iILLL1.f32995IL1Iii && iilll1.mo15564() == 11) {
                                lIiI liiiIIi1 = p18811.IL.iIi1(iilll1.mo15565LLlI1());
                                if (liiiIIi1 != null) {
                                    if (liii == null) {
                                        liii = new lIiI(liiiIIi1);
                                    } else if (liii.m15602il(liiiIIi1) == null) {
                                        abstractC1188ili.mo559IlL1ll1().Li1Li(illArr[i4]);
                                    }
                                } else {
                                    abstractC1188ili.mo559IlL1ll1().m15982LI(illArr[i4]);
                                }
                            }
                        }
                    }
                } else {
                    p18811.iILLL1 iilll12 = ill.f32221I1LI11;
                    if (iilll12 != p18811.iILLL1.f32995IL1Iii && iilll12.mo15564() == 11) {
                        lIiI liiiIIi12 = p18811.IL.iIi1(iilll12.mo15565LLlI1());
                        if (liiiIIi12 != null) {
                            liii = new lIiI(liiiIIi12);
                        } else {
                            abstractC1188ili.mo559IlL1ll1().m15982LI(ill);
                        }
                    }
                }
            } else {
                i3++;
            }
        }
        lIiI liii2 = liii;
        if (z && liii2 != null) {
            abstractC1188ili.Li().m14608iI1LI(liii2, this, i, i2, abstractC1188ili.mo875LIIlL());
        }
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public static String m14487IiILI(long j) {
        if ((j & 52776558133248L) == 52776558133248L) {
            return new String(TypeConstants.f18455I);
        }
        if ((j & 17592186044416L) != 0) {
            return new String(TypeConstants.f32541iI);
        }
        return new String(TypeConstants.f18480LlLiLL);
    }
}
