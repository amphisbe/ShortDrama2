package com.bytedance.adsdk.pFY.cHk;

import android.view.Choreographer;
import com.bytedance.adsdk.pFY.Czi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax extends gb implements Choreographer.FrameCallback {
    private Czi LQ;
    private float pFY = 1.0f;
    private boolean ax = false;
    private long gq = 0;
    private float jK = 0.0f;
    private float cHk = 0.0f;
    private int Czi = 0;
    private float Ofk = -2.14748365E9f;
    private float id = 2.14748365E9f;
    protected boolean gb = false;
    private boolean Is = false;

    public void Is() {
        this.gb = true;
        gb(CJb());
        gb((int) (CJb() ? YM() : kf()));
        this.gq = 0L;
        this.Czi = 0;
        ZMn();
    }

    public void Ofk() {
        this.LQ = null;
        this.Ofk = -2.14748365E9f;
        this.id = 2.14748365E9f;
    }

    public void ax(boolean z) {
        this.Is = z;
    }

    public void fw() {
        gq(true);
    }

    public void gb(Czi czi) {
        boolean z = this.LQ == null;
        this.LQ = czi;
        if (z) {
            gb(Math.max(this.Ofk, czi.cHk()), Math.min(this.id, czi.Czi()));
        } else {
            gb((int) czi.cHk(), (int) czi.Czi());
        }
        float f = this.cHk;
        this.cHk = 0.0f;
        this.jK = 0.0f;
        gb((int) f);
        ax();
    }

    public void pFY(float f) {
        gb(this.Ofk, f);
    }

    public void pn() {
        this.gb = true;
        ZMn();
        this.gq = 0L;
        if (CJb() && Czi() == kf()) {
            gb(YM());
        } else if (!CJb() && Czi() == YM()) {
            gb(kf());
        }
        jK();
    }

    private float BPf() {
        Czi czi = this.LQ;
        if (czi == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / czi.Rct()) / Math.abs(this.pFY);
    }

    private void eo() {
        if (this.LQ == null) {
            return;
        }
        float f = this.cHk;
        if (f < this.Ofk || f > this.id) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.Ofk), Float.valueOf(this.id), Float.valueOf(this.cHk)));
        }
    }

    public float Czi() {
        return this.cHk;
    }

    public float LQ() {
        return this.pFY;
    }

    public float YM() {
        Czi czi = this.LQ;
        if (czi == null) {
            return 0.0f;
        }
        float f = this.id;
        return f == 2.14748365E9f ? czi.Czi() : f;
    }

    public void ax(float f) {
        this.pFY = f;
    }

    public float cHk() {
        Czi czi = this.LQ;
        if (czi == null) {
            return 0.0f;
        }
        return (this.cHk - czi.cHk()) / (this.LQ.Czi() - this.LQ.cHk());
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fKf;
        float fYM;
        float fKf2;
        if (this.LQ == null) {
            return 0.0f;
        }
        if (CJb()) {
            fKf = YM() - this.cHk;
            fYM = YM();
            fKf2 = kf();
        } else {
            fKf = this.cHk - kf();
            fYM = YM();
            fKf2 = kf();
        }
        return fKf / (fYM - fKf2);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        Czi czi = this.LQ;
        if (czi == null) {
            return 0L;
        }
        return (long) czi.jK();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.gb;
    }

    public float kf() {
        Czi czi = this.LQ;
        if (czi == null) {
            return 0.0f;
        }
        float f = this.Ofk;
        return f == -2.14748365E9f ? czi.cHk() : f;
    }

    @Override // com.bytedance.adsdk.pFY.cHk.gb
    public void pFY() {
        super.pFY();
        pFY(CJb());
    }

    private boolean CJb() {
        if (LQ() < 0.0f) {
            return true;
        }
        return false;
    }

    public void Db() {
        fw();
        gq();
    }

    public void Rct() {
        fw();
        pFY(CJb());
    }

    public void ZMn() {
        if (isRunning()) {
            gq(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        pFY();
        fw();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        float fKf;
        float fYM;
        ZMn();
        if (this.LQ != null && isRunning()) {
            com.bytedance.adsdk.pFY.jK.gb("LottieValueAnimator#doFrame");
            long j2 = this.gq;
            long j3 = 0;
            if (j2 != 0) {
                j3 = j - j2;
            }
            float fBPf = j3 / BPf();
            float f = this.jK;
            if (CJb()) {
                fBPf = -fBPf;
            }
            float f2 = f + fBPf;
            boolean zAx = jK.ax(f2, kf(), YM());
            float f3 = this.jK;
            float fPFY = jK.pFY(f2, kf(), YM());
            this.jK = fPFY;
            if (this.Is) {
                fPFY = (float) Math.floor(fPFY);
            }
            this.cHk = fPFY;
            this.gq = j;
            if (!this.Is || this.jK != f3) {
                ax();
            }
            if (!zAx) {
                if (getRepeatCount() != -1 && this.Czi >= getRepeatCount()) {
                    if (this.pFY < 0.0f) {
                        fYM = kf();
                    } else {
                        fYM = YM();
                    }
                    this.jK = fYM;
                    this.cHk = fYM;
                    fw();
                    pFY(CJb());
                } else {
                    gb();
                    this.Czi++;
                    if (getRepeatMode() == 2) {
                        this.ax = !this.ax;
                        id();
                    } else {
                        if (CJb()) {
                            fKf = YM();
                        } else {
                            fKf = kf();
                        }
                        this.jK = fKf;
                        this.cHk = fKf;
                    }
                    this.gq = j;
                }
            }
            eo();
            com.bytedance.adsdk.pFY.jK.pFY("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(cHk());
    }

    public void gq(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.gb = false;
        }
    }

    public void id() {
        ax(-LQ());
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i != 2 && this.ax) {
            this.ax = false;
            id();
        }
    }

    public void gb(float f) {
        if (this.jK == f) {
            return;
        }
        float fPFY = jK.pFY(f, kf(), YM());
        this.jK = fPFY;
        if (this.Is) {
            fPFY = (float) Math.floor(fPFY);
        }
        this.cHk = fPFY;
        this.gq = 0L;
        ax();
    }

    public void gb(int i) {
        gb(i, (int) this.id);
    }

    public void gb(float f, float f2) {
        if (f <= f2) {
            Czi czi = this.LQ;
            float fCHk = czi == null ? -3.4028235E38f : czi.cHk();
            Czi czi2 = this.LQ;
            float fCzi = czi2 == null ? Float.MAX_VALUE : czi2.Czi();
            float fPFY = jK.pFY(f, fCHk, fCzi);
            float fPFY2 = jK.pFY(f2, fCHk, fCzi);
            if (fPFY == this.Ofk && fPFY2 == this.id) {
                return;
            }
            this.Ofk = fPFY;
            this.id = fPFY2;
            gb((int) jK.pFY(this.cHk, fPFY, fPFY2));
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
    }
}
