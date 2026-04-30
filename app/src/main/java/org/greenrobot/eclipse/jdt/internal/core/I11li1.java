package org.greenrobot.eclipse.jdt.internal.core;

import iI1Lll.L11I;
import iiiL.AbstractC3380i;
import iiiL.i1;
import java.util.HashMap;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.core.ILLIi;
import org.greenrobot.eclipse.jdt.core.InterfaceC3730lIII;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.L11;
import org.greenrobot.eclipse.jdt.core.L111;
import org.greenrobot.eclipse.jdt.core.iILLL1;
import org.greenrobot.eclipse.jdt.core.li11;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.l;
import p165lil.InterfaceC1101;
import p185lil.ILI1Ll;
import p185lil.Li1l;
import p185lil.iI;
import p185lil.iIlL1;
import p185lil.iiIIi11;
import p185lil.lLi1LL;
import p259llii.C3812lIII;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class I11li1 extends AbstractC3380i implements InterfaceC3730lIII {

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static final InterfaceC3730lIII[] f18641i11i = new InterfaceC3730lIII[0];

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public boolean f32626I1;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public String f18642I;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f18643LIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f18644LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f32627i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f32628iI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f18645iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public iILLL1[] f18646iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f18647ili11;

    public class IL1Iii extends I1I {

        /* JADX INFO: renamed from: I1, reason: collision with root package name */
        public final /* synthetic */ int f32629I1;

        /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
        public L111[] f18649LlLiLL;

        /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
        public final /* synthetic */ int f18650iILilI;

        /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
        public final /* synthetic */ int f18651iiIIi11;

        /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
        public final /* synthetic */ int f18652i11i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(LlLI1 llLI1, String str, int i, int i2, int i3, int i4) {
            super(llLI1, str);
            this.f18651iiIIi11 = i;
            this.f18650iILilI = i2;
            this.f32629I1 = i3;
            this.f18652i11i = i4;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.core.I1I, iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.core.LlIl
        /* JADX INFO: renamed from: I丨Ii */
        public L11 mo10494IIi() {
            int i = this.f32629I1;
            return new li11(i, (this.f18652i11i - i) + 1);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L
        public boolean exists() {
            return this.f18739ill.exists();
        }
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public void IIi1II(StringBuffer stringBuffer) {
        m14991LIIlL(stringBuffer, true);
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: iI1L1丨Ll */
    public void mo10454iI1L1Ll(Object obj, HashMap map, p165lil.llI lli2) {
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 14;
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ILI */
    public Object mo10355ILI() {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return '@';
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.core.iILLl
    public String IL1Iii() {
        return this.f32627i1;
    }

    /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
    public String m14990IliLL1i() {
        return this.f18642I;
    }

    /* JADX INFO: renamed from: LIIl丨丨L, reason: contains not printable characters */
    public void m14991LIIlL(StringBuffer stringBuffer, boolean z) {
        if (z) {
            ((LlLI1) getParent()).IIi1II(stringBuffer);
        }
        stringBuffer.append(mo10331i());
        stringBuffer.append(this.f32627i1);
        stringBuffer.append('!');
        stringBuffer.append(this.f18647ili11);
        stringBuffer.append('!');
        stringBuffer.append(this.f18643LIl);
        stringBuffer.append('!');
        stringBuffer.append(this.f32628iI);
        stringBuffer.append('!');
        stringBuffer.append(this.f18644LlLiLL);
        stringBuffer.append('!');
        lLIL1(stringBuffer, this.f18642I);
        stringBuffer.append('!');
        stringBuffer.append(this.f18645iILilI);
        stringBuffer.append('!');
        stringBuffer.append(this.f32626I1);
        if (this.f30281iIilII1 > 1) {
            stringBuffer.append('!');
            stringBuffer.append(this.f30281iIilII1);
        }
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.core.I11L
    public L11I LIlLi() throws JavaModelException {
        this.f18739ill.LIlLi();
        return null;
    }

    public final iILLL1[] Li(Annotation[] annotationArr) {
        int length;
        if (annotationArr == null || (length = annotationArr.length) == 0) {
            return I1I.f18653LIl;
        }
        iILLL1[] iilll1Arr = new iILLL1[length];
        for (int i = 0; i < length; i++) {
            iilll1Arr[i] = Lli(annotationArr[i], this);
        }
        return iilll1Arr;
    }

    public final iILLL1 Lli(Annotation annotation, LlLI1 llLI1) {
        L111[] l111Arr;
        int length;
        IL1Iii iL1Iii = new IL1Iii(llLI1, new String(p046LIIi.ILil.Lil(annotation.f18144i1i.lILIlI(), FilenameUtils.EXTENSION_SEPARATOR)), annotation.f18144i1i.I1I(), annotation.f18144i1i.m145241(), annotation.I1I(), annotation.f18145iI1II);
        iiIIi11[] iiiii11ArrMo14095Lii1ii = annotation.mo14095Lii1ii();
        if (iiiii11ArrMo14095Lii1ii == null || (length = iiiii11ArrMo14095Lii1ii.length) == 0) {
            l111Arr = I1I.f32630iI;
        } else {
            l111Arr = new L111[length];
            for (int i = 0; i < length; i++) {
                iiIIi11 iiiii11 = iiiii11ArrMo14095Lii1ii[i];
                i1 i1Var = new i1(new String(iiiii11.f32071I1LI11));
                i1Var.f30236ILil = m14992IiIi(i1Var, iiiii11.f32074liliiL1, iL1Iii);
                l111Arr[i] = i1Var;
            }
        }
        iL1Iii.f18649LlLiLL = l111Arr;
        return iL1Iii;
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (!(obj instanceof I11li1)) {
            return false;
        }
        I11li1 i11li1 = (I11li1) obj;
        return this.f18647ili11 == i11li1.f18647ili11 && this.f18643LIl == i11li1.f18643LIl && this.f32628iI == i11li1.f32628iI && this.f18644LlLiLL == i11li1.f18644LlLiLL && super.equals(obj);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L
    public boolean exists() {
        return this.f18739ill.exists();
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.core.lLi1LL
    public iILLL1[] getAnnotations() {
        return this.f18646iiIIi11;
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.core.I11L
    public InterfaceC1101 getPath() {
        return this.f18739ill.getPath();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public int hashCode() {
        return p172ll1lLI.LlLI1.IL1Iii(this.f18739ill.hashCode(), this.f32628iI);
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public L11I lI11lLL() {
        this.f18739ill.lI11lLL();
        return null;
    }

    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public final Object m14992IiIi(i1 i1Var, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill, LlLI1 llLI1) {
        if (ill instanceof l) {
            return null;
        }
        if (ill instanceof iI) {
            ((iI) ill).mo14139iiLL();
            return p172ll1lLI.LlLI1.m13639Ll1(i1Var, ill.f32221I1LI11);
        }
        if (ill instanceof Annotation) {
            i1Var.f30234I1I = 10;
            return Lli((Annotation) ill, llLI1);
        }
        if (ill instanceof p185lil.iIlLiL) {
            char[] cArrLil = p046LIIi.ILil.Lil(((p185lil.iIlLiL) ill).f17898I1l.lILIlI(), FilenameUtils.EXTENSION_SEPARATOR);
            i1Var.f30234I1I = 11;
            return new String(cArrLil);
        }
        if (ill instanceof ILI1Ll) {
            char[] cArrLil2 = p046LIIi.ILil.Lil(((ILI1Ll) ill).f31983LIL, FilenameUtils.EXTENSION_SEPARATOR);
            i1Var.f30234I1I = 12;
            return new String(cArrLil2);
        }
        if (ill instanceof iIlL1) {
            char[] cArr = ((iIlL1) ill).f32058LIL;
            if (cArr == C3812lIII.f20246li1Ii1i) {
                i1Var.f30234I1I = 14;
                return null;
            }
            i1Var.f30234I1I = 13;
            return new String(cArr);
        }
        if (!(ill instanceof lLi1LL)) {
            if (!(ill instanceof Li1l)) {
                i1Var.f30234I1I = 14;
                return null;
            }
            Li1l li1l = (Li1l) ill;
            if (((li1l.f18149lILiL & 4032) >> 6) == 13) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill2 = li1l.f17886iI1II;
                if (ill2 instanceof iI) {
                    iI iIVar = (iI) ill2;
                    iIVar.mo14139iiLL();
                    return p172ll1lLI.LlLI1.m13650llL1ii(i1Var, iIVar.f32221I1LI11);
                }
            }
            i1Var.f30234I1I = 14;
            return null;
        }
        i1Var.f30234I1I = -1;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = ((lLi1LL) ill).f17944I1l;
        int length = illArr == null ? 0 : illArr.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            int i2 = i1Var.f30234I1I;
            Object objM14992IiIi = m14992IiIi(i1Var, illArr[i], llLI1);
            if (i2 != -1 && i1Var.f30234I1I != i2) {
                i1Var.f30234I1I = 14;
            }
            objArr[i] = objM14992IiIi;
        }
        if (i1Var.f30234I1I == -1) {
            i1Var.f30234I1I = 14;
        }
        return objArr;
    }

    public I11li1(LlLI1 llLI1, String str, int i, int i2, int i3, int i4, String str2, Annotation[] annotationArr, int i5, boolean z) {
        super(llLI1);
        this.f32627i1 = str;
        this.f18647ili11 = i;
        this.f18643LIl = i2;
        this.f32628iI = i3;
        this.f18644LlLiLL = i4;
        this.f18642I = str2;
        this.f18646iiIIi11 = Li(annotationArr);
        this.f18645iILilI = i5;
        this.f32626I1 = z;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        stringBuffer.append(m15099iLI(i));
        if (obj != LlLI1.f18730I1L11L) {
            stringBuffer.append(ILLIi.m14438LlIl(m14990IliLL1i()));
            stringBuffer.append(" ");
        }
        mo10473l1L(stringBuffer);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ili丨 */
    public org.greenrobot.eclipse.jdt.core.ILL mo10345ili() {
        org.greenrobot.eclipse.jdt.core.I11L parent = getParent();
        while (parent instanceof org.greenrobot.eclipse.jdt.core.LL1IL) {
            parent = parent.getParent();
        }
        if (parent instanceof org.greenrobot.eclipse.jdt.core.ILL) {
            return (org.greenrobot.eclipse.jdt.core.ILL) parent;
        }
        return null;
    }
}
