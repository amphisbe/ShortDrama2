package com.airbnb.lottie;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.thinkup.core.common.n.mo;
import iIi1.AbstractC3359il;
import iIi1.IiL;
import iIi1.iILLL1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p070Ll1.IL;

/* JADX INFO: renamed from: com.airbnb.lottie.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C1750LLlI1 extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public boolean f24683I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public RectF f24684I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public ILL.ILil f3708I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f3709IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public String f3710ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f3711I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f3712L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public Bitmap f24685L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public RectF f24686LI11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public com.airbnb.lottie.model.layer.ILil f3713LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public boolean f24687LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ArrayList f24688LLL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public Matrix f24689LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public Matrix f24690Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f3714LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean f3715LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f24691i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f24692iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ValueAnimator.AnimatorUpdateListener f3716iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public boolean f24693iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public RectF f3717iIl1il;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public RenderMode f3718iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean f3719iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f3720ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public Paint f24694ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public L11I f3721ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public Rect f24695l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public Rect f3722lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public Canvas f24696lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public I1I f3723lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public ILL.IL1Iii f3724li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final Matrix f3725i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public Rect f3726i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final IiL f3727;

    /* JADX INFO: renamed from: com.airbnb.lottie.丨丨LLlI1$I1I */
    public enum I1I {
        NONE,
        PLAY,
        RESUME
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.丨丨LLlI1$IL1Iii */
    public class IL1Iii implements ValueAnimator.AnimatorUpdateListener {
        public IL1Iii() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (C1750LLlI1.this.f3713LIl != null) {
                C1750LLlI1.this.f3713LIl.mo3708IIi(C1750LLlI1.this.f3727.m10133il());
            }
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.丨丨LLlI1$ILil */
    public interface ILil {
        void IL1Iii(L11I l11i);
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public L11 m3774I1L11L() {
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public void m3792iil1(L11 l112) {
    }

    public void I1(boolean z) {
        this.f3719iiIIi11 = z;
    }

    public final void I11L(Canvas canvas) {
        com.airbnb.lottie.model.layer.ILil iLil = this.f3713LIl;
        L11I l11i = this.f3721ill;
        if (iLil == null || l11i == null) {
            return;
        }
        this.f3725i11i.reset();
        if (!getBounds().isEmpty()) {
            this.f3725i11i.preScale(r2.width() / l11i.ILil().width(), r2.height() / l11i.ILil().height());
        }
        iLil.I1I(canvas, this.f3725i11i, this.f24692iI);
    }

    public final void I11li1(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void I1IILIIL(boolean z) {
        this.f3714LlIl = z;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public RenderMode m3775IIiI() {
        return this.f24683I1 ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    public void ILI1Ll(boolean z) {
        this.f3715LlLiLL = z;
        L11I l11i = this.f3721ill;
        if (l11i != null) {
            l11i.m3662lL(z);
        }
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public List m3777I(IL il2) {
        if (this.f3713LIl == null) {
            iILLL1.I1I("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f3713LIl.mo2719iILLL1(il2, 0, arrayList, new IL(new String[0]));
        return arrayList;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public C0135 m3778IIi(String str) {
        L11I l11i = this.f3721ill;
        if (l11i == null) {
            return null;
        }
        return (C0135) l11i.m3661il().get(str);
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public C1747ill m3779L11() {
        L11I l11i = this.f3721ill;
        if (l11i != null) {
            return l11i.m3651ILl();
        }
        return null;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean m3780L111() {
        return this.f3720ili11;
    }

    public boolean L1iI1(L11I l11i) {
        if (this.f3721ill == l11i) {
            return false;
        }
        this.f24687LL = true;
        iIi1();
        this.f3721ill = l11i;
        m3800lIlii();
        this.f3727.m10124L1l(l11i);
        m3802l(this.f3727.getAnimatedFraction());
        Iterator it = new ArrayList(this.f24688LLL).iterator();
        while (it.hasNext()) {
            ILil iLil = (ILil) it.next();
            if (iLil != null) {
                iLil.IL1Iii(l11i);
            }
            it.remove();
        }
        this.f24688LLL.clear();
        l11i.m3662lL(this.f3715LlLiLL);
        iIlLiL();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void LI11(final String str) {
        L11I l11i = this.f3721ill;
        if (l11i == null) {
            this.f24688LLL.add(new ILil() { // from class: com.airbnb.lottie.I11L
                @Override // com.airbnb.lottie.C1750LLlI1.ILil
                public final void IL1Iii(L11I l11i2) {
                    this.f24542IL1Iii.LI11(str);
                }
            });
            return;
        }
        p070Ll1.IiL iiLM3654Ll1 = l11i.m3654Ll1(str);
        if (iiLM3654Ll1 != null) {
            m3788iIl1il((int) (iiLM3654Ll1.f23329ILil + iiLM3654Ll1.f23327I1I));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + mo.ono);
    }

    public void LII(int i) {
        this.f3727.setRepeatCount(i);
    }

    public void LIlLi(int i) {
        this.f3727.setRepeatMode(i);
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public void m3781LIl() {
        this.f24688LLL.clear();
        this.f3727.I11L();
        if (isVisible()) {
            return;
        }
        this.f3723lliiI1 = I1I.NONE;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public boolean m3782LIll() {
        return this.f24691i1;
    }

    public void LL(final String str) {
        L11I l11i = this.f3721ill;
        if (l11i == null) {
            this.f24688LLL.add(new ILil() { // from class: com.airbnb.lottie.lI丨lii
                @Override // com.airbnb.lottie.C1750LLlI1.ILil
                public final void IL1Iii(L11I l11i2) {
                    this.f24603IL1Iii.LL(str);
                }
            });
            return;
        }
        p070Ll1.IiL iiLM3654Ll1 = l11i.m3654Ll1(str);
        if (iiLM3654Ll1 != null) {
            int i = (int) iiLM3654Ll1.f23329ILil;
            Liil1L1l(i, ((int) iiLM3654Ll1.f23327I1I) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + mo.ono);
        }
    }

    public int LLL() {
        return this.f3727.getRepeatMode();
    }

    public void LiL1(final float f) {
        L11I l11i = this.f3721ill;
        if (l11i == null) {
            this.f24688LLL.add(new ILil() { // from class: com.airbnb.lottie.iIlLiL
                @Override // com.airbnb.lottie.C1750LLlI1.ILil
                public final void IL1Iii(L11I l11i2) {
                    this.f24596IL1Iii.LiL1(f);
                }
            });
        } else {
            this.f3727.m10122IIi(AbstractC3359il.m10141L11I(l11i.LlLI1(), this.f3721ill.m3660lLi1LL(), f));
        }
    }

    public void Liil1L1l(final int i, final int i2) {
        if (this.f3721ill == null) {
            this.f24688LLL.add(new ILil() { // from class: com.airbnb.lottie.I11li1
                @Override // com.airbnb.lottie.C1750LLlI1.ILil
                public final void IL1Iii(L11I l11i) {
                    this.f24545IL1Iii.Liil1L1l(i, i2);
                }
            });
        } else {
            this.f3727.m10137(i, i2 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public float m3783LlIl() {
        return this.f3727.m10133il();
    }

    public void LlLI1(final IL il2, final Object obj, final iIlLiL.I1I i1i) {
        com.airbnb.lottie.model.layer.ILil iLil = this.f3713LIl;
        if (iLil == null) {
            this.f24688LLL.add(new ILil() { // from class: com.airbnb.lottie.iIi1
                @Override // com.airbnb.lottie.C1750LLlI1.ILil
                public final void IL1Iii(L11I l11i) {
                    this.f24594IL1Iii.LlLI1(il2, obj, i1i);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (il2 == IL.f23324I1I) {
            iLil.mo2379lLi1LL(obj, i1i);
        } else if (il2.m2714IL() != null) {
            il2.m2714IL().mo2379lLi1LL(obj, i1i);
        } else {
            List listM3777I = m3777I(il2);
            for (int i = 0; i < listM3777I.size(); i++) {
                ((IL) listM3777I.get(i)).m2714IL().mo2379lLi1LL(obj, i1i);
            }
            zIsEmpty = true ^ listM3777I.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == L1l.f3609LLlI1) {
                m3802l(m3783LlIl());
            }
        }
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final void m3784LlLiLL(Canvas canvas, com.airbnb.lottie.model.layer.ILil iLil) {
        if (this.f3721ill == null || iLil == null) {
            return;
        }
        m3799lIII();
        canvas.getMatrix(this.f24689LiL1);
        canvas.getClipBounds(this.f24695l1Lll);
        I11li1(this.f24695l1Lll, this.f24684I1IILIIL);
        this.f24689LiL1.mapRect(this.f24684I1IILIIL);
        m3811lL(this.f24684I1IILIIL, this.f24695l1Lll);
        if (this.f3720ili11) {
            this.f24686LI11.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            iLil.IL1Iii(this.f24686LI11, null, false);
        }
        this.f24689LiL1.mapRect(this.f24686LI11);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        m3790iILilI(this.f24686LI11, fWidth, fHeight);
        if (!m3804li11()) {
            RectF rectF = this.f24686LI11;
            Rect rect = this.f24695l1Lll;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.f24686LI11.width());
        int iCeil2 = (int) Math.ceil(this.f24686LI11.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        m3786LlLLL(iCeil, iCeil2);
        if (this.f24687LL) {
            this.f3725i11i.set(this.f24689LiL1);
            this.f3725i11i.preScale(fWidth, fHeight);
            Matrix matrix = this.f3725i11i;
            RectF rectF2 = this.f24686LI11;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f24685L1iI1.eraseColor(0);
            iLil.I1I(this.f24696lL, this.f3725i11i, this.f24692iI);
            this.f24689LiL1.invert(this.f24690Liil1L1l);
            this.f24690Liil1L1l.mapRect(this.f3717iIl1il, this.f24686LI11);
            m3811lL(this.f3717iIl1il, this.f3726i11LL);
        }
        this.f3722lIIiIlL.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f24685L1iI1, this.f3722lIIiIlL, this.f3726i11LL, this.f24694ill1LI1l);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m3786LlLLL(int i, int i2) {
        Bitmap bitmap = this.f24685L1iI1;
        if (bitmap == null || bitmap.getWidth() < i || this.f24685L1iI1.getHeight() < i2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.f24685L1iI1 = bitmapCreateBitmap;
            this.f24696lL.setBitmap(bitmapCreateBitmap);
            this.f24687LL = true;
            return;
        }
        if (this.f24685L1iI1.getWidth() > i || this.f24685L1iI1.getHeight() > i2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f24685L1iI1, 0, 0, i, i2);
            this.f24685L1iI1 = bitmapCreateBitmap2;
            this.f24696lL.setBitmap(bitmapCreateBitmap2);
            this.f24687LL = true;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        com.airbnb.lottie.I1I.IL1Iii("Drawable#draw");
        if (this.f3709IIiI) {
            try {
                if (this.f24683I1) {
                    m3784LlLiLL(canvas, this.f3713LIl);
                } else {
                    I11L(canvas);
                }
            } catch (Throwable th) {
                iILLL1.ILil("Lottie crashed in draw!", th);
            }
        } else if (this.f24683I1) {
            m3784LlLiLL(canvas, this.f3713LIl);
        } else {
            I11L(canvas);
        }
        this.f24687LL = false;
        com.airbnb.lottie.I1I.ILil("Drawable#draw");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f24692iI;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        L11I l11i = this.f3721ill;
        if (l11i == null) {
            return -1;
        }
        return l11i.ILil().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        L11I l11i = this.f3721ill;
        if (l11i == null) {
            return -1;
        }
        return l11i.ILil().width();
    }

    public void iI() {
        if (this.f3713LIl == null) {
            this.f24688LLL.add(new ILil() { // from class: com.airbnb.lottie.丨l丨
                @Override // com.airbnb.lottie.C1750LLlI1.ILil
                public final void IL1Iii(L11I l11i) {
                    this.f24678IL1Iii.iI();
                }
            });
            return;
        }
        iIlLiL();
        if (m3801llL1ii() || m3803lliiI1() == 0) {
            if (isVisible()) {
                this.f3727.llliI();
                this.f3723lliiI1 = I1I.NONE;
            } else {
                this.f3723lliiI1 = I1I.PLAY;
            }
        }
        if (m3801llL1ii()) {
            return;
        }
        l1Lll((int) (m3787iI1iI() < 0.0f ? m3816() : m3794ill()));
        this.f3727.m10125L11I();
        if (isVisible()) {
            return;
        }
        this.f3723lliiI1 = I1I.NONE;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float m3787iI1iI() {
        return this.f3727.I11li1();
    }

    public void iIi1() {
        if (this.f3727.isRunning()) {
            this.f3727.cancel();
            if (!isVisible()) {
                this.f3723lliiI1 = I1I.NONE;
            }
        }
        this.f3721ill = null;
        this.f3713LIl = null;
        this.f3708I1L11L = null;
        this.f3727.m10130lLi1LL();
        invalidateSelf();
    }

    public boolean iIilII1() {
        IiL iiL = this.f3727;
        if (iiL == null) {
            return false;
        }
        return iiL.isRunning();
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public void m3788iIl1il(final int i) {
        if (this.f3721ill == null) {
            this.f24688LLL.add(new ILil() { // from class: com.airbnb.lottie.LL1IL
                @Override // com.airbnb.lottie.C1750LLlI1.ILil
                public final void IL1Iii(L11I l11i) {
                    this.f24561IL1Iii.m3788iIl1il(i);
                }
            });
        } else {
            this.f3727.m10122IIi(i + 0.99f);
        }
    }

    public boolean iIlL1() {
        return this.f3721ill.I1I().size() > 0;
    }

    public final void iIlLiL() {
        L11I l11i = this.f3721ill;
        if (l11i == null) {
            return;
        }
        this.f24683I1 = this.f3718iILilI.useSoftwareRendering(Build.VERSION.SDK_INT, l11i.m3659llL1ii(), l11i.m3657lIiI());
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public void m3789iI1LI(final String str) {
        L11I l11i = this.f3721ill;
        if (l11i == null) {
            this.f24688LLL.add(new ILil() { // from class: com.airbnb.lottie.llliI
                @Override // com.airbnb.lottie.C1750LLlI1.ILil
                public final void IL1Iii(L11I l11i2) {
                    this.f24605IL1Iii.m3789iI1LI(str);
                }
            });
            return;
        }
        p070Ll1.IiL iiLM3654Ll1 = l11i.m3654Ll1(str);
        if (iiLM3654Ll1 != null) {
            m3795i1I1I1l((int) iiLM3654Ll1.f23329ILil);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + mo.ono);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final void m3790iILilI(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m3791iiIIi11() {
        if (this.f3713LIl == null) {
            this.f24688LLL.add(new ILil() { // from class: com.airbnb.lottie.丨lL
                @Override // com.airbnb.lottie.C1750LLlI1.ILil
                public final void IL1Iii(L11I l11i) {
                    this.f24677IL1Iii.m3791iiIIi11();
                }
            });
            return;
        }
        iIlLiL();
        if (m3801llL1ii() || m3803lliiI1() == 0) {
            if (isVisible()) {
                this.f3727.m10136();
                this.f3723lliiI1 = I1I.NONE;
            } else {
                this.f3723lliiI1 = I1I.RESUME;
            }
        }
        if (m3801llL1ii()) {
            return;
        }
        l1Lll((int) (m3787iI1iI() < 0.0f ? m3816() : m3794ill()));
        this.f3727.m10125L11I();
        if (isVisible()) {
            return;
        }
        this.f3723lliiI1 = I1I.NONE;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean m3793ili11() {
        return this.f3719iiIIi11;
    }

    public void ill1LI1l(com.airbnb.lottie.ILil iLil) {
        ILL.ILil iLil2 = this.f3708I1L11L;
        if (iLil2 != null) {
            iLil2.m330IL(iLil);
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public float m3794ill() {
        return this.f3727.m10129llL1ii();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f24687LL) {
            return;
        }
        this.f24687LL = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public void m3795i1I1I1l(final int i) {
        if (this.f3721ill == null) {
            this.f24688LLL.add(new ILil() { // from class: com.airbnb.lottie.L11丨丨丨1
                @Override // com.airbnb.lottie.C1750LLlI1.ILil
                public final void IL1Iii(L11I l11i) {
                    this.f24555IL1Iii.m3795i1I1I1l(i);
                }
            });
        } else {
            this.f3727.m10121IIiI(i);
        }
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public void m3796iILiiLl(boolean z) {
        if (this.f3711I == z) {
            return;
        }
        this.f3711I = z;
        com.airbnb.lottie.model.layer.ILil iLil = this.f3713LIl;
        if (iLil != null) {
            iLil.mo3712L1l(z);
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public int m3797l1IIi1() {
        return (int) this.f3727.m10128lIiI();
    }

    public void l1Lll(final int i) {
        if (this.f3721ill == null) {
            this.f24688LLL.add(new ILil() { // from class: com.airbnb.lottie.lI丨II
                @Override // com.airbnb.lottie.C1750LLlI1.ILil
                public final void IL1Iii(L11I l11i) {
                    this.f24601IL1Iii.l1Lll(i);
                }
            });
        } else {
            this.f3727.m10132iILLl(i);
        }
    }

    public void lI1I1(boolean z) {
        this.f3709IIiI = z;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public void m3798lIIiIlL(String str) {
        this.f3710ILLIi = str;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m3799lIII() {
        if (this.f24696lL != null) {
            return;
        }
        this.f24696lL = new Canvas();
        this.f24686LI11 = new RectF();
        this.f24689LiL1 = new Matrix();
        this.f24690Liil1L1l = new Matrix();
        this.f24695l1Lll = new Rect();
        this.f24684I1IILIIL = new RectF();
        this.f24694ill1LI1l = new p032IiL.IL1Iii();
        this.f3722lIIiIlL = new Rect();
        this.f3726i11LL = new Rect();
        this.f3717iIl1il = new RectF();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m3800lIlii() {
        L11I l11i = this.f3721ill;
        if (l11i == null) {
            return;
        }
        com.airbnb.lottie.model.layer.ILil iLil = new com.airbnb.lottie.model.layer.ILil(this, p173llL1ii.I11L.IL1Iii(l11i), l11i.ILL(), l11i);
        this.f3713LIl = iLil;
        if (this.f3711I) {
            iLil.mo3712L1l(true);
        }
        this.f3713LIl.m3727(this.f3720ili11);
    }

    public void lL(com.airbnb.lottie.IL1Iii iL1Iii) {
        ILL.IL1Iii iL1Iii2 = this.f3724li11;
        if (iL1Iii2 != null) {
            iL1Iii2.I1I(iL1Iii);
        }
    }

    public void li(float f) {
        this.f3727.m10131lliiI1(f);
    }

    public void llliI(boolean z) {
        if (this.f24693iIilII1 == z) {
            return;
        }
        this.f24693iIilII1 = z;
        if (this.f3721ill != null) {
            m3800lIlii();
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m3801llL1ii() {
        return this.f3712L11 || this.f3714LlIl;
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public void m3802l(final float f) {
        if (this.f3721ill == null) {
            this.f24688LLL.add(new ILil() { // from class: com.airbnb.lottie.L丨lLLL
                @Override // com.airbnb.lottie.C1750LLlI1.ILil
                public final void IL1Iii(L11I l11i) {
                    this.f24590IL1Iii.m3802l(f);
                }
            });
            return;
        }
        com.airbnb.lottie.I1I.IL1Iii("Drawable#setProgress");
        this.f3727.m10132iILLl(this.f3721ill.m3653IiL(f));
        com.airbnb.lottie.I1I.ILil("Drawable#setProgress");
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int m3803lliiI1() {
        return this.f3727.getRepeatCount();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f24692iI = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        iILLL1.I1I("Use addColorFilter instead.");
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public void m38051(final float f) {
        L11I l11i = this.f3721ill;
        if (l11i == null) {
            this.f24688LLL.add(new ILil() { // from class: com.airbnb.lottie.丨丨丨1丨
                @Override // com.airbnb.lottie.C1750LLlI1.ILil
                public final void IL1Iii(L11I l11i2) {
                    this.f24697IL1Iii.m38051(f);
                }
            });
        } else {
            m3795i1I1I1l((int) AbstractC3359il.m10141L11I(l11i.LlLI1(), this.f3721ill.m3660lLi1LL(), f));
        }
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public void m38061iIl(RenderMode renderMode) {
        this.f3718iILilI = renderMode;
        iIlLiL();
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m3808i11i(boolean z) {
        if (z != this.f3720ili11) {
            this.f3720ili11 = z;
            com.airbnb.lottie.model.layer.ILil iLil = this.f3713LIl;
            if (iLil != null) {
                iLil.m3727(z);
            }
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public void m3809i11LL(boolean z) {
        this.f24691i1 = z;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public String m3810iILLl() {
        return this.f3710ILLIi;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m3811lL(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean m3812l() {
        return this.f24693iIilII1;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public L11I m3814LLlI1() {
        return this.f3721ill;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m38151() {
        this.f24688LLL.clear();
        this.f3727.m10125L11I();
        if (isVisible()) {
            return;
        }
        this.f3723lliiI1 = I1I.NONE;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public float m3816() {
        return this.f3727.iIi1();
    }

    public C1750LLlI1() {
        IiL iiL = new IiL();
        this.f3727 = iiL;
        this.f3712L11 = true;
        this.f3714LlIl = false;
        this.f3709IIiI = false;
        this.f3723lliiI1 = I1I.NONE;
        this.f24688LLL = new ArrayList();
        IL1Iii iL1Iii = new IL1Iii();
        this.f3716iI1iI = iL1Iii;
        this.f24691i1 = false;
        this.f3720ili11 = true;
        this.f24692iI = 255;
        this.f3718iILilI = RenderMode.AUTOMATIC;
        this.f24683I1 = false;
        this.f3725i11i = new Matrix();
        this.f24687LL = false;
        iiL.addUpdateListener(iL1Iii);
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Typeface m3776ILLIi(String str, String str2) {
        ILL.IL1Iii iL1IiiLlI = llI();
        if (iL1IiiLlI != null) {
            return iL1IiiLlI.ILil(str, str2);
        }
        return null;
    }

    public Bitmap LL1IL(String str) {
        ILL.ILil iLilM3785L1l = m3785L1l();
        if (iLilM3785L1l != null) {
            return iLilM3785L1l.IL1Iii(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final ILL.ILil m3785L1l() {
        if (getCallback() == null) {
            return null;
        }
        ILL.ILil iLil = this.f3708I1L11L;
        if (iLil != null && !iLil.ILil(m3813())) {
            this.f3708I1L11L = null;
        }
        if (this.f3708I1L11L == null) {
            this.f3708I1L11L = new ILL.ILil(getCallback(), this.f3710ILLIi, null, this.f3721ill.m3661il());
        }
        return this.f3708I1L11L;
    }

    public boolean i1() {
        if (isVisible()) {
            return this.f3727.isRunning();
        }
        I1I i1i = this.f3723lliiI1;
        if (i1i != I1I.PLAY && i1i != I1I.RESUME) {
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return iIilII1();
    }

    public final ILL.IL1Iii llI() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f3724li11 == null) {
            this.f3724li11 = new ILL.IL1Iii(getCallback(), null);
        }
        return this.f3724li11;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final boolean m3804li11() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        if (!(((View) callback).getParent() instanceof ViewGroup)) {
            return false;
        }
        return !((ViewGroup) r0).getClipChildren();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            I1I i1i = this.f3723lliiI1;
            if (i1i == I1I.PLAY) {
                iI();
                return visible;
            }
            if (i1i == I1I.RESUME) {
                m3791iiIIi11();
                return visible;
            }
        } else {
            if (this.f3727.isRunning()) {
                m3781LIl();
                this.f3723lliiI1 = I1I.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f3723lliiI1 = I1I.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        iI();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m38151();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public void m3807IillIi(Boolean bool) {
        this.f3712L11 = bool.booleanValue();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final Context m3813() {
        Drawable.Callback callback = getCallback();
        if (callback == null || !(callback instanceof View)) {
            return null;
        }
        return ((View) callback).getContext();
    }
}
