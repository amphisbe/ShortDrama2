package p184li11;

import LLL.IiL;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.util.Map;
import p039L11.C1224ILl;
import p039L11.I11L;
import p039L11.I11li1;
import p039L11.Ll1;
import p039L11.l1IIi1;
import p039L11.lIiI;
import p121ili11.I1I;
import p143l1IIi1.ILL;
import p266.IL;
import p266.ILil;
import p266.L11I;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IL1Iii implements Cloneable {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public Resources.Theme f31934I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public boolean f31935I1IILIIL;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Drawable f17776IIiI;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public boolean f31936L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public Drawable f17780LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public Drawable f31937LLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f31938i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f31939iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f17783iI1iI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public boolean f17784iILilI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f17787ill;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public boolean f31942lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f17788lliiI1;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f17790i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public float f17791 = 1.0f;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ILL f17779L11 = ILL.f30921Ilil;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Priority f17781LlIl = Priority.NORMAL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f17775I1L11L = true;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f17777ILLIi = -1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f17789li11 = -1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public ILil f31940iIilII1 = I1I.I1I();

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f17786ili11 = true;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public lLi1LL f17782LlLiLL = new lLi1LL();

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public Map f17778I = new CachedHashCodeArrayMap();

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public Class f17785iiIIi11 = Object.class;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public boolean f31941l1Lll = true;

    public static boolean lL(int i, int i2) {
        return (i & i2) != 0;
    }

    public final IL1Iii LII() {
        return this;
    }

    public final IL1Iii LL(DownsampleStrategy downsampleStrategy, L11I l11i) {
        return m139961iIl(downsampleStrategy, l11i, false);
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public IL1Iii m13978iI1L1Ll(L11I l11i) {
        return m13982iLiLI(l11i, true);
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public IL1Iii m13980iIl1il() {
        this.f17784iILilI = true;
        return LII();
    }

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public IL1Iii m14002ili(L11I... l11iArr) {
        return l11iArr.length > 1 ? m13982iLiLI(new p266.I1I(l11iArr), true) : l11iArr.length == 1 ? m13978iI1L1Ll(l11iArr[0]) : LIlLi();
    }

    public final boolean I1(int i) {
        return lL(this.f17787ill, i);
    }

    public final Drawable I11L() {
        return this.f17780LIl;
    }

    public final int I11li1() {
        return this.f17788lliiI1;
    }

    public IL1Iii I1I() {
        return m13997ILI(DownsampleStrategy.f24907Ilil, new Ll1());
    }

    public final boolean I1IILIIL() {
        return this.f17786ili11;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final float m13967IIiI() {
        return this.f17791;
    }

    public IL1Iii IL1Iii(IL1Iii iL1Iii) {
        if (this.f17790i11i) {
            return clone().IL1Iii(iL1Iii);
        }
        if (lL(iL1Iii.f17787ill, 2)) {
            this.f17791 = iL1Iii.f17791;
        }
        if (lL(iL1Iii.f17787ill, 262144)) {
            this.f31936L1iI1 = iL1Iii.f31936L1iI1;
        }
        if (lL(iL1Iii.f17787ill, 1048576)) {
            this.f31935I1IILIIL = iL1Iii.f31935I1IILIIL;
        }
        if (lL(iL1Iii.f17787ill, 4)) {
            this.f17779L11 = iL1Iii.f17779L11;
        }
        if (lL(iL1Iii.f17787ill, 8)) {
            this.f17781LlIl = iL1Iii.f17781LlIl;
        }
        if (lL(iL1Iii.f17787ill, 16)) {
            this.f17776IIiI = iL1Iii.f17776IIiI;
            this.f17788lliiI1 = 0;
            this.f17787ill &= -33;
        }
        if (lL(iL1Iii.f17787ill, 32)) {
            this.f17788lliiI1 = iL1Iii.f17788lliiI1;
            this.f17776IIiI = null;
            this.f17787ill &= -17;
        }
        if (lL(iL1Iii.f17787ill, 64)) {
            this.f31937LLL = iL1Iii.f31937LLL;
            this.f17783iI1iI = 0;
            this.f17787ill &= -129;
        }
        if (lL(iL1Iii.f17787ill, 128)) {
            this.f17783iI1iI = iL1Iii.f17783iI1iI;
            this.f31937LLL = null;
            this.f17787ill &= -65;
        }
        if (lL(iL1Iii.f17787ill, 256)) {
            this.f17775I1L11L = iL1Iii.f17775I1L11L;
        }
        if (lL(iL1Iii.f17787ill, 512)) {
            this.f17789li11 = iL1Iii.f17789li11;
            this.f17777ILLIi = iL1Iii.f17777ILLIi;
        }
        if (lL(iL1Iii.f17787ill, 1024)) {
            this.f31940iIilII1 = iL1Iii.f31940iIilII1;
        }
        if (lL(iL1Iii.f17787ill, 4096)) {
            this.f17785iiIIi11 = iL1Iii.f17785iiIIi11;
        }
        if (lL(iL1Iii.f17787ill, 8192)) {
            this.f17780LIl = iL1Iii.f17780LIl;
            this.f31939iI = 0;
            this.f17787ill &= -16385;
        }
        if (lL(iL1Iii.f17787ill, 16384)) {
            this.f31939iI = iL1Iii.f31939iI;
            this.f17780LIl = null;
            this.f17787ill &= -8193;
        }
        if (lL(iL1Iii.f17787ill, 32768)) {
            this.f31934I1 = iL1Iii.f31934I1;
        }
        if (lL(iL1Iii.f17787ill, 65536)) {
            this.f17786ili11 = iL1Iii.f17786ili11;
        }
        if (lL(iL1Iii.f17787ill, 131072)) {
            this.f31938i1 = iL1Iii.f31938i1;
        }
        if (lL(iL1Iii.f17787ill, 2048)) {
            this.f17778I.putAll(iL1Iii.f17778I);
            this.f31941l1Lll = iL1Iii.f31941l1Lll;
        }
        if (lL(iL1Iii.f17787ill, 524288)) {
            this.f31942lL = iL1Iii.f31942lL;
        }
        if (!this.f17786ili11) {
            this.f17778I.clear();
            int i = this.f17787ill;
            this.f31938i1 = false;
            this.f17787ill = i & (-133121);
            this.f31941l1Lll = true;
        }
        this.f17787ill |= iL1Iii.f17787ill;
        this.f17782LlLiLL.m17010IL(iL1Iii.f17782LlLiLL);
        return LIlLi();
    }

    public IL1Iii ILI1Ll(Priority priority) {
        if (this.f17790i11i) {
            return clone().ILI1Ll(priority);
        }
        this.f17781LlIl = (Priority) p048LIl.ILL.m2054IL(priority);
        this.f17787ill |= 8;
        return LIlLi();
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final boolean m13968ILLIi() {
        return this.f31936L1iI1;
    }

    public IL1Iii ILil() {
        if (this.f17784iILilI && !this.f17790i11i) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f17790i11i = true;
        return m13980iIl1il();
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final boolean m13969I() {
        return I1(8);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final Class m13970IIi() {
        return this.f17785iiIIi11;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IL1Iii m13971IL() {
        return m13997ILI(DownsampleStrategy.f4543IL, new C1224ILl());
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final int m13972L111() {
        return this.f17777ILLIi;
    }

    public IL1Iii LI11() {
        return m13986i1I1I1l(DownsampleStrategy.f24907Ilil, new Ll1());
    }

    public final IL1Iii LIlLi() {
        if (this.f17784iILilI) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return LII();
    }

    public final Map LLL() {
        return this.f17778I;
    }

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public IL1Iii m13973Li1IL1(boolean z) {
        if (this.f17790i11i) {
            return clone().m13973Li1IL1(z);
        }
        this.f31935I1IILIIL = z;
        this.f17787ill |= 1048576;
        return LIlLi();
    }

    public IL1Iii LiL1() {
        return LL(DownsampleStrategy.f4543IL, new lIiI());
    }

    public IL1Iii Liil1L1l() {
        return LL(DownsampleStrategy.f24904I1I, new I11L());
    }

    public IL1Iii Lil(int i) {
        if (this.f17790i11i) {
            return clone().Lil(i);
        }
        this.f17788lliiI1 = i;
        int i2 = this.f17787ill | 32;
        this.f17776IIiI = null;
        this.f17787ill = i2 & (-17);
        return LIlLi();
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final boolean m13974LlLiLL() {
        return this.f17775I1L11L;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final int m13975L1l() {
        return this.f17783iI1iI;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL1Iii m13976L11I(ILL ill) {
        if (this.f17790i11i) {
            return clone().m13976L11I(ill);
        }
        this.f17779L11 = (ILL) p048LIl.ILL.m2054IL(ill);
        this.f17787ill |= 4;
        return LIlLi();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final lLi1LL m13977LlLLL() {
        return this.f17782LlLiLL;
    }

    public boolean equals(Object obj) {
        if (obj instanceof IL1Iii) {
            return iI((IL1Iii) obj);
        }
        return false;
    }

    public int hashCode() {
        return p048LIl.Ll1.LlLI1(this.f31934I1, p048LIl.Ll1.LlLI1(this.f31940iIilII1, p048LIl.Ll1.LlLI1(this.f17785iiIIi11, p048LIl.Ll1.LlLI1(this.f17778I, p048LIl.Ll1.LlLI1(this.f17782LlLiLL, p048LIl.Ll1.LlLI1(this.f17781LlIl, p048LIl.Ll1.LlLI1(this.f17779L11, p048LIl.Ll1.m2070llL1ii(this.f31942lL, p048LIl.Ll1.m2070llL1ii(this.f31936L1iI1, p048LIl.Ll1.m2070llL1ii(this.f17786ili11, p048LIl.Ll1.m2070llL1ii(this.f31938i1, p048LIl.Ll1.Lil(this.f17789li11, p048LIl.Ll1.Lil(this.f17777ILLIi, p048LIl.Ll1.m2070llL1ii(this.f17775I1L11L, p048LIl.Ll1.LlLI1(this.f17780LIl, p048LIl.Ll1.Lil(this.f31939iI, p048LIl.Ll1.LlLI1(this.f31937LLL, p048LIl.Ll1.Lil(this.f17783iI1iI, p048LIl.Ll1.LlLI1(this.f17776IIiI, p048LIl.Ll1.Lil(this.f17788lliiI1, p048LIl.Ll1.m2065Ll1(this.f17791)))))))))))))))))))));
    }

    public final boolean iI(IL1Iii iL1Iii) {
        return Float.compare(iL1Iii.f17791, this.f17791) == 0 && this.f17788lliiI1 == iL1Iii.f17788lliiI1 && p048LIl.Ll1.m2063IL(this.f17776IIiI, iL1Iii.f17776IIiI) && this.f17783iI1iI == iL1Iii.f17783iI1iI && p048LIl.Ll1.m2063IL(this.f31937LLL, iL1Iii.f31937LLL) && this.f31939iI == iL1Iii.f31939iI && p048LIl.Ll1.m2063IL(this.f17780LIl, iL1Iii.f17780LIl) && this.f17775I1L11L == iL1Iii.f17775I1L11L && this.f17777ILLIi == iL1Iii.f17777ILLIi && this.f17789li11 == iL1Iii.f17789li11 && this.f31938i1 == iL1Iii.f31938i1 && this.f17786ili11 == iL1Iii.f17786ili11 && this.f31936L1iI1 == iL1Iii.f31936L1iI1 && this.f31942lL == iL1Iii.f31942lL && this.f17779L11.equals(iL1Iii.f17779L11) && this.f17781LlIl == iL1Iii.f17781LlIl && this.f17782LlLiLL.equals(iL1Iii.f17782LlLiLL) && this.f17778I.equals(iL1Iii.f17778I) && this.f17785iiIIi11.equals(iL1Iii.f17785iiIIi11) && p048LIl.Ll1.m2063IL(this.f31940iIilII1, iL1Iii.f31940iIilII1) && p048LIl.Ll1.m2063IL(this.f31934I1, iL1Iii.f31934I1);
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final boolean m13979iI1iI() {
        return this.f31935I1IILIIL;
    }

    public final ILL iIi1() {
        return this.f17779L11;
    }

    public IL1Iii iIlL1(Resources.Theme theme) {
        if (this.f17790i11i) {
            return clone().iIlL1(theme);
        }
        this.f31934I1 = theme;
        if (theme != null) {
            this.f17787ill |= 32768;
            return lI1I1(p005IIiI.Ll1.f21224ILil, theme);
        }
        this.f17787ill &= -32769;
        return m13992l(p005IIiI.Ll1.f21224ILil);
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public IL1Iii m13981iI1LI(int i, int i2) {
        if (this.f17790i11i) {
            return clone().m13981iI1LI(i, i2);
        }
        this.f17789li11 = i;
        this.f17777ILLIi = i2;
        this.f17787ill |= 512;
        return LIlLi();
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public IL1Iii m13982iLiLI(L11I l11i, boolean z) {
        if (this.f17790i11i) {
            return clone().m13982iLiLI(l11i, z);
        }
        I11li1 i11li1 = new I11li1(l11i, z);
        lLIL1(Bitmap.class, l11i, z);
        lLIL1(Drawable.class, i11li1, z);
        lLIL1(BitmapDrawable.class, i11li1.I1I(), z);
        lLIL1(GifDrawable.class, new LLL.lLi1LL(l11i), z);
        return LIlLi();
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean m13983iiIIi11() {
        return this.f31941l1Lll;
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public IL1Iii m13984iil1(boolean z) {
        if (this.f17790i11i) {
            return clone().m13984iil1(true);
        }
        this.f17775I1L11L = !z;
        this.f17787ill |= 256;
        return LIlLi();
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final boolean m13985ili11() {
        return this.f17790i11i;
    }

    public final boolean ill1LI1l() {
        return this.f31938i1;
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public final IL1Iii m13986i1I1I1l(DownsampleStrategy downsampleStrategy, L11I l11i) {
        if (this.f17790i11i) {
            return clone().m13986i1I1I1l(downsampleStrategy, l11i);
        }
        m13990lIiI(downsampleStrategy);
        return m13982iLiLI(l11i, false);
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public IL1Iii m13987iILiiLl(Drawable drawable) {
        if (this.f17790i11i) {
            return clone().m13987iILiiLl(drawable);
        }
        this.f31937LLL = drawable;
        int i = this.f17787ill | 64;
        this.f17783iI1iI = 0;
        this.f17787ill = i & (-129);
        return LIlLi();
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final Drawable m13988l1IIi1() {
        return this.f31937LLL;
    }

    public IL1Iii lI1I1(IL il2, Object obj) {
        if (this.f17790i11i) {
            return clone().lI1I1(il2, obj);
        }
        p048LIl.ILL.m2054IL(il2);
        p048LIl.ILL.m2054IL(obj);
        this.f17782LlLiLL.m17011lLi1LL(il2, obj);
        return LIlLi();
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public final boolean m13989lIIiIlL() {
        return I1(2048);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public IL1Iii m13990lIiI(DownsampleStrategy downsampleStrategy) {
        return lI1I1(DownsampleStrategy.f4544IiL, p048LIl.ILL.m2054IL(downsampleStrategy));
    }

    public IL1Iii lLIL1(Class cls, L11I l11i, boolean z) {
        if (this.f17790i11i) {
            return clone().lLIL1(cls, l11i, z);
        }
        p048LIl.ILL.m2054IL(cls);
        p048LIl.ILL.m2054IL(l11i);
        this.f17778I.put(cls, l11i);
        int i = this.f17787ill;
        this.f17786ili11 = true;
        this.f17787ill = 67584 | i;
        this.f31941l1Lll = false;
        if (z) {
            this.f17787ill = i | 198656;
            this.f31938i1 = true;
        }
        return LIlLi();
    }

    public IL1Iii li(ILil iLil) {
        if (this.f17790i11i) {
            return clone().li(iLil);
        }
        this.f31940iIilII1 = (ILil) p048LIl.ILL.m2054IL(iLil);
        this.f17787ill |= 1024;
        return LIlLi();
    }

    public final int llliI() {
        return this.f31939iI;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public IL1Iii m13991llL1ii(long j) {
        return lI1I1(l1IIi1.f940IL, Long.valueOf(j));
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public IL1Iii m13992l(IL il2) {
        if (this.f17790i11i) {
            return clone().m13992l(il2);
        }
        this.f17782LlLiLL.Ilil(il2);
        return LIlLi();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL1Iii m13993lLi1LL(Class cls) {
        if (this.f17790i11i) {
            return clone().m13993lLi1LL(cls);
        }
        this.f17785iiIIi11 = (Class) p048LIl.ILL.m2054IL(cls);
        this.f17787ill |= 4096;
        return LIlLi();
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final Resources.Theme m13994lliiI1() {
        return this.f31934I1;
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public IL1Iii m139951(int i) {
        if (this.f17790i11i) {
            return clone().m139951(i);
        }
        this.f17783iI1iI = i;
        int i2 = this.f17787ill | 128;
        this.f31937LLL = null;
        this.f17787ill = i2 & (-65);
        return LIlLi();
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final IL1Iii m139961iIl(DownsampleStrategy downsampleStrategy, L11I l11i, boolean z) {
        IL1Iii iL1IiiM13997ILI = z ? m13997ILI(downsampleStrategy, l11i) : m13986i1I1I1l(downsampleStrategy, l11i);
        iL1IiiM13997ILI.f31941l1Lll = true;
        return iL1IiiM13997ILI;
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public final IL1Iii m13997ILI(DownsampleStrategy downsampleStrategy, L11I l11i) {
        if (this.f17790i11i) {
            return clone().m13997ILI(downsampleStrategy, l11i);
        }
        m13990lIiI(downsampleStrategy);
        return m13978iI1L1Ll(l11i);
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public IL1Iii m13998IillIi(float f) {
        if (this.f17790i11i) {
            return clone().m13998IillIi(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f17791 = f;
        this.f17787ill |= 2;
        return LIlLi();
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public final boolean m13999i11LL() {
        return p048LIl.Ll1.I11li1(this.f17789li11, this.f17777ILLIi);
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final Priority m14000iILLl() {
        return this.f17781LlIl;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public IL1Iii m14001il() {
        return lI1I1(IiL.f22717ILil, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final Drawable m14003lL() {
        return this.f17776IIiI;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final boolean m14004l() {
        return this.f31942lL;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final int m14005() {
        return this.f17789li11;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ILil m14006() {
        return this.f31940iIilII1;
    }

    @Override // 
    /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
    public IL1Iii clone() {
        try {
            IL1Iii iL1Iii = (IL1Iii) super.clone();
            lLi1LL lli1ll = new lLi1LL();
            iL1Iii.f17782LlLiLL = lli1ll;
            lli1ll.m17010IL(this.f17782LlLiLL);
            CachedHashCodeArrayMap cachedHashCodeArrayMap = new CachedHashCodeArrayMap();
            iL1Iii.f17778I = cachedHashCodeArrayMap;
            cachedHashCodeArrayMap.putAll(this.f17778I);
            iL1Iii.f17784iILilI = false;
            iL1Iii.f17790i11i = false;
            return iL1Iii;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
