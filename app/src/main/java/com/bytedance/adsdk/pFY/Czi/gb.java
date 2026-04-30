package com.bytedance.adsdk.pFY.Czi;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.bytedance.adsdk.pFY.Czi;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb<T> {
    public Float Czi;
    private int Db;
    private float Is;
    private final Czi LQ;
    public PointF Ofk;
    private float Rct;
    private float YM;
    public final Interpolator ax;
    public final float cHk;
    public final T gb;
    public final Interpolator gq;
    public PointF id;
    public final Interpolator jK;
    private float kf;
    public T pFY;
    private int pn;

    public gb(Czi czi, T t, T t2, Interpolator interpolator, float f, Float f2) {
        this.Is = -3987645.8f;
        this.Rct = -3987645.8f;
        this.Db = 784923401;
        this.pn = 784923401;
        this.kf = Float.MIN_VALUE;
        this.YM = Float.MIN_VALUE;
        this.Ofk = null;
        this.id = null;
        this.LQ = czi;
        this.gb = t;
        this.pFY = t2;
        this.ax = interpolator;
        this.gq = null;
        this.jK = null;
        this.cHk = f;
        this.Czi = f2;
    }

    public gb<T> gb(T t, T t2) {
        return new gb<>(t, t2);
    }

    public float Czi() {
        if (this.Rct == -3987645.8f) {
            this.Rct = ((Float) this.pFY).floatValue();
        }
        return this.Rct;
    }

    public int Ofk() {
        if (this.Db == 784923401) {
            this.Db = ((Integer) this.gb).intValue();
        }
        return this.Db;
    }

    public float ax() {
        Czi czi = this.LQ;
        if (czi == null) {
            return 0.0f;
        }
        if (this.kf == Float.MIN_VALUE) {
            this.kf = (this.cHk - czi.cHk()) / this.LQ.ZMn();
        }
        return this.kf;
    }

    public float cHk() {
        if (this.Is == -3987645.8f) {
            this.Is = ((Float) this.gb).floatValue();
        }
        return this.Is;
    }

    public boolean gb(float f) {
        return f >= ax() && f < gq();
    }

    public float gq() {
        if (this.LQ == null) {
            return 1.0f;
        }
        if (this.YM == Float.MIN_VALUE) {
            if (this.Czi == null) {
                this.YM = 1.0f;
            } else {
                this.YM = ax() + ((this.Czi.floatValue() - this.cHk) / this.LQ.ZMn());
            }
        }
        return this.YM;
    }

    public int id() {
        if (this.pn == 784923401) {
            this.pn = ((Integer) this.pFY).intValue();
        }
        return this.pn;
    }

    public boolean jK() {
        return this.ax == null && this.gq == null && this.jK == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.gb + ", endValue=" + this.pFY + ", startFrame=" + this.cHk + ", endFrame=" + this.Czi + ", interpolator=" + this.ax + AbstractJsonLexerKt.END_OBJ;
    }

    public gb(Czi czi, T t, T t2, Interpolator interpolator, Interpolator interpolator2, float f, Float f2) {
        this.Is = -3987645.8f;
        this.Rct = -3987645.8f;
        this.Db = 784923401;
        this.pn = 784923401;
        this.kf = Float.MIN_VALUE;
        this.YM = Float.MIN_VALUE;
        this.Ofk = null;
        this.id = null;
        this.LQ = czi;
        this.gb = t;
        this.pFY = t2;
        this.ax = null;
        this.gq = interpolator;
        this.jK = interpolator2;
        this.cHk = f;
        this.Czi = f2;
    }

    public gb(Czi czi, T t, T t2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f, Float f2) {
        this.Is = -3987645.8f;
        this.Rct = -3987645.8f;
        this.Db = 784923401;
        this.pn = 784923401;
        this.kf = Float.MIN_VALUE;
        this.YM = Float.MIN_VALUE;
        this.Ofk = null;
        this.id = null;
        this.LQ = czi;
        this.gb = t;
        this.pFY = t2;
        this.ax = interpolator;
        this.gq = interpolator2;
        this.jK = interpolator3;
        this.cHk = f;
        this.Czi = f2;
    }

    public gb(T t) {
        this.Is = -3987645.8f;
        this.Rct = -3987645.8f;
        this.Db = 784923401;
        this.pn = 784923401;
        this.kf = Float.MIN_VALUE;
        this.YM = Float.MIN_VALUE;
        this.Ofk = null;
        this.id = null;
        this.LQ = null;
        this.gb = t;
        this.pFY = t;
        this.ax = null;
        this.gq = null;
        this.jK = null;
        this.cHk = Float.MIN_VALUE;
        this.Czi = Float.valueOf(Float.MAX_VALUE);
    }

    private gb(T t, T t2) {
        this.Is = -3987645.8f;
        this.Rct = -3987645.8f;
        this.Db = 784923401;
        this.pn = 784923401;
        this.kf = Float.MIN_VALUE;
        this.YM = Float.MIN_VALUE;
        this.Ofk = null;
        this.id = null;
        this.LQ = null;
        this.gb = t;
        this.pFY = t2;
        this.ax = null;
        this.gq = null;
        this.jK = null;
        this.cHk = Float.MIN_VALUE;
        this.Czi = Float.valueOf(Float.MAX_VALUE);
    }
}
