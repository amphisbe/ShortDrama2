package iIi1;

import android.view.Choreographer;
import com.airbnb.lottie.L11I;

/* JADX INFO: renamed from: iIi1.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IiL extends I1I implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public L11I f15219ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f15220L11 = 1.0f;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f15221LlIl = false;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public long f15218IIiI = 0;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float f15223lliiI1 = 0.0f;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f29981LLL = 0;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f15222iI1iI = -2.14748365E9f;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public float f15217I1L11L = 2.14748365E9f;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f15224li11 = false;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m10121IIiI(int i) {
        m10137(i, (int) this.f15217I1L11L);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m10126LlLLL() {
        m10123L111(true);
    }

    public void llliI() {
        this.f15224li11 = true;
        m10111IL(m10134lL());
        m10132iILLl((int) (m10134lL() ? m10129llL1ii() : iIi1()));
        this.f15218IIiI = 0L;
        this.f29981LLL = 0;
        m10135l();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m10130lLi1LL() {
        this.f15219ILLIi = null;
        this.f15222iI1iI = -2.14748365E9f;
        this.f15217I1L11L = 2.14748365E9f;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m10136() {
        this.f15224li11 = true;
        m10135l();
        this.f15218IIiI = 0L;
        if (m10134lL() && m10128lIiI() == iIi1()) {
            this.f15223lliiI1 = m10129llL1ii();
        } else {
            if (m10134lL() || m10128lIiI() != m10129llL1ii()) {
                return;
            }
            this.f15223lliiI1 = iIi1();
        }
    }

    public float I11li1() {
        return this.f15220L11;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void m10122IIi(float f) {
        m10137(this.f15222iI1iI, f);
    }

    public final void LLL() {
        if (this.f15219ILLIi == null) {
            return;
        }
        float f = this.f15223lliiI1;
        if (f < this.f15222iI1iI || f > this.f15217I1L11L) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f15222iI1iI), Float.valueOf(this.f15217I1L11L), Float.valueOf(this.f15223lliiI1)));
        }
    }

    public final float Lil() {
        L11I l11i = this.f15219ILLIi;
        if (l11i == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / l11i.m3655L11I()) / Math.abs(this.f15220L11);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m10124L1l(L11I l11i) {
        boolean z = this.f15219ILLIi == null;
        this.f15219ILLIi = l11i;
        if (z) {
            m10137(Math.max(this.f15222iI1iI, l11i.LlLI1()), Math.min(this.f15217I1L11L, l11i.m3660lLi1LL()));
        } else {
            m10137((int) l11i.LlLI1(), (int) l11i.m3660lLi1LL());
        }
        float f = this.f15223lliiI1;
        this.f15223lliiI1 = 0.0f;
        m10132iILLl((int) f);
        Ilil();
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fIIi1;
        float fM10129llL1ii;
        float fIIi12;
        if (this.f15219ILLIi == null) {
            return 0.0f;
        }
        if (m10134lL()) {
            fIIi1 = m10129llL1ii() - this.f15223lliiI1;
            fM10129llL1ii = m10129llL1ii();
            fIIi12 = iIi1();
        } else {
            fIIi1 = this.f15223lliiI1 - iIi1();
            fM10129llL1ii = m10129llL1ii();
            fIIi12 = iIi1();
        }
        return fIIi1 / (fM10129llL1ii - fIIi12);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        L11I l11i = this.f15219ILLIi;
        if (l11i == null) {
            return 0L;
        }
        return (long) l11i.m3652IL();
    }

    public float iIi1() {
        L11I l11i = this.f15219ILLIi;
        if (l11i == null) {
            return 0.0f;
        }
        float f = this.f15222iI1iI;
        return f == -2.14748365E9f ? l11i.LlLI1() : f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f15224li11;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public float m10128lIiI() {
        return this.f15223lliiI1;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public float m10129llL1ii() {
        L11I l11i = this.f15219ILLIi;
        if (l11i == null) {
            return 0.0f;
        }
        float f = this.f15217I1L11L;
        return f == 2.14748365E9f ? l11i.m3660lLi1LL() : f;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m10131lliiI1(float f) {
        this.f15220L11 = f;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m10132iILLl(float f) {
        if (this.f15223lliiI1 == f) {
            return;
        }
        this.f15223lliiI1 = AbstractC3359il.ILil(f, iIi1(), m10129llL1ii());
        this.f15218IIiI = 0L;
        Ilil();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public float m10133il() {
        L11I l11i = this.f15219ILLIi;
        if (l11i == null) {
            return 0.0f;
        }
        return (this.f15223lliiI1 - l11i.LlLI1()) / (this.f15219ILLIi.m3660lLi1LL() - this.f15219ILLIi.LlLI1());
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m10137(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        L11I l11i = this.f15219ILLIi;
        float fLlLI1 = l11i == null ? -3.4028235E38f : l11i.LlLI1();
        L11I l11i2 = this.f15219ILLIi;
        float fM3660lLi1LL = l11i2 == null ? Float.MAX_VALUE : l11i2.m3660lLi1LL();
        float fILil = AbstractC3359il.ILil(f, fLlLI1, fM3660lLi1LL);
        float fILil2 = AbstractC3359il.ILil(f2, fLlLI1, fM3660lLi1LL);
        if (fILil == this.f15222iI1iI && fILil2 == this.f15217I1L11L) {
            return;
        }
        this.f15222iI1iI = fILil;
        this.f15217I1L11L = fILil2;
        m10132iILLl((int) AbstractC3359il.ILil(this.f15223lliiI1, fILil, fILil2));
    }

    public void I11L() {
        m10126LlLLL();
    }

    @Override // iIi1.I1I
    public void IL1Iii() {
        super.IL1Iii();
        ILil(m10134lL());
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m10123L111(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.f15224li11 = false;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m10125L11I() {
        m10126LlLLL();
        ILil(m10134lL());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        IL1Iii();
        m10126LlLLL();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        float fIIi1;
        float fM10129llL1ii;
        m10135l();
        if (this.f15219ILLIi != null && isRunning()) {
            com.airbnb.lottie.I1I.IL1Iii("LottieValueAnimator#doFrame");
            long j2 = this.f15218IIiI;
            long j3 = 0;
            if (j2 != 0) {
                j3 = j - j2;
            }
            float fLil = j3 / Lil();
            float f = this.f15223lliiI1;
            if (m10134lL()) {
                fLil = -fLil;
            }
            float f2 = f + fLil;
            this.f15223lliiI1 = f2;
            boolean zM10139IL = AbstractC3359il.m10139IL(f2, iIi1(), m10129llL1ii());
            this.f15223lliiI1 = AbstractC3359il.ILil(this.f15223lliiI1, iIi1(), m10129llL1ii());
            this.f15218IIiI = j;
            Ilil();
            if (!zM10139IL) {
                if (getRepeatCount() != -1 && this.f29981LLL >= getRepeatCount()) {
                    if (this.f15220L11 < 0.0f) {
                        fM10129llL1ii = iIi1();
                    } else {
                        fM10129llL1ii = m10129llL1ii();
                    }
                    this.f15223lliiI1 = fM10129llL1ii;
                    m10126LlLLL();
                    ILil(m10134lL());
                } else {
                    I1I();
                    this.f29981LLL++;
                    if (getRepeatMode() == 2) {
                        this.f15221LlIl = !this.f15221LlIl;
                        m10127l1IIi1();
                    } else {
                        if (m10134lL()) {
                            fIIi1 = m10129llL1ii();
                        } else {
                            fIIi1 = iIi1();
                        }
                        this.f15223lliiI1 = fIIi1;
                    }
                    this.f15218IIiI = j;
                }
            }
            LLL();
            com.airbnb.lottie.I1I.ILil("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m10133il());
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m10127l1IIi1() {
        m10131lliiI1(-I11li1());
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i != 2 && this.f15221LlIl) {
            this.f15221LlIl = false;
            m10127l1IIi1();
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final boolean m10134lL() {
        if (I11li1() < 0.0f) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m10135l() {
        if (isRunning()) {
            m10123L111(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }
}
