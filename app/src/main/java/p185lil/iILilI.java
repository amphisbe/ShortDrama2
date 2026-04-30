package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.ILI1Ll;
import Il1iLLi.IillIi;
import Il1iLLi.LL;
import Il1iLLi.LiL1;
import Il1iLLi.LlLLL;
import Il1iLLi.iI1LI;
import Il1iLLi.iILiiLl;
import LlIII.l;
import androidx.fragment.app.FragmentTransaction;
import java.util.HashMap;
import kotlin.text.Typography;
import lLL.i11LL;
import lLL.iIl1il;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Ll1;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p046LIIi.ILil;
import p18811.IL;
import p18811.iILLL1;
import p18811.lIiI;

/* JADX INFO: renamed from: l丨丨il.iI丨Li丨lI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iILilI extends ILL implements InterfaceC1111 {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public ILL f17902I1l;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public I1L11L f17904Ill;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public ILL[] f32063LIL;

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public boolean f32064LLl;

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public boolean f32065Ll;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public Lil f32066Ll11LL11;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public I1L11L f17905i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public char[] f17906iI1II;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public long f32067l11IL;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public TypeReference[] f32068l1LIiIl;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public l f17907lilIL;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public Lil[] f17908lIliI;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public Lil f17909I1IlL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public HashMap f17910ILlLl;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public IiL f17911II;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public Lil f17912Lii;

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public ExpressionContext f17903ILi = ExpressionContext.VANILLA_CONTEXT;

    /* JADX INFO: renamed from: 丨i1iIiI, reason: contains not printable characters */
    public Lil[] f17913i1iIiI = I1I.f32409liliiL1;

    /* JADX INFO: renamed from: lili, reason: collision with root package name */
    public boolean f32069lili = false;

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo695L111(int i) {
    }

    @Override // p185lil.InterfaceC1111
    public IiL I11li1(iI1LI ii1li) {
        l lVar = this.f17907lilIL;
        if (lVar == null) {
            return null;
        }
        return (IiL) lVar.ILil(ii1li);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: IL11L丨 */
    public boolean mo14027IL11L(Lil lil, AbstractC1188ili abstractC1188ili) {
        I1L11L i1l11l;
        Lil lilM14942lIlii;
        if (this.f32069lili || (i1l11l = this.f17905i1i) == null || !i1l11l.Lil() || lil == null || abstractC1188ili == null) {
            return false;
        }
        Lil lil2 = this.f17909I1IlL;
        try {
            HashMap map = this.f17910ILlLl;
            I1L11L i1l11lM14887IL11L = map != null ? (I1L11L) map.get(lil) : null;
            if (i1l11lM14887IL11L == null) {
                this.f17909I1IlL = lil;
                i1l11lM14887IL11L = mo14037IL1iLI() ? Ll1.m14887IL11L(this.f17905i1i.li(), this.f17913i1iIiI, abstractC1188ili, this) : this.f17905i1i;
                ILil(lil, i1l11lM14887IL11L);
            }
            if (i1l11lM14887IL11L != null && i1l11lM14887IL11L.Lil() && (lilM14942lIlii = i1l11lM14887IL11L.f361II) != null && lilM14942lIlii.Lil()) {
                if ((this.f18149lILiL & 65536) != 0 && this.f17908lIliI == null) {
                    lilM14942lIlii = abstractC1188ili.llliI().m14942lIlii(lilM14942lIlii.mo569I1L11L(), true);
                }
                boolean zLL = lilM14942lIlii.mo773LLlI1(abstractC1188ili, this.f32219ilIlIiI, this.f32218ILiL).LL(lil, abstractC1188ili);
                this.f17909I1IlL = lil2;
                return zLL;
            }
            return false;
        } finally {
            this.f17909I1IlL = lil2;
        }
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public boolean IL1Iii() {
        ILL ill = this.f17902I1l;
        return ill != null && ill.mo14045LllI11();
    }

    @Override // p185lil.InterfaceC1111
    public void ILil(Lil lil, I1L11L i1l11l) {
        if (this.f17910ILlLl == null) {
            this.f17910ILlLl = new HashMap();
        }
        this.f17910ILlLl.put(lil, i1l11l);
    }

    @Override // p185lil.InterfaceC1111
    /* JADX INFO: renamed from: IL丨丨l */
    public void mo14028ILl(Ll1 ll1, IiL iiL) {
        if (this.f17907lilIL == null) {
            this.f17907lilIL = new l();
        }
        this.f17907lilIL.Ilil(ll1, iiL);
    }

    public void IliI(C1187il c1187il, iIl1il iil1il) {
        if ((iil1il.f31128IL1Iii & 1) != 0) {
            return;
        }
        I1L11L i1l11lMo503iILiiLl = this.f17905i1i.mo503iILiiLl();
        if (this.f17905i1i.I1IILIIL()) {
            if ((!c1187il.m922lL().iIli(i1l11lMo503iILiiLl.f21552lili) || (this.f17902I1l instanceof l)) && Lil.lIlIl(c1187il.m922lL(), i1l11lMo503iILiiLl.f21552lili)) {
                this.f17904Ill = ((LL) i1l11lMo503iILiiLl.f21552lili).m643liIlil(i1l11lMo503iILiiLl, false);
                c1187il.mo559IlL1ll1().i1I(i1l11lMo503iILiiLl, this);
                return;
            }
            return;
        }
        if (this.f17902I1l instanceof l) {
            if (this.f17912Lii.LII()) {
                return;
            }
            this.f17904Ill = ((LL) ((l) this.f17902I1l).f17949iI1II).m643liIlil(i1l11lMo503iILiiLl, iIlLiL());
            c1187il.mo559IlL1ll1().i1I(i1l11lMo503iILiiLl, this);
            return;
        }
        if (!this.f17905i1i.ill1LI1l() || (this.f18149lILiL & 8160) == 0) {
            return;
        }
        LiL1 liL1Mo548I = i1l11lMo503iILiiLl.f21552lili.mo548I();
        LL llM922lL = c1187il.m922lL();
        if (liL1Mo548I != llM922lL.mo548I()) {
            this.f17904Ill = ((LL) llM922lL.l1ILIl((this.f18149lILiL & 8160) >> 5)).m643liIlil(i1l11lMo503iILiiLl, iIlLiL());
            c1187il.mo559IlL1ll1().i1I(i1l11lMo503iILiiLl, this);
        }
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public IiL Ilil(AbstractC1188ili abstractC1188ili) {
        return new IiL(abstractC1188ili, this.f32063LIL, this, this.f17911II);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: Il丨iLL1i */
    public void mo14030IliLL1i(Lil lil) {
        this.f17909I1IlL = lil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        C1187il c1187il2;
        C1187il c1187il3;
        i11LL i11ll2;
        boolean z;
        ILL[] illArr;
        iILilI iilili = this;
        i11LL i11ll3 = i11ll;
        boolean zM516i11LL = iilili.f17905i1i.m516i11LL();
        boolean z2 = !zM516i11LL;
        boolean z3 = (i11ll3.f31150I1LI11 & 4096) != 0;
        iIl1il iil1ilI1 = iilili.f17902I1l.mo14082l(c1187il, i11ll3, iil1il, z2).i1();
        IlILI(c1187il);
        IL ilM872IiL = c1187il.m872IiL();
        boolean z4 = ilM872IiL.f32981ill1LI1l;
        if (z4) {
            if (zM516i11LL) {
                ILL[] illArr2 = iilili.f32063LIL;
                if (illArr2 != null && illArr2.length > 0 && org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1.lI11lLL(illArr2[0].f32223LlIILI)) {
                    int i = 0;
                    while (true) {
                        TypeConstants.IL1Iii[] iL1IiiArr = TypeConstants.f18466LI1l;
                        if (i >= iL1IiiArr.length) {
                            break;
                        }
                        TypeConstants.IL1Iii iL1Iii = iL1IiiArr[i];
                        if (ILil.I11li1(iL1Iii.f32579ILil, iilili.f17906iI1II) && ILil.m1975l(iL1Iii.f32578IL1Iii, iilili.f17905i1i.f21552lili.f32435l1)) {
                            int iMin = Math.min(iL1Iii.f32577I1I, iilili.f32063LIL.length);
                            for (int i2 = 0; i2 < iMin; i2++) {
                                iilili.l11(c1187il, i11ll3, iil1ilI1, iilili.f32063LIL[i2]);
                            }
                        } else {
                            i++;
                        }
                    }
                }
            } else if (ILil.I11li1(TypeConstants.f32502L11LlL, iilili.f17906iI1II)) {
                iilili.l11(c1187il, i11ll3, iil1ilI1, iilili.f17902I1l);
            }
        }
        if (ilM872IiL.m15578iILLL1(lIiI.f191701) && iilili.f17905i1i.Lil() && (illArr = iilili.f32063LIL) != null) {
            if (illArr.length == 1 && !iilili.f17905i1i.m516i11LL()) {
                I11IIi i11IIiILil = I11IIi.ILil(iilili.f17913i1iIiI[0], c1187il, iilili.f17906iI1II, iilili.f17912Lii, iilili.f17905i1i.f21547LLl);
                if (i11IIiILil != null && i11IIiILil.m14021IL(c1187il)) {
                    c1187il.mo559IlL1ll1().m16178L11iL(iilili.f32063LIL[0], iilili.f17905i1i, iilili.f17913i1iIiI[0], i11IIiILil.f17810IL, i11IIiILil.f31958IL1Iii);
                }
            } else if (iilili.f32063LIL.length == 2 && iilili.f17905i1i.m516i11LL()) {
                Lil[] lilArr = iilili.f17913i1iIiI;
                c1187il2 = c1187il;
                I11IIi i11IIiI1I = I11IIi.I1I(lilArr[1], c1187il2, iilili.f17906iI1II, lilArr[0], iilili.f17905i1i.f21547LLl, iilili.f17912Lii);
                if (i11IIiI1I != null && i11IIiI1I.m14021IL(c1187il2)) {
                    c1187il2.mo559IlL1ll1().m16178L11iL(iilili.f32063LIL[1], iilili.f17905i1i, iilili.f17913i1iIiI[1], i11IIiI1I.f17810IL, i11IIiI1I.f31958IL1Iii);
                }
            }
            c1187il2 = c1187il;
        } else {
            c1187il2 = c1187il;
        }
        if (!zM516i11LL) {
            iilili.f17902I1l.LIlLi(c1187il2, i11ll3, iil1ilI1, (iilili.f18149lILiL & 1048576) != 0 ? 3 : 2);
        }
        ILL[] illArr3 = iilili.f32063LIL;
        if (illArr3 != null) {
            int length = illArr3.length;
            iIl1il iil1ilM14151iiLL = iil1ilI1;
            int i3 = 0;
            while (i3 < length) {
                C1187il c1187il4 = c1187il2;
                i11LL i11ll4 = i11ll3;
                ILL ill = iilili.f32063LIL[i3];
                ill.lI1I1(c1187il4, i11ll4, iil1ilM14151iiLL);
                int iM14149LilI = iilili.m14149LilI(i3);
                if (iM14149LilI == 1) {
                    z = z3;
                    iilili = this;
                    c1187il4 = c1187il;
                    i11ll4 = i11ll;
                    iil1ilM14151iiLL = iilili.m14151iiLL(c1187il4, ill, i11ll4, iil1ilM14151iiLL, z, true);
                } else if (iM14149LilI != 2) {
                    if (iM14149LilI == 3) {
                        iilili = this;
                        c1187il4 = c1187il;
                        i11ll4 = i11ll;
                        iil1ilM14151iiLL = iilili.m14150iL11ll(c1187il4, ill, i11ll4, iil1ilM14151iiLL, true);
                    } else if (iM14149LilI != 4) {
                        iil1ilM14151iiLL = ill.mo14023I(c1187il4, i11ll4, iil1ilM14151iiLL).i1();
                    } else {
                        iil1ilM14151iiLL = iilili.m14150iL11ll(c1187il4, ill, i11ll4, iil1ilM14151iiLL, false);
                        iilili = this;
                        c1187il4 = c1187il;
                        i11ll4 = i11ll;
                    }
                    z = z3;
                } else {
                    iilili = this;
                    c1187il4 = c1187il;
                    i11ll4 = i11ll;
                    z = z3;
                    iil1ilM14151iiLL = iilili.m14151iiLL(c1187il4, ill, i11ll4, iil1ilM14151iiLL, z, false);
                }
                if (z4) {
                    iil1ilM14151iiLL = org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1.m14584iIIi1(c1187il4, ill, iil1ilM14151iiLL, i11ll4, false);
                }
                i3++;
                c1187il2 = c1187il4;
                i11ll3 = i11ll4;
                z3 = z;
            }
            iIl1il iil1il2 = iil1ilM14151iiLL;
            c1187il3 = c1187il2;
            i11LL i11ll5 = i11ll3;
            iilili.m14549LlLiLL(c1187il3, i11ll5, iil1il2, iilili.f17905i1i, iilili.f32063LIL);
            i11ll2 = i11ll5;
            iil1ilI1 = iil1il2;
        } else {
            c1187il3 = c1187il2;
            i11ll2 = i11ll3;
        }
        AbstractC3741ILl[] abstractC3741ILlArrIIi1 = iilili.f17905i1i.f362i1iIiI;
        if (abstractC3741ILlArrIIi1 != I1I.f32401LIIiL) {
            if ((iilili.f18149lILiL & 65536) != 0 && iilili.f17908lIliI == null) {
                abstractC3741ILlArrIIi1 = c1187il3.llliI().iIi1(iilili.f17905i1i.f362i1iIiI, true, true);
            }
            i11ll2.m13006IL(abstractC3741ILlArrIIi1, iilili, iil1ilI1.mo12961L11I(), c1187il3);
        }
        iilili.IliI(c1187il3, iil1ilI1);
        i11ll2.m13011LlLLL();
        i11ll2.m13007IiL();
        return iil1ilI1;
    }

    @Override // p185lil.InterfaceC1111
    /* JADX INFO: renamed from: I丨L */
    public void mo14031IL() {
        l lVar = this.f17907lilIL;
        if (lVar == null) {
            return;
        }
        for (Object obj : lVar.f2072) {
            if (obj != null) {
                ((IiL) obj).m14835lIlii();
            }
        }
        this.f17907lilIL = null;
        this.f17911II = null;
        this.f17910ILlLl = null;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: I丨iL */
    public void mo694IiL(AbstractC3741ILl abstractC3741ILl) {
        if (abstractC3741ILl == null) {
            return;
        }
        this.f17912Lii = abstractC3741ILl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public int LIiiILi(iIl1il iil1il, i11LL i11ll) {
        if ((this.f32222LIIiL & 512) != 0) {
            return 4;
        }
        if (!this.f17905i1i.Lil()) {
            return 1;
        }
        I1L11L i1l11l = this.f17905i1i;
        long j = i1l11l.f358ilILI;
        if ((j & 108086391056891904L) == 0) {
            j = i1l11l.f361II.f18424ILlLl & 108086391056891904L;
        }
        if (j == 0 && i1l11l.f361II.mo148611()) {
            return 48;
        }
        return iIl1il.m12947ILLIi(j);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        if (!this.f17902I1l.mo14198LIll()) {
            this.f17902I1l.mo14032LLil(0, stringBuffer).append(FilenameUtils.EXTENSION_SEPARATOR);
        }
        if (this.f32068l1LIiIl != null) {
            stringBuffer.append(Typography.less);
            int length = this.f32068l1LIiIl.length - 1;
            for (int i2 = 0; i2 < length; i2++) {
                this.f32068l1LIiIl[i2].LLL(0, stringBuffer);
                stringBuffer.append(", ");
            }
            this.f32068l1LIiIl[length].LLL(0, stringBuffer);
            stringBuffer.append(Typography.greater);
        }
        stringBuffer.append(this.f17906iI1II);
        stringBuffer.append('(');
        if (this.f32063LIL != null) {
            for (int i3 = 0; i3 < this.f32063LIL.length; i3++) {
                if (i3 > 0) {
                    stringBuffer.append(", ");
                }
                this.f32063LIL[i3].mo14032LLil(0, stringBuffer);
            }
        }
        stringBuffer.append(')');
        return stringBuffer;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111, Il1iLLi.InterfaceC1178LlIl
    public Lil Lil() {
        return this.f17909I1IlL;
    }

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public final int m14149LilI(int i) {
        Lil[] lilArr = this.f17905i1i.mo503iILiiLl().f21547LLl;
        if (i >= lilArr.length) {
            return 0;
        }
        Lil lil = lilArr[i];
        AbstractC3741ILl abstractC3741ILl = this.f17905i1i.f21552lili;
        if (abstractC3741ILl == null || lil == null) {
            return 0;
        }
        switch (abstractC3741ILl.f18423lilIL) {
            case 68:
                int i2 = lil.f18423lilIL;
                if (i2 == 5) {
                    return 1;
                }
                return (i2 == 1 && ILil.I11li1(TypeConstants.f18527lilI1, this.f17906iI1II)) ? 4 : 0;
            case 69:
            case 70:
                int i3 = lil.f18423lilIL;
                if (i3 == 5) {
                    if (ILil.I11li1(TypeConstants.f32546iIli, this.f17906iI1II)) {
                        return 1;
                    }
                    return ILil.I11li1(TypeConstants.f18511iLiiI, this.f17906iI1II) ? 2 : 0;
                }
                if (i3 != 1) {
                    return 0;
                }
                if (ILil.I11li1(TypeConstants.f18457I1ii, this.f17906iI1II)) {
                    return 4;
                }
                return ILil.I11li1(TypeConstants.f18555ii111i, this.f17906iI1II) ? 3 : 0;
            case 71:
                int i4 = lil.f18423lilIL;
                return i4 == 5 ? ILil.I11li1(TypeConstants.f32486IL, this.f17906iI1II) ? 1 : 0 : (i4 == 1 && ILil.I11li1(TypeConstants.f18547LillIL, this.f17906iI1II)) ? 4 : 0;
            case 72:
                return lil.f18423lilIL == 5 ? ILil.I11li1(TypeConstants.f32486IL, this.f17906iI1II) ? 1 : 0 : (lil.mo14863IL1iLI() && ILil.I11li1(TypeConstants.f18547LillIL, this.f17906iI1II)) ? 4 : 0;
            case 73:
                return lil.f18423lilIL == 5 ? (ILil.I11li1(TypeConstants.f32575llIl, this.f17906iI1II) || ILil.I11li1(TypeConstants.f18525li, this.f17906iI1II)) ? 1 : 0 : (lil.mo14863IL1iLI() && ILil.I11li1(TypeConstants.f32550iiLl, this.f17906iI1II)) ? 4 : 0;
            case 74:
                return (lil.mo14863IL1iLI() && ILil.I11li1(TypeConstants.f18478LiI1, this.f17906iI1II)) ? 4 : 0;
            default:
                return 0;
        }
    }

    @Override // p185lil.InterfaceC1111
    public ILL[] LlLI1() {
        return this.f32063LIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii, Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: Ll丨1 */
    public boolean mo696Ll1() {
        return this.f17902I1l.mo696Ll1();
    }

    public boolean iIlLiL() {
        return this.f17902I1l.mo14191();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: i丨1lL1l */
    public boolean mo14036i1lL1l() {
        return (this.f18149lILiL & 534773760) == 0;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: lI丨II */
    public int mo698lIII() {
        return (int) (this.f32067l11IL >>> 32);
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: lI丨lii */
    public Lil[] mo699lIlii() {
        return this.f17908lIliI;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public int llliI() {
        return (int) this.f32067l11IL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111, Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: ll丨L1ii */
    public ExpressionContext mo700llL1ii() {
        return this.f17903ILi;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IL1i丨LI */
    public boolean mo14037IL1iLI() {
        return mo14042li1Ii1i(this.f17905i1i);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IillIi */
    public void mo14083IillIi(AbstractC1188ili abstractC1188ili, Lil lil, Lil lil2) {
        if (lil == null || lil2 == null) {
            return;
        }
        I1L11L i1l11l = this.f17905i1i;
        if (i1l11l != null && i1l11l.Lil()) {
            Lil lil3 = this.f17905i1i.mo503iILiiLl().f361II;
            if (IL1Iii.LIlIlIL(this.f17912Lii, this.f17905i1i) && lil.f18423lilIL != 1 && abstractC1188ili.m872IiL().f19110L11I >= 3211264) {
                this.f32066Ll11LL11 = lil;
            } else if (lil3.IL1().mo14863IL1iLI()) {
                this.f32066Ll11LL11 = lil3.i1((lil2.ill1LI1l() || !lil.ill1LI1l()) ? lil : lil2);
            }
            Lil lil4 = this.f32066Ll11LL11;
            if (lil4 instanceof AbstractC3741ILl) {
                AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) lil4;
                if (!abstractC3741ILl.mo627L111(abstractC1188ili)) {
                    abstractC1188ili.mo559IlL1ll1().m16150II(this, new IillIi(ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, abstractC3741ILl.mo520lL()), abstractC3741ILl, 2));
                }
            }
        }
        super.mo14083IillIi(abstractC1188ili, lil, lil2);
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0233  */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14022IlL1ll1(Il1iLLi.C1187il r18) {
        /*
            Method dump skipped, instruction units count: 1197
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.iILilI.mo14022IlL1ll1(Il1iLLi.丨il):org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨L */
    public void mo14038L(ExpressionContext expressionContext) {
        this.f17903ILi = expressionContext;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨i */
    public boolean mo14039i(Lil lil, AbstractC1188ili abstractC1188ili) {
        I1L11L i1l11l;
        Lil lil2;
        if (this.f32069lili || (i1l11l = this.f17905i1i) == null || !i1l11l.Lil() || lil == null || abstractC1188ili == null) {
            return false;
        }
        if (mo14037IL1iLI() && !lil.m14867ili()) {
            return false;
        }
        Lil lil3 = this.f17909I1IlL;
        try {
            HashMap map = this.f17910ILlLl;
            I1L11L i1l11lM14887IL11L = map != null ? (I1L11L) map.get(lil) : null;
            if (i1l11lM14887IL11L == null) {
                this.f17909I1IlL = lil;
                i1l11lM14887IL11L = mo14037IL1iLI() ? Ll1.m14887IL11L(this.f17905i1i.li(), this.f17913i1iIiI, abstractC1188ili, this) : this.f17905i1i;
                ILil(lil, i1l11lM14887IL11L);
            }
            if (i1l11lM14887IL11L != null && i1l11lM14887IL11L.Lil() && (lil2 = i1l11lM14887IL11L.f361II) != null && lil2.Lil()) {
                boolean zLL = super.LL(i1l11lM14887IL11L.f361II.mo773LLlI1(abstractC1188ili, this.f32219ilIlIiI, this.f32218ILiL), lil, this, abstractC1188ili);
                this.f17909I1IlL = lil3;
                return zLL;
            }
            return false;
        } finally {
            this.f17909I1IlL = lil3;
        }
    }

    @Override // p185lil.InterfaceC1111
    /* JADX INFO: renamed from: 丨il */
    public I1L11L mo14041il() {
        return this.f17905i1i;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: 丨lL */
    public void mo701lL(int i) {
        int i2 = this.f18149lILiL & (-8161);
        this.f18149lILiL = i2;
        if (i > 0) {
            this.f18149lILiL = ((i & 255) << 5) | i2;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨li1Ii1i */
    public boolean mo14042li1Ii1i(I1L11L i1l11l) {
        ExpressionContext expressionContext = this.f17903ILi;
        if (expressionContext != ExpressionContext.ASSIGNMENT_CONTEXT && expressionContext != ExpressionContext.INVOCATION_CONTEXT) {
            return false;
        }
        TypeReference[] typeReferenceArr = this.f32068l1LIiIl;
        if (typeReferenceArr != null && typeReferenceArr.length > 0) {
            return false;
        }
        if (this.f32221I1LI11 != iILLL1.f32995IL1Iii) {
            throw new UnsupportedOperationException("Unresolved MessageSend can't be queried if it is a polyexpression");
        }
        if (i1l11l != null) {
            if ((i1l11l instanceof Ll1) && ((Ll1) i1l11l).f18437lll) {
                return true;
            }
            if (i1l11l.f361II != null) {
                I1L11L i1l11lMo503iILiiLl = i1l11l.mo503iILiiLl();
                return i1l11lMo503iILiiLl.f361II.Ll1(i1l11lMo503iILiiLl.m519ili(), -1);
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii, Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public boolean mo702LLlI1() {
        return this.f17902I1l.mo14198LIll();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨丨l丨1L */
    public Lil mo14087l1L(AbstractC1188ili abstractC1188ili) {
        Lil lil = this.f32223LlIILI;
        Lil lil2 = this.f32066Ll11LL11;
        if (lil2 != null) {
            lil = lil2;
        }
        int i = this.f32222LIIiL;
        switch ((i & 255) >> 4) {
            case 2:
                lil = Lil.f32455Il1;
                break;
            case 3:
                lil = Lil.f18422i1iIiI;
                break;
            case 4:
                lil = Lil.f32461lili;
                break;
            case 5:
                lil = Lil.f18420IlL;
                break;
            case 7:
                lil = Lil.f32459iLl;
                break;
            case 8:
                lil = Lil.f32460iii;
                break;
            case 9:
                lil = Lil.f18421ilILI;
                break;
            case 10:
                lil = Lil.f32457Ll;
                break;
        }
        return (i & 512) != 0 ? abstractC1188ili.llliI().m14940lIiI(lil) : lil;
    }

    public final void IlILI(C1187il c1187il) {
        char[] cArr;
        long j = c1187il.m872IiL().f19110L11I;
        if (j >= 3735552 && mo702LLlI1() && (cArr = this.f17906iI1II) != null && "yield".equals(new String(cArr))) {
            if (j == 3735552 && c1187il.m872IiL().f19114iI1LI) {
                c1187il.mo559IlL1ll1().m16016iL111(this);
            } else {
                c1187il.mo559IlL1ll1().m15950LLI(this);
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LIIl丨丨L, reason: contains not printable characters */
    public boolean mo14148LIIlL(Lil lil, Lil lil2, AbstractC1188ili abstractC1188ili) {
        if (super.mo14148LIIlL(lil, lil2, abstractC1188ili)) {
            return true;
        }
        if (mo14037IL1iLI() && !lil.ill1LI1l() && lil2.ill1LI1l()) {
            return true;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public boolean LIlLi(C1187il c1187il, i11LL i11ll, iIl1il iil1il, int i) {
        int iLIiiILi = LIiiILi(iil1il, i11ll);
        if ((iLIiiILi & 16) != 0) {
            if (this.f17905i1i.f361II.mo14863IL1iLI() && iLIiiILi == 48 && c1187il.llliI().f18600i1i.f32972LiL1) {
                c1187il.mo559IlL1ll1().ll(this.f17905i1i, this);
                return true;
            }
            c1187il.mo559IlL1ll1().m15988Li1(this.f17905i1i, this);
            return true;
        }
        if ((this.f32223LlIILI.f18424ILlLl & 72057594037927936L) != 0) {
            NullAnnotationMatching nullAnnotationMatchingLlLI1 = NullAnnotationMatching.LlLI1(this);
            if (nullAnnotationMatchingLlLI1.I11L()) {
                nullAnnotationMatchingLlLI1.mo14631lIlii(c1187il);
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.m1470lilI(this, c1187il)) {
            this.f17902I1l.iI(iL1Iii, c1187il);
            TypeReference[] typeReferenceArr = this.f32068l1LIiIl;
            if (typeReferenceArr != null) {
                int length = typeReferenceArr.length;
                for (int i = 0; i < length; i++) {
                    this.f32068l1LIiIl[i].iI(iL1Iii, c1187il);
                }
            }
            ILL[] illArr = this.f32063LIL;
            if (illArr != null) {
                int length2 = illArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    this.f32063LIL[i2].iI(iL1Iii, c1187il);
                }
            }
        }
        iL1Iii.lL(this, c1187il);
    }

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public final iIl1il m14150iL11ll(C1187il c1187il, ILL ill, i11LL i11ll, iIl1il iil1il, boolean z) {
        int i;
        boolean z2;
        lI1I1 li1i1;
        LlLLL llLLLMo14043IlLLl;
        int iLIiiILi = ill.LIiiILi(iil1il, i11ll);
        if (z) {
            i = 4;
        } else {
            i = 2;
        }
        if (iLIiiILi == i) {
            z2 = true;
        } else {
            z2 = false;
        }
        UnconditionalFlowInfo unconditionalFlowInfoI1 = ill.mo14023I(c1187il, i11ll, iil1il).i1();
        IIiI iIiIIL1 = ill.IL1();
        if (iIiIIL1 != null) {
            if (z) {
                unconditionalFlowInfoI1.mo12979LLlI1(iIiIIL1);
            } else {
                unconditionalFlowInfoI1.mo12957L111(iIiIIL1);
            }
        } else if (!z && (ill instanceof lI1I1) && c1187il.m872IiL().f32968LI11 && (llLLLMo14043IlLLl = (li1i1 = (lI1I1) ill).mo14043IlLLl()) != null && (llLLLMo14043IlLLl.f473ILlLl.f18424ILlLl & 2) == 0) {
            i11ll.llI(li1i1, 3);
        }
        if (z2) {
            unconditionalFlowInfoI1.mo12952I1L11L(2);
        }
        return unconditionalFlowInfoI1;
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public final iIl1il m14151iiLL(C1187il c1187il, ILL ill, i11LL i11ll, iIl1il iil1il, boolean z, boolean z2) {
        boolean z3;
        UnconditionalFlowInfo unconditionalFlowInfoI1;
        iIl1il iil1ilMo12967lIiI;
        iILLL1 iilll1LIlIl = ill.lIlIl();
        iILLL1 iilll1 = iILLL1.f32995IL1Iii;
        boolean z4 = false;
        if (iilll1LIlIl != iilll1 && iilll1LIlIl.IL1Iii()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (iilll1LIlIl != iilll1 && !iilll1LIlIl.IL1Iii()) {
            z4 = true;
        }
        int i = i11ll.f31150I1LI11;
        i11ll.f31150I1LI11 = i | 4096;
        if (!z2) {
            i11ll.f31150I1LI11 = i | FragmentTransaction.TRANSIT_FRAGMENT_MATCH_ACTIVITY_OPEN;
        }
        iIl1il iil1ilMo14023I = ill.mo14023I(c1187il, i11ll, iil1il.mo12961L11I());
        i11ll.m13010L11I(2);
        i11ll.f31150I1LI11 = i;
        if (z2) {
            unconditionalFlowInfoI1 = iil1ilMo14023I.mo12967lIiI().i1();
            iil1ilMo12967lIiI = iil1ilMo14023I.mo12959Ll1();
        } else {
            unconditionalFlowInfoI1 = iil1ilMo14023I.mo12959Ll1().i1();
            iil1ilMo12967lIiI = iil1ilMo14023I.mo12967lIiI();
            boolean z5 = z3;
            z3 = z4;
            z4 = z5;
        }
        if (z3) {
            iil1ilMo12967lIiI.mo12952I1L11L(1);
        }
        if (!z4) {
            return iil1il.mo12981(iil1ilMo12967lIiI.mo12956L11()).IL1Iii(unconditionalFlowInfoI1.m14707I());
        }
        return iil1il;
    }

    public final void l11(C1187il c1187il, i11LL i11ll, iIl1il iil1il, ILL ill) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1 ll1M14585llI11I = org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1.m14585llI11I(ill, iil1il, i11ll);
        if (ll1M14585llI11I != null) {
            if (ll1M14585llI11I.f18207lIliI == c1187il.m924llI11I()) {
                ll1M14585llI11I.Ll1(iil1il, i11ll);
            } else {
                ll1M14585llI11I.LIiiILi();
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, p178lLIL.IiL iiL, boolean z) {
        Lil lilMo14087l1L;
        mo14031IL();
        int i = iiL.f31764I11L;
        I1L11L i1l11lMo503iILiiLl = this.f17905i1i;
        if (!(i1l11lMo503iILiiLl instanceof Il1iLLi.l)) {
            i1l11lMo503iILiiLl = i1l11lMo503iILiiLl.mo503iILiiLl();
        }
        boolean zM516i11LL = i1l11lMo503iILiiLl.m516i11LL();
        boolean z2 = true;
        if (zM516i11LL) {
            this.f17902I1l.mo14025ILI(c1187il, iiL, false);
        } else if ((this.f18149lILiL & 8160) != 0 && this.f17902I1l.mo14198LIll()) {
            AbstractC3741ILl abstractC3741ILlL1ILIl = c1187il.m922lL().l1ILIl((this.f18149lILiL & 8160) >> 5);
            iiL.LIiiILi(c1187il.Ili(abstractC3741ILlL1ILIl, true, false), this, abstractC3741ILlL1ILIl, c1187il);
        } else {
            this.f17902I1l.mo14025ILI(c1187il, iiL, true);
            if ((this.f18149lILiL & 262144) != 0) {
                iiL.m13882LLlI1(this.f17912Lii);
            }
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
        m14550iIl1il(this.f17905i1i, this.f32063LIL, c1187il, iiL);
        int i2 = iiL.f31764I11L;
        I1L11L i1l11l = this.f17904Ill;
        if (i1l11l == null) {
            Lil lilIliI = p178lLIL.IiL.IliI(c1187il, i1l11lMo503iILiiLl, this.f17912Lii, this.f17902I1l.mo14198LIll());
            if (zM516i11LL) {
                iiL.iIli((byte) -72, i1l11lMo503iILiiLl, lilIliI, this.f32068l1LIiIl);
            } else if (!this.f17902I1l.mo14191() && (c1187il.m922lL().iIli(this.f17905i1i.f21552lili) || !i1l11lMo503iILiiLl.I1IILIIL())) {
                if (lilIliI.LII()) {
                    iiL.iIli((byte) -71, i1l11lMo503iILiiLl, lilIliI, this.f32068l1LIiIl);
                } else {
                    iiL.iIli((byte) -74, i1l11lMo503iILiiLl, lilIliI, this.f32068l1LIiIl);
                }
            } else {
                iiL.iIli((byte) -73, i1l11lMo503iILiiLl, lilIliI, this.f32068l1LIiIl);
            }
        } else {
            iiL.iIli((byte) -72, i1l11l, null, this.f32068l1LIiIl);
        }
        Lil lil = this.f32066Ll11LL11;
        if (lil != null) {
            iiL.m13882LLlI1(lil);
        }
        if (z) {
            iiL.m13702I11IIi(this.f32222LIIiL);
        } else {
            int i3 = this.f32222LIIiL;
            if ((i3 & 1024) == 0) {
                z2 = false;
            }
            if (z2) {
                iiL.m13702I11IIi(i3);
            }
            if (z2) {
                lilMo14087l1L = mo14087l1L(c1187il);
            } else {
                lilMo14087l1L = i1l11lMo503iILiiLl.f361II;
            }
            int i4 = lilMo14087l1L.f18423lilIL;
            if (i4 != 6) {
                if (i4 != 7 && i4 != 8) {
                    iiL.m13862l();
                } else {
                    iiL.m13828I();
                }
            }
        }
        iiL.m13849LlI1(i2, (int) (this.f32067l11IL >>> 32));
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public Lil m14152iIli1(C1187il c1187il) {
        I1L11L i1l11lM917i11LL;
        p18811.Lil lil = c1187il.m924llI11I().f370lL;
        if (lil instanceof iIlLiL) {
            this.f17911II = ((iIlLiL) lil).f18269l;
        }
        Lil lil2 = this.f17909I1IlL;
        if (lil2 != null && (this.f17905i1i instanceof iILiiLl)) {
            this.f17905i1i = (I1L11L) this.f17910ILlLl.get(lil2);
        }
        if (this.f17905i1i == null) {
            if (this.f17902I1l.mo14198LIll()) {
                i1l11lM917i11LL = c1187il.m909li11(this.f17906iI1II, this.f17913i1iIiI, this);
            } else {
                i1l11lM917i11LL = c1187il.m917i11LL(this.f17912Lii, this.f17906iI1II, this.f17913i1iIiI, this);
            }
            this.f17905i1i = i1l11lM917i11LL;
            if (i1l11lM917i11LL instanceof iILiiLl) {
                this.f17910ILlLl = new HashMap();
                return new ILI1Ll(this);
            }
        }
        I1L11L i1l11lM14513LIl = org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14513LIl(this, this.f17905i1i, this.f17913i1iIiI, c1187il);
        this.f17905i1i = i1l11lM14513LIl;
        return i1l11lM14513LIl.f361II;
    }
}
