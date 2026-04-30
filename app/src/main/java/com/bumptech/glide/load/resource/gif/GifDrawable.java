package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.bumptech.glide.ILil;
import com.bumptech.glide.load.resource.gif.IL1Iii;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p048LIl.ILL;
import p266.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class GifDrawable extends Drawable implements IL1Iii.ILil, Animatable, Animatable2Compat {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Paint f4557I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f4558IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Rect f4559ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f4560L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f24926LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f4561LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f4562iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final IL1Iii f4563ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f4564lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public List f4565li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f4566;

    public static final class IL1Iii extends Drawable.ConstantState {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final com.bumptech.glide.load.resource.gif.IL1Iii f24927IL1Iii;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new GifDrawable(this);
        }

        public IL1Iii(com.bumptech.glide.load.resource.gif.IL1Iii iL1Iii) {
            this.f24927IL1Iii = iL1Iii;
        }
    }

    public GifDrawable(Context context, p278LLlI1.IL1Iii iL1Iii, L11I l11i, int i, int i2, Bitmap bitmap) {
        this(new IL1Iii(new com.bumptech.glide.load.resource.gif.IL1Iii(ILil.I1I(context), iL1Iii, i, i2, l11i, bitmap)));
    }

    public void ILL() {
        this.f4561LlIl = true;
        this.f4563ill.f24927IL1Iii.IL1Iii();
    }

    public final void Lil() {
        this.f4566 = false;
        this.f4563ill.f24927IL1Iii.iIi1(this);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m4279Ll1() {
        this.f4564lliiI1 = 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f4560L11 = true;
        m4279Ll1();
        if (this.f4558IIiI) {
            m4276ILl();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f4560L11 = false;
        Lil();
    }

    public ByteBuffer I1I() {
        return this.f4563ill.f24927IL1Iii.ILil();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m4276ILl() {
        ILL.IL1Iii(!this.f4561LlIl, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f4563ill.f24927IL1Iii.m4294lLi1LL() == 1) {
            invalidateSelf();
        } else {
            if (this.f4566) {
                return;
            }
            this.f4566 = true;
            this.f4563ill.f24927IL1Iii.m4292lIlii(this);
            invalidateSelf();
        }
    }

    public Bitmap Ilil() {
        return this.f4563ill.f24927IL1Iii.Ilil();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Rect m4277IL() {
        if (this.f4559ILLIi == null) {
            this.f4559ILLIi = new Rect();
        }
        return this.f4559ILLIi;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Paint m4278IiL() {
        if (this.f4557I1L11L == null) {
            this.f4557I1L11L = new Paint(2);
        }
        return this.f4557I1L11L;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m4280L11I() {
        return this.f4563ill.f24927IL1Iii.m4295il();
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void clearAnimationCallbacks() {
        List list = this.f4565li11;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f4561LlIl) {
            return;
        }
        if (this.f4562iI1iI) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m4277IL());
            this.f4562iI1iI = false;
        }
        canvas.drawBitmap(this.f4563ill.f24927IL1Iii.I1I(), (Rect) null, m4277IL(), m4278IiL());
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f4563ill;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f4563ill.f24927IL1Iii.m4289IiL();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f4563ill.f24927IL1Iii.ILL();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m4281iILLL1() {
        return this.f4563ill.f24927IL1Iii.m4288IL();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f4566;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m4282lIiI(L11I l11i, Bitmap bitmap) {
        this.f4563ill.f24927IL1Iii.Lil(l11i, bitmap);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m4283lLi1LL() {
        return this.f4563ill.f24927IL1Iii.m4294lLi1LL();
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void registerAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        if (animationCallback == null) {
            return;
        }
        if (this.f4565li11 == null) {
            this.f4565li11 = new ArrayList();
        }
        this.f4565li11.add(animationCallback);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        ILL.IL1Iii(!this.f4561LlIl, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f4558IIiI = z;
        if (!z) {
            Lil();
        } else if (this.f4560L11) {
            m4276ILl();
        }
        return super.setVisible(z, z2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public boolean unregisterAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        List list = this.f4565li11;
        if (list == null || animationCallback == null) {
            return false;
        }
        return list.remove(animationCallback);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m4284il() {
        List list = this.f4565li11;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((Animatable2Compat.AnimationCallback) this.f4565li11.get(i)).onAnimationEnd(this);
            }
        }
    }

    @Override // com.bumptech.glide.load.resource.gif.IL1Iii.ILil
    public void IL1Iii() {
        if (ILil() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m4281iILLL1() == m4283lLi1LL() - 1) {
            this.f4564lliiI1++;
        }
        int i = this.f24926LLL;
        if (i != -1 && this.f4564lliiI1 >= i) {
            m4284il();
            stop();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Drawable.Callback ILil() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f4562iI1iI = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m4278IiL().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m4278IiL().setColorFilter(colorFilter);
    }

    public GifDrawable(IL1Iii iL1Iii) {
        this.f4558IIiI = true;
        this.f24926LLL = -1;
        this.f4563ill = (IL1Iii) ILL.m2054IL(iL1Iii);
    }
}
