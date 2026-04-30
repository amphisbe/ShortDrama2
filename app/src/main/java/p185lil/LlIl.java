package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.LIlLi;
import Il1iLLi.LL;
import Il1iLLi.iI1LI;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p046LIIi.ILil;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.LlIl丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LlIl extends I1I {

    /* JADX INFO: renamed from: Il1, reason: collision with root package name */
    public char[][] f32052Il1;

    /* JADX INFO: renamed from: lili, reason: collision with root package name */
    public int f32053lili;

    /* JADX INFO: renamed from: 丨i1iIiI, reason: contains not printable characters */
    public int f17888i1iIiI;

    public LlIl(int i, int i2) {
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
        this.f18149lILiL |= 32768;
    }

    @Override // p185lil.I1I, Il1iLLi.InterfaceC1178LlIl
    public boolean iIlLiL() {
        return (this.f18149lILiL & 16384) != 0;
    }

    public Lil l1L(AbstractC1188ili abstractC1188ili) {
        boolean zMo14863IL1iLI;
        int length;
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        TypeReference typeReference = this.f17814I1l;
        if (typeReference == null) {
            this.f32223LlIILI = abstractC1188ili.m922lL();
        } else if (abstractC1188ili.f21687IL1Iii == 3) {
            this.f32223LlIILI = typeReference.Lli((IL) abstractC1188ili);
        } else {
            this.f32223LlIILI = typeReference.m14638LI1l((C1187il) abstractC1188ili, true);
        }
        this.f31962LLl = I1I.f32409liliiL1;
        ILL[] illArr = this.f17818iI1II;
        int i = 0;
        if (illArr != null) {
            this.f31963Ll = false;
            int length2 = illArr.length;
            this.f31962LLl = new Lil[length2];
            zMo14863IL1iLI = false;
            for (int i2 = 0; i2 < length2; i2++) {
                ILL ill = this.f17818iI1II[i2];
                if (abstractC1188ili.f21687IL1Iii == 3) {
                    this.f31962LLl[i2] = ill.Lli((IL) abstractC1188ili);
                } else {
                    this.f31962LLl[i2] = ill.mo14022IlL1ll1((C1187il) abstractC1188ili);
                }
                Lil lil = this.f31962LLl[i2];
                if (lil == null) {
                    this.f31963Ll = true;
                } else if (!zMo14863IL1iLI) {
                    zMo14863IL1iLI = lil.mo14863IL1iLI();
                }
            }
            if (this.f31963Ll) {
                return null;
            }
        } else {
            zMo14863IL1iLI = false;
        }
        if (this.f32223LlIILI == null) {
            return null;
        }
        this.f32223LlIILI = abstractC1188ili.llliI().m14942lIlii(this.f17814I1l.f32223LlIILI, true);
        LL llM922lL = abstractC1188ili.m922lL();
        if (llM922lL != null && llM922lL.Liil1L1l(this.f32223LlIILI)) {
            this.f18149lILiL |= 16384;
        }
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) this.f32223LlIILI;
        I1L11L i1l11lM929 = abstractC1188ili.m929(abstractC3741ILl, this.f31962LLl, this);
        this.f31961LIL = i1l11lM929;
        if (!i1l11lM929.Lil()) {
            I1L11L i1l11lM9292 = this.f31961LIL;
            AbstractC3741ILl abstractC3741ILlMo764lliiI1 = abstractC3741ILl;
            while (!i1l11lM9292.Lil() && (abstractC3741ILlMo764lliiI1.li() || abstractC3741ILlMo764lliiI1.lI1I1())) {
                abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1();
                i1l11lM9292 = abstractC1188ili.m929(abstractC3741ILlMo764lliiI1, this.f31962LLl, this);
            }
            if (i1l11lM9292.Lil()) {
                this.f31961LIL = i1l11lM9292;
            }
        }
        if (!this.f31961LIL.Lil()) {
            Lil lil2 = this.f32223LlIILI;
            I1L11L i1l11lM917i11LL = abstractC1188ili.m917i11LL(lil2, lil2.mo550LIIlL(), this.f31962LLl, this);
            if (i1l11lM917i11LL.Lil()) {
                this.f31961LIL = i1l11lM917i11LL;
            } else {
                I1L11L i1l11l = this.f31961LIL;
                if (i1l11l.f21552lili == null) {
                    i1l11l.f21552lili = abstractC3741ILl;
                }
                abstractC1188ili.mo559IlL1ll1().m15996LlllL(this, this.f31961LIL, abstractC1188ili.m867IIiI());
            }
            return this.f32223LlIILI;
        }
        if (this.f31961LIL.LL()) {
            Lil[] lilArr = this.f31962LLl;
            int length3 = lilArr.length;
            if (this.f31961LIL.f21547LLl.length != length3 || !lilArr[length3 - 1].I1IILIIL()) {
                I1L11L i1l11l2 = this.f31961LIL;
                abstractC1188ili.mo559IlL1ll1().m15996LlllL(this, new LIlLi(i1l11l2, i1l11l2.f360ILlLl, this.f31962LLl, 1), abstractC1188ili.m867IIiI());
            }
        } else if (zMo14863IL1iLI) {
            I1L11L i1l11l3 = this.f31961LIL;
            abstractC1188ili.mo559IlL1ll1().m15996LlllL(this, new LIlLi(i1l11l3, i1l11l3.f360ILlLl, this.f31962LLl, 1), abstractC1188ili.m867IIiI());
        } else {
            I1L11L i1l11l4 = this.f31961LIL;
            if (i1l11l4 instanceof iI1LI) {
                iI1LI ii1li = (iI1LI) i1l11l4;
                if (ii1li.mo479ILLIi()) {
                    int length4 = this.f31962LLl.length;
                    while (true) {
                        if (i >= length4) {
                            break;
                        }
                        if (Lil.lIlIl(ii1li.f21547LLl[i], this.f31962LLl[i]) && Lil.lIlIl(ii1li.f21547LLl[i].mo569I1L11L(), this.f31962LLl[i].mo569I1L11L())) {
                            I1L11L i1l11l5 = this.f31961LIL;
                            abstractC1188ili.mo559IlL1ll1().m15996LlllL(this, new LIlLi(i1l11l5, i1l11l5.f360ILlLl, this.f31962LLl, 1), abstractC1188ili.m867IIiI());
                            break;
                        }
                        i++;
                    }
                }
            } else if (this.f32223LlIILI.li() && (length = this.f32052Il1.length) > 1) {
                TypeReference typeReference2 = this.f17814I1l;
                if (!(typeReference2 instanceof C3711li11) || ((C3711li11) typeReference2).f32033LIL.length == length) {
                    AbstractC3741ILl abstractC3741ILlMo764lliiI12 = abstractC3741ILl;
                    while (length > 0) {
                        length--;
                        if (!ILil.I11li1(this.f32052Il1[length], abstractC3741ILlMo764lliiI12.f32434iIL) || (abstractC3741ILlMo764lliiI12 = abstractC3741ILlMo764lliiI12.mo764lliiI1()) == null) {
                            break;
                        }
                    }
                    if (length > 0 || abstractC3741ILlMo764lliiI12 != null) {
                        abstractC1188ili.mo559IlL1ll1().li1(this.f32053lili + 1, this.f32218ILiL, abstractC1188ili.m867IIiI());
                    }
                } else {
                    abstractC1188ili.mo559IlL1ll1().li1(this.f32053lili + 1, this.f32218ILiL, abstractC1188ili.m867IIiI());
                }
            }
        }
        if (m14523ill(this.f31961LIL, abstractC1188ili, true, this)) {
            abstractC1188ili.mo559IlL1ll1().m15979L1ILII(this.f31961LIL, this, abstractC1188ili.m867IIiI());
        }
        return abstractC3741ILl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public Lil Lli(IL il2) {
        return l1L(il2);
    }

    @Override // p185lil.I1I, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.m1408il1L(this, c1187il)) {
            TypeReference[] typeReferenceArr = this.f17816Ill;
            if (typeReferenceArr != null) {
                int length = typeReferenceArr.length;
                for (int i = 0; i < length; i++) {
                    this.f17816Ill[i].iI(iL1Iii, c1187il);
                }
            }
            TypeReference typeReference = this.f17814I1l;
            if (typeReference != null) {
                typeReference.iI(iL1Iii, c1187il);
            }
            ILL[] illArr = this.f17818iI1II;
            if (illArr != null) {
                int length2 = illArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    this.f17818iI1II[i2].iI(iL1Iii, c1187il);
                }
            }
        }
        iL1Iii.m1389L1l(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        if (iL1Iii.m1371LI1l(this, il2)) {
            TypeReference[] typeReferenceArr = this.f17816Ill;
            if (typeReferenceArr != null) {
                int length = typeReferenceArr.length;
                for (int i = 0; i < length; i++) {
                    this.f17816Ill[i].mo14048ii1(iL1Iii, il2);
                }
            }
            TypeReference typeReference = this.f17814I1l;
            if (typeReference != null) {
                typeReference.mo14048ii1(iL1Iii, il2);
            }
            ILL[] illArr = this.f17818iI1II;
            if (illArr != null) {
                int length2 = illArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    this.f17818iI1II[i2].mo14048ii1(iL1Iii, il2);
                }
            }
        }
        iL1Iii.m1462iILLl(this, il2);
    }

    @Override // p185lil.I1I, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        return l1L(c1187il);
    }

    public LlIl(long j) {
        this((int) (j >>> 32), (int) j);
    }
}
