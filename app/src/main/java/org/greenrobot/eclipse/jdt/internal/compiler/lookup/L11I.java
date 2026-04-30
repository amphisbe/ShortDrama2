package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.C1180ill;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.ILLIi;
import Il1iLLi.LL;
import Il1iLLi.iIl1il;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL;
import p185lil.IL11L;
import p185lil.llL1ii;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class L11I extends iIl1il {

    /* JADX INFO: renamed from: I1iIl, reason: collision with root package name */
    public static final char[] f32469I1iIl = {Typography.dollar, 'L', 'o', 'c', 'a', 'l', Typography.dollar};

    /* JADX INFO: renamed from: iL11l丨, reason: contains not printable characters */
    public I1L11L f18440iL11l;

    /* JADX INFO: renamed from: iL丨i, reason: contains not printable characters */
    public int f18441iLi;

    /* JADX INFO: renamed from: l1i, reason: collision with root package name */
    public llL1ii f32470l1i;

    /* JADX INFO: renamed from: 丨1IlI丨丨, reason: contains not printable characters */
    public C1180ill[] f184421IlI;

    public L11I(IL il2, LL ll2, llL1ii lll1ii) {
        super(new char[][]{p046LIIi.ILil.m1954Ll1(f32469I1iIl, il2.f18404lLi1LL.f31977ii1IlLLL)}, il2, ll2);
        IL11L il11l = il2.f18404lLi1LL;
        if ((il11l.f18149lILiL & 512) != 0) {
            this.f18424ILlLl |= 2100;
        } else {
            this.f18424ILlLl |= 2068;
        }
        this.f32470l1i = lll1ii;
        this.f18441iLi = il11l.f32219ilIlIiI;
        I1L11L i1l11lM560L1l = il2.iIlLiL().m560L1l();
        if (i1l11lM560L1l != null) {
            this.f18440iL11l = i1l11lM560L1l;
        }
        ILLIi iLLIiIIi1 = il2.iIi1();
        if (iLLIiIIi1 != null) {
            ((iIlLiL) iLLIiIIi1.f370lL).LIlIlIL(this);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: IIi丨丨I */
    public I1L11L mo14850IIiI() {
        return this.f18440iL11l;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I丨Ii */
    public char[] mo549IIi() {
        IL il2;
        char[] cArr = this.f18396IIiI;
        if (cArr != null) {
            return cArr;
        }
        if (!m638i1i()) {
            char[] cArrMo549IIi = this.f21601LIii1II.mo549IIi();
            this.f18396IIiI = cArrMo549IIi;
            return cArrMo549IIi;
        }
        if (this.f18396IIiI == null && (il2 = this.f419lilli) != null) {
            this.f18396IIiI = il2.m890iILLL1().LIlIlIL(this);
        }
        return this.f18396IIiI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public int hashCode() {
        return this.f445ll1111i.hashCode();
    }

    /* JADX INFO: renamed from: 丨l, reason: contains not printable characters */
    public void m14891l(Lil lil) {
        char[] cArr = this.f18396IIiI;
        if (cArr == null || !(lil instanceof L11I)) {
            return;
        }
        L11I l11i = (L11I) lil;
        if (l11i.f18396IIiI == null) {
            l11i.IiIllLI(cArr);
            this.f419lilli.m890iILLL1().f21703iIlLiL.I1I(l11i.f18396IIiI, l11i);
        }
    }

    @Override // Il1iLLi.LL, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨 */
    public Lil mo598(Lil lil) {
        L11I l11i = new L11I(this);
        l11i.f445ll1111i = (LL) lil;
        return l11i;
    }

    public AbstractC3741ILl I1iIi() {
        IL il2;
        TypeReference typeReference;
        IL il3;
        if (!m638i1i()) {
            return ((L11I) this.f21601LIii1II).I1iIi();
        }
        AbstractC3741ILl abstractC3741ILl = this.f406IIL;
        if (abstractC3741ILl == null && (il3 = this.f419lilli) != null) {
            return il3.lL();
        }
        AbstractC3741ILl[] abstractC3741ILlArr = this.f416LlI1;
        if (abstractC3741ILlArr != I1I.f18366iI1II) {
            return abstractC3741ILlArr[0];
        }
        if ((this.f18424ILlLl & 131072) != 0 && (il2 = this.f419lilli) != null && (typeReference = il2.f18404lLi1LL.f31981lili.f17814I1l) != null) {
            return (AbstractC3741ILl) typeReference.f32223LlIILI;
        }
        return abstractC3741ILl;
    }

    public void IiIllLI(char[] cArr) {
        if (!m638i1i()) {
            this.f18396IIiI = cArr;
            ((L11I) this.f21601LIii1II).IiIllLI(cArr);
        } else {
            this.f18396IIiI = cArr;
        }
    }

    /* JADX INFO: renamed from: I丨Ii丨I, reason: contains not printable characters */
    public void m14890IIiI(C1187il c1187il, boolean z) {
        if (m638i1i()) {
            C1180ill[] c1180illArr = this.f184421IlI;
            int i = 0;
            if (c1180illArr == null) {
                this.f184421IlI = new C1180ill[1];
            } else {
                int length = c1180illArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.f184421IlI[i2].f21638IL1Iii == c1187il) {
                        return;
                    }
                }
                C1180ill[] c1180illArr2 = this.f184421IlI;
                C1180ill[] c1180illArr3 = new C1180ill[length + 1];
                this.f184421IlI = c1180illArr3;
                System.arraycopy(c1180illArr2, 0, c1180illArr3, 0, length);
                i = length;
            }
            this.f184421IlI[i] = new C1180ill(c1187il, z);
            return;
        }
        throw new IllegalStateException();
    }

    @Override // Il1iLLi.LL, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        if (!m638i1i()) {
            return this.f21601LIii1II.mo482IiL(z);
        }
        char[] cArrMo482IiL = m14774LiI1().mo482IiL(z);
        int iM1972iILLl = p046LIIi.ILil.m1972iILLl(';', cArrMo482IiL);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cArrMo482IiL, 0, iM1972iILLl);
        stringBuffer.append(Typography.dollar);
        stringBuffer.append(String.valueOf(this.f18441iLi));
        if (!l1Lll()) {
            stringBuffer.append(Typography.dollar);
            stringBuffer.append(this.f32434iIL);
        }
        stringBuffer.append(cArrMo482IiL, iM1972iILLl, cArrMo482IiL.length - iM1972iILLl);
        int length = stringBuffer.length();
        char[] cArr = new char[length];
        stringBuffer.getChars(0, length, cArr, 0);
        return cArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIl丨丨L */
    public char[] mo550LIIlL() {
        if (l1Lll()) {
            return p046LIIi.ILil.m1943ILl(TypeConstants.f18522lIII, I1iIi().mo550LIIlL(), TypeConstants.f32515LL1IL);
        }
        return this.f32434iIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public char[] Li() {
        if (!m638i1i()) {
            return this.f21601LIii1II.Li();
        }
        if (this.f32432I1iIi == null && this.f18396IIiI == null) {
            if (l1Lll()) {
                IiIllLI(mo581i1lL1l().mo550LIIlL());
            } else {
                IiIllLI(mo550LIIlL());
            }
        }
        return super.Li();
    }

    @Override // Il1iLLi.iIl1il
    /* JADX INFO: renamed from: i1丨l丨il */
    public void mo761i1lil() {
        if (m638i1i()) {
            if (this.f184421IlI != null) {
                int i = 0;
                while (true) {
                    C1180ill[] c1180illArr = this.f184421IlI;
                    if (i < c1180illArr.length) {
                        C1180ill c1180ill = c1180illArr[i];
                        c1180ill.f21638IL1Iii.l1ILIl(this, c1180ill.f21639ILil);
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        char[] cArrM1965lIiI;
        if (l1Lll()) {
            cArrM1965lIiI = p046LIIi.ILil.m1943ILl(TypeConstants.f18522lIII, I1iIi().iIi1(), TypeConstants.f32515LL1IL);
        } else if (li()) {
            cArrM1965lIiI = p046LIIi.ILil.m1965lIiI(mo764lliiI1().iIi1(), this.f32434iIL, FilenameUtils.EXTENSION_SEPARATOR);
        } else {
            cArrM1965lIiI = this.f32434iIL;
        }
        LlLI1[] llLI1ArrMo636iiLL = mo636iiLL();
        if (llLI1ArrMo636iiLL != I1I.f18365i1i) {
            StringBuffer stringBuffer = new StringBuffer(10);
            stringBuffer.append(cArrM1965lIiI);
            stringBuffer.append(Typography.less);
            int length = llLI1ArrMo636iiLL.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(llLI1ArrMo636iiLL[i].iIi1());
            }
            stringBuffer.append(Typography.greater);
            int length2 = stringBuffer.length();
            char[] cArr = new char[length2];
            stringBuffer.getChars(0, length2, cArr, 0);
            return cArr;
        }
        return cArrM1965lIiI;
    }

    @Override // Il1iLLi.LL, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: ili丨11 */
    public char[] mo578ili11() {
        if (!m638i1i()) {
            return this.f21601LIii1II.mo578ili11();
        }
        if (this.f405I1IL == null && this.f18396IIiI == null) {
            if (l1Lll()) {
                IiIllLI(mo581i1lL1l().mo550LIIlL());
            } else {
                IiIllLI(mo550LIIlL());
            }
        }
        return super.mo578ili11();
    }

    @Override // Il1iLLi.LL
    public String toString() {
        if (m14866i11i()) {
            return String.valueOf(mo6001()) + " (local)";
        }
        if (l1Lll()) {
            return "Anonymous type : " + super.toString();
        }
        if (li()) {
            return "Local member type : " + new String(mo550LIIlL()) + " " + super.toString();
        }
        return "Local type : " + new String(mo550LIIlL()) + " " + super.toString();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨lL */
    public char[] mo520lL() {
        char[] cArrM1965lIiI;
        if (l1Lll()) {
            cArrM1965lIiI = p046LIIi.ILil.m1943ILl(TypeConstants.f18522lIII, I1iIi().mo520lL(), TypeConstants.f32515LL1IL);
        } else if (li()) {
            cArrM1965lIiI = p046LIIi.ILil.m1965lIiI(mo764lliiI1().mo520lL(), this.f32434iIL, FilenameUtils.EXTENSION_SEPARATOR);
        } else {
            cArrM1965lIiI = this.f32434iIL;
        }
        LlLI1[] llLI1ArrMo636iiLL = mo636iiLL();
        if (llLI1ArrMo636iiLL != I1I.f18365i1i) {
            StringBuffer stringBuffer = new StringBuffer(10);
            stringBuffer.append(cArrM1965lIiI);
            stringBuffer.append(Typography.less);
            int length = llLI1ArrMo636iiLL.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(llLI1ArrMo636iiLL[i].mo520lL());
            }
            stringBuffer.append(Typography.greater);
            int length2 = stringBuffer.length();
            char[] cArr = new char[length2];
            stringBuffer.getChars(0, length2, cArr, 0);
            return cArr;
        }
        return cArrM1965lIiI;
    }

    /* JADX INFO: renamed from: 丨丨lLILiL, reason: contains not printable characters */
    public void m14892lLILiL() {
        if (!m638i1i()) {
            this.f18424ILlLl = 2060 | this.f18424ILlLl;
            ((L11I) this.f21601LIii1II).m14892lLILiL();
        } else {
            this.f18424ILlLl = 2060 | this.f18424ILlLl;
        }
    }

    public L11I(L11I l11i) {
        super(l11i);
        this.f184421IlI = l11i.f184421IlI;
        this.f32470l1i = l11i.f32470l1i;
        this.f18441iLi = l11i.f18441iLi;
        this.f18440iL11l = l11i.f18440iL11l;
    }
}
