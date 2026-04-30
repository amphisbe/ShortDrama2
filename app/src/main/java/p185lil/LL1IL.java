package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.ILLIi;
import Il1iLLi.L11;
import Il1iLLi.LL;
import Il1iLLi.iI1LI;
import kotlin.text.Typography;
import lLL.i11LL;
import lLL.iIl1il;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LL1IL extends L111 implements InterfaceC1111 {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public ILL[] f32040I1LI11;

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public TypeReference[] f17884I1l;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public I1L11L f32041LIIiL;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public int f32042LIL;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public I1L11L f32043LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public int f32044ii1IlLLL;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public Lil[] f17885iI1II;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public ILL f32045liliiL1;

    @Override // p185lil.InterfaceC1111
    public IiL I11li1(iI1LI ii1li) {
        return null;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public boolean IL1Iii() {
        return true;
    }

    @Override // p185lil.InterfaceC1111
    public void ILil(Lil lil, I1L11L i1l11l) {
    }

    @Override // p185lil.InterfaceC1111
    /* JADX INFO: renamed from: IL丨丨l */
    public void mo14028ILl(Ll1 ll1, IiL iiL) {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) throws Throwable {
        C1187il c1187il2;
        Throwable th;
        LL1IL ll1il;
        i11LL i11ll2;
        try {
            ((ILLIi) c1187il).f21565llliI = true;
            ILL ill = this.f32045liliiL1;
            if (ill != null) {
                try {
                    iil1il = ill.mo14023I(c1187il, i11ll, iil1il).i1();
                } catch (Throwable th2) {
                    th = th2;
                    c1187il2 = c1187il;
                    ((ILLIi) c1187il2).f21565llliI = false;
                    throw th;
                }
            }
            if (this.f32040I1LI11 != null) {
                boolean z = c1187il.m872IiL().f32981ill1LI1l;
                int length = this.f32040I1LI11.length;
                iIl1il iil1il2 = iil1il;
                int i = 0;
                while (i < length) {
                    try {
                        c1187il2 = c1187il;
                        i11LL i11ll3 = i11ll;
                        iIl1il iil1ilI1 = this.f32040I1LI11[i].mo14023I(c1187il2, i11ll3, iil1il2).i1();
                        if (z) {
                            iil1ilI1 = org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1.m14584iIIi1(c1187il2, this.f32040I1LI11[i], iil1ilI1, i11ll3, false);
                        }
                        iil1il2 = iil1ilI1;
                        this.f32040I1LI11[i].lI1I1(c1187il2, i11ll3, iil1il2);
                        i++;
                        c1187il = c1187il2;
                        i11ll = i11ll3;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        ((ILLIi) c1187il2).f21565llliI = false;
                        throw th;
                    }
                }
                LL1IL ll1il2 = this;
                c1187il2 = c1187il;
                i11LL i11ll4 = i11ll;
                ll1il2.m14549LlLiLL(c1187il2, i11ll4, iil1il2, this.f32041LIIiL, this.f32040I1LI11);
                iil1il = iil1il2;
                ll1il = ll1il2;
                i11ll2 = i11ll4;
            } else {
                ll1il = this;
                c1187il2 = c1187il;
                i11ll2 = i11ll;
            }
            AbstractC3741ILl[] abstractC3741ILlArrIIi1 = ll1il.f32041LIIiL.f362i1iIiI;
            if (abstractC3741ILlArrIIi1 != I1I.f32401LIIiL) {
                if ((ll1il.f18149lILiL & 65536) != 0 && ll1il.f17885iI1II == null) {
                    abstractC3741ILlArrIIi1 = c1187il2.llliI().iIi1(ll1il.f32041LIIiL.f362i1iIiI, true, true);
                }
                i11ll2.m13006IL(abstractC3741ILlArrIIi1, ll1il.f32044ii1IlLLL == 1 ? (IL1Iii) c1187il2.m924llI11I().f370lL : ll1il, iil1il, c1187il2);
            }
            m141281iIl(c1187il2, iil1il);
            LII(c1187il2, iil1il);
            ((ILLIi) c1187il2).f21565llliI = false;
            return iil1il;
        } catch (Throwable th4) {
            th = th4;
            c1187il2 = c1187il;
        }
    }

    @Override // p185lil.InterfaceC1111
    /* JADX INFO: renamed from: I丨L */
    public void mo14031IL() {
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: I丨iL */
    public void mo694IiL(AbstractC3741ILl abstractC3741ILl) {
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo695L111(int i) {
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: lI丨II */
    public /* synthetic */ int mo698lIII() {
        return L11.ILil(this);
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public /* synthetic */ int llliI() {
        return L11.IL1Iii(this);
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: 丨lL */
    public void mo701lL(int i) {
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public IiL Ilil(AbstractC1188ili abstractC1188ili) {
        return new IiL(abstractC1188ili, this.f32040I1LI11, this, null);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, p178lLIL.IiL iiL) {
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        try {
            ((ILLIi) c1187il).f21565llliI = true;
            int i = iiL.f31764I11L;
            iiL.m13758L11I();
            I1L11L i1l11lMo503iILiiLl = this.f32041LIIiL.mo503iILiiLl();
            AbstractC3741ILl abstractC3741ILl = i1l11lMo503iILiiLl.f21552lili;
            if (abstractC3741ILl.mo569I1L11L().f18423lilIL == 41 || abstractC3741ILl.mo14778i1I1I1l()) {
                iiL.m13858il();
                iiL.I1II();
            }
            if (abstractC3741ILl.m14865IillIi()) {
                iiL.m13781ii1(c1187il, abstractC3741ILl, (this.f18149lILiL & 8192) != 0 ? null : this.f32045liliiL1, this);
            }
            m14550iIl1il(this.f32041LIIiL, this.f32040I1LI11, c1187il, iiL);
            if (abstractC3741ILl.m14865IillIi()) {
                iiL.m13782iiLL(c1187il, abstractC3741ILl, this);
            }
            I1L11L i1l11l = this.f32043LlIILI;
            if (i1l11l != null) {
                int length = i1l11l.f21547LLl.length - i1l11lMo503iILiiLl.f21547LLl.length;
                for (int i2 = 0; i2 < length; i2++) {
                    iiL.I1I();
                }
                iiL.iIli((byte) -73, this.f32043LlIILI, null, this.f17884I1l);
            } else {
                iiL.iIli((byte) -73, i1l11lMo503iILiiLl, null, this.f17884I1l);
            }
            iiL.m13849LlI1(i, this.f32219ilIlIiI);
            ((ILLIi) c1187il).f21565llliI = false;
        } catch (Throwable th) {
            ((ILLIi) c1187il).f21565llliI = false;
            throw th;
        }
    }

    public void LII(C1187il c1187il, iIl1il iil1il) {
        if ((iil1il.f31128IL1Iii & 1) == 0) {
            I1L11L i1l11lMo503iILiiLl = this.f32041LIIiL.mo503iILiiLl();
            if (!this.f32041LIIiL.I1IILIIL() || c1187il.m922lL().iIli(this.f32041LIIiL.f21552lili) || this.f32044ii1IlLLL == 3) {
                return;
            }
            AbstractC3741ILl abstractC3741ILl = i1l11lMo503iILiiLl.f21552lili;
            if ((abstractC3741ILl.f18424ILlLl & 16) != 0 && c1187il.m872IiL().f19115iILLL1 >= 3145728) {
                i1l11lMo503iILiiLl.f358ilILI |= 512;
            } else {
                this.f32043LlIILI = ((LL) abstractC3741ILl).m643liIlil(i1l11lMo503iILiiLl, iIlLiL());
                c1187il.mo559IlL1ll1().i1I(i1l11lMo503iILiiLl, this);
            }
        }
    }

    @Override // p185lil.InterfaceC1111
    public ILL[] LlLI1() {
        return this.f32040I1LI11;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public boolean iIlLiL() {
        return this.f32044ii1IlLLL != 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045 A[PHI: r3
  0x0045: PHI (r3v10 org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l) = 
  (r3v9 org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l)
  (r3v24 org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l)
  (r3v24 org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l)
  (r3v24 org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l)
 binds: [B:11:0x0028, B:13:0x0034, B:15:0x0038, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo14051iILiiLl(Il1iLLi.C1187il r18) {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.LL1IL.mo14051iILiiLl(Il1iLLi.丨il):void");
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: lI丨lii */
    public Lil[] mo699lIlii() {
        return this.f17885iI1II;
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public boolean m14127l() {
        return this.f32044ii1IlLLL == 1;
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public void m141281iIl(C1187il c1187il, iIl1il iil1il) {
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) this.f32041LIIiL.f21552lili.mo569I1L11L();
        if ((iil1il.f31128IL1Iii & 1) == 0 && abstractC3741ILl.m14865IillIi() && c1187il.m922lL().lI1I1()) {
            if (abstractC3741ILl.lI1I1()) {
                ((L11I) abstractC3741ILl).m14890IIiI(c1187il, this.f32045liliiL1 != null);
            } else {
                c1187il.l1ILIl(abstractC3741ILl, this.f32045liliiL1 != null);
            }
        }
    }

    @Override // p185lil.InterfaceC1111
    /* JADX INFO: renamed from: 丨il */
    public I1L11L mo14041il() {
        return this.f32041LIIiL;
    }

    public LL1IL(int i) {
        this.f32044ii1IlLLL = i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.il(this, c1187il)) {
            ILL ill = this.f32045liliiL1;
            if (ill != null) {
                ill.iI(iL1Iii, c1187il);
            }
            TypeReference[] typeReferenceArr = this.f17884I1l;
            if (typeReferenceArr != null) {
                int length = typeReferenceArr.length;
                for (int i = 0; i < length; i++) {
                    this.f17884I1l[i].iI(iL1Iii, c1187il);
                }
            }
            ILL[] illArr = this.f32040I1LI11;
            if (illArr != null) {
                int length2 = illArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    this.f32040I1LI11[i2].iI(iL1Iii, c1187il);
                }
            }
        }
        iL1Iii.llliI(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        IL1Iii.m14511I1L11L(i, stringBuffer);
        ILL ill = this.f32045liliiL1;
        if (ill != null) {
            ill.mo14032LLil(0, stringBuffer).append(FilenameUtils.EXTENSION_SEPARATOR);
        }
        if (this.f17884I1l != null) {
            stringBuffer.append(Typography.less);
            int length = this.f17884I1l.length - 1;
            for (int i2 = 0; i2 < length; i2++) {
                this.f17884I1l[i2].LLL(0, stringBuffer);
                stringBuffer.append(", ");
            }
            this.f17884I1l[length].LLL(0, stringBuffer);
            stringBuffer.append(Typography.greater);
        }
        if (this.f32044ii1IlLLL == 3) {
            stringBuffer.append("this(");
        } else {
            stringBuffer.append("super(");
        }
        if (this.f32040I1LI11 != null) {
            for (int i3 = 0; i3 < this.f32040I1LI11.length; i3++) {
                if (i3 > 0) {
                    stringBuffer.append(", ");
                }
                this.f32040I1LI11[i3].mo14032LLil(0, stringBuffer);
            }
        }
        stringBuffer.append(");");
        return stringBuffer;
    }
}
