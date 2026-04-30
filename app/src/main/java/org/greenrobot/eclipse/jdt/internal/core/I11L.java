package org.greenrobot.eclipse.jdt.internal.core;

import iiiL.iIilII1;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.env.C1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L1l;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p185lil.C3710lL;
import p185lil.L111;
import p185lil.L1iI1;
import p185lil.LL;
import p185lil.iI1LI;
import p185lil.iIl1il;
import p185lil.li;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class I11L extends iiiL.ILil implements L1l {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public IL1Iii[] f18629I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ILil[] f18630ILLIi;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public char[] f18631LIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public char[][] f32623i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public Map f32624iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.I11L[] f18632iI1iI = LlLI1.f18735iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public ILil[] f32625iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.llI f18633ili11;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public I1I[] f18634li11;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final char[][] f18626LlLiLL = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 0, 0);

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static final IL1Iii[] f18625I = new IL1Iii[0];

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static final ILil[] f18628iiIIi11 = new ILil[0];

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static final I1I[] f18627iILilI = new I1I[0];

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public static final ILil[] f32622I1 = new ILil[0];

    public static class I1I extends iIilII1 implements l.I1I {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public char[] f18635IIiI;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public char[][] f18636lliiI1;

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.I1I
        public char[] name() {
            return this.f18635IIiI;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f18635IIiI);
            stringBuffer.append(" with ");
            int i = 0;
            while (true) {
                char[][] cArr = this.f18636lliiI1;
                if (i >= cArr.length) {
                    stringBuffer.append(';');
                    return stringBuffer.toString();
                }
                stringBuffer.append(cArr[i]);
                if (i < this.f18636lliiI1.length - 1) {
                    stringBuffer.append(", ");
                }
                i++;
            }
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.I1I
        public char[][] with() {
            return this.f18636lliiI1;
        }
    }

    public static class IL1Iii extends iIilII1 implements l.IL1Iii {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public char[] f18637IIiI;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public int f18638lliiI1;

        public /* synthetic */ boolean LiL1() {
            return org.greenrobot.eclipse.jdt.internal.compiler.env.llliI.IL1Iii(this);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.IL1Iii
        /* JADX INFO: renamed from: L丨1l */
        public /* synthetic */ boolean mo2636L1l() {
            return org.greenrobot.eclipse.jdt.internal.compiler.env.llliI.ILil(this);
        }

        @Override // iiiL.iIilII1
        public int getModifiers() {
            return this.f18638lliiI1;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.IL1Iii
        public char[] name() {
            return this.f18637IIiI;
        }
    }

    public static class ILil extends iIilII1 implements l.ILil {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public char[] f18639IIiI;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public char[][] f18640lliiI1;

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.ILil
        /* JADX INFO: renamed from: LlLiL丨L丨 */
        public /* synthetic */ boolean mo2638LlLiLL() {
            return C1.IL1Iii(this);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.ILil
        /* JADX INFO: renamed from: I丨Ii */
        public char[][] mo2637IIi() {
            return this.f18640lliiI1;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.ILil
        public char[] name() {
            return this.f18639IIiI;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f18639IIiI);
            if (this.f18640lliiI1 != null) {
                stringBuffer.append(" to ");
                for (char[] cArr : this.f18640lliiI1) {
                    stringBuffer.append(cArr);
                }
            }
            stringBuffer.append(';');
            return stringBuffer.toString();
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    /* JADX INFO: renamed from: iiIIi丨11 */
    public /* synthetic */ boolean mo2633iiIIi11() {
        return org.greenrobot.eclipse.jdt.internal.compiler.env.I11L.IL1Iii(this);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public /* synthetic */ boolean mo2635() {
        return org.greenrobot.eclipse.jdt.internal.compiler.env.I11L.ILil(this);
    }

    public static I11L ILI1Ll(L1iI1 l1iI1) {
        I11L i11l = new I11L();
        i11l.f18631LIl = l1iI1.f17872II;
        i11l.m10451iIl1il(l1iI1.f32019Ll);
        if (l1iI1.f32017LIL > 0) {
            li[] liVarArr = l1iI1.f32027liliiL1;
            IL1Iii[] iL1IiiArr = new IL1Iii[liVarArr.length + 1];
            i11l.f18629I1L11L = iL1IiiArr;
            iL1IiiArr[0] = m14987IillIi();
            int i = 0;
            while (i < liVarArr.length) {
                int i2 = i + 1;
                i11l.f18629I1L11L[i2] = new IL1Iii();
                i11l.f18629I1L11L[i2].f18637IIiI = p046LIIi.ILil.Lil(liVarArr[i].f32100LlIILI.f32096I1LI11, FilenameUtils.EXTENSION_SEPARATOR);
                i11l.f18629I1L11L[i2].f18638lliiI1 = liVarArr[i].f17941I1l;
                i = i2;
            }
        } else {
            i11l.f18629I1L11L = p046LIIi.ILil.I11li1(l1iI1.f17872II, TypeConstants.f32538i1IlIiLI) ? f18625I : new IL1Iii[]{m14987IillIi()};
        }
        if (l1iI1.f17867iI1II > 0) {
            L111[] l111Arr = l1iI1.f32014I1LI11;
            i11l.f18630ILLIi = new ILil[l111Arr.length];
            for (int i3 = 0; i3 < l111Arr.length; i3++) {
                i11l.f18630ILLIi[i3] = LII(l111Arr[i3]);
            }
        } else {
            i11l.f18630ILLIi = f18628iiIIi11;
        }
        if (l1iI1.f17866i1i > 0) {
            LL[] llArr = l1iI1.f32016LIIiL;
            i11l.f32623i1 = new char[llArr.length][];
            for (int i4 = 0; i4 < llArr.length; i4++) {
                i11l.f32623i1[i4] = p046LIIi.ILil.Lil(llArr[i4].f32046LlIILI.lILIlI(), FilenameUtils.EXTENSION_SEPARATOR);
            }
        } else {
            i11l.f32623i1 = f18626LlLiLL;
        }
        if (l1iI1.f17864Ill > 0) {
            iI1LI[] ii1liArr = l1iI1.f32021LlIILI;
            i11l.f18634li11 = new I1I[ii1liArr.length];
            for (int i5 = 0; i5 < ii1liArr.length; i5++) {
                i11l.f18634li11[i5] = LIlLi(ii1liArr[i5]);
            }
        } else {
            i11l.f18634li11 = f18627iILilI;
        }
        if (l1iI1.f17870I1IlL <= 0) {
            i11l.f32625iIilII1 = f32622I1;
            return i11l;
        }
        iIl1il[] iil1ilArr = l1iI1.f32023ii1IlLLL;
        i11l.f32625iIilII1 = new ILil[iil1ilArr.length];
        for (int i6 = 0; i6 < iil1ilArr.length; i6++) {
            i11l.f32625iIilII1[i6] = m149861iIl(iil1ilArr[i6]);
        }
        return i11l;
    }

    public static ILil LII(L111 l111) {
        ILil iLil = new ILil();
        iLil.f18639IIiI = l111.f17876I1l;
        C3710lL[] c3710lLArr = l111.f32032ii1IlLLL;
        if (c3710lLArr != null) {
            iLil.f18640lliiI1 = new char[c3710lLArr.length][];
            for (int i = 0; i < c3710lLArr.length; i++) {
                iLil.f18640lliiI1[i] = c3710lLArr[i].f32097LIIiL;
            }
        }
        return iLil;
    }

    public static I1I LIlLi(iI1LI ii1li) {
        I1I i1i = new I1I();
        i1i.f18635IIiI = p046LIIi.ILil.Lil(ii1li.f32060LlIILI.lILIlI(), FilenameUtils.EXTENSION_SEPARATOR);
        TypeReference[] typeReferenceArr = ii1li.f32061ii1IlLLL;
        i1i.f18636lliiI1 = new char[typeReferenceArr.length][];
        for (int i = 0; i < typeReferenceArr.length; i++) {
            i1i.f18636lliiI1[i] = p046LIIi.ILil.Lil(typeReferenceArr[i].lILIlI(), FilenameUtils.EXTENSION_SEPARATOR);
        }
        return i1i;
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public static ILil m149861iIl(iIl1il iil1il) {
        ILil iLil = new ILil();
        iLil.f18639IIiI = iil1il.f17876I1l;
        C3710lL[] c3710lLArr = iil1il.f32032ii1IlLLL;
        if (c3710lLArr != null) {
            iLil.f18640lliiI1 = new char[c3710lLArr.length][];
            for (int i = 0; i < c3710lLArr.length; i++) {
                iLil.f18640lliiI1[i] = c3710lLArr[i].f32097LIIiL;
            }
        }
        return iLil;
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public static IL1Iii m14987IillIi() {
        IL1Iii iL1Iii = new IL1Iii();
        iL1Iii.f18637IIiI = TypeConstants.f32538i1IlIiLI;
        return iL1Iii;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    public l.I1I[] I11L() {
        return this.f18634li11;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.llL1ii
    public org.greenrobot.eclipse.jdt.core.I11L[] I1IILIIL() {
        return this.f18632iI1iI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    public l.ILil[] IL1Iii() {
        return this.f32625iIilII1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public l.ILil[] mo2631L11I() {
        return this.f18630ILLIi;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    /* JADX INFO: renamed from: iI1i丨I */
    public char[][] mo2632iI1iI() {
        return this.f32623i1;
    }

    public void iIlL1(StringBuffer stringBuffer) {
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        if (isOpen()) {
            stringBuffer.append("open ");
        }
        stringBuffer.append("module ");
        stringBuffer.append(this.f18631LIl);
        stringBuffer.append(' ');
        stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
        stringBuffer.append('\n');
        IL1Iii[] iL1IiiArr = this.f18629I1L11L;
        if (iL1IiiArr != null && iL1IiiArr.length > 0) {
            stringBuffer.append('\n');
            for (int i = 0; i < this.f18629I1L11L.length; i++) {
                stringBuffer.append("\trequires ");
                if (this.f18629I1L11L[i].mo2636L1l()) {
                    stringBuffer.append("transitive ");
                }
                if (this.f18629I1L11L[i].LiL1()) {
                    stringBuffer.append("static ");
                }
                stringBuffer.append(this.f18629I1L11L[i].f18637IIiI);
                stringBuffer.append(';');
                stringBuffer.append('\n');
            }
        }
        ILil[] iLilArr = this.f18630ILLIi;
        if (iLilArr != null && iLilArr.length > 0) {
            stringBuffer.append('\n');
            for (int i2 = 0; i2 < this.f18630ILLIi.length; i2++) {
                stringBuffer.append("\texports ");
                stringBuffer.append(this.f18630ILLIi[i2].toString());
                stringBuffer.append('\n');
            }
        }
        char[][] cArr = this.f32623i1;
        if (cArr != null && cArr.length > 0) {
            stringBuffer.append('\n');
            for (int i3 = 0; i3 < this.f32623i1.length; i3++) {
                stringBuffer.append("\tuses ");
                stringBuffer.append(this.f32623i1[i3]);
                stringBuffer.append('\n');
            }
        }
        I1I[] i1iArr = this.f18634li11;
        if (i1iArr != null && i1iArr.length > 0) {
            stringBuffer.append('\n');
            for (int i4 = 0; i4 < this.f18634li11.length; i4++) {
                stringBuffer.append("\tprovides ");
                stringBuffer.append(this.f18634li11[i4].toString());
                stringBuffer.append('\n');
            }
        }
        ILil[] iLilArr2 = this.f32625iIilII1;
        if (iLilArr2 != null && iLilArr2.length > 0) {
            stringBuffer.append('\n');
            for (int i5 = 0; i5 < this.f32625iIilII1.length; i5++) {
                stringBuffer.append("\topens ");
                stringBuffer.append(this.f32625iIilII1[i5].toString());
                stringBuffer.append('\n');
            }
        }
        stringBuffer.append('\n');
        stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public void m14988iI1LI(org.greenrobot.eclipse.jdt.core.I11L i11l, char[][] cArr) {
        if (cArr == null) {
            return;
        }
        if (this.f32624iI == null) {
            this.f32624iI = new HashMap();
        }
        this.f32624iI.put(i11l, p046LIIi.ILil.I1(cArr));
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public void m14989iil1(org.greenrobot.eclipse.jdt.core.llI lli2) {
        this.f18633ili11 = lli2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    public boolean isOpen() {
        return (this.f15633LlIl & 32) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L1l
    /* JADX INFO: renamed from: lIi丨I */
    public lIlii mo14703lIiI() {
        org.greenrobot.eclipse.jdt.core.I11L parent = this.f18633ili11.getParent();
        if (parent instanceof ILL) {
            return (ILL) parent;
        }
        return null;
    }

    public org.greenrobot.eclipse.jdt.core.llI li() {
        return this.f18633ili11;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    public l.IL1Iii[] llliI() {
        return this.f18629I1L11L;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    public char[] name() {
        return this.f18631LIl;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(getClass().getName());
        iIlL1(stringBuffer);
        return stringBuffer.toString();
    }

    @Override // iiiL.ILil, iiiL.iIilII1
    public /* bridge */ /* synthetic */ int getModifiers() {
        return super.getModifiers();
    }
}
