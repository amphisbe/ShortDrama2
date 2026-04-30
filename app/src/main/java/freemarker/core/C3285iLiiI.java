package freemarker.core;

import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.ts.TsExtractor;
import com.google.android.material.internal.ViewUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.vungle.ads.internal.protos.Sdk;
import freemarker.core.C3287iL;
import freemarker.template.IIiI;
import freemarker.template.InterfaceC1030;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.LlLLL;
import freemarker.template.SimpleScalar;
import freemarker.template.Template;
import freemarker.template.TemplateModelException;
import freemarker.template.lIlii;
import freemarker.template.utility.NullArgumentException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;
import li1.IIi;
import li1.l;

/* JADX INFO: renamed from: freemarker.core.i丨L丨iiI, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class C3285iLiiI implements LIL1li {

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public static int[] f29613ILI1Ll;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public static int[] f14785iI1LI;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public static int[] f14786i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public static int[] f14787iILiiLl;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public static int[] f147881;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public ll1111i f29614I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public final ILil[] f29615I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public i1iIiI f14789I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f14790IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public List f14791ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public ll1111i f14792I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f14793L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public int f29616L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public int[] f29617LI11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public LinkedList f14794LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public int f29618LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f29619LLL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public int f29620LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public int[] f29621Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f14795LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public C3333lL1 f14796LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f29622i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f29623iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f14797iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f29624iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public List f14798iIl1il;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f14799iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public ll1111i f14800iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f14801ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public boolean f29625ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Template f14802ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public final int[] f29626l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public int f14803lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public int f29627lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public AbstractC3304lIliI f14804lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f14805li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public ll1111i f14806i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public final I1I f14807i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f14808;

    /* JADX INFO: renamed from: freemarker.core.i丨L丨iiI$I1I */
    public static final class I1I extends Error {
        public I1I() {
        }
    }

    /* JADX INFO: renamed from: freemarker.core.i丨L丨iiI$ILil */
    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f29628I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f29629IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public ll1111i f29630ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ILil f14809IL;
    }

    /* JADX INFO: renamed from: freemarker.core.i丨L丨iiI$I丨L, reason: invalid class name */
    public static class IL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f29631I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f29632IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f29633ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f14810IL;

        public IL() {
        }
    }

    public C3285iLiiI(Template template, Reader reader, i1iIiI i1iiii) {
        this(template, true, III(reader, i1iiii), i1iiii);
    }

    public final L11I Ilil() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        ll1111i ll1111iVarM9743lI2 = m9743lI(6);
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        l1 l1VarL1iI1 = L1iI1();
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 40) {
            ll1111iVarM9743lI = m9743lI(40);
        } else {
            if (iM9700il != 41) {
                this.f29626l1Lll[32] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(41);
        }
        L11I l11i = new L11I(c3330lilliM9633IIiI, l1VarL1iI1);
        l11i.m9607I(this.f14802ill, ll1111iVarM9743lI2, ll1111iVarM9743lI);
        return l11i;
    }

    public final l1 L1iI1() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(7);
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        l1 l1Var = new l1(c3330lilliM9633IIiI);
        l1Var.m9611iiIIi11(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI, c3330lilliM9633IIiI);
        return l1Var;
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public final boolean m9684iLiLI(ii111i ii111iVar, boolean z) throws ParseException {
        try {
            L111 l111M9833i11LL = ii111iVar.m9833i11LL(null);
            if (l111M9833i11LL instanceof lIlii) {
                try {
                    return ((lIlii) l111M9833i11LL).getAsBoolean();
                } catch (TemplateModelException unused) {
                }
            }
            if (!z || !(l111M9833i11LL instanceof LIll)) {
                throw new ParseException("Expecting boolean (true/false) parameter", ii111iVar);
            }
            try {
                return IIi.m13057l(((LIll) l111M9833i11LL).getAsString());
            } catch (Exception e) {
                throw new ParseException(e.getMessage() + "\nExpecting boolean (true/false), found: " + ii111iVar.mo9438L111(), ii111iVar);
            }
        } catch (Exception e2) {
            throw new ParseException(e2.getMessage() + "\nCould not evaluate expression: " + ii111iVar.mo9438L111(), ii111iVar, e2);
        }
    }

    /* JADX INFO: renamed from: 丨li, reason: contains not printable characters */
    public final void m9745li() {
        this.f29625ill1LI1l = true;
        for (int i = 0; i < 17; i++) {
            try {
                ILil iLil = this.f29615I1IILIIL[i];
                do {
                    if (iLil.f29629IL1Iii > this.f29627lL) {
                        this.f29616L1iI1 = iLil.f29628I1I;
                        ll1111i ll1111iVar = iLil.f29630ILil;
                        this.f29614I1 = ll1111iVar;
                        this.f14806i11i = ll1111iVar;
                        switch (i) {
                            case 0:
                                m9665LiI1();
                                break;
                            case 1:
                                IlLLII1I();
                                break;
                            case 2:
                                lI();
                                break;
                            case 3:
                                IIllLll1();
                                break;
                            case 4:
                                II1();
                                break;
                            case 5:
                                iiilI();
                                break;
                            case 6:
                                ll1i();
                                break;
                            case 7:
                                m9728L1();
                                break;
                            case 8:
                                m97531l1();
                                break;
                            case 9:
                                I1Iili1();
                                break;
                            case 10:
                                Ii();
                                break;
                            case 11:
                                m9670L();
                                break;
                            case 12:
                                Ii11i();
                                break;
                            case 13:
                                i1iI();
                                break;
                            case 14:
                                Ii1I1LlI();
                                break;
                            case 15:
                                iiLIL();
                                break;
                            case 16:
                                m9646IILLI();
                                break;
                        }
                    }
                    iLil = iLil.f14809IL;
                } while (iLil != null);
            } catch (I1I unused) {
            }
        }
        this.f29625ill1LI1l = false;
    }

    public C3285iLiiI(Template template, boolean z, C3333lL1 c3333lL1, i1iIiI i1iiii) {
        AbstractC3304lIliI abstractC3304lIliIM9742ili;
        this(c3333lL1);
        NullArgumentException.check(i1iiii);
        this.f14789I1L11L = i1iiii;
        NullArgumentException.check(template);
        this.f14802ill = template;
        int iIntValue = i1iiii.mo9490IL().intValue();
        this.f14796LlLiLL.f14981LlLiLL = iIntValue;
        this.f14790IIiI = iIntValue;
        if (!i1iiii.IL1Iii() || (abstractC3304lIliIM9742ili = m9742ili()) == null) {
            this.f29619LLL = i1iiii.mo9494il();
            this.f14804lliiI1 = i1iiii.getOutputFormat();
        } else {
            this.f29619LLL = 21;
            this.f14804lliiI1 = abstractC3304lIliIM9742ili;
        }
        m9699iiIiiL();
        this.f14796LlLiLL.ILI1Ll(this);
        this.f14796LlLiLL.f14982iI1iI = i1iiii.mo9491L11I();
        int iMo9493lLi1LL = i1iiii.mo9493lLi1LL();
        if (iMo9493lLi1LL == 0) {
            this.f14796LlLiLL.f14976ILLIi = true;
        } else if (iMo9493lLi1LL == 1) {
            this.f14796LlLiLL.f14974I1L11L = false;
        } else {
            if (iMo9493lLi1LL != 2) {
                throw new IllegalArgumentException("Illegal argument for tagSyntax: " + iMo9493lLi1LL);
            }
            this.f14796LlLiLL.f14974I1L11L = true;
        }
        this.f14796LlLiLL.f29751i1 = i1iiii.mo9492lIiI();
        int iIlil = i1iiii.Ilil();
        switch (iIlil) {
            case 10:
            case 11:
            case 12:
                C3333lL1 c3333lL12 = this.f14796LlLiLL;
                c3333lL12.f14986ili11 = iIlil;
                c3333lL12.f14979LIl = iIlil;
                this.f14808 = i1iiii.ILil();
                if (z) {
                    IIiI.m9928Ll1(template, this.f14797iI1iI);
                    IIiI.m9931lIiI(template, this.f14804lliiI1);
                    return;
                }
                return;
            default:
                throw new IllegalArgumentException("Illegal argument for namingConvention: " + iIlil);
        }
    }

    public static C3333lL1 III(Reader reader, i1iIiI i1iiii) {
        I1iIi i1iIi = new I1iIi(reader, 1, 1);
        i1iIi.m9464lIiI(i1iiii.I1I());
        return new C3333lL1(i1iIi);
    }

    public static void Ll11() {
        f147881 = new int[]{0, 0, -536870912, -536870912, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, C.ENCODING_PCM_32BIT_BIG_ENDIAN, 0, -536870912, 0, 0, 0, Integer.MIN_VALUE, Integer.MIN_VALUE, C.ENCODING_PCM_32BIT_BIG_ENDIAN, Integer.MIN_VALUE, 0, 0, 0, -536870912, 1310720, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -536870912, 0, 24, 0, 0, 6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -536870912, 0, -536870912, -536870912, 0, -536870912, 0, 0, 0, 0, 32768, 1, 32768, 1, 1, 0, 1406, 229376, 229376, 0, 0, 2065790, 2065790, 2065790, 2065790, 2065790, 2064384, 2064384, 32768, 32768, 32768, 0, 12288, 0, 0, 2064384, 229376, 2064384};
    }

    public static void ilii() {
        f14787iILiiLl = new int[]{392, 392, 15, 50331663, 0, 50331648, 50331648, 1677721600, RendererCapabilities.AUDIO_OFFLOAD_SUPPORT_MASK, 7864320, 96, 112, 112, 6, 0, 0, 50331663, 0, 0, 0, 7864321, 209190913, 0, 1, 0, 0, 0, 50331663, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 50331663, 0, 0, 0, 0, 0, 0, 0, 127488, 393216, 520704, 0, 127488, 393216, 520704, 0, 0, 0, 520704, 0, 0, 0, 0, 0, 268435456, 512, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 50331663, 0, 50331663, 50331663, 0, 50331663, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    }

    /* JADX INFO: renamed from: i丨li丨, reason: contains not printable characters */
    public static void m9628ili() {
        f14785iI1LI = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194304, ViewUtils.EDGE_TO_EDGE_FLAGS, 0, 0, 4194304, 0, 128, 0, 0, 0, 0, 33554432, 67108864, 0, -268435456, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 14336, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 49152, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 6, 0, 0, 0, 6, 0, 0, 0, 0, 0, -8388593, 0, 0, 0, 0, -8388593, -8388593, -8388593, -8388593, -8388593, 0, 0, 6, 6, 0, 0, 0, 0, 0, 0, 0, 0};
    }

    /* JADX INFO: renamed from: 丨1ILLL1, reason: contains not printable characters */
    public static void m96291ILLL1() {
        f14786i1I1I1l = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 512, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 67108864, 33554432, 0, 0, 458752, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 6291456, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32768, 0, 32768, 32768, 0, -33472, 0, 0, 0, 0, -33472, -33472, -33472, -33472, -33472, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    }

    /* JADX INFO: renamed from: 丨l丨l, reason: contains not printable characters */
    public static void m9630ll() {
        f29613ILI1Ll = new int[]{33554594, 33554594, 17056, 17058, 2, 0, 0, 0, 0, 12582912, 0, 0, 0, 0, 16384, 33554434, 17058, 4, 16384, 16512, 14336, 30720, 0, 0, 20, 4, 20, 17058, 0, 8, 0, 0, 0, 4, 4096, 0, 4, 0, 8192, 17058, 8192, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 0, 0, 0, 2048, 2048, 0, 1050624, 8, 16384, 0, 128, 16384, 0, 0, 4, 256, 0, 16777216, 16777216, 16777220, 16777216, 16777216, 16793600, 8, 3145728, 256, 16384, 17062, 4, 17058, 17062, 4, 17058, 0, 8, 16384, 3145728, 0, 0, 0, 0, 0, 3145728, 0, 0, 0, 1006632960, 1006632960, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16384, 0, 4, 16384, 0, 0, 0};
    }

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public final boolean m9631I11IIi(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ m9646IILLI();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(16, i);
        }
    }

    public final LlLl111l I11li1() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(70);
        if ((this.f14804lliiI1 instanceof i1IlIiLI) && this.f14797iI1iI) {
            throw new ParseException("Using the \"escape\" directive (legacy escaping) is not allowed when auto-escaping is on with a markup output format (" + this.f14804lliiI1.ILil() + "), to avoid confusion and double-escaping mistakes.", this.f14802ill, ll1111iVarM9743lI);
        }
        ll1111i ll1111iVarM9743lI2 = m9743lI(142);
        m9743lI(140);
        ii111i ii111iVarI11L = I11L();
        m9743lI(148);
        LlLl111l llLl111l = new LlLl111l(ll1111iVarM9743lI2.f14876lliiI1, ii111iVarI11L, m9723ILI(ii111iVarI11L));
        this.f14794LIl.addFirst(llLl111l);
        llLl111l.IIi1II(m9633IIiI());
        this.f14794LIl.removeFirst();
        llLl111l.m9607I(this.f14802ill, ll1111iVarM9743lI, m9743lI(71));
        return llLl111l;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final freemarker.core.LLil1iI I1I() throws freemarker.core.ParseException {
        /*
            Method dump skipped, instruction units count: 920
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3285iLiiI.I1I():freemarker.core.LL丨il1iI");
    }

    public final ReturnInstruction I1IILIIL() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        ii111i ii111iVarI11L;
        ll1111i ll1111iVarM9763;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 26) {
            ll1111iVarM9743lI = m9743lI(26);
            ii111iVarI11L = I11L();
            ll1111iVarM9763 = m9763();
        } else {
            if (iM9700il != 57) {
                this.f29626l1Lll[42] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(57);
            ii111iVarI11L = null;
            ll1111iVarM9763 = ll1111iVarM9743lI;
        }
        if (this.f29622i1) {
            if (ii111iVarI11L != null) {
                throw new ParseException("A macro cannot return a value", this.f14802ill, ll1111iVarM9743lI);
            }
        } else if (this.f14801ili11) {
            if (ii111iVarI11L == null) {
                throw new ParseException("A function must return a value", this.f14802ill, ll1111iVarM9743lI);
            }
        } else if (ii111iVarI11L == null) {
            throw new ParseException("A return instruction can only occur inside a macro or function", this.f14802ill, ll1111iVarM9743lI);
        }
        ReturnInstruction returnInstruction = new ReturnInstruction(ii111iVarI11L);
        returnInstruction.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9763);
        return returnInstruction;
    }

    public final boolean I1LilL() {
        return m97541lIii(129);
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LlIILI m9632I1L11L() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(31);
        int i = this.f29619LLL;
        this.f29619LLL = 20;
        m9699iiIiiL();
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        ll1111i ll1111iVarM9743lI2 = m9743lI(50);
        LlIILI llIILI = new LlIILI(c3330lilliM9633IIiI);
        llIILI.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI2);
        this.f29619LLL = i;
        m9699iiIiiL();
        return llIILI;
    }

    public final boolean I1i1LL1() {
        return m97541lIii(121);
    }

    public final void II(int i, int i2) {
        if (i2 >= 100) {
            return;
        }
        int i3 = this.f29618LL;
        if (i2 == i3 + 1) {
            int[] iArr = this.f29621Liil1L1l;
            this.f29618LL = i3 + 1;
            iArr[i3] = i;
            return;
        }
        if (i3 != 0) {
            this.f29617LI11 = new int[i3];
            for (int i4 = 0; i4 < this.f29618LL; i4++) {
                this.f29617LI11[i4] = this.f29621Liil1L1l[i4];
            }
            Iterator it = this.f14798iIl1il.iterator();
            loop1: while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int[] iArr2 = (int[]) it.next();
                if (iArr2.length == this.f29617LI11.length) {
                    int i5 = 0;
                    while (true) {
                        int[] iArr3 = this.f29617LI11;
                        if (i5 >= iArr3.length) {
                            this.f14798iIl1il.add(iArr3);
                            break loop1;
                        } else if (iArr2[i5] != iArr3[i5]) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            }
            if (i2 != 0) {
                int[] iArr4 = this.f29621Liil1L1l;
                this.f29618LL = i2;
                iArr4[i2 - 1] = i;
            }
        }
    }

    public final boolean IIi1II(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ I1Iili1();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(9, i);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:282)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:65)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final freemarker.core.C3330lilli m9633IIiI() throws freemarker.core.ParseException {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3285iLiiI.m9633IIiI():freemarker.core.丨li丨lli");
    }

    public final boolean IIllLll1() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m97541lIii(151)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(118)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(150)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(117)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(116)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(116)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m97541lIii(115);
    }

    public final boolean IL1(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ m9728L1();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(7, i);
        }
    }

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public final boolean m9635IL11L(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ Ii11i();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(12, i);
        }
    }

    public final LLil1iI ILI1Ll() throws ParseException {
        ArrayList arrayListM9686iiIIi11;
        HashMap mapLLL;
        int i;
        C3330lilli c3330lilli;
        ll1111i ll1111iVarM9743lI;
        List list;
        ll1111i ll1111iVarM9743lI2 = m9743lI(74);
        ii111i ii111iVarI11L = I11L();
        ArrayList arrayList = null;
        ii111i ii111iVar = ((ii111iVarI11L instanceof Ii1I1LlI) || ((ii111iVarI11L instanceof II1LL) && ((II1LL) ii111iVarI11L).lI1I1())) ? ii111iVarI11L : null;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il != 152) {
            this.f29626l1Lll[68] = this.f29627lL;
        } else {
            m9743lI(152);
        }
        if (L1li1(Integer.MAX_VALUE)) {
            mapLLL = LLL();
            arrayListM9686iiIIi11 = null;
        } else {
            arrayListM9686iiIIi11 = m9686iiIIi11();
            mapLLL = null;
        }
        int iM9700il2 = this.f14799iILilI;
        if (iM9700il2 == -1) {
            iM9700il2 = m9700il();
        }
        if (iM9700il2 != 131) {
            this.f29626l1Lll[74] = this.f29627lL;
        } else {
            m9743lI(131);
            arrayList = new ArrayList(4);
            int iM9700il3 = this.f14799iILilI;
            if (iM9700il3 == -1) {
                iM9700il3 = m9700il();
            }
            if (iM9700il3 == 142 || iM9700il3 == 152) {
                int iM9700il4 = this.f14799iILilI;
                if (iM9700il4 == -1) {
                    iM9700il4 = m9700il();
                }
                if (iM9700il4 != 152) {
                    this.f29626l1Lll[69] = this.f29627lL;
                } else {
                    m9743lI(152);
                }
                arrayList.add(m9743lI(142).f14876lliiI1);
                while (true) {
                    int iM9700il5 = this.f14799iILilI;
                    if (iM9700il5 == -1) {
                        iM9700il5 = m9700il();
                    }
                    if (iM9700il5 != 130 && iM9700il5 != 152) {
                        break;
                    }
                    int iM9700il6 = this.f14799iILilI;
                    if (iM9700il6 == -1) {
                        iM9700il6 = m9700il();
                    }
                    if (iM9700il6 != 152) {
                        this.f29626l1Lll[71] = this.f29627lL;
                    } else {
                        m9743lI(152);
                    }
                    m9743lI(130);
                    int iM9700il7 = this.f14799iILilI;
                    if (iM9700il7 == -1) {
                        iM9700il7 = m9700il();
                    }
                    if (iM9700il7 != 152) {
                        this.f29626l1Lll[72] = this.f29627lL;
                    } else {
                        m9743lI(152);
                    }
                    arrayList.add(m9743lI(142).f14876lliiI1);
                }
                this.f29626l1Lll[70] = this.f29627lL;
            } else {
                this.f29626l1Lll[73] = this.f29627lL;
            }
        }
        int iM9700il8 = this.f14799iILilI;
        if (iM9700il8 == -1) {
            iM9700il8 = m9700il();
        }
        if (iM9700il8 == 148) {
            m9743lI(148);
            if (arrayList == null || (list = this.f14791ILLIi) == null || list.isEmpty()) {
                i = 0;
            } else {
                int size = this.f14791ILLIi.size();
                int size2 = arrayList.size();
                i = 0;
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = (String) arrayList.get(i2);
                    int i3 = size - 1;
                    while (true) {
                        if (i3 >= 0) {
                            IL il2 = (IL) this.f14791ILLIi.get(i3);
                            if (il2.f29632IL1Iii == null || !il2.f29632IL1Iii.equals(str)) {
                                i3--;
                            } else if (il2.f29631I1I != 3) {
                                IL ilM9644I1L = m9644I1L();
                                ilM9644I1L.f29632IL1Iii = str;
                                ilM9644I1L.f29631I1I = 3;
                                i++;
                            }
                        }
                    }
                }
            }
            C3330lilli c3330lilliM9633IIiI = m9633IIiI();
            ll1111i ll1111iVarM9743lI3 = m9743lI(75);
            for (int i4 = 0; i4 < i; i4++) {
                m9710liIlil();
            }
            String strTrim = ll1111iVarM9743lI3.f14876lliiI1.substring(3, r10.length() - 1).trim();
            if (strTrim.length() > 0) {
                if (ii111iVar == null) {
                    throw new ParseException("Expecting </@>", this.f14802ill, ll1111iVarM9743lI3);
                }
                String strMo9438L111 = ii111iVar.mo9438L111();
                if (!strTrim.equals(strMo9438L111)) {
                    throw new ParseException("Expecting </@> or </@" + strMo9438L111 + ">", this.f14802ill, ll1111iVarM9743lI3);
                }
            }
            c3330lilli = c3330lilliM9633IIiI;
            ll1111iVarM9743lI = ll1111iVarM9743lI3;
        } else {
            if (iM9700il8 != 149) {
                this.f29626l1Lll[75] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(149);
            c3330lilli = C3330lilli.f29728I1I;
        }
        l1i l1iVar = arrayListM9686iiIIi11 != null ? new l1i(ii111iVarI11L, arrayListM9686iiIIi11, c3330lilli, arrayList) : new l1i(ii111iVarI11L, mapLLL, c3330lilli, arrayList);
        l1iVar.m9607I(this.f14802ill, ll1111iVarM9743lI2, ll1111iVarM9743lI);
        return l1iVar;
    }

    public final void ILIIiI(ii111i ii111iVar, String str) throws ParseException {
        if (ii111iVar instanceof C3294liIi) {
            throw new ParseException("Found hash literal: " + ii111iVar.mo9438L111() + ". Expecting " + str, ii111iVar);
        }
    }

    public final LLil1iI ILL() throws ParseException {
        ArrayList arrayListM9686iiIIi11;
        HashMap mapLLL;
        ll1111i ll1111iVarM9743lI = m9743lI(27);
        ll1111i ll1111iVarM9743lI2 = m9743lI(142);
        Ii1I1LlI ii1I1LlI = new Ii1I1LlI(ll1111iVarM9743lI2.f14876lliiI1);
        ii1I1LlI.m9607I(this.f14802ill, ll1111iVarM9743lI2, ll1111iVarM9743lI2);
        if (L1ii1(Integer.MAX_VALUE)) {
            mapLLL = LLL();
            arrayListM9686iiIIi11 = null;
        } else {
            if (m9635IL11L(Integer.MAX_VALUE)) {
                m9743lI(135);
            }
            arrayListM9686iiIIi11 = m9686iiIIi11();
            int iM9700il = this.f14799iILilI;
            if (iM9700il == -1) {
                iM9700il = m9700il();
            }
            if (iM9700il != 136) {
                this.f29626l1Lll[76] = this.f29627lL;
            } else {
                m9743lI(136);
            }
            mapLLL = null;
        }
        ll1111i ll1111iVarM9763 = m9763();
        l1i l1iVar = arrayListM9686iiIIi11 != null ? new l1i(ii1I1LlI, arrayListM9686iiIIi11, C3330lilli.f29728I1I, (List) null) : new l1i(ii1I1LlI, mapLLL, C3330lilli.f29728I1I, (List) null);
        l1iVar.f14818ili11 = true;
        l1iVar.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9763);
        return l1iVar;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final ii1IlLLL m9636ILLIi() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(72);
        if (this.f14794LIl.isEmpty()) {
            throw new ParseException("#noescape with no matching #escape encountered.", this.f14802ill, ll1111iVarM9743lI);
        }
        Object objRemoveFirst = this.f14794LIl.removeFirst();
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        ll1111i ll1111iVarM9743lI2 = m9743lI(73);
        this.f14794LIl.addFirst(objRemoveFirst);
        ii1IlLLL ii1illll = new ii1IlLLL(c3330lilliM9633IIiI);
        ii1illll.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI2);
        return ii1illll;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final C33351 m9637ILl() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(32);
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        ll1111i ll1111iVarM9743lI2 = m9743lI(51);
        C33351 c33351 = new C33351(c3330lilliM9633IIiI);
        c33351.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI2);
        return c33351;
    }

    public final boolean Ii() {
        ll1111i ll1111iVar = this.f29614I1;
        if (m97541lIii(130)) {
            this.f29614I1 = ll1111iVar;
        }
        ll1111i ll1111iVar2 = this.f29614I1;
        if (m97541lIii(142)) {
            this.f29614I1 = ll1111iVar2;
            if (m97541lIii(93)) {
                return true;
            }
        }
        ll1111i ll1111iVar3 = this.f29614I1;
        if (!m97541lIii(105)) {
            return false;
        }
        this.f29614I1 = ll1111iVar3;
        if (!m97541lIii(108)) {
            return false;
        }
        this.f29614I1 = ll1111iVar3;
        if (!m97541lIii(109)) {
            return false;
        }
        this.f29614I1 = ll1111iVar3;
        if (!m97541lIii(110)) {
            return false;
        }
        this.f29614I1 = ll1111iVar3;
        if (!m97541lIii(111)) {
            return false;
        }
        this.f29614I1 = ll1111iVar3;
        if (!m97541lIii(112)) {
            return false;
        }
        this.f29614I1 = ll1111iVar3;
        if (!m97541lIii(113)) {
            return false;
        }
        this.f29614I1 = ll1111iVar3;
        return m97541lIii(114);
    }

    public final boolean Ii11i() {
        return m97541lIii(135);
    }

    public final boolean Ii1I1LlI() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m97541lIii(82)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m97541lIii(84);
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public final boolean m9638IiL() {
        return m97541lIii(122);
    }

    /* JADX INFO: renamed from: Ii丨丨Li, reason: contains not printable characters */
    public final boolean m9639IiLi() {
        return m97541lIii(121);
    }

    public final boolean IlLLII1I() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m97541lIii(122)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(125)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m97541lIii(126);
    }

    public final boolean Ilii() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m97541lIii(153)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m9761l1L();
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final ii111i m9643I() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(135);
        ii111i ii111iVarI11L = I11L();
        ll1111i ll1111iVarM9743lI2 = m9743lI(136);
        C3312II c3312ii = new C3312II(ii111iVarI11L);
        c3312ii.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI2);
        return c3312ii;
    }

    /* JADX INFO: renamed from: I丨1L, reason: contains not printable characters */
    public final IL m9644I1L() {
        if (this.f14791ILLIi == null) {
            this.f14791ILLIi = new ArrayList(4);
        }
        IL il2 = new IL();
        this.f14791ILLIi.add(il2);
        return il2;
    }

    /* JADX INFO: renamed from: I丨1丨丨丨ii, reason: contains not printable characters */
    public final boolean m9645I1ii() {
        return m97541lIii(135) || m9664LilI() || m97541lIii(136);
    }

    /* JADX INFO: renamed from: I丨ILLI, reason: contains not printable characters */
    public final boolean m9646IILLI() {
        ll1111i ll1111iVar = this.f29614I1;
        if (m97541lIii(79)) {
            this.f29614I1 = ll1111iVar;
        }
        ll1111i ll1111iVar2 = this.f29614I1;
        if (!m97541lIii(77)) {
            return false;
        }
        this.f29614I1 = ll1111iVar2;
        return m97541lIii(76);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final LLil1iI m9647IIi() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        ll1111i ll1111iVarM9743lI2;
        LiiLI liiLIIIi1;
        ll1111i ll1111iVarM9743lI3 = m9743lI(10);
        ii111i ii111iVarI11L = I11L();
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il != 140) {
            this.f29626l1Lll[34] = this.f29627lL;
            ll1111iVarM9743lI2 = null;
            ll1111iVarM9743lI = null;
        } else {
            m9743lI(140);
            ll1111iVarM9743lI = m9743lI(142);
            int iM9700il2 = this.f14799iILilI;
            if (iM9700il2 == -1) {
                iM9700il2 = m9700il();
            }
            if (iM9700il2 != 130) {
                this.f29626l1Lll[33] = this.f29627lL;
                ll1111iVarM9743lI2 = null;
            } else {
                m9743lI(130);
                ll1111iVarM9743lI2 = m9743lI(142);
            }
        }
        m9743lI(148);
        IL ilM9644I1L = m9644I1L();
        if (ll1111iVarM9743lI != null) {
            ilM9644I1L.f29632IL1Iii = ll1111iVarM9743lI.f14876lliiI1;
            this.f14805li11++;
            this.f29624iIilII1++;
            if (ll1111iVarM9743lI2 != null) {
                ilM9644I1L.f29633ILil = ll1111iVarM9743lI2.f14876lliiI1;
                ilM9644I1L.f14810IL = true;
                if (ilM9644I1L.f29633ILil.equals(ilM9644I1L.f29632IL1Iii)) {
                    throw new ParseException("The key and value loop variable names must differ, but both were: " + ilM9644I1L.f29632IL1Iii, this.f14802ill, ll1111iVarM9743lI3);
                }
            }
        }
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        if (ll1111iVarM9743lI != null) {
            this.f14805li11--;
            this.f29624iIilII1--;
        } else if (ilM9644I1L.f29631I1I != 2) {
            throw new ParseException("#list must have either \"as loopVar\" parameter or nested #items that belongs to it.", this.f14802ill, ll1111iVarM9743lI3);
        }
        m9710liIlil();
        int iM9700il3 = this.f14799iILilI;
        if (iM9700il3 == -1) {
            iM9700il3 = m9700il();
        }
        if (iM9700il3 != 54) {
            this.f29626l1Lll[35] = this.f29627lL;
            liiLIIIi1 = null;
        } else {
            liiLIIIi1 = iIi1();
        }
        ll1111i ll1111iVarM9743lI4 = m9743lI(37);
        ll1111i ll1111iVar = ll1111iVarM9743lI2;
        C3314L1 c3314l1 = new C3314L1(ii111iVarI11L, ll1111iVarM9743lI != null ? ll1111iVarM9743lI.f14876lliiI1 : null, ll1111iVar != null ? ll1111iVar.f14876lliiI1 : null, c3330lilliM9633IIiI, ilM9644I1L.f14810IL, false);
        c3314l1.m9607I(this.f14802ill, ll1111iVarM9743lI3, ll1111iVarM9743lI4);
        if (liiLIIIi1 == null) {
            return c3314l1;
        }
        III iii2 = new III(c3314l1, liiLIIIi1);
        iii2.m9607I(this.f14802ill, ll1111iVarM9743lI3, ll1111iVarM9743lI4);
        return iii2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ii111i m9648IL() throws ParseException {
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 133) {
            return m9658LIll();
        }
        if (iM9700il == 135) {
            return m9643I();
        }
        if (iM9700il == 137) {
            return m9708lIII();
        }
        if (iM9700il == 142) {
            return m9653L111();
        }
        switch (iM9700il) {
            case 93:
            case 94:
                return LiL1(true);
            case 95:
            case 96:
                return m9681iILLL1();
            case 97:
            case 98:
                return i1();
            case 99:
                return m9741il();
            default:
                this.f29626l1Lll[2] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final llL1ii m9649IiL() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(55);
        if (this.f14805li11 >= 1) {
            llL1ii lll1ii = new llL1ii();
            lll1ii.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI);
            return lll1ii;
        }
        throw new ParseException(ll1111iVarM9743lI.f14876lliiI1 + " must be nested inside a directive that supports it:  #list with \"as\", #items, #switch (or the deprecated " + lLIL1() + ")", this.f14802ill, ll1111iVarM9743lI);
    }

    /* JADX INFO: renamed from: L11Li丨, reason: contains not printable characters */
    public final void m9651L11Li(ii111i ii111iVar, String str) throws ParseException {
        if (ii111iVar instanceof l11IL) {
            throw new ParseException("Found number literal: " + ii111iVar.mo9438L111() + ". Expecting " + str, ii111iVar);
        }
    }

    public final boolean L11LlL() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!I1i()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m9714llL1()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!I1II()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m9713lilI1()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m9634II1LL()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m9677iIi();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LLIl11l m9652L11() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        boolean z;
        ?? r12;
        ?? r7;
        ll1111i ll1111iVarM9743lI2;
        ii111i ii111iVarI11L;
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        int iM9700il = this.f14799iILilI;
        int i = -1;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        ?? r8 = 0;
        if (iM9700il == 21) {
            ll1111iVarM9743lI = m9743lI(21);
            z = true;
        } else {
            if (iM9700il != 22) {
                this.f29626l1Lll[60] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(22);
            z = false;
        }
        ll1111i ll1111iVar = ll1111iVarM9743lI;
        if (this.f29622i1 || this.f14801ili11) {
            throw new ParseException("Macro or function definitions can't be nested into each other.", this.f14802ill, ll1111iVar);
        }
        if (z) {
            this.f14801ili11 = true;
        } else {
            this.f29622i1 = true;
        }
        ii111i ii111iVarM9758LLlI1 = m9758LLlI1();
        String asString = ii111iVarM9758LLlI1 instanceof LLLlI11 ? ((LLLlI11) ii111iVarM9758LLlI1).getAsString() : ((Ii1I1LlI) ii111iVarM9758LLlI1).LIlLi();
        int iM9700il2 = this.f14799iILilI;
        if (iM9700il2 == -1) {
            iM9700il2 = m9700il();
        }
        if (iM9700il2 != 135) {
            this.f29626l1Lll[61] = this.f29627lL;
        } else {
            m9743lI(135);
        }
        boolean z2 = false;
        boolean z3 = false;
        String str = null;
        while (true) {
            int iM9700il3 = this.f14799iILilI;
            if (iM9700il3 == i) {
                iM9700il3 = m9700il();
            }
            if (iM9700il3 != 142) {
                this.f29626l1Lll[62] = this.f29627lL;
                int iM9700il4 = this.f14799iILilI;
                if (iM9700il4 == i) {
                    iM9700il4 = m9700il();
                }
                if (iM9700il4 != 136) {
                    this.f29626l1Lll[66] = this.f29627lL;
                } else {
                    m9743lI(136);
                }
                m9743lI(148);
                List list = this.f14791ILLIi;
                this.f14791ILLIi = null;
                int i2 = this.f14790IIiI;
                int i3 = IIiI.f15070lLi1LL;
                if (i2 >= i3) {
                    int i4 = this.f14805li11;
                    int i5 = this.f29624iIilII1;
                    this.f14805li11 = r8;
                    this.f29624iIilII1 = r8;
                    r7 = i4;
                    r12 = i5;
                } else {
                    ?? r72 = r8;
                    r12 = r72;
                    r7 = r72;
                }
                C3330lilli c3330lilliM9633IIiI = m9633IIiI();
                int iM9700il5 = this.f14799iILilI;
                if (iM9700il5 == i) {
                    iM9700il5 = m9700il();
                }
                if (iM9700il5 == 46) {
                    ll1111iVarM9743lI2 = m9743lI(46);
                    if (!z) {
                        throw new ParseException("Expected macro end tag here.", this.f14802ill, ll1111iVarM9743lI2);
                    }
                } else {
                    if (iM9700il5 != 47) {
                        this.f29626l1Lll[67] = this.f29627lL;
                        m9743lI(i);
                        throw new ParseException();
                    }
                    ll1111iVarM9743lI2 = m9743lI(47);
                    if (z) {
                        throw new ParseException("Expected function end tag here.", this.f14802ill, ll1111iVarM9743lI2);
                    }
                }
                ll1111i ll1111iVar2 = ll1111iVarM9743lI2;
                this.f14791ILLIi = list;
                if (this.f14790IIiI >= i3) {
                    this.f14805li11 = r7;
                    this.f29624iIilII1 = r12;
                }
                this.f14801ili11 = r8;
                this.f29622i1 = r8;
                LLIl11l lLIl11l = new LLIl11l(asString, arrayList, map, str, z, c3330lilliM9633IIiI);
                lLIl11l.m9607I(this.f14802ill, ll1111iVar, ll1111iVar2);
                this.f14802ill.m9949ii1(lLIl11l);
                return lLIl11l;
            }
            ll1111i ll1111iVarM9743lI3 = m9743lI(142);
            int iM9700il6 = this.f14799iILilI;
            if (iM9700il6 == i) {
                iM9700il6 = m9700il();
            }
            if (iM9700il6 != 124) {
                this.f29626l1Lll[63] = this.f29627lL;
            } else {
                m9743lI(124);
                z2 = true;
            }
            int iM9700il7 = this.f14799iILilI;
            if (iM9700il7 == i) {
                iM9700il7 = m9700il();
            }
            if (iM9700il7 != 105) {
                this.f29626l1Lll[64] = this.f29627lL;
                ii111iVarI11L = null;
            } else {
                m9743lI(105);
                ii111iVarI11L = I11L();
                arrayList2.add(ll1111iVarM9743lI3.f14876lliiI1);
                z3 = true;
            }
            int iM9700il8 = this.f14799iILilI;
            if (iM9700il8 == i) {
                iM9700il8 = m9700il();
            }
            if (iM9700il8 != 130) {
                this.f29626l1Lll[65] = this.f29627lL;
            } else {
                m9743lI(130);
            }
            if (str != null) {
                throw new ParseException("There may only be one \"catch-all\" parameter in a macro declaration, and it must be the last parameter.", this.f14802ill, ll1111iVarM9743lI3);
            }
            if (!z2) {
                arrayList.add(ll1111iVarM9743lI3.f14876lliiI1);
                if (z3 && ii111iVarI11L == null) {
                    throw new ParseException("In a macro declaration, parameters without a default value must all occur before the parameters with default values.", this.f14802ill, ll1111iVarM9743lI3);
                }
                map.put(ll1111iVarM9743lI3.f14876lliiI1, ii111iVarI11L);
            } else {
                if (ii111iVarI11L != null) {
                    throw new ParseException("\"Catch-all\" macro parameter may not have a default value.", this.f14802ill, ll1111iVarM9743lI3);
                }
                str = ll1111iVarM9743lI3.f14876lliiI1;
            }
            i = -1;
            r8 = 0;
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final Ii1I1LlI m9653L111() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(142);
        Ii1I1LlI ii1I1LlI = new Ii1I1LlI(ll1111iVarM9743lI.f14876lliiI1);
        ii1I1LlI.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI);
        return ii1I1LlI;
    }

    public final boolean L1ii1(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ i1iI();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(13, i);
        }
    }

    public final boolean L1li1(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ m9670L();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(11, i);
        }
    }

    public final boolean LI1() {
        return m97541lIii(128) || m9676iIL();
    }

    public final IlLlL LI11() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        ii111i ii111iVarI11L;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 25) {
            ll1111iVarM9743lI = m9743lI(25);
            ii111iVarI11L = I11L();
            m9763();
        } else {
            if (iM9700il != 58) {
                this.f29626l1Lll[43] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(58);
            ii111iVarI11L = null;
        }
        IlLlL ilLlL2 = new IlLlL(ii111iVarI11L);
        ilLlL2.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI);
        return ilLlL2;
    }

    public final liliiL1 LII() throws ParseException {
        LLil1iI lLil1iIM9707lIiI;
        liliiL1 liliil1 = new liliiL1();
        LLil1iI lLil1iI = null;
        while (true) {
            int iM9700il = this.f14799iILilI;
            if (iM9700il == -1) {
                iM9700il = m9700il();
            }
            if (iM9700il == 33 || iM9700il == 34) {
                lLil1iIM9707lIiI = m9707lIiI();
            } else {
                if (iM9700il != 79) {
                    this.f29626l1Lll[106] = this.f29627lL;
                    m9743lI(-1);
                    throw new ParseException();
                }
                lLil1iIM9707lIiI = LIlLi();
            }
            if (lLil1iIM9707lIiI != null) {
                if (lLil1iI == null) {
                    lLil1iI = lLil1iIM9707lIiI;
                }
                liliil1.I1IILIIL(lLil1iIM9707lIiI);
            }
            int iM9700il2 = this.f14799iILilI;
            if (iM9700il2 == -1) {
                iM9700il2 = m9700il();
            }
            if (iM9700il2 != 33 && iM9700il2 != 34 && iM9700il2 != 79) {
                this.f29626l1Lll[107] = this.f29627lL;
                if (lLil1iI == null || (this.f14808 && !this.f14795LlIl && liliil1.LI11() == 1 && (liliil1.m9534i11LL(0) instanceof C3324il1))) {
                    return null;
                }
                liliil1.m9612ili11(this.f14802ill, lLil1iI, lLil1iIM9707lIiI);
                return liliil1;
            }
        }
    }

    public final boolean LIIIiI() {
        return m97541lIii(125);
    }

    /* JADX INFO: renamed from: LIIl丨丨L, reason: contains not printable characters */
    public final boolean m9655LIIlL() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m9695i1lL1l()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return false;
    }

    public final void LIii(int i, int i2) {
        ILil iLil = this.f29615I1IILIIL[i];
        while (true) {
            if (iLil.f29629IL1Iii <= this.f29627lL) {
                break;
            }
            ILil iLil2 = iLil.f14809IL;
            if (iLil2 == null) {
                ILil iLil3 = new ILil();
                iLil.f14809IL = iLil3;
                iLil = iLil3;
                break;
            }
            iLil = iLil2;
        }
        iLil.f29629IL1Iii = (this.f29627lL + i2) - this.f29616L1iI1;
        iLil.f29630ILil = this.f14792I;
        iLil.f29628I1I = i2;
    }

    public final boolean LIiiILi() {
        return m97541lIii(135) || llIl() || m97541lIii(136);
    }

    public final boolean LIlIlIL() {
        ll1111i ll1111iVar = this.f29614I1;
        if (m9638IiL()) {
            this.f29614I1 = ll1111iVar;
            if (LIIIiI()) {
                this.f29614I1 = ll1111iVar;
                if (l1ILIl()) {
                    return true;
                }
            }
        }
        return l1L();
    }

    public final C3324il1 LIlLi() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(79);
        if (this.f14793L11 && this.f29623iI == 1 && !this.f14795LlIl) {
            return null;
        }
        C3324il1 c3324il1 = new C3324il1(ll1111iVarM9743lI.f14876lliiI1, false);
        c3324il1.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI);
        return c3324il1;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final iiIiiL m9658LIll() throws ParseException {
        new ArrayList();
        ll1111i ll1111iVarM9743lI = m9743lI(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE);
        ArrayList arrayListM9686iiIIi11 = m9686iiIIi11();
        ll1111i ll1111iVarM9743lI2 = m9743lI(134);
        iiIiiL iiiiil = new iiIiiL(arrayListM9686iiIIi11);
        iiiiil.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI2);
        return iiiiil;
    }

    public final C3336ILI LL() throws ParseException {
        liliiL1 liliil1LII;
        ll1111i ll1111iVarM9743lI = m9743lI(14);
        ii111i ii111iVarI11L = I11L();
        m9743lI(148);
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 33 || iM9700il == 34 || iM9700il == 79) {
            liliil1LII = LII();
        } else {
            this.f29626l1Lll[88] = this.f29627lL;
            liliil1LII = null;
        }
        this.f14805li11++;
        C3336ILI c3336ili = new C3336ILI(ii111iVarI11L, liliil1LII);
        int iM9700il2 = this.f14799iILilI;
        if (iM9700il2 == -1) {
            iM9700il2 = m9700il();
        }
        if (iM9700il2 == 15 || iM9700il2 == 64) {
            boolean z = false;
            while (true) {
                Li1iLi li1iLiM9669Ll1 = m9669Ll1();
                if (li1iLiM9669Ll1.f14673ILLIi == null) {
                    if (z) {
                        throw new ParseException("You can only have one default case in a switch statement", this.f14802ill, ll1111iVarM9743lI);
                    }
                    z = true;
                }
                c3336ili.m9897iliiL(li1iLiM9669Ll1);
                int iM9700il3 = this.f14799iILilI;
                if (iM9700il3 == -1) {
                    iM9700il3 = m9700il();
                }
                if (iM9700il3 != 15 && iM9700il3 != 64) {
                    this.f29626l1Lll[89] = this.f29627lL;
                    int iM9700il4 = this.f14799iILilI;
                    if (iM9700il4 == -1) {
                        iM9700il4 = m9700il();
                    }
                    if (iM9700il4 != 79) {
                        this.f29626l1Lll[90] = this.f29627lL;
                    } else {
                        m9743lI(79);
                    }
                }
            }
        } else {
            this.f29626l1Lll[91] = this.f29627lL;
        }
        ll1111i ll1111iVarM9743lI2 = m9743lI(53);
        this.f14805li11--;
        c3336ili.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI2);
        return c3336ili;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LL1IL() throws ParseException {
        String asString;
        String str;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il != 79) {
            this.f29626l1Lll[108] = this.f29627lL;
        } else {
            m9743lI(79);
        }
        int iM9700il2 = this.f14799iILilI;
        if (iM9700il2 == -1) {
            iM9700il2 = m9700il();
        }
        if (iM9700il2 != 76) {
            if (iM9700il2 == 77) {
                m9743lI(77);
                return;
            } else {
                this.f29626l1Lll[110] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
        }
        m9743lI(76);
        String str2 = null;
        ll1111i ll1111iVar = null;
        while (true) {
            int iM9700il3 = this.f14799iILilI;
            if (iM9700il3 == -1) {
                iM9700il3 = m9700il();
            }
            if (iM9700il3 != 142) {
                this.f29626l1Lll[109] = this.f29627lL;
                if (ll1111iVar != null) {
                    m9687iil1(ll1111iVar);
                }
                m9763();
                return;
            }
            ll1111i ll1111iVarM9743lI = m9743lI(142);
            m9743lI(105);
            ii111i ii111iVarI11L = I11L();
            this.f14796LlLiLL.Ilil(ll1111iVarM9743lI);
            String str3 = ll1111iVarM9743lI.f14876lliiI1;
            try {
                L111 l111M9833i11LL = ii111iVarI11L.m9833i11LL(null);
                if (l111M9833i11LL instanceof LIll) {
                    try {
                        asString = ((LIll) ii111iVarI11L).getAsString();
                    } catch (TemplateModelException unused) {
                        asString = null;
                    }
                } else {
                    asString = null;
                }
                if (this.f14802ill != null) {
                    if (str3.equalsIgnoreCase(CreativeInfoManager.b)) {
                        if (asString == null) {
                            throw new ParseException("Expected a string constant for \"" + str3 + "\".", ii111iVarI11L);
                        }
                        String strI1iL1 = this.f14802ill.i1iL1();
                        if (strI1iL1 != null && !strI1iL1.equalsIgnoreCase(asString)) {
                            throw new Template.WrongEncodingException(asString, strI1iL1);
                        }
                    } else if (str3.equalsIgnoreCase("STRIP_WHITESPACE") || str3.equals("stripWhitespace")) {
                        this.f14808 = m9684iLiLI(ii111iVarI11L, true);
                    } else if (str3.equalsIgnoreCase("STRIP_TEXT") || str3.equals("stripText")) {
                        this.f14793L11 = m9684iLiLI(ii111iVarI11L, true);
                    } else if (str3.equalsIgnoreCase("STRICT_SYNTAX") || str3.equals("strictSyntax")) {
                        this.f14796LlLiLL.f14982iI1iI = m9684iLiLI(ii111iVarI11L, true);
                    } else if (str3.equalsIgnoreCase("auto_esc") || str3.equals("autoEsc")) {
                        if (m9684iLiLI(ii111iVarI11L, false)) {
                            this.f29619LLL = 22;
                            ll1111iVar = ll1111iVarM9743lI;
                        } else {
                            this.f29619LLL = 20;
                        }
                        m9699iiIiiL();
                        IIiI.m9928Ll1(this.f14802ill, this.f14797iI1iI);
                    } else if (str3.equalsIgnoreCase("output_format") || str3.equals("outputFormat")) {
                        if (asString == null) {
                            throw new ParseException("Expected a string constant for \"" + str3 + "\".", ii111iVarI11L);
                        }
                        try {
                            this.f14804lliiI1 = this.f14802ill.IliI().il(asString);
                            m9699iiIiiL();
                            IIiI.m9931lIiI(this.f14802ill, this.f14804lliiI1);
                            IIiI.m9928Ll1(this.f14802ill, this.f14797iI1iI);
                        } catch (UnregisteredOutputFormatException e) {
                            throw new ParseException(e.getMessage(), ii111iVarI11L, e.getCause());
                        } catch (IllegalArgumentException e2) {
                            throw new ParseException("Invalid format name: " + e2.getMessage(), ii111iVarI11L, e2.getCause());
                        }
                    } else if (str3.equalsIgnoreCase("ns_prefixes") || str3.equals("nsPrefixes")) {
                        if (!(l111M9833i11LL instanceof LlLLL)) {
                            throw new ParseException("Expecting a hash of prefixes to namespace URI's.", ii111iVarI11L);
                        }
                        LlLLL llLLL = (LlLLL) l111M9833i11LL;
                        InterfaceC1030 it = llLLL.keys().iterator();
                        while (it.hasNext()) {
                            String asString2 = ((LIll) it.next()).getAsString();
                            L111 l111 = llLLL.get(asString2);
                            if (!(l111 instanceof LIll)) {
                                throw new ParseException("Non-string value in prefix to namespace hash.", ii111iVarI11L);
                            }
                            try {
                                this.f14802ill.m9950iiLL(asString2, ((LIll) l111).getAsString());
                            } catch (IllegalArgumentException e3) {
                                throw new ParseException(e3.getMessage(), ii111iVarI11L);
                            }
                        }
                    } else {
                        if (!str3.equalsIgnoreCase("attributes")) {
                            if (str3.equals("charset")) {
                                str2 = CreativeInfoManager.b;
                            } else if (str3.equals("xmlns")) {
                                str2 = this.f14796LlLiLL.f14979LIl == 12 ? "nsPrefixes" : "ns_prefixes";
                            } else if (str3.equals("auto_escape") || str3.equals("auto_escaping") || str3.equals("autoesc")) {
                                str2 = "auto_esc";
                            } else if (str3.equals("autoEscape") || str3.equals("autoEscaping")) {
                                str2 = "autoEsc";
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("Unknown FTL header parameter: ");
                            sb.append(ll1111iVarM9743lI.f14876lliiI1);
                            if (str2 == null) {
                                str = "";
                            } else {
                                str = ". You may meant: " + str2;
                            }
                            sb.append(str);
                            throw new ParseException(sb.toString(), this.f14802ill, ll1111iVarM9743lI);
                        }
                        if (!(l111M9833i11LL instanceof LlLLL)) {
                            throw new ParseException("Expecting a hash of attribute names to values.", ii111iVarI11L);
                        }
                        LlLLL llLLL2 = (LlLLL) l111M9833i11LL;
                        try {
                            InterfaceC1030 it2 = llLLL2.keys().iterator();
                            while (it2.hasNext()) {
                                String asString3 = ((LIll) it2.next()).getAsString();
                                this.f14802ill.L1li1(asString3, l.IL1Iii(llLLL2.get(asString3)));
                            }
                        } catch (TemplateModelException unused2) {
                        }
                    }
                }
            } catch (Exception e4) {
                throw new ParseException("Could not evaluate expression (on parse-time): " + ii111iVarI11L.mo9438L111() + " \nUnderlying cause: " + e4, ii111iVarI11L, e4);
            }
        }
    }

    public final boolean LLI() {
        ll1111i ll1111iVar = this.f29614I1;
        if (m97541lIii(151)) {
            this.f29614I1 = ll1111iVar;
            if (m97541lIii(118)) {
                this.f29614I1 = ll1111iVar;
                if (m97541lIii(150)) {
                    this.f29614I1 = ll1111iVar;
                    if (m97541lIii(117)) {
                        this.f29614I1 = ll1111iVar;
                        if (m97541lIii(116)) {
                            this.f29614I1 = ll1111iVar;
                            if (m97541lIii(115)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return lILi1lLl();
    }

    public final HashMap LLL() throws ParseException {
        int iM9700il;
        HashMap map = new HashMap();
        do {
            ll1111i ll1111iVarM9743lI = m9743lI(142);
            m9743lI(105);
            this.f14796LlLiLL.I1I(4);
            this.f14796LlLiLL.f29753iIilII1 = true;
            map.put(ll1111iVarM9743lI.f14876lliiI1, I11L());
            iM9700il = this.f14799iILilI;
            if (iM9700il == -1) {
                iM9700il = m9700il();
            }
        } while (iM9700il == 142);
        this.f29626l1Lll[77] = this.f29627lL;
        this.f14796LlLiLL.f29753iIilII1 = false;
        return map;
    }

    public final boolean LLL1() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!liIi()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return iiLl();
    }

    /* JADX INFO: renamed from: LLi丨, reason: contains not printable characters */
    public final void m9659LLi(ii111i ii111iVar, String str) throws ParseException {
        if (ii111iVar instanceof iiIiiL) {
            throw new ParseException("Found list literal: " + ii111iVar.mo9438L111() + ". Expecting " + str, ii111iVar);
        }
    }

    /* JADX INFO: renamed from: LLi丨l, reason: contains not printable characters */
    public final boolean m9660LLil() {
        return m97541lIii(101);
    }

    public final boolean LLlIiil() {
        ll1111i ll1111iVar = this.f29614I1;
        if (m97541lIii(107)) {
            this.f29614I1 = ll1111iVar;
            if (m97541lIii(105)) {
                this.f29614I1 = ll1111iVar;
                if (m97541lIii(106)) {
                    return true;
                }
            }
        }
        return LLIIllII();
    }

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public final boolean m9661LL(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return !IlLLII1I();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(1, i);
        }
    }

    public final boolean Li1iLi() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m9706lIiILl1()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m9690il1L()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m9654LI1l()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97521()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m9730L1l()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!ii1()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m9755I11()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m9656LII1();
    }

    public final boolean Li1l(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ Ii1I1LlI();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(14, i);
        }
    }

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public i1IlIiLI m9662Li1IL1() {
        AbstractC3304lIliI abstractC3304lIliI = this.f14804lliiI1;
        if (abstractC3304lIliI instanceof i1IlIiLI) {
            return (i1IlIiLI) abstractC3304lIliI;
        }
        return null;
    }

    public final LLLlI11 LiL1(boolean z) throws ParseException {
        ll1111i ll1111iVarM9743lI;
        boolean z2;
        String strIL1Iii;
        int iMo9492lIiI;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 93) {
            ll1111iVarM9743lI = m9743lI(93);
            z2 = false;
        } else {
            if (iM9700il != 94) {
                this.f29626l1Lll[22] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(94);
            z2 = true;
        }
        if (z2) {
            String str = ll1111iVarM9743lI.f14876lliiI1;
            strIL1Iii = str.substring(2, str.length() - 1);
        } else {
            try {
                String str2 = ll1111iVarM9743lI.f14876lliiI1;
                strIL1Iii = IIi.IL1Iii(str2.substring(1, str2.length() - 1));
            } catch (ParseException e) {
                e.lineNumber = ll1111iVarM9743lI.f14877;
                e.columnNumber = ll1111iVarM9743lI.f14873L11;
                e.endLineNumber = ll1111iVarM9743lI.f14874LlIl;
                e.endColumnNumber = ll1111iVarM9743lI.f14872IIiI;
                throw e;
            }
        }
        LLLlI11 lLLlI11 = new LLLlI11(strIL1Iii);
        lLLlI11.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI);
        if (z && !z2 && ((((iMo9492lIiI = this.f14789I1L11L.mo9492lIiI()) == 20 || iMo9492lIiI == 21) && ll1111iVarM9743lI.f14876lliiI1.indexOf("${") != -1) || ((iMo9492lIiI == 20 && ll1111iVarM9743lI.f14876lliiI1.indexOf("#{") != -1) || (iMo9492lIiI == 22 && ll1111iVarM9743lI.f14876lliiI1.indexOf("[=") != -1)))) {
            lLLlI11.li(this, this.f14804lliiI1);
        }
        return lLLlI11;
    }

    public final boolean LiiLI() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m9747lilI()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return ll1l();
    }

    public void LiiLIiIL(C3285iLiiI c3285iLiiI, AbstractC3304lIliI abstractC3304lIliI) {
        C3333lL1 c3333lL1 = c3285iLiiI.f14796LlLiLL;
        C3333lL1 c3333lL12 = this.f14796LlLiLL;
        c3333lL12.f14986ili11 = c3333lL1.f14986ili11;
        c3333lL12.f14979LIl = c3333lL1.f14979LIl;
        c3333lL12.f29752iI = c3333lL1.f29752iI;
        c3333lL12.I1I(1);
        this.f14804lliiI1 = abstractC3304lIliI;
        m9699iiIiiL();
        if (this.f14790IIiI < IIiI.f15068iILLL1) {
            this.f14790IIiI = IIiI.f29785IL1Iii;
        }
        this.f14791ILLIi = c3285iLiiI.f14791ILLIi;
    }

    public final lilI1 Liil1L1l() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        ii111i ii111iVarI11L;
        ll1111i ll1111iVarM9743lI2;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 82) {
            ll1111iVarM9743lI = m9743lI(82);
            ii111iVarI11L = I11L();
            ll1111iVarM9743lI2 = m9743lI(138);
        } else {
            if (iM9700il != 84) {
                this.f29626l1Lll[28] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(84);
            ii111iVarI11L = I11L();
            ll1111iVarM9743lI2 = m9743lI(134);
        }
        ILIIiI(ii111iVarI11L, "string or something automatically convertible to string (number, date or boolean)");
        m9659LLi(ii111iVarI11L, "string or something automatically convertible to string (number, date or boolean)");
        lilI1 lili1 = new lilI1(ii111iVarI11L, m9723ILI(ii111iVarI11L), this.f14804lliiI1, this.f14797iI1iI);
        lili1.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI2);
        return lili1;
    }

    public final ii1 Lil() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(56);
        if (this.f29624iIilII1 >= 1) {
            ii1 ii1Var = new ii1();
            ii1Var.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI);
            return ii1Var;
        }
        throw new ParseException(ll1111iVarM9743lI.f14876lliiI1 + " must be nested inside a directive that supports it:  #list with \"as\", #items (or the deprecated " + lLIL1() + ")", this.f14802ill, ll1111iVarM9743lI);
    }

    /* JADX INFO: renamed from: Li丨I1, reason: contains not printable characters */
    public final boolean m9665LiI1() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m97541lIii(120)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m97541lIii(121);
    }

    public final boolean Ll1(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ m97531l1();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(8, i);
        }
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final C3332lILiL m9666LlIl(ii111i ii111iVar) throws ParseException {
        new ArrayList();
        m9743lI(135);
        ArrayList arrayListM9686iiIIi11 = m9686iiIIi11();
        ll1111i ll1111iVarM9743lI = m9743lI(136);
        arrayListM9686iiIIi11.trimToSize();
        C3332lILiL c3332lILiL = new C3332lILiL(ii111iVar, arrayListM9686iiIIi11);
        c3332lILiL.iI(this.f14802ill, ii111iVar, ll1111iVarM9743lI);
        return c3332lILiL;
    }

    public final ii111i LlLI1(ii111i ii111iVar) throws ParseException {
        ll1111i ll1111iVarM9743lI;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        ii111i ii111iVarI11L = null;
        if (iM9700il == 129) {
            ll1111iVarM9743lI = m9743lI(129);
            if (IL1(Integer.MAX_VALUE)) {
                ii111iVarI11L = I11L();
            }
        } else {
            if (iM9700il != 153) {
                this.f29626l1Lll[15] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(153);
        }
        C3303llL1 c3303llL1 = new C3303llL1(ii111iVar, ii111iVarI11L);
        if (ii111iVarI11L == null) {
            c3303llL1.mo9606ILLIi(this.f14802ill, ii111iVar.f14774, ii111iVar.f14771L11, ll1111iVarM9743lI.f14873L11, ll1111iVarM9743lI.f14877);
        } else {
            c3303llL1.m9612ili11(this.f14802ill, ii111iVar, ii111iVarI11L);
        }
        return c3303llL1;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final C3324il1 m9667LlLiLL() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        StringBuilder sb = new StringBuilder();
        ll1111i ll1111iVar = null;
        ll1111i ll1111iVar2 = null;
        while (true) {
            int iM9700il = this.f14799iILilI;
            if (iM9700il == -1) {
                iM9700il = m9700il();
            }
            switch (iM9700il) {
                case 79:
                    ll1111iVarM9743lI = m9743lI(79);
                    break;
                case 80:
                    ll1111iVarM9743lI = m9743lI(80);
                    break;
                case 81:
                    ll1111iVarM9743lI = m9743lI(81);
                    break;
                default:
                    this.f29626l1Lll[95] = this.f29627lL;
                    m9743lI(-1);
                    throw new ParseException();
            }
            sb.append(ll1111iVarM9743lI.f14876lliiI1);
            if (ll1111iVar == null) {
                ll1111iVar = ll1111iVarM9743lI;
            }
            if (ll1111iVar2 != null) {
                ll1111iVar2.f29674LLL = null;
            }
            int iM9700il2 = this.f14799iILilI;
            if (iM9700il2 == -1) {
                iM9700il2 = m9700il();
            }
            switch (iM9700il2) {
                case 79:
                case 80:
                case 81:
                    ll1111iVar2 = ll1111iVarM9743lI;
                    break;
                default:
                    this.f29626l1Lll[96] = this.f29627lL;
                    if (this.f14793L11 && this.f29623iI == 1 && !this.f14795LlIl) {
                        return null;
                    }
                    C3324il1 c3324il1 = new C3324il1(sb.toString(), false);
                    c3324il1.m9607I(this.f14802ill, ll1111iVar, ll1111iVarM9743lI);
                    return c3324il1;
            }
        }
    }

    public final boolean LlLl111l() {
        if (m97541lIii(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE)) {
            return true;
        }
        ll1111i ll1111iVar = this.f29614I1;
        if (IL()) {
            this.f29614I1 = ll1111iVar;
        }
        return m97541lIii(138);
    }

    public final void LliLiLl(ii111i ii111iVar) throws ParseException {
        m9651L11Li(ii111iVar, "string");
        m9659LLi(ii111iVar, "string");
        ILIIiI(ii111iVar, "string");
        m9729L1I1Ll(ii111iVar, "string");
    }

    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public final boolean m9668LllI11(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ ll1i();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(6, i);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final Li1iLi m9669Ll1() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        ii111i ii111iVarI11L;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 15) {
            ll1111iVarM9743lI = m9743lI(15);
            ii111iVarI11L = I11L();
            m9743lI(148);
        } else {
            if (iM9700il != 64) {
                this.f29626l1Lll[92] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(64);
            ii111iVarI11L = null;
        }
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        Li1iLi li1iLi = new Li1iLi(ii111iVarI11L, c3330lilliM9633IIiI);
        li1iLi.m9611iiIIi11(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI, c3330lilliM9633IIiI);
        return li1iLi;
    }

    /* JADX INFO: renamed from: L丨, reason: contains not printable characters */
    public final boolean m9670L() {
        return m97541lIii(142) || m97541lIii(105);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final C3300ll1i m9671L1l() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        String str;
        ll1111i ll1111iVarM9743lI2 = m9743lI(11);
        ll1111i ll1111iVarM9743lI3 = m9743lI(142);
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il != 130) {
            this.f29626l1Lll[36] = this.f29627lL;
            ll1111iVarM9743lI = null;
        } else {
            m9743lI(130);
            ll1111iVarM9743lI = m9743lI(142);
        }
        m9743lI(148);
        IL ilM9712li1 = m9712li1();
        if (ilM9712li1 == null) {
            throw new ParseException("#items must be inside a #list block.", this.f14802ill, ll1111iVarM9743lI2);
        }
        if (ilM9712li1.f29632IL1Iii != null) {
            if (ilM9712li1.f29631I1I != 1) {
                str = ilM9712li1.f29631I1I == 2 ? "Can't nest #items into each other when they belong to the same #list." : "The parent #list of the #items must not have \"as loopVar\" parameter.";
            } else {
                str = lLIL1() + " doesn't support nested #items.";
            }
            throw new ParseException(str, this.f14802ill, ll1111iVarM9743lI2);
        }
        ilM9712li1.f29631I1I = 2;
        ilM9712li1.f29632IL1Iii = ll1111iVarM9743lI3.f14876lliiI1;
        if (ll1111iVarM9743lI != null) {
            ilM9712li1.f29633ILil = ll1111iVarM9743lI.f14876lliiI1;
            ilM9712li1.f14810IL = true;
            if (ilM9712li1.f29633ILil.equals(ilM9712li1.f29632IL1Iii)) {
                throw new ParseException("The key and value loop variable names must differ, but both were: " + ilM9712li1.f29632IL1Iii, this.f14802ill, ll1111iVarM9743lI2);
            }
        }
        this.f14805li11++;
        this.f29624iIilII1++;
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        ll1111i ll1111iVarM9743lI4 = m9743lI(38);
        this.f14805li11--;
        this.f29624iIilII1--;
        ilM9712li1.f29632IL1Iii = null;
        ilM9712li1.f29633ILil = null;
        C3300ll1i c3300ll1i = new C3300ll1i(ll1111iVarM9743lI3.f14876lliiI1, ll1111iVarM9743lI != null ? ll1111iVarM9743lI.f14876lliiI1 : null, c3330lilliM9633IIiI);
        c3300ll1i.m9607I(this.f14802ill, ll1111iVarM9743lI2, ll1111iVarM9743lI4);
        return c3300ll1i;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final ii111i m9672L11I(ii111i ii111iVar) throws ParseException {
        m9743lI(103);
        ll1111i ll1111iVarM9743lI = m9743lI(142);
        this.f14796LlLiLL.Ilil(ll1111iVarM9743lI);
        iIi1 iii1M9546iI1L1Ll = iIi1.m9546iI1L1Ll(this.f14790IIiI, ii111iVar, ll1111iVarM9743lI, this.f14796LlLiLL);
        iii1M9546iI1L1Ll.iI(this.f14802ill, ii111iVar, ll1111iVarM9743lI);
        if (!(iii1M9546iI1L1Ll instanceof IiIllLI)) {
            return iii1M9546iI1L1Ll;
        }
        if (iii1M9546iI1L1Ll instanceof llliI) {
            if (ii111iVar instanceof Ii1I1LlI) {
                String strLIlLi = ((Ii1I1LlI) ii111iVar).LIlLi();
                iIlL1(strLIlLi, ii111iVar, ll1111iVarM9743lI);
                ((llliI) iii1M9546iI1L1Ll).m9791iliiL(strLIlLi);
                return iii1M9546iI1L1Ll;
            }
            throw new ParseException("Expression used as the left hand operand of ?" + ll1111iVarM9743lI.f14876lliiI1 + " must be a simple loop variable name.", ii111iVar);
        }
        if (iii1M9546iI1L1Ll instanceof iIlLiL) {
            if (!(this.f14804lliiI1 instanceof i1IlIiLI) || !this.f14797iI1iI) {
                return iii1M9546iI1L1Ll;
            }
            throw new ParseException("Using ?" + ll1111iVarM9743lI.f14876lliiI1 + " (legacy escaping) is not allowed when auto-escaping is on with a markup output format (" + this.f14804lliiI1.ILil() + "), to avoid double-escaping mistakes.", this.f14802ill, ll1111iVarM9743lI);
        }
        if (iii1M9546iI1L1Ll instanceof ilIlIiI) {
            AbstractC3304lIliI abstractC3304lIliI = this.f14804lliiI1;
            if (abstractC3304lIliI instanceof i1IlIiLI) {
                ((ilIlIiI) iii1M9546iI1L1Ll).m9604iliiL((i1IlIiLI) abstractC3304lIliI);
                return iii1M9546iI1L1Ll;
            }
            throw new ParseException("?" + ll1111iVarM9743lI.f14876lliiI1 + " can't be used here, as the current output format isn't a markup (escaping) format: " + this.f14804lliiI1, this.f14802ill, ll1111iVarM9743lI);
        }
        if (iii1M9546iI1L1Ll instanceof AbstractC3299lilIL) {
            ((AbstractC3299lilIL) iii1M9546iI1L1Ll).m9783iliiL(this.f14804lliiI1, this.f29619LLL);
            return iii1M9546iI1L1Ll;
        }
        boolean z = iii1M9546iI1L1Ll instanceof AbstractC1027;
        if (z) {
            AbstractC1027 abstractC1027 = (AbstractC1027) iii1M9546iI1L1Ll;
            if (!abstractC1027.Li1l()) {
                ll1111i ll1111iVarM9743lI2 = m9743lI(135);
                ArrayList arrayListM9686iiIIi11 = m9686iiIIi11();
                ll1111i ll1111iVarM9743lI3 = m9743lI(136);
                iii1M9546iI1L1Ll.iI(this.f14802ill, ii111iVar, ll1111iVarM9743lI3);
                abstractC1027.mo9486iliiL(arrayListM9686iiIIi11, ll1111iVarM9743lI2, ll1111iVarM9743lI3);
                return iii1M9546iI1L1Ll;
            }
        }
        if (z) {
            AbstractC1027 abstractC10272 = (AbstractC1027) iii1M9546iI1L1Ll;
            if (abstractC10272.Li1l()) {
                ll1111i ll1111iVarM9743lI4 = m9743lI(135);
                ArrayList arrayListM9682iILilI = m9682iILilI();
                ll1111i ll1111iVarM9743lI5 = m9743lI(136);
                iii1M9546iI1L1Ll.iI(this.f14802ill, ii111iVar, ll1111iVarM9743lI5);
                abstractC10272.mo9486iliiL(arrayListM9682iILilI, ll1111iVarM9743lI4, ll1111iVarM9743lI5);
                return iii1M9546iI1L1Ll;
            }
        }
        if (Ll1(Integer.MAX_VALUE) && (iii1M9546iI1L1Ll instanceof AbstractC3339LLlI1)) {
            C3332lILiL c3332lILiLM9666LlIl = m9666LlIl(iii1M9546iI1L1Ll);
            ((AbstractC3339LLlI1) iii1M9546iI1L1Ll).mo9427iliiL();
            return c3332lILiLM9666LlIl;
        }
        if (iii1M9546iI1L1Ll instanceof AbstractC3339LLlI1) {
            return iii1M9546iI1L1Ll;
        }
        throw new AssertionError("Unhandled " + IiIllLI.class.getName() + " subclass: " + iii1M9546iI1L1Ll.getClass());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final freemarker.core.LLil1iI m9673LlLLL() throws freemarker.core.ParseException {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3285iLiiI.m9673LlLLL():freemarker.core.LL丨il1iI");
    }

    public final ii111i i1() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 97) {
            ll1111iVarM9743lI = m9743lI(97);
        } else {
            if (iM9700il != 98) {
                this.f29626l1Lll[13] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(98);
        }
        l11IL l11il = new l11IL(this.f14789I1L11L.Lil().ILL(ll1111iVarM9743lI.f14876lliiI1));
        l11il.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI);
        return l11il;
    }

    public final void i11LI(ii111i ii111iVar, String str) throws ParseException {
        if (ii111iVar instanceof LLLlI11) {
            throw new ParseException("Found string literal: " + ii111iVar + ". Expecting: " + str, ii111iVar);
        }
    }

    public final boolean i1iI() {
        return m97541lIii(142) || m97541lIii(105);
    }

    public final boolean i1iL1() {
        if (m97541lIii(135)) {
            return true;
        }
        ll1111i ll1111iVar = this.f29614I1;
        if (m9650IiILI()) {
            this.f29614I1 = ll1111iVar;
        }
        return m97541lIii(136);
    }

    public final ILi iI() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(29);
        ii111i ii111iVarI11L = I11L();
        m9743lI(148);
        if (!ii111iVarI11L.ILI1Ll()) {
            throw new ParseException("Parameter expression must be parse-time evaluable (constant): " + ii111iVarI11L.mo9438L111(), ii111iVarI11L);
        }
        try {
            L111 l111M9833i11LL = ii111iVarI11L.m9833i11LL(null);
            if (!(l111M9833i11LL instanceof LIll)) {
                throw new ParseException("Parameter must be a string, but was: " + li1.lL.Ilil(l111M9833i11LL), ii111iVarI11L);
            }
            try {
                String asString = ((LIll) l111M9833i11LL).getAsString();
                AbstractC3304lIliI abstractC3304lIliI = this.f14804lliiI1;
                try {
                    if (!asString.startsWith("{")) {
                        this.f14804lliiI1 = this.f14802ill.IliI().il(asString);
                    } else {
                        if (!asString.endsWith("}")) {
                            throw new ParseException("Output format name that starts with '{' must end with '}': " + asString, this.f14802ill, ll1111iVarM9743lI);
                        }
                        AbstractC3304lIliI abstractC3304lIliIIl = this.f14802ill.IliI().il(asString.substring(1, asString.length() - 1));
                        if (!(abstractC3304lIliIIl instanceof i1IlIiLI)) {
                            throw new ParseException("The output format inside the {...} must be a markup format, but was: " + abstractC3304lIliIIl, this.f14802ill, ll1111iVarM9743lI);
                        }
                        AbstractC3304lIliI abstractC3304lIliI2 = this.f14804lliiI1;
                        if (!(abstractC3304lIliI2 instanceof i1IlIiLI)) {
                            throw new ParseException("The current output format must be a markup format when using {...}, but was: " + this.f14804lliiI1, this.f14802ill, ll1111iVarM9743lI);
                        }
                        this.f14804lliiI1 = new L11LlL((i1IlIiLI) abstractC3304lIliI2, (i1IlIiLI) abstractC3304lIliIIl);
                    }
                    m9699iiIiiL();
                    C3330lilli c3330lilliM9633IIiI = m9633IIiI();
                    ll1111i ll1111iVarM9743lI2 = m9743lI(48);
                    ILi iLi = new ILi(c3330lilliM9633IIiI, ii111iVarI11L);
                    iLi.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI2);
                    this.f14804lliiI1 = abstractC3304lIliI;
                    m9699iiIiiL();
                    return iLi;
                } catch (UnregisteredOutputFormatException e) {
                    throw new ParseException(e.getMessage(), this.f14802ill, ll1111iVarM9743lI, e.getCause());
                } catch (IllegalArgumentException e2) {
                    throw new ParseException("Invalid format name: " + e2.getMessage(), this.f14802ill, ll1111iVarM9743lI, e2.getCause());
                }
            } catch (TemplateModelException e3) {
                throw new ParseException("Could not evaluate expression (on parse-time): " + ii111iVarI11L.mo9438L111() + "\nUnderlying cause: " + e3, ii111iVarI11L, e3);
            }
        } catch (Exception e4) {
            throw new ParseException("Could not evaluate expression (on parse-time): " + ii111iVarI11L.mo9438L111() + "\nUnderlying cause: " + e4, ii111iVarI11L, e4);
        }
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public ParseException m9674iI1L1Ll() {
        this.f14798iIl1il.clear();
        boolean[] zArr = new boolean[158];
        int i = this.f29620LiL1;
        if (i >= 0) {
            zArr[i] = true;
            this.f29620LiL1 = -1;
        }
        for (int i2 = 0; i2 < 116; i2++) {
            if (this.f29626l1Lll[i2] == this.f29627lL) {
                for (int i3 = 0; i3 < 32; i3++) {
                    int i4 = 1 << i3;
                    if ((f14786i1I1I1l[i2] & i4) != 0) {
                        zArr[i3] = true;
                    }
                    if ((f14785iI1LI[i2] & i4) != 0) {
                        zArr[i3 + 32] = true;
                    }
                    if ((f147881[i2] & i4) != 0) {
                        zArr[i3 + 64] = true;
                    }
                    if ((f14787iILiiLl[i2] & i4) != 0) {
                        zArr[i3 + 96] = true;
                    }
                    if ((f29613ILI1Ll[i2] & i4) != 0) {
                        zArr[i3 + 128] = true;
                    }
                }
            }
        }
        for (int i5 = 0; i5 < 158; i5++) {
            if (zArr[i5]) {
                int[] iArr = {i5};
                this.f29617LI11 = iArr;
                this.f14798iIl1il.add(iArr);
            }
        }
        this.f29618LL = 0;
        m9745li();
        II(0, 0);
        int[][] iArr2 = new int[this.f14798iIl1il.size()][];
        for (int i6 = 0; i6 < this.f14798iIl1il.size(); i6++) {
            iArr2[i6] = (int[]) this.f14798iIl1il.get(i6);
        }
        return new ParseException(this.f14792I, iArr2, LIL1li.f29716Ilil);
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LLil1iI m9675iI1iI() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        lIiI liii;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 65) {
            ll1111iVarM9743lI = m9743lI(65);
            liii = new lIiI(null);
            liii.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI);
        } else {
            if (iM9700il != 66) {
                this.f29626l1Lll[44] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(66);
            ArrayList arrayListM9686iiIIi11 = m9686iiIIi11();
            ll1111i ll1111iVarM9763 = m9763();
            liii = new lIiI(arrayListM9686iiIIi11);
            liii.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9763);
        }
        if (this.f29622i1) {
            return liii;
        }
        throw new ParseException("Cannot use a " + ll1111iVarM9743lI.f14876lliiI1 + " instruction outside a macro.", this.f14802ill, ll1111iVarM9743lI);
    }

    public final LiiLI iIi1() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(54);
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        LiiLI liiLI = new LiiLI(c3330lilliM9633IIiI);
        liiLI.m9611iiIIi11(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI, c3330lilliM9633IIiI);
        return liiLI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [freemarker.core.ilI丨1ILI, freemarker.core.丨ii丨111i] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [freemarker.core.丨ii丨111i] */
    /* JADX WARN: Type inference failed for: r2v6, types: [freemarker.core.I丨ll丨, freemarker.core.ilI丨1ILI] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final ii111i iIilII1() throws ParseException {
        int iM9700il;
        ArrayList arrayList = new ArrayList();
        do {
            arrayList.add(m9743lI(129));
            iM9700il = this.f14799iILilI;
            if (iM9700il == -1) {
                iM9700il = m9700il();
            }
        } while (iM9700il == 129);
        this.f29626l1Lll[4] = this.f29627lL;
        ?? r2 = 0;
        int i = 0;
        ?? I12 = I1();
        while (i < arrayList.size()) {
            ?? c3251Ill = new C3251Ill(I12);
            c3251Ill.m9608LlLiLL(this.f14802ill, (ll1111i) arrayList.get((arrayList.size() - i) - 1), I12);
            i++;
            I12 = c3251Ill;
            r2 = c3251Ill;
        }
        return r2;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:282)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:65)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public final java.util.List m9678iIl1il() {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3285iLiiI.m9678iIl1il():java.util.List");
    }

    public final void iIlL1(String str, ii111i ii111iVar, ll1111i ll1111iVar) throws ParseException {
        IL il2;
        List list = this.f14791ILLIi;
        int size = list != null ? list.size() : 0;
        do {
            size--;
            if (size < 0) {
                throw new ParseException("The left hand operand of ?" + ll1111iVar.f14876lliiI1 + " must be a loop variable, but there's no loop variable in scope with this name: " + str, ii111iVar);
            }
            il2 = (IL) this.f14791ILLIi.get(size);
            if (str.equals(il2.f29632IL1Iii)) {
                break;
            }
        } while (!str.equals(il2.f29633ILil));
        if (il2.f29631I1I != 3) {
            return;
        }
        throw new ParseException("The left hand operand of ?" + ll1111iVar.f14876lliiI1 + " can't be the loop variable of an user defined directive: " + str, ii111iVar);
    }

    public final boolean iIli() {
        return m97541lIii(99) || m97541lIii(142);
    }

    /* JADX INFO: renamed from: iIl丨I, reason: contains not printable characters */
    public void m9679iIlI(boolean z) {
        this.f14795LlIl = z;
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public final LLil1iI m9680iI1LI() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        IiLIl1I iiLIl1I;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        switch (iM9700il) {
            case 60:
                ll1111iVarM9743lI = m9743lI(60);
                iiLIl1I = new IiLIl1I(true, true);
                break;
            case 61:
                ll1111iVarM9743lI = m9743lI(61);
                iiLIl1I = new IiLIl1I(true, false);
                break;
            case 62:
                ll1111iVarM9743lI = m9743lI(62);
                iiLIl1I = new IiLIl1I(false, true);
                break;
            case 63:
                ll1111iVarM9743lI = m9743lI(63);
                iiLIl1I = new IiLIl1I(false, false);
                break;
            default:
                this.f29626l1Lll[45] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
        }
        iiLIl1I.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI);
        return iiLIl1I;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ii111i m9681iILLL1() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        C3255Lil c3255Lil;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 95) {
            ll1111iVarM9743lI = m9743lI(95);
            c3255Lil = new C3255Lil(false);
        } else {
            if (iM9700il != 96) {
                this.f29626l1Lll[23] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(96);
            c3255Lil = new C3255Lil(true);
        }
        c3255Lil.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI);
        return c3255Lil;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList m9682iILilI() throws freemarker.core.ParseException {
        /*
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r12.f14799iILilI
            r2 = -1
            if (r1 != r2) goto Le
            int r1 = r12.m9700il()
        Le:
            r3 = 142(0x8e, float:1.99E-43)
            r4 = 137(0x89, float:1.92E-43)
            r5 = 135(0x87, float:1.89E-43)
            r6 = 133(0x85, float:1.86E-43)
            r7 = 129(0x81, float:1.81E-43)
            r8 = 121(0x79, float:1.7E-43)
            r9 = 120(0x78, float:1.68E-43)
            if (r1 == r9) goto L36
            if (r1 == r8) goto L36
            if (r1 == r7) goto L36
            if (r1 == r6) goto L36
            if (r1 == r5) goto L36
            if (r1 == r4) goto L36
            if (r1 == r3) goto L36
            switch(r1) {
                case 93: goto L36;
                case 94: goto L36;
                case 95: goto L36;
                case 96: goto L36;
                case 97: goto L36;
                case 98: goto L36;
                case 99: goto L36;
                default: goto L2d;
            }
        L2d:
            int[] r1 = r12.f29626l1Lll
            r2 = 83
            int r3 = r12.f29627lL
            r1[r2] = r3
            goto L62
        L36:
            freemarker.core.丨ii丨111i r1 = r12.m9693ill()
            r0.add(r1)
        L3d:
            int r1 = r12.f14799iILilI
            if (r1 != r2) goto L45
            int r1 = r12.m9700il()
        L45:
            r10 = 130(0x82, float:1.82E-43)
            if (r1 == r9) goto L63
            if (r1 == r8) goto L63
            if (r1 == r7) goto L63
            if (r1 == r10) goto L63
            if (r1 == r6) goto L63
            if (r1 == r5) goto L63
            if (r1 == r4) goto L63
            if (r1 == r3) goto L63
            switch(r1) {
                case 93: goto L63;
                case 94: goto L63;
                case 95: goto L63;
                case 96: goto L63;
                case 97: goto L63;
                case 98: goto L63;
                case 99: goto L63;
                default: goto L5a;
            }
        L5a:
            int[] r1 = r12.f29626l1Lll
            r2 = 81
            int r3 = r12.f29627lL
            r1[r2] = r3
        L62:
            return r0
        L63:
            int r1 = r12.f14799iILilI
            if (r1 != r2) goto L6b
            int r1 = r12.m9700il()
        L6b:
            if (r1 == r10) goto L76
            int[] r1 = r12.f29626l1Lll
            r10 = 82
            int r11 = r12.f29627lL
            r1[r10] = r11
            goto L79
        L76:
            r12.m9743lI(r10)
        L79:
            freemarker.core.丨ii丨111i r1 = r12.m9693ill()
            r0.add(r1)
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3285iLiiI.m9682iILilI():java.util.ArrayList");
    }

    /* JADX INFO: renamed from: iLiliI丨, reason: contains not printable characters */
    public final boolean m9685iLiliI() {
        return m97541lIii(104);
    }

    public final boolean ii() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m97541lIii(97)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m97541lIii(98);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList m9686iiIIi11() throws freemarker.core.ParseException {
        /*
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r12.f14799iILilI
            r2 = -1
            if (r1 != r2) goto Le
            int r1 = r12.m9700il()
        Le:
            r3 = 142(0x8e, float:1.99E-43)
            r4 = 137(0x89, float:1.92E-43)
            r5 = 135(0x87, float:1.89E-43)
            r6 = 133(0x85, float:1.86E-43)
            r7 = 129(0x81, float:1.81E-43)
            r8 = 121(0x79, float:1.7E-43)
            r9 = 120(0x78, float:1.68E-43)
            if (r1 == r9) goto L36
            if (r1 == r8) goto L36
            if (r1 == r7) goto L36
            if (r1 == r6) goto L36
            if (r1 == r5) goto L36
            if (r1 == r4) goto L36
            if (r1 == r3) goto L36
            switch(r1) {
                case 93: goto L36;
                case 94: goto L36;
                case 95: goto L36;
                case 96: goto L36;
                case 97: goto L36;
                case 98: goto L36;
                case 99: goto L36;
                default: goto L2d;
            }
        L2d:
            int[] r1 = r12.f29626l1Lll
            r2 = 80
            int r3 = r12.f29627lL
            r1[r2] = r3
            goto L62
        L36:
            freemarker.core.丨ii丨111i r1 = r12.I11L()
            r0.add(r1)
        L3d:
            int r1 = r12.f14799iILilI
            if (r1 != r2) goto L45
            int r1 = r12.m9700il()
        L45:
            r10 = 130(0x82, float:1.82E-43)
            if (r1 == r9) goto L63
            if (r1 == r8) goto L63
            if (r1 == r7) goto L63
            if (r1 == r10) goto L63
            if (r1 == r6) goto L63
            if (r1 == r5) goto L63
            if (r1 == r4) goto L63
            if (r1 == r3) goto L63
            switch(r1) {
                case 93: goto L63;
                case 94: goto L63;
                case 95: goto L63;
                case 96: goto L63;
                case 97: goto L63;
                case 98: goto L63;
                case 99: goto L63;
                default: goto L5a;
            }
        L5a:
            int[] r1 = r12.f29626l1Lll
            r2 = 78
            int r3 = r12.f29627lL
            r1[r2] = r3
        L62:
            return r0
        L63:
            int r1 = r12.f14799iILilI
            if (r1 != r2) goto L6b
            int r1 = r12.m9700il()
        L6b:
            if (r1 == r10) goto L76
            int[] r1 = r12.f29626l1Lll
            r10 = 79
            int r11 = r12.f29627lL
            r1[r10] = r11
            goto L79
        L76:
            r12.m9743lI(r10)
        L79:
            freemarker.core.丨ii丨111i r1 = r12.I11L()
            r0.add(r1)
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3285iLiiI.m9686iiIIi11():java.util.ArrayList");
    }

    public final boolean iiLIL() {
        return m97541lIii(83);
    }

    public final boolean iiLl() {
        return m97541lIii(96);
    }

    public final boolean iiilI() {
        return m97541lIii(127);
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public void m9687iil1(ll1111i ll1111iVar) throws ParseException {
        if (this.f14804lliiI1 instanceof i1IlIiLI) {
            return;
        }
        throw new ParseException("The current output format can't do escaping: " + this.f14804lliiI1, this.f14802ill, ll1111iVar);
    }

    public final boolean ililL1L1() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m97541lIii(93)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m9732LillIL();
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final C3318Lii m9691ili11() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        C3318Lii c3318Lii;
        ll1111i ll1111iVarM9743lI2 = m9743lI(83);
        ii111i ii111iVarI11L = I11L();
        m9733L(ii111iVarI11L);
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        i1IlIiLI i1iliili = null;
        if (iM9700il != 131) {
            this.f29626l1Lll[29] = this.f29627lL;
            ll1111iVarM9743lI = null;
        } else {
            m9743lI(131);
            ll1111iVarM9743lI = m9743lI(142);
        }
        ll1111i ll1111iVarM9743lI3 = m9743lI(138);
        if (this.f14797iI1iI) {
            AbstractC3304lIliI abstractC3304lIliI = this.f14804lliiI1;
            if (abstractC3304lIliI instanceof i1IlIiLI) {
                i1iliili = (i1IlIiLI) abstractC3304lIliI;
            }
        }
        if (ll1111iVarM9743lI != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(ll1111iVarM9743lI.f14876lliiI1, "mM", true);
            int i = -1;
            int i2 = -1;
            while (true) {
                char c = '-';
                while (stringTokenizer.hasMoreTokens()) {
                    String strNextToken = stringTokenizer.nextToken();
                    if (c != '-') {
                        if (c != 'M') {
                            if (c != 'm') {
                                throw new ParseException("Invalid formatting string", this.f14802ill, ll1111iVarM9743lI);
                            }
                            if (i2 != -1) {
                                throw new ParseException("Invalid formatting string", this.f14802ill, ll1111iVarM9743lI);
                            }
                            try {
                                i2 = Integer.parseInt(strNextToken);
                            } catch (ParseException unused) {
                                throw new ParseException("Invalid format specifier " + ll1111iVarM9743lI.f14876lliiI1, this.f14802ill, ll1111iVarM9743lI);
                            } catch (NumberFormatException unused2) {
                                throw new ParseException("Invalid number in the format specifier " + ll1111iVarM9743lI.f14876lliiI1, this.f14802ill, ll1111iVarM9743lI);
                            }
                        } else {
                            if (i != -1) {
                                throw new ParseException("Invalid formatting string", this.f14802ill, ll1111iVarM9743lI);
                            }
                            i = Integer.parseInt(strNextToken);
                        }
                    } else if (strNextToken.equals("m")) {
                        c = 'm';
                    } else {
                        if (!strNextToken.equals("M")) {
                            throw new ParseException();
                        }
                        c = 'M';
                    }
                }
                if (i == -1) {
                    if (i2 == -1) {
                        throw new ParseException("Invalid format specification, at least one of m and M must be specified!", this.f14802ill, ll1111iVarM9743lI);
                    }
                    i = i2;
                } else if (i2 == -1) {
                    i2 = 0;
                }
                if (i2 > i) {
                    throw new ParseException("Invalid format specification, min cannot be greater than max!", this.f14802ill, ll1111iVarM9743lI);
                }
                if (i2 > 50 || i > 50) {
                    throw new ParseException("Cannot specify more than 50 fraction digits", this.f14802ill, ll1111iVarM9743lI);
                }
                c3318Lii = new C3318Lii(ii111iVarI11L, i2, i, i1iliili);
            }
        } else {
            c3318Lii = new C3318Lii(ii111iVarI11L, i1iliili);
        }
        c3318Lii.m9607I(this.f14802ill, ll1111iVarM9743lI2, ll1111iVarM9743lI3);
        return c3318Lii;
    }

    public final boolean illl() {
        return m97541lIii(120);
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public final boolean m9692iliiL(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ m9665LiI1();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(0, i);
        }
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public final C1L1il m9694i1I1I1l() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        ll1111i ll1111iVarM9743lI2 = m9743lI(23);
        ii111i ii111iVarI11L = I11L();
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il != 131) {
            this.f29626l1Lll[85] = this.f29627lL;
        } else {
            m9743lI(131);
        }
        C3330lilli c3330lilliM9633IIiI = null;
        HashMap map = null;
        while (true) {
            int iM9700il2 = this.f14799iILilI;
            if (iM9700il2 == -1) {
                iM9700il2 = m9700il();
            }
            if (iM9700il2 != 142) {
                break;
            }
            ll1111i ll1111iVarM9743lI3 = m9743lI(142);
            m9743lI(105);
            ii111i ii111iVarI11L2 = I11L();
            if (map == null) {
                map = new HashMap();
            }
            map.put(ll1111iVarM9743lI3.f14876lliiI1, ii111iVarI11L2);
        }
        this.f29626l1Lll[86] = this.f29627lL;
        int iM9700il3 = this.f14799iILilI;
        if (iM9700il3 == -1) {
            iM9700il3 = m9700il();
        }
        if (iM9700il3 == 148) {
            m9743lI(148);
            c3330lilliM9633IIiI = m9633IIiI();
            ll1111iVarM9743lI = m9743lI(52);
        } else {
            if (iM9700il3 != 149) {
                this.f29626l1Lll[87] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(149);
        }
        C1L1il c1L1il = new C1L1il(ii111iVarI11L, map, c3330lilliM9633IIiI);
        c1L1il.m9607I(this.f14802ill, ll1111iVarM9743lI2, ll1111iVarM9743lI);
        return c1L1il;
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public final ii111i m9696iILiiLl() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        boolean z;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 120) {
            ll1111iVarM9743lI = m9743lI(120);
            z = false;
        } else {
            if (iM9700il != 121) {
                this.f29626l1Lll[5] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(121);
            z = true;
        }
        ii111i ii111iVarI1 = I1();
        LL111l lL111l = new LL111l(ii111iVarI1, z);
        lL111l.m9608LlLiLL(this.f14802ill, ll1111iVarM9743lI, ii111iVarI1);
        return lL111l;
    }

    /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
    public final boolean m9697iLI(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ iiilI();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(5, i);
        }
    }

    /* JADX INFO: renamed from: i丨L丨iiI, reason: contains not printable characters */
    public final boolean m9698iLiiI() {
        if (m97541lIii(99)) {
            return true;
        }
        ll1111i ll1111iVar = this.f29614I1;
        if (!m97541lIii(142)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(122)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(123)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m9711li();
    }

    /* JADX INFO: renamed from: i丨iIiiL, reason: contains not printable characters */
    public final void m9699iiIiiL() {
        AbstractC3304lIliI abstractC3304lIliI = this.f14804lliiI1;
        if (!(abstractC3304lIliI instanceof i1IlIiLI)) {
            this.f14797iI1iI = false;
            return;
        }
        int i = this.f29619LLL;
        if (i == 21) {
            this.f14797iI1iI = ((i1IlIiLI) abstractC3304lIliI).ILL();
            return;
        }
        if (i == 22) {
            this.f14797iI1iI = true;
        } else {
            if (i == 20) {
                this.f14797iI1iI = false;
                return;
            }
            throw new IllegalStateException("Unhandled autoEscaping ENUM: " + this.f29619LLL);
        }
    }

    /* JADX INFO: renamed from: i丨l, reason: contains not printable characters */
    public final int m9700il() {
        ll1111i ll1111iVar = this.f14792I;
        ll1111i ll1111iVar2 = ll1111iVar.f29674LLL;
        this.f14800iiIIi11 = ll1111iVar2;
        if (ll1111iVar2 != null) {
            int i = ll1111iVar2.f14875ill;
            this.f14799iILilI = i;
            return i;
        }
        ll1111i ll1111iVarM9886il = this.f14796LlLiLL.m9886il();
        ll1111iVar.f29674LLL = ll1111iVarM9886il;
        int i2 = ll1111iVarM9886il.f14875ill;
        this.f14799iILilI = i2;
        return i2;
    }

    /* JADX INFO: renamed from: i丨丨L, reason: contains not printable characters */
    public void m9701iL(C3285iLiiI c3285iLiiI) {
        C3333lL1 c3333lL1 = c3285iLiiI.f14796LlLiLL;
        C3333lL1 c3333lL12 = this.f14796LlLiLL;
        c3333lL1.f14979LIl = c3333lL12.f14979LIl;
        c3333lL1.f29752iI = c3333lL12.f29752iI;
    }

    /* JADX INFO: renamed from: i丨丨Ll, reason: contains not printable characters */
    public final boolean m9702iLl() {
        ll1111i ll1111iVar = this.f29614I1;
        if (m97541lIii(130)) {
            this.f29614I1 = ll1111iVar;
        }
        return m9759Lii();
    }

    public final boolean l11() {
        ll1111i ll1111iVar = this.f29614I1;
        if (illl()) {
            this.f29614I1 = ll1111iVar;
            if (I1i1LL1()) {
                return true;
            }
        }
        return IliI();
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final C3246IILLI m9703l1IIi1() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(19);
        ii111i ii111iVarI11L = I11L();
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il != 131) {
            this.f29626l1Lll[58] = this.f29627lL;
        } else {
            m9743lI(131);
        }
        ii111i ii111iVar = null;
        ii111i ii111iVar2 = null;
        ii111i ii111iVar3 = null;
        while (true) {
            int iM9700il2 = this.f14799iILilI;
            if (iM9700il2 == -1) {
                iM9700il2 = m9700il();
            }
            if (iM9700il2 != 142) {
                this.f29626l1Lll[59] = this.f29627lL;
                ll1111i ll1111iVarM9763 = m9763();
                C3246IILLI c3246iilli = new C3246IILLI(this.f14802ill, ii111iVarI11L, ii111iVar, ii111iVar2, ii111iVar3);
                c3246iilli.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9763);
                return c3246iilli;
            }
            ll1111i ll1111iVarM9743lI2 = m9743lI(142);
            m9743lI(105);
            ii111i ii111iVarI11L2 = I11L();
            String str = ll1111iVarM9743lI2.f14876lliiI1;
            if (str.equalsIgnoreCase("parse")) {
                ii111iVar2 = ii111iVarI11L2;
            } else if (str.equalsIgnoreCase(CreativeInfoManager.b)) {
                ii111iVar = ii111iVarI11L2;
            } else {
                if (!str.equalsIgnoreCase("ignore_missing") && !str.equals("ignoreMissing")) {
                    String str2 = str.equals("ignoreMissing") ? "ignore_missing" : null;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unsupported named #include parameter: \"");
                    sb.append(str);
                    sb.append("\". Supported parameters are: \"parse\", \"encoding\", \"ignore_missing\".");
                    sb.append(str2 == null ? "" : " Supporting camelCase parameter names is planned for FreeMarker 2.4.0; check if an update is available, and if it indeed supports camel case.");
                    throw new ParseException(sb.toString(), this.f14802ill, ll1111iVarM9743lI2);
                }
                this.f14796LlLiLL.Ilil(ll1111iVarM9743lI2);
                ii111iVar3 = ii111iVarI11L2;
            }
        }
    }

    public final boolean l1ILIl() {
        return m97541lIii(126);
    }

    public final boolean l1L() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m9640IlILil()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!LLii1I()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return Ili();
    }

    /* JADX INFO: renamed from: l1i丨I丨I丨, reason: contains not printable characters */
    public final boolean m9704l1iII() {
        if (m97541lIii(103) || m97541lIii(142)) {
            return true;
        }
        ll1111i ll1111iVar = this.f29614I1;
        if (LIiiILi()) {
            this.f29614I1 = ll1111iVar;
        }
        ll1111i ll1111iVar2 = this.f29614I1;
        if (lIlIl()) {
            this.f29614I1 = ll1111iVar2;
        }
        ll1111i ll1111iVar3 = this.f29614I1;
        if (!m9738iIIi1()) {
            return false;
        }
        this.f29614I1 = ll1111iVar3;
        return false;
    }

    public final boolean lI() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m97541lIii(107)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(105)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m97541lIii(106);
    }

    public final boolean lI11lLL(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ II1();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(4, i);
        }
    }

    public int lI1I1() {
        return this.f14796LlLiLL.f14979LIl;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public final i1lil m9705lIIiIlL() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        ll1111i ll1111iVarM9743lI2 = m9743lI(12);
        if (m9712li1() == null) {
            throw new ParseException("#sep must be inside a #list (or " + lLIL1() + ") block.", this.f14802ill, ll1111iVarM9743lI2);
        }
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il != 39) {
            this.f29626l1Lll[37] = this.f29627lL;
            ll1111iVarM9743lI = null;
        } else {
            ll1111iVarM9743lI = m9743lI(39);
        }
        i1lil i1lilVar = new i1lil(c3330lilliM9633IIiI);
        if (ll1111iVarM9743lI != null) {
            i1lilVar.m9607I(this.f14802ill, ll1111iVarM9743lI2, ll1111iVarM9743lI);
        } else {
            i1lilVar.m9611iiIIi11(this.f14802ill, ll1111iVarM9743lI2, ll1111iVarM9743lI2, c3330lilliM9633IIiI);
        }
        return i1lilVar;
    }

    public final boolean lILIlI() {
        return m97541lIii(127) || m9760LllL();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final lILi1lLl m9707lIiI() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        StringBuilder sb = new StringBuilder();
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 33) {
            ll1111iVarM9743lI = m9743lI(33);
        } else {
            if (iM9700il != 34) {
                this.f29626l1Lll[84] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            ll1111iVarM9743lI = m9743lI(34);
        }
        ll1111i ll1111iVarM9716l = m9716l(ll1111iVarM9743lI, sb);
        lILi1lLl lili1lll = new lILi1lLl(sb.toString());
        lili1lll.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9716l);
        return lili1lll;
    }

    public final boolean lIlIl() {
        return m97541lIii(135) || m9655LIIlL() || m97541lIii(136);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final freemarker.core.C3294liIi m9708lIII() throws freemarker.core.ParseException {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3285iLiiI.m9708lIII():freemarker.core.liIi");
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final ii111i m9709lIlii(ii111i ii111iVar) throws ParseException {
        m9743lI(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE);
        ii111i ii111iVarI11L = I11L();
        ll1111i ll1111iVarM9743lI = m9743lI(134);
        m9729L1I1Ll(ii111iVar, "list or hash");
        m9651L11Li(ii111iVar, "list or hash");
        C3262iIi c3262iIi = new C3262iIi(ii111iVar, ii111iVarI11L);
        c3262iIi.iI(this.f14802ill, ii111iVar, ll1111iVarM9743lI);
        return c3262iIi;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final freemarker.core.C3260iIL lL() throws freemarker.core.ParseException {
        /*
            r7 = this;
            int r0 = r7.f14799iILilI
            r1 = -1
            if (r0 != r1) goto L9
            int r0 = r7.m9700il()
        L9:
            r2 = 67
            r3 = 0
            if (r0 == r2) goto L80
            r2 = 68
            if (r0 != r2) goto L6f
            freemarker.core.ll1丨111i r0 = r7.m9743lI(r2)
            int r2 = r7.f14799iILilI
            if (r2 != r1) goto L1e
            int r2 = r7.m9700il()
        L1e:
            r4 = 120(0x78, float:1.68E-43)
            if (r2 == r4) goto L47
            r4 = 121(0x79, float:1.7E-43)
            if (r2 == r4) goto L47
            r4 = 129(0x81, float:1.81E-43)
            if (r2 == r4) goto L47
            r4 = 133(0x85, float:1.86E-43)
            if (r2 == r4) goto L47
            r4 = 135(0x87, float:1.89E-43)
            if (r2 == r4) goto L47
            r4 = 137(0x89, float:1.92E-43)
            if (r2 == r4) goto L47
            r4 = 142(0x8e, float:1.99E-43)
            if (r2 == r4) goto L47
            switch(r2) {
                case 93: goto L47;
                case 94: goto L47;
                case 95: goto L47;
                case 96: goto L47;
                case 97: goto L47;
                case 98: goto L47;
                case 99: goto L47;
                default: goto L3d;
            }
        L3d:
            int[] r2 = r7.f29626l1Lll
            r4 = 39
            int r5 = r7.f29627lL
            r2[r4] = r5
            r2 = r3
            goto L4b
        L47:
            freemarker.core.丨ii丨111i r2 = r7.I11L()
        L4b:
            int r4 = r7.f14799iILilI
            if (r4 != r1) goto L53
            int r4 = r7.m9700il()
        L53:
            r1 = 141(0x8d, float:1.98E-43)
            if (r4 == r1) goto L60
            int[] r1 = r7.f29626l1Lll
            r4 = 40
            int r5 = r7.f29627lL
            r1[r4] = r5
            goto L67
        L60:
            r7.m9743lI(r1)
            freemarker.core.丨ii丨111i r3 = r7.I11L()
        L67:
            freemarker.core.ll1丨111i r1 = r7.m9763()
            r6 = r3
            r3 = r1
            r1 = r6
            goto L86
        L6f:
            int[] r0 = r7.f29626l1Lll
            r2 = 41
            int r3 = r7.f29627lL
            r0[r2] = r3
            r7.m9743lI(r1)
            freemarker.core.ParseException r0 = new freemarker.core.ParseException
            r0.<init>()
            throw r0
        L80:
            freemarker.core.ll1丨111i r0 = r7.m9743lI(r2)
            r1 = r3
            r2 = r1
        L86:
            if (r3 != 0) goto L89
            r3 = r0
        L89:
            freemarker.core.iIL r4 = new freemarker.core.iIL
            r4.<init>(r2, r1)
            freemarker.template.Template r1 = r7.f14802ill
            r4.m9607I(r1, r0, r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3285iLiiI.lL():freemarker.core.iIL");
    }

    public final String lLIL1() {
        return this.f14796LlLiLL.f14979LIl == 12 ? "#forEach" : "#foreach";
    }

    public final boolean lLi() {
        ll1111i ll1111iVar = this.f29614I1;
        if (m97541lIii(120)) {
            this.f29614I1 = ll1111iVar;
            if (m9639IiLi()) {
                return true;
            }
        }
        return m9663Lii1ii();
    }

    public int li() {
        return this.f14796LlLiLL.f14974I1L11L ? 2 : 1;
    }

    public final boolean liIi() {
        return m97541lIii(95);
    }

    /* JADX INFO: renamed from: liIl丨il, reason: contains not printable characters */
    public final void m9710liIlil() {
        this.f14791ILLIi.remove(r0.size() - 1);
    }

    /* JADX INFO: renamed from: li丨, reason: contains not printable characters */
    public final boolean m9711li() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m97541lIii(115)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(116)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(117)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(118)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(95)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(96)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(TsExtractor.TS_STREAM_TYPE_DTS_UHD)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        if (!m97541lIii(140)) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m97541lIii(141);
    }

    /* JADX INFO: renamed from: li丨1, reason: contains not printable characters */
    public final IL m9712li1() {
        List list = this.f14791ILLIi;
        int size = list != null ? list.size() : 0;
        if (size != 0) {
            return (IL) this.f14791ILLIi.get(size - 1);
        }
        return null;
    }

    public final boolean ll1i() {
        return m97541lIii(128);
    }

    public final boolean ll1l() {
        if (m97541lIii(100)) {
            return true;
        }
        ll1111i ll1111iVar = this.f29614I1;
        if (!Lli()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return false;
    }

    public final C3244I1L llI() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(20);
        ii111i ii111iVarI11L = I11L();
        m9743lI(140);
        ll1111i ll1111iVarM9743lI2 = m9743lI(142);
        ll1111i ll1111iVarM9763 = m9763();
        C3244I1L c3244i1l = new C3244I1L(this.f14802ill, ii111iVarI11L, ll1111iVarM9743lI2.f14876lliiI1);
        c3244i1l.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9763);
        this.f14802ill.m9951iLl(c3244i1l);
        return c3244i1l;
    }

    public final boolean llIl() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!Li()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return false;
    }

    public final l1iII llliI() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(69);
        if (!this.f29622i1) {
            throw new ParseException("Cannot fall back outside a macro.", this.f14802ill, ll1111iVarM9743lI);
        }
        l1iII l1iii = new l1iII();
        l1iii.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI);
        return l1iii;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049 A[FALL_THROUGH] */
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final freemarker.core.ii111i m9715llL1ii(freemarker.core.ii111i r6) throws freemarker.core.ParseException {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3285iLiiI.m9715llL1ii(freemarker.core.丨ii丨111i):freemarker.core.丨ii丨111i");
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public final ll1111i m9716l(ll1111i ll1111iVar, StringBuilder sb) throws ParseException {
        ll1111i ll1111iVarM9743lI;
        while (true) {
            int iM9700il = this.f14799iILilI;
            if (iM9700il == -1) {
                iM9700il = m9700il();
            }
            switch (iM9700il) {
                case 154:
                    ll1111iVarM9743lI = m9743lI(154);
                    break;
                case 155:
                    ll1111iVarM9743lI = m9743lI(155);
                    break;
                case 156:
                    ll1111iVarM9743lI = m9743lI(156);
                    break;
                case 157:
                    ll1111iVarM9743lI = m9743lI(157);
                    break;
                default:
                    this.f29626l1Lll[97] = this.f29627lL;
                    m9743lI(-1);
                    throw new ParseException();
            }
            sb.append(ll1111iVarM9743lI.f14876lliiI1);
            int iM9700il2 = this.f14799iILilI;
            if (iM9700il2 == -1) {
                iM9700il2 = m9700il();
            }
            switch (iM9700il2) {
                case 154:
                case 155:
                case 156:
                case 157:
                    break;
                default:
                    this.f29626l1Lll[98] = this.f29627lL;
                    sb.setLength(sb.length() - ll1111iVarM9743lI.f14876lliiI1.length());
                    if (ll1111iVarM9743lI.f14876lliiI1.endsWith(";") || IIiI.ILL(this.f14802ill) < IIiI.f15064IL) {
                        return ll1111iVarM9743lI;
                    }
                    throw new ParseException("Unclosed \"" + ll1111iVar.f14876lliiI1 + "\"", this.f14802ill, ll1111iVar);
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final C3323il m9717lLi1LL() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(30);
        m9687iil1(ll1111iVarM9743lI);
        int i = this.f29619LLL;
        this.f29619LLL = 22;
        m9699iiIiiL();
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        ll1111i ll1111iVarM9743lI2 = m9743lI(49);
        C3323il c3323il = new C3323il(c3330lilliM9633IIiI);
        c3323il.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI2);
        this.f29619LLL = i;
        m9699iiIiiL();
        return c3323il;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final C3324il1 m9719li11() throws ParseException {
        StringBuilder sb = new StringBuilder();
        ll1111i ll1111iVarM9743lI = m9743lI(35);
        ll1111i ll1111iVarM9716l = m9716l(ll1111iVarM9743lI, sb);
        C3324il1 c3324il1 = new C3324il1(sb.toString(), true);
        c3324il1.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9716l);
        return c3324il1;
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public final ii111i m97201() throws ParseException {
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 120 || iM9700il == 121) {
            return m9696iILiiLl();
        }
        if (iM9700il == 129) {
            return iIilII1();
        }
        if (iM9700il != 133 && iM9700il != 135 && iM9700il != 137 && iM9700il != 142) {
            switch (iM9700il) {
                case 93:
                case 94:
                case 95:
                case 96:
                case 97:
                case 98:
                case 99:
                    break;
                default:
                    this.f29626l1Lll[3] = this.f29627lL;
                    m9743lI(-1);
                    throw new ParseException();
            }
        }
        return I1();
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final I1iIl m97211iIl() throws ParseException {
        ii111i ii111iVarI11L;
        ll1111i ll1111iVarM9743lI = m9743lI(24);
        ii111i ii111iVarI11L2 = I11L();
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il != 141) {
            this.f29626l1Lll[38] = this.f29627lL;
            ii111iVarI11L = null;
        } else {
            m9743lI(141);
            ii111iVarI11L = I11L();
        }
        ll1111i ll1111iVarM9763 = m9763();
        I1iIl i1iIl = new I1iIl(ii111iVarI11L2, ii111iVarI11L);
        i1iIl.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9763);
        return i1iIl;
    }

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public final boolean m9722IL1iLI(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ lI();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(2, i);
        }
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public final ii111i m9723ILI(ii111i ii111iVar) {
        return !this.f14794LIl.isEmpty() ? ((LlLl111l) this.f14794LIl.getFirst()).m9537iliiL(ii111iVar) : ii111iVar;
    }

    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public final boolean m9724IiIi() {
        if (m97541lIii(130) || m9664LilI()) {
            return true;
        }
        ll1111i ll1111iVar = this.f29614I1;
        if (m97541lIii(130)) {
            this.f29614I1 = ll1111iVar;
            if (m97541lIii(Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE)) {
                return true;
            }
        }
        return m9664LilI();
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public final void m9725IillIi(ii111i ii111iVar) throws ParseException {
        i11LI(ii111iVar, "boolean (true/false)");
        m9659LLi(ii111iVar, "boolean (true/false)");
        ILIIiI(ii111iVar, "boolean (true/false)");
        m9651L11Li(ii111iVar, "boolean (true/false)");
    }

    /* JADX INFO: renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public final boolean m9726IlL1ll1() {
        return m97541lIii(102);
    }

    /* JADX INFO: renamed from: 丨L, reason: contains not printable characters */
    public final boolean m9727L() {
        ll1111i ll1111iVar = this.f29614I1;
        if (m97541lIii(130)) {
            this.f29614I1 = ll1111iVar;
        }
        return m9664LilI();
    }

    /* JADX INFO: renamed from: 丨L1I1Ll, reason: contains not printable characters */
    public final void m9729L1I1Ll(ii111i ii111iVar, String str) throws ParseException {
        if (ii111iVar instanceof C3255Lil) {
            throw new ParseException("Found: " + ii111iVar.mo9438L111() + ". Expecting " + str, ii111iVar);
        }
    }

    /* JADX INFO: renamed from: 丨LIL1li, reason: contains not printable characters */
    public final boolean m9731LIL1li() {
        return m97541lIii(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE) || m9664LilI() || m97541lIii(134);
    }

    /* JADX INFO: renamed from: 丨Lill丨IL, reason: contains not printable characters */
    public final boolean m9732LillIL() {
        return m97541lIii(94);
    }

    /* JADX INFO: renamed from: 丨L丨, reason: contains not printable characters */
    public final void m9733L(ii111i ii111iVar) throws ParseException {
        i11LI(ii111iVar, "number");
        m9659LLi(ii111iVar, "number");
        ILIIiI(ii111iVar, "number");
        m9729L1I1Ll(ii111iVar, "number");
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public final boolean m9734i(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ Ii();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(10, i);
        }
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public final C3279ilILI m9736i11LL() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(28);
        ll1111i ll1111iVarM9743lI2 = m9743lI(142);
        m9743lI(105);
        ii111i ii111iVarI11L = I11L();
        ll1111i ll1111iVarM9763 = m9763();
        this.f14796LlLiLL.Ilil(ll1111iVarM9743lI2);
        C3279ilILI c3279ilILI = new C3279ilILI(ll1111iVarM9743lI2, this.f14796LlLiLL, ii111iVarI11L, this.f14802ill.IliI());
        c3279ilILI.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9763);
        return c3279ilILI;
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public final boolean m9737iIli1() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!i1iL1()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m9641IlLLl();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final C3287iL.IL1Iii m9739iILLl() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        List listSingletonList;
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        ArrayList arrayList = null;
        ll1111i ll1111iVar = null;
        if (iM9700il == 135) {
            ll1111i ll1111iVarM9743lI2 = m9743lI(135);
            int iM9700il2 = this.f14799iILilI;
            if (iM9700il2 == -1) {
                iM9700il2 = m9700il();
            }
            if (iM9700il2 != 142) {
                this.f29626l1Lll[18] = this.f29627lL;
            } else {
                Ii1I1LlI ii1I1LlIM9653L111 = m9653L111();
                arrayList = new ArrayList(4);
                arrayList.add(ii1I1LlIM9653L111);
                while (true) {
                    int iM9700il3 = this.f14799iILilI;
                    if (iM9700il3 == -1) {
                        iM9700il3 = m9700il();
                    }
                    if (iM9700il3 != 130) {
                        break;
                    }
                    m9743lI(130);
                    arrayList.add(m9653L111());
                }
                this.f29626l1Lll[17] = this.f29627lL;
            }
            ll1111iVarM9743lI = m9743lI(136);
            ArrayList arrayList2 = arrayList;
            ll1111iVar = ll1111iVarM9743lI2;
            listSingletonList = arrayList2;
        } else {
            if (iM9700il != 142) {
                this.f29626l1Lll[19] = this.f29627lL;
                m9743lI(-1);
                throw new ParseException();
            }
            listSingletonList = Collections.singletonList(m9653L111());
            ll1111iVarM9743lI = null;
        }
        if (listSingletonList == null) {
            listSingletonList = Collections.EMPTY_LIST;
        }
        return new C3287iL.IL1Iii(ll1111iVar, listSingletonList, ll1111iVarM9743lI);
    }

    /* JADX INFO: renamed from: 丨ii丨111i, reason: contains not printable characters */
    public final boolean m9740ii111i() {
        return m97541lIii(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE) || llIl() || m97541lIii(134);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final IiLi m9741il() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(99);
        ll1111i ll1111iVarM9743lI2 = m9743lI(142);
        this.f14796LlLiLL.Ilil(ll1111iVarM9743lI2);
        String str = ll1111iVarM9743lI2.f14876lliiI1;
        IiLi iiLi = new IiLi(ll1111iVarM9743lI2, this.f14796LlLiLL, (str.equals("output_format") || str.equals("outputFormat")) ? new SimpleScalar(this.f14804lliiI1.ILil()) : (str.equals("auto_esc") || str.equals("autoEsc")) ? this.f14797iI1iI ? lIlii.f15111iILLL1 : lIlii.f15112lLi1LL : null);
        iiLi.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI2);
        return iiLi;
    }

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public final AbstractC3304lIliI m9742ili() {
        int length;
        String strM9954IiL = this.f14802ill.m9954IiL();
        if (strM9954IiL == null || (length = strM9954IiL.length()) < 5 || strM9954IiL.charAt(length - 5) != '.') {
            return null;
        }
        char cCharAt = strM9954IiL.charAt(length - 4);
        if (cCharAt != 'f' && cCharAt != 'F') {
            return null;
        }
        char cCharAt2 = strM9954IiL.charAt(length - 3);
        if (cCharAt2 != 't' && cCharAt2 != 'T') {
            return null;
        }
        char cCharAt3 = strM9954IiL.charAt(length - 2);
        if (cCharAt3 != 'l' && cCharAt3 != 'L') {
            return null;
        }
        char cCharAt4 = strM9954IiL.charAt(length - 1);
        try {
            if (cCharAt4 == 'h' || cCharAt4 == 'H') {
                return this.f14802ill.IliI().il(LillIL.f29722IL1Iii.ILil());
            }
            if (cCharAt4 == 'x' || cCharAt4 == 'X') {
                return this.f14802ill.IliI().il(lL1lLI.f29659IL1Iii.ILil());
            }
            return null;
        } catch (UnregisteredOutputFormatException e) {
            throw new BugException("Unregistered std format", e);
        }
    }

    /* JADX INFO: renamed from: 丨lI, reason: contains not printable characters */
    public final ll1111i m9743lI(int i) throws ParseException {
        ll1111i ll1111iVar = this.f14792I;
        ll1111i ll1111iVar2 = ll1111iVar.f29674LLL;
        if (ll1111iVar2 != null) {
            this.f14792I = ll1111iVar2;
        } else {
            ll1111i ll1111iVarM9886il = this.f14796LlLiLL.m9886il();
            ll1111iVar.f29674LLL = ll1111iVarM9886il;
            this.f14792I = ll1111iVarM9886il;
        }
        this.f14799iILilI = -1;
        if (this.f14792I.f14875ill != i) {
            this.f14792I = ll1111iVar;
            this.f29620LiL1 = i;
            throw m9674iI1L1Ll();
        }
        this.f29627lL++;
        int i2 = this.f14803lIIiIlL + 1;
        this.f14803lIIiIlL = i2;
        if (i2 > 100) {
            int i3 = 0;
            this.f14803lIIiIlL = 0;
            while (true) {
                ILil[] iLilArr = this.f29615I1IILIIL;
                if (i3 >= iLilArr.length) {
                    break;
                }
                for (ILil iLil = iLilArr[i3]; iLil != null; iLil = iLil.f14809IL) {
                    if (iLil.f29629IL1Iii < this.f29627lL) {
                        iLil.f29630ILil = null;
                    }
                }
                i3++;
            }
        }
        return this.f14792I;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final ii111i m9744lL(ii111i ii111iVar) throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(104);
        LLL1 lll1 = new LLL1(ii111iVar);
        lll1.iI(this.f14802ill, ii111iVar, ll1111iVarM9743lI);
        return lll1;
    }

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public final boolean m9746li1Ii1i(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ IIllLll1();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(3, i);
        }
    }

    /* JADX INFO: renamed from: 丨lilI, reason: contains not printable characters */
    public final boolean m9747lilI() {
        ll1111i ll1111iVar = this.f29614I1;
        if (m9660LLil()) {
            this.f29614I1 = ll1111iVar;
            if (m9726IlL1ll1()) {
                return true;
            }
        }
        return m9683iL11ll();
    }

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public final boolean m9748llI11I(int i) {
        this.f29616L1iI1 = i;
        ll1111i ll1111iVar = this.f14792I;
        this.f29614I1 = ll1111iVar;
        this.f14806i11i = ll1111iVar;
        try {
            return true ^ iiLIL();
        } catch (I1I unused) {
            return true;
        } finally {
            LIii(15, i);
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final LLil1iI m9749l() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(59);
        C3329lilI c3329lilI = new C3329lilI();
        c3329lilI.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI);
        return c3329lilI;
    }

    /* JADX INFO: renamed from: 丨l丨L1, reason: contains not printable characters */
    public final boolean m9750lL1() {
        return m97541lIii(135) || llIl() || m97541lIii(136);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final LLil1iI m9751() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(8);
        ii111i ii111iVarI11L = I11L();
        ll1111i ll1111iVarM9743lI2 = m9743lI(148);
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        C3316L1l c3316L1l = new C3316L1l(ii111iVarI11L, c3330lilliM9633IIiI, 0);
        c3316L1l.m9611iiIIi11(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI2, c3330lilliM9633IIiI);
        iiLIL iilil = new iiLIL(c3316L1l);
        while (true) {
            int iM9700il = this.f14799iILilI;
            if (iM9700il == -1) {
                iM9700il = m9700il();
            }
            if (iM9700il != 9) {
                break;
            }
            ll1111i ll1111iVarM9743lI3 = m9743lI(9);
            ii111i ii111iVarI11L2 = I11L();
            ll1111i ll1111iVarM9763 = m9763();
            C3330lilli c3330lilliM9633IIiI2 = m9633IIiI();
            C3316L1l c3316L1l2 = new C3316L1l(ii111iVarI11L2, c3330lilliM9633IIiI2, 2);
            c3316L1l2.m9611iiIIi11(this.f14802ill, ll1111iVarM9743lI3, ll1111iVarM9763, c3330lilliM9633IIiI2);
            iilil.m9600iliiL(c3316L1l2);
        }
        this.f29626l1Lll[30] = this.f29627lL;
        int iM9700il2 = this.f14799iILilI;
        if (iM9700il2 == -1) {
            iM9700il2 = m9700il();
        }
        if (iM9700il2 != 54) {
            this.f29626l1Lll[31] = this.f29627lL;
        } else {
            ll1111i ll1111iVarM9743lI4 = m9743lI(54);
            C3330lilli c3330lilliM9633IIiI3 = m9633IIiI();
            C3316L1l c3316L1l3 = new C3316L1l(null, c3330lilliM9633IIiI3, 1);
            c3316L1l3.m9611iiIIi11(this.f14802ill, ll1111iVarM9743lI4, ll1111iVarM9743lI4, c3330lilliM9633IIiI3);
            iilil.m9600iliiL(c3316L1l3);
        }
        iilil.m9607I(this.f14802ill, ll1111iVarM9743lI, m9743lI(36));
        return iilil;
    }

    /* JADX INFO: renamed from: 丨丨1l1丨, reason: contains not printable characters */
    public final boolean m97531l1() {
        return m97541lIii(135);
    }

    /* JADX INFO: renamed from: 丨丨1lIii, reason: contains not printable characters */
    public final boolean m97541lIii(int i) {
        ll1111i ll1111iVar = this.f29614I1;
        if (ll1111iVar == this.f14806i11i) {
            this.f29616L1iI1--;
            ll1111i ll1111iVar2 = ll1111iVar.f29674LLL;
            if (ll1111iVar2 == null) {
                ll1111i ll1111iVarM9886il = this.f14796LlLiLL.m9886il();
                ll1111iVar.f29674LLL = ll1111iVarM9886il;
                this.f29614I1 = ll1111iVarM9886il;
                this.f14806i11i = ll1111iVarM9886il;
            } else {
                this.f29614I1 = ll1111iVar2;
                this.f14806i11i = ll1111iVar2;
            }
        } else {
            this.f29614I1 = ll1111iVar.f29674LLL;
        }
        if (this.f29625ill1LI1l) {
            ll1111i ll1111iVar3 = this.f14792I;
            int i2 = 0;
            while (ll1111iVar3 != null && ll1111iVar3 != this.f29614I1) {
                i2++;
                ll1111iVar3 = ll1111iVar3.f29674LLL;
            }
            if (ll1111iVar3 != null) {
                II(i, i2);
            }
        }
        ll1111i ll1111iVar4 = this.f29614I1;
        if (ll1111iVar4.f14875ill != i) {
            return true;
        }
        if (this.f29616L1iI1 == 0 && ll1111iVar4 == this.f14806i11i) {
            throw this.f14807i11LL;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public final boolean m9756IiL() {
        return m97541lIii(142);
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public final boolean m9757I() {
        return m97541lIii(130) || m9756IiL();
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final ii111i m9758LLlI1() throws ParseException {
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 93 || iM9700il == 94) {
            return LiL1(false);
        }
        if (iM9700il == 142) {
            return m9653L111();
        }
        this.f29626l1Lll[14] = this.f29627lL;
        m9743lI(-1);
        throw new ParseException();
    }

    /* JADX INFO: renamed from: 丨丨Li丨i, reason: contains not printable characters */
    public final boolean m9759Lii() {
        ll1111i ll1111iVar = this.f29614I1;
        if (!m9688ii1()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return m9689iiLL();
    }

    /* JADX INFO: renamed from: 丨丨l丨1L, reason: contains not printable characters */
    public final boolean m9761l1L() {
        if (m97541lIii(129)) {
            return true;
        }
        ll1111i ll1111iVar = this.f29614I1;
        if (!m9642IliLL1i()) {
            return false;
        }
        this.f29614I1 = ll1111iVar;
        return false;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final C3314L1 m97621() throws ParseException {
        ll1111i ll1111iVarM9743lI = m9743lI(13);
        ll1111i ll1111iVarM9743lI2 = m9743lI(142);
        m9743lI(TsExtractor.TS_STREAM_TYPE_DTS_UHD);
        ii111i ii111iVarI11L = I11L();
        m9743lI(148);
        IL ilM9644I1L = m9644I1L();
        ilM9644I1L.f29632IL1Iii = ll1111iVarM9743lI2.f14876lliiI1;
        ilM9644I1L.f29631I1I = 1;
        this.f14805li11++;
        this.f29624iIilII1++;
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        ll1111i ll1111iVarM9743lI3 = m9743lI(42);
        this.f14805li11--;
        this.f29624iIilII1--;
        m9710liIlil();
        C3314L1 c3314l1 = new C3314L1(ii111iVarI11L, ll1111iVarM9743lI2.f14876lliiI1, null, c3330lilliM9633IIiI, false, true);
        c3314l1.m9607I(this.f14802ill, ll1111iVarM9743lI, ll1111iVarM9743lI3);
        return c3314l1;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ll1111i m9763() throws ParseException {
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il == 148) {
            return m9743lI(148);
        }
        if (iM9700il == 149) {
            return m9743lI(149);
        }
        this.f29626l1Lll[93] = this.f29627lL;
        m9743lI(-1);
        throw new ParseException();
    }

    static {
        m96291ILLL1();
        m9628ili();
        Ll11();
        ilii();
        m9630ll();
    }

    public final ii111i I1() throws ParseException {
        ii111i ii111iVarM9648IL = m9648IL();
        while (true) {
            int iM9700il = this.f14799iILilI;
            if (iM9700il == -1) {
                iM9700il = m9700il();
            }
            if (iM9700il != 99 && iM9700il != 129 && iM9700il != 133 && iM9700il != 135 && iM9700il != 153 && iM9700il != 103 && iM9700il != 104) {
                this.f29626l1Lll[0] = this.f29627lL;
                return ii111iVarM9648IL;
            }
            int iM9700il2 = this.f14799iILilI;
            if (iM9700il2 == -1) {
                iM9700il2 = m9700il();
            }
            if (iM9700il2 != 99) {
                if (iM9700il2 != 129) {
                    if (iM9700il2 != 133) {
                        if (iM9700il2 != 135) {
                            if (iM9700il2 != 153) {
                                if (iM9700il2 != 103) {
                                    if (iM9700il2 == 104) {
                                        ii111iVarM9648IL = m9744lL(ii111iVarM9648IL);
                                    } else {
                                        this.f29626l1Lll[1] = this.f29627lL;
                                        m9743lI(-1);
                                        throw new ParseException();
                                    }
                                } else {
                                    ii111iVarM9648IL = m9672L11I(ii111iVarM9648IL);
                                }
                            }
                        } else {
                            ii111iVarM9648IL = m9666LlIl(ii111iVarM9648IL);
                        }
                    } else {
                        ii111iVarM9648IL = m9709lIlii(ii111iVarM9648IL);
                    }
                }
                ii111iVarM9648IL = LlLI1(ii111iVarM9648IL);
            } else {
                ii111iVarM9648IL = m9715llL1ii(ii111iVarM9648IL);
            }
        }
    }

    public final ii111i I11L() {
        return m9657LIl();
    }

    public final boolean I1II() {
        if (m9750lL1()) {
            return true;
        }
        return false;
    }

    public final boolean I1Iili1() {
        if (m9737iIli1() || m97541lIii(119)) {
            return true;
        }
        return false;
    }

    public final boolean I1i() {
        if (m9698iLiiI()) {
            return true;
        }
        return false;
    }

    public final boolean II1() {
        if (m9683iL11ll()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: II丨丨1LL, reason: contains not printable characters */
    public final boolean m9634II1LL() {
        if (Ilii()) {
            return true;
        }
        return false;
    }

    public final boolean IL() {
        ll1111i ll1111iVar;
        if (m9664LilI()) {
            return true;
        }
        ll1111i ll1111iVar2 = this.f29614I1;
        if (m97541lIii(130)) {
            this.f29614I1 = ll1111iVar2;
            if (m97541lIii(Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE)) {
                return true;
            }
        }
        if (m9664LilI()) {
            return true;
        }
        do {
            ll1111iVar = this.f29614I1;
        } while (!m9724IiIi());
        this.f29614I1 = ll1111iVar;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [freemarker.core.ilI丨1ILI, freemarker.core.丨ii丨111i] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [freemarker.core.l丨Li1LL] */
    /* JADX WARN: Type inference failed for: r1v7, types: [freemarker.core.ilI丨1ILI] */
    /* JADX WARN: Type inference failed for: r1v8, types: [freemarker.core.ILil] */
    /* JADX WARN: Type inference failed for: r5v0, types: [freemarker.core.i丨L丨iiI] */
    public final ii111i IL1Iii() throws ParseException {
        boolean z;
        ?? lli1ll;
        ?? M9718lliiI1 = m9718lliiI1();
        while (m9692iliiL(Integer.MAX_VALUE)) {
            int iM9700il = this.f14799iILilI;
            if (iM9700il == -1) {
                iM9700il = m9700il();
            }
            if (iM9700il != 120) {
                if (iM9700il == 121) {
                    m9743lI(121);
                    z = false;
                } else {
                    this.f29626l1Lll[6] = this.f29627lL;
                    m9743lI(-1);
                    throw new ParseException();
                }
            } else {
                m9743lI(120);
                z = true;
            }
            ii111i ii111iVarM9718lliiI1 = m9718lliiI1();
            if (z) {
                lli1ll = new freemarker.core.ILil(M9718lliiI1, ii111iVarM9718lliiI1);
            } else {
                m9733L(M9718lliiI1);
                m9733L(ii111iVarM9718lliiI1);
                lli1ll = new lLi1LL(M9718lliiI1, ii111iVarM9718lliiI1, 0);
            }
            lli1ll.m9612ili11(this.f14802ill, M9718lliiI1, ii111iVarM9718lliiI1);
            M9718lliiI1 = lli1ll;
        }
        return M9718lliiI1;
    }

    public final ii111i ILil() throws ParseException {
        ii111i ii111iVarIIlLiL = iIlLiL();
        while (m9697iLI(Integer.MAX_VALUE)) {
            m9743lI(127);
            ii111i ii111iVarIIlLiL2 = iIlLiL();
            m9725IillIi(ii111iVarIIlLiL);
            m9725IillIi(ii111iVarIIlLiL2);
            ii111i i1i = new freemarker.core.I1I(ii111iVarIIlLiL, ii111iVarIIlLiL2);
            i1i.m9612ili11(this.f14802ill, ii111iVarIIlLiL, ii111iVarIIlLiL2);
            ii111iVarIIlLiL = i1i;
        }
        return ii111iVarIIlLiL;
    }

    public final boolean IlILI() {
        ll1111i ll1111iVar;
        if (m9676iIL()) {
            return true;
        }
        do {
            ll1111iVar = this.f29614I1;
        } while (!LI1());
        this.f29614I1 = ll1111iVar;
        return false;
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public final boolean m9640IlILil() {
        if (lLi()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public final boolean m9641IlLLl() {
        if (m9756IiL()) {
            return true;
        }
        return false;
    }

    public final boolean Ili() {
        if (m9663Lii1ii()) {
            return true;
        }
        return false;
    }

    public final boolean IliI() {
        ll1111i ll1111iVar;
        if (l1L()) {
            return true;
        }
        do {
            ll1111iVar = this.f29614I1;
        } while (!LIlIlIL());
        this.f29614I1 = ll1111iVar;
        return false;
    }

    /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
    public final boolean m9642IliLL1i() {
        if (m9664LilI()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public final boolean m9650IiILI() {
        ll1111i ll1111iVar;
        if (m9756IiL()) {
            return true;
        }
        do {
            ll1111iVar = this.f29614I1;
        } while (!m9757I());
        this.f29614I1 = ll1111iVar;
        return false;
    }

    /* JADX INFO: renamed from: LI1丨l, reason: contains not printable characters */
    public final boolean m9654LI1l() {
        if (ililL1L1()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: LI丨I1, reason: contains not printable characters */
    public final boolean m9656LII1() {
        if (iIli()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final ii111i m9657LIl() throws ParseException {
        ii111i ii111iVarILil = ILil();
        while (m9668LllI11(Integer.MAX_VALUE)) {
            m9743lI(128);
            ii111i ii111iVarILil2 = ILil();
            m9725IillIi(ii111iVarILil);
            m9725IillIi(ii111iVarILil2);
            ii111i l1liiil = new l1LIiIl(ii111iVarILil, ii111iVarILil2);
            l1liiil.m9612ili11(this.f14802ill, ii111iVarILil, ii111iVarILil2);
            ii111iVarILil = l1liiil;
        }
        return ii111iVarILil;
    }

    public final boolean LLIIllII() {
        if (lILi1lLl()) {
            return true;
        }
        ll1111i ll1111iVar = this.f29614I1;
        if (LLI()) {
            this.f29614I1 = ll1111iVar;
            return false;
        }
        return false;
    }

    public final boolean LLii1I() {
        if (il()) {
            return true;
        }
        return false;
    }

    public final boolean Li() {
        ll1111i ll1111iVar;
        if (m9664LilI()) {
            return true;
        }
        do {
            ll1111iVar = this.f29614I1;
        } while (!m9727L());
        this.f29614I1 = ll1111iVar;
        return false;
    }

    /* JADX INFO: renamed from: Lii1i丨i, reason: contains not printable characters */
    public final boolean m9663Lii1ii() {
        ll1111i ll1111iVar;
        if (Li1iLi()) {
            return true;
        }
        do {
            ll1111iVar = this.f29614I1;
        } while (!L11LlL());
        this.f29614I1 = ll1111iVar;
        return false;
    }

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public final boolean m9664LilI() {
        if (IlILI()) {
            return true;
        }
        return false;
    }

    public final boolean Lli() {
        if (m9683iL11ll()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public final boolean m9676iIL() {
        ll1111i ll1111iVar;
        if (m9760LllL()) {
            return true;
        }
        do {
            ll1111iVar = this.f29614I1;
        } while (!lILIlI());
        this.f29614I1 = ll1111iVar;
        return false;
    }

    /* JADX INFO: renamed from: iIi丨, reason: contains not printable characters */
    public final boolean m9677iIi() {
        if (m9685iLiliI()) {
            return true;
        }
        return false;
    }

    public final ii111i iIlLiL() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        ii111i ii111iVarL1Lll = l1Lll();
        if (m9722IL1iLI(Integer.MAX_VALUE)) {
            int iM9700il = this.f14799iILilI;
            if (iM9700il == -1) {
                iM9700il = m9700il();
            }
            switch (iM9700il) {
                case 105:
                    ll1111iVarM9743lI = m9743lI(105);
                    break;
                case 106:
                    ll1111iVarM9743lI = m9743lI(106);
                    break;
                case 107:
                    ll1111iVarM9743lI = m9743lI(107);
                    break;
                default:
                    this.f29626l1Lll[8] = this.f29627lL;
                    m9743lI(-1);
                    throw new ParseException();
            }
            ii111i ii111iVarL1Lll2 = l1Lll();
            ILIIiI(ii111iVarL1Lll, "string");
            ILIIiI(ii111iVarL1Lll2, "string");
            m9659LLi(ii111iVarL1Lll, "string");
            m9659LLi(ii111iVarL1Lll2, "string");
            LI1l lI1l = new LI1l(ii111iVarL1Lll, ii111iVarL1Lll2, ll1111iVarM9743lI.f14876lliiI1);
            lI1l.m9612ili11(this.f14802ill, ii111iVarL1Lll, ii111iVarL1Lll2);
            return lI1l;
        }
        return ii111iVarL1Lll;
    }

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public final boolean m9683iL11ll() {
        ll1111i ll1111iVar;
        if (IliI()) {
            return true;
        }
        do {
            ll1111iVar = this.f29614I1;
        } while (!l11());
        this.f29614I1 = ll1111iVar;
        return false;
    }

    public final boolean ii1() {
        if (m9756IiL()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: ii丨1, reason: contains not printable characters */
    public final boolean m9688ii1() {
        if (m9737iIli1() || m97541lIii(119) || IlILI()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public final boolean m9689iiLL() {
        if (IlILI()) {
            return true;
        }
        return false;
    }

    public final boolean il() {
        ll1111i ll1111iVar;
        if (I1LilL()) {
            return true;
        }
        do {
            ll1111iVar = this.f29614I1;
        } while (!I1LilL());
        this.f29614I1 = ll1111iVar;
        if (m9663Lii1ii()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: il1L丨, reason: contains not printable characters */
    public final boolean m9690il1L() {
        if (LlLl111l()) {
            return true;
        }
        return false;
    }

    public final LLil1iI ill1LI1l() throws ParseException {
        if (m9631I11IIi(Integer.MAX_VALUE)) {
            LL1IL();
        }
        C3330lilli c3330lilliM9633IIiI = m9633IIiI();
        m9743lI(0);
        LLil1iI lLil1iIIL1Iii = c3330lilliM9633IIiI.IL1Iii();
        lLil1iIIL1Iii.m9521Li1IL1();
        if (!this.f14795LlIl) {
            lLil1iIIL1Iii = lLil1iIIL1Iii.iIlL1(this.f14808);
        }
        lLil1iIIL1Iii.m9521Li1IL1();
        return lLil1iIIL1Iii;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ii111i m9693ill() throws ParseException {
        if (IIi1II(Integer.MAX_VALUE)) {
            C3287iL.IL1Iii iL1IiiM9739iILLl = m9739iILLl();
            m9743lI(119);
            ii111i ii111iVarM9657LIl = m9657LIl();
            C3287iL c3287iL = new C3287iL(iL1IiiM9739iILLl, ii111iVarM9657LIl);
            if (iL1IiiM9739iILLl.ILil() != null) {
                c3287iL.m9608LlLiLL(this.f14802ill, iL1IiiM9739iILLl.ILil(), ii111iVarM9657LIl);
                return c3287iL;
            }
            c3287iL.m9612ili11(this.f14802ill, (ilI1ILI) iL1IiiM9739iILLl.I1I().get(0), ii111iVarM9657LIl);
            return c3287iL;
        }
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        if (iM9700il != 120 && iM9700il != 121 && iM9700il != 129 && iM9700il != 133 && iM9700il != 135 && iM9700il != 137 && iM9700il != 142) {
            switch (iM9700il) {
                case 93:
                case 94:
                case 95:
                case 96:
                case 97:
                case 98:
                case 99:
                    break;
                default:
                    this.f29626l1Lll[16] = this.f29627lL;
                    m9743lI(-1);
                    throw new ParseException();
            }
        }
        return m9657LIl();
    }

    /* JADX INFO: renamed from: i丨1lL1l, reason: contains not printable characters */
    public final boolean m9695i1lL1l() {
        ll1111i ll1111iVar;
        if (m9759Lii()) {
            return true;
        }
        do {
            ll1111iVar = this.f29614I1;
        } while (!m9702iLl());
        this.f29614I1 = ll1111iVar;
        return false;
    }

    public final ii111i l1Lll() throws ParseException {
        ll1111i ll1111iVarM9743lI;
        ii111i ii111iVarM9735i11i = m9735i11i();
        if (m9746li1Ii1i(Integer.MAX_VALUE)) {
            int iM9700il = this.f14799iILilI;
            if (iM9700il == -1) {
                iM9700il = m9700il();
            }
            if (iM9700il != 150) {
                if (iM9700il != 151) {
                    switch (iM9700il) {
                        case 115:
                            ll1111iVarM9743lI = m9743lI(115);
                            break;
                        case 116:
                            ll1111iVarM9743lI = m9743lI(116);
                            break;
                        case 117:
                            ll1111iVarM9743lI = m9743lI(117);
                            break;
                        case 118:
                            ll1111iVarM9743lI = m9743lI(118);
                            break;
                        default:
                            this.f29626l1Lll[9] = this.f29627lL;
                            m9743lI(-1);
                            throw new ParseException();
                    }
                } else {
                    ll1111iVarM9743lI = m9743lI(151);
                }
            } else {
                ll1111iVarM9743lI = m9743lI(150);
            }
            ii111i ii111iVarM9735i11i2 = m9735i11i();
            ILIIiI(ii111iVarM9735i11i, "number");
            ILIIiI(ii111iVarM9735i11i2, "number");
            m9659LLi(ii111iVarM9735i11i, "number");
            m9659LLi(ii111iVarM9735i11i2, "number");
            i11LI(ii111iVarM9735i11i, "number");
            i11LI(ii111iVarM9735i11i2, "number");
            LI1l lI1l = new LI1l(ii111iVarM9735i11i, ii111iVarM9735i11i2, ll1111iVarM9743lI.f14876lliiI1);
            lI1l.m9612ili11(this.f14802ill, ii111iVarM9735i11i, ii111iVarM9735i11i2);
            return lI1l;
        }
        return ii111iVarM9735i11i;
    }

    public final boolean lILi1lLl() {
        if (m9683iL11ll()) {
            return true;
        }
        ll1111i ll1111iVar = this.f29614I1;
        if (LiiLI()) {
            this.f29614I1 = ll1111iVar;
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: lIiILl丨1, reason: contains not printable characters */
    public final boolean m9706lIiILl1() {
        if (ii()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: li丨lI丨1, reason: contains not printable characters */
    public final boolean m9713lilI1() {
        if (m9704l1iII()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: llL丨1, reason: contains not printable characters */
    public final boolean m9714llL1() {
        if (m9731LIL1li()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ii111i m9718lliiI1() throws ParseException {
        int i;
        ii111i ii111iVarM97201 = m97201();
        while (m9661LL(Integer.MAX_VALUE)) {
            int iM9700il = this.f14799iILilI;
            if (iM9700il == -1) {
                iM9700il = m9700il();
            }
            if (iM9700il != 122) {
                if (iM9700il != 125) {
                    if (iM9700il == 126) {
                        m9743lI(126);
                        i = 3;
                    } else {
                        this.f29626l1Lll[7] = this.f29627lL;
                        m9743lI(-1);
                        throw new ParseException();
                    }
                } else {
                    m9743lI(125);
                    i = 2;
                }
            } else {
                m9743lI(122);
                i = 1;
            }
            ii111i ii111iVarM972012 = m97201();
            m9733L(ii111iVarM97201);
            m9733L(ii111iVarM972012);
            ii111i lli1ll = new lLi1LL(ii111iVarM97201, ii111iVarM972012, i);
            lli1ll.m9612ili11(this.f14802ill, ii111iVarM97201, ii111iVarM972012);
            ii111iVarM97201 = lli1ll;
        }
        return ii111iVarM97201;
    }

    /* JADX INFO: renamed from: 丨L1, reason: contains not printable characters */
    public final boolean m9728L1() {
        if (m9664LilI()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨L1l, reason: contains not printable characters */
    public final boolean m9730L1l() {
        if (m9740ii111i()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final ii111i m9735i11i() throws ParseException {
        int i;
        ll1111i ll1111iVar;
        int i2;
        ii111i ii111iVarIL1Iii = IL1Iii();
        int iM9700il = this.f14799iILilI;
        if (iM9700il == -1) {
            iM9700il = m9700il();
        }
        switch (iM9700il) {
            case 100:
            case 101:
            case 102:
                int iM9700il2 = this.f14799iILilI;
                if (iM9700il2 == -1) {
                    iM9700il2 = m9700il();
                }
                ii111i ii111iVarIL1Iii2 = null;
                switch (iM9700il2) {
                    case 100:
                        ll1111i ll1111iVarM9743lI = m9743lI(100);
                        if (lI11lLL(Integer.MAX_VALUE)) {
                            ii111iVarIL1Iii2 = IL1Iii();
                            i = 0;
                        } else {
                            i = 2;
                        }
                        int i3 = i;
                        ll1111iVar = ll1111iVarM9743lI;
                        i2 = i3;
                        break;
                    case 101:
                    case 102:
                        int iM9700il3 = this.f14799iILilI;
                        if (iM9700il3 == -1) {
                            iM9700il3 = m9700il();
                        }
                        if (iM9700il3 != 101) {
                            if (iM9700il3 == 102) {
                                m9743lI(102);
                                i2 = 3;
                            } else {
                                this.f29626l1Lll[10] = this.f29627lL;
                                m9743lI(-1);
                                throw new ParseException();
                            }
                        } else {
                            m9743lI(101);
                            i2 = 1;
                        }
                        ii111iVarIL1Iii2 = IL1Iii();
                        ll1111iVar = null;
                        break;
                    default:
                        this.f29626l1Lll[11] = this.f29627lL;
                        m9743lI(-1);
                        throw new ParseException();
                }
                m9733L(ii111iVarIL1Iii);
                if (ii111iVarIL1Iii2 != null) {
                    m9733L(ii111iVarIL1Iii2);
                }
                iIiII iiiii = new iIiII(ii111iVarIL1Iii, ii111iVarIL1Iii2, i2);
                if (ii111iVarIL1Iii2 != null) {
                    iiiii.m9612ili11(this.f14802ill, ii111iVarIL1Iii, ii111iVarIL1Iii2);
                } else {
                    iiiii.iI(this.f14802ill, ii111iVarIL1Iii, ll1111iVar);
                }
                return iiiii;
            default:
                this.f29626l1Lll[12] = this.f29627lL;
                return ii111iVarIL1Iii;
        }
    }

    /* JADX INFO: renamed from: 丨iI丨Ii丨1, reason: contains not printable characters */
    public final boolean m9738iIIi1() {
        if (m9750lL1()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨丨1, reason: contains not printable characters */
    public final boolean m97521() {
        if (LLL1()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨丨I11, reason: contains not printable characters */
    public final boolean m9755I11() {
        if (m9645I1ii()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public final boolean m9760LllL() {
        if (LLIIllII()) {
            return true;
        }
        ll1111i ll1111iVar = this.f29614I1;
        if (LLlIiil()) {
            this.f29614I1 = ll1111iVar;
            return false;
        }
        return false;
    }

    public C3285iLiiI(C3333lL1 c3333lL1) {
        this.f14794LIl = new LinkedList();
        this.f29626l1Lll = new int[116];
        this.f29615I1IILIIL = new ILil[17];
        int i = 0;
        this.f29625ill1LI1l = false;
        this.f14803lIIiIlL = 0;
        this.f14807i11LL = new I1I();
        this.f14798iIl1il = new ArrayList();
        this.f29620LiL1 = -1;
        this.f29621Liil1L1l = new int[100];
        this.f14796LlLiLL = c3333lL1;
        this.f14792I = new ll1111i();
        this.f14799iILilI = -1;
        this.f29627lL = 0;
        for (int i2 = 0; i2 < 116; i2++) {
            this.f29626l1Lll[i2] = -1;
        }
        while (true) {
            ILil[] iLilArr = this.f29615I1IILIIL;
            if (i >= iLilArr.length) {
                return;
            }
            iLilArr[i] = new ILil();
            i++;
        }
    }
}
