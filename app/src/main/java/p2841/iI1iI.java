package p2841;

import Il1iLLi.AbstractC1185IiIi;
import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.C1189lL;
import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.ILLIi;
import Il1iLLi.IillIi;
import Il1iLLi.LII;
import Il1iLLi.LiL1;
import Il1iLLi.LlLLL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eclipse.jdt.core.i1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.iILLL1;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilation;
import p185lil.C1110;
import p185lil.C3711li11;
import p185lil.IIi;
import p185lil.IL11L;
import p185lil.ILI;
import p185lil.ILI1Ll;
import p185lil.L1iI1;
import p185lil.LIlLi;
import p185lil.LIll;
import p185lil.iILilI;
import p185lil.iIlL1;
import p185lil.iiIIi11;
import p185lil.l;
import p2841.lLIL1;

/* JADX INFO: renamed from: 丨丨丨1.iI1i丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class iI1iI extends C38551 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ILil f34263I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public C1189lL f34266Ilil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f20660IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f20661iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public i1 f20662lLi1LL;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Map f20659IL = new HashMap();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Map f34264IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Map f34265ILil = new HashMap();

    /* JADX INFO: renamed from: 丨丨丨1.iI1i丨I$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Il1iLLi.ILil f34267IL1Iii;

        public boolean equals(Object obj) {
            return (obj instanceof IL1Iii) && this.f34267IL1Iii == ((IL1Iii) obj).f34267IL1Iii;
        }

        public int hashCode() {
            return this.f34267IL1Iii.hashCode();
        }

        public IL1Iii(Il1iLLi.ILil iLil) {
            this.f34267IL1Iii = iLil;
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1.iI1i丨I$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Map f34270ILil = new ConcurrentHashMap();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Map f34268I1I = new ConcurrentHashMap();

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Map f34269IL1Iii = new ConcurrentHashMap();
    }

    @Override // p2841.C38551
    public synchronized void I11L(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2) {
        Object objRemove = this.f20659IL.remove(abstractC3824IiL);
        if (objRemove != null) {
            this.f20659IL.put(abstractC3824IiL2, objRemove);
        }
    }

    @Override // p2841.C38551
    public synchronized Liil1L1l I11li1(L11LlL l11LlL) {
        try {
            Object obj = this.f20659IL.get(l11LlL);
            if (!(obj instanceof p185lil.ILil)) {
                return null;
            }
            p185lil.ILil iLil = (p185lil.ILil) obj;
            Liil1L1l liil1L1lLL1IL = iLil instanceof C3733ILl ? LL1IL(((C3733ILl) iLil).f18158I1IlL, l11LlL) : LL1IL(((I11li1) iLil).f18146I1IlL, l11LlL);
            if (liil1L1lLL1IL == null) {
                return null;
            }
            this.f34265ILil.put(liil1L1lLL1IL, l11LlL);
            String key = liil1L1lLL1IL.getKey();
            if (key != null) {
                this.f34263I1I.f34269IL1Iii.put(key, liil1L1lLL1IL);
            }
            return liil1L1lLL1IL;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p2841.C38551
    public synchronized i11LL I1I(iILLL1 iilll1) {
        if (iilll1 != null) {
            if (iilll1.f32580I1I != null) {
                i11LL i11ll = (i11LL) this.f34263I1I.f34270ILil.get(iilll1);
                if (i11ll != null) {
                    return i11ll;
                }
                iIlL1 iill1 = new iIlL1(iilll1, this);
                this.f34263I1I.f34270ILil.put(iilll1, iill1);
                return iill1;
            }
        }
        return null;
    }

    @Override // p2841.C38551
    public synchronized l1Lll IL1Iii(Il1iLLi.ILil iLil) {
        if (iLil == null) {
            return null;
        }
        AbstractC3741ILl abstractC3741ILlMo568lLi1LL = iLil.mo568lLi1LL();
        if (!this.f20661iILLL1 && (abstractC3741ILlMo568lLi1LL == null || (abstractC3741ILlMo568lLi1LL.f18424ILlLl & 128) != 0)) {
            return null;
        }
        IL1Iii iL1Iii = new IL1Iii(iLil);
        l1Lll llLI1 = new LlLI1(iLil, this);
        l1Lll l1lll = (l1Lll) ((ConcurrentHashMap) this.f34263I1I.f34268I1I).putIfAbsent(iL1Iii, llLI1);
        if (l1lll != null) {
            llLI1 = l1lll;
        }
        return llLI1;
    }

    @Override // p2841.C38551
    public synchronized org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii ILil(AbstractC3824IiL abstractC3824IiL) {
        return (org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii) this.f20659IL.get(abstractC3824IiL);
    }

    @Override // p2841.C38551
    public synchronized LiL1 Ilil(Lil lil) {
        return m17464L111(lil, null);
    }

    @Override // p2841.C38551
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized iIl1il mo17462IL(I1L11L i1l11l) {
        return m17476l(i1l11l, null, null);
    }

    @Override // p2841.C38551
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public synchronized void mo17463IiL(AbstractC3824IiL abstractC3824IiL, C1187il c1187il) {
        this.f34264IL1Iii.put(abstractC3824IiL, c1187il);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final synchronized LiL1 m17464L111(Lil lil, I1IILIIL i1iiliil) {
        if (lil == null) {
            return null;
        }
        if (lil.Lil()) {
            if ((128 & lil.f18424ILlLl) != 0 && !this.f20661iILLL1) {
                return null;
            }
            LiL1 liL1 = (LiL1) this.f34263I1I.f34270ILil.get(lil);
            if (liL1 != null) {
                return liL1;
            }
            lILIlI lililiI1I = lILIlI.I1I(this, lil, i1iiliil);
            this.f34263I1I.f34270ILil.put(lil, lililiI1I);
            return lililiI1I;
        }
        int iMo605lIlii = lil.mo605lIlii();
        if (iMo605lIlii == 1) {
            if (!this.f20661iILLL1) {
                return null;
            }
            LiL1 liL12 = (LiL1) this.f34263I1I.f34270ILil.get(lil);
            if (liL12 != null) {
                return liL12;
            }
            LiL1 liL1I1I = (lil.f18424ILlLl & 128) != 0 ? lILIlI.I1I(this, lil, i1iiliil) : new C3853Lii(this, lil);
            this.f34263I1I.f34270ILil.put(lil, liL1I1I);
            return liL1I1I;
        }
        if ((iMo605lIlii == 2 || iMo605lIlii == 7) && (lil instanceof IillIi)) {
            Lil lilLlI = ((IillIi) lil).llI();
            LiL1 liL13 = (LiL1) this.f34263I1I.f34270ILil.get(lilLlI);
            if (liL13 != null) {
                return liL13;
            }
            lILIlI lililiI1I2 = lILIlI.I1I(this, lilLlI, i1iiliil);
            this.f34263I1I.f34270ILil.put(lilLlI, lililiI1I2);
            return lililiI1I2;
        }
        return null;
    }

    public synchronized Liil1L1l LL1IL(AbstractC1185IiIi abstractC1185IiIi, L11LlL l11LlL) {
        LII lii;
        int iMo605lIlii;
        LlLLL llLLLLLlIiil;
        try {
            if (!this.f20661iILLL1) {
                return mo17468iILLL1(abstractC1185IiIi);
            }
            if (abstractC1185IiIi != null) {
                if (abstractC1185IiIi.Lil()) {
                    Liil1L1l liil1L1l = (Liil1L1l) this.f34263I1I.f34270ILil.get(abstractC1185IiIi);
                    if (liil1L1l != null) {
                        return liil1L1l;
                    }
                    Liil1L1l li1iLi = abstractC1185IiIi.f473ILlLl != null ? new Li1iLi(this, abstractC1185IiIi) : new C3834iLl(this, l11LlL);
                    this.f34263I1I.f34270ILil.put(abstractC1185IiIi, li1iLi);
                    return li1iLi;
                }
                if ((abstractC1185IiIi instanceof LII) && (((iMo605lIlii = (lii = (LII) abstractC1185IiIi).mo605lIlii()) == 2 || iMo605lIlii == 6 || iMo605lIlii == 7) && (llLLLLLlIiil = lii.f21620lili.LLlIiil(lii.f474II, true)) != null)) {
                    Liil1L1l liil1L1l2 = (Liil1L1l) this.f34263I1I.f34270ILil.get(llLLLLLlIiil);
                    if (liil1L1l2 != null) {
                        return liil1L1l2;
                    }
                    Li1iLi li1iLi2 = new Li1iLi(this, llLLLLLlIiil);
                    this.f34263I1I.f34270ILil.put(llLLLLLlIiil, li1iLi2);
                    return li1iLi2;
                }
            }
            return null;
        } finally {
        }
    }

    @Override // p2841.C38551
    public synchronized LiL1 Lil(iIi1 iii1) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii = (org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii) this.f20659IL.get(iii1);
        if (iL1Iii == null || (iL1Iii.f18149lILiL & 512) == 0) {
            return null;
        }
        IL11L il11l = (IL11L) iL1Iii;
        LiL1 liL1M17464L111 = m17464L111(il11l.f17837I1IlL, llliI(il11l, il11l.f31979l11IL));
        if (liL1M17464L111 == null) {
            return null;
        }
        this.f34265ILil.put(liL1M17464L111, iii1);
        String key = liL1M17464L111.getKey();
        if (key != null) {
            this.f34263I1I.f34269IL1Iii.put(key, liL1M17464L111);
        }
        return liL1M17464L111;
    }

    @Override // p2841.C38551
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public synchronized iIl1il mo17465Ll1(iI1L1Ll ii1l1ll) {
        Object obj = this.f20659IL.get(ii1l1ll);
        if (!(obj instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil)) {
            return null;
        }
        iIl1il iil1ilMo17462IL = mo17462IL(((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) obj).f32231l11IL);
        if (iil1ilMo17462IL == null) {
            return null;
        }
        this.f34265ILil.put(iil1ilMo17462IL, ii1l1ll);
        String key = iil1ilMo17462IL.getKey();
        if (key != null) {
            this.f34263I1I.f34269IL1Iii.put(key, iil1ilMo17462IL);
        }
        return iil1ilMo17462IL;
    }

    @Override // p2841.C38551
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public synchronized l1Lll mo17466L11I(AbstractC3826Lil abstractC3826Lil) {
        Object obj = this.f20659IL.get(abstractC3826Lil);
        if (!(obj instanceof Annotation)) {
            return null;
        }
        l1Lll l1lllIL1Iii = IL1Iii(((Annotation) obj).I1i1LL1());
        if (l1lllIL1Iii == null) {
            return null;
        }
        this.f34265ILil.put(l1lllIL1Iii, abstractC3826Lil);
        return l1lllIL1Iii;
    }

    @Override // p2841.C38551
    public synchronized LiL1 iIi1(LLlIiil lLlIiil) {
        Object obj = this.f20659IL.get(lLlIiil);
        if (!(obj instanceof iILLl)) {
            return null;
        }
        LiL1 liL1Ilil = Ilil(((iILLl) obj).f18294I1IlL);
        if (liL1Ilil == null) {
            return null;
        }
        this.f34265ILil.put(liL1Ilil, lLlIiil);
        String key = liL1Ilil.getKey();
        if (key != null) {
            this.f34263I1I.f34269IL1Iii.put(key, liL1Ilil);
        }
        return liL1Ilil;
    }

    @Override // p2841.C38551
    public synchronized Liil1L1l iIlLiL(LIl lIl) {
        Object obj = this.f20659IL.get(lIl);
        if (!(obj instanceof C3733ILl)) {
            return null;
        }
        Liil1L1l liil1L1lMo17468iILLL1 = mo17468iILLL1(((C3733ILl) obj).f18158I1IlL);
        if (liil1L1lMo17468iILLL1 == null) {
            return null;
        }
        this.f34265ILil.put(liil1L1lMo17468iILLL1, lIl);
        String key = liil1L1lMo17468iILLL1.getKey();
        if (key != null) {
            this.f34263I1I.f34269IL1Iii.put(key, liil1L1lMo17468iILLL1);
        }
        return liil1L1lMo17468iILLL1;
    }

    @Override // p2841.C38551
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public synchronized Liil1L1l mo17468iILLL1(AbstractC1185IiIi abstractC1185IiIi) {
        LII lii;
        int iMo605lIlii;
        LlLLL llLLLLLlIiil;
        if (abstractC1185IiIi != null) {
            if (abstractC1185IiIi.Lil()) {
                Lil lil = abstractC1185IiIi.f473ILlLl;
                if (lil != null) {
                    if (!this.f20661iILLL1 && (lil.f18424ILlLl & 128) != 0) {
                        return null;
                    }
                    Liil1L1l liil1L1l = (Liil1L1l) this.f34263I1I.f34270ILil.get(abstractC1185IiIi);
                    if (liil1L1l != null) {
                        return liil1L1l;
                    }
                    Li1iLi li1iLi = new Li1iLi(this, abstractC1185IiIi);
                    this.f34263I1I.f34270ILil.put(abstractC1185IiIi, li1iLi);
                    return li1iLi;
                }
            } else if ((abstractC1185IiIi instanceof LII) && (((iMo605lIlii = (lii = (LII) abstractC1185IiIi).mo605lIlii()) == 2 || iMo605lIlii == 6 || iMo605lIlii == 7) && (llLLLLLlIiil = lii.f21620lili.LLlIiil(lii.f474II, true)) != null)) {
                Liil1L1l liil1L1l2 = (Liil1L1l) this.f34263I1I.f34270ILil.get(llLLLLLlIiil);
                if (liil1L1l2 != null) {
                    return liil1L1l2;
                }
                Li1iLi li1iLi2 = new Li1iLi(this, llLLLLLlIiil);
                this.f34263I1I.f34270ILil.put(llLLLLLlIiil, li1iLi2);
                return li1iLi2;
            }
        }
        return null;
    }

    @Override // p2841.C38551
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public synchronized LiL1 mo17471lIlii(C3851I c3851i) {
        Object obj = this.f20659IL.get(c3851i);
        if (!(obj instanceof IL11L)) {
            return null;
        }
        IL11L il11l = (IL11L) obj;
        LiL1 liL1M17464L111 = m17464L111(il11l.f17837I1IlL, llliI(il11l, il11l.f31979l11IL));
        if (liL1M17464L111 == null) {
            return null;
        }
        this.f34265ILil.put(liL1M17464L111, c3851i);
        String key = liL1M17464L111.getKey();
        if (key != null) {
            this.f34263I1I.f34269IL1Iii.put(key, liL1M17464L111);
        }
        return liL1M17464L111;
    }

    public final I1IILIIL llliI(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, AbstractC1188ili abstractC1188ili) {
        I1IILIIL i1iiliilLlliI;
        ILLIi iLLIiM924llI11I = abstractC1188ili != null ? abstractC1188ili.m924llI11I() : null;
        if (iLLIiM924llI11I != null) {
            if (!iLLIiM924llI11I.m558lIiILl1()) {
                if (!iLLIiM924llI11I.lLIL1()) {
                    return mo17462IL(iLLIiM924llI11I.m560L1l());
                }
                iIlLiL iillil = (iIlLiL) iLLIiM924llI11I.f370lL;
                iIl1il iil1ilM17476l = (iillil.f18193iI1II == null || (i1iiliilLlliI = llliI(iillil, iillil.f18198Lii)) == null) ? null : m17476l(iillil.il(), iillil.f18193iI1II, i1iiliilLlliI);
                if (iil1ilM17476l == null) {
                    return null;
                }
                String key = iil1ilM17476l.getKey();
                if (key != null) {
                    this.f34263I1I.f34269IL1Iii.put(key, iil1ilM17476l);
                }
                return iil1ilM17476l;
            }
            IL11L il11lLILIlI = iLLIiM924llI11I.lILIlI();
            if (il11lLILIlI.f31971LIL != null) {
                int i = 0;
                while (true) {
                    C3733ILl[] c3733ILlArr = il11lLILIlI.f31971LIL;
                    if (i >= c3733ILlArr.length) {
                        break;
                    }
                    C3733ILl c3733ILl = c3733ILlArr[i];
                    if (c3733ILl.f31993LIIiL <= iL1Iii.f32219ilIlIiI && iL1Iii.f32218ILiL <= c3733ILl.f31997liliiL1) {
                        return c3733ILl instanceof LIll ? mo17462IL(((LIll) c3733ILl).m14125ILI()) : mo17468iILLL1(c3733ILl.f18158I1IlL);
                    }
                    i++;
                }
            }
        }
        return null;
    }

    @Override // p2841.C38551
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public synchronized LiL1 mo17472llL1ii(LllL lllL) {
        Lil lilMo764lliiI1;
        TypeConstants typeConstants = (org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii) this.f20659IL.get(lllL);
        if (lllL.m17309Ll1().IL1Iii() >= 10 && lllL.I1()) {
            return m17477LLlI1(((iIli1) lllL).ill1LI1l());
        }
        if (typeConstants != null) {
            if (typeConstants instanceof LIlLi) {
                typeConstants = ((LIlLi) typeConstants).f17850Ill;
            }
            boolean z = true;
            if (typeConstants instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLLL) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLLL llLLL = (org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLLL) typeConstants;
                lilMo764lliiI1 = llLLL.f32223LlIILI;
                if (lilMo764lliiI1 == null) {
                    return null;
                }
                if (lllL.iI()) {
                    if (this.f34266Ilil == null) {
                        return null;
                    }
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1Iii = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lilMo764lliiI1;
                    int iL1Lll = ((I11L) lllL).l1Lll();
                    boolean zI1LilL = llLLL.I1LilL();
                    if (iL1Lll == iL1Iii.f32411iIL) {
                        return Ilil(iL1Iii);
                    }
                    return Ilil(this.f34266Ilil.m870ILl(iL1Iii.f32412l1, iL1Lll, m17467LlLLL(iL1Lll, iL1Iii, zI1LilL)));
                }
                if (lilMo764lliiI1.I1IILIIL()) {
                    lilMo764lliiI1 = ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lilMo764lliiI1).f32412l1;
                }
                int i = lllL.m17827iiIIi11() ? ((i1lL1l) lllL).f34330ILL : lllL.m17825LlLiLL() ? ((C3854l1L) lllL).f20950il : 1;
                int iM17470lIII = m17470lIII(llLLL);
                if (i != iM17470lIII) {
                    while (iM17470lIII != i) {
                        lilMo764lliiI1 = lilMo764lliiI1.mo764lliiI1();
                        iM17470lIII--;
                    }
                }
            } else if (!(typeConstants instanceof TypeReference)) {
                lilMo764lliiI1 = ((typeConstants instanceof iIlL1) && ((iIlL1) typeConstants).mo14045LllI11()) ? ((iIlL1) typeConstants).f32223LlIILI : ((typeConstants instanceof ILI1Ll) && ((ILI1Ll) typeConstants).mo14045LllI11()) ? ((ILI1Ll) typeConstants).f32223LlIILI : typeConstants instanceof IL ? ((IL) typeConstants).f32223LlIILI : null;
            } else {
                if ((lllL instanceof iIli1) && (typeConstants instanceof p185lil.LII)) {
                    return m17477LLlI1(((iIli1) lllL).ill1LI1l());
                }
                if (lllL instanceof i1lL1l) {
                    return m17477LLlI1(((i1lL1l) lllL).ill1LI1l());
                }
                if (lllL instanceof lI11lLL) {
                    return m17477LLlI1(((lI11lLL) lllL).ill1LI1l());
                }
                lilMo764lliiI1 = ((TypeReference) typeConstants).f32223LlIILI;
            }
            if (lilMo764lliiI1 != null) {
                if (!lllL.iI()) {
                    if (lilMo764lliiI1.I1IILIIL()) {
                        return Ilil(((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lilMo764lliiI1).f32412l1);
                    }
                    return Ilil(lilMo764lliiI1);
                }
                I11L i11l = (I11L) lllL;
                if (this.f34266Ilil == null) {
                    return null;
                }
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1Iii2 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lilMo764lliiI1;
                int iL1Lll2 = i11l.l1Lll();
                if (!(typeConstants instanceof TypeReference) || !((TypeReference) typeConstants).I1LilL()) {
                    z = false;
                }
                if (iL1Lll2 == iL1Iii2.f32411iIL) {
                    return Ilil(iL1Iii2);
                }
                return Ilil(this.f34266Ilil.m870ILl(iL1Iii2.f32412l1, iL1Lll2, m17467LlLLL(iL1Lll2, iL1Iii2, z)));
            }
        } else if (lllL.m17824I() && ((LIIlL) lllL).ill1LI1l() == LIIlL.f34193iIlLiL) {
            return Ilil(Lil.f18419Il1Ll1);
        }
        return null;
    }

    @Override // p2841.C38551
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized LiL1 mo17473lLi1LL(L11LlL l11LlL) {
        LiL1 liL1 = (LiL1) this.f34263I1I.f34270ILil.get(l11LlL);
        if (liL1 != null) {
            return liL1;
        }
        C3853Lii c3853Lii = new C3853Lii(this, l11LlL);
        this.f34263I1I.f34270ILil.put(l11LlL, c3853Lii);
        return c3853Lii;
    }

    @Override // p2841.C38551
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public synchronized void mo17475lL(AbstractC3824IiL abstractC3824IiL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii) {
        this.f20659IL.put(abstractC3824IiL, iL1Iii);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final synchronized iIl1il m17476l(I1L11L i1l11l, I1L11L i1l11l2, I1IILIIL i1iiliil) {
        if (i1l11l != null) {
            try {
                if (!i1l11l.Lil()) {
                    i1l11l = ((Il1iLLi.LIlLi) i1l11l).f21583iIL;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i1l11l == null) {
            return null;
        }
        if (!this.f20661iILLL1 && (i1l11l.f358ilILI & 128) != 0) {
            return null;
        }
        iIl1il iil1il = (iIl1il) this.f34263I1I.f34270ILil.get(i1l11l);
        if (iil1il != null) {
            return iil1il;
        }
        iIl1il llil1 = (i1l11l2 == null || i1iiliil == null) ? new lLIL1(this, i1l11l) : new lLIL1.IL1Iii(this, i1l11l2, i1l11l, i1iiliil);
        this.f34263I1I.f34270ILil.put(i1l11l, llil1);
        return llil1;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public synchronized LiL1 m17477LLlI1(I11IIi i11IIi) {
        LiL1 liL1Ilil;
        I1I i1iM933IiL;
        I1I i1iM889iI1LI;
        IIiI iIiI;
        I1I i1iM889iI1LI2;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii = (org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii) this.f20659IL.get(i11IIi);
        int i = i11IIi.f20441il;
        boolean z = true;
        if (iL1Iii instanceof ILI1Ll) {
            ILI1Ll iLI1Ll = (ILI1Ll) iL1Iii;
            char[][] cArr = iLI1Ll.f31983LIL;
            if (cArr.length == i) {
                return Ilil(iLI1Ll.f32223LlIILI);
            }
            int i2 = iLI1Ll.f31985l11IL;
            if (i >= i2) {
                if (i == i2) {
                    if (iLI1Ll.mo14045LllI11()) {
                        return Ilil(iLI1Ll.f32223LlIILI);
                    }
                    LlLLL[] llLLLArr = iLI1Ll.f17844Ill;
                    if (llLLLArr == null) {
                        return null;
                    }
                    LlLLL llLLL = llLLLArr[0];
                    if (llLLL == null) {
                        return null;
                    }
                    Lil lil = llLLL.f21620lili;
                    if (lil == null) {
                        int i3 = iLI1Ll.f18149lILiL & 7;
                        if (i3 == 1) {
                            lil = ((LlLLL) iLI1Ll.f17825I1l).f473ILlLl;
                        } else if (i3 == 2) {
                            lil = ((IIiI) iLI1Ll.f17825I1l).f473ILlLl;
                        }
                    }
                    return Ilil(lil);
                }
                LlLLL[] llLLLArr2 = iLI1Ll.f17844Ill;
                if (llLLLArr2 == null) {
                    return null;
                }
                int i4 = i - i2;
                if (llLLLArr2.length == i4) {
                    return Ilil(iLI1Ll.f32223LlIILI);
                }
                LlLLL llLLL2 = llLLLArr2[i4];
                if (llLLL2 == null) {
                    return null;
                }
                Lil lil2 = llLLL2.f21620lili;
                if (lil2 == null) {
                    LlLLL llLLL3 = llLLLArr2[i4 - 1];
                    if (llLLL3 == null) {
                        return null;
                    }
                    lil2 = llLLL3.f473ILlLl;
                }
                return Ilil(lil2);
            }
            C1187il c1187il = (C1187il) this.f34264IL1Iii.get(i11IIi);
            try {
                if (c1187il == null) {
                    C1189lL c1189lL = this.f34266Ilil;
                    if (c1189lL == null) {
                        return null;
                    }
                    i1iM889iI1LI2 = c1189lL.m889iI1LI(p046LIIi.ILil.m1953LlLiLL(cArr, 0, i));
                } else {
                    i1iM889iI1LI2 = c1187il.m889iI1LI(p046LIIi.ILil.m1953LlLiLL(cArr, 0, i));
                }
            } catch (AbortCompilation unused) {
                i1iM889iI1LI2 = null;
            }
            if (i1iM889iI1LI2 instanceof LiL1) {
                return null;
            }
            if (i1iM889iI1LI2 instanceof Lil) {
                return Ilil((Lil) i1iM889iI1LI2);
            }
        } else if (iL1Iii instanceof p185lil.LII) {
            p185lil.LII lii = (p185lil.LII) iL1Iii;
            Lil lil3 = lii.f32223LlIILI;
            if (lil3 == null) {
                return null;
            }
            if (i == lii.f32033LIL.length) {
                if (lil3.Lil() || !(lii instanceof C3711li11) || ((C3711li11) iL1Iii).f32107l11IL == null) {
                    return Ilil(lii.f32223LlIILI.IL1());
                }
                return null;
            }
            if (i >= 0) {
                C1187il c1187il2 = (C1187il) this.f34264IL1Iii.get(i11IIi);
                try {
                    if (c1187il2 == null) {
                        C1189lL c1189lL2 = this.f34266Ilil;
                        if (c1189lL2 == null) {
                            return null;
                        }
                        i1iM889iI1LI = c1189lL2.m889iI1LI(p046LIIi.ILil.m1953LlLiLL(lii.f32033LIL, 0, i));
                    } else {
                        i1iM889iI1LI = c1187il2.m889iI1LI(p046LIIi.ILil.m1953LlLiLL(lii.f32033LIL, 0, i));
                    }
                } catch (AbortCompilation unused2) {
                    i1iM889iI1LI = null;
                }
                if (i1iM889iI1LI instanceof LiL1) {
                    return null;
                }
                if (i1iM889iI1LI instanceof Lil) {
                    return Ilil((Lil) i1iM889iI1LI);
                }
                return null;
            }
        } else if (iL1Iii instanceof IIi) {
            if ((iL1Iii.f18149lILiL & 262144) != 0) {
                return null;
            }
            IIi iIi = (IIi) iL1Iii;
            char[][] cArr2 = iIi.f32001I1LI11;
            int length = cArr2.length;
            if (i >= 0) {
                C1189lL c1189lL3 = this.f34266Ilil;
                if (c1189lL3 == null) {
                    return null;
                }
                try {
                    if (length == i) {
                        char[][] cArrM1953LlLiLL = p046LIIi.ILil.m1953LlLiLL(cArr2, 0, i);
                        if ((iIi.f18149lILiL & 131072) == 0) {
                            z = false;
                        }
                        i1iM933IiL = c1189lL3.m933IiL(cArrM1953LlLiLL, z, iIi.m14099iiIIi11());
                    } else {
                        i1iM933IiL = c1189lL3.m933IiL(p046LIIi.ILil.m1953LlLiLL(cArr2, 0, i), true, iIi.m14099iiIIi11());
                    }
                } catch (AbortCompilation unused3) {
                    i1iM933IiL = null;
                }
                if (i1iM933IiL != null) {
                    if (i1iM933IiL instanceof Lil) {
                        return Ilil((Lil) i1iM933IiL);
                    }
                    return null;
                }
            }
        } else {
            if (iL1Iii instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) {
                iIl1il iil1ilMo17462IL = mo17462IL(((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) iL1Iii).f32231l11IL);
                if (iil1ilMo17462IL == null) {
                    return null;
                }
                return iil1ilMo17462IL.getReturnType();
            }
            if ((iL1Iii instanceof IL11L) && (liL1Ilil = Ilil(((IL11L) iL1Iii).f17837I1IlL)) != null) {
                return liL1Ilil;
            }
        }
        if ((iL1Iii instanceof p185lil.i1) && (iIiI = (IIiI) ((p185lil.i1) iL1Iii).f17825I1l) != null) {
            return Ilil(iIiI.f473ILlLl);
        }
        if (iL1Iii instanceof iIlL1) {
            return Ilil(((iIlL1) iL1Iii).f32223LlIILI);
        }
        if (iL1Iii instanceof l) {
            return Ilil(((l) iL1Iii).f17948I1l.f32223LlIILI);
        }
        if (iL1Iii instanceof LIlLi) {
            return Ilil(((LIlLi) iL1Iii).f17850Ill.f32223LlIILI);
        }
        if (iL1Iii instanceof I11li1) {
            Liil1L1l liil1L1lMo17468iILLL1 = mo17468iILLL1(((I11li1) iL1Iii).f18146I1IlL);
            if (liil1L1lMo17468iILLL1 == null) {
                return null;
            }
            return liil1L1lMo17468iILLL1.getType();
        }
        if (iL1Iii instanceof p185lil.iI1iI) {
            p185lil.iI1iI ii1ii = (p185lil.iI1iI) iL1Iii;
            I1L11L i1l11l = ii1ii.f17893lIliI;
            return i1l11l != null ? mo17462IL(i1l11l).getReturnType() : Ilil(ii1ii.f32223LlIILI);
        }
        if (iL1Iii instanceof C1110) {
            return Ilil(((C1110) iL1Iii).f32223LlIILI);
        }
        if (iL1Iii instanceof ILI) {
            Lil lil4 = ((ILI) iL1Iii).f32223LlIILI;
            if (lil4 != null) {
                return Ilil(lil4.IL1());
            }
        } else {
            if (iL1Iii instanceof C3733ILl) {
                Liil1L1l liil1L1lMo17468iILLL12 = mo17468iILLL1(((C3733ILl) iL1Iii).f18158I1IlL);
                if (liil1L1lMo17468iILLL12 == null) {
                    return null;
                }
                return liil1L1lMo17468iILLL12.getType();
            }
            if (iL1Iii instanceof iILilI) {
                iIl1il iil1ilMo17462IL2 = mo17462IL(((iILilI) iL1Iii).f17905i1i);
                if (iil1ilMo17462IL2 == null) {
                    return null;
                }
                return iil1ilMo17462IL2.getReturnType();
            }
            if (iL1Iii instanceof p185lil.I1I) {
                return Ilil(((p185lil.I1I) iL1Iii).f32223LlIILI);
            }
            if (iL1Iii instanceof p185lil.I1L11L) {
                return Ilil(((p185lil.I1L11L) iL1Iii).f32223LlIILI);
            }
            if (iL1Iii instanceof iILLl) {
                return Ilil(((iILLl) iL1Iii).f18294I1IlL);
            }
            if (iL1Iii instanceof iiIIi11) {
                iIl1il iil1ilMo17462IL3 = mo17462IL(((iiIIi11) iL1Iii).f32072LIIiL);
                if (iil1ilMo17462IL3 == null) {
                    return null;
                }
                return iil1ilMo17462IL3.getReturnType();
            }
            if (iL1Iii instanceof LL1IL) {
                iIl1il iil1ilMo17462IL4 = mo17462IL(((LL1IL) iL1Iii).LLii1I());
                if (iil1ilMo17462IL4 == null) {
                    return null;
                }
                return iil1ilMo17462IL4.getReturnType();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public synchronized LI11 m174781(ILL ill) {
        if (ill == null) {
            return null;
        }
        LI11 c3844i = (LI11) this.f34263I1I.f34270ILil.get(ill);
        if (c3844i == null) {
            c3844i = new C3844i(this, ill);
            this.f34263I1I.f34270ILil.put(ill, c3844i);
        }
        return c3844i;
    }

    @Override // p2841.C38551
    public iIl1il ILL(lIlii lilii) {
        iIl1il iil1ilMo17462IL;
        Object obj = this.f20659IL.get(lilii);
        if (!(obj instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) || (iil1ilMo17462IL = mo17462IL(((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) obj).f32231l11IL)) == null) {
            return null;
        }
        this.f34265ILil.put(iil1ilMo17462IL, lilii);
        String key = iil1ilMo17462IL.getKey();
        if (key != null) {
            this.f34263I1I.f34269IL1Iii.put(key, iil1ilMo17462IL);
        }
        return iil1ilMo17462IL;
    }

    @Override // p2841.C38551
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public LiL1 mo17461ILl(llL1ii lll1ii) {
        LiL1 liL1Ilil;
        Object obj = this.f20659IL.get(lll1ii);
        if (!(obj instanceof IL11L) || (liL1Ilil = Ilil(((IL11L) obj).f17837I1IlL)) == null) {
            return null;
        }
        this.f34265ILil.put(liL1Ilil, lll1ii);
        String key = liL1Ilil.getKey();
        if (key != null) {
            this.f34263I1I.f34269IL1Iii.put(key, liL1Ilil);
        }
        return liL1Ilil;
    }

    @Override // p2841.C38551
    public LiL1 LlLI1(iI iIVar) {
        LiL1 liL1Ilil;
        Object obj = this.f20659IL.get(iIVar);
        if (!(obj instanceof IL11L) || (liL1Ilil = Ilil(((IL11L) obj).f17837I1IlL)) == null) {
            return null;
        }
        this.f34265ILil.put(liL1Ilil, iIVar);
        String key = liL1Ilil.getKey();
        if (key != null) {
            this.f34263I1I.f34269IL1Iii.put(key, liL1Ilil);
        }
        return liL1Ilil;
    }

    @Override // p2841.C38551
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public LI11 mo17469lIiI(L1li1 l1li1) {
        LI11 li11M174781;
        Object obj = this.f20659IL.get(l1li1);
        if (!(obj instanceof L1iI1) || (li11M174781 = m174781(((L1iI1) obj).f32024l11IL)) == null) {
            return null;
        }
        this.f34265ILil.put(li11M174781, l1li1);
        String key = li11M174781.getKey();
        if (key != null) {
            this.f34263I1I.f34269IL1Iii.put(key, li11M174781);
        }
        return li11M174781;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final int m17470lIII(org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLLL llLLL) {
        TypeReference[][] typeReferenceArr = llLLL.f18245Lii;
        Annotation[][] annotationArr = llLLL.f18254I1l;
        int length = llLLL.f32033LIL.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (i != 0 || ((typeReferenceArr != null && typeReferenceArr[i2] != null) || (annotationArr != null && annotationArr[i2] != null))) {
                i++;
            }
        }
        return i;
    }

    @Override // p2841.C38551
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Object mo17474il(I i) {
        p18811.iILLL1 iilll1;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii = (org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii) this.f20659IL.get(i);
        if (iL1Iii instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill = (org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL) iL1Iii;
            if (ill.mo14528iLI() && (iilll1 = ill.f32221I1LI11) != null && iilll1 != p18811.iILLL1.f32995IL1Iii) {
                switch (iilll1.mo15564()) {
                    case 2:
                        return Character.valueOf(iilll1.mo15560IL());
                    case 3:
                        return Byte.valueOf(iilll1.ILil());
                    case 4:
                        return Short.valueOf(iilll1.mo15561L111());
                    case 5:
                        return iilll1.IL1Iii() ? Boolean.TRUE : Boolean.FALSE;
                    case 6:
                    default:
                        return null;
                    case 7:
                        return Long.valueOf(iilll1.LL1IL());
                    case 8:
                        return new Double(iilll1.mo15563l());
                    case 9:
                        return new Float(iilll1.mo155661());
                    case 10:
                        return Integer.valueOf(iilll1.mo15562lIII());
                    case 11:
                        return iilll1.mo15565LLlI1();
                }
            }
        }
        return null;
    }

    public iI1iI(C1189lL c1189lL, i1 i1Var, ILil iLil, boolean z, boolean z2) {
        this.f34263I1I = iLil;
        this.f34266Ilil = c1189lL;
        this.f20662lLi1LL = i1Var;
        this.f20661iILLL1 = z;
        this.f20660IiL = z2;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final Il1iLLi.ILil[] m17467LlLLL(int i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1Iii, boolean z) {
        int length;
        Il1iLLi.ILil[] iLilArrM14856iILilI = iL1Iii.m14856iILilI();
        Il1iLLi.ILil[] iLilArr = I1I.f18364Ill;
        int i2 = (iL1Iii.f32411iIL - i) - (z ? 1 : 0);
        if (iLilArrM14856iILilI == null) {
            length = 0;
        } else {
            length = iLilArrM14856iILilI.length;
        }
        int i3 = 0;
        while (i3 < length && i2 > 0) {
            if (iLilArrM14856iILilI[i3] == null) {
                i2--;
            }
            i3++;
        }
        int i4 = 0;
        for (int i5 = i3; i5 < length && i > 0; i5++) {
            if (iLilArrM14856iILilI[i5] == null) {
                i--;
            }
            i4++;
        }
        if (i4 > 0) {
            Il1iLLi.ILil[] iLilArr2 = new Il1iLLi.ILil[i4];
            System.arraycopy(iLilArrM14856iILilI, i3, iLilArr2, 0, i4);
            return iLilArr2;
        }
        return iLilArr;
    }
}
