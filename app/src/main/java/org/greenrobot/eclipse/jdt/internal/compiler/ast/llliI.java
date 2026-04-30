package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.I1L11L;
import Il1iLLi.iI1iI;
import com.google.android.exoplayer2.C;
import java.util.List;
import lLL.i11LL;
import lLL.iIl1il;
import lLL.l1Lll;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortMethod;
import p185lil.L11;
import p259llii.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class llliI extends ILil {

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public TypeReference f18287lilIL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public iILLl[] f18288ILlLl;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public boolean Liil1L1l() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public boolean LI11() {
        return (this.f32230ii1IlLLL & 65536) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x015f  */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void LII() {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI.LII():void");
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public boolean m14664iil1(TypeReference.AnnotationPosition annotationPosition) {
        if (TypeReference.m14633IlLLl(this.f18150I1l)) {
            return true;
        }
        TypeReference typeReference = this.f18287lilIL;
        return typeReference != null && typeReference.lLi(annotationPosition);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    /* JADX INFO: renamed from: i丨ILiiLl */
    public StringBuffer mo14539iILiiLl(int i, StringBuffer stringBuffer) {
        TypeReference typeReference = this.f18287lilIL;
        if (typeReference == null) {
            return stringBuffer;
        }
        StringBuffer stringBufferMo14032LLil = typeReference.mo14032LLil(0, stringBuffer);
        stringBufferMo14032LLil.append(' ');
        return stringBufferMo14032LLil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public void l1Lll(int i, List list) {
        TypeReference.IL1Iii iL1Iii = new TypeReference.IL1Iii(this.f18287lilIL, i, list);
        int length = this.f18150I1l.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f18150I1l[i2].iI(iL1Iii, null);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public iILLl[] lI1I1() {
        return this.f18288ILlLl;
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public void m14665IillIi(IL il2, i11LL i11ll, iIl1il iil1il) {
        llliI lllii;
        char[] cArr;
        if (!this.f18157Lii) {
            try {
                I1L11L i1l11l = this.f32231l11IL;
                if (i1l11l != null) {
                    if (!i1l11l.Liil1L1l() && !this.f32231l11IL.m510li11()) {
                        if (!this.f32231l11IL.I1IILIIL()) {
                            I1L11L i1l11l2 = this.f32231l11IL;
                            if ((i1l11l2.f359lilIL & C.ENCODING_PCM_32BIT) == 0 && i1l11l2.m515i11i()) {
                            }
                        }
                        if (!il2.Li().f18235Ill.f22102iIi1) {
                            this.f32225I1LI11.mo559IlL1ll1().m15876III(this);
                        }
                    }
                    if ((!this.f32231l11IL.f21552lili.mo14778i1I1I1l() || ((cArr = this.f32233liliiL1) != TypeConstants.f18504ili11 && cArr != TypeConstants.f18469LIl)) && !this.f32231l11IL.m510li11() && !this.f32231l11IL.I1()) {
                        if (this.f18288ILlLl != null && !this.f32225I1LI11.Li().f18235Ill.f22102iIi1) {
                            int length = this.f18288ILlLl.length;
                            for (int i = 0; i < length; i++) {
                                iILLl iilll = this.f18288ILlLl[i];
                                if ((iilll.f18294I1IlL.f18398iLLILi & androidx.media3.common.C.BUFFER_FLAG_FIRST_SAMPLE) == 0) {
                                    this.f32225I1LI11.mo559IlL1ll1().LlL1(iilll);
                                }
                            }
                        }
                        lllii = this;
                        try {
                            l1Lll l1lll = new l1Lll(i11ll, lllii, this.f32231l11IL.f362i1iIiI, null, this.f32225I1LI11, iIl1il.f31127ILil);
                            ILil.m14532LlLiLL(il2.llliI(), iil1il, lllii.f32227LIL, lllii.f32231l11IL);
                            AbstractC3741ILl abstractC3741ILl = lllii.f32231l11IL.f21552lili;
                            if ((abstractC3741ILl instanceof iI1iI) && !abstractC3741ILl.mo14788llI11I()) {
                                lllii.f18149lILiL &= -257;
                            }
                            if (lllii.f18152Ill != null) {
                                boolean z = lllii.f32225I1LI11.m872IiL().f32968LI11;
                                int iLL = (iil1il.m12953IIiI() & 3) == 0 ? 0 : 1;
                                int length2 = lllii.f18152Ill.length;
                                for (int i2 = 0; i2 < length2; i2++) {
                                    L111 l111 = lllii.f18152Ill[i2];
                                    iLL = l111.lL(iil1il, lllii.f32225I1LI11, iLL, true);
                                    if (iLL < 2) {
                                        iil1il = l111.mo14023I(lllii.f32225I1LI11, l1lll, iil1il);
                                    }
                                    if (z) {
                                        l1lll.m13007IiL();
                                    }
                                }
                            } else {
                                lllii.f18149lILiL &= -257;
                            }
                            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lllii.f32231l11IL.f361II;
                            if (lil == org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1 || I1IILIIL()) {
                                if ((iil1il.f31128IL1Iii & 1) == 0) {
                                    lllii.f18149lILiL |= 64;
                                }
                            } else if (iil1il != iIl1il.f31127ILil) {
                                lllii.f32225I1LI11.mo559IlL1ll1().iLi(lil, this);
                            }
                            l1lll.m12996IIiI(this);
                            lllii.f32225I1LI11.I1LilL(lllii.f32231l11IL);
                            if (!lllii.f32231l11IL.m516i11LL() && (lllii.f18149lILiL & 256) != 0 && !LI11() && !lllii.f32231l11IL.L1iI1() && !lllii.f32231l11IL.m498iiIIi11()) {
                                if (lllii.f32231l11IL.I1IILIIL() || lllii.f32231l11IL.m480I() || lllii.f32231l11IL.f21552lili.ililL1L1()) {
                                    lllii.f32225I1LI11.mo559IlL1ll1().LlILli11(this);
                                } else {
                                    lllii.f32225I1LI11.mo559IlL1ll1().m16115lLIL(this);
                                }
                            }
                            lllii.f32225I1LI11.illl(iil1il, null, null, null);
                        } catch (AbortMethod unused) {
                            lllii.f18157Lii = true;
                        }
                    }
                }
            } catch (AbortMethod unused2) {
                lllii = this;
            }
        }
    }

    public llliI(L1IIlli.IL il2) {
        super(il2);
        this.f18149lILiL |= 256;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public void LIlLi(L1IIlli.IL1Iii iL1Iii, IL il2) {
        if (iL1Iii.mo1473lILiL(this, il2)) {
            L11 l112 = this.f32228Ll11LL11;
            if (l112 != null) {
                l112.iI(iL1Iii, this.f32225I1LI11);
            }
            Annotation[] annotationArr = this.f18150I1l;
            if (annotationArr != null) {
                int length = annotationArr.length;
                for (int i = 0; i < length; i++) {
                    this.f18150I1l[i].iI(iL1Iii, this.f32225I1LI11);
                }
            }
            iILLl[] iilllArr = this.f18288ILlLl;
            if (iilllArr != null) {
                int length2 = iilllArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    this.f18288ILlLl[i2].iI(iL1Iii, this.f32225I1LI11);
                }
            }
            TypeReference typeReference = this.f18287lilIL;
            if (typeReference != null) {
                typeReference.iI(iL1Iii, this.f32225I1LI11);
            }
            I1I[] i1iArr = this.f32227LIL;
            if (i1iArr != null) {
                int length3 = i1iArr.length;
                for (int i3 = 0; i3 < length3; i3++) {
                    this.f32227LIL[i3].iI(iL1Iii, this.f32225I1LI11);
                }
            }
            TypeReference[] typeReferenceArr = this.f18153i1i;
            if (typeReferenceArr != null) {
                int length4 = typeReferenceArr.length;
                for (int i4 = 0; i4 < length4; i4++) {
                    this.f18153i1i[i4].iI(iL1Iii, this.f32225I1LI11);
                }
            }
            L111[] l111Arr = this.f18152Ill;
            if (l111Arr != null) {
                int length5 = l111Arr.length;
                for (int i5 = 0; i5 < length5; i5++) {
                    this.f18152Ill[i5].iI(iL1Iii, this.f32225I1LI11);
                }
            }
        }
        iL1Iii.Lli(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    /* JADX INFO: renamed from: iI丨1LI */
    public void mo14100iI1LI(iILLL1 iilll1, L11I l11i) {
        iilll1.m16694LiL(this, l11i);
    }
}
