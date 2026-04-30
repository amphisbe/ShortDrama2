package p247il;

import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL f33610I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public iIlLiL.I1I f33613Ilil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f33611IL1Iii = new ArrayList(1);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f33612ILil = false;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public float f19826IL = 0.0f;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Object f19829lLi1LL = null;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public float f19828iILLL1 = -1.0f;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public float f19827IiL = -1.0f;

    public static final class I1I implements IL {
        public I1I() {
        }

        @Override // p247il.IL1Iii.IL
        public float ILil() {
            return 0.0f;
        }

        @Override // p247il.IL1Iii.IL
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean mo16398IL(float f) {
            return false;
        }

        @Override // p247il.IL1Iii.IL
        public boolean isEmpty() {
            return true;
        }

        @Override // p247il.IL1Iii.IL
        public boolean I1I(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // p247il.IL1Iii.IL
        public iIlLiL.IL1Iii IL1Iii() {
            throw new IllegalStateException("not implemented");
        }

        @Override // p247il.IL1Iii.IL
        public float Ilil() {
            return 1.0f;
        }
    }

    public interface ILil {
        /* JADX INFO: renamed from: I丨L */
        void mo2393IL();
    }

    /* JADX INFO: renamed from: 丨il.IL1Iii$I丨L, reason: invalid class name */
    public interface IL {
        boolean I1I(float f);

        iIlLiL.IL1Iii IL1Iii();

        @FloatRange(from = 0.0d, to = 1.0d)
        float ILil();

        @FloatRange(from = 0.0d, to = 1.0d)
        float Ilil();

        /* JADX INFO: renamed from: I丨L */
        boolean mo16398IL(float f);

        boolean isEmpty();
    }

    /* JADX INFO: renamed from: 丨il.IL1Iii$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 implements IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final iIlLiL.IL1Iii f33614IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public float f33615ILil = -1.0f;

        @Override // p247il.IL1Iii.IL
        public boolean isEmpty() {
            return false;
        }

        @Override // p247il.IL1Iii.IL
        public boolean I1I(float f) {
            if (this.f33615ILil == f) {
                return true;
            }
            this.f33615ILil = f;
            return false;
        }

        @Override // p247il.IL1Iii.IL
        public iIlLiL.IL1Iii IL1Iii() {
            return this.f33614IL1Iii;
        }

        @Override // p247il.IL1Iii.IL
        public float ILil() {
            return this.f33614IL1Iii.Ilil();
        }

        @Override // p247il.IL1Iii.IL
        public float Ilil() {
            return this.f33614IL1Iii.ILil();
        }

        @Override // p247il.IL1Iii.IL
        /* JADX INFO: renamed from: I丨L */
        public boolean mo16398IL(float f) {
            return !this.f33614IL1Iii.m10159IiL();
        }

        public iILLL1(List list) {
            this.f33614IL1Iii = (iIlLiL.IL1Iii) list.get(0);
        }
    }

    /* JADX INFO: renamed from: 丨il.IL1Iii$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL implements IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f33617IL1Iii;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public iIlLiL.IL1Iii f33616I1I = null;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public float f19830IL = -1.0f;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public iIlLiL.IL1Iii f33618ILil = m16399lLi1LL(0.0f);

        @Override // p247il.IL1Iii.IL
        public boolean isEmpty() {
            return false;
        }

        @Override // p247il.IL1Iii.IL
        public boolean I1I(float f) {
            iIlLiL.IL1Iii iL1Iii = this.f33616I1I;
            iIlLiL.IL1Iii iL1Iii2 = this.f33618ILil;
            if (iL1Iii == iL1Iii2 && this.f19830IL == f) {
                return true;
            }
            this.f33616I1I = iL1Iii2;
            this.f19830IL = f;
            return false;
        }

        @Override // p247il.IL1Iii.IL
        public iIlLiL.IL1Iii IL1Iii() {
            return this.f33618ILil;
        }

        @Override // p247il.IL1Iii.IL
        public float ILil() {
            return ((iIlLiL.IL1Iii) this.f33617IL1Iii.get(0)).Ilil();
        }

        @Override // p247il.IL1Iii.IL
        public float Ilil() {
            return ((iIlLiL.IL1Iii) this.f33617IL1Iii.get(r0.size() - 1)).ILil();
        }

        @Override // p247il.IL1Iii.IL
        /* JADX INFO: renamed from: I丨L */
        public boolean mo16398IL(float f) {
            if (this.f33618ILil.IL1Iii(f)) {
                return !this.f33618ILil.m10159IiL();
            }
            this.f33618ILil = m16399lLi1LL(f);
            return true;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final iIlLiL.IL1Iii m16399lLi1LL(float f) {
            List list = this.f33617IL1Iii;
            iIlLiL.IL1Iii iL1Iii = (iIlLiL.IL1Iii) list.get(list.size() - 1);
            if (f >= iL1Iii.Ilil()) {
                return iL1Iii;
            }
            for (int size = this.f33617IL1Iii.size() - 2; size >= 1; size--) {
                iIlLiL.IL1Iii iL1Iii2 = (iIlLiL.IL1Iii) this.f33617IL1Iii.get(size);
                if (this.f33618ILil != iL1Iii2 && iL1Iii2.IL1Iii(f)) {
                    return iL1Iii2;
                }
            }
            return (iIlLiL.IL1Iii) this.f33617IL1Iii.get(0);
        }

        public lLi1LL(List list) {
            this.f33617IL1Iii = list;
        }
    }

    public void ILL() {
        for (int i = 0; i < this.f33611IL1Iii.size(); i++) {
            ((ILil) this.f33611IL1Iii.get(i)).mo2393IL();
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m16392Ll1() {
        this.f33612ILil = true;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public abstract Object mo16393L11I(iIlLiL.IL1Iii iL1Iii, float f);

    public float I1I() {
        if (this.f19827IiL == -1.0f) {
            this.f19827IiL = this.f33610I1I.Ilil();
        }
        return this.f19827IiL;
    }

    public void IL1Iii(ILil iLil) {
        this.f33611IL1Iii.add(iLil);
    }

    public iIlLiL.IL1Iii ILil() {
        com.airbnb.lottie.I1I.IL1Iii("BaseKeyframeAnimation#getCurrentKeyframe");
        iIlLiL.IL1Iii IL1Iii2 = this.f33610I1I.IL1Iii();
        com.airbnb.lottie.I1I.ILil("BaseKeyframeAnimation#getCurrentKeyframe");
        return IL1Iii2;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m16389ILl(iIlLiL.I1I i1i) {
        iIlLiL.I1I i1i2 = this.f33613Ilil;
        if (i1i2 != null) {
            i1i2.I1I(null);
        }
        this.f33613Ilil = i1i;
        if (i1i != null) {
            i1i.I1I(this);
        }
    }

    public float Ilil() {
        if (this.f33612ILil) {
            return 0.0f;
        }
        iIlLiL.IL1Iii iL1IiiILil = ILil();
        if (iL1IiiILil.m10159IiL()) {
            return 0.0f;
        }
        return (this.f19826IL - iL1IiiILil.Ilil()) / (iL1IiiILil.ILil() - iL1IiiILil.Ilil());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final float m16394iILLL1() {
        if (this.f19828iILLL1 == -1.0f) {
            this.f19828iILLL1 = this.f33610I1I.ILil();
        }
        return this.f19828iILLL1;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void mo16395lIiI(float f) {
        if (this.f33610I1I.isEmpty()) {
            return;
        }
        if (f < m16394iILLL1()) {
            f = m16394iILLL1();
        } else if (f > I1I()) {
            f = I1I();
        }
        if (f == this.f19826IL) {
            return;
        }
        this.f19826IL = f;
        if (this.f33610I1I.mo16398IL(f)) {
            ILL();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float m16396lLi1LL() {
        return this.f19826IL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Object mo16397il(iIlLiL.IL1Iii iL1Iii, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public IL1Iii(List list) {
        this.f33610I1I = Lil(list);
    }

    public static IL Lil(List list) {
        if (list.isEmpty()) {
            return new I1I();
        }
        if (list.size() == 1) {
            return new iILLL1(list);
        }
        return new lLi1LL(list);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public float m16390IL() {
        iIlLiL.IL1Iii iL1IiiILil = ILil();
        if (iL1IiiILil != null && !iL1IiiILil.m10159IiL()) {
            return iL1IiiILil.f15264IL.getInterpolation(Ilil());
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Object mo16391IiL() {
        Object objMo16393L11I;
        float fIlil = Ilil();
        if (this.f33613Ilil == null && this.f33610I1I.I1I(fIlil)) {
            return this.f19829lLi1LL;
        }
        iIlLiL.IL1Iii iL1IiiILil = ILil();
        Interpolator interpolator = iL1IiiILil.f30011Ilil;
        if (interpolator != null && iL1IiiILil.f15270lLi1LL != null) {
            objMo16393L11I = mo16397il(iL1IiiILil, fIlil, interpolator.getInterpolation(fIlil), iL1IiiILil.f15270lLi1LL.getInterpolation(fIlil));
        } else {
            objMo16393L11I = mo16393L11I(iL1IiiILil, m16390IL());
        }
        this.f19829lLi1LL = objMo16393L11I;
        return objMo16393L11I;
    }
}
