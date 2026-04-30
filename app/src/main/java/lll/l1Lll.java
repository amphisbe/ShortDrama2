package lLL;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.ILLIi;
import Il1iLLi.iIlLiL;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L1l;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.llL1ii;
import p185lil.L11;
import p185lil.iLiLI;
import p185lil.llI11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class l1Lll extends i11LL {

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public static final I1I[] f16963ILi = new I1I[0];

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public AbstractC3741ILl[] f16964I1l;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public llL1ii f16965Ill;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public int[] f31141LIL;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public ArrayList f31142Ll11LL11;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public UnconditionalFlowInfo[] f16966i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public int[] f16967iI1II;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public UnconditionalFlowInfo f31143l11IL;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public I1I[] f31144l1LIiIl;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public int[] f16968lIliI;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public boolean f16969I1IlL;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public i11LL f16970Lii;

    public l1Lll(i11LL i11ll, IL1Iii iL1Iii, AbstractC3741ILl[] abstractC3741ILlArr, i11LL i11ll2, C1187il c1187il, UnconditionalFlowInfo unconditionalFlowInfo) {
        this(i11ll, iL1Iii, abstractC3741ILlArr, null, f16963ILi, i11ll2, c1187il, unconditionalFlowInfo);
    }

    public l1Lll(i11LL i11ll, L1l l1l, AbstractC3741ILl[] abstractC3741ILlArr, int[] iArr, i11LL i11ll2, C1187il c1187il, iIl1il iil1il) {
        this(i11ll, l1l, abstractC3741ILlArr, iArr, l1l.f32293ii1IlLLL, i11ll2, c1187il, iil1il.i1());
        UnconditionalFlowInfo unconditionalFlowInfoMo12973li11 = iil1il.mo12973li11();
        unconditionalFlowInfoMo12973li11.f18344L11I = -1L;
        unconditionalFlowInfoMo12973li11.f18347il = -1L;
        unconditionalFlowInfoMo12973li11.f31128IL1Iii |= 64;
        this.f16979lILiL = unconditionalFlowInfoMo12973li11;
    }

    /* JADX INFO: renamed from: I1L丨11L */
    public void mo12939I1L11L(AbstractC3741ILl abstractC3741ILl, UnconditionalFlowInfo unconditionalFlowInfo, Lil lil, Lil lil2, IL1Iii iL1Iii, boolean z) {
        I1I[] i1iArr;
        int iIL1Iii = this.f16965Ill.IL1Iii(abstractC3741ILl);
        int i = iIL1Iii / 32;
        int i2 = 1 << (iIL1Iii % 32);
        if (!z) {
            int[] iArr = this.f31141LIL;
            iArr[i] = iArr[i] | i2;
        }
        int[] iArr2 = this.f16967iI1II;
        iArr2[i] = i2 | iArr2[i];
        int[] iArr3 = this.f16968lIliI;
        if (iArr3 != null) {
            iIL1Iii = iArr3[iIL1Iii];
        }
        if (lil2 != null && (i1iArr = this.f31144l1LIiIl) != null && i1iArr.length > 0 && !z) {
            ((iIlLiL) i1iArr[iIL1Iii].f18146I1IlL).m767LlIl(lil2);
        }
        UnconditionalFlowInfo[] unconditionalFlowInfoArr = this.f16966i1i;
        UnconditionalFlowInfo unconditionalFlowInfo2 = unconditionalFlowInfoArr[iIL1Iii];
        unconditionalFlowInfoArr[iIL1Iii] = (unconditionalFlowInfo2.f31128IL1Iii & 3) == 0 ? unconditionalFlowInfo2.mo12981(unconditionalFlowInfo) : unconditionalFlowInfo.mo12973li11();
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m12996IIiI(ILil iLil) {
        int length;
        L11 l112;
        TypeReference[] typeReferenceArr;
        ILLIi iLLIi = iLil.f32225I1LI11;
        if ((iLil.f32231l11IL.f359lilIL & C.ENCODING_PCM_32BIT) == 0 || iLLIi.m872IiL().f191391) {
            Lil[] lilArr = null;
            if (!iLLIi.m872IiL().f19111LlLLL || (l112 = iLil.f32228Ll11LL11) == null || (typeReferenceArr = l112.f32009LIIiL) == null) {
                length = 0;
            } else {
                length = typeReferenceArr.length;
                if (length > 0) {
                    Lil[] lilArr2 = new Lil[length];
                    for (int i = 0; i < length; i++) {
                        lilArr2[i] = iLil.f32228Ll11LL11.f32009LIIiL[i].f32223LlIILI;
                    }
                    lilArr = lilArr2;
                }
            }
            int length2 = this.f16964I1l.length;
            for (int i2 = 0; i2 < length2; i2++) {
                int iIL1Iii = this.f16965Ill.IL1Iii(this.f16964I1l[i2]);
                if ((this.f16967iI1II[iIL1Iii / 32] & (1 << (iIL1Iii % 32))) == 0) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            iLLIi.mo559IlL1ll1().m16257i(this.f16964I1l[iIL1Iii], iLil, iLil.f18153i1i[iIL1Iii]);
                            break;
                        } else if (Lil.m14849iI1iI(lilArr[i3], this.f16964I1l[i2])) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        }
    }

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: L11丨 */
    public iLiLI mo12943L11() {
        if (!(this.f31154ilIlIiI instanceof iLiLI)) {
            return null;
        }
        iLiLI ililiMo12943L11 = this.f31151ILiL.mo12943L11();
        IL1Iii iL1Iii = this.f31154ilIlIiI;
        if (ililiMo12943L11 == iL1Iii) {
            return null;
        }
        return (iLiLI) iL1Iii;
    }

    public UnconditionalFlowInfo LLL(int i) {
        return this.f16966i1i[i];
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m12997LlIl(C1187il c1187il, L1l l1l) {
        int length = this.f16964I1l.length;
        for (int i = 0; i < length; i++) {
            int i2 = i / 32;
            int i3 = 1 << (i % 32);
            if ((this.f16967iI1II[i2] & i3) == 0) {
                c1187il.mo559IlL1ll1().LIIIiLl(this.f16964I1l[i], m12999lliiI1(i));
            } else if ((this.f31141LIL[i2] & i3) == 0) {
                c1187il.mo559IlL1ll1().m16189LillIL(this.f16964I1l[i], m12999lliiI1(i));
            }
        }
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public void m12998iI1iI(Lil lil) {
        boolean z = false;
        if (this.f31142Ll11LL11 == null) {
            this.f31142Ll11LL11 = new ArrayList(5);
            int i = 0;
            while (true) {
                AbstractC3741ILl[] abstractC3741ILlArr = this.f16964I1l;
                if (i >= abstractC3741ILlArr.length) {
                    break;
                }
                this.f31142Ll11LL11.add(abstractC3741ILlArr[i]);
                i++;
            }
        }
        for (int size = this.f31142Ll11LL11.size() - 1; size >= 0; size--) {
            int iM861lLi1LL = AbstractC1188ili.m861lLi1LL(lil, (Lil) this.f31142Ll11LL11.get(size));
            if (iM861lLi1LL == -1) {
                z = true;
            } else if (iM861lLi1LL == 1) {
                this.f31142Ll11LL11.remove(size);
            }
        }
        if (z) {
            return;
        }
        this.f31142Ll11LL11.add(lil);
    }

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: lI丨lii */
    public String mo12941lIlii() {
        StringBuffer stringBuffer = new StringBuffer("Exception flow context");
        int length = this.f16964I1l.length;
        for (int i = 0; i < length; i++) {
            int i2 = i / 32;
            int i3 = 1 << (i % 32);
            stringBuffer.append(AbstractJsonLexerKt.BEGIN_LIST);
            stringBuffer.append(this.f16964I1l[i].iIi1());
            if ((this.f16967iI1II[i2] & i3) == 0) {
                stringBuffer.append("-not reached");
            } else if ((this.f31141LIL[i2] & i3) == 0) {
                stringBuffer.append("-masked");
            } else {
                stringBuffer.append("-reached");
            }
            int[] iArr = this.f16968lIliI;
            int i4 = iArr != null ? iArr[i] : i;
            stringBuffer.append('-');
            stringBuffer.append(this.f16966i1i[i4].toString());
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        stringBuffer.append("[initsOnReturn -");
        stringBuffer.append(this.f31143l11IL.toString());
        stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final IL1Iii m12999lliiI1(int i) {
        int[] iArr = this.f16968lIliI;
        if (iArr == null) {
            return this.f31144l1LIiIl[i].f17850Ill;
        }
        TypeReference typeReference = this.f31144l1LIiIl[iArr[i]].f17850Ill;
        if (typeReference instanceof llI11I) {
            for (TypeReference typeReference2 : ((llI11I) typeReference).f32131LIL) {
                if (Lil.m14849iI1iI(typeReference2.f32223LlIILI, this.f16964I1l[i])) {
                    return typeReference2;
                }
            }
        }
        return typeReference;
    }

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public void mo12944iILLl(UnconditionalFlowInfo unconditionalFlowInfo) {
        if ((unconditionalFlowInfo.f31128IL1Iii & 1) == 0) {
            UnconditionalFlowInfo unconditionalFlowInfo2 = this.f31143l11IL;
            if ((unconditionalFlowInfo2.f31128IL1Iii & 1) == 0) {
                this.f31143l11IL = unconditionalFlowInfo2.mo12981(unconditionalFlowInfo);
            } else {
                this.f31143l11IL = (UnconditionalFlowInfo) unconditionalFlowInfo.mo12961L11I();
            }
        }
    }

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: 丨il */
    public i11LL mo12942il() {
        return this.f16970Lii;
    }

    public l1Lll(i11LL i11ll, IL1Iii iL1Iii, AbstractC3741ILl[] abstractC3741ILlArr, int[] iArr, I1I[] i1iArr, i11LL i11ll2, C1187il c1187il, UnconditionalFlowInfo unconditionalFlowInfo) {
        int i;
        super(i11ll, iL1Iii, true);
        this.f16965Ill = new llL1ii();
        boolean z = c1187il == c1187il.m924llI11I();
        this.f16969I1IlL = z;
        this.f16964I1l = abstractC3741ILlArr;
        this.f31144l1LIiIl = i1iArr;
        this.f16968lIliI = iArr;
        int length = abstractC3741ILlArr.length;
        int i2 = (length / 32) + 1;
        this.f16967iI1II = new int[i2];
        this.f31141LIL = new int[i2];
        this.f16966i1i = new UnconditionalFlowInfo[length];
        boolean z2 = !z || c1187il.m872IiL().f19124lIII;
        for (int i3 = 0; i3 < length; i3++) {
            AbstractC3741ILl abstractC3741ILl = abstractC3741ILlArr[i3];
            int[] iArr2 = this.f16968lIliI;
            int i4 = iArr2 != null ? iArr2[i3] : i3;
            this.f16965Ill.I1I(abstractC3741ILl, i3);
            if (abstractC3741ILl.lI11lLL(true)) {
                if (z2 || ((i = abstractC3741ILl.f18423lilIL) != 21 && i != 25)) {
                    int[] iArr3 = this.f16967iI1II;
                    int i5 = i3 / 32;
                    iArr3[i5] = iArr3[i5] | (1 << (i3 % 32));
                }
                this.f16966i1i[i4] = unconditionalFlowInfo.mo12973li11();
            } else {
                this.f16966i1i[i4] = iIl1il.f31127ILil;
            }
        }
        if (!this.f16969I1IlL) {
            System.arraycopy(this.f16967iI1II, 0, this.f31141LIL, 0, i2);
        }
        this.f31143l11IL = iIl1il.f31127ILil;
        this.f16970Lii = i11ll2;
    }
}
