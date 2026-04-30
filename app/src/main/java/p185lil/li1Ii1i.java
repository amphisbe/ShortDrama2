package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.IliLL1i;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p046LIIi.ILil;

/* JADX INFO: renamed from: l丨丨il.丨li1Ii1i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class li1Ii1i extends ILI {

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public int f17967Ill;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public TypeReference f17968i1i;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[][] LIIIiI() {
        int i = this.f17967Ill;
        return i != 0 ? i != 1 ? new char[][]{ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18574LLlI1, ILil.Lil(this.f17968i1i.LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR))} : new char[][]{ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18567, ILil.Lil(this.f17968i1i.LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR))} : new char[][]{TypeConstants.f18465L111};
    }

    @Override // p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[][] lILIlI() {
        int i = this.f17967Ill;
        return i != 0 ? i != 1 ? new char[][]{ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18574LLlI1, ILil.Lil(this.f17968i1i.lILIlI(), FilenameUtils.EXTENSION_SEPARATOR))} : new char[][]{ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18567, ILil.Lil(this.f17968i1i.lILIlI(), FilenameUtils.EXTENSION_SEPARATOR))} : new char[][]{TypeConstants.f18465L111};
    }

    public li1Ii1i(int i) {
        super(TypeConstants.f18465L111, 0L);
        this.f17967Ill = i;
    }

    @Override // p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        Annotation[] annotationArr;
        Annotation[][] annotationArr2 = this.f18254I1l;
        if (annotationArr2 != null && (annotationArr = annotationArr2[0]) != null) {
            IL1Iii.m14515iI1iI(annotationArr, stringBuffer);
            stringBuffer.append(' ');
        }
        int i2 = this.f17967Ill;
        if (i2 == 0) {
            stringBuffer.append(TypeConstants.f18465L111);
            return stringBuffer;
        }
        if (i2 != 1) {
            stringBuffer.append(TypeConstants.f18465L111);
            stringBuffer.append(TypeConstants.f18574LLlI1);
            this.f17968i1i.mo14032LLil(0, stringBuffer);
            return stringBuffer;
        }
        stringBuffer.append(TypeConstants.f18465L111);
        stringBuffer.append(TypeConstants.f18567);
        this.f17968i1i.mo14032LLil(0, stringBuffer);
        return stringBuffer;
    }

    /* JADX INFO: renamed from: llL丨1, reason: contains not printable characters */
    public final Lil m14203llL1(AbstractC1188ili abstractC1188ili, AbstractC3741ILl abstractC3741ILl, int i) {
        Lil lil;
        TypeReference typeReference = this.f17968i1i;
        if (typeReference != null) {
            Lil lilMo14194L1l = abstractC1188ili.f21687IL1Iii == 3 ? typeReference.mo14194L1l((IL) abstractC1188ili, 256) : typeReference.mo141581((C1187il) abstractC1188ili, true, 256);
            this.f18149lILiL |= this.f17968i1i.f18149lILiL & 1048576;
            if (lilMo14194L1l == null) {
                return null;
            }
            lil = lilMo14194L1l;
        } else {
            lil = null;
        }
        this.f32223LlIILI = abstractC1188ili.llliI().LLL(abstractC3741ILl, i, lil, null, this.f17967Ill);
        m14642lIiILl1(abstractC1188ili, 0);
        if (abstractC1188ili.llliI().m14956ili()) {
            ((IliLL1i) this.f32223LlIILI).ilii(abstractC1188ili, this);
        }
        return this.f32223LlIILI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨L1l */
    public Lil mo14194L1l(IL il2, int i) {
        TypeReference typeReference = this.f17968i1i;
        if (typeReference == null) {
            return null;
        }
        typeReference.mo14194L1l(il2, 256);
        this.f18149lILiL |= this.f17968i1i.f18149lILiL & 1048576;
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨1 */
    public Lil mo141581(C1187il c1187il, boolean z, int i) {
        TypeReference typeReference = this.f17968i1i;
        if (typeReference == null) {
            return null;
        }
        typeReference.mo141581(c1187il, z, 256);
        this.f18149lILiL |= this.f17968i1i.f18149lILiL & 1048576;
        return null;
    }

    @Override // p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        int length;
        if (iL1Iii.mo1451L1I1Ll(this, c1187il)) {
            Annotation[][] annotationArr = this.f18254I1l;
            if (annotationArr != null) {
                Annotation[] annotationArr2 = annotationArr[0];
                if (annotationArr2 == null) {
                    length = 0;
                } else {
                    length = annotationArr2.length;
                }
                for (int i = 0; i < length; i++) {
                    annotationArr2[i].iI(iL1Iii, c1187il);
                }
            }
            TypeReference typeReference = this.f17968i1i;
            if (typeReference != null) {
                typeReference.iI(iL1Iii, c1187il);
            }
        }
        iL1Iii.mo1351IL11L(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public Lil ii1(C1187il c1187il, AbstractC3741ILl abstractC3741ILl, int i) {
        return m14203llL1(c1187il, abstractC3741ILl, i);
    }

    @Override // p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(L1IIlli.IL1Iii iL1Iii, IL il2) {
        int length;
        if (iL1Iii.ILIIiI(this, il2)) {
            Annotation[][] annotationArr = this.f18254I1l;
            if (annotationArr != null) {
                Annotation[] annotationArr2 = annotationArr[0];
                if (annotationArr2 == null) {
                    length = 0;
                } else {
                    length = annotationArr2.length;
                }
                for (int i = 0; i < length; i++) {
                    annotationArr2[i].mo14048ii1(iL1Iii, il2);
                }
            }
            TypeReference typeReference = this.f17968i1i;
            if (typeReference != null) {
                typeReference.mo14048ii1(iL1Iii, il2);
            }
        }
        iL1Iii.L1ii1(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨I11, reason: contains not printable characters */
    public Lil mo14204I11(IL il2, AbstractC3741ILl abstractC3741ILl, int i) {
        return m14203llL1(il2, abstractC3741ILl, i);
    }
}
