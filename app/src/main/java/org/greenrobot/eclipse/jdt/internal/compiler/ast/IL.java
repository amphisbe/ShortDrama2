package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.C1187il;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import p178lLIL.IiL;
import p185lil.lLi1LL;
import p18811.iILLL1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IL extends ILL {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public TypeReference f18160I1l;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public Annotation[][] f32236LIL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public lLi1LL f18161i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public ILL[] f18162iI1II;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        int length = this.f18162iI1II.length;
        for (int i = 0; i < length; i++) {
            ILL ill = this.f18162iI1II[i];
            if (ill != null) {
                iil1il = ill.mo14023I(c1187il, i11ll, iil1il);
                ill.lI1I1(c1187il, i11ll, iil1il);
            }
        }
        i11ll.m13011LlLLL();
        lLi1LL lli1ll = this.f18161i1i;
        return lli1ll != null ? lli1ll.mo14023I(c1187il, i11ll, iil1il) : iil1il;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        stringBuffer.append("new ");
        this.f18160I1l.LLL(0, stringBuffer);
        for (int i2 = 0; i2 < this.f18162iI1II.length; i2++) {
            Annotation[][] annotationArr = this.f32236LIL;
            if (annotationArr != null && annotationArr[i2] != null) {
                stringBuffer.append(' ');
                IL1Iii.m14515iI1iI(this.f32236LIL[i2], stringBuffer);
                stringBuffer.append(' ');
            }
            if (this.f18162iI1II[i2] == null) {
                stringBuffer.append("[]");
            } else {
                stringBuffer.append(AbstractJsonLexerKt.BEGIN_LIST);
                this.f18162iI1II[i2].mo14032LLil(0, stringBuffer);
                stringBuffer.append(AbstractJsonLexerKt.END_LIST);
            }
        }
        lLi1LL lli1ll = this.f18161i1i;
        if (lli1ll != null) {
            lli1ll.mo14032LLil(0, stringBuffer);
        }
        return stringBuffer;
    }

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public Annotation[][] m14546iL11ll() {
        return this.f32236LIL;
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public void m14547iiLL(int i, int i2, List list) {
        TypeReference.IL1Iii iL1Iii = new TypeReference.IL1Iii(this, i, i2, list);
        this.f18160I1l.iI(iL1Iii, null);
        if (this.f32236LIL != null) {
            int length = this.f18162iI1II.length;
            for (int i3 = 0; i3 < length; i3++) {
                Annotation[] annotationArr = this.f32236LIL[i3];
                int length2 = annotationArr == null ? 0 : annotationArr.length;
                for (int i4 = 0; i4 < length2; i4++) {
                    annotationArr[i4].iI(iL1Iii, null);
                }
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        ILL ill;
        int i = iiL.f31764I11L;
        lLi1LL lli1ll = this.f18161i1i;
        if (lli1ll != null) {
            lli1ll.m14192iiLL(this.f18160I1l, this, c1187il, iiL, z);
            return;
        }
        int length = this.f18162iI1II.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length && (ill = this.f18162iI1II[i3]) != null; i3++) {
            ill.mo14025ILI(c1187il, iiL, true);
            i2++;
        }
        if (i2 == 1) {
            iiL.mo13729IlL(this.f18160I1l, this, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) this.f32223LlIILI);
        } else {
            iiL.iii(this.f18160I1l, this.f32223LlIILI, i2, this);
        }
        if (z) {
            iiL.m13702I11IIi(this.f32222LIIiL);
        } else {
            iiL.m13862l();
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14022IlL1ll1(C1187il c1187il) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil iLil;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo14134IiIi;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14638LI1l = this.f18160I1l.m14638LI1l(c1187il, true);
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        if (lilM14638LI1l == org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1) {
            c1187il.mo559IlL1ll1().lL(this);
            lilM14638LI1l = null;
        }
        int length = this.f18162iI1II.length;
        int i = -1;
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            if (this.f18162iI1II[length] == null) {
                if (i > 0) {
                    c1187il.mo559IlL1ll1().m16200i1iIiI(this, i);
                    break;
                }
            } else if (i < 0) {
                i = length;
            }
        }
        if (this.f18161i1i == null) {
            if (i < 0) {
                c1187il.mo559IlL1ll1().lIi(this);
            }
            if (lilM14638LI1l != null && !lilM14638LI1l.L1ii1()) {
                c1187il.mo559IlL1ll1().IlLLII1I(lilM14638LI1l, this);
            }
        } else if (i >= 0) {
            c1187il.mo559IlL1ll1().m16077lIIiIlL(this);
        }
        for (int i2 = 0; i2 <= i; i2++) {
            ILL ill = this.f18162iI1II[i2];
            if (ill != null && (lilMo14134IiIi = ill.mo14134IiIi(c1187il, (iLil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll))) != null) {
                this.f18162iI1II[i2].mo14083IillIi(c1187il, iLil, lilMo14134IiIi);
            }
        }
        if (lilM14638LI1l != null) {
            if (this.f18162iI1II.length > 255) {
                c1187il.mo559IlL1ll1().m16190LilLL(this);
            }
            if (this.f18160I1l.f18254I1l != null && (lilM14638LI1l.f18424ILlLl & 108086391056891904L) == 108086391056891904L) {
                p234LI.LlLI1 llLI1Mo559IlL1ll1 = c1187il.mo559IlL1ll1();
                Annotation[][] annotationArr = this.f18160I1l.f18254I1l;
                llLI1Mo559IlL1ll1.m15958LL(annotationArr[annotationArr.length - 1]);
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1IiiM903lIiI = c1187il.m903lIiI(lilM14638LI1l, this.f18162iI1II.length);
            this.f32223LlIILI = iL1IiiM903lIiI;
            Annotation[][] annotationArr2 = this.f32236LIL;
            if (annotationArr2 != null) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14518li11 = IL1Iii.m14518li11(c1187il, annotationArr2, iL1IiiM903lIiI);
                this.f32223LlIILI = lilM14518li11;
                long[] jArr = ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lilM14518li11).f18373IIiI;
                if (jArr != null) {
                    for (int i3 = 0; i3 < this.f32236LIL.length; i3++) {
                        if ((jArr[i3] & 108086391056891904L) == 108086391056891904L) {
                            c1187il.mo559IlL1ll1().m15958LL(this.f32236LIL[i3]);
                            jArr[i3] = 0;
                        }
                    }
                }
            }
            if (this.f18161i1i != null) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14666II1LL = lLi1LL.m14666II1LL(c1187il, this.f32223LlIILI, this.f32219ilIlIiI, this.f18162iI1II.length, null);
                this.f32223LlIILI = lilM14666II1LL;
                if (this.f18161i1i.mo14134IiIi(c1187il, lilM14666II1LL) != null) {
                    this.f18161i1i.f17945iI1II = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) this.f32223LlIILI;
                }
            }
            if ((lilM14638LI1l.f18424ILlLl & 128) != 0) {
                return null;
            }
        }
        return this.f32223LlIILI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        Annotation[] annotationArr;
        int length;
        if (iL1Iii.mo1456L(this, c1187il)) {
            int length2 = this.f18162iI1II.length;
            this.f18160I1l.iI(iL1Iii, c1187il);
            for (int i = 0; i < length2; i++) {
                Annotation[][] annotationArr2 = this.f32236LIL;
                if (annotationArr2 == null) {
                    annotationArr = null;
                } else {
                    annotationArr = annotationArr2[i];
                }
                if (annotationArr == null) {
                    length = 0;
                } else {
                    length = annotationArr.length;
                }
                for (int i2 = 0; i2 < length; i2++) {
                    annotationArr[i2].iI(iL1Iii, c1187il);
                }
                ILL ill = this.f18162iI1II[i];
                if (ill != null) {
                    ill.iI(iL1Iii, c1187il);
                }
            }
            lLi1LL lli1ll = this.f18161i1i;
            if (lli1ll != null) {
                lli1ll.iI(iL1Iii, c1187il);
            }
        }
        iL1Iii.m1379LL(this, c1187il);
    }
}
