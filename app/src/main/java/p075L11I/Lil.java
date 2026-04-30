package p075L11I;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.L1l;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import iIi1.AbstractC3359il;
import iIlLiL.I1I;
import java.util.List;
import p070Ll1.IL;
import p247il.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Lil implements InterfaceC1305ILl, IL1Iii.ILil, Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final C1750LLlI1 f23386I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final p247il.IL1Iii f23388ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f23389ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final boolean f23390Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final PolystarShape.Type f2309IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final p247il.IL1Iii f2310IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public boolean f23391Lil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final p247il.IL1Iii f2311Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final p247il.IL1Iii f2312L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final p247il.IL1Iii f2313iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final p247il.IL1Iii f2314lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f2315lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final p247il.IL1Iii f2316il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Path f23387IL1Iii = new Path();

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final ILil f2308ILl = new ILil();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    private void m2760il() {
        this.f23391Lil = false;
        this.f23386I1I.invalidateSelf();
    }

    @Override // p075L11I.I1I
    public void Ilil(List list, List list2) {
        for (int i = 0; i < list.size(); i++) {
            I1I i1i = (I1I) list.get(i);
            if (i1i instanceof lL) {
                lL lLVar = (lL) i1i;
                if (lLVar.m2776il() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f2308ILl.IL1Iii(lLVar);
                    lLVar.ILil(this);
                }
            }
        }
    }

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f23392IL1Iii;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            f23392IL1Iii = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23392IL1Iii[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public final void ILil() {
        double d;
        int iFloor = (int) Math.floor(((Float) this.f2313iILLL1.mo16391IiL()).floatValue());
        double radians = Math.toRadians((this.f2312L11I == null ? 0.0d : ((Float) r2.mo16391IiL()).floatValue()) - 90.0d);
        double d2 = iFloor;
        float fFloatValue = ((Float) this.f2314lIiI.mo16391IiL()).floatValue() / 100.0f;
        float fFloatValue2 = ((Float) this.f23388ILL.mo16391IiL()).floatValue();
        double d3 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d3);
        float fSin = (float) (Math.sin(radians) * d3);
        this.f23387IL1Iii.moveTo(fCos, fSin);
        double d4 = (float) (6.283185307179586d / d2);
        double d5 = radians + d4;
        double dCeil = Math.ceil(d2);
        int i = 0;
        while (i < dCeil) {
            float fCos2 = (float) (Math.cos(d5) * d3);
            int i2 = i;
            double d6 = d5;
            float fSin2 = (float) (d3 * Math.sin(d5));
            if (fFloatValue != 0.0f) {
                d = dCeil;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.f23387IL1Iii.cubicTo(fCos - (f * fCos3), fSin - (f * fSin3), fCos2 + (((float) Math.cos(dAtan22)) * f), fSin2 + (f * ((float) Math.sin(dAtan22))), fCos2, fSin2);
                fCos = fCos2;
                fSin = fSin2;
            } else {
                fSin = fSin2;
                d = dCeil;
                fCos = fCos2;
                this.f23387IL1Iii.lineTo(fCos, fSin);
            }
            d5 = d6 + d4;
            i = i2 + 1;
            dCeil = d;
        }
        PointF pointF = (PointF) this.f2310IiL.mo16391IiL();
        this.f23387IL1Iii.offset(pointF.x, pointF.y);
        this.f23387IL1Iii.close();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m2761L11I() {
        float f;
        float f2;
        int i;
        float fCos;
        float fSin;
        float f3;
        float f4;
        double d;
        float f5;
        int i2;
        float f6;
        double d2;
        float f7;
        float f8;
        double d3;
        float f9;
        float f10;
        float fFloatValue = ((Float) this.f2313iILLL1.mo16391IiL()).floatValue();
        double radians = Math.toRadians((this.f2312L11I == null ? 0.0d : ((Float) r2.mo16391IiL()).floatValue()) - 90.0d);
        double d4 = fFloatValue;
        float f11 = (float) (6.283185307179586d / d4);
        if (this.f2315lLi1LL) {
            f11 *= -1.0f;
        }
        float f12 = f11 / 2.0f;
        float f13 = fFloatValue - ((int) fFloatValue);
        int i3 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
        if (i3 != 0) {
            radians += (double) ((1.0f - f13) * f12);
        }
        float fFloatValue2 = ((Float) this.f23388ILL.mo16391IiL()).floatValue();
        float fFloatValue3 = ((Float) this.f2316il.mo16391IiL()).floatValue();
        p247il.IL1Iii iL1Iii = this.f2311Ll1;
        float fFloatValue4 = iL1Iii != null ? ((Float) iL1Iii.mo16391IiL()).floatValue() / 100.0f : 0.0f;
        p247il.IL1Iii iL1Iii2 = this.f2314lIiI;
        float fFloatValue5 = iL1Iii2 != null ? ((Float) iL1Iii2.mo16391IiL()).floatValue() / 100.0f : 0.0f;
        if (i3 != 0) {
            f5 = ((fFloatValue2 - fFloatValue3) * f13) + fFloatValue3;
            f2 = 0.0f;
            i = i3;
            double d5 = f5;
            f = 2.0f;
            float fCos2 = (float) (d5 * Math.cos(radians));
            fSin = (float) (d5 * Math.sin(radians));
            this.f23387IL1Iii.moveTo(fCos2, fSin);
            d = radians + ((double) ((f11 * f13) / 2.0f));
            f3 = f13;
            fCos = fCos2;
            f4 = f12;
        } else {
            f = 2.0f;
            f2 = 0.0f;
            i = i3;
            double d6 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d6);
            fSin = (float) (d6 * Math.sin(radians));
            this.f23387IL1Iii.moveTo(fCos, fSin);
            f3 = f13;
            f4 = f12;
            d = radians + ((double) f4);
            f5 = 0.0f;
        }
        double dCeil = Math.ceil(d4) * 2.0d;
        int i4 = 0;
        boolean z = false;
        double d7 = d;
        float f14 = fSin;
        float f15 = fCos;
        double d8 = d7;
        while (true) {
            double d9 = i4;
            if (d9 >= dCeil) {
                PointF pointF = (PointF) this.f2310IiL.mo16391IiL();
                this.f23387IL1Iii.offset(pointF.x, pointF.y);
                this.f23387IL1Iii.close();
                return;
            }
            float f16 = z ? fFloatValue2 : fFloatValue3;
            if (f5 == f2 || d9 != dCeil - 2.0d) {
                i2 = i4;
                f6 = f4;
            } else {
                i2 = i4;
                f6 = (f11 * f3) / f;
            }
            if (f5 == f2 || d9 != dCeil - 1.0d) {
                d2 = d9;
                f7 = f16;
            } else {
                d2 = d9;
                f7 = f5;
            }
            double d10 = f7;
            float fCos3 = (float) (d10 * Math.cos(d8));
            float f17 = f11;
            float fSin2 = (float) (d10 * Math.sin(d8));
            if (fFloatValue4 == f2 && fFloatValue5 == f2) {
                this.f23387IL1Iii.lineTo(fCos3, fSin2);
                f10 = fCos3;
                f9 = fSin2;
                f8 = f4;
                d3 = d8;
            } else {
                f8 = f4;
                d3 = d8;
                double dAtan2 = (float) (Math.atan2(f14, f15) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f18 = f15;
                float f19 = f14;
                f9 = fSin2;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin4 = (float) Math.sin(dAtan22);
                float f20 = z ? fFloatValue4 : fFloatValue5;
                float f21 = z ? fFloatValue5 : fFloatValue4;
                float f22 = (z ? fFloatValue3 : fFloatValue2) * f20 * 0.47829f;
                float f23 = fCos4 * f22;
                float f24 = f22 * fSin3;
                float f25 = (z ? fFloatValue2 : fFloatValue3) * f21 * 0.47829f;
                float f26 = fCos5 * f25;
                float f27 = f25 * fSin4;
                if (i != 0) {
                    if (i2 == 0) {
                        f23 *= f3;
                        f24 *= f3;
                    } else if (d2 == dCeil - 1.0d) {
                        f26 *= f3;
                        f27 *= f3;
                    }
                }
                f10 = fCos3;
                this.f23387IL1Iii.cubicTo(f18 - f23, f19 - f24, fCos3 + f26, f9 + f27, f10, f9);
            }
            d8 = d3 + ((double) f6);
            z = !z;
            i4 = i2 + 1;
            f4 = f8;
            f15 = f10;
            f14 = f9;
            f11 = f17;
        }
    }

    @Override // p075L11I.I1I
    public String getName() {
        return this.f23389ILil;
    }

    @Override // p075L11I.InterfaceC1305ILl
    public Path getPath() {
        if (this.f23391Lil) {
            return this.f23387IL1Iii;
        }
        this.f23387IL1Iii.reset();
        if (this.f23390Ilil) {
            this.f23391Lil = true;
            return this.f23387IL1Iii;
        }
        int i = IL1Iii.f23392IL1Iii[this.f2309IL.ordinal()];
        if (i == 1) {
            m2761L11I();
        } else if (i == 2) {
            ILil();
        }
        this.f23387IL1Iii.close();
        this.f2308ILl.ILil(this.f23387IL1Iii);
        this.f23391Lil = true;
        return this.f23387IL1Iii;
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, I1I i1i) {
        p247il.IL1Iii iL1Iii;
        p247il.IL1Iii iL1Iii2;
        if (obj == L1l.f24570I11L) {
            this.f2313iILLL1.m16389ILl(i1i);
            return;
        }
        if (obj == L1l.f24583llliI) {
            this.f2312L11I.m16389ILl(i1i);
            return;
        }
        if (obj == L1l.f3585ILl) {
            this.f2310IiL.m16389ILl(i1i);
            return;
        }
        if (obj == L1l.f3607l && (iL1Iii2 = this.f2316il) != null) {
            iL1Iii2.m16389ILl(i1i);
            return;
        }
        if (obj == L1l.f36101) {
            this.f23388ILL.m16389ILl(i1i);
            return;
        }
        if (obj == L1l.f3595LlLLL && (iL1Iii = this.f2311Ll1) != null) {
            iL1Iii.m16389ILl(i1i);
        } else if (obj == L1l.f3600lIII) {
            this.f2314lIiI.m16389ILl(i1i);
        }
    }

    public Lil(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, PolystarShape polystarShape) {
        this.f23386I1I = c1750LLlI1;
        this.f23389ILil = polystarShape.m3691IL();
        PolystarShape.Type typeM3697il = polystarShape.m3697il();
        this.f2309IL = typeM3697il;
        this.f23390Ilil = polystarShape.ILL();
        this.f2315lLi1LL = polystarShape.m3693Ll1();
        p247il.IL1Iii IL1Iii2 = polystarShape.m3695iILLL1().IL1Iii();
        this.f2313iILLL1 = IL1Iii2;
        p247il.IL1Iii IL1Iii3 = polystarShape.m3692IiL().IL1Iii();
        this.f2310IiL = IL1Iii3;
        p247il.IL1Iii IL1Iii4 = polystarShape.m3694L11I().IL1Iii();
        this.f2312L11I = IL1Iii4;
        p247il.IL1Iii IL1Iii5 = polystarShape.Ilil().IL1Iii();
        this.f23388ILL = IL1Iii5;
        p247il.IL1Iii IL1Iii6 = polystarShape.m3696lLi1LL().IL1Iii();
        this.f2314lIiI = IL1Iii6;
        PolystarShape.Type type = PolystarShape.Type.STAR;
        if (typeM3697il == type) {
            this.f2316il = polystarShape.ILil().IL1Iii();
            this.f2311Ll1 = polystarShape.I1I().IL1Iii();
        } else {
            this.f2316il = null;
            this.f2311Ll1 = null;
        }
        iL1Iii.m3713L11I(IL1Iii2);
        iL1Iii.m3713L11I(IL1Iii3);
        iL1Iii.m3713L11I(IL1Iii4);
        iL1Iii.m3713L11I(IL1Iii5);
        iL1Iii.m3713L11I(IL1Iii6);
        if (typeM3697il == type) {
            iL1Iii.m3713L11I(this.f2316il);
            iL1Iii.m3713L11I(this.f2311Ll1);
        }
        IL1Iii2.IL1Iii(this);
        IL1Iii3.IL1Iii(this);
        IL1Iii4.IL1Iii(this);
        IL1Iii5.IL1Iii(this);
        IL1Iii6.IL1Iii(this);
        if (typeM3697il == type) {
            this.f2316il.IL1Iii(this);
            this.f2311Ll1.IL1Iii(this);
        }
    }

    @Override // 丨il.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo2393IL() {
        m2760il();
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo2719iILLL1(IL il2, int i, List list, IL il3) {
        AbstractC3359il.ILL(il2, i, list, il3, this);
    }
}
