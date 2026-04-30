package I1LilL;

import Ilii.ILil;

/* JADX INFO: renamed from: I1LilL.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class LlLLL implements Ilii.I1I, Ilii.ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final ILil.IL1Iii f21127I1I = new ILil.IL1Iii() { // from class: I1LilL.llliI
        @Override // Ilii.ILil.IL1Iii
        public final void IL1Iii(Ilii.I1I i1i) {
            LlLLL.m164IL(i1i);
        }
    };

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Ilii.I1I f123IL = new Ilii.I1I() { // from class: I1LilL.丨l丨
        @Override // Ilii.I1I
        public final Object get() {
            return LlLLL.ILil();
        }
    };

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ILil.IL1Iii f21128IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public volatile Ilii.I1I f21129ILil;

    public static /* synthetic */ Object ILil() {
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ void m164IL(Ilii.I1I i1i) {
    }

    public static LlLLL Ilil() {
        return new LlLLL(f21127I1I, f123IL);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static LlLLL m165lLi1LL(Ilii.I1I i1i) {
        return new LlLLL(null, i1i);
    }

    @Override // Ilii.ILil
    public void IL1Iii(final ILil.IL1Iii iL1Iii) {
        Ilii.I1I i1i;
        Ilii.I1I i1i2;
        Ilii.I1I i1i3 = this.f21129ILil;
        Ilii.I1I i1i4 = f123IL;
        if (i1i3 != i1i4) {
            iL1Iii.IL1Iii(i1i3);
            return;
        }
        synchronized (this) {
            i1i = this.f21129ILil;
            if (i1i != i1i4) {
                i1i2 = i1i;
            } else {
                final ILil.IL1Iii iL1Iii2 = this.f21128IL1Iii;
                this.f21128IL1Iii = new ILil.IL1Iii() { // from class: I1LilL.丨丨丨1丨
                    @Override // Ilii.ILil.IL1Iii
                    public final void IL1Iii(Ilii.I1I i1i5) {
                        LlLLL.I1I(iL1Iii2, iL1Iii, i1i5);
                    }
                };
                i1i2 = null;
            }
        }
        if (i1i2 != null) {
            iL1Iii.IL1Iii(i1i);
        }
    }

    @Override // Ilii.I1I
    public Object get() {
        return this.f21129ILil.get();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m166iILLL1(Ilii.I1I i1i) {
        ILil.IL1Iii iL1Iii;
        if (this.f21129ILil != f123IL) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            iL1Iii = this.f21128IL1Iii;
            this.f21128IL1Iii = null;
            this.f21129ILil = i1i;
        }
        iL1Iii.IL1Iii(i1i);
    }

    public LlLLL(ILil.IL1Iii iL1Iii, Ilii.I1I i1i) {
        this.f21128IL1Iii = iL1Iii;
        this.f21129ILil = i1i;
    }

    public static /* synthetic */ void I1I(ILil.IL1Iii iL1Iii, ILil.IL1Iii iL1Iii2, Ilii.I1I i1i) {
        iL1Iii.IL1Iii(i1i);
        iL1Iii2.IL1Iii(i1i);
    }
}
