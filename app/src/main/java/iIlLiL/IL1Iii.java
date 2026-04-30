package iIlLiL;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.L11I;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Object f30007I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final L11I f30008IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f30009ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Object f30010ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public float f15263ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Interpolator f30011Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Interpolator f15264IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Float f15265IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public PointF f30012Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public PointF f30013LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f15266Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public float f15267L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final float f15268iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public float f15269lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Interpolator f15270lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public float f15271il;

    public IL1Iii(L11I l11i, Object obj, Object obj2, Interpolator interpolator, float f, Float f2) {
        this.f15267L11I = -3987645.8f;
        this.f15271il = -3987645.8f;
        this.f30009ILL = 784923401;
        this.f15266Ll1 = 784923401;
        this.f15269lIiI = Float.MIN_VALUE;
        this.f15263ILl = Float.MIN_VALUE;
        this.f30012Lil = null;
        this.f30013LlLI1 = null;
        this.f30008IL1Iii = l11i;
        this.f30010ILil = obj;
        this.f30007I1I = obj2;
        this.f15264IL = interpolator;
        this.f30011Ilil = null;
        this.f15270lLi1LL = null;
        this.f15268iILLL1 = f;
        this.f15265IiL = f2;
    }

    public float I1I() {
        if (this.f15271il == -3987645.8f) {
            this.f15271il = ((Float) this.f30007I1I).floatValue();
        }
        return this.f15271il;
    }

    public float ILil() {
        if (this.f30008IL1Iii == null) {
            return 1.0f;
        }
        if (this.f15263ILl == Float.MIN_VALUE) {
            if (this.f15265IiL == null) {
                this.f15263ILl = 1.0f;
            } else {
                this.f15263ILl = Ilil() + ((this.f15265IiL.floatValue() - this.f15268iILLL1) / this.f30008IL1Iii.Ilil());
            }
        }
        return this.f15263ILl;
    }

    public float Ilil() {
        L11I l11i = this.f30008IL1Iii;
        if (l11i == null) {
            return 0.0f;
        }
        if (this.f15269lIiI == Float.MIN_VALUE) {
            this.f15269lIiI = (this.f15268iILLL1 - l11i.LlLI1()) / this.f30008IL1Iii.Ilil();
        }
        return this.f15269lIiI;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m10158IL() {
        if (this.f15266Ll1 == 784923401) {
            this.f15266Ll1 = ((Integer) this.f30007I1I).intValue();
        }
        return this.f15266Ll1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m10159IiL() {
        return this.f15264IL == null && this.f30011Ilil == null && this.f15270lLi1LL == null;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m10160iILLL1() {
        if (this.f30009ILL == 784923401) {
            this.f30009ILL = ((Integer) this.f30010ILil).intValue();
        }
        return this.f30009ILL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float m10161lLi1LL() {
        if (this.f15267L11I == -3987645.8f) {
            this.f15267L11I = ((Float) this.f30010ILil).floatValue();
        }
        return this.f15267L11I;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f30010ILil + ", endValue=" + this.f30007I1I + ", startFrame=" + this.f15268iILLL1 + ", endFrame=" + this.f15265IiL + ", interpolator=" + this.f15264IL + AbstractJsonLexerKt.END_OBJ;
    }

    public boolean IL1Iii(float f) {
        if (f >= Ilil() && f < ILil()) {
            return true;
        }
        return false;
    }

    public IL1Iii(L11I l11i, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f, Float f2) {
        this.f15267L11I = -3987645.8f;
        this.f15271il = -3987645.8f;
        this.f30009ILL = 784923401;
        this.f15266Ll1 = 784923401;
        this.f15269lIiI = Float.MIN_VALUE;
        this.f15263ILl = Float.MIN_VALUE;
        this.f30012Lil = null;
        this.f30013LlLI1 = null;
        this.f30008IL1Iii = l11i;
        this.f30010ILil = obj;
        this.f30007I1I = obj2;
        this.f15264IL = null;
        this.f30011Ilil = interpolator;
        this.f15270lLi1LL = interpolator2;
        this.f15268iILLL1 = f;
        this.f15265IiL = f2;
    }

    public IL1Iii(L11I l11i, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f, Float f2) {
        this.f15267L11I = -3987645.8f;
        this.f15271il = -3987645.8f;
        this.f30009ILL = 784923401;
        this.f15266Ll1 = 784923401;
        this.f15269lIiI = Float.MIN_VALUE;
        this.f15263ILl = Float.MIN_VALUE;
        this.f30012Lil = null;
        this.f30013LlLI1 = null;
        this.f30008IL1Iii = l11i;
        this.f30010ILil = obj;
        this.f30007I1I = obj2;
        this.f15264IL = interpolator;
        this.f30011Ilil = interpolator2;
        this.f15270lLi1LL = interpolator3;
        this.f15268iILLL1 = f;
        this.f15265IiL = f2;
    }

    public IL1Iii(Object obj) {
        this.f15267L11I = -3987645.8f;
        this.f15271il = -3987645.8f;
        this.f30009ILL = 784923401;
        this.f15266Ll1 = 784923401;
        this.f15269lIiI = Float.MIN_VALUE;
        this.f15263ILl = Float.MIN_VALUE;
        this.f30012Lil = null;
        this.f30013LlLI1 = null;
        this.f30008IL1Iii = null;
        this.f30010ILil = obj;
        this.f30007I1I = obj;
        this.f15264IL = null;
        this.f30011Ilil = null;
        this.f15270lLi1LL = null;
        this.f15268iILLL1 = Float.MIN_VALUE;
        this.f15265IiL = Float.valueOf(Float.MAX_VALUE);
    }
}
