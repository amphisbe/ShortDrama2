package p247il;

import android.graphics.Color;
import android.graphics.Paint;
import iIlLiL.ILil;
import p173llL1ii.ILL;
import p247il.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class I1I implements IL1Iii.ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final p247il.IL1Iii f33605I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii.ILil f33606IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p247il.IL1Iii f33607ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final p247il.IL1Iii f33608Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final p247il.IL1Iii f19822IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f19823iILLL1 = true;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final p247il.IL1Iii f19824lLi1LL;

    public class IL1Iii extends iIlLiL.I1I {

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ iIlLiL.I1I f19825IL;

        public IL1Iii(iIlLiL.I1I i1i) {
            this.f19825IL = i1i;
        }

        @Override // iIlLiL.I1I
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Float IL1Iii(ILil iLil) {
            Float f = (Float) this.f19825IL.IL1Iii(iLil);
            if (f == null) {
                return null;
            }
            return Float.valueOf(f.floatValue() * 2.55f);
        }
    }

    @Override // 丨il.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo2393IL() {
        this.f19823iILLL1 = true;
        this.f33606IL1Iii.mo2393IL();
    }

    public void I1I(iIlLiL.I1I i1i) {
        this.f19822IL.m16389ILl(i1i);
    }

    public void IL1Iii(Paint paint) {
        if (this.f19823iILLL1) {
            this.f19823iILLL1 = false;
            double dFloatValue = ((double) ((Float) this.f19822IL.mo16391IiL()).floatValue()) * 0.017453292519943295d;
            float fFloatValue = ((Float) this.f33608Ilil.mo16391IiL()).floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = ((Integer) this.f33607ILil.mo16391IiL()).intValue();
            paint.setShadowLayer(((Float) this.f19824lLi1LL.mo16391IiL()).floatValue(), fSin, fCos, Color.argb(Math.round(((Float) this.f33605I1I.mo16391IiL()).floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    public void ILil(iIlLiL.I1I i1i) {
        this.f33607ILil.m16389ILl(i1i);
    }

    public void Ilil(iIlLiL.I1I i1i) {
        this.f33608Ilil.m16389ILl(i1i);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m16386iILLL1(iIlLiL.I1I i1i) {
        this.f19824lLi1LL.m16389ILl(i1i);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m16387lLi1LL(iIlLiL.I1I i1i) {
        if (i1i == null) {
            this.f33605I1I.m16389ILl(null);
        } else {
            this.f33605I1I.m16389ILl(new IL1Iii(i1i));
        }
    }

    public I1I(IL1Iii.ILil iLil, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, ILL ill) {
        this.f33606IL1Iii = iLil;
        p247il.IL1Iii IL1Iii2 = ill.IL1Iii().IL1Iii();
        this.f33607ILil = IL1Iii2;
        IL1Iii2.IL1Iii(this);
        iL1Iii.m3713L11I(IL1Iii2);
        p247il.IL1Iii IL1Iii3 = ill.m13677IL().IL1Iii();
        this.f33605I1I = IL1Iii3;
        IL1Iii3.IL1Iii(this);
        iL1Iii.m3713L11I(IL1Iii3);
        p247il.IL1Iii IL1Iii4 = ill.ILil().IL1Iii();
        this.f19822IL = IL1Iii4;
        IL1Iii4.IL1Iii(this);
        iL1Iii.m3713L11I(IL1Iii4);
        p247il.IL1Iii IL1Iii5 = ill.I1I().IL1Iii();
        this.f33608Ilil = IL1Iii5;
        IL1Iii5.IL1Iii(this);
        iL1Iii.m3713L11I(IL1Iii5);
        p247il.IL1Iii IL1Iii6 = ill.Ilil().IL1Iii();
        this.f19824lLi1LL = IL1Iii6;
        IL1Iii6.IL1Iii(this);
        iL1Iii.m3713L11I(IL1Iii6);
    }
}
