package com.airbnb.lottie.model.layer;

import Lil.C1284lIII;
import Lil.C1285LLlI1;
import Lil.L111;
import Lil.LL1IL;
import Lil.LlLLL;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.I1I;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import iIi1.ILL;
import iIi1.iILLL1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p075L11I.lLi1LL;
import p247il.IL;
import p247il.IL1Iii;
import p247il.L11I;
import p247il.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IL1Iii implements lLi1LL, IL1Iii.ILil, p070Ll1.lLi1LL {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public final List f24640I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public IL1Iii f24641I11li1;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final RectF f24644ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final String f3656ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Paint f24646Ilil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Paint f3658IiL;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public BlurMaskFilter f24647LL1IL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final Matrix f24648Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final C1750LLlI1 f24649LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final RectF f3659Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final RectF f3660L11I;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public Paint f3661LlLLL;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public IL f24650iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public IL1Iii f24651iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Paint f3662iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final RectF f3663lIiI;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public float f3664lIII;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public L11I f3665lIlii;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public final llL1ii f24652llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final Layer f3666llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Paint f3667lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final RectF f3668il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public List f3669lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean f3670l;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean f36711;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Path f24643IL1Iii = new Path();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Matrix f24645ILil = new Matrix();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Matrix f24642I1I = new Matrix();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Paint f3657IL = new p032IiL.IL1Iii(1);

    @Override // p075L11I.I1I
    public void Ilil(List list, List list2) {
    }

    public abstract void iIlLiL(Canvas canvas, Matrix matrix, int i);

    public void llI(p070Ll1.IL il2, int i, List list, p070Ll1.IL il3) {
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static /* synthetic */ class C0134IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f24653IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final /* synthetic */ int[] f24654ILil;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            f24654ILil = iArr;
            try {
                iArr[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24654ILil[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24654ILil[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24654ILil[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            f24653IL1Iii = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24653IL1Iii[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24653IL1Iii[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f24653IL1Iii[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f24653IL1Iii[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f24653IL1Iii[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f24653IL1Iii[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public static IL1Iii I11li1(ILil iLil, Layer layer, C1750LLlI1 c1750LLlI1, com.airbnb.lottie.L11I l11i) {
        switch (C0134IL1Iii.f24653IL1Iii[layer.m3737lLi1LL().ordinal()]) {
            case 1:
                return new LL1IL(c1750LLlI1, layer, iLil);
            case 2:
                return new ILil(c1750LLlI1, layer, l11i.Lil(layer.m3734lIiI()), l11i);
            case 3:
                return new L111(c1750LLlI1, layer);
            case 4:
                return new LlLLL(c1750LLlI1, layer);
            case 5:
                return new C1284lIII(c1750LLlI1, layer);
            case 6:
                return new C1285LLlI1(c1750LLlI1, layer);
            default:
                iILLL1.I1I("Unknown layer type " + layer.m3737lLi1LL());
                return null;
        }
    }

    public BlurMaskFilter I11L(float f) {
        if (this.f3664lIII == f) {
            return this.f24647LL1IL;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f24647LL1IL = blurMaskFilter;
        this.f3664lIII = f;
        return blurMaskFilter;
    }

    @Override // p075L11I.lLi1LL
    public void I1I(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        I1I.IL1Iii(this.f3656ILl);
        if (!this.f3670l || this.f3666llL1ii.llliI()) {
            I1I.ILil(this.f3656ILl);
            return;
        }
        m3719lIlii();
        I1I.IL1Iii("Layer#parentMatrix");
        this.f24645ILil.reset();
        this.f24645ILil.set(matrix);
        for (int size = this.f3669lL.size() - 1; size >= 0; size--) {
            this.f24645ILil.preConcat(((IL1Iii) this.f3669lL.get(size)).f24652llliI.m16416lLi1LL());
        }
        I1I.ILil("Layer#parentMatrix");
        int iIntValue = (int) ((((i / 255.0f) * (this.f24652llliI.m16413IiL() == null ? 100 : ((Integer) this.f24652llliI.m16413IiL().mo16391IiL()).intValue())) / 100.0f) * 255.0f);
        if (!m3714LlLLL() && !m37261()) {
            this.f24645ILil.preConcat(this.f24652llliI.m16416lLi1LL());
            I1I.IL1Iii("Layer#drawLayer");
            iIlLiL(canvas, this.f24645ILil, iIntValue);
            I1I.ILil("Layer#drawLayer");
            m3725LLlI1(I1I.ILil(this.f3656ILl));
            return;
        }
        I1I.IL1Iii("Layer#computeBounds");
        IL1Iii(this.f3660L11I, this.f24645ILil, false);
        LL1IL(this.f3660L11I, matrix);
        this.f24645ILil.preConcat(this.f24652llliI.m16416lLi1LL());
        m3718lIII(this.f3660L11I, this.f24645ILil);
        this.f3668il.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f24642I1I);
        if (!this.f24642I1I.isIdentity()) {
            Matrix matrix2 = this.f24642I1I;
            matrix2.invert(matrix2);
            this.f24642I1I.mapRect(this.f3668il);
        }
        if (!this.f3660L11I.intersect(this.f3668il)) {
            this.f3660L11I.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        I1I.ILil("Layer#computeBounds");
        if (this.f3660L11I.width() >= 1.0f && this.f3660L11I.height() >= 1.0f) {
            I1I.IL1Iii("Layer#saveLayer");
            this.f3657IL.setAlpha(255);
            ILL.m10118lIiI(canvas, this.f3660L11I, this.f3657IL);
            I1I.ILil("Layer#saveLayer");
            iIi1(canvas);
            I1I.IL1Iii("Layer#drawLayer");
            iIlLiL(canvas, this.f24645ILil, iIntValue);
            I1I.ILil("Layer#drawLayer");
            if (m37261()) {
                Lil(canvas, this.f24645ILil);
            }
            if (m3714LlLLL()) {
                I1I.IL1Iii("Layer#drawMatte");
                I1I.IL1Iii("Layer#saveLayer");
                ILL.m10112ILl(canvas, this.f3660L11I, this.f3662iILLL1, 19);
                I1I.ILil("Layer#saveLayer");
                iIi1(canvas);
                this.f24651iIlLiL.I1I(canvas, matrix, iIntValue);
                I1I.IL1Iii("Layer#restoreLayer");
                canvas.restore();
                I1I.ILil("Layer#restoreLayer");
                I1I.ILil("Layer#drawMatte");
            }
            I1I.IL1Iii("Layer#restoreLayer");
            canvas.restore();
            I1I.ILil("Layer#restoreLayer");
        }
        if (this.f36711 && (paint = this.f3661LlLLL) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f3661LlLLL.setColor(-251901);
            this.f3661LlLLL.setStrokeWidth(4.0f);
            canvas.drawRect(this.f3660L11I, this.f3661LlLLL);
            this.f3661LlLLL.setStyle(Paint.Style.FILL);
            this.f3661LlLLL.setColor(1357638635);
            canvas.drawRect(this.f3660L11I, this.f3661LlLLL);
        }
        m3725LLlI1(I1I.ILil(this.f3656ILl));
    }

    @Override // p075L11I.lLi1LL
    public void IL1Iii(RectF rectF, Matrix matrix, boolean z) {
        this.f3660L11I.set(0.0f, 0.0f, 0.0f, 0.0f);
        m3719lIlii();
        this.f24648Lil.set(matrix);
        if (z) {
            List list = this.f3669lL;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f24648Lil.preConcat(((IL1Iii) this.f3669lL.get(size)).f24652llliI.m16416lLi1LL());
                }
            } else {
                IL1Iii iL1Iii = this.f24641I11li1;
                if (iL1Iii != null) {
                    this.f24648Lil.preConcat(iL1Iii.f24652llliI.m16416lLi1LL());
                }
            }
        }
        this.f24648Lil.preConcat(this.f24652llliI.m16416lLi1LL());
    }

    public final void ILL(Canvas canvas, Matrix matrix, p247il.IL1Iii iL1Iii, p247il.IL1Iii iL1Iii2) {
        ILL.m10118lIiI(canvas, this.f3660L11I, this.f24646Ilil);
        this.f24643IL1Iii.set((Path) iL1Iii.mo16391IiL());
        this.f24643IL1Iii.transform(matrix);
        this.f3657IL.setAlpha((int) (((Integer) iL1Iii2.mo16391IiL()).intValue() * 2.55f));
        canvas.drawPath(this.f24643IL1Iii, this.f3657IL);
        canvas.restore();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m3707ILl(Canvas canvas, Matrix matrix, p247il.IL1Iii iL1Iii, p247il.IL1Iii iL1Iii2) {
        ILL.m10118lIiI(canvas, this.f3660L11I, this.f3667lLi1LL);
        canvas.drawRect(this.f3660L11I, this.f3657IL);
        this.f3667lLi1LL.setAlpha((int) (((Integer) iL1Iii2.mo16391IiL()).intValue() * 2.55f));
        this.f24643IL1Iii.set((Path) iL1Iii.mo16391IiL());
        this.f24643IL1Iii.transform(matrix);
        canvas.drawPath(this.f24643IL1Iii, this.f3667lLi1LL);
        canvas.restore();
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void mo3708IIi(float f) {
        this.f24652llliI.m16417il(f);
        if (this.f3665lIlii != null) {
            for (int i = 0; i < this.f3665lIlii.IL1Iii().size(); i++) {
                ((p247il.IL1Iii) this.f3665lIlii.IL1Iii().get(i)).mo16395lIiI(f);
            }
        }
        IL il2 = this.f24650iIi1;
        if (il2 != null) {
            il2.mo16395lIiI(f);
        }
        IL1Iii iL1Iii = this.f24651iIlLiL;
        if (iL1Iii != null) {
            iL1Iii.mo3708IIi(f);
        }
        for (int i2 = 0; i2 < this.f24640I11L.size(); i2++) {
            ((p247il.IL1Iii) this.f24640I11L.get(i2)).mo16395lIiI(f);
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m3709L111() {
        this.f24649LlLI1.invalidateSelf();
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m3710LIll(boolean z) {
        if (z != this.f3670l) {
            this.f3670l = z;
            m3709L111();
        }
    }

    public final void Lil(Canvas canvas, Matrix matrix) {
        I1I.IL1Iii("Layer#saveLayer");
        ILL.m10112ILl(canvas, this.f3660L11I, this.f24646Ilil, 19);
        if (Build.VERSION.SDK_INT < 28) {
            iIi1(canvas);
        }
        I1I.ILil("Layer#saveLayer");
        for (int i = 0; i < this.f3665lIlii.ILil().size(); i++) {
            Mask mask = (Mask) this.f3665lIlii.ILil().get(i);
            p247il.IL1Iii iL1Iii = (p247il.IL1Iii) this.f3665lIlii.IL1Iii().get(i);
            p247il.IL1Iii iL1Iii2 = (p247il.IL1Iii) this.f3665lIlii.I1I().get(i);
            int i2 = C0134IL1Iii.f24654ILil[mask.IL1Iii().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.f3657IL.setColor(ViewCompat.MEASURED_STATE_MASK);
                        this.f3657IL.setAlpha(255);
                        canvas.drawRect(this.f3660L11I, this.f3657IL);
                    }
                    if (mask.m3689IL()) {
                        m3707ILl(canvas, matrix, iL1Iii, iL1Iii2);
                    } else {
                        LlLI1(canvas, matrix, iL1Iii);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (mask.m3689IL()) {
                            m3711Ll1(canvas, matrix, iL1Iii, iL1Iii2);
                        } else {
                            m3722il(canvas, matrix, iL1Iii, iL1Iii2);
                        }
                    }
                } else if (mask.m3689IL()) {
                    m3717lIiI(canvas, matrix, iL1Iii, iL1Iii2);
                } else {
                    ILL(canvas, matrix, iL1Iii, iL1Iii2);
                }
            } else if (m3720llL1ii()) {
                this.f3657IL.setAlpha(255);
                canvas.drawRect(this.f3660L11I, this.f3657IL);
            }
        }
        I1I.IL1Iii("Layer#restoreLayer");
        canvas.restore();
        I1I.ILil("Layer#restoreLayer");
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m3711Ll1(Canvas canvas, Matrix matrix, p247il.IL1Iii iL1Iii, p247il.IL1Iii iL1Iii2) {
        ILL.m10118lIiI(canvas, this.f3660L11I, this.f3657IL);
        canvas.drawRect(this.f3660L11I, this.f3657IL);
        this.f24643IL1Iii.set((Path) iL1Iii.mo16391IiL());
        this.f24643IL1Iii.transform(matrix);
        this.f3657IL.setAlpha((int) (((Integer) iL1Iii2.mo16391IiL()).intValue() * 2.55f));
        canvas.drawPath(this.f24643IL1Iii, this.f3667lLi1LL);
        canvas.restore();
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void mo3712L1l(boolean z) {
        if (z && this.f3661LlLLL == null) {
            this.f3661LlLLL = new p032IiL.IL1Iii();
        }
        this.f36711 = z;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m3713L11I(p247il.IL1Iii iL1Iii) {
        if (iL1Iii == null) {
            return;
        }
        this.f24640I11L.add(iL1Iii);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m3714LlLLL() {
        return this.f24651iIlLiL != null;
    }

    @Override // p075L11I.I1I
    public String getName() {
        return this.f3666llL1ii.m3732L11I();
    }

    public final void iIi1(Canvas canvas) {
        I1I.IL1Iii("Layer#clearLayer");
        RectF rectF = this.f3660L11I;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f3658IiL);
        I1I.ILil("Layer#clearLayer");
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo2719iILLL1(p070Ll1.IL il2, int i, List list, p070Ll1.IL il3) {
        IL1Iii iL1Iii = this.f24651iIlLiL;
        if (iL1Iii != null) {
            p070Ll1.IL ilIL1Iii = il3.IL1Iii(iL1Iii.getName());
            if (il2.I1I(this.f24651iIlLiL.getName(), i)) {
                list.add(ilIL1Iii.m2716L11I(this.f24651iIlLiL));
            }
            if (il2.m2715IiL(getName(), i)) {
                this.f24651iIlLiL.llI(il2, il2.Ilil(this.f24651iIlLiL.getName(), i) + i, list, ilIL1Iii);
            }
        }
        if (il2.m2717iILLL1(getName(), i)) {
            if (!"__container".equals(getName())) {
                il3 = il3.IL1Iii(getName());
                if (il2.I1I(getName(), i)) {
                    list.add(il3.m2716L11I(this));
                }
            }
            if (il2.m2715IiL(getName(), i)) {
                llI(il2, i + il2.Ilil(getName(), i), list, il3);
            }
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final void m3715ill() {
        if (this.f3666llL1ii.Ilil().isEmpty()) {
            m3710LIll(true);
            return;
        }
        IL il2 = new IL(this.f3666llL1ii.Ilil());
        this.f24650iIi1 = il2;
        il2.m16392Ll1();
        this.f24650iIi1.IL1Iii(new IL1Iii.ILil() { // from class: Lil.丨丨丨1丨
            @Override // 丨il.IL1Iii.ILil
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
            public final void mo2393IL() {
                com.airbnb.lottie.model.layer.IL1Iii iL1Iii = this.f23044IL1Iii;
                iL1Iii.m3710LIll(iL1Iii.f24650iIi1.LlLI1() == 1.0f);
            }
        });
        m3710LIll(((Float) this.f24650iIi1.mo16391IiL()).floatValue() == 1.0f);
        m3713L11I(this.f24650iIi1);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m3716l1IIi1(IL1Iii iL1Iii) {
        this.f24651iIlLiL = iL1Iii;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m3717lIiI(Canvas canvas, Matrix matrix, p247il.IL1Iii iL1Iii, p247il.IL1Iii iL1Iii2) {
        ILL.m10118lIiI(canvas, this.f3660L11I, this.f24646Ilil);
        canvas.drawRect(this.f3660L11I, this.f3657IL);
        this.f3667lLi1LL.setAlpha((int) (((Integer) iL1Iii2.mo16391IiL()).intValue() * 2.55f));
        this.f24643IL1Iii.set((Path) iL1Iii.mo16391IiL());
        this.f24643IL1Iii.transform(matrix);
        canvas.drawPath(this.f24643IL1Iii, this.f3667lLi1LL);
        canvas.restore();
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m3718lIII(RectF rectF, Matrix matrix) {
        this.f24644ILL.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (m37261()) {
            int size = this.f3665lIlii.ILil().size();
            for (int i = 0; i < size; i++) {
                Mask mask = (Mask) this.f3665lIlii.ILil().get(i);
                Path path = (Path) ((p247il.IL1Iii) this.f3665lIlii.IL1Iii().get(i)).mo16391IiL();
                if (path != null) {
                    this.f24643IL1Iii.set(path);
                    this.f24643IL1Iii.transform(matrix);
                    int i2 = C0134IL1Iii.f24654ILil[mask.IL1Iii().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        return;
                    }
                    if ((i2 == 3 || i2 == 4) && mask.m3689IL()) {
                        return;
                    }
                    this.f24643IL1Iii.computeBounds(this.f3663lIiI, false);
                    if (i == 0) {
                        this.f24644ILL.set(this.f3663lIiI);
                    } else {
                        RectF rectF2 = this.f24644ILL;
                        rectF2.set(Math.min(rectF2.left, this.f3663lIiI.left), Math.min(this.f24644ILL.top, this.f3663lIiI.top), Math.max(this.f24644ILL.right, this.f3663lIiI.right), Math.max(this.f24644ILL.bottom, this.f3663lIiI.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f24644ILL)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m3719lIlii() {
        if (this.f3669lL != null) {
            return;
        }
        if (this.f24641I11li1 == null) {
            this.f3669lL = Collections.EMPTY_LIST;
            return;
        }
        this.f3669lL = new ArrayList();
        for (IL1Iii iL1Iii = this.f24641I11li1; iL1Iii != null; iL1Iii = iL1Iii.f24641I11li1) {
            this.f3669lL.add(iL1Iii);
        }
    }

    public p173llL1ii.ILL llliI() {
        return this.f3666llL1ii.I1I();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m3720llL1ii() {
        if (this.f3665lIlii.IL1Iii().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.f3665lIlii.ILil().size(); i++) {
            if (((Mask) this.f3665lIlii.ILil().get(i)).IL1Iii() != Mask.MaskMode.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, iIlLiL.I1I i1i) {
        this.f24652llliI.I1I(obj, i1i);
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m3721iILLl(IL1Iii iL1Iii) {
        this.f24641I11li1 = iL1Iii;
    }

    /* JADX INFO: renamed from: 丨lL */
    public p014ILl.IL1Iii mo2380lL() {
        return this.f3666llL1ii.IL1Iii();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public Layer m3723l() {
        return this.f3666llL1ii;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m3724(p247il.IL1Iii iL1Iii) {
        this.f24640I11L.remove(iL1Iii);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m3725LLlI1(float f) {
        this.f24649LlLI1.m3814LLlI1().m3651ILl().IL1Iii(this.f3666llL1ii.m3732L11I(), f);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m37261() {
        L11I l11i = this.f3665lIlii;
        return (l11i == null || l11i.IL1Iii().isEmpty()) ? false : true;
    }

    public IL1Iii(C1750LLlI1 c1750LLlI1, Layer layer) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f24646Ilil = new p032IiL.IL1Iii(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f3667lLi1LL = new p032IiL.IL1Iii(1, mode2);
        p032IiL.IL1Iii iL1Iii = new p032IiL.IL1Iii(1);
        this.f3662iILLL1 = iL1Iii;
        this.f3658IiL = new p032IiL.IL1Iii(PorterDuff.Mode.CLEAR);
        this.f3660L11I = new RectF();
        this.f3668il = new RectF();
        this.f24644ILL = new RectF();
        this.f3659Ll1 = new RectF();
        this.f3663lIiI = new RectF();
        this.f24648Lil = new Matrix();
        this.f24640I11L = new ArrayList();
        this.f3670l = true;
        this.f3664lIII = 0.0f;
        this.f24649LlLI1 = c1750LLlI1;
        this.f3666llL1ii = layer;
        this.f3656ILl = layer.m3732L11I() + "#draw";
        if (layer.m3730IiL() == Layer.MatteType.INVERT) {
            iL1Iii.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            iL1Iii.setXfermode(new PorterDuffXfermode(mode));
        }
        llL1ii lll1iiILil = layer.I11L().ILil();
        this.f24652llliI = lll1iiILil;
        lll1iiILil.ILil(this);
        if (layer.m3733iILLL1() != null && !layer.m3733iILLL1().isEmpty()) {
            L11I l11i = new L11I(layer.m3733iILLL1());
            this.f3665lIlii = l11i;
            Iterator it = l11i.IL1Iii().iterator();
            while (it.hasNext()) {
                ((p247il.IL1Iii) it.next()).IL1Iii(this);
            }
            for (p247il.IL1Iii iL1Iii2 : this.f3665lIlii.I1I()) {
                m3713L11I(iL1Iii2);
                iL1Iii2.IL1Iii(this);
            }
        }
        m3715ill();
    }

    @Override // 丨il.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo2393IL() {
        m3709L111();
    }

    public final void LL1IL(RectF rectF, Matrix matrix) {
        if (m3714LlLLL() && this.f3666llL1ii.m3730IiL() != Layer.MatteType.INVERT) {
            this.f3659Ll1.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f24651iIlLiL.IL1Iii(this.f3659Ll1, matrix, true);
            if (!rectF.intersect(this.f3659Ll1)) {
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
    }

    public final void LlLI1(Canvas canvas, Matrix matrix, p247il.IL1Iii iL1Iii) {
        this.f24643IL1Iii.set((Path) iL1Iii.mo16391IiL());
        this.f24643IL1Iii.transform(matrix);
        canvas.drawPath(this.f24643IL1Iii, this.f3667lLi1LL);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m3722il(Canvas canvas, Matrix matrix, p247il.IL1Iii iL1Iii, p247il.IL1Iii iL1Iii2) {
        this.f24643IL1Iii.set((Path) iL1Iii.mo16391IiL());
        this.f24643IL1Iii.transform(matrix);
        this.f3657IL.setAlpha((int) (((Integer) iL1Iii2.mo16391IiL()).intValue() * 2.55f));
        canvas.drawPath(this.f24643IL1Iii, this.f3657IL);
    }
}
